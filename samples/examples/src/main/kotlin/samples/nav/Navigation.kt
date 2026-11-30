package samples.nav

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/* ---------------- Top app bar ---------------- */

// example: topappbar.basic
// title: Title, back button and actions
@Composable
fun TopAppBarBasic() {
    TopAppBar(
        title = { Text("Inbox") },
        navigationIcon = {
            IconButton(onClick = {}) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        },
        actions = {
            IconButton(onClick = {}) { Icon(Icons.Filled.Search, "Search") }
            IconButton(onClick = {}) { Icon(Icons.Filled.MoreVert, "More") }
        },
        modifier = Modifier.width(360.dp),
    )
}

// example: topappbar.variants
// title: Small, center-aligned, medium and large
@Composable
fun TopAppBarVariants() {
    // The outline only shows the size of each bar. Bars have the page color.
    val outline = Modifier.border(1.dp, MaterialTheme.colorScheme.outlineVariant)
    Column(Modifier.width(360.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TopAppBar(title = { Text("Small") }, modifier = outline)
        CenterAlignedTopAppBar(title = { Text("Center-aligned") }, modifier = outline)
        MediumTopAppBar(title = { Text("Medium") }, modifier = outline)
        LargeTopAppBar(title = { Text("Large") }, modifier = outline)
    }
}

// example: topappbar.colors
// title: Colored bar
@Composable
fun TopAppBarColors() {
    TopAppBar(
        title = { Text("Settings") },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ),
        modifier = Modifier.width(360.dp),
    )
}

// example: topappbar.subtitle
// title: Title and subtitle
@Composable
fun TopAppBarSubtitle() {
    TopAppBar(
        title = { Text("Trip to Lisbon") },
        subtitle = { Text("3 nights") },
        navigationIcon = {
            IconButton(onClick = {}) { Icon(Icons.Filled.Menu, "Menu") }
        },
        modifier = Modifier.width(360.dp),
    )
}

/* ---------------- Navigation bar ---------------- */

// example: navbar.basic
// title: Three destinations
@Composable
fun NavigationBarBasic() {
    var selected by remember { mutableIntStateOf(0) }
    val items = listOf("Home" to Icons.Filled.Home, "Favorites" to Icons.Filled.Favorite, "Settings" to Icons.Filled.Settings)
    NavigationBar(Modifier.width(360.dp)) {
        items.forEachIndexed { index, (label, icon) ->
            NavigationBarItem(
                selected = selected == index,
                onClick = { selected = index },
                icon = { Icon(icon, contentDescription = null) },
                label = { Text(label) },
            )
        }
    }
}

// example: navbar.labels.selected
// title: Labels only on the selected item
@Composable
fun NavigationBarSelectedLabel() {
    var selected by remember { mutableIntStateOf(1) }
    val items = listOf("Home" to Icons.Filled.Home, "Favorites" to Icons.Filled.Favorite, "Settings" to Icons.Filled.Settings)
    NavigationBar(Modifier.width(360.dp)) {
        items.forEachIndexed { index, (label, icon) ->
            NavigationBarItem(
                selected = selected == index,
                onClick = { selected = index },
                icon = { Icon(icon, contentDescription = label) },
                label = { Text(label) },
                alwaysShowLabel = false,
            )
        }
    }
}

// example: navbar.badge
// title: An item with a badge
@Composable
fun NavigationBarBadge() {
    NavigationBar(Modifier.width(360.dp)) {
        NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Filled.Home, null) }, label = { Text("Home") })
        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = {
                BadgedBox(badge = { Badge { Text("3") } }) { Icon(Icons.Filled.Favorite, null) }
            },
            label = { Text("Favorites") },
        )
    }
}

/* ---------------- Navigation rail ---------------- */

// example: navrail.basic
// title: A rail with a FAB in the header
@Composable
fun NavigationRailBasic() {
    var selected by remember { mutableIntStateOf(0) }
    val items = listOf("Home" to Icons.Filled.Home, "Favorites" to Icons.Filled.Favorite, "Settings" to Icons.Filled.Settings)
    NavigationRail(
        modifier = Modifier.height(400.dp),
        header = {
            FloatingActionButton(onClick = {}) { Icon(Icons.Filled.Add, "Add") }
        },
    ) {
        items.forEachIndexed { index, (label, icon) ->
            NavigationRailItem(
                selected = selected == index,
                onClick = { selected = index },
                icon = { Icon(icon, contentDescription = null) },
                label = { Text(label) },
            )
        }
    }
}

/* ---------------- Tabs ---------------- */

// example: tabs.primary
// title: Primary tabs
@Composable
fun TabsPrimary() {
    var selected by remember { mutableIntStateOf(0) }
    val titles = listOf("Flights", "Hotels", "Cars")
    PrimaryTabRow(selectedTabIndex = selected, modifier = Modifier.width(360.dp)) {
        titles.forEachIndexed { index, title ->
            Tab(selected = selected == index, onClick = { selected = index }, text = { Text(title) })
        }
    }
}

// example: tabs.secondary
// title: Secondary tabs
@Composable
fun TabsSecondary() {
    var selected by remember { mutableIntStateOf(1) }
    val titles = listOf("Overview", "Specs", "Reviews")
    SecondaryTabRow(selectedTabIndex = selected, modifier = Modifier.width(360.dp)) {
        titles.forEachIndexed { index, title ->
            Tab(selected = selected == index, onClick = { selected = index }, text = { Text(title) })
        }
    }
}

// example: tabs.icons
// title: Tabs with icons
@Composable
fun TabsIcons() {
    var selected by remember { mutableIntStateOf(0) }
    val tabs = listOf("Home" to Icons.Filled.Home, "Favorites" to Icons.Filled.Favorite, "Settings" to Icons.Filled.Settings)
    PrimaryTabRow(selectedTabIndex = selected, modifier = Modifier.width(360.dp)) {
        tabs.forEachIndexed { index, (title, icon) ->
            Tab(
                selected = selected == index,
                onClick = { selected = index },
                text = { Text(title) },
                icon = { Icon(icon, contentDescription = null) },
            )
        }
    }
}

/* ---------------- Scaffold ---------------- */

// example: scaffold.basic
// title: A full screen: top bar, bottom bar and FAB
@Composable
fun ScaffoldBasic() {
    var selected by remember { mutableIntStateOf(0) }
    Scaffold(
        modifier = Modifier.size(360.dp, 560.dp),
        topBar = { TopAppBar(title = { Text("Photos") }) },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected == 0, { selected = 0 }, { Icon(Icons.Filled.Home, null) }, label = { Text("Home") })
                NavigationBarItem(selected == 1, { selected = 1 }, { Icon(Icons.Filled.Favorite, null) }, label = { Text("Favorites") })
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) { Icon(Icons.Filled.Add, "Add photo") }
        },
    ) { innerPadding ->
        // Use innerPadding, or the content goes under the bars.
        Column(Modifier.padding(innerPadding).padding(16.dp)) {
            Text("Your photos appear here.")
        }
    }
}

/* ---------------- Dialog ---------------- */

// example: dialog.basic
// title: Confirm a destructive action
@Composable
fun DialogBasic() {
    // The Box only gives the picture a size. In an app, show the dialog when a state is true.
    Box(Modifier.size(360.dp, 340.dp)) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Delete 3 photos?") },
            text = { Text("They will be removed from all your devices.") },
            confirmButton = { TextButton(onClick = {}) { Text("Delete") } },
            dismissButton = { TextButton(onClick = {}) { Text("Cancel") } },
        )
    }
}

// example: dialog.icon
// title: With an icon
@Composable
fun DialogIcon() {
    Box(Modifier.size(360.dp, 380.dp)) {
        AlertDialog(
            onDismissRequest = {},
            icon = { Icon(Icons.Filled.Delete, contentDescription = null) },
            title = { Text("Empty trash?") },
            text = { Text("Items in the trash will be deleted forever.") },
            confirmButton = { TextButton(onClick = {}) { Text("Empty") } },
            dismissButton = { TextButton(onClick = {}) { Text("Cancel") } },
        )
    }
}
