package com.jack.multiplatform.componenttesting

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.mohamedrejeb.calf.ui.dialog.AdaptiveAlertDialog
import com.mohamedrejeb.calf.ui.dialog.uikit.AlertDialogIosActionStyle
import com.mohamedrejeb.calf.ui.dialog.uikit.AlertDialogIosStyle

@Composable
fun ScreenAlertDialog(modifier: Modifier = Modifier) {
    var showDialog by remember { mutableStateOf(false) }

    Button(
        onClick = { showDialog = true },
    ) {
        Text("Show Alert Dialog")
    }

    if (showDialog) {
        AdaptiveAlertDialog(
            onConfirm = {
                showDialog = false
            },
            onDismiss = {
                showDialog = false
            },
            confirmText = "OK",
            dismissText = "Cancel",
            title = "Alert Dialog",
            text = "This is a native alert dialog from Calf",
            iosDialogStyle = AlertDialogIosStyle.Alert, // or ActionSheet
            iosConfirmButtonStyle = AlertDialogIosActionStyle.Default,
            iosDismissButtonStyle = AlertDialogIosActionStyle.Destructive,
        )
    }
}