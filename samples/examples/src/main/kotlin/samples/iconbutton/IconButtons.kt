package samples.iconbutton

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedIconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// example: iconbutton.basic
// title: An icon button
@Composable
fun IconButtonBasic() {
    IconButton(onClick = {}) {
        Icon(Icons.Filled.Settings, contentDescription = "Settings")
    }
}

// example: iconbutton.variants
// title: Standard, filled, tonal and outlined
@Composable
fun IconButtonVariants() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        IconButton(onClick = {}) { Icon(Icons.Filled.Favorite, "Like") }
        FilledIconButton(onClick = {}) { Icon(Icons.Filled.Favorite, "Like") }
        FilledTonalIconButton(onClick = {}) { Icon(Icons.Filled.Favorite, "Like") }
        OutlinedIconButton(onClick = {}) { Icon(Icons.Filled.Favorite, "Like") }
    }
}

// example: iconbutton.disabled
// title: Disabled
@Composable
fun IconButtonDisabled() {
    FilledIconButton(onClick = {}, enabled = false) {
        Icon(Icons.Filled.Favorite, contentDescription = "Like")
    }
}

// example: iconbutton.colors
// title: Tertiary colors
@Composable
fun IconButtonColors() {
    FilledIconButton(
        onClick = {},
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = MaterialTheme.colorScheme.tertiary,
            contentColor = MaterialTheme.colorScheme.onTertiary,
        ),
    ) {
        Icon(Icons.Filled.Favorite, contentDescription = "Like")
    }
}

// example: iconbutton.shape.square
// title: Square shape
@Composable
fun IconButtonSquare() {
    FilledIconButton(onClick = {}, shape = IconButtonDefaults.smallSquareShape) {
        Icon(Icons.Filled.Favorite, contentDescription = "Like")
    }
}

// example: iconbutton.shapes
// title: Shape that changes when pressed
// theme: expressive
@Composable
fun IconButtonShapes() {
    FilledIconButton(onClick = {}, shapes = IconButtonDefaults.shapes()) {
        Icon(Icons.Filled.Favorite, contentDescription = "Like")
    }
}

// example: iconbutton.sizes
// title: Expressive sizes
// theme: expressive
@Composable
fun IconButtonSizes() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        FilledIconButton(onClick = {}, modifier = Modifier.size(IconButtonDefaults.smallContainerSize())) {
            Icon(Icons.Filled.Favorite, "Like", Modifier.size(IconButtonDefaults.smallIconSize))
        }
        FilledIconButton(onClick = {}, modifier = Modifier.size(IconButtonDefaults.mediumContainerSize())) {
            Icon(Icons.Filled.Favorite, "Like", Modifier.size(IconButtonDefaults.mediumIconSize))
        }
        FilledIconButton(onClick = {}, modifier = Modifier.size(IconButtonDefaults.largeContainerSize())) {
            Icon(Icons.Filled.Favorite, "Like", Modifier.size(IconButtonDefaults.largeIconSize))
        }
    }
}
