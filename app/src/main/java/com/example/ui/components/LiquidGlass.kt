package com.example.ui.components

import android.os.Build
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * tvOS 26 Liquid Glass container mimicking translucent refractive glass,
 * specular top/bottom rim highlights, and subtle ambient edge luminescence.
 */
@Composable
fun LiquidGlassDock(
    cornerRadius: Dp = 36.dp,
    tintAlpha: Float = 0.22f,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .shadow(
                elevation = 28.dp,
                shape = shape,
                ambientColor = Color.Black.copy(alpha = 0.48f),
                spotColor = Color.Black.copy(alpha = 0.56f),
            )
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = tintAlpha + 0.08f),
                        Color(0xFF9C8463).copy(alpha = tintAlpha),
                        Color.Black.copy(alpha = 0.16f),
                    ),
                ),
            )
            .border(
                width = 1.2.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.65f),
                        Color.White.copy(alpha = 0.18f),
                        Color.White.copy(alpha = 0.42f),
                    ),
                ),
                shape = shape,
            ),
    ) {
        // Subtle refractive inner specular band matching tvOS 26 Liquid Glass
        Canvas(modifier = Modifier.matchParentSize()) {
            val cr = cornerRadius.toPx()
            drawRoundRect(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.30f),
                        Color.Transparent,
                        Color.Transparent,
                        Color.White.copy(alpha = 0.14f),
                    ),
                ),
                cornerRadius = CornerRadius(cr, cr),
            )
            // Soft horizontal caustic highlight inside top edge
            drawRoundRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color.Transparent,
                        Color.White.copy(alpha = 0.28f),
                        Color.White.copy(alpha = 0.10f),
                        Color.Transparent,
                    ),
                ),
                topLeft = Offset(cr * 0.4f, 1.5f),
                size = Size(size.width - cr * 0.8f, 3.5f),
                cornerRadius = CornerRadius(4f, 4f),
            )
            // Subtle inner dark depth border for lens thickness
            drawRoundRect(
                color = Color.Black.copy(alpha = 0.12f),
                topLeft = Offset(3f, 3f),
                size = Size(size.width - 6f, size.height - 6f),
                cornerRadius = CornerRadius(cr - 2f, cr - 2f),
                style = Stroke(width = 2.dp.toPx()),
            )
        }
        content()
    }
}

/**
 * Soft frosted translucent shelf dock seen around Row 0 in the Expanded App Grid (Attachment 2).
 */
@Composable
fun FrostedGridShelf(
    cornerRadius: Dp = 32.dp,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    val shape = RoundedCornerShape(cornerRadius)
    Box(
        modifier = modifier
            .shadow(
                elevation = 10.dp,
                shape = shape,
                ambientColor = Color.White.copy(alpha = 0.20f),
                spotColor = Color.Black.copy(alpha = 0.08f),
            )
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.30f),
                        Color.White.copy(alpha = 0.16f),
                    ),
                ),
            )
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.50f),
                        Color.White.copy(alpha = 0.14f),
                    ),
                ),
                shape = shape,
            ),
        content = content,
    )
}

/**
 * Reusable blur modifier that gracefully uses native RenderEffect blur on Android 12+ (API 31+)
 * and clean alpha dimming on older versions.
 */
fun Modifier.optionalBlur(radius: Dp): Modifier =
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && radius > 0.dp) {
        this.blur(radius)
    } else {
        this
    }
