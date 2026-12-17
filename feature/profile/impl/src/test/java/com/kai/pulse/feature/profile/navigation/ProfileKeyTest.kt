package com.kai.pulse.feature.profile.navigation

import androidx.navigation3.runtime.NavKey
import com.kai.pulse.feature.profile.api.nav.ProfileKey
import kotlinx.serialization.serializer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

@Suppress("USELESS_IS_CHECK")
class ProfileKeyTest {
    @Test
    fun profileKey_isNavKey() {
        assertTrue(ProfileKey is NavKey)
    }

    @Test
    fun profileKey_isSerializable() {
        val profileSerializer = serializer<ProfileKey>()
        assertEquals(
            "com.kai.pulse.feature.profile.api.nav.ProfileKey",
            profileSerializer.descriptor.serialName
        )
    }
}