package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.HeroShowcase
import com.example.model.TvCatalog
import com.example.ui.components.LiquidGlassDock
import com.example.ui.components.ParallaxTvTile
import com.example.ui.components.optionalBlur
import com.example.ui.theme.InterFontFamily
import com.example.ui.theme.OutfitFontFamily
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HeroHomeScreen(
    activeHero: HeroShowcase,
    focusedDockIndex: Int,
    useLiveClock: Boolean,
    transitionProgress: Float,
    tiltX: Float,
    tiltY: Float,
    onDockItemClick: (Int) -> Unit,
    onExpandGridClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val heroAlpha = (1f - transitionProgress * 1.15f).coerceIn(0f, 1f)
    val heroScale = 1f + transitionProgress * 0.10f
    val blurDp = (transitionProgress * 22f).dp

    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
    ) {
        val screenH = maxHeight
        val screenW = maxWidth
        val isCompactH = screenH < 480.dp

        // Full-bleed cinematic hero artwork with smooth crossfade
        AnimatedContent(
            targetState = activeHero,
            transitionSpec = { fadeIn(tween(460)) togetherWith fadeOut(tween(420)) },
            label = "heroArtwork",
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = heroScale
                    scaleY = heroScale
                    translationY = -transitionProgress * 90f
                    alpha = heroAlpha
                }
                .optionalBlur(blurDp),
        ) { showcase ->
            val previewPainter = if (LocalInspectionMode.current) {
                painterResource(showcase.backdropRes)
            } else {
                null
            }
            Box(modifier = Modifier.fillMaxSize()) {
                AsyncImage(
                    model = showcase.backdropRes,
                    contentDescription = stringResource(R.string.cd_hero_backdrop),
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                // Gentle top-left legibility vignette & subtle bottom dock grounding shadow
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.radialGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.24f),
                                    Color.Transparent,
                                ),
                                center = Offset(0f, 0f),
                                radius = 780f,
                            ),
                        ),
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    Color.Transparent,
                                    Color.Black.copy(alpha = 0.18f),
                                    Color.Black.copy(alpha = 0.42f),
                                ),
                            ),
                        ),
                )
            }
        }

        // Foreground HUD & Liquid Glass Dock
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .graphicsLayer {
                    alpha = (1f - transitionProgress * 1.4f).coerceIn(0f, 1f)
                },
        ) {
            // Top bar: Hero Title Lockup (left) & Frosted 9:41 AM Profile Pill (right)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(
                        horizontal = (screenW * 0.036f).coerceIn(20.dp, 48.dp),
                        vertical = if (isCompactH) 14.dp else 26.dp,
                    )
                    .graphicsLayer {
                        translationY = -transitionProgress * 64f
                    },
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top,
            ) {
                AnimatedContent(
                    targetState = activeHero,
                    transitionSpec = { fadeIn(tween(340)) togetherWith fadeOut(tween(240)) },
                    label = "heroTitle",
                ) { showcase ->
                    HeroTitleLockup(
                        overline = stringResource(showcase.overlineRes),
                        title = stringResource(showcase.titleRes),
                        isChiefStyle = showcase.showChiefLogoStyle,
                        compact = isCompactH,
                    )
                }

                StatusTimeProfilePill(
                    useLiveClock = useLiveClock,
                    compact = isCompactH,
                    onClick = onProfileClick,
                )
            }

            // Bottom section: Up chevron + Liquid Glass Dock + Peeking Colorful Row
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .graphicsLayer {
                        translationY = -transitionProgress * (size.height * 0.55f)
                    },
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // Subtle centered chevron above dock — tapping glides into Expanded App Grid
                Box(
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .size(width = 72.dp, height = 48.dp)
                        .clip(RoundedCornerShape(24.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onExpandGridClick,
                        )
                        .testTag("hero_expand_chevron"),
                    contentAlignment = Alignment.BottomCenter,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.KeyboardArrowUp,
                        contentDescription = stringResource(R.string.cd_expand_grid),
                        tint = Color.White.copy(alpha = 0.85f),
                        modifier = Modifier
                            .padding(bottom = 4.dp)
                            .size(22.dp),
                    )
                }

                // tvOS 26 Liquid Glass Dock Capsule
                LiquidGlassDock(
                    cornerRadius = if (isCompactH) 24.dp else 36.dp,
                    tintAlpha = 0.22f,
                    modifier = Modifier
                        .fillMaxWidth(0.955f)
                        .padding(bottom = if (isCompactH) 4.dp else 8.dp),
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = if (isCompactH) 12.dp else 18.dp,
                                vertical = if (isCompactH) 10.dp else 15.dp,
                            ),
                        horizontalArrangement = Arrangement.spacedBy(if (isCompactH) 10.dp else 16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        TvCatalog.heroDockApps.forEachIndexed { index, app ->
                            ParallaxTvTile(
                                item = app,
                                isFocused = index == focusedDockIndex,
                                showLabelWhenFocused = false,
                                focusedScale = 1.11f,
                                cornerRadius = if (isCompactH) 13.dp else 18.dp,
                                iridescentAppleTv = true,
                                tiltX = tiltX,
                                tiltY = tiltY,
                                onClick = { onDockItemClick(index) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }

                // Peeking top strip of the colorful next row (matches Attachment 1 exactly!)
                Row(
                    modifier = Modifier
                        .fillMaxWidth(0.91f)
                        .minimumInteractiveComponentSize()
                        .height(if (isCompactH) 12.dp else 18.dp)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onExpandGridClick,
                        )
                        .testTag("hero_peeking_row"),
                    horizontalArrangement = Arrangement.spacedBy(if (isCompactH) 12.dp else 20.dp),
                ) {
                    TvCatalog.peekingRowColors.forEach { peekColor ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(if (isCompactH) 24.dp else 32.dp)
                                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(peekColor, peekColor.copy(alpha = 0.80f)),
                                    ),
                                ),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroTitleLockup(
    overline: String,
    title: String,
    isChiefStyle: Boolean,
    compact: Boolean,
) {
    val textShadow = Shadow(
        color = Color.Black.copy(alpha = 0.45f),
        offset = Offset(0f, 3f),
        blurRadius = 12f,
    )
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = overline,
            style = TextStyle(
                fontFamily = OutfitFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = if (compact) 11.sp else 16.sp,
                letterSpacing = if (compact) 3.5.sp else 5.5.sp,
                shadow = textShadow,
            ),
            color = Color.White.copy(alpha = 0.96f),
        )
        Spacer(modifier = Modifier.height(if (compact) 0.dp else 2.dp))
        if (isChiefStyle) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(if (compact) 5.dp else 8.dp),
            ) {
                Text(
                    text = "CHIEF",
                    style = TextStyle(
                        fontFamily = OutfitFontFamily,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = if (compact) 28.sp else 46.sp,
                        letterSpacing = 1.sp,
                        shadow = textShadow,
                    ),
                    color = Color.White,
                )
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "OF",
                        style = TextStyle(
                            fontFamily = OutfitFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = if (compact) 13.sp else 20.sp,
                            shadow = textShadow,
                        ),
                        color = Color.White,
                    )
                    // Three tiny Polynesian geometric triangles echoing the Chief of War title logo
                    Canvas(modifier = Modifier.size(width = if (compact) 18.dp else 26.dp, height = if (compact) 5.dp else 7.dp)) {
                        val triW = size.width / 3f
                        for (i in 0 until 3) {
                            val sx = i * triW
                            val p = Path().apply {
                                moveTo(sx + triW * 0.5f, 0f)
                                lineTo(sx + triW * 0.9f, size.height)
                                lineTo(sx + triW * 0.1f, size.height)
                                close()
                            }
                            drawPath(p, color = Color.White)
                        }
                    }
                }
                Text(
                    text = "WAR",
                    style = TextStyle(
                        fontFamily = OutfitFontFamily,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = if (compact) 28.sp else 46.sp,
                        letterSpacing = 1.sp,
                        shadow = textShadow,
                    ),
                    color = Color.White,
                )
            }
        } else {
            Text(
                text = title,
                style = TextStyle(
                    fontFamily = OutfitFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = if (compact) 28.sp else 44.sp,
                    letterSpacing = 1.2.sp,
                    shadow = textShadow,
                ),
                color = Color.White,
            )
        }
    }
}

@Composable
private fun StatusTimeProfilePill(
    useLiveClock: Boolean,
    compact: Boolean,
    onClick: () -> Unit,
) {
    val fixedLabel = stringResource(R.string.status_time_default)
    var displayedTime by remember(useLiveClock) {
        mutableStateOf(if (useLiveClock) formatCurrentTime() else fixedLabel)
    }

    LaunchedEffect(useLiveClock) {
        if (useLiveClock) {
            while (true) {
                displayedTime = formatCurrentTime()
                delay(15_000L)
            }
        } else {
            displayedTime = fixedLabel
        }
    }

    val previewAvatar = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_profile_avatar)
    } else {
        null
    }

    Row(
        modifier = Modifier
            .minimumInteractiveComponentSize()
            .shadow(
                elevation = 10.dp,
                shape = CircleShape,
                ambientColor = Color.Black.copy(alpha = 0.25f),
            )
            .clip(CircleShape)
            .background(Color(0x558F795A))
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(Color.White.copy(alpha = 0.55f), Color.White.copy(alpha = 0.18f)),
                ),
                shape = CircleShape,
            )
            .clickable(onClick = onClick)
            .padding(
                start = if (compact) 12.dp else 16.dp,
                end = if (compact) 4.dp else 5.dp,
                top = if (compact) 4.dp else 5.dp,
                bottom = if (compact) 4.dp else 5.dp,
            )
            .testTag("hero_profile_pill"),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(if (compact) 8.dp else 10.dp),
    ) {
        Text(
            text = displayedTime,
            fontFamily = InterFontFamily,
            fontWeight = FontWeight.SemiBold,
            fontSize = if (compact) 12.sp else 14.sp,
            color = Color.White,
        )
        Box(
            modifier = Modifier
                .size(if (compact) 26.dp else 32.dp)
                .clip(CircleShape)
                .background(Color(0xFFDFC5A0)),
        ) {
            AsyncImage(
                model = R.drawable.img_profile_avatar,
                contentDescription = stringResource(R.string.cd_profile_avatar),
                placeholder = previewAvatar,
                error = previewAvatar,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize().aspectRatio(1f),
            )
        }
    }
}

private fun formatCurrentTime(): String =
    SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date())
