package samples.modifier

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp

// example: modifier.order
// title: The same two modifiers in a different order
@Composable
fun ModifierOrder() {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        // Padding first: the background is drawn inside the padding.
        Text(
            "padding, then background",
            Modifier.padding(16.dp).background(MaterialTheme.colorScheme.primaryContainer),
        )
        // Background first: the background also covers the padding.
        Text(
            "background, then padding",
            Modifier.background(MaterialTheme.colorScheme.primaryContainer).padding(16.dp),
        )
    }
}

/** A colored box with a label, to show sizes. */
@Composable
private fun Block(label: String, modifier: Modifier) {
    Box(modifier.background(MaterialTheme.colorScheme.secondaryContainer), contentAlignment = Alignment.Center) {
        Text(label, style = MaterialTheme.typography.labelMedium)
    }
}

// example: modifier.size
// title: Fixed sizes, and filling the space of the parent
@Composable
fun ModifierSize() {
    Column(
        Modifier.width(320.dp).border(1.dp, MaterialTheme.colorScheme.outlineVariant).padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Block("size(64.dp)", Modifier.size(64.dp))
        Block("width(200.dp).height(40.dp)", Modifier.width(200.dp).height(40.dp))
        Block("fillMaxWidth().height(40.dp)", Modifier.fillMaxWidth().height(40.dp))
        Block("fillMaxWidth(0.5f).height(40.dp)", Modifier.fillMaxWidth(0.5f).height(40.dp))
    }
}

// example: modifier.weight
// title: weight shares the free space of a Row
@Composable
fun ModifierWeight() {
    Row(Modifier.width(320.dp).height(48.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Block("72 dp", Modifier.width(72.dp).fillMaxHeight())
        Block("weight(1f)", Modifier.weight(1f).fillMaxHeight())
        Block("weight(2f)", Modifier.weight(2f).fillMaxHeight())
    }
}

// example: modifier.looks
// title: background, border, clip and shadow
@Composable
fun ModifierLooks() {
    val shape = RoundedCornerShape(16.dp)
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(64.dp).background(MaterialTheme.colorScheme.primary, shape))
        Box(Modifier.size(64.dp).border(3.dp, MaterialTheme.colorScheme.primary, shape))
        Box(Modifier.size(64.dp).clip(CircleShape).background(MaterialTheme.colorScheme.tertiary))
        Box(Modifier.size(64.dp).shadow(8.dp, shape).background(MaterialTheme.colorScheme.surface))
    }
}

// example: modifier.transform
// title: offset, rotate, scale and alpha change only how it is drawn
@Composable
fun ModifierTransform() {
    Row(Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
        listOf(
            Modifier.offset(x = 8.dp, y = 8.dp),
            Modifier.rotate(20f),
            Modifier.scale(1.3f),
            Modifier.alpha(0.4f),
        ).forEach { effect ->
            Icon(
                Icons.Filled.Favorite,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(40.dp).then(effect),
            )
        }
    }
}

// example: modifier.draw
// title: drawBehind draws your own shapes under the content
@Composable
fun ModifierDraw() {
    val dot = MaterialTheme.colorScheme.tertiaryContainer
    Text(
        "Drawn behind",
        Modifier
            .padding(8.dp)
            .drawBehind {
                // size is the size of the element, in pixels.
                drawCircle(dot, radius = size.height / 2, center = Offset(size.height / 2, size.height / 2))
            }
            .padding(horizontal = 24.dp, vertical = 12.dp),
    )
}

// example: modifier.param
// title: Your own composable with a modifier parameter
@Composable
fun ModifierParam() {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Tag("Default")
        // The caller adds size and color; Tag keeps its own padding and shape.
        Tag("Wide and clickable", Modifier.width(240.dp).clickable { /* open */ })
    }
}

/** Takes a Modifier and applies it first, to the outermost element. */
@Composable
private fun Tag(text: String, modifier: Modifier = Modifier) {
    Text(
        text,
        modifier = modifier
            .clip(MaterialTheme.shapes.small)
            .background(MaterialTheme.colorScheme.secondaryContainer)
            .padding(horizontal = 12.dp, vertical = 6.dp),
        style = MaterialTheme.typography.labelLarge,
    )
}
