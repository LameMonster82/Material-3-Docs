package samples.fab

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LargeFloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumFloatingActionButton
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// example: fab.basic
// title: A floating action button
@Composable
fun FabBasic() {
    FloatingActionButton(onClick = {}) {
        Icon(Icons.Filled.Add, contentDescription = "Add")
    }
}

// example: fab.sizes
// title: Small, default, medium and large
@Composable
fun FabSizes() {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
        SmallFloatingActionButton(onClick = {}) { Icon(Icons.Filled.Add, "Add") }
        FloatingActionButton(onClick = {}) { Icon(Icons.Filled.Add, "Add") }
        MediumFloatingActionButton(onClick = {}) {
            Icon(Icons.Filled.Add, "Add", Modifier.size(FloatingActionButtonDefaults.MediumIconSize))
        }
        LargeFloatingActionButton(onClick = {}) {
            Icon(Icons.Filled.Add, "Add", Modifier.size(FloatingActionButtonDefaults.LargeIconSize))
        }
    }
}

// example: fab.extended
// title: Extended, with icon and text
@Composable
fun FabExtended() {
    ExtendedFloatingActionButton(
        onClick = {},
        icon = { Icon(Icons.Filled.Edit, contentDescription = null) },
        text = { Text("Compose") },
    )
}

// example: fab.extended.collapsed
// title: Extended, collapsed to the icon
@Composable
fun FabExtendedCollapsed() {
    ExtendedFloatingActionButton(
        onClick = {},
        expanded = false,
        icon = { Icon(Icons.Filled.Edit, contentDescription = "Compose") },
        text = { Text("Compose") },
    )
}

// example: fab.color
// title: Tertiary container color
@Composable
fun FabColor() {
    FloatingActionButton(
        onClick = {},
        containerColor = MaterialTheme.colorScheme.tertiaryContainer,
    ) {
        Icon(Icons.Filled.Add, contentDescription = "Add")
    }
}

// example: fab.elevation.lowered
// title: No shadow
@Composable
fun FabLowered() {
    FloatingActionButton(
        onClick = {},
        elevation = FloatingActionButtonDefaults.loweredElevation(),
    ) {
        Icon(Icons.Filled.Add, contentDescription = "Add")
    }
}
