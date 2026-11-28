package com.example

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.LogoStudioViewModel
import com.example.ui.StudioScreen
import com.example.ui.screens.EditorScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.theme.LogoCraftTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LogoCraftTheme {
                LogoCraftApp()
            }
        }
    }
}

@Composable
fun LogoCraftApp(
    studioViewModel: LogoStudioViewModel = viewModel()
) {
    val context = LocalContext.current
    val activeScreen by studioViewModel.activeScreen.collectAsStateWithLifecycle()
    val savedProjects by studioViewModel.savedProjects.collectAsStateWithLifecycle()
    val selectedCategory by studioViewModel.selectedCategory.collectAsStateWithLifecycle()
    val editorSpec by studioViewModel.editorSpec.collectAsStateWithLifecycle()
    val activeTab by studioViewModel.activeTab.collectAsStateWithLifecycle()
    val selectedColorTarget by studioViewModel.selectedColorTarget.collectAsStateWithLifecycle()
    val canUndo by studioViewModel.canUndo.collectAsStateWithLifecycle()
    val canRedo by studioViewModel.canRedo.collectAsStateWithLifecycle()
    val isBusy by studioViewModel.isBusy.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        studioViewModel.snackbarMessages.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    LaunchedEffect(Unit) {
        studioViewModel.shareUriEvents.collect { uri ->
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "image/png"
                putExtra(Intent.EXTRA_STREAM, uri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }
            context.startActivity(Intent.createChooser(shareIntent, "Share Logo PNG"))
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Crossfade(targetState = activeScreen, label = "studio_screen_transition") { screen ->
            when (screen) {
                StudioScreen.Home -> HomeScreen(
                    savedProjects = savedProjects,
                    selectedCategory = selectedCategory,
                    onSelectCategory = studioViewModel::selectCategory,
                    onCreateBlank = studioViewModel::openBlankCanvas,
                    onOpenTemplate = studioViewModel::openTemplate,
                    onOpenSaved = studioViewModel::openSavedProject,
                    onDuplicateSaved = studioViewModel::duplicateProject,
                    onExportSaved = { spec -> studioViewModel.exportPng(spec, transparent = false) },
                    onDeleteSaved = studioViewModel::deleteProject
                )

                StudioScreen.Editor -> EditorScreen(
                    spec = editorSpec,
                    activeTab = activeTab,
                    selectedColorTarget = selectedColorTarget,
                    currentTargetColorArgb = studioViewModel.currentTargetColor(editorSpec),
                    canUndo = canUndo,
                    canRedo = canRedo,
                    isBusy = isBusy,
                    onNavigateHome = studioViewModel::navigateHome,
                    onUndo = studioViewModel::undo,
                    onRedo = studioViewModel::redo,
                    onSaveProject = studioViewModel::saveCurrentProject,
                    onExportPng = { transparent ->
                        studioViewModel.exportPng(editorSpec, transparent = transparent)
                    },
                    onSharePng = { transparent ->
                        studioViewModel.sharePng(editorSpec, transparent = transparent)
                    },
                    onSelectTab = studioViewModel::selectEditorTab,
                    onSelectColorTarget = studioViewModel::selectColorTarget,
                    onUpdateSpec = studioViewModel::updateSpec,
                    onCaptureCheckpoint = studioViewModel::captureUndoCheckpoint,
                    onApplyPalette = studioViewModel::applyPalette,
                    onUpdateTargetColor = studioViewModel::updateTargetColor,
                    onInvertColors = studioViewModel::invertColors,
                    onRandomize = studioViewModel::randomizeDesign
                )
            }
        }

        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(bottom = 12.dp, start = 16.dp, end = 16.dp)
        )
    }
}
