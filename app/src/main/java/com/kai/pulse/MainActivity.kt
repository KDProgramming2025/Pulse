package com.kai.pulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.unit.dp
import com.kai.pulse.designsystem.PulseBackground
import com.kai.pulse.designsystem.PulseTheme
import com.kai.pulse.designsystem.buttons.PulseButton
import com.kai.pulse.designsystem.navigation.PulseBottomNavigation
import com.kai.pulse.designsystem.navigation.PulseDestination
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PulseTheme {
                PulseBackground {
                    AppContent(modifier = Modifier.fillMaxSize())
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        PulseButton(
            text = "Hello $name!",
            onClick = {},
            modifier = Modifier
        )
    }
}

@Composable
private fun AppContent(modifier: Modifier = Modifier) {

    var selectedDestination by remember { mutableStateOf(PulseDestination.FRIENDS) }
    val hazeState = rememberHazeState()

    Scaffold(
        contentColor = Color.Unspecified,
        containerColor = Color.Unspecified,
        modifier = modifier,
        bottomBar = {
            PulseBottomNavigation(
                hazeState = hazeState,
                selectedDestination = selectedDestination,
                onDestinationSelected = { destination ->
                    selectedDestination = destination
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .hazeSource(hazeState),
            contentAlignment = Alignment.Center
        ) {
            Greeting(
                name = "Android",
                modifier = Modifier
            )
        }
    }
}

@PreviewLightDark
@Composable
fun AppPreview() {
    PulseTheme {
        PulseBackground {
            AppContent(modifier = Modifier.fillMaxSize())
        }
    }
}
