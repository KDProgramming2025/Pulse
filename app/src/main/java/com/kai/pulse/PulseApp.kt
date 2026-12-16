package com.kai.pulse

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import com.kai.pulse.designsystem.navigation.PulseBottomNavigation
import com.kai.pulse.designsystem.navigation.PulseDestination
import com.kai.pulse.designsystem.testing.PulseTestTags
import com.kai.pulse.feature.friends.navigation.FriendsKey
import com.kai.pulse.feature.lab.navigation.LabKey
import com.kai.pulse.feature.profile.navigation.ProfileKey
import com.kai.pulse.navigation.PulseNavigationHost
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

@Composable
fun PulseApp(
    modifier: Modifier = Modifier
) {
    val backStack = rememberNavBackStack(FriendsKey)
    val hazeState = rememberHazeState()

    val selectedDestination = when (backStack.firstOrNull()) {
        LabKey -> PulseDestination.LAB
        ProfileKey -> PulseDestination.PROFILE
        else -> PulseDestination.FRIENDS
    }

    Scaffold(
        modifier = modifier,
        containerColor = androidx.compose.ui.graphics.Color.Transparent,
        contentColor = androidx.compose.ui.graphics.Color.Unspecified,
        bottomBar = {
            PulseBottomNavigation(
                modifier = Modifier.testTag(PulseTestTags.BOTTOM_NAV),
                hazeState = hazeState,
                selectedDestination = selectedDestination,
                onDestinationSelected = { destination ->
                    val key: NavKey = when (destination) {
                        PulseDestination.FRIENDS -> FriendsKey
                        PulseDestination.LAB -> LabKey
                        PulseDestination.PROFILE -> ProfileKey
                    }

                    // Tabs are root destinations, not a history of tab selections.
                    while (backStack.size > 1) {
                        backStack.removeLastOrNull()
                    }
                    backStack[0] = key
                }
            )
        }
    ) { innerPadding ->
        PulseNavigationHost(
            backStack = backStack,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .hazeSource(hazeState)
        )
    }
}