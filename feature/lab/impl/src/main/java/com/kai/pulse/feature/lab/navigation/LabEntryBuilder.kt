package com.kai.pulse.feature.lab.navigation

import androidx.compose.material3.Text
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.kai.pulse.feature.lab.api.nav.LabKey

fun EntryProviderScope<NavKey>.labEntryBuilder() {
    entry<LabKey> {
        Text("Lab destination")
    }
}