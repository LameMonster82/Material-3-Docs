package samples.state

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp

/* ---------------- State ---------------- */

// example: state.counter
// title: A counter: the Text shows the state, the Button changes it
@Composable
fun StateCounter() {
    var count by remember { mutableIntStateOf(3) }
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Text("Clicked $count times")
        Button(onClick = { count++ }) { Text("Add one") }
    }
}

/** Stateless: shows the value it gets and reports changes. The caller keeps the state. */
@Composable
private fun SettingRow(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(Modifier.width(280.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f))
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

// example: state.hoisting
// title: State hoisting: the parent keeps the state and passes it down
@Composable
fun StateHoisting() {
    // The state lives here, so both rows and the summary can use it.
    var wifi by rememberSaveable { mutableStateOf(true) }
    var bluetooth by rememberSaveable { mutableStateOf(false) }
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        SettingRow("Wi-Fi", wifi, onCheckedChange = { wifi = it })
        SettingRow("Bluetooth", bluetooth, onCheckedChange = { bluetooth = it })
        Text(
            "${listOf(wifi, bluetooth).count { it }} of 2 on",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/* ---------------- InteractionSource ---------------- */

// example: interaction.pressed
// title: React to the pressed state of a button
// theme: expressive
@Composable
fun InteractionPressed() {
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()

    // Only for this picture: press the button from code.
    LaunchedEffect(Unit) { interactionSource.emit(PressInteraction.Press(Offset.Zero)) }

    Button(
        onClick = {},
        interactionSource = interactionSource,
        shapes = ButtonDefaults.shapes(),
    ) {
        Text(if (pressed) "Release to send" else "Hold to send")
    }
}
