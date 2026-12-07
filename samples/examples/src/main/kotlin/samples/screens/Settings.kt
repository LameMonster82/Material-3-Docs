package samples.screens.settings

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.Posture
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.layout.AnimatedPane
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffold
import androidx.compose.material3.adaptive.layout.ListDetailPaneScaffoldRole
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation.rememberListDetailPaneScaffoldNavigator
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.computeWindowSizeClass
import kotlinx.coroutines.launch

/** One settings category: shown in the list, and its switches shown in the detail pane. */
private data class Category(val title: String, val summary: String, val icon: ImageVector, val switches: List<String>)

private val categories = listOf(
    Category("General", "Language, startup", Icons.Filled.Settings, listOf("Open at startup", "Check for updates", "Send usage data")),
    Category("Notifications", "Sounds, badges", Icons.Filled.Notifications, listOf("Allow notifications", "Play a sound", "Show badges")),
    Category("Privacy", "Permissions, history", Icons.Filled.Lock, listOf("Keep history", "Use location", "Personalized suggestions")),
    Category("About", "Version 2.4.1", Icons.Filled.Info, listOf("Beta updates")),
)

/** The whole screen. On a wide window the list and the open category show side by side. */
@Composable
private fun SettingsScreen(sizeClass: WindowSizeClass) {
    val scope = rememberCoroutineScope()
    // In an app, call rememberListDetailPaneScaffoldNavigator<Int>() without arguments:
    // it reads the window size itself.
    val navigator = rememberListDetailPaneScaffoldNavigator<Int>(
        scaffoldDirective = calculatePaneScaffoldDirective(WindowAdaptiveInfo(sizeClass, Posture())),
    )
    // The open category. On a wide window, show the first one until the user picks another.
    val open = navigator.currentDestination?.contentKey ?: 0
    // All switch values, by name. Kept here so they survive switching categories.
    val values = remember { mutableStateMapOf("Open at startup" to true, "Allow notifications" to true, "Show badges" to true) }

    ListDetailPaneScaffold(
        directive = navigator.scaffoldDirective,
        scaffoldState = navigator.scaffoldState,
        listPane = {
            AnimatedPane {
                Column {
                    TopAppBar(title = { Text("Settings") })
                    LazyColumn {
                        itemsIndexed(categories) { index, category ->
                            ListItem(
                                onClick = { scope.launch { navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, index) } },
                                selected = index == open && navigator.scaffoldDirective.maxHorizontalPartitions > 1,
                                leadingContent = { Icon(category.icon, contentDescription = null) },
                                supportingContent = { Text(category.summary) },
                            ) { Text(category.title) }
                        }
                    }
                }
            }
        },
        detailPane = {
            AnimatedPane {
                CategoryDetail(
                    category = categories[open],
                    values = values,
                    // A back button only when the list is hidden (one pane).
                    onBack = if (navigator.canNavigateBack()) ({ scope.launch { navigator.navigateBack() } }) else null,
                )
            }
        },
    )
}

/** The switches of one category, as a segmented group: only the outer corners are round. */
@Composable
private fun CategoryDetail(category: Category, values: MutableMap<String, Boolean>, onBack: (() -> Unit)?) {
    Column {
        TopAppBar(
            title = { Text(category.title) },
            navigationIcon = {
                if (onBack != null) IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
            },
        )
        Column(
            Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap),
        ) {
            category.switches.forEachIndexed { index, name ->
                val on = values[name] ?: false
                SegmentedListItem(
                    checked = on,
                    onCheckedChange = { values[name] = it },
                    shapes = ListItemDefaults.segmentedShapes(index = index, count = category.switches.size),
                    // The whole row toggles, so the Switch itself takes no clicks (null).
                    trailingContent = { Switch(checked = on, onCheckedChange = null) },
                ) { Text(name) }
            }
        }
    }
}

// example: screen.settings.phone
// title: Settings on a phone: the list of categories
// theme: expressive
@Composable
fun SettingsPhone() {
    // In an app: val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 360, heightDp = 640)
    Box(Modifier.size(360.dp, 640.dp).screenEdge()) { SettingsScreen(sizeClass) }
}

// example: screen.settings.wide
// title: Settings on a wide window: categories and their switches side by side
// theme: expressive
@Composable
fun SettingsWide() {
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 960, heightDp = 600)
    Box(Modifier.size(960.dp, 600.dp).screenEdge()) { SettingsScreen(sizeClass) }
}

/** Only for the pictures: a thin line where the screen ends. */
@Composable
private fun Modifier.screenEdge(): Modifier {
    return border(1.dp, MaterialTheme.colorScheme.outlineVariant)
}
