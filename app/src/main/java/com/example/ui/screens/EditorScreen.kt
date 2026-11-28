package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Redo
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.BookmarkAdd
import androidx.compose.material.icons.filled.DashboardCustomize
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.InvertColors
import androidx.compose.material.icons.filled.Palette
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.TextFields
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.BackgroundStyle
import com.example.model.LogoPalette
import com.example.model.LogoSpec
import com.example.ui.ColorTarget
import com.example.ui.EditorTab
import com.example.ui.components.LogoCanvas

@Composable
fun EditorScreen(
    spec: LogoSpec,
    activeTab: EditorTab,
    selectedColorTarget: ColorTarget,
    currentTargetColorArgb: Long,
    canUndo: Boolean,
    canRedo: Boolean,
    isBusy: Boolean,
    onNavigateHome: () -> Unit,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    onSaveProject: () -> Unit,
    onExportPng: (Boolean) -> Unit,
    onSharePng: (Boolean) -> Unit,
    onSelectTab: (EditorTab) -> Unit,
    onSelectColorTarget: (ColorTarget) -> Unit,
    onUpdateSpec: (recordHistory: Boolean, (LogoSpec) -> LogoSpec) -> Unit,
    onCaptureCheckpoint: () -> Unit,
    onApplyPalette: (LogoPalette) -> Unit,
    onUpdateTargetColor: (Long) -> Unit,
    onInvertColors: () -> Unit,
    onRandomize: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onNavigateHome() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .windowInsetsPadding(WindowInsets.statusBars)
    ) {
        EditorTopBar(
            canUndo = canUndo,
            canRedo = canRedo,
            isBusy = isBusy,
            onBack = onNavigateHome,
            onUndo = onUndo,
            onRedo = onRedo,
            onSave = onSaveProject,
            onQuickExport = { onSelectTab(EditorTab.EXPORT) }
        )

        BoxWithConstraints(modifier = Modifier.weight(1f).fillMaxWidth()) {
            val isWide = maxWidth >= 720.dp
            if (isWide) {
                Row(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        StudioCanvasStage(
                            spec = spec,
                            onInvertColors = onInvertColors,
                            onRandomize = onRandomize,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Surface(
                        modifier = Modifier
                            .width(380.dp)
                            .fillMaxHeight(),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .windowInsetsPadding(WindowInsets.navigationBars)
                        ) {
                            Box(modifier = Modifier.weight(1f)) {
                                InspectorTabBody(
                                    activeTab = activeTab,
                                    spec = spec,
                                    selectedColorTarget = selectedColorTarget,
                                    currentTargetColorArgb = currentTargetColorArgb,
                                    isBusy = isBusy,
                                    onUpdateSpec = onUpdateSpec,
                                    onCaptureCheckpoint = onCaptureCheckpoint,
                                    onSelectColorTarget = onSelectColorTarget,
                                    onApplyPalette = onApplyPalette,
                                    onUpdateTargetColor = onUpdateTargetColor,
                                    onExportPng = onExportPng,
                                    onSharePng = onSharePng
                                )
                            }
                            EditorBottomNavBar(
                                activeTab = activeTab,
                                onSelectTab = onSelectTab,
                                applyNavBarInsets = false
                            )
                        }
                    }
                }
            } else {
                Column(modifier = Modifier.fillMaxSize()) {
                    StudioCanvasStage(
                        spec = spec,
                        onInvertColors = onInvertColors,
                        onRandomize = onRandomize,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.47f)
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(0.53f),
                        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                        color = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.fillMaxSize()) {
                            Box(modifier = Modifier.weight(1f)) {
                                InspectorTabBody(
                                    activeTab = activeTab,
                                    spec = spec,
                                    selectedColorTarget = selectedColorTarget,
                                    currentTargetColorArgb = currentTargetColorArgb,
                                    isBusy = isBusy,
                                    onUpdateSpec = onUpdateSpec,
                                    onCaptureCheckpoint = onCaptureCheckpoint,
                                    onSelectColorTarget = onSelectColorTarget,
                                    onApplyPalette = onApplyPalette,
                                    onUpdateTargetColor = onUpdateTargetColor,
                                    onExportPng = onExportPng,
                                    onSharePng = onSharePng
                                )
                            }
                            EditorBottomNavBar(
                                activeTab = activeTab,
                                onSelectTab = onSelectTab,
                                applyNavBarInsets = true
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EditorTopBar(
    canUndo: Boolean,
    canRedo: Boolean,
    isBusy: Boolean,
    onBack: () -> Unit,
    onUndo: () -> Unit,
    onRedo: () -> Unit,
    onSave: () -> Unit,
    onQuickExport: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = onBack,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("editor_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.action_back)
                )
            }
            IconButton(
                onClick = onUndo,
                enabled = canUndo,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("editor_undo_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Undo,
                    contentDescription = stringResource(R.string.action_undo)
                )
            }
            IconButton(
                onClick = onRedo,
                enabled = canRedo,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("editor_redo_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Redo,
                    contentDescription = stringResource(R.string.action_redo)
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            TextButton(
                onClick = onSave,
                enabled = !isBusy,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("editor_save_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.BookmarkAdd,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(stringResource(R.string.action_save))
            }
            Button(
                onClick = onQuickExport,
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("editor_export_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Download,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(stringResource(R.string.action_export))
            }
        }
    }
}

@Composable
private fun StudioCanvasStage(
    spec: LogoSpec,
    onInvertColors: () -> Unit,
    onRandomize: () -> Unit,
    modifier: Modifier = Modifier
) {
    val dotColor = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.22f)
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f))
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val step = 22.dp.toPx()
            var y = step
            while (y < size.height) {
                var x = step
                while (x < size.width) {
                    drawCircle(color = dotColor, radius = 1.2.dp.toPx(), center = Offset(x, y))
                    x += step
                }
                y += step
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(6.dp),
                contentAlignment = Alignment.Center
            ) {
                LogoCanvas(
                    spec = spec,
                    modifier = Modifier
                        .shadow(12.dp, RoundedCornerShape(24.dp))
                        .testTag("editor_live_logo_canvas")
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    onClick = onInvertColors,
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("editor_invert_colors_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.InvertColors,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = stringResource(R.string.action_swap_colors),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
                Surface(
                    onClick = onRandomize,
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("editor_randomize_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        Text(
                            text = stringResource(R.string.action_randomize),
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun InspectorTabBody(
    activeTab: EditorTab,
    spec: LogoSpec,
    selectedColorTarget: ColorTarget,
    currentTargetColorArgb: Long,
    isBusy: Boolean,
    onUpdateSpec: (recordHistory: Boolean, (LogoSpec) -> LogoSpec) -> Unit,
    onCaptureCheckpoint: () -> Unit,
    onSelectColorTarget: (ColorTarget) -> Unit,
    onApplyPalette: (LogoPalette) -> Unit,
    onUpdateTargetColor: (Long) -> Unit,
    onExportPng: (Boolean) -> Unit,
    onSharePng: (Boolean) -> Unit
) {
    when (activeTab) {
        EditorTab.TEXT -> TextTabContent(
            spec = spec,
            onUpdateSpec = onUpdateSpec,
            onCaptureCheckpoint = onCaptureCheckpoint
        )
        EditorTab.EMBLEM -> EmblemTabContent(
            spec = spec,
            onUpdateSpec = onUpdateSpec,
            onCaptureCheckpoint = onCaptureCheckpoint
        )
        EditorTab.LAYOUT -> LayoutTabContent(
            spec = spec,
            onUpdateSpec = onUpdateSpec,
            onCaptureCheckpoint = onCaptureCheckpoint
        )
        EditorTab.COLOR -> ColorTabContent(
            spec = spec,
            selectedColorTarget = selectedColorTarget,
            currentTargetColorArgb = currentTargetColorArgb,
            onSelectColorTarget = onSelectColorTarget,
            onApplyPalette = onApplyPalette,
            onUpdateTargetColor = onUpdateTargetColor,
            onUpdateBgStyle = { bgStyle ->
                onUpdateSpec(true) { it.copy(backgroundStyle = bgStyle) }
            }
        )
        EditorTab.EXPORT -> ExportTabContent(
            spec = spec,
            isBusy = isBusy,
            onExportPng = onExportPng,
            onSharePng = onSharePng
        )
    }
}

@Composable
private fun EditorBottomNavBar(
    activeTab: EditorTab,
    onSelectTab: (EditorTab) -> Unit,
    applyNavBarInsets: Boolean
) {
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        windowInsets = if (applyNavBarInsets) WindowInsets.navigationBars else WindowInsets(0, 0, 0, 0)
    ) {
        val items = listOf(
            Triple(EditorTab.TEXT, Icons.Filled.TextFields, R.string.tab_text),
            Triple(EditorTab.EMBLEM, Icons.Filled.Category, R.string.tab_emblem),
            Triple(EditorTab.LAYOUT, Icons.Filled.DashboardCustomize, R.string.tab_layout),
            Triple(EditorTab.COLOR, Icons.Filled.Palette, R.string.tab_color),
            Triple(EditorTab.EXPORT, Icons.Filled.Download, R.string.tab_export)
        )
        items.forEach { (tab, icon, labelRes) ->
            NavigationBarItem(
                selected = activeTab == tab,
                onClick = { onSelectTab(tab) },
                icon = { Icon(icon, contentDescription = stringResource(labelRes)) },
                label = { Text(stringResource(labelRes)) },
                modifier = Modifier.testTag("editor_tab_${tab.name.lowercase()}")
            )
        }
    }
}
