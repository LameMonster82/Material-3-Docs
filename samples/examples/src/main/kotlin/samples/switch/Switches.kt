package samples.switch

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp

// example: switch.basic
// title: A switch that remembers its state
@Composable
fun SwitchBasic() {
    var on by remember { mutableStateOf(true) }
    Switch(checked = on, onCheckedChange = { on = it })
}

// example: switch.states
// title: On, off and disabled
@Composable
fun SwitchStates() {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Switch(checked = true, onCheckedChange = {})
        Switch(checked = false, onCheckedChange = {})
        Switch(checked = true, onCheckedChange = {}, enabled = false)
        Switch(checked = false, onCheckedChange = {}, enabled = false)
    }
}

// example: switch.label
// title: With a clickable label
@Composable
fun SwitchWithLabel() {
    var wifi by remember { mutableStateOf(true) }
    Row(
        modifier = Modifier.toggleable(value = wifi, onValueChange = { wifi = it }, role = Role.Switch),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text("Wi-Fi", Modifier.width(200.dp))
        // The Row handles clicks, so the switch itself does not.
        Switch(checked = wifi, onCheckedChange = null)
    }
}

// example: switch.thumb.icon
// title: An icon in the thumb
@Composable
fun SwitchThumbIcon() {
    var on by remember { mutableStateOf(true) }
    Switch(
        checked = on,
        onCheckedChange = { on = it },
        thumbContent = if (on) {
            { Icon(Icons.Filled.Check, contentDescription = null, Modifier.size(SwitchDefaults.IconSize)) }
        } else null,
    )
}

// example: switch.colors.custom
// title: Tertiary colors when on
@Composable
fun SwitchColors() {
    Switch(
        checked = true,
        onCheckedChange = {},
        colors = SwitchDefaults.colors(
            checkedThumbColor = MaterialTheme.colorScheme.onTertiary,
            checkedTrackColor = MaterialTheme.colorScheme.tertiary,
        ),
    )
}
