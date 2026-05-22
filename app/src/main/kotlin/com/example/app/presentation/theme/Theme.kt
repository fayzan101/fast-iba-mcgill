package com.example.app.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = UniNavy,
    onPrimary = UniOnPrimary,
    primaryContainer = UniNavyDark,
    onPrimaryContainer = UniOnPrimary,
    secondary = UniGold,
    onSecondary = UniNavyDark,
    secondaryContainer = UniGoldLight,
    onSecondaryContainer = UniNavyDark,
    background = UniSurface,
    onBackground = UniOnSurface,
    surface = UniOnPrimary,
    onSurface = UniOnSurface,
    surfaceVariant = UniSurfaceVariant,
    onSurfaceVariant = UniOnSurfaceMuted,
    error = UniError,
)

private val DarkColorScheme = darkColorScheme(
    primary = UniGoldLight,
    onPrimary = UniNavyDark,
    primaryContainer = UniNavy,
    onPrimaryContainer = UniOnPrimary,
    secondary = UniGold,
    onSecondary = UniNavyDark,
    background = UniNavyDark,
    onBackground = UniOnPrimary,
    surface = UniNavy,
    onSurface = UniOnPrimary,
    surfaceVariant = UniNavy,
    onSurfaceVariant = UniGoldLight,
    error = UniError,
)

@Composable
fun UniPortalTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content,
    )
}
