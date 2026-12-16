package com.kai.pulse.designsystem.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.kai.pulse.designsystem.PulseSize
import com.kai.pulse.designsystem.PulseSpacing
import com.kai.pulse.designsystem.PulseTheme
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.glass.GlassOptics
import dev.chrisbanes.haze.rememberHazeState


@Composable
fun PulseBottomNavigation(
    modifier: Modifier = Modifier,
    hazeState: HazeState,
    selectedDestination: PulseDestination,
    onDestinationSelected: (PulseDestination) -> Unit
) {
    NavigationBar(
        containerColor = Color.Unspecified,
        contentColor = Color.Unspecified,
        modifier = modifier
            .pulseBottomNavigationGlass(
                hazeState = hazeState,
                optics = GlassOptics.regular,
                tint = PulseTheme.colors.background.copy(alpha = 0.08f),
                specularIntensity = 0.1f,
                backgroundColors = listOf(
                    PulseTheme.colors.background.copy(alpha = 0.5f),
                    PulseTheme.colors.background2.copy(alpha = 0.5f),
                    PulseTheme.colors.background3.copy(alpha = 0.5f)
                ),
                borderColor = PulseTheme.colors.primaryContainer,
                highlightColor = PulseTheme.colors.secondary,
                cornerRadius = 40.dp,
            )
            .padding(top = PulseSpacing.Lg)
    ) {
        PulseDestination.entries.forEach { destination ->
            NavigationBarItem(
                selected = destination == selectedDestination,
                onClick = { onDestinationSelected(destination) },
                icon = {
                    Icon(
                        modifier = Modifier.size(PulseSize.IconLarge),
                        painter = painterResource(
                            destination.getIcon(
                                destination == selectedDestination
                            )
                        ),
                        contentDescription = destination.title,
                        tint = if (destination == selectedDestination) {
                            PulseTheme.colors.primary
                        } else {
                            PulseTheme.colors.onBackground
                        }
                    )
                },
                label = {
                    Text(
                        text = destination.title,
                        color = if (destination == selectedDestination) {
                            PulseTheme.colors.primary
                        } else {
                            PulseTheme.colors.onBackground
                        }
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

@PreviewLightDark
@Composable
fun PulseBottomNavigationPreview(modifier: Modifier = Modifier) {
    PulseTheme {
        val hazeState = rememberHazeState()
        PulseBottomNavigation(
            modifier = modifier,
            hazeState = hazeState,
            selectedDestination = PulseDestination.LAB,
            onDestinationSelected = {}
        )
    }
}
