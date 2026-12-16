package com.kai.pulse.navigation

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.kai.pulse.PulseApp
import com.kai.pulse.designsystem.PulseBackground
import com.kai.pulse.designsystem.PulseTheme
import org.junit.Rule
import org.junit.Test

class PulseNavigationHostTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun switchingTabs_displaysTheCorrespondingDestination() {
        composeTestRule.setContent {
            PulseTheme {
                PulseBackground {
                    PulseApp()
                }
            }
        }

        // Initially, Friends is displayed.
        composeTestRule
            .onNodeWithText("Friends destination")
            .assertIsDisplayed()

        // Navigate to Lab.
        composeTestRule
            .onNodeWithText("Lab")
            .performClick()

        composeTestRule
            .onNodeWithText("Lab destination")
            .assertIsDisplayed()

        // Navigate to Profile.
        composeTestRule
            .onNodeWithText("Profile")
            .performClick()

        composeTestRule
            .onNodeWithText("Profile destination")
            .assertIsDisplayed()

        // Switching back to Friends should work too.
        composeTestRule
            .onNodeWithText("Friends")
            .performClick()

        composeTestRule
            .onNodeWithText("Friends destination")
            .assertIsDisplayed()
    }
}