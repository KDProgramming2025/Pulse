package com.kai.pulse.feature.lab.navigation

import androidx.navigation3.runtime.NavKey
import com.kai.pulse.feature.lab.api.nav.LabKey
import kotlinx.serialization.serializer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

@Suppress("USELESS_IS_CHECK")
class LabKeyTest {
    @Test
    fun labKey_isNavKey() {
        assertTrue(LabKey is NavKey)
    }

    @Test
    fun labKey_isSerializable() {
        val labSerializer = serializer<LabKey>()
        assertEquals(
            "com.kai.pulse.feature.lab.api.nav.LabKey",
            labSerializer.descriptor.serialName
        )
    }
}