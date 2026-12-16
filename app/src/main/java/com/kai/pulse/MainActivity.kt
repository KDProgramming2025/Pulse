package com.kai.pulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.kai.pulse.designsystem.PulseBackground
import com.kai.pulse.designsystem.PulseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PulseTheme {
                PulseBackground {
                    PulseApp(
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
