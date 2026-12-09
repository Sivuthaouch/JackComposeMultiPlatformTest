package com.jack.multiplatform

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.core.designsystem.LYTTheme
import com.jack.multiplatform.componenttesting.ComponentTestingRoot

@Composable
fun App() = LYTTheme {
    ComponentTestingRoot()
}

@Preview
@Composable
fun AppPreview() {
    App()
}
