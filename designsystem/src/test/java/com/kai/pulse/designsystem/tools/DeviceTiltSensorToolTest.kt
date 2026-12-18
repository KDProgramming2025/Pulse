package com.kai.pulse.designsystem.tools

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class DeviceTiltSensorToolTest {

    @Test
    fun neutralTiltMapsToWindowCenter() {
        assertEquals(540, mapTiltDegreesToWindowCoordinate(0f, 1080))
        assertEquals(960, mapTiltDegreesToWindowCoordinate(0f, 1920))
    }

    @Test
    fun maximumTiltMapsToWindowEdges() {
        assertEquals(0, mapTiltDegreesToWindowCoordinate(-45f, 1080))
        assertEquals(1079, mapTiltDegreesToWindowCoordinate(45f, 1080))
    }

    @Test
    fun tiltBeyondMaximumIsClampedToWindowEdges() {
        assertEquals(0, mapTiltDegreesToWindowCoordinate(-90f, 1080))
        assertEquals(1079, mapTiltDegreesToWindowCoordinate(90f, 1080))
    }

    @Test
    fun nonFiniteTiltIsIgnored() {
        assertNull(mapTiltDegreesToWindowCoordinate(Float.NaN, 1080))
        assertNull(mapTiltDegreesToWindowCoordinate(Float.POSITIVE_INFINITY, 1080))
        assertNull(mapTiltDegreesToWindowCoordinate(Float.NEGATIVE_INFINITY, 1080))
    }
}
