package com.kai.pulse.designsystem.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.kai.pulse.designsystem.PulseTheme
import dev.chrisbanes.haze.rememberHazeState
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test

class PulseBottomNavigationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun displaysAllDestinations_andSelectsClickedDestination() {

        var selectedDestination by mutableStateOf(PulseDestination.FRIENDS)

        composeTestRule.setContent {
            val hazeState = rememberHazeState()
            PulseTheme {
                PulseBottomNavigation(
                    hazeState = hazeState,
                    selectedDestination = selectedDestination,
                    onDestinationSelected = {
                        selectedDestination = it
                    }
                )
            }
        }

        composeTestRule
            .onNodeWithText(PulseDestination.PROFILE.title)
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText(PulseDestination.FRIENDS.title)
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText(PulseDestination.LAB.title)
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText(PulseDestination.FRIENDS.title)
            .assertIsSelected()

        composeTestRule
            .onNodeWithText(PulseDestination.LAB.title)
            .performClick()

        composeTestRule
            .onNodeWithText(PulseDestination.LAB.title)
            .assertIsSelected()

        composeTestRule
            .onNodeWithText(PulseDestination.FRIENDS.title)
            .assertIsNotSelected()

        composeTestRule.runOnIdle {
            assertEquals(
                PulseDestination.LAB,
                selectedDestination
            )
        }
    }
}
