package samples.nav3

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.Posture
import androidx.compose.material3.adaptive.WindowAdaptiveInfo
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.scene.DialogSceneStrategy
import androidx.navigation3.ui.NavDisplay
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.computeWindowSizeClass

/* ---------------- Keys: one class per screen ---------------- */

/** The list of notes. No arguments, so an object. */
private data object NoteList

/** One open note. The id is the argument this screen needs. */
private data class NoteDetail(val id: Int)

/** A question shown as a dialog. */
private data class ConfirmDelete(val id: Int)

private val notes = listOf("Groceries", "Trip to Lisbon", "Book ideas", "Gift list", "Meeting notes")

/* ---------------- Screens: plain composables, no navigation code ---------------- */

@Composable
private fun NoteListScreen(onOpen: (Int) -> Unit) {
    Column {
        TopAppBar(title = { Text("Notes") })
        LazyColumn {
            items(notes.indices.toList()) { id ->
                ListItem(onClick = { onOpen(id) }) { Text(notes[id]) }
            }
        }
    }
}

@Composable
private fun NoteDetailScreen(id: Int, onBack: (() -> Unit)?, onDelete: () -> Unit) {
    Column {
        TopAppBar(
            title = { Text(notes[id]) },
            navigationIcon = {
                if (onBack != null) IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
            },
            actions = { IconButton(onClick = onDelete) { Icon(Icons.Filled.Delete, "Delete") } },
        )
        Text("The text of \"${notes[id]}\" goes here.", Modifier.padding(16.dp))
    }
}

/* ---------------- The app: a back stack, and NavDisplay to show it ---------------- */

/** startStack is only for the pictures; an app starts with mutableStateListOf<Any>(NoteList). */
@Composable
private fun NotesApp(startStack: List<Any>) {
    // The back stack is a list you own. The last key is the screen on top.
    val backStack = remember { mutableStateListOf<Any>().apply { addAll(startStack) } }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        // Entries with DialogSceneStrategy.dialog() metadata are shown in a dialog,
        // over the screen below them. All others fill the screen.
        sceneStrategies = listOf(DialogSceneStrategy()),
        entryProvider = entryProvider {
            entry<NoteList> {
                NoteListScreen(onOpen = { id -> backStack.add(NoteDetail(id)) })
            }
            entry<NoteDetail> { key ->
                NoteDetailScreen(
                    id = key.id,
                    onBack = { backStack.removeLastOrNull() },
                    onDelete = { backStack.add(ConfirmDelete(key.id)) },
                )
            }
            entry<ConfirmDelete>(metadata = DialogSceneStrategy.dialog()) { key ->
                Surface(shape = MaterialTheme.shapes.extraLarge, tonalElevation = 6.dp) {
                    Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        Text("Delete \"${notes[key.id]}\"?", style = MaterialTheme.typography.titleLarge)
                        Row(Modifier.align(Alignment.End), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            TextButton(onClick = { backStack.removeLastOrNull() }) { Text("Cancel") }
                            TextButton(onClick = {
                                // Close the dialog and the note.
                                backStack.removeAll { it == key || it == NoteDetail(key.id) }
                            }) { Text("Delete") }
                        }
                    }
                }
            }
        },
    )
}

// example: nav3.start
// title: Back stack [NoteList]: the first screen
@Composable
fun Nav3Start() {
    Box(Modifier.size(360.dp, 400.dp).screenEdge()) { NotesApp(listOf(NoteList)) }
}

// example: nav3.detail
// title: Back stack [NoteList, NoteDetail(1)]: the open note covers the list
@Composable
fun Nav3Detail() {
    Box(Modifier.size(360.dp, 400.dp).screenEdge()) { NotesApp(listOf(NoteList, NoteDetail(1))) }
}

// example: nav3.dialog
// title: Back stack [NoteList, NoteDetail(1), ConfirmDelete(1)]: a dialog entry over the note
@Composable
fun Nav3Dialog() {
    Box(Modifier.size(360.dp, 400.dp).screenEdge()) {
        NotesApp(listOf(NoteList, NoteDetail(1), ConfirmDelete(1)))
    }
}

/* ---------------- List-detail with a scene strategy ---------------- */

@Composable
private fun AdaptiveNotesApp(sizeClass: WindowSizeClass, startStack: List<Any>) {
    val backStack = remember { mutableStateListOf<Any>().apply { addAll(startStack) } }
    // Shows list and detail entries side by side when the window is wide enough.
    // In an app, call rememberListDetailSceneStrategy() without arguments: it reads the window size itself.
    val listDetail = rememberListDetailSceneStrategy<Any>(
        directive = calculatePaneScaffoldDirective(WindowAdaptiveInfo(sizeClass, Posture())),
    )

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        sceneStrategies = listOf(listDetail),
        entryProvider = entryProvider {
            entry<NoteList>(
                metadata = ListDetailSceneStrategy.listPane(
                    // Shown in the detail pane while no note is open.
                    detailPlaceholder = {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Pick a note") }
                    },
                ),
            ) {
                NoteListScreen(onOpen = { id ->
                    // Replace the open note instead of stacking notes on top of each other.
                    backStack.removeAll { it is NoteDetail }
                    backStack.add(NoteDetail(id))
                })
            }
            entry<NoteDetail>(metadata = ListDetailSceneStrategy.detailPane()) { key ->
                NoteDetailScreen(key.id, onBack = null, onDelete = {})
            }
        },
    )
}

// example: nav3.listdetail.wide
// title: The same back stack [NoteList, NoteDetail(1)] on a wide window: both side by side
// theme: expressive
@Composable
fun Nav3ListDetailWide() {
    // In an app: val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 900, heightDp = 480)
    Box(Modifier.size(900.dp, 400.dp).screenEdge()) { AdaptiveNotesApp(sizeClass, listOf(NoteList, NoteDetail(1))) }
}

/* ---------------- Tabs: one back stack per tab ---------------- */

private enum class Tab(val label: String, val icon: ImageVector, val root: Any) {
    Notes("Notes", Icons.Filled.Home, NoteList),
    Search("Search", Icons.Filled.Search, SearchRoot),
    Profile("Profile", Icons.Filled.Person, ProfileRoot),
}

private data object SearchRoot
private data object ProfileRoot

@Composable
private fun TabbedApp(startTab: Tab, startStack: List<Any>) {
    var tab by rememberSaveable { mutableStateOf(startTab) }
    // One back stack per tab, so each tab keeps its place when the user switches.
    val stacks = remember {
        Tab.entries.associateWith { t ->
            mutableStateListOf<Any>().apply { if (t == startTab) addAll(startStack) else add(t.root) }
        }
    }
    val backStack = stacks.getValue(tab)

    Scaffold(
        bottomBar = {
            NavigationBar {
                Tab.entries.forEach { t ->
                    NavigationBarItem(
                        selected = t == tab,
                        // Tapping the current tab again goes back to its first screen.
                        onClick = {
                            if (t == tab) stacks.getValue(t).apply { removeRange(1, size) }
                            tab = t
                        },
                        icon = { Icon(t.icon, null) },
                        label = { Text(t.label) },
                    )
                }
            }
        },
    ) { padding ->
        NavDisplay(
            backStack = backStack,
            onBack = {
                // Back on a tab's first screen goes to the first tab.
                if (backStack.size > 1) backStack.removeLastOrNull() else tab = Tab.Notes
            },
            modifier = Modifier.padding(padding),
            entryProvider = entryProvider {
                entry<NoteList> { NoteListScreen(onOpen = { id -> backStack.add(NoteDetail(id)) }) }
                entry<NoteDetail> { key -> NoteDetailScreen(key.id, onBack = { backStack.removeLastOrNull() }, onDelete = {}) }
                entry<SearchRoot> { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Search") } }
                entry<ProfileRoot> { Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) { Text("Profile") } }
            },
        )
    }
}

// example: nav3.tabs
// title: A bottom bar with one back stack per tab; the Notes tab has a note open
@Composable
fun Nav3Tabs() {
    Box(Modifier.size(360.dp, 480.dp).screenEdge()) { TabbedApp(Tab.Notes, listOf(NoteList, NoteDetail(2))) }
}

/** Only for the pictures: a thin line where the screen ends. */
@Composable
private fun Modifier.screenEdge(): Modifier {
    return border(1.dp, MaterialTheme.colorScheme.outlineVariant)
}
