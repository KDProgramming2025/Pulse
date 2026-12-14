package com.kai.pulse.designsystem

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

@Suppress("unused")
val PulseShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp),
    extraLarge = RoundedCornerShape(40.dp),
)

@Suppress("unused")
object PulseShape {
    val Card = RoundedCornerShape(28.dp)
    val Panel = RoundedCornerShape(24.dp)
    val Avatar = RoundedCornerShape(24.dp)
    val Segmented = RoundedCornerShape(20.dp)
    val Pill = RoundedCornerShape(percent = 50)
    val IconButton = RoundedCornerShape(percent = 50)
    val NavBar = RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp)
}

@Suppress("unused")
object PulseSpacing {
    val Xs = 4.dp
    val Sm = 8.dp
    val Md = 12.dp
    val Lg = 16.dp
    val Xl = 24.dp
}

@Suppress("unused")
object PulseSize {
    val IconLarge = 32.dp
    val CardHeight = 120.dp
    val Avatar = 96.dp
    val IconButtonLarge = 64.dp
    val IconButtonSmall = 44.dp
    val PrimaryButtonHeight = 68.dp
    val ChipHeight = 40.dp
    val SegmentedHeight = 56.dp
    val BorderWidth = 1.dp
}
