package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val TvDarkColorScheme = darkColorScheme(
    primary = GlowSpotifyOuter,
    onPrimary = TvObsidian,
    secondary = GlowPrimeMid,
    onSecondary = TvObsidian,
    tertiary = GlowMusicMid,
    background = TvObsidian,
    onBackground = TvOnDark,
    surface = TvSurfaceDark,
    onSurface = TvOnDark,
    surfaceVariant = GlassTintLight,
    onSurfaceVariant = TvOnDarkMuted,
)

private val TvShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(38.dp),
)

@Composable
fun TvHomeTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = TvDarkColorScheme,
        typography = TvTypography,
        shapes = TvShapes,
        content = content,
    )
}
