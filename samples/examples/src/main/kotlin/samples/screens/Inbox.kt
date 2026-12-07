package samples.screens.inbox

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.computeWindowSizeClass

private data class Message(val id: Int, val from: String, val subject: String, val body: String, val time: String, val unread: Boolean)

private val messages = listOf(
    Message(1, "Ada Lovelace", "Lunch on Friday?", "There is a new place near the station. 12:30 works for me.", "10:42", unread = true),
    Message(2, "Alan Turing", "Notes from the meeting", "I wrote down what we agreed on. Please check the second part.", "09:15", unread = true),
    Message(3, "Grace Hopper", "Your order has shipped", "It should arrive on Thursday. The tracking link is below.", "Yesterday", unread = false),
    Message(4, "Barbara Liskov", "Photos from the trip", "I put all of them in the shared album. The sunset ones came out great.", "Mon", unread = false),
    Message(5, "Katherine Johnson", "Numbers for the report", "Here are the final numbers. Let me know if anything looks off.", "Sun", unread = false),
)

/** The places the user can go. The same list feeds the bar on a phone and the rail on a wide window. */
private enum class Destination(val label: String, val icon: ImageVector) {
    Inbox("Inbox", Icons.Filled.Email), Starred("Starred", Icons.Filled.Star),
    Sent("Sent", Icons.AutoMirrored.Filled.Send), Settings("Settings", Icons.Filled.Settings),
}

/**
 * The whole screen. A phone gets a bottom bar and the list; a wide window gets a rail,
 * the list and the open message side by side. Here the "if wide" is written by hand;
 * see the Settings screen for the same idea with ListDetailPaneScaffold.
 */
@Composable
private fun InboxScreen(sizeClass: WindowSizeClass) {
    var destination by rememberSaveable { mutableStateOf(Destination.Inbox) }
    var openId by rememberSaveable { mutableStateOf(messages.first().id) }
    val wide = sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND)

    if (wide) {
        Row {
            NavigationRail(
                header = {
                    FloatingActionButton(onClick = { /* compose */ }) { Icon(Icons.Filled.Edit, "Compose") }
                },
            ) {
                Destination.entries.forEach { d ->
                    NavigationRailItem(
                        selected = d == destination,
                        onClick = { destination = d },
                        icon = { DestinationIcon(d) },
                        label = { Text(d.label) },
                    )
                }
            }
            MessageList(openId, onOpen = { openId = it }, Modifier.width(360.dp))
            VerticalDivider()
            MessageDetail(messages.first { it.id == openId }, Modifier.weight(1f))
        }
    } else {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Inbox") },
                    actions = { IconButton(onClick = {}) { Icon(Icons.Filled.Search, "Search") } },
                )
            },
            bottomBar = {
                NavigationBar {
                    Destination.entries.forEach { d ->
                        NavigationBarItem(
                            selected = d == destination,
                            onClick = { destination = d },
                            icon = { DestinationIcon(d) },
                            label = { Text(d.label) },
                        )
                    }
                }
            },
            floatingActionButton = {
                ExtendedFloatingActionButton(
                    text = { Text("Compose") },
                    icon = { Icon(Icons.Filled.Edit, null) },
                    onClick = { /* compose */ },
                )
            },
        ) { padding ->
            // On a phone, opening a message would navigate to a new screen.
            MessageList(openId = null, onOpen = { openId = it }, Modifier.padding(padding))
        }
    }
}

/** The destination icon, with the number of unread messages on the inbox. */
@Composable
private fun DestinationIcon(d: Destination) {
    val unread = messages.count { it.unread }
    if (d == Destination.Inbox && unread > 0) {
        BadgedBox(badge = { Badge { Text("$unread") } }) { Icon(d.icon, contentDescription = null) }
    } else {
        Icon(d.icon, contentDescription = null)
    }
}

@Composable
private fun MessageList(openId: Int?, onOpen: (Int) -> Unit, modifier: Modifier = Modifier) {
    LazyColumn(modifier) {
        items(messages, key = { it.id }) { m ->
            ListItem(
                onClick = { onOpen(m.id) },
                selected = m.id == openId,
                leadingContent = { Avatar(m.from) },
                overlineContent = { Text(m.from) },
                supportingContent = { Text(m.body, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                trailingContent = { Text(m.time, style = MaterialTheme.typography.labelSmall) },
            ) {
                // Unread messages have a bold subject.
                Text(m.subject, fontWeight = if (m.unread) FontWeight.Bold else FontWeight.Normal)
            }
        }
    }
}

@Composable
private fun MessageDetail(m: Message, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxHeight().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(m.subject, style = MaterialTheme.typography.headlineSmall)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Avatar(m.from)
            Column {
                Text(m.from, style = MaterialTheme.typography.titleSmall)
                Text("to me · ${m.time}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Text(m.body, style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            FilledTonalButton(onClick = {}) { Text("Reply") }
            OutlinedButton(onClick = {}) { Text("Forward") }
        }
    }
}

@Composable
private fun Avatar(name: String) {
    Box(
        Modifier.size(40.dp).background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
        contentAlignment = Alignment.Center,
    ) { Text(name.take(1), color = MaterialTheme.colorScheme.onPrimaryContainer) }
}

// example: screen.inbox.phone
// title: Inbox on a phone: list, bottom bar and a floating action button
// theme: expressive
@Composable
fun InboxPhone() {
    // In an app: val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 360, heightDp = 640)
    Box(Modifier.size(360.dp, 640.dp).screenEdge()) { InboxScreen(sizeClass) }
}

// example: screen.inbox.wide
// title: Inbox on a wide window: rail, list and the open message
// theme: expressive
@Composable
fun InboxWide() {
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 1000, heightDp = 600)
    Box(Modifier.size(1000.dp, 600.dp).screenEdge()) { InboxScreen(sizeClass) }
}

/** Only for the pictures: a thin line where the screen ends. */
@Composable
private fun Modifier.screenEdge(): Modifier {
    return border(1.dp, MaterialTheme.colorScheme.outlineVariant)
}
