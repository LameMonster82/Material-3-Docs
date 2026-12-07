package samples.overlay

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Badge
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenu
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.MultiChoiceSegmentedButtonRow
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.RichTooltip
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TooltipAnchorPosition
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.rememberTooltipState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/* ---------------- Menus ---------------- */

// example: menu.basic
// title: A menu opened from a button
@Composable
fun MenuBasic() {
    var expanded by remember { mutableStateOf(true) }
    // The outer Box only gives the picture room for the open menu.
    Box(Modifier.size(260.dp, 240.dp), contentAlignment = Alignment.TopEnd) {
        // The menu opens next to its parent: put the button and the menu in one Box.
        Box {
            IconButton(onClick = { expanded = true }) { Icon(Icons.Filled.MoreVert, "More options") }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                DropdownMenuItem(text = { Text("Edit") }, onClick = { expanded = false })
                DropdownMenuItem(text = { Text("Share") }, onClick = { expanded = false })
                DropdownMenuItem(text = { Text("Delete") }, onClick = { expanded = false })
            }
        }
    }
}

// example: menu.icons
// title: Icons, a divider and a disabled item
@Composable
fun MenuIcons() {
    Box(Modifier.size(260.dp, 300.dp)) {
        Box {
            IconButton(onClick = {}) { Icon(Icons.Filled.MoreVert, "More options") }
            DropdownMenu(expanded = true, onDismissRequest = {}) {
                DropdownMenuItem(
                    text = { Text("Edit") },
                    onClick = {},
                    leadingIcon = { Icon(Icons.Filled.Edit, null) },
                )
                DropdownMenuItem(
                    text = { Text("Share") },
                    onClick = {},
                    leadingIcon = { Icon(Icons.Filled.Share, null) },
                    trailingIcon = { Text("Ctrl+S") },
                )
                HorizontalDivider()
                DropdownMenuItem(
                    text = { Text("Delete") },
                    onClick = {},
                    leadingIcon = { Icon(Icons.Filled.Delete, null) },
                    enabled = false,
                )
            }
        }
    }
}

// example: menu.exposed
// title: A drop-down field to pick a value
@Composable
fun MenuExposed() {
    val options = listOf("Small", "Medium", "Large")
    var expanded by remember { mutableStateOf(true) }
    var choice by remember { mutableStateOf(options[1]) }
    Box(Modifier.size(300.dp, 300.dp)) {
        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
            OutlinedTextField(
                value = choice,
                onValueChange = {},
                readOnly = true,
                label = { Text("Size") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                options.forEach { option ->
                    DropdownMenuItem(text = { Text(option) }, onClick = { choice = option; expanded = false })
                }
            }
        }
    }
}

/* ---------------- Snackbar ---------------- */

// example: snackbar.basic
// title: A message with an action
@Composable
fun SnackbarBasic() {
    Snackbar(
        action = { TextButton(onClick = {}) { Text("Undo") } },
        modifier = Modifier.width(360.dp),
    ) {
        Text("Photo deleted")
    }
}

// example: snackbar.long
// title: Action on its own line, and a close button
@Composable
fun SnackbarLong() {
    Snackbar(
        action = { TextButton(onClick = {}) { Text("Retry") } },
        dismissAction = { IconButton(onClick = {}) { Icon(Icons.Filled.Close, "Close") } },
        actionOnNewLine = true,
        modifier = Modifier.width(360.dp),
    ) {
        Text("Could not upload 3 photos. Check your connection and try again.")
    }
}

/* ---------------- Tooltips ---------------- */

// example: tooltip.plain
// title: A plain tooltip on an icon button
@Composable
fun TooltipPlain() {
    Box(Modifier.size(200.dp, 120.dp), contentAlignment = Alignment.BottomCenter) {
        TooltipBox(
            positionProvider = TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
            tooltip = { PlainTooltip { Text("Add to favorites") } },
            // Visible right away only for this picture. Normally: rememberTooltipState()
            state = rememberTooltipState(initialIsVisible = true, isPersistent = true),
        ) {
            IconButton(onClick = {}) { Icon(Icons.Filled.Favorite, "Favorite") }
        }
    }
}

// example: tooltip.rich
// title: A rich tooltip with title and action
@Composable
fun TooltipRich() {
    Box(Modifier.size(320.dp, 240.dp), contentAlignment = Alignment.BottomCenter) {
        TooltipBox(
            positionProvider = TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
            tooltip = {
                RichTooltip(
                    title = { Text("Smart search") },
                    action = { TextButton(onClick = {}) { Text("Learn more") } },
                ) {
                    Text("Search finds text inside your photos too.")
                }
            },
            state = rememberTooltipState(initialIsVisible = true, isPersistent = true),
        ) {
            IconButton(onClick = {}) { Icon(Icons.Filled.Info, "About search") }
        }
    }
}

/* ---------------- Bottom sheet ---------------- */

// example: sheet.modal
// title: A modal bottom sheet
@Composable
fun SheetModal() {
    // The Box only gives the picture a size. In an app, show the sheet when a state is true.
    Box(Modifier.size(360.dp, 420.dp)) {
        ModalBottomSheet(onDismissRequest = {}) {
            Column(Modifier.padding(horizontal = 16.dp).padding(bottom = 24.dp)) {
                Text("Share with")
                Spacer(Modifier.height(8.dp))
                listOf("Email" to Icons.Filled.Email, "Messages" to Icons.Filled.Share).forEach { (label, icon) ->
                    NavigationDrawerItem(
                        label = { Text(label) },
                        icon = { Icon(icon, null) },
                        selected = false,
                        onClick = {},
                    )
                }
            }
        }
    }
}

/* ---------------- Navigation drawer ---------------- */

// example: drawer.modal
// title: An open modal drawer
@Composable
fun DrawerModal() {
    var selected by remember { mutableIntStateOf(0) }
    // Open only for this picture. Normally: rememberDrawerState(DrawerValue.Closed)
    val drawerState = rememberDrawerState(DrawerValue.Open)
    Box(Modifier.size(400.dp, 360.dp)) {
        ModalNavigationDrawer(
            drawerState = drawerState,
            drawerContent = {
                ModalDrawerSheet {
                    Text("Mail", Modifier.padding(16.dp))
                    NavigationDrawerItem(
                        label = { Text("Inbox") },
                        icon = { Icon(Icons.Filled.Email, null) },
                        badge = { Text("24") },
                        selected = selected == 0,
                        onClick = { selected = 0 },
                        modifier = Modifier.padding(horizontal = 12.dp),
                    )
                    NavigationDrawerItem(
                        label = { Text("Favorites") },
                        icon = { Icon(Icons.Filled.Favorite, null) },
                        selected = selected == 1,
                        onClick = { selected = 1 },
                        modifier = Modifier.padding(horizontal = 12.dp),
                    )
                }
            },
        ) {
            Text("Screen content", Modifier.padding(16.dp))
        }
    }
}

/* ---------------- Bottom app bar ---------------- */

// example: bottomappbar.basic
// title: Actions and a FAB
@Composable
fun BottomAppBarBasic() {
    BottomAppBar(
        actions = {
            IconButton(onClick = {}) { Icon(Icons.Filled.Check, "Mark done") }
            IconButton(onClick = {}) { Icon(Icons.Filled.Edit, "Edit") }
            IconButton(onClick = {}) { Icon(Icons.Filled.Search, "Search") }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {},
                elevation = FloatingActionButtonDefaults.bottomAppBarFabElevation(),
            ) { Icon(Icons.Filled.Add, "Add") }
        },
        modifier = Modifier.width(360.dp),
    )
}

/* ---------------- Segmented buttons ---------------- */

// example: segmented.single
// title: Pick one option
@Composable
fun SegmentedSingle() {
    val options = listOf("Day", "Week", "Month")
    var selected by remember { mutableIntStateOf(1) }
    SingleChoiceSegmentedButtonRow {
        options.forEachIndexed { index, label ->
            SegmentedButton(
                selected = index == selected,
                onClick = { selected = index },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = options.size),
            ) { Text(label) }
        }
    }
}

// example: segmented.multi
// title: Pick several options
@Composable
fun SegmentedMulti() {
    val options = listOf("Walk", "Bike", "Car")
    val checked = remember { mutableStateListOf(true, false, true) }
    MultiChoiceSegmentedButtonRow {
        options.forEachIndexed { index, label ->
            SegmentedButton(
                checked = checked[index],
                onCheckedChange = { checked[index] = it },
                shape = SegmentedButtonDefaults.itemShape(index = index, count = options.size),
            ) { Text(label) }
        }
    }
}
