package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.TvAppId
import com.example.ui.theme.InterFontFamily
import com.example.ui.theme.OutfitFontFamily
import kotlin.math.cos
import kotlin.math.sin

/**
 * Renders razor-sharp vector/Compose artwork for every TV app icon.
 * [iridescentAppleTv] toggles the subtle pastel rainbow glass Apple logo shown on the Hero Dock.
 */
@Composable
fun TvAppIconArt(
    appId: TvAppId,
    iridescentAppleTv: Boolean = false,
    modifier: Modifier = Modifier,
) {
    when (appId) {
        TvAppId.APPLE_TV -> AppleTvIcon(iridescent = iridescentAppleTv, modifier = modifier)
        TvAppId.ARCADE -> ArcadeIcon(modifier = modifier)
        TvAppId.FITNESS -> FitnessIcon(modifier = modifier)
        TvAppId.FACETIME -> FaceTimeIcon(modifier = modifier)
        TvAppId.MUSIC -> MusicIcon(modifier = modifier)
        TvAppId.HBO_MAX -> HboMaxIcon(modifier = modifier)
        TvAppId.NETFLIX -> NetflixIcon(modifier = modifier)
        TvAppId.YOUTUBE -> YouTubeIcon(modifier = modifier)
        TvAppId.PRIME_VIDEO -> PrimeVideoIcon(modifier = modifier)
        TvAppId.SETTINGS -> SettingsIcon(modifier = modifier)
        TvAppId.APP_STORE -> AppStoreIcon(modifier = modifier)
        TvAppId.FOLDER_FAVORITES -> FavoritesFolderIcon(modifier = modifier)
        TvAppId.SPOTIFY -> SpotifyIcon(modifier = modifier)
        TvAppId.FOLDER_CHANNELS -> ChannelsFolderIcon(modifier = modifier)
        TvAppId.PHOTOS -> PhotosIcon(modifier = modifier)
        TvAppId.FOLDER_MEDIA -> MediaFolderIcon(modifier = modifier)
        TvAppId.SPEEDTEST -> SpeedtestIcon(modifier = modifier)
        TvAppId.JUSTWATCH -> JustWatchIcon(modifier = modifier)
        TvAppId.VIDFLOW -> VidflowIcon(modifier = modifier)
        TvAppId.LES_MILLS -> LesMillsIcon(modifier = modifier)
        TvAppId.DISCOVERY_PLUS -> DiscoveryPlusIcon(modifier = modifier)
    }
}

@Composable
private fun AppleTvIcon(iridescent: Boolean, modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF202226), Color(0xFF0A0B0D), Color(0xFF030304)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Canvas(modifier = Modifier.size(width = h * 0.40f, height = h * 0.46f)) {
                val w = size.width
                val ch = size.height
                val sx = w / 100f
                val sy = ch / 118f
                val appleBody = Path().apply {
                    moveTo(78.2f * sx, 62.5f * sy)
                    cubicTo(78.0f * sx, 48.2f * sy, 89.9f * sx, 41.1f * sy, 90.4f * sx, 40.7f * sy)
                    cubicTo(83.7f * sx, 30.9f * sy, 73.3f * sx, 29.6f * sy, 69.6f * sx, 29.4f * sy)
                    cubicTo(60.8f * sx, 28.5f * sy, 52.3f * sx, 34.7f * sy, 47.8f * sx, 34.7f * sy)
                    cubicTo(43.2f * sx, 34.7f * sy, 36.2f * sx, 29.5f * sy, 28.7f * sx, 29.7f * sy)
                    cubicTo(19.0f * sx, 29.8f * sy, 10.0f * sx, 35.4f * sy, 5.1f * sx, 44.1f * sy)
                    cubicTo(-5.1f * sx, 61.9f * sy, 2.5f * sx, 88.2f * sy, 12.4f * sx, 102.6f * sy)
                    cubicTo(17.2f * sx, 109.6f * sy, 23.0f * sx, 117.5f * sy, 30.5f * sx, 117.2f * sy)
                    cubicTo(37.8f * sx, 116.9f * sy, 40.6f * sx, 112.5f * sy, 49.4f * sx, 112.5f * sy)
                    cubicTo(58.2f * sx, 112.5f * sy, 60.7f * sx, 117.2f * sy, 68.3f * sx, 117.0f * sy)
                    cubicTo(76.1f * sx, 116.9f * sy, 81.1f * sx, 109.9f * sy, 85.9f * sx, 102.9f * sy)
                    cubicTo(91.5f * sx, 94.7f * sy, 93.8f * sx, 86.8f * sy, 93.9f * sx, 86.4f * sy)
                    cubicTo(93.7f * sx, 86.3f * sy, 78.4f * sx, 80.5f * sy, 78.2f * sx, 62.5f * sy)
                    close()
                }
                val leaf = Path().apply {
                    moveTo(64.5f * sx, 20.6f * sy)
                    cubicTo(68.5f * sx, 15.7f * sy, 71.2f * sx, 9.0f * sy, 70.5f * sx, 2.2f * sy)
                    cubicTo(64.7f * sx, 2.4f * sy, 57.5f * sx, 6.1f * sy, 53.3f * sx, 11.0f * sy)
                    cubicTo(49.6f * sx, 15.3f * sy, 46.3f * sx, 22.1f * sy, 47.2f * sx, 28.8f * sy)
                    cubicTo(53.7f * sx, 29.3f * sy, 60.4f * sx, 25.5f * sy, 64.5f * sx, 20.6f * sy)
                    close()
                }
                val brush = if (iridescent) {
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFFFFFFFF),
                            Color(0xFFB5ECFF),
                            Color(0xFFD8B8FF),
                            Color(0xFFFFC1CE),
                            Color(0xFFFFEAB5),
                        ),
                        start = Offset(0f, 0f),
                        end = Offset(w, ch),
                    )
                } else {
                    Brush.linearGradient(colors = listOf(Color.White, Color(0xFFF0F2F6)))
                }
                drawPath(appleBody, brush = brush)
                drawPath(leaf, brush = brush)
            }
            Text(
                text = "tv",
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Medium,
                fontSize = (h.value * 0.44f).sp,
                letterSpacing = (-0.8).sp,
                color = Color.White,
                modifier = Modifier.padding(start = 1.dp, top = h * 0.03f),
            )
        }
    }
}

@Composable
private fun ArcadeIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFFFF5A42), Color(0xFFFF242B), Color(0xFFEA1925)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.68f)) {
            val w = size.width
            val h = size.height
            val cx = w * 0.5f
            val cy = h * 0.62f

            // Base shadow slab
            val baseBottom = Path().apply {
                moveTo(cx, cy + h * 0.27f)
                lineTo(cx + w * 0.36f, cy + h * 0.06f)
                lineTo(cx + w * 0.36f, cy - h * 0.02f)
                lineTo(cx, cy + h * 0.19f)
                lineTo(cx - w * 0.36f, cy - h * 0.02f)
                lineTo(cx - w * 0.36f, cy + h * 0.06f)
                close()
            }
            drawPath(
                path = baseBottom,
                brush = Brush.horizontalGradient(
                    listOf(Color(0xFFFFCBD1), Color(0xFFFFE5E8), Color(0xFFF3B2BA)),
                ),
            )

            // Base top diamond
            val baseTop = Path().apply {
                moveTo(cx, cy - h * 0.22f)
                lineTo(cx + w * 0.36f, cy - h * 0.02f)
                lineTo(cx, cy + h * 0.19f)
                lineTo(cx - w * 0.36f, cy - h * 0.02f)
                close()
            }
            drawPath(
                path = baseTop,
                brush = Brush.linearGradient(
                    colors = listOf(Color.White, Color(0xFFFFEFF1)),
                ),
            )

            // Small arcade button
            drawOval(
                color = Color(0xFFFF3A43),
                topLeft = Offset(cx + w * 0.10f, cy - h * 0.02f),
                size = Size(w * 0.11f, h * 0.07f),
            )

            // Stick collar
            drawOval(
                color = Color(0xFFE6C5CA),
                topLeft = Offset(cx - w * 0.10f, cy - h * 0.08f),
                size = Size(w * 0.20f, h * 0.12f),
            )

            // Stick shaft
            drawLine(
                color = Color(0xFFFFFFFF),
                start = Offset(cx, cy - h * 0.02f),
                end = Offset(cx, cy - h * 0.28f),
                strokeWidth = w * 0.075f,
                cap = StrokeCap.Round,
            )

            // Glossy red-white joystick ball top
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFFFFFFFF), Color(0xFFFFE1E4), Color(0xFFE5A4AD)),
                    center = Offset(cx - w * 0.04f, cy - h * 0.34f),
                    radius = w * 0.16f,
                ),
                radius = w * 0.135f,
                center = Offset(cx, cy - h * 0.31f),
            )
        }
    }
}

@Composable
private fun FitnessIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF212429), Color(0xFF0B0C0E), Color(0xFF060607)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.72f)) {
            val dim = minOf(size.width, size.height)
            val center = Offset(size.width / 2f, size.height / 2f)
            val strokeW = dim * 0.13f
            val rings = listOf(
                Triple(dim * 0.44f, Color(0xFFFA114F), Color(0xFFFF4D7D)),
                Triple(dim * 0.295f, Color(0xFF92E82A), Color(0xFFC0FF33)),
                Triple(dim * 0.15f, Color(0xFF00DCE8), Color(0xFF29F7FF)),
            )
            rings.forEachIndexed { idx, (radius, c1, c2) ->
                val topLeft = Offset(center.x - radius, center.y - radius)
                val ringSize = Size(radius * 2, radius * 2)
                drawArc(
                    color = c1.copy(alpha = 0.24f),
                    startAngle = 0f,
                    sweepAngle = 360f,
                    useCenter = false,
                    topLeft = topLeft,
                    size = ringSize,
                    style = Stroke(width = strokeW),
                )
                drawArc(
                    brush = Brush.sweepGradient(
                        colors = listOf(c1, c2, c1),
                        center = center,
                    ),
                    startAngle = -90f,
                    sweepAngle = when (idx) {
                        0 -> 305f
                        1 -> 265f
                        else -> 225f
                    },
                    useCenter = false,
                    topLeft = topLeft,
                    size = ringSize,
                    style = Stroke(width = strokeW, cap = StrokeCap.Round),
                )
            }
        }
    }
}

@Composable
private fun FaceTimeIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF63F972), Color(0xFF28CE44)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.56f)) {
            val w = size.width
            val h = size.height
            drawRoundRect(
                color = Color.White,
                topLeft = Offset(0f, h * 0.14f),
                size = Size(w * 0.67f, h * 0.72f),
                cornerRadius = CornerRadius(h * 0.17f, h * 0.17f),
            )
            val lens = Path().apply {
                moveTo(w * 0.72f, h * 0.37f)
                lineTo(w * 0.94f, h * 0.20f)
                quadraticTo(w, h * 0.18f, w, h * 0.25f)
                lineTo(w, h * 0.75f)
                quadraticTo(w, h * 0.82f, w * 0.94f, h * 0.80f)
                lineTo(w * 0.72f, h * 0.63f)
                close()
            }
            drawPath(lens, color = Color.White)
        }
    }
}

@Composable
private fun MusicIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFFC6073), Color(0xFFFA233B)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.58f)) {
            val w = size.width
            val h = size.height
            // Left note head
            drawOval(
                color = Color.White,
                topLeft = Offset(w * 0.10f, h * 0.68f),
                size = Size(w * 0.28f, h * 0.22f),
            )
            // Right note head
            drawOval(
                color = Color.White,
                topLeft = Offset(w * 0.60f, h * 0.58f),
                size = Size(w * 0.28f, h * 0.22f),
            )
            // Left stem
            drawRoundRect(
                color = Color.White,
                topLeft = Offset(w * 0.31f, h * 0.16f),
                size = Size(w * 0.085f, h * 0.62f),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
            )
            // Right stem
            drawRoundRect(
                color = Color.White,
                topLeft = Offset(w * 0.81f, h * 0.05f),
                size = Size(w * 0.085f, h * 0.63f),
                cornerRadius = CornerRadius(w * 0.03f, w * 0.03f),
            )
            // Top beam
            val beam = Path().apply {
                moveTo(w * 0.31f, h * 0.16f)
                lineTo(w * 0.895f, h * 0.04f)
                lineTo(w * 0.895f, h * 0.21f)
                lineTo(w * 0.31f, h * 0.33f)
                close()
            }
            drawPath(beam, color = Color.White)
        }
    }
}

@Composable
private fun HboMaxIcon(modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF1A2230), Color(0xFF0C1018), Color(0xFF182236)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "HBO",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.ExtraBold,
                fontSize = (h.value * 0.29f).sp,
                lineHeight = (h.value * 0.27f).sp,
                letterSpacing = (-0.5).sp,
                color = Color.White,
            )
            Text(
                text = "max",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = (h.value * 0.26f).sp,
                lineHeight = (h.value * 0.24f).sp,
                color = Color.White,
            )
        }
    }
}

@Composable
private fun SpotifyIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(0xFF1A1B1D), Color(0xFF0A0B0C)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.66f)) {
            val dim = minOf(size.width, size.height)
            val center = Offset(size.width / 2f, size.height / 2f)
            val r = dim / 2f

            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFF42F570), Color(0xFF28DE5A), Color(0xFF1ED050)),
                    center = Offset(center.x, center.y - r * 0.2f),
                    radius = r * 1.1f,
                ),
                radius = r,
                center = center,
            )

            // Three iconic tilted Spotify soundwave arcs
            rotate(degrees = 7f, pivot = center) {
                val topArc = Path().apply {
                    moveTo(center.x - r * 0.54f, center.y - r * 0.22f)
                    quadraticTo(center.x, center.y - r * 0.42f, center.x + r * 0.58f, center.y - r * 0.16f)
                }
                drawPath(
                    path = topArc,
                    color = Color(0xFF0A0B0C),
                    style = Stroke(width = r * 0.165f, cap = StrokeCap.Round),
                )

                val midArc = Path().apply {
                    moveTo(center.x - r * 0.48f, center.y + r * 0.08f)
                    quadraticTo(center.x, center.y - r * 0.09f, center.x + r * 0.50f, center.y + r * 0.13f)
                }
                drawPath(
                    path = midArc,
                    color = Color(0xFF0A0B0C),
                    style = Stroke(width = r * 0.145f, cap = StrokeCap.Round),
                )

                val botArc = Path().apply {
                    moveTo(center.x - r * 0.40f, center.y + r * 0.35f)
                    quadraticTo(center.x, center.y + r * 0.21f, center.x + r * 0.41f, center.y + r * 0.39f)
                }
                drawPath(
                    path = botArc,
                    color = Color(0xFF0A0B0C),
                    style = Stroke(width = r * 0.125f, cap = StrokeCap.Round),
                )
            }
        }
    }
}

@Composable
private fun PhotosIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.68f)) {
            val dim = minOf(size.width, size.height)
            val center = Offset(size.width / 2f, size.height / 2f)
            val colors = listOf(
                Color(0xFFFFB400), // top-right-ish yellow/orange
                Color(0xFFFF6D1F),
                Color(0xFFFF3A4F),
                Color(0xFFC14BFF),
                Color(0xFF3E6CFF),
                Color(0xFF28B5F5),
                Color(0xFF3CD16A),
                Color(0xFFB3DF2E),
            )
            val petalW = dim * 0.28f
            val petalH = dim * 0.44f
            colors.forEachIndexed { i, color ->
                rotate(degrees = i * 45f, pivot = center) {
                    translate(left = center.x - petalW / 2f, top = center.y - petalH * 1.04f) {
                        drawRoundRect(
                            color = color.copy(alpha = 0.78f),
                            size = Size(petalW, petalH),
                            cornerRadius = CornerRadius(petalW / 2f, petalW / 2f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFFC9CDD4), Color(0xFF9EA4AE), Color(0xFF888F9A)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.72f)) {
            val dim = minOf(size.width, size.height)
            val center = Offset(size.width / 2f, size.height / 2f)
            val r = dim / 2f

            // Outer ring
            drawCircle(color = Color(0xFF22252A), radius = r * 0.96f, center = center, style = Stroke(width = r * 0.08f))
            // Tick notches around outer ring
            for (deg in 0 until 360 step 10) {
                val rad = Math.toRadians(deg.toDouble())
                val innerR = if (deg % 30 == 0) r * 0.76f else r * 0.84f
                val outerR = r * 0.93f
                drawLine(
                    color = Color(0xFF2A2E34),
                    start = Offset(center.x + (cos(rad) * innerR).toFloat(), center.y + (sin(rad) * innerR).toFloat()),
                    end = Offset(center.x + (cos(rad) * outerR).toFloat(), center.y + (sin(rad) * outerR).toFloat()),
                    strokeWidth = if (deg % 30 == 0) r * 0.055f else r * 0.03f,
                )
            }
            // Middle dark groove
            drawCircle(color = Color(0xFF22252A), radius = r * 0.66f, center = center, style = Stroke(width = r * 0.14f))
            // Three radial spokes
            for (deg in listOf(-90, 30, 150)) {
                val rad = Math.toRadians(deg.toDouble())
                drawLine(
                    color = Color(0xFF22252A),
                    start = Offset(center.x + (cos(rad) * r * 0.25f).toFloat(), center.y + (sin(rad) * r * 0.25f).toFloat()),
                    end = Offset(center.x + (cos(rad) * r * 0.66f).toFloat(), center.y + (sin(rad) * r * 0.66f).toFloat()),
                    strokeWidth = r * 0.11f,
                )
            }
            // Metallic inner hub
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(Color(0xFFB5BAC2), Color(0xFF7B818C)),
                    center = center,
                    radius = r * 0.30f,
                ),
                radius = r * 0.26f,
                center = center,
            )
            drawCircle(color = Color(0xFF22252A), radius = r * 0.26f, center = center, style = Stroke(width = r * 0.07f))
        }
    }
}

@Composable
private fun AppStoreIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF33A3FA), Color(0xFF1C5DE0)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize(0.56f)) {
            val w = size.width
            val h = size.height
            val stroke = w * 0.135f
            // Left bar
            drawLine(
                color = Color.White,
                start = Offset(w * 0.56f, h * 0.10f),
                end = Offset(w * 0.16f, h * 0.88f),
                strokeWidth = stroke,
                cap = StrokeCap.Round,
            )
            // Right bar
            drawLine(
                color = Color.White,
                start = Offset(w * 0.44f, h * 0.10f),
                end = Offset(w * 0.84f, h * 0.88f),
                strokeWidth = stroke,
                cap = StrokeCap.Round,
            )
            // Horizontal bar
            drawLine(
                color = Color.White,
                start = Offset(w * 0.10f, h * 0.66f),
                end = Offset(w * 0.90f, h * 0.66f),
                strokeWidth = stroke,
                cap = StrokeCap.Round,
            )
        }
    }
}

@Composable
private fun NetflixIcon(modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Text(
            text = "NETFLIX",
            fontFamily = OutfitFontFamily,
            fontWeight = FontWeight.ExtraBold,
            fontSize = (h.value * 0.31f).sp,
            letterSpacing = 0.6.sp,
            color = Color(0xFFE50914),
        )
    }
}

@Composable
private fun YouTubeIcon(modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Canvas(modifier = Modifier.size(width = h * 0.36f, height = h * 0.25f)) {
                drawRoundRect(
                    color = Color(0xFFFF0000),
                    cornerRadius = CornerRadius(size.height * 0.26f, size.height * 0.26f),
                )
                val tri = Path().apply {
                    moveTo(size.width * 0.40f, size.height * 0.28f)
                    lineTo(size.width * 0.70f, size.height * 0.50f)
                    lineTo(size.width * 0.40f, size.height * 0.72f)
                    close()
                }
                drawPath(tri, color = Color.White)
            }
            Text(
                text = "YouTube",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = (h.value * 0.23f).sp,
                letterSpacing = (-0.6).sp,
                color = Color(0xFF1F1F1F),
            )
        }
    }
}

@Composable
private fun PrimeVideoIcon(modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF31AEF6), Color(0xFF1C8EE8)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "prime video",
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = (h.value * 0.19f).sp,
                letterSpacing = (-0.4).sp,
                color = Color(0xFF0A1D33),
            )
            Canvas(modifier = Modifier.size(width = h * 0.65f, height = h * 0.16f)) {
                val smile = Path().apply {
                    moveTo(size.width * 0.10f, size.height * 0.25f)
                    quadraticTo(size.width * 0.50f, size.height * 1.15f, size.width * 0.86f, size.height * 0.28f)
                }
                drawPath(
                    path = smile,
                    color = Color(0xFF0A1D33),
                    style = Stroke(width = size.height * 0.26f, cap = StrokeCap.Round),
                )
                val arrow = Path().apply {
                    moveTo(size.width * 0.74f, size.height * 0.18f)
                    lineTo(size.width * 0.90f, size.height * 0.24f)
                    lineTo(size.width * 0.84f, size.height * 0.64f)
                }
                drawPath(
                    path = arrow,
                    color = Color(0xFF0A1D33),
                    style = Stroke(width = size.height * 0.20f, cap = StrokeCap.Round, join = StrokeJoin.Round),
                )
            }
        }
    }
}

@Composable
private fun LesMillsIcon(modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF0E0E10)),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "LesMILLS",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.ExtraBold,
                fontStyle = FontStyle.Italic,
                fontSize = (h.value * 0.21f).sp,
                color = Color.White,
            )
            Text(
                text = "ONDEMAND",
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = (h.value * 0.105f).sp,
                letterSpacing = 0.8.sp,
                color = Color(0xFFDADADA),
            )
        }
    }
}
