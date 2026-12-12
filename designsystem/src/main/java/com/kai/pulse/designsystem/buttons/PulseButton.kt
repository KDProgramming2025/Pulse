package com.kai.pulse.designsystem.buttons

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import com.kai.pulse.designsystem.PulseTheme

@Composable
fun PulseButton(modifier: Modifier = Modifier, onClick: () -> Unit, text: String) {
    Button(onClick = onClick, modifier = modifier) {
        Text(text = text)
    }
}

@PreviewLightDark
@Composable
private fun PulseButtonPreview() {
    PulseTheme {
        PulseButton(onClick = {}, text = "Click me!")
    }
}
