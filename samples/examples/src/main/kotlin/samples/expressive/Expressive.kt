package samples.expressive

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.AppBarRow
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonGroup
import androidx.compose.material3.ButtonGroupDefaults
import androidx.compose.material3.ElevatedToggleButton
import androidx.compose.material3.FilledIconToggleButton
import androidx.compose.material3.FilledTonalIconToggleButton
import androidx.compose.material3.FloatingActionButtonMenu
import androidx.compose.material3.FloatingActionButtonMenuItem
import androidx.compose.material3.FloatingToolbarDefaults
import androidx.compose.material3.HorizontalFloatingToolbar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.OutlinedIconToggleButton
import androidx.compose.material3.OutlinedToggleButton
import androidx.compose.material3.SearchBar
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.ShortNavigationBar
import androidx.compose.material3.ShortNavigationBarItem
import androidx.compose.material3.SplitButtonDefaults
import androidx.compose.material3.SplitButtonLayout
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.ToggleFloatingActionButton
import androidx.compose.material3.ToggleFloatingActionButtonDefaults.animateIcon
import androidx.compose.material3.FilledTonalToggleButton
import androidx.compose.material3.WideNavigationRail
import androidx.compose.material3.WideNavigationRailItem
import androidx.compose.material3.WideNavigationRailValue
import androidx.compose.material3.rememberSearchBarState
import androidx.compose.material3.rememberWideNavigationRailState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.unit.dp

/* ---------------- Toggle buttons ---------------- */

// example: togglebutton.variants
// title: Filled, elevated, tonal and outlined; the first one checked
// theme: expressive
@Composable
fun ToggleButtonVariants() {
    val checked = remember { mutableStateListOf(true, false, false, false) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        ToggleButton(checked = checked[0], onCheckedChange = { checked[0] = it }) { Text("Filled") }
        ElevatedToggleButton(checked = checked[1], onCheckedChange = { checked[1] = it }) { Text("Elevated") }
        FilledTonalToggleButton(checked = checked[2], onCheckedChange = { checked[2] = it }) { Text("Tonal") }
        OutlinedToggleButton(checked = checked[3], onCheckedChange = { checked[3] = it }) { Text("Outlined") }
    }
}

// example: togglebutton.icon
// title: With an icon
// theme: expressive
@Composable
fun ToggleButtonIcon() {
    var starred by remember { mutableStateOf(true) }
    // icon is placed before the text, with the right size and spacing for the button size.
    ToggleButton(
        checked = starred,
        onCheckedChange = { starred = it },
        icon = { Icon(Icons.Filled.Star, contentDescription = null) },
    ) {
        Text(if (starred) "Starred" else "Star")
    }
}

// example: icontogglebutton.variants
// title: Standard, filled, tonal and outlined; all checked
// theme: expressive
@Composable
fun IconToggleButtonVariants() {
    var on by remember { mutableStateOf(true) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        IconToggleButton(checked = on, onCheckedChange = { on = it }) { Icon(Icons.Filled.Favorite, "Like") }
        FilledIconToggleButton(checked = on, onCheckedChange = { on = it }) { Icon(Icons.Filled.Favorite, "Like") }
        FilledTonalIconToggleButton(checked = on, onCheckedChange = { on = it }) { Icon(Icons.Filled.Favorite, "Like") }
        OutlinedIconToggleButton(checked = on, onCheckedChange = { on = it }) { Icon(Icons.Filled.Favorite, "Like") }
    }
}

/* ---------------- Button group ---------------- */

// example: buttongroup.connected
// title: A connected group to pick one option
// theme: expressive
@Composable
fun ButtonGroupConnected() {
    val options = listOf("Day", "Week", "Month")
    var selected by remember { mutableIntStateOf(0) }
    Row(horizontalArrangement = Arrangement.spacedBy(ButtonGroupDefaults.ConnectedSpaceBetween)) {
        options.forEachIndexed { index, label ->
            ToggleButton(
                checked = selected == index,
                onCheckedChange = { selected = index },
                shapes = when (index) {
                    0 -> ButtonGroupDefaults.connectedLeadingButtonShapes()
                    options.lastIndex -> ButtonGroupDefaults.connectedTrailingButtonShapes()
                    else -> ButtonGroupDefaults.connectedMiddleButtonShapes()
                },
            ) { Text(label) }
        }
    }
}

// example: buttongroup.standard
// title: A group with overflow menu
// theme: expressive
@Composable
fun ButtonGroupStandard() {
    var bold by remember { mutableStateOf(true) }
    var italic by remember { mutableStateOf(false) }
    ButtonGroup(
        overflowIndicator = { menuState -> ButtonGroupDefaults.OverflowIndicator(menuState) },
    ) {
        toggleableItem(checked = bold, onCheckedChange = { bold = it }, label = "Bold")
        toggleableItem(checked = italic, onCheckedChange = { italic = it }, label = "Italic")
        clickableItem(onClick = {}, label = "Clear")
        clickableItem(onClick = {}, label = "Font")
        clickableItem(onClick = {}, label = "Size")
    }
}

/* ---------------- Split button ---------------- */

// example: splitbutton.basic
// title: A main action and a menu arrow
// theme: expressive
@Composable
fun SplitButtonBasic() {
    var menuOpen by remember { mutableStateOf(false) }
    SplitButtonLayout(
        leadingButton = {
            SplitButtonDefaults.LeadingButton(onClick = {}) {
                Icon(Icons.Filled.Edit, contentDescription = null, Modifier.size(SplitButtonDefaults.LeadingIconSize))
                Spacer(Modifier.size(ButtonDefaults.IconSpacing))
                Text("Edit")
            }
        },
        trailingButton = {
            SplitButtonDefaults.TrailingButton(checked = menuOpen, onCheckedChange = { menuOpen = it }) {
                Icon(Icons.Filled.KeyboardArrowDown, contentDescription = "More edit options")
            }
        },
    )
}

/* ---------------- FAB menu ---------------- */

// example: fabmenu.open
// title: An open FAB menu
// theme: expressive
@Composable
fun FabMenuOpen() {
    var expanded by remember { mutableStateOf(true) }
    Box(Modifier.size(280.dp, 340.dp), contentAlignment = Alignment.BottomEnd) {
        FloatingActionButtonMenu(
            expanded = expanded,
            button = {
                ToggleFloatingActionButton(checked = expanded, onCheckedChange = { expanded = it }) {
                    val icon by remember { derivedStateOf { if (checkedProgress > 0.5f) Icons.Filled.Close else Icons.Filled.Add } }
                    Icon(
                        painter = rememberVectorPainter(icon),
                        contentDescription = if (expanded) "Close menu" else "Open menu",
                        modifier = Modifier.animateIcon({ checkedProgress }),
                    )
                }
            },
        ) {
            FloatingActionButtonMenuItem(onClick = {}, icon = { Icon(Icons.Filled.Email, null) }, text = { Text("Email") })
            FloatingActionButtonMenuItem(onClick = {}, icon = { Icon(Icons.Filled.Share, null) }, text = { Text("Share") })
            FloatingActionButtonMenuItem(onClick = {}, icon = { Icon(Icons.Filled.Person, null) }, text = { Text("Contact") })
        }
    }
}

/* ---------------- Floating toolbar ---------------- */

// example: toolbar.fab
// title: A floating toolbar with a FAB
// theme: expressive
@Composable
fun FloatingToolbarFab() {
    HorizontalFloatingToolbar(
        expanded = true,
        floatingActionButton = {
            FloatingToolbarDefaults.VibrantFloatingActionButton(onClick = {}) { Icon(Icons.Filled.Add, "Add") }
        },
        colors = FloatingToolbarDefaults.vibrantFloatingToolbarColors(),
    ) {
        IconButton(onClick = {}) { Icon(Icons.Filled.Edit, "Edit") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Share, "Share") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Favorite, "Favorite") }
    }
}

// example: toolbar.basic
// title: A standard floating toolbar
// theme: expressive
@Composable
fun FloatingToolbarBasic() {
    HorizontalFloatingToolbar(expanded = true) {
        IconButton(onClick = {}) { Icon(Icons.Filled.Edit, "Edit") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Share, "Share") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Favorite, "Favorite") }
        IconButton(onClick = {}) { Icon(Icons.Filled.Settings, "Settings") }
    }
}

/* ---------------- Short navigation bar ---------------- */

// example: shortnavbar.basic
// title: A short navigation bar
// theme: expressive
@Composable
fun ShortNavBarBasic() {
    var selected by remember { mutableIntStateOf(0) }
    val items = listOf("Home" to Icons.Filled.Home, "Favorites" to Icons.Filled.Favorite, "Settings" to Icons.Filled.Settings)
    ShortNavigationBar(Modifier.width(360.dp)) {
        items.forEachIndexed { index, (label, icon) ->
            ShortNavigationBarItem(
                selected = selected == index,
                onClick = { selected = index },
                icon = { Icon(icon, contentDescription = null) },
                label = { Text(label) },
            )
        }
    }
}

/* ---------------- Wide navigation rail ---------------- */

// example: widerail.expanded
// title: An expanded wide rail
// theme: expressive
@Composable
fun WideRailExpanded() {
    var selected by remember { mutableIntStateOf(0) }
    val state = rememberWideNavigationRailState(WideNavigationRailValue.Expanded)
    val items = listOf("Home" to Icons.Filled.Home, "Favorites" to Icons.Filled.Favorite, "Settings" to Icons.Filled.Settings)
    WideNavigationRail(state = state, modifier = Modifier.height(320.dp)) {
        items.forEachIndexed { index, (label, icon) ->
            WideNavigationRailItem(
                railExpanded = state.targetValue == WideNavigationRailValue.Expanded,
                selected = selected == index,
                onClick = { selected = index },
                icon = { Icon(icon, contentDescription = null) },
                label = { Text(label) },
            )
        }
    }
}

/* ---------------- Search bar ---------------- */

// example: searchbar.basic
// title: A collapsed search bar
// theme: expressive
@Composable
fun SearchBarBasic() {
    val text = rememberTextFieldState()
    val state = rememberSearchBarState()
    SearchBar(
        state = state,
        inputField = {
            SearchBarDefaults.InputField(
                textFieldState = text,
                searchBarState = state,
                onSearch = { /* run the search */ },
                placeholder = { Text("Search photos") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            )
        },
        modifier = Modifier.width(360.dp),
    )
}

/* ---------------- App bar row ---------------- */

// example: appbarrow.overflow
// title: Actions that move into a menu when there is no room
// theme: expressive
@Composable
fun AppBarRowOverflow() {
    AppBarRow(maxItemCount = 3) {
        clickableItem(onClick = {}, icon = { Icon(Icons.Filled.Edit, null) }, label = "Edit")
        clickableItem(onClick = {}, icon = { Icon(Icons.Filled.Share, null) }, label = "Share")
        clickableItem(onClick = {}, icon = { Icon(Icons.Filled.Favorite, null) }, label = "Favorite")
        clickableItem(onClick = {}, icon = { Icon(Icons.Filled.Settings, null) }, label = "Settings")
    }
}
