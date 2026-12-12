package com.kai.pulse

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.kai.pulse.designsystem.buttons.PulseButton
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class ExampleInstrumentedTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun pulseButton_displaysLabel_andRespondsToClick() {

        var pulseButtonClicked = false
        composeTestRule.setContent {
            PulseButton(
                text = "Continue",
                onClick = {
                    pulseButtonClicked = true
                }
            )
        }

        composeTestRule
            .onNodeWithText("Continue")
            .assertIsDisplayed()

        composeTestRule
            .onNodeWithText("Continue")
            .performClick()

        assertTrue(pulseButtonClicked)
    }
}
