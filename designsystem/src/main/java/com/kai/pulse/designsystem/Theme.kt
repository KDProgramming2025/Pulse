package com.kai.pulse.designsystem

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

object PulseTheme {
    val colors: PulseColors
        @Composable
        @ReadOnlyComposable
        get() = LocalPulseColors.current
}

/**
 * Material 3 (1.2.0+) color scheme built from a [PulseColors] set. The same mapping is used for
 * both themes, so only the token values differ between Dark and Light.
 */
private fun PulseColors.toMaterialColorScheme(): ColorScheme {
    val base = if (isDark) darkColorScheme() else lightColorScheme()
    // Bright accents (magenta/blue) take dark text in Dark, white text in Light, for contrast.
    val onAccent = if (isDark) background else Color.White

    return base.copy(
        primary = primary,
        onPrimary = Color.White,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,

        secondary = secondary,
        onSecondary = onAccent,
        secondaryContainer = surface4,          // chips / tonal fills
        onSecondaryContainer = onBackground,

        tertiary = tertiary,
        onTertiary = onAccent,
        tertiaryContainer = tertiary3,
        onTertiaryContainer = Color.White,

        background = background,
        onBackground = onBackground,

        surface = surface,
        onSurface = onBackground,
        surfaceVariant = surface2,
        onSurfaceVariant = label,               // secondary text and icons, inactive nav
        surfaceTint = primary,

        // Token ladder (same in both themes). Filled Card (surfaceContainerHighest) = friend card.
        surfaceDim = background,
        surfaceBright = surface,
        surfaceContainerLowest = background,
        surfaceContainerLow = background2,
        surfaceContainer = surface2,
        surfaceContainerHigh = surface3,
        surfaceContainerHighest = surface,

        outline = outline2,                     // borders, text field outlines
        outlineVariant = outline,               // card hairlines, dividers

        error = error,
        onError = onAccent,
    )
}

/**
 * @param darkTheme follows the system by default. Pass your own value to support an in-app toggle.
 *
 * Dynamic color is intentionally not used: Pulse is brand-colored.
 * Call enableEdgeToEdge() in your Activity so the gradient background runs behind the system bars.
 */
@Composable
fun PulseTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val pulseColors = if (darkTheme) DarkPulseColors else LightPulseColors

    // Keep status/navigation bar icons readable in both themes.
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(LocalPulseColors provides pulseColors) {
        MaterialTheme(
            colorScheme = pulseColors.toMaterialColorScheme(),
            typography = PulseTypography,
            shapes = PulseShapes,
            content = content,
        )
    }
}
