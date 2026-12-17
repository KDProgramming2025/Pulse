package com.kai.pulse.feature.friends.impl.nav

import androidx.compose.material3.Text
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.kai.pulse.feature.friends.api.nav.FriendsKey

fun EntryProviderScope<NavKey>.friendsEntryBuilder() {
    entry<FriendsKey> {
        Text("Friends destination")
    }
}