package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.InterFontFamily
import com.example.ui.theme.OutfitFontFamily

@Composable
internal fun FavoritesFolderIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF3F5F7))
            .padding(8.dp),
        contentAlignment = Alignment.TopStart,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(0.30f)
                .aspectRatio(1.45f)
                .clip(RoundedCornerShape(4.dp))
                .background(
                    Brush.linearGradient(
                        listOf(Color(0xFF499E3C), Color(0xFF2E7D32)),
                    ),
                ),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(width = 10.dp, height = 6.dp)
                    .clip(RoundedCornerShape(2.dp))
                    .background(Color(0xFFCB6E3D)),
            )
        }
    }
}

@Composable
internal fun ChannelsFolderIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF2F5F7))
            .padding(horizontal = 8.dp, vertical = 7.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f),
                horizontalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                MiniBadge("BBC", Color(0xFF4D1A66), Color.White, Modifier.weight(1f))
                MiniBadge("5", Color(0xFF1F2429), Color(0xFFF4D04A), Modifier.weight(1f))
                MiniBadge("itvX", Color(0xFFD8F65E), Color(0xFF0A2417), Modifier.weight(1f))
            }
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f),
                horizontalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                MiniBadge("sky", Color(0xFF0C6875), Color.White, Modifier.weight(1f))
                MiniBadge("NOW", Color(0xFF12312A), Color(0xFF83F2B3), Modifier.weight(1f))
                MiniBadge("4", Color(0xFFBFF58E), Color(0xFF132613), Modifier.weight(1f))
            }
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f),
                horizontalArrangement = Arrangement.spacedBy(3.dp),
            ) {
                MiniBadge("P+", Color(0xFF0E68E6), Color.White, Modifier.weight(1f))
                Spacer(modifier = Modifier.weight(1f))
                Spacer(modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
internal fun MediaFolderIcon(modifier: Modifier) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF2F5F7))
            .padding(horizontal = 8.dp, vertical = 8.dp),
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                MiniBadge("▶", Color(0xFFFF8C3A), Color.White, Modifier.weight(1f))
                MiniBadge("HD", Color(0xFFD93F58), Color.White, Modifier.weight(1f))
                MiniBadge("tv", Color(0xFF8E39A8), Color.White, Modifier.weight(1f))
            }
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                MiniBadge("●", Color(0xFF2196F3), Color.White, Modifier.weight(1f))
                MiniBadge("♪", Color(0xFF9C47E0), Color.White, Modifier.weight(1f))
                MiniBadge("⌕", Color(0xFF7B808A), Color.White, Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.weight(0.55f))
        }
    }
}

@Composable
private fun MiniBadge(
    text: String,
    bg: Color,
    fg: Color,
    modifier: Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(3.5.dp))
            .background(bg),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            fontFamily = InterFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 6.sp,
            maxLines = 1,
            color = fg,
        )
    }
}

@Composable
internal fun SpeedtestIcon(modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF13192D), Color(0xFF0A0D18)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Canvas(modifier = Modifier.size(width = h * 0.50f, height = h * 0.34f)) {
                val w = size.width
                val ch = size.height
                drawArc(
                    color = Color.White,
                    startAngle = 145f,
                    sweepAngle = 250f,
                    useCenter = false,
                    topLeft = Offset(w * 0.14f, ch * 0.10f),
                    size = Size(w * 0.72f, w * 0.72f),
                    style = Stroke(width = w * 0.10f, cap = StrokeCap.Round),
                )
                drawLine(
                    color = Color(0xFF42F5FF),
                    start = Offset(w * 0.50f, ch * 0.72f),
                    end = Offset(w * 0.70f, ch * 0.36f),
                    strokeWidth = w * 0.08f,
                    cap = StrokeCap.Round,
                )
            }
            Text(
                text = "SPEEDTEST",
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = (h.value * 0.135f).sp,
                letterSpacing = 0.6.sp,
                color = Color.White,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
internal fun JustWatchIcon(modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(Color(0xFF221F12), Color(0xFF080A0D)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Canvas(modifier = Modifier.size(h * 0.17f)) {
                val play = Path().apply {
                    moveTo(0f, 0f)
                    lineTo(size.width, size.height / 2f)
                    lineTo(0f, size.height)
                    close()
                }
                drawPath(play, color = Color(0xFFF3C829))
            }
            Text(
                text = "JustWatch",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = (h.value * 0.18f).sp,
                color = Color(0xFFF3C829),
            )
        }
    }
}

@Composable
internal fun VidflowIcon(modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF090A0B)),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Canvas(modifier = Modifier.size(h * 0.22f)) {
                val top = Path().apply {
                    moveTo(0f, size.height * 0.12f)
                    lineTo(size.width * 0.96f, size.height * 0.50f)
                    lineTo(size.width * 0.34f, size.height * 0.50f)
                    close()
                }
                val bot = Path().apply {
                    moveTo(size.width * 0.18f, size.height * 0.56f)
                    lineTo(size.width * 0.88f, size.height * 0.56f)
                    lineTo(size.width * 0.06f, size.height * 0.92f)
                    close()
                }
                drawPath(top, color = Color(0xFFE0B446))
                drawPath(bot, color = Color(0xFFB38625))
            }
            Text(
                text = "vidflow",
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = (h.value * 0.205f).sp,
                color = Color.White,
            )
        }
    }
}

@Composable
internal fun DiscoveryPlusIcon(modifier: Modifier) {
    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF13151B), Color(0xFF06070A)),
                ),
            ),
        contentAlignment = Alignment.Center,
    ) {
        val h = maxHeight
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Canvas(modifier = Modifier.size(width = h * 0.44f, height = h * 0.36f)) {
                val w = size.width
                val ch = size.height
                drawCircle(
                    brush = Brush.sweepGradient(
                        colors = listOf(
                            Color(0xFF288CFF),
                            Color(0xFF693BFF),
                            Color(0xFFFF3A75),
                            Color(0xFFFFC13B),
                            Color(0xFF22E5B4),
                            Color(0xFF288CFF),
                        ),
                    ),
                    radius = ch * 0.48f,
                    center = Offset(w * 0.54f, ch * 0.50f),
                )
                drawRect(
                    color = Color.White,
                    topLeft = Offset(w * 0.20f, ch * 0.04f),
                    size = Size(w * 0.14f, ch * 0.92f),
                )
            }
            Text(
                text = "discovery+",
                fontFamily = InterFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = (h.value * 0.17f).sp,
                color = Color.White,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}
