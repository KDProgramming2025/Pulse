package com.kai.pulse.designsystem.tools

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.IntSize
import kotlin.math.roundToInt

data class DeviceTiltReading(
    val pitchDegrees: Float,
    val rollDegrees: Float,
    val xPositionPx: Int,
    val yPositionPx: Int
)

sealed interface DeviceTiltSensorState {
    data object Unavailable : DeviceTiltSensorState

    data object WaitingForReading : DeviceTiltSensorState

    data class Reading(val tilt: DeviceTiltReading) : DeviceTiltSensorState
}

private const val MAX_TILT_DEGREES = 45f

internal fun mapTiltDegreesToWindowCoordinate(
    tiltDegrees: Float,
    dimensionPx: Int
): Int? {
    require(dimensionPx > 0) {
        "Window dimension must be positive"
    }

    if (!tiltDegrees.isFinite()) return null

    val normalizedTilt = tiltDegrees.coerceIn(-MAX_TILT_DEGREES, MAX_TILT_DEGREES) /
        MAX_TILT_DEGREES
    return (((normalizedTilt + 1f) / 2f) * (dimensionPx - 1)).roundToInt()
}

@Composable
fun rememberDeviceTiltSensorState(): DeviceTiltSensorState {
    val context = LocalContext.current
    val windowSizeState = rememberUpdatedState(LocalWindowInfo.current.containerSize)
    val sensorManager = remember(context) {
        checkNotNull(context.getSystemService(Context.SENSOR_SERVICE) as? SensorManager) {
            "Sensor service is unavailable"
        }
    }
    val rotationVectorSensor = remember(sensorManager) {
        sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
    }
    var state by remember(rotationVectorSensor) {
        mutableStateOf(
            if (rotationVectorSensor == null) {
                DeviceTiltSensorState.Unavailable
            } else {
                DeviceTiltSensorState.WaitingForReading
            }
        )
    }

    DisposableEffect(sensorManager, rotationVectorSensor) {
        if (rotationVectorSensor == null) {
            onDispose {}
        } else {
            val rotationMatrix = FloatArray(9)
            val orientation = FloatArray(3)
            val listener = object : SensorEventListener {
                override fun onSensorChanged(event: SensorEvent) {
                    SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
                    SensorManager.getOrientation(rotationMatrix, orientation)

                    val windowSize: IntSize = windowSizeState.value
                    if (windowSize.width <= 0 || windowSize.height <= 0) return

                    val pitchDegrees = Math.toDegrees(orientation[1].toDouble()).toFloat()
                    val rollDegrees = Math.toDegrees(orientation[2].toDouble()).toFloat()
                    val xPositionPx = mapTiltDegreesToWindowCoordinate(
                        rollDegrees,
                        windowSize.width
                    ) ?: return
                    val yPositionPx = mapTiltDegreesToWindowCoordinate(
                        pitchDegrees,
                        windowSize.height
                    ) ?: return

                    state = DeviceTiltSensorState.Reading(
                        DeviceTiltReading(
                            pitchDegrees = pitchDegrees,
                            rollDegrees = rollDegrees,
                            xPositionPx = xPositionPx,
                            yPositionPx = yPositionPx
                        )
                    )
                }

                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
            }

            if (!sensorManager.registerListener(
                    listener,
                    rotationVectorSensor,
                    SensorManager.SENSOR_DELAY_UI
                )
            ) {
                state = DeviceTiltSensorState.Unavailable
            }

            onDispose {
                sensorManager.unregisterListener(listener)
            }
        }
    }

    return state
}
