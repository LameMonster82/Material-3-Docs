package samples.selection

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TriStateCheckbox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.unit.dp

// example: checkbox.basic
// title: A checkbox that remembers its state
@Composable
fun CheckboxBasic() {
    var checked by remember { mutableStateOf(true) }
    Checkbox(checked = checked, onCheckedChange = { checked = it })
}

// example: checkbox.states
// title: Checked, unchecked and disabled
@Composable
fun CheckboxStates() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Checkbox(checked = true, onCheckedChange = {})
        Checkbox(checked = false, onCheckedChange = {})
        Checkbox(checked = true, onCheckedChange = {}, enabled = false)
        Checkbox(checked = false, onCheckedChange = {}, enabled = false)
    }
}

// example: checkbox.label
// title: With a clickable label
@Composable
fun CheckboxWithLabel() {
    var agree by remember { mutableStateOf(false) }
    Row(
        modifier = Modifier.toggleable(value = agree, onValueChange = { agree = it }, role = Role.Checkbox),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // The Row handles clicks, so the checkbox itself does not.
        Checkbox(checked = agree, onCheckedChange = null)
        Text("I agree to the terms", Modifier.padding(start = 8.dp))
    }
}

// example: checkbox.colors
// title: Tertiary color when checked
@Composable
fun CheckboxColors() {
    Checkbox(
        checked = true,
        onCheckedChange = {},
        colors = CheckboxDefaults.colors(checkedColor = MaterialTheme.colorScheme.tertiary),
    )
}

// example: checkbox.tristate
// title: A parent checkbox for a list
@Composable
fun CheckboxTriState() {
    val items = remember { mutableStateListOf(true, false, true) }
    val parent = when {
        items.all { it } -> ToggleableState.On
        items.none { it } -> ToggleableState.Off
        else -> ToggleableState.Indeterminate
    }
    Column {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TriStateCheckbox(state = parent, onClick = {
                val newValue = parent != ToggleableState.On
                items.indices.forEach { items[it] = newValue }
            })
            Text("All toppings")
        }
        listOf("Cheese", "Olives", "Basil").forEachIndexed { i, name ->
            Row(Modifier.padding(start = 24.dp), verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = items[i], onCheckedChange = { items[i] = it })
                Text(name)
            }
        }
    }
}

// example: radio.group
// title: A group of options
@Composable
fun RadioGroup() {
    val options = listOf("Small", "Medium", "Large")
    var selected by remember { mutableStateOf("Medium") }
    Column(Modifier.selectableGroup()) {
        options.forEach { option ->
            Row(
                modifier = Modifier
                    .width(200.dp)
                    .selectable(selected = option == selected, onClick = { selected = option }, role = Role.RadioButton),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                // The Row handles clicks, so the radio button itself does not.
                RadioButton(selected = option == selected, onClick = null)
                Text(option, Modifier.padding(start = 8.dp))
            }
        }
    }
}

// example: radio.states
// title: Selected, not selected and disabled
@Composable
fun RadioStates() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        RadioButton(selected = true, onClick = {})
        RadioButton(selected = false, onClick = {})
        RadioButton(selected = true, onClick = {}, enabled = false)
        RadioButton(selected = false, onClick = {}, enabled = false)
    }
}

// example: radio.colors
// title: Tertiary color when selected
@Composable
fun RadioColors() {
    RadioButton(
        selected = true,
        onClick = {},
        colors = RadioButtonDefaults.colors(selectedColor = MaterialTheme.colorScheme.tertiary),
    )
}
