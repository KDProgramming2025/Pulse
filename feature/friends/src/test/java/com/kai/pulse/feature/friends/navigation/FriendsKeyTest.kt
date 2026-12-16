package com.kai.pulse.feature.friends.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.serializer
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

@Suppress("USELESS_IS_CHECK")
class FriendsKeyTest {
    @Test
    fun friendsKey_isNavKey() {
        assertTrue(FriendsKey is NavKey)
    }

    @Test
    fun friendsKey_isSerializable() {
        val friendsSerializer = serializer<FriendsKey>()
        assertEquals(
            "com.kai.pulse.feature.friends.navigation.FriendsKey",
            friendsSerializer.descriptor.serialName
        )
    }
}