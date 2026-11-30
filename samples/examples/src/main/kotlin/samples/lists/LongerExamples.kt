package samples.lists

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** The data of one row. A data class with a stable id, used as the list key. */
private data class Contact(val id: Int, val name: String, val email: String, val favorite: Boolean = false)

private val sampleContacts = listOf(
    Contact(1, "Ada Lovelace", "ada@example.com", favorite = true),
    Contact(2, "Alan Turing", "alan@example.com"),
    Contact(3, "Barbara Liskov", "barbara@example.com"),
    Contact(4, "Grace Hopper", "grace@example.com", favorite = true),
    Contact(5, "Katherine Johnson", "katherine@example.com"),
    Contact(6, "Linus Torvalds", "linus@example.com"),
)

/** A round avatar with the first letter of the name. */
@Composable
private fun Avatar(name: String) {
    Box(
        Modifier.size(40.dp).background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
        contentAlignment = Alignment.Center,
    ) { Text(name.take(1), color = MaterialTheme.colorScheme.onPrimaryContainer) }
}

// example: lists.longer.lazycolumn
// title: Contacts grouped by first letter, with sticky headers and a "back to top" button
@Composable
fun LongerLazyColumn() {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    // Group once, not on every recomposition.
    val groups = remember { sampleContacts.groupBy { it.name.first() } }

    Box(Modifier.size(360.dp, 420.dp)) {
        LazyColumn(state = listState, contentPadding = PaddingValues(bottom = 80.dp)) {
            groups.forEach { (letter, contacts) ->
                stickyHeader(key = "header-$letter") {
                    Text(
                        letter.toString(),
                        Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainer)
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        style = MaterialTheme.typography.titleSmall,
                    )
                }
                items(contacts, key = { it.id }) { contact ->
                    ListItem(
                        headlineContent = { Text(contact.name) },
                        leadingContent = { Avatar(contact.name) },
                        // animateItem moves the row smoothly when items are added, removed or reordered.
                        modifier = Modifier.animateItem(),
                    )
                }
            }
        }
        // Shown once the first item has scrolled away. derivedStateOf avoids recomposing on every pixel.
        val showTop by remember { derivedStateOf { listState.firstVisibleItemIndex > 0 } }
        if (showTop) {
            SmallFloatingActionButton(
                onClick = { scope.launch { listState.animateScrollToItem(0) } },
                modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp),
            ) { Icon(Icons.Filled.KeyboardArrowUp, "Back to top") }
        }
    }
}

// example: lists.longer.listitem
// title: A contact list: avatar, two lines, a favorite toggle, dividers
@Composable
fun LongerListItem() {
    // A list of rows the user can change. mutableStateListOf updates the screen on every change.
    val contacts = remember { sampleContacts.take(4).toMutableStateList() }
    LazyColumn(Modifier.width(360.dp)) {
        items(contacts, key = { it.id }) { contact ->
            ListItem(
                headlineContent = { Text(contact.name) },
                supportingContent = { Text(contact.email) },
                leadingContent = { Avatar(contact.name) },
                trailingContent = {
                    IconToggleButton(
                        checked = contact.favorite,
                        onCheckedChange = { on ->
                            val i = contacts.indexOfFirst { it.id == contact.id }
                            contacts[i] = contact.copy(favorite = on)
                        },
                    ) {
                        Icon(
                            Icons.Filled.Star,
                            contentDescription = "Favorite",
                            tint = if (contact.favorite) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outlineVariant,
                        )
                    }
                },
                modifier = Modifier.clickable { /* open the contact */ },
            )
            HorizontalDivider(Modifier.padding(start = 72.dp))
        }
    }
}

// example: lists.longer.swipe
// title: Swipe a row to the start to delete it, with an undo snackbar
@Composable
fun LongerSwipe() {
    val contacts = remember { sampleContacts.take(4).toMutableStateList() }
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbar) },
        modifier = Modifier.size(360.dp, 340.dp),
    ) { padding ->
        LazyColumn(contentPadding = padding) {
            items(contacts, key = { it.id }) { contact ->
                // One state per row. The key above makes sure it stays with its row.
                val state = rememberSwipeToDismissBoxState()
                SwipeToDismissBox(
                    state = state,
                    enableDismissFromStartToEnd = false,
                    backgroundContent = {
                        Box(
                            Modifier.fillMaxSize().background(MaterialTheme.colorScheme.errorContainer).padding(horizontal = 20.dp),
                            contentAlignment = Alignment.CenterEnd,
                        ) { Icon(Icons.Filled.Delete, contentDescription = "Delete") }
                    },
                    onDismiss = {
                        val index = contacts.indexOf(contact)
                        contacts.remove(contact)
                        scope.launch {
                            val result = snackbar.showSnackbar("${contact.name} deleted", actionLabel = "Undo")
                            if (result == SnackbarResult.ActionPerformed) contacts.add(index, contact)
                        }
                    },
                    modifier = Modifier.animateItem(),
                ) {
                    ListItem(headlineContent = { Text(contact.name) }, leadingContent = { Avatar(contact.name) })
                }
            }
        }
    }
}

// example: lists.longer.refresh
// title: Pull down to load new messages
@Composable
fun LongerRefresh() {
    val messages = remember { mutableStateListOf("Lunch on Friday?", "Your order has shipped", "Meeting notes") }
    var refreshing by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()

    PullToRefreshBox(
        isRefreshing = refreshing,
        onRefresh = {
            scope.launch {
                refreshing = true
                delay(1500)                         // in an app: load from the network
                messages.add(0, "New message ${messages.size + 1}")
                refreshing = false
            }
        },
        modifier = Modifier.size(360.dp, 260.dp),
    ) {
        // The list must fill the box and be scrollable, even when it is short,
        // or the pull gesture can't start.
        LazyColumn(Modifier.fillMaxSize()) {
            items(messages, key = { it }) { message ->
                ListItem(headlineContent = { Text(message) }, modifier = Modifier.animateItem())
            }
        }
    }
}
