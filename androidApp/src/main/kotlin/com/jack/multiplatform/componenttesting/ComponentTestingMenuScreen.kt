package com.jack.multiplatform.componenttesting

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.core.designsystem.LYTTheme

sealed class ComponentScreen(val title: String, val description: String) {
    object Menu : ComponentScreen("Component Testing Menu", "")
    object Button : ComponentScreen("Adaptive Button", "Test AdaptiveButton with custom colors and states")
    object AlertDialog : ComponentScreen("Adaptive Alert Dialog", "Test AdaptiveAlertDialog with iOS/Android styling")
    object BottomSheet : ComponentScreen("Adaptive Bottom Sheet", "Test AdaptiveBottomSheet with custom sheet states")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentTestingRoot(modifier: Modifier = Modifier) {
    LYTTheme {
        var currentScreen by remember { mutableStateOf<ComponentScreen>(ComponentScreen.Menu) }

        Scaffold(
            modifier = modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = when (currentScreen) {
                                is ComponentScreen.Menu -> "Component Testing Menu"
                                else -> currentScreen.title
                            }
                        )
                    },
                    navigationIcon = {
                        if (currentScreen !is ComponentScreen.Menu) {
                            IconButton(onClick = { currentScreen = ComponentScreen.Menu }) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = "Back to Menu"
                                )
                            }
                        }
                    }
                )
            }
        ) { innerPadding ->
            val contentModifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)

            when (currentScreen) {
                is ComponentScreen.Menu -> {
                    ComponentMenuScreen(
                        modifier = contentModifier,
                        onNavigate = { screen -> currentScreen = screen }
                    )
                }
                is ComponentScreen.Button -> {
                    Column(
                        modifier = contentModifier,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        ScreenButton()
                    }
                }
                is ComponentScreen.AlertDialog -> {
                    Column(
                        modifier = contentModifier,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        ScreenAlertDialog()
                    }
                }
                is ComponentScreen.BottomSheet -> {
                    ScreenBottomSheet(modifier = contentModifier)
                }
            }
        }
    }
}

@Composable
fun ComponentMenuScreen(
    modifier: Modifier = Modifier,
    onNavigate: (ComponentScreen) -> Unit
) {
    val screens = listOf(
        ComponentScreen.Button,
        ComponentScreen.AlertDialog,
        ComponentScreen.BottomSheet
    )

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(screens) { screen ->
            Card(
                onClick = { onNavigate(screen) },
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = screen.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = screen.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
