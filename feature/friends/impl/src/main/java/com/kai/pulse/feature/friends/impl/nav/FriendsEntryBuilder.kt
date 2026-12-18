package com.kai.pulse.feature.friends.impl.nav

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.kai.pulse.designsystem.PulseTheme
import com.kai.pulse.feature.friends.api.nav.FriendsKey
import kotlin.math.roundToInt

fun EntryProviderScope<NavKey>.friendsEntryBuilder() {
    entry<FriendsKey> {
        val framesPerSecond = rememberFramesPerSecond()
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column {
                Text("Frame rate", color = PulseTheme.colors.onBackground)
                Text(
                    framesPerSecond?.let { "$it FPS" } ?: "Measuring FPS...",
                    color = PulseTheme.colors.onBackground
                )
            }
        }
    }
}

@Composable
private fun rememberFramesPerSecond(): Int? {
    var framesPerSecond by remember { mutableStateOf<Int?>(null) }

    LaunchedEffect(Unit) {
        var windowStartNanos: Long? = null
        var framesInWindow = 0

        while (true) {
            val frameTimeNanos = withFrameNanos { it }
            val startNanos = windowStartNanos
            if (startNanos == null) {
                windowStartNanos = frameTimeNanos
            } else {
                framesInWindow++
                val elapsedNanos = frameTimeNanos - startNanos
                if (elapsedNanos >= 1_000_000_000L) {
                    framesPerSecond = (
                        framesInWindow * 1_000_000_000.0 / elapsedNanos
                        ).roundToInt()
                    windowStartNanos = frameTimeNanos
                    framesInWindow = 0
                }
            }
        }
    }

    return framesPerSecond
}
