package com.kai.pulse.designsystem

import android.graphics.BlurMaskFilter
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.InfiniteRepeatableSpec
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.kai.pulse.designsystem.graphics.drawCubicBezierDebug

@Composable
fun PulseBackground(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit = {}
) {
    val transition = rememberInfiniteTransition()
    val showTravelPathDebug = LocalInspectionMode.current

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
                durationMillis = 4_000,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bottomRightSphereTravelProgress"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val travelPathStart = Offset(w * 0.82f, h * 0.98f)
        val travelPathControl1 = Offset(w * 0.94f, h * 0.94f)
        val travelPathControl2 = Offset(w * 0.96f, h * 0.80f)
        val travelPathEnd = Offset(w * 0.88f, h * 0.85f)
        val bottomRightSphereTravelPath = android.graphics.Path().apply {
            moveTo(travelPathStart.x, travelPathStart.y)
            cubicTo(
                travelPathControl1.x, travelPathControl1.y,
                travelPathControl2.x, travelPathControl2.y,
                travelPathEnd.x, travelPathEnd.y
            )
        }
        val spherePathMeasure = android.graphics.PathMeasure(
            bottomRightSphereTravelPath,
            false
        )
        val spherePosition = FloatArray(2)
        spherePathMeasure.getPosTan(
            spherePathMeasure.length * bottomRightSphereTravelProgress,
            spherePosition,
            null
        )
        val rightSphereCenter = Offset(spherePosition[0], spherePosition[1])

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
        drawIntoCanvas { canvas ->
            val wavePath = android.graphics.Path().apply {
                moveTo(0f, h * baseLine)
                cubicTo(
                    w * 0.1f, h * (baseLine - controlPointVerticalDistance),
                    w * 0.4f, h * (baseLine - controlPointVerticalDistance),
                    w * 0.50f, h * baseLine
                )
                cubicTo(
                    w * 0.6f, h * (baseLine + controlPointVerticalDistance),
                    w * 0.9f, h * (baseLine + controlPointVerticalDistance),
                    w, h * baseLine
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

        // Two bottom spheres
        val leftSphereCenter = Offset(w * 0.16f, h)
        val leftSphereRadius = w * 0.28f
        val rightSphereRadius = w * 0.34f


        drawIntoCanvas { canvas ->
            canvas.nativeCanvas.drawCircle(
                rightSphereCenter.x,
                rightSphereCenter.y,
                rightSphereRadius,
                Paint().nativePaint.apply {
                    isAntiAlias = true
                    color = Color(0xFF9AF4FF).toArgb()
                    maskFilter = BlurMaskFilter(
                        rightSphereRadius * 0.15f,
                        BlurMaskFilter.Blur.NORMAL
                    )
                    shader = android.graphics.RadialGradient(
                        rightSphereCenter.x - rightSphereRadius * 0.4f,
                        rightSphereCenter.y - rightSphereRadius * 0.56f,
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
                leftSphereCenter.x,
                leftSphereCenter.y,
                rightSphereRadius,
                Paint().nativePaint.apply {
                    isAntiAlias = true
                    color = Color(0xFF9AF4FF).toArgb()
                    maskFilter = BlurMaskFilter(
                        rightSphereRadius * 0.05f,
                        BlurMaskFilter.Blur.NORMAL
                    )
                    shader = android.graphics.RadialGradient(
                        leftSphereCenter.x - leftSphereRadius * 0.4f,
                        leftSphereCenter.y - leftSphereRadius * 0.56f,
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
                start = travelPathStart,
                control1 = travelPathControl1,
                control2 = travelPathControl2,
                end = travelPathEnd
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
            }
        )
    }
}