package com.cinema.app.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val CinemaDarkColorScheme = darkColorScheme(
    primary            = CinemaViolet,
    onPrimary          = Color.White,
    primaryContainer   = CinemaVioletDark,
    onPrimaryContainer = CinemaVioletLight,

    secondary            = CinemaGold,
    onSecondary          = Color(0xFF1A1100),
    secondaryContainer   = Color(0xFF3D2E00),
    onSecondaryContainer = CinemaGold,

    tertiary            = CinemaRed,
    onTertiary          = Color.White,
    tertiaryContainer   = Color(0xFF4A0F0F),
    onTertiaryContainer = Color(0xFFFFCDD2),

    background          = BackgroundDark,
    onBackground        = OnDark,

    surface             = SurfaceDark,
    onSurface           = OnDark,
    surfaceVariant      = SurfaceVariant,
    onSurfaceVariant    = OnDarkSecondary,

    outline             = Outline,
    outlineVariant      = DividerColor,

    error               = Color(0xFFCF6679),
    onError             = Color.White,
)

@Composable
fun CinemaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CinemaDarkColorScheme,
        typography  = CinemaTypography,
        content     = content
    )
}
