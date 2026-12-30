package com.example

import android.os.Bundle
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.focusable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.pointer.pointerInput
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.HomeScreenMode
import com.example.ui.screens.AppLaunchOverlay
import com.example.ui.screens.ExpandedAppGridScreen
import com.example.ui.screens.HeroHomeScreen
import com.example.ui.screens.ProfileQuickOverlay
import com.example.ui.theme.TvHomeTheme
import com.example.viewmodel.TvHomeViewModel
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.getInsetsController(window, window.decorView).apply {
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            hide(WindowInsetsCompat.Type.systemBars())
        }
        setContent {
            TvHomeTheme {
                TvHomeRoot()
            }
        }
    }
}

@Composable
fun TvHomeRoot(
    viewModel: TvHomeViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val focusRequester = remember { FocusRequester() }

    // Single silky spring driving the shared transition between Attachment 1 (0f) and Attachment 2 (1f)
    val transitionProgress by animateFloatAsState(
        targetValue = if (uiState.mode == HomeScreenMode.EXPANDED_GRID) 1f else 0f,
        animationSpec = spring(
            dampingRatio = 0.80f,
            stiffness = 220f,
        ),
        label = "homeToGridTransition",
    )

    // Ensure D-pad / keyboard events go straight to our TV focus controller
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    // Back returns gracefully from overlays -> Expanded Grid -> Hero Home
    BackHandler(
        enabled = uiState.launchedApp != null ||
            uiState.showProfileDialog ||
            uiState.mode == HomeScreenMode.EXPANDED_GRID,
    ) {
        when {
            uiState.launchedApp != null -> viewModel.dismissLaunchedApp()
            uiState.showProfileDialog -> viewModel.dismissProfileDialog()
            uiState.mode == HomeScreenMode.EXPANDED_GRID -> viewModel.returnToHeroHome()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0A0C10))
            .focusRequester(focusRequester)
            .focusable()
            .onPreviewKeyEvent { event ->
                if (event.nativeKeyEvent.action != KeyEvent.ACTION_DOWN) {
                    return@onPreviewKeyEvent false
                }
                val code = event.nativeKeyEvent.keyCode

                // Handle modal overlays first
                if (uiState.launchedApp != null) {
                    if (code == KeyEvent.KEYCODE_BACK || code == KeyEvent.KEYCODE_ESCAPE || code == KeyEvent.KEYCODE_DPAD_CENTER || code == KeyEvent.KEYCODE_ENTER) {
                        viewModel.dismissLaunchedApp()
                        return@onPreviewKeyEvent true
                    }
                    return@onPreviewKeyEvent false
                }
                if (uiState.showProfileDialog) {
                    if (code == KeyEvent.KEYCODE_BACK || code == KeyEvent.KEYCODE_ESCAPE) {
                        viewModel.dismissProfileDialog()
                        return@onPreviewKeyEvent true
                    }
                    return@onPreviewKeyEvent false
                }

                when (uiState.mode) {
                    HomeScreenMode.HERO_HOME -> when (code) {
                        KeyEvent.KEYCODE_DPAD_LEFT -> {
                            viewModel.moveDockFocus(-1)
                            true
                        }
                        KeyEvent.KEYCODE_DPAD_RIGHT -> {
                            viewModel.moveDockFocus(1)
                            true
                        }
                        KeyEvent.KEYCODE_DPAD_DOWN -> {
                            // Pressing DOWN smoothly transitions to Attachment 2 (Spotify focused!)
                            viewModel.enterExpandedGrid()
                            true
                        }
                        KeyEvent.KEYCODE_DPAD_CENTER,
                        KeyEvent.KEYCODE_ENTER,
                        KeyEvent.KEYCODE_NUMPAD_ENTER -> {
                            // Pressing OK on dock smoothly enters Attachment 2 expanded grid!
                            viewModel.enterExpandedGrid()
                            true
                        }
                        else -> false
                    }

                    HomeScreenMode.EXPANDED_GRID -> when (code) {
                        KeyEvent.KEYCODE_DPAD_LEFT -> {
                            viewModel.moveGridFocus(rowDelta = 0, colDelta = -1)
                            true
                        }
                        KeyEvent.KEYCODE_DPAD_RIGHT -> {
                            viewModel.moveGridFocus(rowDelta = 0, colDelta = 1)
                            true
                        }
                        KeyEvent.KEYCODE_DPAD_UP -> {
                            viewModel.moveGridFocus(rowDelta = -1, colDelta = 0)
                            true
                        }
                        KeyEvent.KEYCODE_DPAD_DOWN -> {
                            viewModel.moveGridFocus(rowDelta = 1, colDelta = 0)
                            true
                        }
                        KeyEvent.KEYCODE_DPAD_CENTER,
                        KeyEvent.KEYCODE_ENTER,
                        KeyEvent.KEYCODE_NUMPAD_ENTER -> {
                            viewModel.launchFocusedGridApp()
                            true
                        }
                        KeyEvent.KEYCODE_BACK,
                        KeyEvent.KEYCODE_ESCAPE -> {
                            viewModel.returnToHeroHome()
                            true
                        }
                        else -> false
                    }
                }
            }
            .pointerInput(uiState.mode) {
                var accumulatedY = 0f
                detectDragGestures(
                    onDragStart = { accumulatedY = 0f },
                    onDragEnd = {
                        viewModel.updateParallaxTilt(0f, 0f)
                        if (abs(accumulatedY) > 60f) {
                            if (accumulatedY < 0f && uiState.mode == HomeScreenMode.HERO_HOME) {
                                viewModel.enterExpandedGrid()
                            } else if (accumulatedY > 0f && uiState.mode == HomeScreenMode.EXPANDED_GRID) {
                                viewModel.returnToHeroHome()
                            }
                        }
                    },
                    onDragCancel = { viewModel.updateParallaxTilt(0f, 0f) },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        accumulatedY += dragAmount.y
                        val nx = ((change.position.x / size.width.toFloat()) - 0.5f) * 2f
                        val ny = ((change.position.y / size.height.toFloat()) - 0.5f) * 2f
                        viewModel.updateParallaxTilt(nx, ny)
                    },
                )
            },
    ) {
        // Layer 1: Attachment 2 Expanded App Grid (fades & glides in underneath / over blurred hero)
        if (transitionProgress > 0.01f) {
            ExpandedAppGridScreen(
                focusedGridIndex = uiState.focusedGridIndex,
                focusedApp = uiState.focusedGridApp,
                transitionProgress = transitionProgress,
                tiltX = uiState.tiltX,
                tiltY = uiState.tiltY,
                onTileClick = { index -> viewModel.onGridTileTap(index) },
            )
        }

        // Layer 2: Attachment 1 Apple TV Hero Home & Liquid Glass Dock
        if (transitionProgress < 0.99f) {
            HeroHomeScreen(
                activeHero = uiState.activeHero,
                focusedDockIndex = uiState.focusedDockIndex,
                useLiveClock = uiState.useLiveClock,
                transitionProgress = transitionProgress,
                tiltX = uiState.tiltX,
                tiltY = uiState.tiltY,
                onDockItemClick = { index -> viewModel.selectDockItem(index) },
                onExpandGridClick = { viewModel.enterExpandedGrid() },
                onProfileClick = { viewModel.openProfileDialog() },
            )
        }

        // Layer 3: Sleek Glass Overlays
        AppLaunchOverlay(
            app = uiState.launchedApp,
            onDismiss = { viewModel.dismissLaunchedApp() },
            onBackToHero = { viewModel.returnToHeroHome() },
        )

        ProfileQuickOverlay(
            visible = uiState.showProfileDialog,
            useLiveClock = uiState.useLiveClock,
            onToggleClock = { viewModel.toggleClockMode() },
            onDismiss = { viewModel.dismissProfileDialog() },
        )
    }
}
