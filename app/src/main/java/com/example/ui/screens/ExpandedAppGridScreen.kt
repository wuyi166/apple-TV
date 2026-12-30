package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex
import com.example.model.TvAppItem
import com.example.model.TvCatalog
import com.example.ui.components.FrostedGridShelf
import com.example.ui.components.ParallaxTvTile

@Composable
fun ExpandedAppGridScreen(
    focusedGridIndex: Int,
    focusedApp: TvAppItem,
    transitionProgress: Float,
    tiltX: Float,
    tiltY: Float,
    onTileClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val cols = TvCatalog.GRID_COLUMNS
    val rows = TvCatalog.gridApps.chunked(cols)
    val focusedRow = focusedGridIndex / cols
    val focusedCol = focusedGridIndex % cols

    // Smoothly morph the ambient frosted canvas to match the focused app's dominant color.
    // On Spotify (default focus matching Attachment 2), this yields the iconic vivid luminous green aura!
    val animatedCore by animateColorAsState(
        targetValue = focusedApp.glow.core,
        animationSpec = tween(durationMillis = 480),
        label = "glowCore",
    )
    val animatedMid by animateColorAsState(
        targetValue = focusedApp.glow.mid,
        animationSpec = tween(durationMillis = 520),
        label = "glowMid",
    )
    val animatedOuter by animateColorAsState(
        targetValue = focusedApp.glow.outer,
        animationSpec = tween(durationMillis = 560),
        label = "glowOuter",
    )

    // Smoothly track the radiant radial spotlight right behind the focused icon
    val haloNormX by animateFloatAsState(
        targetValue = (focusedCol + 0.5f) / cols.toFloat(),
        animationSpec = spring(dampingRatio = 0.85f, stiffness = 220f),
        label = "haloX",
    )
    val haloNormY by animateFloatAsState(
        targetValue = when (focusedRow) {
            0 -> 0.16f
            1 -> 0.41f
            2 -> 0.67f
            else -> 0.88f
        },
        animationSpec = spring(dampingRatio = 0.85f, stiffness = 220f),
        label = "haloY",
    )

    val scrollState = rememberScrollState()
    LaunchedEffect(focusedRow) {
        val targetScroll = when {
            focusedRow <= 1 -> 0
            focusedRow == 2 -> (scrollState.maxValue * 0.45f).toInt()
            else -> scrollState.maxValue
        }
        scrollState.animateScrollTo(
            value = targetScroll,
            animationSpec = spring(dampingRatio = 0.88f, stiffness = 220f),
        )
    }

    val screenAlpha = ((transitionProgress - 0.08f) / 0.85f).coerceIn(0f, 1f)

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .graphicsLayer {
                alpha = screenAlpha
            }
            .testTag("expanded_app_grid"),
    ) {
        val screenW = maxWidth
        val screenH = maxHeight
        val isCompactH = screenH < 480.dp
        val outerPadH = (screenW * 0.032f).coerceIn(16.dp, 42.dp)
        val itemSpacing = if (isCompactH) 12.dp else 18.dp
        val rowSpacing = if (isCompactH) 18.dp else 26.dp

        // Full-bleed dynamic luminous ambient glow backdrop matching Attachment 2
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            animatedMid.copy(alpha = 0.92f),
                            animatedOuter,
                            animatedOuter.copy(alpha = 0.96f),
                        ),
                    ),
                ),
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val center = Offset(size.width * haloNormX, size.height * haloNormY)
                // Soft expansive ambient bloom centered right behind the focused icon
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            animatedCore.copy(alpha = 0.96f),
                            animatedMid.copy(alpha = 0.56f),
                            Color.Transparent,
                        ),
                        center = center,
                        radius = size.width * 0.44f,
                    ),
                    radius = size.width * 0.44f,
                    center = center,
                )
                // Secondary subtle top-shelf luminosity lift
                drawRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.20f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.08f),
                        ),
                    ),
                )
            }
        }

        // Scrollable 6-column App Grid
        Column(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .verticalScroll(scrollState)
                .padding(top = if (isCompactH) 16.dp else 24.dp, bottom = 36.dp)
                .graphicsLayer {
                    translationY = (1f - transitionProgress) * 140f
                },
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            rows.forEachIndexed { rowIndex, rowItems ->
                val isTopShelf = rowIndex == 0
                val rowFocused = rowIndex == focusedRow
                val staggerOffset = (1f - transitionProgress) * (rowIndex * 42f)

                if (isTopShelf) {
                    // Row 0: Soft translucent frosted Top Shelf Dock container (Attachment 2)
                    FrostedGridShelf(
                        cornerRadius = if (isCompactH) 24.dp else 32.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = (outerPadH * 0.45f).coerceAtLeast(8.dp))
                            .zIndex(if (rowFocused) 20f else 5f)
                            .graphicsLayer { translationY = staggerOffset },
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    horizontal = (outerPadH * 0.55f).coerceAtLeast(10.dp),
                                    vertical = if (isCompactH) 12.dp else 18.dp,
                                ),
                            horizontalArrangement = Arrangement.spacedBy(itemSpacing),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            rowItems.forEachIndexed { colIndex, item ->
                                val globalIndex = rowIndex * cols + colIndex
                                ParallaxTvTile(
                                    item = item,
                                    isFocused = globalIndex == focusedGridIndex,
                                    showLabelWhenFocused = true,
                                    focusedScale = 1.20f,
                                    cornerRadius = if (isCompactH) 13.dp else 18.dp,
                                    iridescentAppleTv = false,
                                    tiltX = tiltX,
                                    tiltY = tiltY,
                                    onClick = { onTileClick(globalIndex) },
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(if (isCompactH) 20.dp else 32.dp))
                } else {
                    // Rows 1, 2, 3: Floating 6-column TV app grid (no container box)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = outerPadH)
                            .zIndex(if (rowFocused) 20f else 4f - rowIndex * 0.1f)
                            .graphicsLayer { translationY = staggerOffset },
                        horizontalArrangement = Arrangement.spacedBy(itemSpacing),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        rowItems.forEachIndexed { colIndex, item ->
                            val globalIndex = rowIndex * cols + colIndex
                            ParallaxTvTile(
                                item = item,
                                isFocused = globalIndex == focusedGridIndex,
                                showLabelWhenFocused = true,
                                focusedScale = 1.24f,
                                cornerRadius = if (isCompactH) 13.dp else 18.dp,
                                iridescentAppleTv = false,
                                tiltX = tiltX,
                                tiltY = tiltY,
                                onClick = { onTileClick(globalIndex) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                        // Pad partial final row (2 items in Row 3) to maintain exact 6-column alignment
                        repeat(cols - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    if (rowIndex < rows.lastIndex) {
                        Spacer(modifier = Modifier.height(rowSpacing))
                    }
                }
            }
        }
    }
}
