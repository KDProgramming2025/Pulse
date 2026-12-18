package com.kai.pulse.designsystem

import android.graphics.BlurMaskFilter
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.nativePaint
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.kai.pulse.designsystem.graphics.drawCubicBezierDebug
import com.kai.pulse.designsystem.tools.DeviceTiltSensorState
import com.kai.pulse.designsystem.tools.rememberDeviceTiltSensorState
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

private const val BOTTOM_PATHS_CENTER_X = 0.51f
private const val BOTTOM_PATHS_CENTER_Y = 0.965f
private const val TILT_POSITION_UPDATE_INTERVAL_MS = 300L
private const val TILT_POSITION_TWEEN_DURATION_MS = 500
private const val TILT_POSITION_FILTER_ALPHA = 0.35f

internal fun lowPassTiltPosition(current: Offset, target: Offset): Offset =
    current + (target - current) * TILT_POSITION_FILTER_ALPHA

@Composable
fun PulseBackground(
    modifier: Modifier = Modifier,
    isVisibleGuides: Boolean = true,
    content: @Composable () -> Unit = {}
) {
    val transition = rememberInfiniteTransition()
    val isInspectionMode = LocalInspectionMode.current
    val showTravelPathDebug = isInspectionMode && isVisibleGuides
    val tiltSensorState = if (isInspectionMode) {
        null
    } else {
        rememberDeviceTiltSensorState()
    }
    val windowSize = LocalWindowInfo.current.containerSize
    val tilt = (tiltSensorState as? DeviceTiltSensorState.Reading)?.tilt
    val targetPathCenter = if (
        tilt != null &&
        windowSize.width > 1 &&
        windowSize.height > 1
    ) {
        Offset(
            x = (tilt.xPositionPx.toFloat() / (windowSize.width - 1)).coerceIn(0f, 1f),
            y = 1f - (tilt.yPositionPx.toFloat() / (windowSize.height - 1))
                .coerceIn(0f, 1f)
        )
    } else {
        Offset(BOTTOM_PATHS_CENTER_X, BOTTOM_PATHS_CENTER_Y)
    }
    val latestTargetPathCenter = rememberUpdatedState(targetPathCenter)
    var filteredPathCenter by remember {
        mutableStateOf(targetPathCenter)
    }
    LaunchedEffect(Unit) {
        while (true) {
            filteredPathCenter = lowPassTiltPosition(
                filteredPathCenter,
                latestTargetPathCenter.value
            )
            delay(TILT_POSITION_UPDATE_INTERVAL_MS.milliseconds)
        }
    }
    val animatedPathCenterX by animateFloatAsState(
        targetValue = filteredPathCenter.x,
        animationSpec = tween(
            durationMillis = TILT_POSITION_TWEEN_DURATION_MS,
            easing = LinearEasing
        ),
        label = "backgroundPathCenterX"
    )
    val animatedPathCenterY by animateFloatAsState(
        targetValue = filteredPathCenter.y,
        animationSpec = tween(
            durationMillis = TILT_POSITION_TWEEN_DURATION_MS,
            easing = LinearEasing
        ),
        label = "backgroundPathCenterY"
    )

    val controlPointVerticalDistance by transition.animateFloat(
        initialValue = 0.1f,
        targetValue = -0.1f,
        animationSpec = InfiniteRepeatableSpec(
            animation = tween(
                durationMillis = 4_000,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "controlPointVerticalDistance"
    )

    val bottomRightSphereTravelProgress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = InfiniteRepeatableSpec(
            animation = tween(
                durationMillis = 6_000,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bottomRightSphereTravelProgress"
    )

    val bottomLeftSphereTravelProgress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = InfiniteRepeatableSpec(
            animation = tween(
                durationMillis = 5_000,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bottomLeftSphereTravelProgress"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val bottomPathsOffset = Offset(
            x = (animatedPathCenterX - BOTTOM_PATHS_CENTER_X) * w,
            y = (animatedPathCenterY - BOTTOM_PATHS_CENTER_Y) * h
        )

        val bottomRightSphereTravelPathStart =
            Offset(w * 0.75f, h * 0.97f) + bottomPathsOffset
        val bottomRightSphereTravelPathControl1 =
            Offset(w * 0.82f, h * 0.97f) + bottomPathsOffset
        val bottomRightSphereTravelPathControl2 =
            Offset(w * 0.87f, h * 0.96f) + bottomPathsOffset
        val bottomRightSphereTravelPathEnd =
            Offset(w * 0.92f, h * 0.95f) + bottomPathsOffset
        val bottomRightSphereTravelPath = android.graphics.Path().apply {
            moveTo(bottomRightSphereTravelPathStart.x, bottomRightSphereTravelPathStart.y)
            cubicTo(
                bottomRightSphereTravelPathControl1.x, bottomRightSphereTravelPathControl1.y,
                bottomRightSphereTravelPathControl2.x, bottomRightSphereTravelPathControl2.y,
                bottomRightSphereTravelPathEnd.x, bottomRightSphereTravelPathEnd.y
            )
        }
        val bottomRightSpherePathMeasure = android.graphics.PathMeasure(
            bottomRightSphereTravelPath,
            isVisibleGuides
        )
        val bottomRightSpherePosition = FloatArray(2)
        bottomRightSpherePathMeasure.getPosTan(
            bottomRightSpherePathMeasure.length * bottomRightSphereTravelProgress,
            bottomRightSpherePosition,
            null
        )
        val bottomRightSphereCenter = Offset(bottomRightSpherePosition[0], bottomRightSpherePosition[1])

        val bottomLeftSphereTravelPathStart =
            Offset(w * 0.1f, h * 0.97f) + bottomPathsOffset
        val bottomLeftSphereTravelPathControl1 =
            Offset(w * 0.15f, h * 0.97f) + bottomPathsOffset
        val bottomLeftSphereTravelPathControl2 =
            Offset(w * 0.15f, h * 0.98f) + bottomPathsOffset
        val bottomLeftSphereTravelPathEnd =
            Offset(w * 0.20f, h * 0.98f) + bottomPathsOffset
        val bottomLeftSphereTravelPath = android.graphics.Path().apply {
            moveTo(bottomLeftSphereTravelPathStart.x, bottomLeftSphereTravelPathStart.y)
            cubicTo(
                bottomLeftSphereTravelPathControl1.x, bottomLeftSphereTravelPathControl1.y,
                bottomLeftSphereTravelPathControl2.x, bottomLeftSphereTravelPathControl2.y,
                bottomLeftSphereTravelPathEnd.x, bottomLeftSphereTravelPathEnd.y
            )
        }
        val bottomLeftSpherePathMeasure = android.graphics.PathMeasure(
            bottomLeftSphereTravelPath,
            isVisibleGuides
        )
        val bottomLeftSpherePosition = FloatArray(2)
        bottomLeftSpherePathMeasure.getPosTan(
            bottomLeftSpherePathMeasure.length * bottomLeftSphereTravelProgress,
            bottomLeftSpherePosition,
            null
        )
        val bottomLeftSphereCenter =
            Offset(bottomLeftSpherePosition[0], bottomLeftSpherePosition[1])


        //Dark navy-indigo base
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color(0xFF0E0B26),
                    Color(0xFF140F38),
                    Color(0xFF191246)
                )
            )
        )

        //Subtle diagonal tonal sweep across the middle/lower canvas
        drawRect(
            brush = Brush.linearGradient(
                colors = listOf(
                    Color.Transparent,
                    Color(0x33341C7A),
                    Color(0x2600C6FF)
                ),
                start = Offset(w * 0.1f, h * 0.45f),
                end = Offset(w * 0.95f, h * 0.95f)
            )
        )

        // Top-right partial glowing circle
        val topRightCenter = Offset(w * 0.88f, h * 0.03f)
        val topRightRadius = w * 0.34f
        drawIntoCanvas { canvas ->
            val glowPaint = Paint().nativePaint.apply {
                isAntiAlias = true
                color = Color(0x667B2CBF).toArgb()
                maskFilter = BlurMaskFilter(topRightRadius * 0.45f, BlurMaskFilter.Blur.NORMAL)
            }
            canvas.nativeCanvas.drawCircle(
                topRightCenter.x,
                topRightCenter.y,
                topRightRadius * 1.05f,
                glowPaint
            )
        }
        // Floating pink-violet spherical glow
        val orbCenter = Offset(w * 0.26f, h * 0.8f)
        val orbRadius = w * 0.125f

        drawIntoCanvas { canvas ->
            val orbShadowPaint = Paint().nativePaint.apply {
                isAntiAlias = true
                color = Color(0x55C837AB).toArgb()
                maskFilter = BlurMaskFilter(orbRadius * 0.55f, BlurMaskFilter.Blur.NORMAL)
            }
            canvas.nativeCanvas.drawCircle(
                orbCenter.x,
                orbCenter.y + orbRadius * 0.15f,
                orbRadius * 0.95f,
                orbShadowPaint
            )
        }

        // The wave
        val baseLine = 0.8f
        val waveLeftCurveStart = Offset(0f, h * baseLine)
        val waveLeftCurveEnd = Offset(w * 0.50f, h * baseLine)
        val waveLeftCurveControl1Pos =
            Offset(w * 0.1f, h * (baseLine - controlPointVerticalDistance))
        val waveLeftCurveControl2Pos =
            Offset(w * 0.4f, h * (baseLine - controlPointVerticalDistance))
        val waveRightCurveStart = Offset(waveLeftCurveEnd.x, waveLeftCurveEnd.y)
        val waveRightCurveEnd = Offset(w, h * baseLine)
        val waveRightCurveControl1Pos =
            Offset(w * 0.6f, h * (baseLine + controlPointVerticalDistance))
        val waveRightCurveControl2Pos =
            Offset(w * 0.9f, h * (baseLine + controlPointVerticalDistance))

        drawIntoCanvas { canvas ->
            val wavePath = android.graphics.Path().apply {
                moveTo(waveLeftCurveStart.x, waveLeftCurveStart.y)
                cubicTo(
                    waveLeftCurveControl1Pos.x, waveLeftCurveControl1Pos.y,
                    waveLeftCurveControl2Pos.x, waveLeftCurveControl2Pos.y,
                    waveLeftCurveEnd.x, waveLeftCurveEnd.y
                )
                cubicTo(
                    waveRightCurveControl1Pos.x, waveRightCurveControl1Pos.y,
                    waveRightCurveControl2Pos.x, waveRightCurveControl2Pos.y,
                    waveRightCurveEnd.x, waveRightCurveEnd.y
                )
                lineTo(w, h + 70)
                lineTo(0f, h + 70)
                close()
            }

            val wavePaint = android.graphics.Paint(
                android.graphics.Paint.ANTI_ALIAS_FLAG
            ).apply {
                shader = android.graphics.LinearGradient(
                    0f, h * baseLine,
                    0f, h,
                    intArrayOf(
                        Color(0x99342078).toArgb(),
                        Color(0x99151039).toArgb()
                    ),
                    null,
                    android.graphics.Shader.TileMode.CLAMP
                )
                maskFilter = BlurMaskFilter(
                    h * 0.01f,
                    BlurMaskFilter.Blur.NORMAL
                )
            }

            canvas.nativeCanvas.drawPath(wavePath, wavePaint)
        }

        if (showTravelPathDebug) {
            drawCubicBezierDebug(
                start = waveLeftCurveStart,
                control1 = waveLeftCurveControl1Pos,
                control2 = waveLeftCurveControl2Pos,
                end = waveLeftCurveEnd
            )
            drawCubicBezierDebug(
                start = waveRightCurveStart,
                control1 = waveRightCurveControl1Pos,
                control2 = waveRightCurveControl2Pos,
                end = waveRightCurveEnd
            )
        }

        // Two bottom spheres
        val leftSphereRadius = w * 0.28f
        val rightSphereRadius = w * 0.34f

        drawIntoCanvas { canvas ->
            canvas.nativeCanvas.drawCircle(
                bottomRightSphereCenter.x,
                bottomRightSphereCenter.y,
                rightSphereRadius,
                Paint().nativePaint.apply {
                    isAntiAlias = true
                    color = Color(0xFF9AF4FF).toArgb()
                    maskFilter = BlurMaskFilter(
                        rightSphereRadius * 0.15f,
                        BlurMaskFilter.Blur.NORMAL
                    )
                    shader = android.graphics.RadialGradient(
                        bottomRightSphereCenter.x - rightSphereRadius * 0.4f,
                        bottomRightSphereCenter.y - rightSphereRadius * 0.56f,
                        rightSphereRadius * 1.5f,
                        intArrayOf(
                            Color(0xFF9AF4FF).toArgb(),
                            Color(0xFF42C9F7).toArgb(),
                            Color(0xFF416DE1).toArgb(),
                            Color(0xFF6732C5).toArgb()
                        ),
                        floatArrayOf(0f, 0.35f, 0.7f, 1f),
                        android.graphics.Shader.TileMode.CLAMP
                    )

                }
            )
        }
        drawIntoCanvas { canvas ->
            canvas.nativeCanvas.drawCircle(
                bottomLeftSphereCenter.x,
                bottomLeftSphereCenter.y,
                leftSphereRadius,
                Paint().nativePaint.apply {
                    isAntiAlias = true
                    color = Color(0xFF9AF4FF).toArgb()
                    maskFilter = BlurMaskFilter(
                        leftSphereRadius * 0.05f,
                        BlurMaskFilter.Blur.NORMAL
                    )
                    shader = android.graphics.RadialGradient(
                        bottomLeftSphereCenter.x - leftSphereRadius * 0.4f,
                        bottomLeftSphereCenter.y - leftSphereRadius * 0.56f,
                        leftSphereRadius * 1.5f,
                        intArrayOf(
                            Color(0xFFFF91D8).toArgb(),
                            Color(0xFFE842B6).toArgb(),
                            Color(0xFF773AE0).toArgb(),
                            Color(0xFF382071).toArgb()
                        ),
                        floatArrayOf(0f, 0.35f, 0.7f, 1f),
                        android.graphics.Shader.TileMode.CLAMP
                    )

                }
            )
        }
        // Subtle dark depth fade near the very bottom edge
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(
                    Color.Transparent,
                    Color(0x5509061C)
                ),
                startY = h * 0.82f,
                endY = h
            )
        )

        if (showTravelPathDebug) {
            drawCubicBezierDebug(
                start = bottomRightSphereTravelPathStart,
                control1 = bottomRightSphereTravelPathControl1,
                control2 = bottomRightSphereTravelPathControl2,
                end = bottomRightSphereTravelPathEnd
            )
            drawCubicBezierDebug(
                start = bottomLeftSphereTravelPathStart,
                control1 = bottomLeftSphereTravelPathControl1,
                control2 = bottomLeftSphereTravelPathControl2,
                end = bottomLeftSphereTravelPathEnd
            )
        }

    }
    content()
}

@PreviewLightDark
@Composable
private fun PulseBackgroundPreview() {
    PulseTheme {
        PulseBackground(
            content = {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Hello", color = PulseTheme.colors.onBackground)
                }
            },
        )
    }
}