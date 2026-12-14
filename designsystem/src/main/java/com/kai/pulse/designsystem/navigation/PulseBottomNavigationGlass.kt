package com.kai.pulse.designsystem.navigation

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.kai.pulse.designsystem.PulseSize
import dev.chrisbanes.haze.HazeInput
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassOptics
import dev.chrisbanes.haze.glass.GlassStyle
import dev.chrisbanes.haze.glass.hazeGlass
import kotlin.math.PI
import kotlin.math.tan


/** Divides the combined width and height to position each gradient endpoint from the center. */
private const val GRADIENT_AXIS_OFFSET_DIVISOR = 4f
private const val HIGHLIGHT_LENGTH_DP = 48
private const val HIGHLIGHT_PEAK_ALPHA = 0.8f
private const val TRANSPARENT_ALPHA = 0f

/** Cubic Bézier control-point factor for approximating a circular quarter-arc: 4/3 * tan(pi/8). */
private val CIRCULAR_CORNER_BEZIER_CONTROL_FACTOR =
    (4.0 / 3.0 * tan(PI / 8.0)).toFloat()

/**
 * Adds the bottom navigation's translucent glass surface, gradient background, and decorative borders.
 *
 * @param optics Haze optical response, including blur and refraction.
 * @param tint color applied to the refracted content.
 * @param specularIntensity intensity of the glass's specular highlight.
 */
@Composable
internal fun Modifier.pulseBottomNavigationGlass(
    hazeState: HazeState,
    optics: GlassOptics,
    tint: Color,
    specularIntensity: Float,
    backgroundColors: List<Color>,
    borderColor: Color,
    highlightColor: Color,
    cornerRadius: Dp
): Modifier {

    return drawBehind {
        drawBottomNavigationBackground(backgroundColors, cornerRadius.toPx())
    }.drawWithContent {
        drawContent()
        drawBottomNavigationBorder(borderColor, cornerRadius.toPx())
        drawBottomNavigationHighlight(highlightColor, cornerRadius.toPx())
    }.hazeGlass(
        input = HazeInput.Sources(hazeState),
        style = rememberPulseBottomNavigationGlassStyle(
            optics = optics,
            tint = tint,
            specularIntensity = specularIntensity,
            cornerRadius = cornerRadius
        )
    )
}

/**
 * Remembers the glass style, applying the caller's optical, tint, and highlight settings.
 */
@Composable
private fun rememberPulseBottomNavigationGlassStyle(
    optics: GlassOptics,
    tint: Color,
    specularIntensity: Float,
    cornerRadius: Dp
): GlassStyle = remember(optics, tint, specularIntensity) {
    GlassStyle.regular.then {
        shape(
            RoundedCornerShape(
                topStart = cornerRadius,
                topEnd = cornerRadius
            )
        )
        optics(optics)
        tint(tint)
        specularIntensity(specularIntensity)
    }
}

/**
 * Draws the diagonal translucent gradient within the bar's rounded top shape.
 */
private fun DrawScope.drawBottomNavigationBackground(
    colors: List<Color>,
    cornerRadius: Float
) {
    val curveControlOffset = cornerRadius * CIRCULAR_CORNER_BEZIER_CONTROL_FACTOR
    val gradientAxisOffset = (size.width + size.height) / GRADIENT_AXIS_OFFSET_DIVISOR
    val center = Offset(size.width / 2, size.height / 2)
    val gradient = Brush.linearGradient(
        colors = colors,
        start = Offset(
            center.x - gradientAxisOffset,
            center.y - gradientAxisOffset
        ),
        end = Offset(
            center.x + gradientAxisOffset,
            center.y + gradientAxisOffset
        )
    )
    val backgroundPath = Path().apply {
        moveTo(0f, size.height)
        lineTo(0f, cornerRadius)
        cubicTo(
            0f,
            cornerRadius - curveControlOffset,
            cornerRadius - curveControlOffset,
            0f,
            cornerRadius,
            0f
        )
        lineTo(size.width - cornerRadius, 0f)
        cubicTo(
            size.width - cornerRadius + curveControlOffset,
            0f,
            size.width,
            cornerRadius - curveControlOffset,
            size.width,
            cornerRadius
        )
        lineTo(size.width, size.height)
        close()
    }

    drawPath(path = backgroundPath, brush = gradient)
}

/**
 * Draws the primary border following the bar's top corners.
 */
private fun DrawScope.drawBottomNavigationBorder(color: Color, cornerRadius: Float) {
    val strokeWidth = PulseSize.BorderWidth.toPx()
    val inset = strokeWidth / 2
    val innerCornerRadius = cornerRadius - inset
    val curveControlOffset = innerCornerRadius * CIRCULAR_CORNER_BEZIER_CONTROL_FACTOR
    val borderPath = Path().apply {
        moveTo(inset, size.height)
        lineTo(inset, cornerRadius)
        cubicTo(
            inset,
            cornerRadius - curveControlOffset,
            cornerRadius - curveControlOffset,
            inset,
            cornerRadius,
            inset
        )
        lineTo(size.width - cornerRadius, inset)
        cubicTo(
            size.width - cornerRadius + curveControlOffset,
            inset,
            size.width - inset,
            cornerRadius - curveControlOffset,
            size.width - inset,
            cornerRadius
        )
        lineTo(size.width - inset, size.height)
    }

    drawPath(
        path = borderPath,
        color = color,
        style = Stroke(width = strokeWidth)
    )
}

/**
 * Draws the fading accent along the upper-left section of the border.
 */
private fun DrawScope.drawBottomNavigationHighlight(color: Color, cornerRadius: Float) {
    val strokeWidth = PulseSize.BorderWidth.toPx()
    val inset = strokeWidth / 2
    val innerCornerRadius = cornerRadius - inset
    val curveControlOffset = innerCornerRadius * CIRCULAR_CORNER_BEZIER_CONTROL_FACTOR
    val highlightLength = HIGHLIGHT_LENGTH_DP.dp.toPx()
    val highlightPath = Path().apply {
        moveTo(inset, cornerRadius + highlightLength)
        lineTo(inset, cornerRadius)
        cubicTo(
            inset,
            cornerRadius - curveControlOffset,
            cornerRadius - curveControlOffset,
            inset,
            cornerRadius,
            inset
        )
        lineTo(cornerRadius + highlightLength, inset)
    }
    val highlightBrush = Brush.linearGradient(
        colors = listOf(
            color.copy(alpha = TRANSPARENT_ALPHA),
            color.copy(alpha = HIGHLIGHT_PEAK_ALPHA),
            color.copy(alpha = TRANSPARENT_ALPHA)
        ),
        start = Offset(inset, cornerRadius + highlightLength),
        end = Offset(cornerRadius + highlightLength, inset)
    )

    drawPath(
        path = highlightPath,
        brush = highlightBrush,
        style = Stroke(width = strokeWidth)
    )
}
