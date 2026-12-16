package com.kai.pulse.navigation

import androidx.navigation3.runtime.entryProvider
import com.kai.pulse.feature.friends.navigation.friendsEntryBuilder
import com.kai.pulse.feature.lab.navigation.labEntryBuilder
import com.kai.pulse.feature.profile.navigation.profileEntryBuilder

fun appEntryProvider() = entryProvider {
    friendsEntryBuilder()
    labEntryBuilder()
    profileEntryBuilder()
}