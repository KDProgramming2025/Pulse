package com.kai.pulse.designsystem

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver

@Suppress("unused")
@Immutable
class PulseColors(
    val isDark: Boolean,

    val primary: Color,
    val primary2: Color,
    val primary3: Color,
    val primaryContainer: Color,
    val onPrimaryContainer: Color,
    val primaryContainer2: Color,

    val secondary: Color,
    val secondary2: Color,
    val secondary3: Color,

    val tertiary: Color,
    val tertiary2: Color,
    val tertiary3: Color,

    // Background
    val background: Color,
    val background2: Color,
    val background3: Color,

    // Surfaces
    val surface: Color,
    val surface2: Color,
    val surface3: Color,
    val surface4: Color,
    val navBar: Color,
    val cardGradientEnd: Color,
    val cardTintAlpha: Float,

    // Outline
    val outline: Color,
    val outline2: Color,

    // Text / labels
    val onBackground: Color,
    val label: Color,
    val label2: Color,
    val label3: Color,

    // Status
    val success: Color,
    val success2: Color,
    val warning: Color,
    val error: Color,

    // Gradients
    val brand: Brush,
    val orb: Brush,
    val wave: Brush,
    val backgroundGradient: Brush,
) {
    fun cardGradient(tint: Color = primary2): Brush = Brush.horizontalGradient(
        listOf(
            tint.copy(alpha = cardTintAlpha).compositeOver(surface),
            surface,
            cardGradientEnd,
        )
    )
}

private val BrandGradient: Brush = Brush.horizontalGradient(
    listOf(Color(0xFFEB3AFA), Color(0xFF7857FA), Color(0xFF0295F9))
)

private val OrbGradient: Brush = Brush.linearGradient(
    colors = listOf(Color(0xFFEC41B5), Color(0xFFAE26D9), Color(0xFF451DF6)),
    start = Offset.Zero,
    end = Offset.Infinite,
)

val DarkPulseColors = PulseColors(
    isDark = true,

    primary = Color(0xFF9947F9),
    primary2 = Color(0xFF8F3BF9),
    primary3 = Color(0xFF7857FA),
    primaryContainer = Color(0xFF4E1EAC),
    onPrimaryContainer = Color(0xFFFFFFFF),
    primaryContainer2 = Color(0xFF481987),

    secondary = Color(0xFFCE39FD),
    secondary2 = Color(0xFFEB3AFA),
    secondary3 = Color(0xFFF48EFD),

    tertiary = Color(0xFF0295F9),
    tertiary2 = Color(0xFF269EFD),
    tertiary3 = Color(0xFF5061FC),

    background = Color(0xFF0A0B35),
    background2 = Color(0xFF131143),
    background3 = Color(0xFF1C1362),

    surface = Color(0xFF33216F),
    surface2 = Color(0xFF17155A),
    surface3 = Color(0xFF231B64),
    surface4 = Color(0xFF32208F),
    navBar = Color(0xFF231C80),
    cardGradientEnd = Color(0xFF241960),
    cardTintAlpha = 0.35f,

    outline = Color(0xFF3E2587),
    outline2 = Color(0xFF4F1A9C),

    onBackground = Color(0xFFFFFFFF),
    label = Color(0xFFD7D1FD),
    label2 = Color(0xFFCAC2F0),
    label3 = Color(0xFFBDB8E9),

    success = Color(0xFF1FE688),
    success2 = Color(0xFF28EAA4),
    warning = Color(0xFFFDC357),
    error = Color(0xFFFF5C8A),

    brand = BrandGradient,
    orb = OrbGradient,
    wave = Brush.horizontalGradient(
        listOf(Color(0xFF158FF0), Color(0xFF6949FD), Color(0xFFED6BF0))
    ),
    backgroundGradient = Brush.verticalGradient(
        listOf(Color(0xFF131143), Color(0xFF1C1362))
    ),
)

val LightPulseColors = PulseColors(
    isDark = false,

    primary = Color(0xFF7F2FEA),
    primary2 = Color(0xFF6C22D4),
    primary3 = Color(0xFF5B4BEA),
    primaryContainer = Color(0xFFE4D4FF),
    onPrimaryContainer = Color(0xFF3A1590),
    primaryContainer2 = Color(0xFFD9C2FF),

    secondary = Color(0xFFB923E1),
    secondary2 = Color(0xFFD62FEA),
    secondary3 = Color(0xFFA21CC9),

    tertiary = Color(0xFF0A74D6),
    tertiary2 = Color(0xFF0E9CF5),
    tertiary3 = Color(0xFF4254E8),

    background = Color(0xFFF6F3FF),
    background2 = Color(0xFFEEE9FD),
    background3 = Color(0xFFE3DBFA),

    surface = Color(0xFFFFFFFF),
    surface2 = Color(0xFFEFEAFF),
    surface3 = Color(0xFFDDD3F7),
    surface4 = Color(0xFFE8DDFF),
    navBar = Color(0xFFFBF9FF),
    cardGradientEnd = Color(0xFFEFE8FF),
    cardTintAlpha = 0.22f,

    outline = Color(0xFFDCD2F5),
    outline2 = Color(0xFFBCA8EE),

    onBackground = Color(0xFF15123E),
    label = Color(0xFF4B4580),
    label2 = Color(0xFF5A5490),
    label3 = Color(0xFF6A649E),

    success = Color(0xFF087A4F),
    success2 = Color(0xFF067353),
    warning = Color(0xFF9A5B00),
    error = Color(0xFFD6285F),

    brand = BrandGradient,
    orb = OrbGradient,
    wave = Brush.horizontalGradient(
        listOf(Color(0xFF8FCBFF), Color(0xFFB9A6FF), Color(0xFFF2A8F5))
    ),
    backgroundGradient = Brush.verticalGradient(
        listOf(Color(0xFFEEE9FD), Color(0xFFE3DBFA))
    ),
)

/** Provided by PulseTheme. Reading it outside a PulseTheme fails loudly on purpose. */
val LocalPulseColors = staticCompositionLocalOf<PulseColors> {
    error("No PulseColors provided. Wrap your UI in PulseTheme { ... }.")
}
