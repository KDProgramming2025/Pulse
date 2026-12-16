package com.kai.pulse.feature.friends.navigation

import androidx.compose.material3.Text
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey

fun EntryProviderScope<NavKey>.friendsEntryBuilder() {
    entry<FriendsKey> {
        Text("Friends destination")
    }
}