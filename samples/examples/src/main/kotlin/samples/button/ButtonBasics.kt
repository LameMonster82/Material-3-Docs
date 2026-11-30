package samples.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// example: button.basic
// title: A basic button
@Composable
fun ButtonBasic() {
    Button(onClick = { /* do something */ }) {
        Text("Save")
    }
}

// example: button.variants
// title: The five button types, from most to least emphasis
@Composable
fun ButtonVariants() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = {}) { Text("Filled") }
        FilledTonalButton(onClick = {}) { Text("Tonal") }
        ElevatedButton(onClick = {}) { Text("Elevated") }
        OutlinedButton(onClick = {}) { Text("Outlined") }
        TextButton(onClick = {}) { Text("Text") }
    }
}

// example: button.enabled.false
// title: A disabled button
@Composable
fun ButtonDisabled() {
    Button(onClick = {}, enabled = false) {
        Text("Save")
    }
}

// example: button.content.icon
// title: Icon and label
@Composable
fun ButtonWithIcon() {
    Button(
        onClick = {},
        contentPadding = ButtonDefaults.ButtonWithIconContentPadding,
    ) {
        Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(ButtonDefaults.IconSize))
        Spacer(Modifier.width(ButtonDefaults.IconSpacing))
        Text("Add item")
    }
}

// example: button.colors.custom
// title: Tertiary colors
@Composable
fun ButtonCustomColors() {
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.tertiary,
            contentColor = MaterialTheme.colorScheme.onTertiary,
        ),
    ) {
        Text("Continue")
    }
}

// example: button.colors.error
// title: A destructive action
@Composable
fun ButtonErrorColors() {
    Button(
        onClick = {},
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.error,
            contentColor = MaterialTheme.colorScheme.onError,
        ),
    ) {
        Text("Delete")
    }
}

// example: button.border.thick
// title: A thicker outline
@Composable
fun ButtonThickBorder() {
    OutlinedButton(
        onClick = {},
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
    ) {
        Text("Follow")
    }
}

// example: button.elevation.raised
// title: More shadow
@Composable
fun ButtonRaised() {
    Button(
        onClick = {},
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 6.dp),
    ) {
        Text("Raised")
    }
}
