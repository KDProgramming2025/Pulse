package com.kai.pulse.designsystem

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.compositeOver

@Immutable
class PulseColors(
    val isDark: Boolean,

    // Brand: Primary (violet)
    val primary: Color,            // slider fill, active controls
    val primary2: Color,           // slider thumb, pressed state
    val primary3: Color,           // logo mid-tone / gradient mid
    val primaryContainer: Color,   // selected segmented tab
    val onPrimaryContainer: Color, // text/icons on primaryContainer
    val primaryContainer2: Color,  // "Like" button fill

    // Brand: Secondary (magenta / pink)
    val secondary: Color,          // heart icons, like actions
    val secondary2: Color,         // logo magenta, hot accents
    val secondary3: Color,         // active bottom-nav icon + label

    // Brand: Tertiary (blue / cyan)
    val tertiary: Color,           // logo blue, chart accents
    val tertiary2: Color,          // bright cyan glow highlights
    val tertiary3: Color,          // indigo-blue ambient glow

    // Background
    val background: Color,         // base screen color
    val background2: Color,        // upper screen area
    val background3: Color,        // lower-screen glow areas

    // Surfaces
    val surface: Color,            // friend cards (opaque equivalent of the glass fill)
    val surface2: Color,           // back/info buttons, Performance card, segmented container
    val surface3: Color,           // slider tracks, inactive containers
    val surface4: Color,           // chips, heart button, share button
    val navBar: Color,             // bottom navigation (glass)
    val cardGradientEnd: Color,    // right edge of the card gradient
    val cardTintAlpha: Float,      // strength of the avatar-colored glow on cards

    // Outline
    val outline: Color,            // card hairline stroke
    val outline2: Color,           // nav bar, Like button, frame strokes

    // Text / labels
    val onBackground: Color,       // titles, names, primary text
    val label: Color,              // control labels, inactive nav + tab text
    val label2: Color,             // tagline, "3 online", secondary lines
    val label3: Color,             // footnotes / captions

    // Status
    val success: Color,            // online dot + "Online now"
    val success2: Color,           // "60 FPS" readout
    val warning: Color,            // away dot + text
    val error: Color,              // not in the mockup: suggested to complete the scheme

    // Gradients
    val brand: Brush,              // logo bars and brand moments (same in both themes)
    val orb: Brush,                // pink orb and hero accents (same in both themes)
    val wave: Brush,               // ambient background waves
    val backgroundGradient: Brush, // full-screen background
) {
    /**
     * Friend card fill: a soft glow on the left edge (match it to the avatar's dominant color)
     * fading into [surface], then shifting toward [cardGradientEnd] on the right.
     */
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

// ─────────────────────────────────────────────────────────────────────────────
// Dark: sampled from the mockup
// ─────────────────────────────────────────────────────────────────────────────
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

// ─────────────────────────────────────────────────────────────────────────────
// Light: derived from the dark design
//  - Lavender-tinted backgrounds instead of white, so the glass cards still read as glass
//  - Cards are the lightest layer (white), controls sit slightly deeper (inset), as in dark
//  - Deep indigo text (the dark background hue), never pure black
//  - Accents darkened until text/icons pass contrast on light surfaces
//  - Ambient waves become pastel versions of the same three hues
// ─────────────────────────────────────────────────────────────────────────────
val LightPulseColors = PulseColors(
    isDark = false,

    primary = Color(0xFF7F2FEA),            // white on it: 6.0:1
    primary2 = Color(0xFF6C22D4),
    primary3 = Color(0xFF5B4BEA),
    primaryContainer = Color(0xFFE4D4FF),
    onPrimaryContainer = Color(0xFF3A1590), // 9.0:1 on primaryContainer
    primaryContainer2 = Color(0xFFD9C2FF),

    secondary = Color(0xFFB923E1),          // white on it: 4.8:1
    secondary2 = Color(0xFFD62FEA),
    secondary3 = Color(0xFFA21CC9),         // 5.7:1 on navBar

    tertiary = Color(0xFF0A74D6),           // white on it: 4.7:1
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

    onBackground = Color(0xFF15123E),       // 16:1 on background
    label = Color(0xFF4B4580),              // 7.8:1 on background
    label2 = Color(0xFF5A5490),             // 6.2:1
    label3 = Color(0xFF6A649E),             // 4.9:1 (captions)

    success = Color(0xFF087A4F),            // 5.4:1 on surface
    success2 = Color(0xFF067353),           // 5.0:1 on surface2
    warning = Color(0xFF9A5B00),            // 5.4:1 on surface
    error = Color(0xFFD6285F),              // 4.9:1 on surface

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
