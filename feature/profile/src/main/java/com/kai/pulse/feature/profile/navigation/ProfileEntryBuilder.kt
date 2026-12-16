package com.kai.pulse.feature.profile.navigation

import androidx.compose.material3.Text
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey

fun EntryProviderScope<NavKey>.profileEntryBuilder() {
    entry<ProfileKey> {
        Text("Profile destination")
    }
}