package samples.screens.product

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.computeWindowSizeClass
import org.jetbrains.compose.resources.painterResource
import samples.res.Res
import samples.res.landscape

private val sizes = listOf("A4", "A3", "A2")

/** The whole screen. On a phone the picture is above the details; on a wide window, beside them. */
@Composable
private fun ProductScreen(sizeClass: WindowSizeClass) {
    var size by rememberSaveable { mutableStateOf("A3") }
    var saved by rememberSaveable { mutableStateOf(false) }
    val wide = sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND)

    Column {
        TopAppBar(
            title = { Text("Shop") },
            navigationIcon = { IconButton(onClick = {}) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
            actions = { IconButton(onClick = {}) { Icon(Icons.Filled.ShoppingCart, "Cart") } },
        )
        if (wide) {
            Row(Modifier.padding(24.dp), horizontalArrangement = Arrangement.spacedBy(32.dp)) {
                ProductImage(Modifier.weight(1f))
                ProductDetails(size, { size = it }, saved, { saved = it }, Modifier.weight(1f))
            }
        } else {
            // On a phone everything scrolls together.
            Column(Modifier.verticalScroll(rememberScrollState()).padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                ProductImage(Modifier.fillMaxWidth())
                ProductDetails(size, { size = it }, saved, { saved = it })
            }
        }
    }
}

@Composable
private fun ProductImage(modifier: Modifier = Modifier) {
    Image(
        painter = painterResource(Res.drawable.landscape),
        contentDescription = "Print of hills at sunset",
        contentScale = ContentScale.Crop,
        modifier = modifier.aspectRatio(4f / 3f).clip(MaterialTheme.shapes.large),
    )
}

@Composable
private fun ProductDetails(
    size: String,
    onSizeChange: (String) -> Unit,
    saved: Boolean,
    onSavedChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Hills at Sunset", style = MaterialTheme.typography.headlineSmall)
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("€ 34.00", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
            Icon(Icons.Filled.Star, null, Modifier.size(18.dp), tint = MaterialTheme.colorScheme.tertiary)
            Text("4.8 (212 reviews)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            AssistChip(onClick = {}, label = { Text("Free shipping") })
            AssistChip(onClick = {}, label = { Text("Ships in 2 days") })
        }
        Text("Size", style = MaterialTheme.typography.titleSmall)
        // One choice from a few: a segmented button row.
        SingleChoiceSegmentedButtonRow {
            sizes.forEachIndexed { index, s ->
                SegmentedButton(
                    selected = s == size,
                    onClick = { onSizeChange(s) },
                    shape = SegmentedButtonDefaults.itemShape(index = index, count = sizes.size),
                ) { Text(s) }
            }
        }
        Text(
            "A giclée print on matte paper. The colors of a summer evening over rolling hills.",
            style = MaterialTheme.typography.bodyLarge,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Button(onClick = { /* add to cart */ }, modifier = Modifier.weight(1f)) { Text("Add to cart") }
            FilledTonalIconToggleButton(checked = saved, onCheckedChange = onSavedChange) {
                Icon(if (saved) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder, contentDescription = "Save")
            }
        }
    }
}

// example: screen.product.phone
// title: Product on a phone: picture above the details
@Composable
fun ProductPhone() {
    // In an app: val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 360, heightDp = 720)
    Box(Modifier.size(360.dp, 720.dp).screenEdge()) { ProductScreen(sizeClass) }
}

// example: screen.product.wide
// title: Product on a wide window: picture beside the details
@Composable
fun ProductWide() {
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 960, heightDp = 560)
    Box(Modifier.size(960.dp, 560.dp).screenEdge()) { ProductScreen(sizeClass) }
}

/** Only for the pictures: a thin line where the screen ends. */
@Composable
private fun Modifier.screenEdge(): Modifier {
    return border(1.dp, MaterialTheme.colorScheme.outlineVariant)
}
