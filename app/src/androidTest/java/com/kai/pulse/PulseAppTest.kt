package com.kai.pulse

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onRoot
import androidx.compose.ui.unit.dp
import com.kai.pulse.designsystem.PulseBackground
import com.kai.pulse.designsystem.PulseTheme
import com.kai.pulse.designsystem.testing.PulseTestTags
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class PulseAppTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun bottomNavigation_isPositionedAtBottomOfAppContent() {
        composeTestRule.setContent {
            PulseTheme {
                PulseBackground {
                    PulseApp()
                }
            }
        }

        val navigation =
            composeTestRule
                .onNodeWithTag(PulseTestTags.BOTTOM_NAV)

        navigation.assertIsDisplayed()

        val navigationBounds = navigation.getUnclippedBoundsInRoot()
        val rootBounds = composeTestRule.onRoot().getUnclippedBoundsInRoot()

        assertTrue(
            "Navigation should be shown at the bottom of the screen: " +
                    "nav bottom: ${navigationBounds.bottom} screen bottom: " +
                    "${rootBounds.bottom - 2.dp}",
            navigationBounds.bottom >= rootBounds.bottom - 2.dp
        )
    }
}