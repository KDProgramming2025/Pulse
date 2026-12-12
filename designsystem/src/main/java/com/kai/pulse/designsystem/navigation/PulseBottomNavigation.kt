package com.kai.pulse.designsystem.navigation

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.kai.pulse.designsystem.PulseTheme

@Composable
fun PulseBottomNavigation(
    modifier: Modifier = Modifier,
    selectedDestination: PulseDestination,
    onDestinationSelected: (PulseDestination) -> Unit
) {
    NavigationBar(modifier = modifier){
        PulseDestination.entries.forEach { destination ->
            NavigationBarItem(
                selected = destination == selectedDestination,
                onClick = { onDestinationSelected(destination) },
                icon = {},
                label = {
                    Text(text = destination.title)
                }
            )
        }
    }
}

@PreviewLightDark
@Composable
fun PulseBottomNavigationPreview(modifier: Modifier = Modifier) {
    PulseTheme {
        PulseBottomNavigation(
            modifier = modifier,
            selectedDestination = PulseDestination.LAB,
            onDestinationSelected = {}
        )
    }
}
