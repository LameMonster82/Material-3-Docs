package samples.textfield

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

// example: textfield.basic
// title: A text field with a label
@Composable
fun TextFieldBasic() {
    val name = rememberTextFieldState("Ada")
    TextField(state = name, label = { Text("Name") })
}

// example: textfield.variants
// title: Filled and outlined
@Composable
fun TextFieldVariants() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        TextField(state = rememberTextFieldState(), label = { Text("Filled") })
        OutlinedTextField(state = rememberTextFieldState(), label = { Text("Outlined") })
    }
}

// example: textfield.placeholder
// title: Placeholder text
@Composable
fun TextFieldPlaceholder() {
    OutlinedTextField(
        state = rememberTextFieldState(),
        placeholder = { Text("you@example.com") },
        label = { Text("Email") },
    )
}

// example: textfield.icons
// title: Leading and trailing icons
@Composable
fun TextFieldIcons() {
    val query = rememberTextFieldState("Lisbon")
    TextField(
        state = query,
        leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
        trailingIcon = { Icon(Icons.Filled.Clear, contentDescription = "Clear") },
        lineLimits = TextFieldLineLimits.SingleLine,
    )
}

// example: textfield.error
// title: An error with supporting text
@Composable
fun TextFieldError() {
    OutlinedTextField(
        state = rememberTextFieldState("12"),
        label = { Text("Age") },
        isError = true,
        supportingText = { Text("Must be 18 or older") },
    )
}

// example: textfield.prefix
// title: Prefix and suffix
@Composable
fun TextFieldPrefix() {
    OutlinedTextField(
        state = rememberTextFieldState("25"),
        label = { Text("Price") },
        prefix = { Text("€") },
        suffix = { Text("per night") },
        modifier = Modifier.width(240.dp),
    )
}

// example: textfield.string
// title: The String form, here as a password field
@Composable
fun TextFieldString() {
    var password by remember { mutableStateOf("hunter2") }
    TextField(
        value = password,
        onValueChange = { password = it },
        label = { Text("Password") },
        visualTransformation = PasswordVisualTransformation(),
        singleLine = true,
    )
}

// example: textfield.multiline
// title: Several lines
@Composable
fun TextFieldMultiline() {
    OutlinedTextField(
        state = rememberTextFieldState("Line one\nLine two"),
        label = { Text("Notes") },
        lineLimits = TextFieldLineLimits.MultiLine(minHeightInLines = 3),
        modifier = Modifier.width(280.dp),
    )
}
