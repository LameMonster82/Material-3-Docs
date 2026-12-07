package samples.screens.photos

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.computeWindowSizeClass

/** A photo. Here a gradient stands in for the real picture, which would come from painterResource or a loader. */
private data class Photo(val id: Int, val album: String, val top: Color, val bottom: Color)

private val photos = List(24) { i ->
    val palette = listOf(
        Color(0xFF7FA7D9) to Color(0xFFF2C48D), Color(0xFF6CB28E) to Color(0xFF2F5D50),
        Color(0xFFE7A0B4) to Color(0xFF8E6CEF), Color(0xFFF3D27A) to Color(0xFFE07A5F),
    )
    val (top, bottom) = palette[i % palette.size]
    Photo(i, listOf("Trips", "Family", "Pets")[i % 3], top, bottom)
}

/**
 * The whole screen. The grid uses GridCells.Adaptive, so it gets more columns on its own when
 * the window is wider. The only change made by hand is the navigation: a bar or a rail.
 */
@Composable
private fun PhotosScreen(sizeClass: WindowSizeClass) {
    var album by rememberSaveable { mutableStateOf("All") }
    val shown = if (album == "All") photos else photos.filter { it.album == album }
    val wide = sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)

    Row {
        if (wide) {
            NavigationRail {
                NavigationRailItem(selected = true, onClick = {}, icon = { Icon(Icons.Filled.Home, null) }, label = { Text("Photos") })
                NavigationRailItem(selected = false, onClick = {}, icon = { Icon(Icons.Filled.Favorite, null) }, label = { Text("Favorites") })
                NavigationRailItem(selected = false, onClick = {}, icon = { Icon(Icons.Filled.Share, null) }, label = { Text("Shared") })
            }
        }
        Column(Modifier.weight(1f)) {
            TopAppBar(
                title = { Text("Photos") },
                actions = { IconButton(onClick = {}) { Icon(Icons.Filled.Search, "Search") } },
            )
            AlbumFilter(album, onAlbumChange = { album = it })
            LazyVerticalGrid(
                columns = GridCells.Adaptive(minSize = 100.dp),
                contentPadding = PaddingValues(16.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.weight(1f),
            ) {
                items(shown, key = { it.id }) { photo -> PhotoTile(photo) }
            }
            if (!wide) {
                NavigationBar {
                    NavigationBarItem(selected = true, onClick = {}, icon = { Icon(Icons.Filled.Home, null) }, label = { Text("Photos") })
                    NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Filled.Favorite, null) }, label = { Text("Favorites") })
                    NavigationBarItem(selected = false, onClick = {}, icon = { Icon(Icons.Filled.Share, null) }, label = { Text("Shared") })
                }
            }
        }
    }
}

/** One filter chip per album. Only one is selected at a time. */
@Composable
private fun AlbumFilter(album: String, onAlbumChange: (String) -> Unit) {
    Row(
        Modifier.horizontalScroll(rememberScrollState()).padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        listOf("All", "Trips", "Family", "Pets").forEach { name ->
            FilterChip(
                selected = name == album,
                onClick = { onAlbumChange(name) },
                label = { Text(name) },
                leadingIcon = if (name == album) {
                    { Icon(Icons.Filled.Done, null, Modifier.size(FilterChipDefaults.IconSize)) }
                } else null,
            )
        }
    }
}

@Composable
private fun PhotoTile(photo: Photo) {
    Box(
        Modifier
            .aspectRatio(1f)
            .clip(MaterialTheme.shapes.small)
            .background(Brush.verticalGradient(listOf(photo.top, photo.bottom))),
        contentAlignment = Alignment.BottomStart,
    ) {
        Text(photo.album, Modifier.padding(6.dp), color = Color.White, style = MaterialTheme.typography.labelSmall)
    }
}

// example: screen.photos.phone
// title: Photos on a phone: three columns and a bottom bar
@Composable
fun PhotosPhone() {
    // In an app: val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 360, heightDp = 640)
    Box(Modifier.size(360.dp, 640.dp).screenEdge()) { PhotosScreen(sizeClass) }
}

// example: screen.photos.wide
// title: Photos on a wide window: the same grid gets more columns, and a rail
@Composable
fun PhotosWide() {
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 960, heightDp = 600)
    Box(Modifier.size(960.dp, 600.dp).screenEdge()) { PhotosScreen(sizeClass) }
}

/** Only for the pictures: a thin line where the screen ends. */
@Composable
private fun Modifier.screenEdge(): Modifier {
    return border(1.dp, MaterialTheme.colorScheme.outlineVariant)
}
