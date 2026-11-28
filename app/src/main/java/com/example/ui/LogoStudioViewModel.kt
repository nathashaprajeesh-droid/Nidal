package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.R
import com.example.data.LogoDatabase
import com.example.data.LogoRepository
import com.example.model.BackgroundStyle
import com.example.model.BadgeFrame
import com.example.model.LogoIconType
import com.example.model.LogoLayout
import com.example.model.LogoPalette
import com.example.model.LogoPresets
import com.example.model.LogoSpec
import com.example.model.LogoTemplate
import com.example.model.TemplateCategory
import com.example.rendering.LogoBitmapExporter
import com.example.ui.theme.LogoFontOption
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface StudioScreen {
    data object Home : StudioScreen
    data object Editor : StudioScreen
}

enum class EditorTab {
    TEXT, EMBLEM, LAYOUT, COLOR, EXPORT
}

enum class ColorTarget(val label: String) {
    BG_PRIMARY("Backdrop"),
    BG_SECONDARY("Gradient"),
    ICON("Emblem"),
    TEXT("Brand Text"),
    TAGLINE("Tagline"),
    BORDER("Frame")
}

class LogoStudioViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: LogoRepository by lazy {
        val dao = LogoDatabase.getInstance(application).logoProjectDao()
        LogoRepository(dao)
    }

    val savedProjects: StateFlow<List<LogoSpec>> = repository.savedProjects
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    private val _activeScreen = MutableStateFlow<StudioScreen>(StudioScreen.Home)
    val activeScreen: StateFlow<StudioScreen> = _activeScreen.asStateFlow()

    private val _selectedCategory = MutableStateFlow(TemplateCategory.ALL)
    val selectedCategory: StateFlow<TemplateCategory> = _selectedCategory.asStateFlow()

    private val _editorSpec = MutableStateFlow(LogoPresets.blankStarter)
    val editorSpec: StateFlow<LogoSpec> = _editorSpec.asStateFlow()

    private val _activeTab = MutableStateFlow(EditorTab.TEXT)
    val activeTab: StateFlow<EditorTab> = _activeTab.asStateFlow()

    private val _selectedColorTarget = MutableStateFlow(ColorTarget.BG_PRIMARY)
    val selectedColorTarget: StateFlow<ColorTarget> = _selectedColorTarget.asStateFlow()

    private val undoStack = ArrayDeque<LogoSpec>()
    private val redoStack = ArrayDeque<LogoSpec>()

    private val _canUndo = MutableStateFlow(false)
    val canUndo: StateFlow<Boolean> = _canUndo.asStateFlow()

    private val _canRedo = MutableStateFlow(false)
    val canRedo: StateFlow<Boolean> = _canRedo.asStateFlow()

    private val _isBusy = MutableStateFlow(false)
    val isBusy: StateFlow<Boolean> = _isBusy.asStateFlow()

    private val _snackbarMessages = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val snackbarMessages: SharedFlow<String> = _snackbarMessages.asSharedFlow()

    private val _shareUriEvents = MutableSharedFlow<Uri>(extraBufferCapacity = 2)
    val shareUriEvents: SharedFlow<Uri> = _shareUriEvents.asSharedFlow()

    fun selectCategory(category: TemplateCategory) {
        _selectedCategory.value = category
    }

    fun selectEditorTab(tab: EditorTab) {
        _activeTab.value = tab
    }

    fun selectColorTarget(target: ColorTarget) {
        _selectedColorTarget.value = target
    }

    fun openBlankCanvas() {
        resetHistory()
        _editorSpec.value = LogoPresets.blankStarter.copy(id = 0L)
        _activeTab.value = EditorTab.TEXT
        _activeScreen.value = StudioScreen.Editor
    }

    fun openTemplate(template: LogoTemplate) {
        resetHistory()
        _editorSpec.value = template.spec.copy(id = 0L)
        _activeTab.value = EditorTab.TEXT
        _activeScreen.value = StudioScreen.Editor
    }

    fun openSavedProject(spec: LogoSpec) {
        resetHistory()
        _editorSpec.value = spec
        _activeTab.value = EditorTab.TEXT
        _activeScreen.value = StudioScreen.Editor
    }

    fun navigateHome() {
        _activeScreen.value = StudioScreen.Home
    }

    fun updateSpec(recordHistory: Boolean = true, transform: (LogoSpec) -> LogoSpec) {
        val current = _editorSpec.value
        val updated = transform(current)
        if (updated == current) return
        if (recordHistory) {
            pushUndo(current)
        }
        _editorSpec.value = updated
    }

    fun captureUndoCheckpoint() {
        pushUndo(_editorSpec.value)
    }

    fun undo() {
        if (undoStack.isEmpty()) return
        val previous = undoStack.removeLast()
        redoStack.addLast(_editorSpec.value)
        _editorSpec.value = previous
        syncHistoryFlags()
    }

    fun redo() {
        if (redoStack.isEmpty()) return
        val next = redoStack.removeLast()
        undoStack.addLast(_editorSpec.value)
        _editorSpec.value = next
        syncHistoryFlags()
    }

    fun applyPalette(palette: LogoPalette) {
        updateSpec {
            it.copy(
                backgroundColorArgb = palette.bgPrimary,
                backgroundSecondaryArgb = palette.bgSecondary,
                iconColorArgb = palette.iconColor,
                textColorArgb = palette.textColor,
                taglineColorArgb = palette.taglineColor,
                borderColorArgb = palette.borderColor
            )
        }
    }

    fun updateTargetColor(argb: Long) {
        val target = _selectedColorTarget.value
        updateSpec { spec ->
            when (target) {
                ColorTarget.BG_PRIMARY -> spec.copy(backgroundColorArgb = argb)
                ColorTarget.BG_SECONDARY -> spec.copy(backgroundSecondaryArgb = argb)
                ColorTarget.ICON -> spec.copy(iconColorArgb = argb)
                ColorTarget.TEXT -> spec.copy(textColorArgb = argb)
                ColorTarget.TAGLINE -> spec.copy(taglineColorArgb = argb)
                ColorTarget.BORDER -> spec.copy(borderColorArgb = argb)
            }
        }
    }

    fun currentTargetColor(spec: LogoSpec): Long = when (_selectedColorTarget.value) {
        ColorTarget.BG_PRIMARY -> spec.backgroundColorArgb
        ColorTarget.BG_SECONDARY -> spec.backgroundSecondaryArgb
        ColorTarget.ICON -> spec.iconColorArgb
        ColorTarget.TEXT -> spec.textColorArgb
        ColorTarget.TAGLINE -> spec.taglineColorArgb
        ColorTarget.BORDER -> spec.borderColorArgb
    }

    fun invertColors() {
        updateSpec { spec ->
            val oldBg = spec.backgroundColorArgb
            val oldText = spec.textColorArgb
            spec.copy(
                backgroundColorArgb = oldText,
                backgroundSecondaryArgb = spec.iconColorArgb,
                textColorArgb = oldBg,
                taglineColorArgb = oldBg
            )
        }
    }

    fun randomizeDesign() {
        val palette = LogoPresets.curatedPalettes.random()
        val icon = LogoIconType.entries.random()
        val font = LogoFontOption.entries.random()
        val layout = LogoLayout.entries.filter { it != LogoLayout.WORDMARK_ONLY }.random()
        val frame = BadgeFrame.entries.random()
        val bgStyle = BackgroundStyle.entries.filter { it != BackgroundStyle.TRANSPARENT }.random()

        updateSpec { spec ->
            spec.copy(
                iconType = icon,
                font = font,
                layout = layout,
                badgeFrame = frame,
                backgroundStyle = bgStyle,
                backgroundColorArgb = palette.bgPrimary,
                backgroundSecondaryArgb = palette.bgSecondary,
                iconColorArgb = palette.iconColor,
                textColorArgb = palette.textColor,
                taglineColorArgb = palette.taglineColor,
                borderColorArgb = palette.borderColor
            )
        }
    }

    fun saveCurrentProject() {
        val specToSave = _editorSpec.value
        viewModelScope.launch {
            _isBusy.value = true
            runCatching {
                val newId = repository.saveProject(specToSave)
                _editorSpec.value = _editorSpec.value.copy(id = newId)
            }.onSuccess {
                _snackbarMessages.tryEmit(getApplication<Application>().getString(R.string.saved_confirmation))
            }.onFailure {
                _snackbarMessages.tryEmit("Unable to save logo project")
            }
            _isBusy.value = false
        }
    }

    fun duplicateProject(spec: LogoSpec) {
        viewModelScope.launch {
            runCatching { repository.duplicateProject(spec) }
                .onSuccess { _snackbarMessages.tryEmit("Duplicated \"${spec.brandName}\"") }
        }
    }

    fun deleteProject(id: Long) {
        viewModelScope.launch {
            runCatching { repository.deleteProject(id) }
                .onSuccess { _snackbarMessages.tryEmit("Logo deleted") }
        }
    }

    fun exportPng(spec: LogoSpec = _editorSpec.value, transparent: Boolean = false) {
        viewModelScope.launch {
            _isBusy.value = true
            val context = getApplication<Application>()
            val result = LogoBitmapExporter.savePngToGallery(context, spec, transparent)
            result.onSuccess {
                _snackbarMessages.tryEmit(context.getString(R.string.export_success))
            }.onFailure {
                _snackbarMessages.tryEmit(context.getString(R.string.export_failed))
            }
            _isBusy.value = false
        }
    }

    fun sharePng(spec: LogoSpec = _editorSpec.value, transparent: Boolean = false) {
        viewModelScope.launch {
            _isBusy.value = true
            val context = getApplication<Application>()
            LogoBitmapExporter.createShareUri(context, spec, transparent)
                .onSuccess { uri -> _shareUriEvents.tryEmit(uri) }
                .onFailure { _snackbarMessages.tryEmit(context.getString(R.string.export_failed)) }
            _isBusy.value = false
        }
    }

    private fun pushUndo(snapshot: LogoSpec) {
        if (undoStack.size >= 30) {
            undoStack.removeFirst()
        }
        undoStack.addLast(snapshot)
        redoStack.clear()
        syncHistoryFlags()
    }

    private fun resetHistory() {
        undoStack.clear()
        redoStack.clear()
        syncHistoryFlags()
    }

    private fun syncHistoryFlags() {
        _canUndo.value = undoStack.isNotEmpty()
        _canRedo.value = redoStack.isNotEmpty()
    }
}
