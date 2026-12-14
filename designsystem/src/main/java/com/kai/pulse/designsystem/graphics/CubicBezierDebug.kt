package com.kai.pulse.designsystem.graphics

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import android.graphics.Paint as AndroidPaint
import android.graphics.Path as AndroidPath

/**
 * Draws a cubic Bézier curve, its control handles, and markers for its endpoints and control
 * points.
 */
fun DrawScope.drawCubicBezierDebug(
    start: Offset,
    control1: Offset,
    control2: Offset,
    end: Offset,
    pathColor: Color = Color(0xFF00E5FF),
    controlColor: Color = Color(0xFFFFB74D),
    startColor: Color = Color(0xFF76FF03),
    endColor: Color = Color(0xFFFF4081),
    strokeWidth: Dp = 2.dp,
    markerRadius: Dp = 5.dp
) {
    val strokeWidthPx = strokeWidth.toPx()
    val markerRadiusPx = markerRadius.toPx()
    val path = AndroidPath().apply {
        moveTo(start.x, start.y)
        cubicTo(control1.x, control1.y, control2.x, control2.y, end.x, end.y)
    }

    drawIntoCanvas { canvas ->
        val nativeCanvas = canvas.nativeCanvas
        val handlePaint = AndroidPaint(AndroidPaint.ANTI_ALIAS_FLAG).apply {
            color = controlColor.toArgb()
            this.strokeWidth = strokeWidthPx
            style = AndroidPaint.Style.STROKE
        }
        val pathPaint = AndroidPaint(AndroidPaint.ANTI_ALIAS_FLAG).apply {
            color = pathColor.toArgb()
            this.strokeWidth = strokeWidthPx
            style = AndroidPaint.Style.STROKE
        }
        val controlPointPaint = AndroidPaint(AndroidPaint.ANTI_ALIAS_FLAG).apply {
            color = controlColor.toArgb()
        }
        val startPointPaint = AndroidPaint(AndroidPaint.ANTI_ALIAS_FLAG).apply {
            color = startColor.toArgb()
        }
        val endPointPaint = AndroidPaint(AndroidPaint.ANTI_ALIAS_FLAG).apply {
            color = endColor.toArgb()
        }

        nativeCanvas.drawLine(start.x, start.y, control1.x, control1.y, handlePaint)
        nativeCanvas.drawLine(control2.x, control2.y, end.x, end.y, handlePaint)
        nativeCanvas.drawPath(path, pathPaint)
        nativeCanvas.drawCircle(start.x, start.y, markerRadiusPx, startPointPaint)
        nativeCanvas.drawCircle(control1.x, control1.y, markerRadiusPx, controlPointPaint)
        nativeCanvas.drawCircle(control2.x, control2.y, markerRadiusPx, controlPointPaint)
        nativeCanvas.drawCircle(end.x, end.y, markerRadiusPx, endPointPaint)
    }
}
