package com.kai.pulse.designsystem

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val Inter = FontFamily(
    Font(R.font.inter_regular, FontWeight.Normal),
    Font(R.font.inter_medium, FontWeight.Medium),
    Font(R.font.inter_semibold, FontWeight.SemiBold),
)

object PulseText {
    val Display = TextStyle(
        fontFamily = Inter, fontWeight = FontWeight.SemiBold,
        fontSize = 44.sp, lineHeight = 52.sp, letterSpacing = 0.sp
    )

    val Headline = TextStyle(
        fontFamily = Inter, fontWeight = FontWeight.SemiBold,
        fontSize = 30.sp, lineHeight = 38.sp, letterSpacing = 0.sp
    )

    val Title = TextStyle(
        fontFamily = Inter, fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp, lineHeight = 32.sp, letterSpacing = 0.sp
    )

    val Title2 = TextStyle(
        fontFamily = Inter, fontWeight = FontWeight.Medium,
        fontSize = 22.sp, lineHeight = 28.sp, letterSpacing = 0.sp
    )

    val Body = TextStyle(
        fontFamily = Inter, fontWeight = FontWeight.Normal,
        fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = 0.sp
    )

    val Body2 = TextStyle(
        fontFamily = Inter, fontWeight = FontWeight.Normal,
        fontSize = 18.sp, lineHeight = 24.sp, letterSpacing = 0.sp
    )

    val Label = TextStyle(
        fontFamily = Inter, fontWeight = FontWeight.Medium,
        fontSize = 16.sp, lineHeight = 20.sp, letterSpacing = 0.sp
    )

    val Caption = TextStyle(
        fontFamily = Inter, fontWeight = FontWeight.Normal,
        fontSize = 13.sp, lineHeight = 16.sp, letterSpacing = 0.sp
    )
}

private val M3Defaults = Typography()
private fun TextStyle.inter() = copy(fontFamily = Inter)

@Suppress("unused")
val PulseTypography = Typography(
    displayLarge = PulseText.Display,
    displayMedium = M3Defaults.displayMedium.inter(),
    displaySmall = M3Defaults.displaySmall.inter(),
    headlineLarge = PulseText.Headline,
    headlineMedium = M3Defaults.headlineMedium.inter(),
    headlineSmall = M3Defaults.headlineSmall.inter(),
    titleLarge = PulseText.Title,
    titleMedium = PulseText.Title2,
    titleSmall = M3Defaults.titleSmall.inter(),
    bodyLarge = PulseText.Body,
    bodyMedium = PulseText.Body2,
    bodySmall = PulseText.Caption,
    labelLarge = PulseText.Label,
    labelMedium = M3Defaults.labelMedium.inter(),
    labelSmall = M3Defaults.labelSmall.inter(),
)
