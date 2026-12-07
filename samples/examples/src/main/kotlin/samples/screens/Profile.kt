package samples.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.computeWindowSizeClass
import kotlinx.coroutines.launch

private val tabs = listOf("Posts", "Trips", "About")

/** The whole screen. On a phone the header sits above the tabs; on a wide window, beside them. */
@Composable
private fun ProfileScreen(sizeClass: WindowSizeClass) {
    val wide = sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND)
    var following by rememberSaveable { mutableStateOf(false) }

    Column {
        TopAppBar(
            title = { Text("Profile") },
            navigationIcon = { IconButton(onClick = {}) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
            actions = { IconButton(onClick = {}) { Icon(Icons.Filled.MoreVert, "More") } },
        )
        if (wide) {
            Row {
                ProfileHeader(following, { following = it }, Modifier.width(320.dp).padding(24.dp))
                VerticalDivider()
                ProfileTabs(Modifier.weight(1f))
            }
        } else {
            ProfileHeader(following, { following = it }, Modifier.fillMaxWidth().padding(16.dp))
            ProfileTabs(Modifier.weight(1f))
        }
    }
}

@Composable
private fun ProfileHeader(following: Boolean, onFollowChange: (Boolean) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Box(
            Modifier.size(88.dp).background(MaterialTheme.colorScheme.tertiaryContainer, CircleShape),
            contentAlignment = Alignment.Center,
        ) { Text("AL", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onTertiaryContainer) }
        Text("Ada Lovelace", style = MaterialTheme.typography.titleLarge)
        Text("@ada · London", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
            Stat("128", "Posts"); Stat("4.2k", "Followers"); Stat("310", "Following")
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            // A toggle: filled when not following yet, outlined once following.
            if (following) OutlinedButton(onClick = { onFollowChange(false) }) { Text("Following") }
            else Button(onClick = { onFollowChange(true) }) { Text("Follow") }
            FilledTonalButton(onClick = { /* open chat */ }) { Text("Message") }
        }
    }
}

@Composable
private fun Stat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleMedium)
        Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

/** Tabs above a pager. The tab follows the page, and a tap on a tab scrolls the pager. */
@Composable
private fun ProfileTabs(modifier: Modifier = Modifier) {
    val pagerState = rememberPagerState { tabs.size }
    val scope = rememberCoroutineScope()
    Column(modifier) {
        PrimaryTabRow(selectedTabIndex = pagerState.currentPage) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = pagerState.currentPage == index,
                    onClick = { scope.launch { pagerState.animateScrollToPage(index) } },
                    text = { Text(title) },
                )
            }
        }
        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
            LazyColumn(Modifier.fillMaxSize()) {
                items(4) { i ->
                    ListItem(
                        headlineContent = { Text("${tabs[page]}: item ${i + 1}") },
                        supportingContent = { Text("A short preview of this item.") },
                    )
                }
            }
        }
    }
}

// example: screen.profile.phone
// title: Profile on a phone: header above the tabs
@Composable
fun ProfilePhone() {
    // In an app: val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 360, heightDp = 640)
    Box(Modifier.size(360.dp, 640.dp).screenEdge()) { ProfileScreen(sizeClass) }
}

// example: screen.profile.wide
// title: Profile on a wide window: header beside the tabs
@Composable
fun ProfileWide() {
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 960, heightDp = 560)
    Box(Modifier.size(960.dp, 560.dp).screenEdge()) { ProfileScreen(sizeClass) }
}

/** Only for the pictures: a thin line where the screen ends. */
@Composable
private fun Modifier.screenEdge(): Modifier {
    return border(1.dp, MaterialTheme.colorScheme.outlineVariant)
}
