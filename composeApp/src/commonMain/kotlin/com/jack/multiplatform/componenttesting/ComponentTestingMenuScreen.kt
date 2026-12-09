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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberDecoratedNavEntries
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.core.designsystem.LYTTheme
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass

@Serializable
sealed interface ComponentRoute : NavKey {
    @Serializable
    data object Menu : ComponentRoute {
        val title = "Component Testing Menu"
    }
    @Serializable
    data object Button : ComponentRoute {
        val title = "Adaptive Button"
        val description = "Test AdaptiveButton with custom colors and states"
    }
    @Serializable
    data object AlertDialog : ComponentRoute {
        val title = "Adaptive Alert Dialog"
        val description = "Test AdaptiveAlertDialog with iOS/Android styling"
    }
    @Serializable
    data object BottomSheet : ComponentRoute {
        val title = "Adaptive Bottom Sheet"
        val description = "Test AdaptiveBottomSheet with custom sheet states"
    }
}

class NavigationState(
    val startRoute: NavKey,
    topLevelRoute: MutableState<NavKey>,
    val backStacks: Map<NavKey, NavBackStack<NavKey>>,
) {
    var topLevelRoute: NavKey by topLevelRoute
    val stacksInUse: List<NavKey>
        get() = if (topLevelRoute == startRoute) {
            listOf(startRoute)
        } else {
            listOf(startRoute, topLevelRoute)
        }
}

@Composable
fun rememberNavigationState(
    startRoute: NavKey,
    topLevelRoutes: Set<NavKey>,
): NavigationState {
    val topLevelRoute = remember { mutableStateOf(startRoute) }
    
    val savedStateConfiguration = remember {
        SavedStateConfiguration {
            serializersModule = SerializersModule {
                polymorphic(NavKey::class) {
                    subclass(ComponentRoute.Menu::class)
                    subclass(ComponentRoute.Button::class)
                    subclass(ComponentRoute.AlertDialog::class)
                    subclass(ComponentRoute.BottomSheet::class)
                }
            }
        }
    }

    val backStacks = topLevelRoutes.associateWith { key -> rememberNavBackStack(savedStateConfiguration, key) }

    return remember(startRoute, topLevelRoutes) {
        NavigationState(
            startRoute = startRoute,
            topLevelRoute = topLevelRoute,
            backStacks = backStacks,
        )
    }
}

@Composable
fun NavigationState.toEntries(
    entryProvider: (NavKey) -> NavEntry<NavKey>,
): SnapshotStateList<NavEntry<NavKey>> {
    val decoratedEntries = backStacks.mapValues { (_, stack) ->
        val decorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator<NavKey>(),
        )
        rememberDecoratedNavEntries(
            backStack = stack,
            entryDecorators = decorators,
            entryProvider = entryProvider,
        )
    }

    return stacksInUse
        .flatMap { decoratedEntries[it] ?: emptyList() }
        .toMutableStateList()
}

class Navigator(val state: NavigationState) {
    fun navigate(route: NavKey) {
        if (route in state.backStacks.keys) {
            state.topLevelRoute = route
        } else {
            state.backStacks[state.topLevelRoute]?.add(route)
        }
    }

    fun goBack() {
        val currentStack = state.backStacks[state.topLevelRoute]
            ?: error("Stack for ${state.topLevelRoute} not found")
        val currentRoute = currentStack.last()

        if (currentRoute == state.topLevelRoute) {
            state.topLevelRoute = state.startRoute
        } else {
            currentStack.removeLastOrNull()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComponentTestingRoot(modifier: Modifier = Modifier) {
    LYTTheme {
        val navigationState = rememberNavigationState(
            startRoute = ComponentRoute.Menu,
            topLevelRoutes = setOf(ComponentRoute.Menu),
        )
        val navigator = remember { Navigator(navigationState) }

        val currentRoute = navigationState.backStacks[navigationState.topLevelRoute]?.last() ?: navigationState.topLevelRoute

        Scaffold(
            modifier = modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = when (currentRoute) {
                                is ComponentRoute.Menu -> ComponentRoute.Menu.title
                                is ComponentRoute.Button -> ComponentRoute.Button.title
                                is ComponentRoute.AlertDialog -> ComponentRoute.AlertDialog.title
                                is ComponentRoute.BottomSheet -> ComponentRoute.BottomSheet.title
                                else -> "Component Testing"
                            }
                        )
                    },
                    navigationIcon = {
                        if (currentRoute !is ComponentRoute.Menu) {
                            IconButton(onClick = { navigator.goBack() }) {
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

            val entryProvider: (NavKey) -> NavEntry<NavKey> = entryProvider {
                entry<ComponentRoute.Menu> {
                    ComponentMenuScreen(
                        modifier = contentModifier,
                        onNavigate = { route -> navigator.navigate(route) }
                    )
                }
                entry<ComponentRoute.Button> {
                    Column(
                        modifier = contentModifier,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        ScreenButton()
                    }
                }
                entry<ComponentRoute.AlertDialog> {
                    Column(
                        modifier = contentModifier,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        ScreenAlertDialog()
                    }
                }
                entry<ComponentRoute.BottomSheet> {
                    ScreenBottomSheet(modifier = contentModifier)
                }
            }

            NavDisplay(
                entries = navigationState.toEntries(entryProvider),
                onBack = { navigator.goBack() }
            )
        }
    }
}

@Composable
fun ComponentMenuScreen(
    modifier: Modifier = Modifier,
    onNavigate: (ComponentRoute) -> Unit,
) {
    val screens = listOf(
        ComponentRoute.Button,
        ComponentRoute.AlertDialog,
        ComponentRoute.BottomSheet
    )

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(screens) { screen ->
            val (title, description) = when (screen) {
                is ComponentRoute.Button -> screen.title to screen.description
                is ComponentRoute.AlertDialog -> screen.title to screen.description
                is ComponentRoute.BottomSheet -> screen.title to screen.description
                else -> "" to ""
            }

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
                            text = title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = description,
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
