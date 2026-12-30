package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.model.HeroShowcase
import com.example.model.HomeScreenMode
import com.example.model.TvAppItem
import com.example.model.TvCatalog
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class TvHomeUiState(
    val mode: HomeScreenMode = HomeScreenMode.HERO_HOME,
    val focusedDockIndex: Int = 0,
    val focusedGridIndex: Int = TvCatalog.DEFAULT_GRID_FOCUS_INDEX,
    val hasEnteredGridOnce: Boolean = false,
    val launchedApp: TvAppItem? = null,
    val showProfileDialog: Boolean = false,
    val useLiveClock: Boolean = false,
    val tiltX: Float = 0f,
    val tiltY: Float = 0f,
) {
    val activeHero: HeroShowcase
        get() {
            val dockApp = TvCatalog.heroDockApps.getOrNull(focusedDockIndex)
            return dockApp?.let { TvCatalog.heroShowcases[it.id] } ?: TvCatalog.defaultHero
        }

    val focusedGridApp: TvAppItem
        get() = TvCatalog.gridApps.getOrElse(focusedGridIndex) {
            TvCatalog.gridApps[TvCatalog.DEFAULT_GRID_FOCUS_INDEX]
        }
}

class TvHomeViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TvHomeUiState())
    val uiState: StateFlow<TvHomeUiState> = _uiState.asStateFlow()

    fun moveDockFocus(delta: Int) {
        _uiState.update { state ->
            val maxIndex = TvCatalog.heroDockApps.lastIndex
            val next = (state.focusedDockIndex + delta).coerceIn(0, maxIndex)
            state.copy(focusedDockIndex = next)
        }
    }

    fun selectDockItem(index: Int) {
        val safeIndex = index.coerceIn(0, TvCatalog.heroDockApps.lastIndex)
        _uiState.update { state ->
            if (state.focusedDockIndex == safeIndex) {
                // Pressing / clicking the focused dock item glides right into the Expanded App Grid
                // defaulting to Spotify on first entry so Attachment 2 shines immediately.
                state.copy(
                    mode = HomeScreenMode.EXPANDED_GRID,
                    focusedGridIndex = if (!state.hasEnteredGridOnce) {
                        TvCatalog.DEFAULT_GRID_FOCUS_INDEX
                    } else {
                        state.focusedGridIndex
                    },
                    hasEnteredGridOnce = true,
                )
            } else {
                state.copy(focusedDockIndex = safeIndex)
            }
        }
    }

    fun enterExpandedGrid(targetIndex: Int? = null) {
        _uiState.update { state ->
            val nextFocus = when {
                targetIndex != null -> targetIndex.coerceIn(0, TvCatalog.gridApps.lastIndex)
                !state.hasEnteredGridOnce -> TvCatalog.DEFAULT_GRID_FOCUS_INDEX
                else -> state.focusedGridIndex
            }
            state.copy(
                mode = HomeScreenMode.EXPANDED_GRID,
                focusedGridIndex = nextFocus,
                hasEnteredGridOnce = true,
                launchedApp = null,
                showProfileDialog = false,
            )
        }
    }

    fun returnToHeroHome() {
        _uiState.update { state ->
            state.copy(
                mode = HomeScreenMode.HERO_HOME,
                launchedApp = null,
                showProfileDialog = false,
            )
        }
    }

    fun moveGridFocus(rowDelta: Int, colDelta: Int) {
        _uiState.update { state ->
            val count = TvCatalog.gridApps.size
            val cols = TvCatalog.GRID_COLUMNS
            val currentRow = state.focusedGridIndex / cols
            val currentCol = state.focusedGridIndex % cols

            // Pressing UP from top row returns smoothly to Hero Home (Attachment 1)!
            if (rowDelta < 0 && currentRow == 0) {
                return@update state.copy(mode = HomeScreenMode.HERO_HOME)
            }

            val lastRow = (count - 1) / cols
            val targetRow = (currentRow + rowDelta).coerceIn(0, lastRow)
            val targetCol = (currentCol + colDelta).coerceIn(0, cols - 1)

            val candidateIndex = targetRow * cols + targetCol
            val safeIndex = if (candidateIndex < count) {
                candidateIndex
            } else {
                // Clamp to the last valid item on the partial bottom row
                count - 1
            }

            state.copy(focusedGridIndex = safeIndex)
        }
    }

    fun onGridTileTap(index: Int) {
        val safeIndex = index.coerceIn(0, TvCatalog.gridApps.lastIndex)
        _uiState.update { state ->
            if (state.focusedGridIndex == safeIndex) {
                state.copy(launchedApp = TvCatalog.gridApps[safeIndex])
            } else {
                state.copy(focusedGridIndex = safeIndex)
            }
        }
    }

    fun launchFocusedGridApp() {
        _uiState.update { state ->
            state.copy(launchedApp = state.focusedGridApp)
        }
    }

    fun dismissLaunchedApp() {
        _uiState.update { it.copy(launchedApp = null) }
    }

    fun openProfileDialog() {
        _uiState.update { it.copy(showProfileDialog = true) }
    }

    fun dismissProfileDialog() {
        _uiState.update { it.copy(showProfileDialog = false) }
    }

    fun toggleClockMode() {
        _uiState.update { it.copy(useLiveClock = !it.useLiveClock) }
    }

    fun updateParallaxTilt(normX: Float, normY: Float) {
        _uiState.update {
            it.copy(
                tiltX = normX.coerceIn(-1f, 1f),
                tiltY = normY.coerceIn(-1f, 1f),
            )
        }
    }
}
