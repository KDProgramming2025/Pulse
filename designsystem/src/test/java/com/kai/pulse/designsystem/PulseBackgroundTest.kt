package com.kai.pulse.designsystem

import androidx.compose.ui.geometry.Offset
import org.junit.Assert.assertEquals
import org.junit.Test

class PulseBackgroundTest {

    @Test
    fun lowPassTiltPositionDampensSensorChanges() {
        val filtered = lowPassTiltPosition(
            current = Offset(0.5f, 0.5f),
            target = Offset(1f, 0f)
        )

        assertEquals(0.675f, filtered.x, 0.0001f)
        assertEquals(0.325f, filtered.y, 0.0001f)
    }
}
