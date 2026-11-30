package samples.chip

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.InputChip
import androidx.compose.material3.InputChipDefaults
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// example: chip.variants
// title: Assist, filter, input and suggestion
@Composable
fun ChipVariants() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        AssistChip(onClick = {}, label = { Text("Assist") })
        FilterChip(selected = true, onClick = {}, label = { Text("Filter") })
        InputChip(selected = false, onClick = {}, label = { Text("Input") })
        SuggestionChip(onClick = {}, label = { Text("Suggestion") })
    }
}

// example: chip.assist.icon
// title: Assist chip with an icon
@Composable
fun AssistChipIcon() {
    AssistChip(
        onClick = {},
        label = { Text("Add to calendar") },
        leadingIcon = {
            Icon(Icons.Filled.DateRange, contentDescription = null, Modifier.size(AssistChipDefaults.IconSize))
        },
    )
}

// example: chip.filter.toggle
// title: Filter chips that toggle
@Composable
fun FilterChipToggle() {
    var vegan by remember { mutableStateOf(true) }
    var spicy by remember { mutableStateOf(false) }
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        FilterChip(
            selected = vegan,
            onClick = { vegan = !vegan },
            label = { Text("Vegan") },
            leadingIcon = if (vegan) {
                { Icon(Icons.Filled.Done, null, Modifier.size(FilterChipDefaults.IconSize)) }
            } else null,
        )
        FilterChip(selected = spicy, onClick = { spicy = !spicy }, label = { Text("Spicy") })
    }
}

// example: chip.input.avatar
// title: Input chip with avatar and remove icon
@Composable
fun InputChipAvatar() {
    InputChip(
        selected = false,
        onClick = { /* remove */ },
        label = { Text("Alex") },
        avatar = { Icon(Icons.Filled.Person, null, Modifier.size(InputChipDefaults.AvatarSize)) },
        trailingIcon = { Icon(Icons.Filled.Close, "Remove", Modifier.size(InputChipDefaults.IconSize)) },
    )
}

// example: chip.disabled
// title: Disabled
@Composable
fun ChipDisabled() {
    AssistChip(onClick = {}, label = { Text("Not available") }, enabled = false)
}
