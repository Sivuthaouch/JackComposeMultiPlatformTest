package com.jack.multiplatform.componenttesting


import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.mohamedrejeb.calf.ui.button.AdaptiveButton

@Composable
fun ScreenButton(modifier: Modifier = Modifier) {
    AdaptiveButton(
        onClick = { println("Button clicked!") },
    ) {
        Text("Adaptive Button")
    }

// With custom colors
    AdaptiveButton(
        onClick = { /* Handle click */ },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Blue,
            contentColor = Color.White,
        ),
    ) {
        Text("Custom Colors")
    }

// Disabled button
    AdaptiveButton(
        onClick = { /* Handle click */ },
        enabled = false,
    ) {
        Text("Disabled")
    }
}