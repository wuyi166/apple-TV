package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.model.TvAppItem
import com.example.ui.components.TvAppIconArt

@Composable
fun AppLaunchOverlay(
    app: TvAppItem?,
    onDismiss: () -> Unit,
    onBackToHero: () -> Unit,
) {
    AnimatedVisibility(
        visible = app != null,
        enter = fadeIn(tween(180)) + scaleIn(
            initialScale = 0.90f,
            animationSpec = spring(dampingRatio = 0.74f, stiffness = 360f),
        ),
        exit = fadeOut(tween(140)) + scaleOut(targetScale = 0.92f),
    ) {
        if (app != null) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.56f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onDismiss,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Row(
                    modifier = Modifier
                        .widthIn(max = 560.dp)
                        .fillMaxWidth(0.84f)
                        .shadow(28.dp, RoundedCornerShape(30.dp))
                        .clip(RoundedCornerShape(30.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xE81C212A),
                                    Color(0xE80D1016),
                                ),
                            ),
                        )
                        .border(
                            width = 1.dp,
                            brush = Brush.verticalGradient(
                                listOf(Color.White.copy(alpha = 0.35f), Color.White.copy(alpha = 0.08f)),
                            ),
                            shape = RoundedCornerShape(30.dp),
                        )
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = {},
                        )
                        .padding(24.dp)
                        .testTag("app_launch_overlay"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(22.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .width(156.dp)
                            .aspectRatio(1.64f)
                            .shadow(16.dp, RoundedCornerShape(18.dp))
                            .clip(RoundedCornerShape(18.dp)),
                    ) {
                        TvAppIconArt(appId = app.id)
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = app.category.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                            color = app.glow.mid,
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stringResource(app.nameRes),
                            style = MaterialTheme.typography.headlineMedium,
                            color = Color.White,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = app.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.78f),
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = onDismiss,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color.White,
                                    contentColor = Color.Black,
                                ),
                                modifier = Modifier.testTag("overlay_close_button"),
                            ) {
                                Text(
                                    text = stringResource(R.string.action_close),
                                    fontWeight = FontWeight.SemiBold,
                                )
                            }
                            OutlinedButton(
                                onClick = onBackToHero,
                                modifier = Modifier.testTag("overlay_home_button"),
                            ) {
                                Text(
                                    text = stringResource(R.string.hint_back_home),
                                    color = Color.White,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ProfileQuickOverlay(
    visible: Boolean,
    useLiveClock: Boolean,
    onToggleClock: () -> Unit,
    onDismiss: () -> Unit,
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(180)) + scaleIn(initialScale = 0.94f),
        exit = fadeOut(tween(130)) + scaleOut(targetScale = 0.94f),
    ) {
        val previewAvatar = if (LocalInspectionMode.current) {
            painterResource(R.drawable.img_profile_avatar)
        } else {
            null
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.45f))
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = onDismiss,
                ),
            contentAlignment = Alignment.TopEnd,
        ) {
            Column(
                modifier = Modifier
                    .padding(top = 64.dp, end = 28.dp)
                    .width(290.dp)
                    .shadow(24.dp, RoundedCornerShape(26.dp))
                    .clip(RoundedCornerShape(26.dp))
                    .background(Color(0xEB1A1D24))
                    .border(
                        width = 1.dp,
                        color = Color.White.copy(alpha = 0.24f),
                        shape = RoundedCornerShape(26.dp),
                    )
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = {},
                    )
                    .padding(20.dp)
                    .testTag("profile_quick_panel"),
            ) {
                Text(
                    text = stringResource(R.string.profile_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White.copy(alpha = 0.72f),
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    AsyncImage(
                        model = R.drawable.img_profile_avatar,
                        contentDescription = stringResource(R.string.cd_profile_avatar),
                        placeholder = previewAvatar,
                        error = previewAvatar,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFDFC5A0)),
                    )
                    Column {
                        Text(
                            text = stringResource(R.string.profile_active_name),
                            style = MaterialTheme.typography.titleLarge,
                            color = Color.White,
                        )
                        Text(
                            text = stringResource(R.string.profile_active_sub),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.64f),
                        )
                    }
                }
                Spacer(modifier = Modifier.height(18.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = stringResource(R.string.profile_clock_mode_label),
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White,
                        )
                        Text(
                            text = if (useLiveClock) {
                                stringResource(R.string.profile_clock_live)
                            } else {
                                stringResource(R.string.profile_clock_fixed)
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.60f),
                        )
                    }
                    Switch(
                        checked = useLiveClock,
                        onCheckedChange = { onToggleClock() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = Color(0xFF34C759),
                        ),
                        modifier = Modifier.testTag("profile_clock_switch"),
                    )
                }
            }
        }
    }
}
