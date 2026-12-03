package com.ig.coremultiplatform

import androidx.compose.ui.window.ComposeUIViewController
import com.jack.multiplatform.App

fun MainViewController() = ComposeUIViewController(
    configure = {
        initKoin()
    }
) { App() }