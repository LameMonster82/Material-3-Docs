package samples.adaptive

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.Posture
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.layout.SupportingPaneScaffold
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.material3.adaptive.navigation.rememberSupportingPaneScaffoldNavigator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.computeWindowSizeClass
import kotlinx.coroutines.launch

/* ---------------- Window size classes ---------------- */

/** Bar at the bottom on narrow windows, rail at the side on wider ones. */
@Composable
private fun AppLayout(sizeClass: WindowSizeClass) {
    var selected by remember { mutableIntStateOf(0) }
    val items = listOf("Home" to Icons.Filled.Home, "Favorites" to Icons.Filled.Favorite, "Settings" to Icons.Filled.Settings)
    val content = @Composable { modifier: Modifier ->
        Box(modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceContainerLow), contentAlignment = Alignment.Center) {
            Text(items[selected].first)
        }
    }
    if (sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)) {
        Row {
            NavigationRail {
                items.forEachIndexed { i, (label, icon) ->
                    NavigationRailItem(selected = selected == i, onClick = { selected = i }, icon = { Icon(icon, null) }, label = { Text(label) })
                }
            }
            content(Modifier.weight(1f))
        }
    } else {
        Column {
            content(Modifier.weight(1f))
            NavigationBar {
                items.forEachIndexed { i, (label, icon) ->
                    NavigationBarItem(selected = selected == i, onClick = { selected = i }, icon = { Icon(icon, null) }, label = { Text(label) })
                }
            }
        }
    }
}

// example: adaptive.nav.compact
// title: A narrow window: navigation bar at the bottom
@Composable
fun AdaptiveNavCompact() {
    // In an app: val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 360, heightDp = 640)
    Box(Modifier.size(360.dp, 400.dp)) { AppLayout(sizeClass) }
}

// example: adaptive.nav.medium
// title: A wider window: navigation rail at the side
@Composable
fun AdaptiveNavMedium() {
    // In an app: val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 600, heightDp = 480)
    Box(Modifier.size(600.dp, 320.dp)) { AppLayout(sizeClass) }
}

/* ---------------- List-detail ---------------- */

private val messages = listOf("Lunch on Friday?", "Your order has shipped", "Photos from the trip", "Meeting notes")

/** A list of messages and the selected one. Works with one pane or two. */
@Composable
private fun Inbox(windowWidthDp: Int) {
    val scope = rememberCoroutineScope()
    // The navigator decides which panes show. In an app, call it without arguments:
    // it reads the window size itself.
    val navigator = rememberListDetailPaneScaffoldNavigator<Int>(
        scaffoldDirective = calculatePaneScaffoldDirective(
            WindowAdaptiveInfo(WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = windowWidthDp, heightDp = 480), Posture()),
        ),
    )
    val selected = navigator.currentDestination?.contentKey

    ListDetailPaneScaffold(
        directive = navigator.scaffoldDirective,
        scaffoldState = navigator.scaffoldState,
        listPane = {
            AnimatedPane {
                LazyColumn {
                    itemsIndexed(messages) { index, message ->
                        ListItem(
                            headlineContent = { Text(message) },
                            colors = ListItemDefaults.colors(
                                containerColor = if (index == selected) MaterialTheme.colorScheme.secondaryContainer
                                else MaterialTheme.colorScheme.surface,
                            ),
                            modifier = Modifier.clickable {
                                scope.launch { navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, index) }
                            },
                        )
                    }
                }
            }
        },
        detailPane = {
            AnimatedPane {
                Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceContainerLow).padding(16.dp)) {
                    // Only needed when the list is hidden (one pane).
                    if (navigator.canNavigateBack()) {
                        IconButton(onClick = { scope.launch { navigator.navigateBack() } }) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                        }
                    }
                    Text(selected?.let { messages[it] } ?: "Pick a message", style = MaterialTheme.typography.titleLarge)
                }
            }
        },
    )
}

// example: adaptive.listdetail.compact
// title: On a phone: only the list shows
@Composable
fun ListDetailCompact() {
    Box(Modifier.size(360.dp, 300.dp)) { Inbox(windowWidthDp = 360) }
}

// example: adaptive.listdetail.expanded
// title: On a wide window: list and detail side by side
@Composable
fun ListDetailExpanded() {
    Box(Modifier.size(840.dp, 300.dp)) { Inbox(windowWidthDp = 840) }
}

/* ---------------- Supporting pane ---------------- */

// example: adaptive.supporting
// title: A main pane with a supporting pane next to it
@Composable
fun SupportingPaneExample() {
    // In an app, call it without arguments: it reads the window size itself.
    val navigator = rememberSupportingPaneScaffoldNavigator(
        scaffoldDirective = calculatePaneScaffoldDirective(
            WindowAdaptiveInfo(WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 840, heightDp = 480), Posture()),
        ),
    )
    Box(Modifier.size(840.dp, 260.dp)) {
        SupportingPaneScaffold(
            directive = navigator.scaffoldDirective,
            scaffoldState = navigator.scaffoldState,
            mainPane = {
                AnimatedPane {
                    Column(Modifier.fillMaxSize().padding(16.dp)) {
                        Text("Pasta with tomatoes", style = MaterialTheme.typography.headlineSmall)
                        Text("Boil the pasta. Fry garlic in olive oil, add the tomatoes and cook for 10 minutes.")
                    }
                }
            },
            supportingPane = {
                AnimatedPane {
                    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceContainerLow).padding(16.dp)) {
                        Text("Similar recipes", style = MaterialTheme.typography.titleMedium)
                        Text("Pesto pasta")
                        Text("Tomato soup")
                    }
                }
            },
        )
    }
}
