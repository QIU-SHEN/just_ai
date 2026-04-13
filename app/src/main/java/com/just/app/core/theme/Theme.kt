package com.just.app.core.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = JustPrimary,
    onPrimary = JustBackground,
    primaryContainer = JustPrimaryContainer,
    onPrimaryContainer = JustPrimary,
    secondary = JustPrimary,
    onSecondary = JustBackground,
    background = JustBackground,
    onBackground = JustOnBackground,
    surface = JustSurface,
    onSurface = JustOnSurface,
    surfaceVariant = JustSurfaceVariant,
    onSurfaceVariant = JustOnSurfaceVariant,
    outline = JustOutline,
    outlineVariant = JustDivider
)

private val LightColorScheme = lightColorScheme(
    primary = JustPrimaryDark,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFDDECE4),
    onPrimaryContainer = JustPrimaryDark,
    secondary = JustPrimaryDark,
    onSecondary = Color.White,
    background = Color(0xFFFDFDFD),
    onBackground = Color(0xFF1C1B1F),
    surface = Color(0xFFF5F5F5),
    onSurface = Color(0xFF1C1B1F),
    surfaceVariant = Color(0xFFE7E7E7),
    onSurfaceVariant = Color(0xFF494949),
    outline = Color(0xFF79747E),
    outlineVariant = Color(0xFFCAC4D0)
)

@Composable
fun JUSTTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // Product requirement: default to dark theme. Override system if needed.
    val useDark = true // Force dark by default as per spec
    val colorScheme = if (useDark) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = JustTypography,
        content = content
    )
}
