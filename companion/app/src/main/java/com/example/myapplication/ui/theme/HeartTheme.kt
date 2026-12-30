package com.example.myapplication.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color

object HeartColors {
    val bg: Color @Composable get() = MaterialTheme.colorScheme.background
    val surface: Color @Composable get() = MaterialTheme.colorScheme.surface
    val surface2: Color @Composable get() = MaterialTheme.colorScheme.surfaceVariant
    val line: Color @Composable get() = MaterialTheme.colorScheme.outlineVariant
    val line2: Color @Composable get() = MaterialTheme.colorScheme.outline
    val ink: Color @Composable get() = MaterialTheme.colorScheme.onBackground
    val muted: Color @Composable get() = MaterialTheme.colorScheme.onSurfaceVariant
    val dim: Color @Composable get() = MaterialTheme.colorScheme.outline
    val accent: Color @Composable get() = MaterialTheme.colorScheme.primary
    val onAccent: Color @Composable get() = MaterialTheme.colorScheme.onPrimary
    val accentInk: Color @Composable get() = MaterialTheme.colorScheme.secondary
    val coralInk: Color @Composable get() = MaterialTheme.colorScheme.error
}

private val LightColors = lightColorScheme(
    primary = Color(0xFF245744), onPrimary = Color.White,
    primaryContainer = Color(0xFFDAEDE4), onPrimaryContainer = Color(0xFF0D2318),
    secondary = Color(0xFF305547), onSecondary = Color.White,
    secondaryContainer = Color(0xFFEDF2ED), onSecondaryContainer = Color(0xFF1B3D2D),
    background = Color(0xFFF9FAF8), onBackground = Color(0xFF171E1A),
    surface = Color.White, onSurface = Color(0xFF171E1A),
    surfaceVariant = Color(0xFFEDF2ED), onSurfaceVariant = Color(0xFF4D5E53),
    surfaceContainerLowest = Color.White, surfaceContainerLow = Color(0xFFF6F8F6),
    surfaceContainer = Color.White, surfaceContainerHigh = Color(0xFFEDF2ED),
    surfaceContainerHighest = Color(0xFFE4EBE6), surfaceTint = Color(0xFF245744),
    outline = Color(0xFFB4C4B8), outlineVariant = Color(0xFFD9E1DA),
    error = Color(0xFF9B2525), onError = Color.White,
    errorContainer = Color(0xFFFFF0EE), onErrorContainer = Color(0xFF410900),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF78BCA0), onPrimary = Color(0xFF0D2E1F),
    primaryContainer = Color(0xFF1E4434), onPrimaryContainer = Color(0xFFC0E5D3),
    secondary = Color(0xFF9CD4B8), onSecondary = Color(0xFF0D2E1F),
    secondaryContainer = Color(0xFF243D31), onSecondaryContainer = Color(0xFFB4DAC6),
    background = Color(0xFF101612), onBackground = Color(0xFFE2E8E4),
    surface = Color(0xFF1A201C), onSurface = Color(0xFFE2E8E4),
    surfaceVariant = Color(0xFF262E29), onSurfaceVariant = Color(0xFFA8B5AC),
    surfaceContainerLowest = Color(0xFF0C110E), surfaceContainerLow = Color(0xFF141A16),
    surfaceContainer = Color(0xFF1A201C), surfaceContainerHigh = Color(0xFF222A25),
    surfaceContainerHighest = Color(0xFF2C352F), surfaceTint = Color(0xFF78BCA0),
    outline = Color(0xFF6B7E72), outlineVariant = Color(0xFF3A453E),
    error = Color(0xFFFFB4A5), onError = Color(0xFF690F00),
    errorContainer = Color(0xFF7A1A1A), onErrorContainer = Color(0xFFFFF0EE),
)

@Composable
fun HeartTheme(darkTheme: Boolean = isSystemInDarkTheme(), content: @Composable () -> Unit) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(colorScheme = colors, typography = HeartTypography) {
        CompositionLocalProvider(LocalContentColor provides colors.onBackground, content = content)
    }
}
