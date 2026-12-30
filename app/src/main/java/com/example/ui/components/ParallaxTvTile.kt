package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import com.example.model.TvAppItem

/**
 * Iconic Apple TV parallax focus tile with silky spring scale physics,
 * soft dynamic elevation shadow, specular sheen glide, and optional focused label underneath.
 */
@Composable
fun ParallaxTvTile(
    item: TvAppItem,
    isFocused: Boolean,
    showLabelWhenFocused: Boolean,
    focusedScale: Float = 1.22f,
    cornerRadius: Dp = 18.dp,
    iridescentAppleTv: Boolean = false,
    tiltX: Float = 0f,
    tiltY: Float = 0f,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val targetScale = when {
        isPressed && isFocused -> focusedScale * 0.94f
        isPressed -> 0.95f
        isFocused -> focusedScale
        else -> 1.0f
    }

    val animatedScale by animateFloatAsState(
        targetValue = targetScale,
        animationSpec = spring(
            dampingRatio = 0.66f,
            stiffness = 380f,
        ),
        label = "tileScale",
    )

    val animatedElevation by animateDpAsState(
        targetValue = if (isFocused) 26.dp else 4.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioNoBouncy,
            stiffness = 320f,
        ),
        label = "tileElevation",
    )

    val sheenAlpha by animateFloatAsState(
        targetValue = if (isFocused) 0.24f else 0.0f,
        animationSpec = tween(durationMillis = 220),
        label = "tileSheen",
    )

    val rotY by animateFloatAsState(
        targetValue = if (isFocused) tiltX * 6.5f else 0f,
        animationSpec = spring(stiffness = 260f, dampingRatio = 0.72f),
        label = "tileRotY",
    )

    val rotX by animateFloatAsState(
        targetValue = if (isFocused) -tiltY * 5.0f else 0f,
        animationSpec = spring(stiffness = 260f, dampingRatio = 0.72f),
        label = "tileRotX",
    )

    val label = stringResource(item.nameRes)
    val shape = RoundedCornerShape(cornerRadius)

    Box(
        modifier = modifier
            .zIndex(if (isFocused) 20f else 1f)
            .semantics { contentDescription = label }
            .testTag(item.testTag),
        contentAlignment = Alignment.Center,
    ) {
        // Icon tile surface
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1.64f)
                .graphicsLayer {
                    scaleX = animatedScale
                    scaleY = animatedScale
                    rotationX = rotX
                    rotationY = rotY
                    cameraDistance = 12f * density
                }
                .shadow(
                    elevation = animatedElevation,
                    shape = shape,
                    ambientColor = Color.Black.copy(alpha = if (isFocused) 0.62f else 0.25f),
                    spotColor = Color.Black.copy(alpha = if (isFocused) 0.72f else 0.30f),
                )
                .clip(shape)
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick,
                ),
        ) {
            TvAppIconArt(
                appId = item.id,
                iridescentAppleTv = iridescentAppleTv,
            )

            // Dynamic top-to-bottom specular sheen across focused tile
            if (sheenAlpha > 0.01f) {
                Canvas(modifier = Modifier.matchParentSize()) {
                    val glossShiftX = size.width * (0.28f + tiltX * 0.25f)
                    val glossShiftY = size.height * (0.12f + tiltY * 0.20f)
                    drawRect(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color.White.copy(alpha = sheenAlpha),
                                Color.White.copy(alpha = sheenAlpha * 0.32f),
                                Color.Transparent,
                            ),
                            center = Offset(glossShiftX, glossShiftY),
                            radius = size.maxDimension * 0.95f,
                        ),
                    )
                    // Delicate top glass rim inside icon
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color.White.copy(alpha = sheenAlpha * 0.75f),
                                Color.Transparent,
                            ),
                            startY = 0f,
                            endY = size.height * 0.16f,
                        ),
                    )
                }
            }
        }

        // Focused label underneath — strictly visible only for focused tile in Grid mode (Attachment 2)
        if (showLabelWhenFocused) {
            AnimatedVisibility(
                visible = isFocused,
                enter = fadeIn(tween(180)) + slideInVertically(
                    spring(dampingRatio = 0.78f, stiffness = 420f),
                ) { -it / 2 },
                exit = fadeOut(tween(120)) + slideOutVertically { -it / 3 },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .offset(y = 26.dp),
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp,
                        shadow = Shadow(
                            color = Color.Black.copy(alpha = 0.42f),
                            offset = Offset(0f, 2f),
                            blurRadius = 6f,
                        ),
                    ),
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(horizontal = 4.dp),
                )
            }
        }
    }
}
