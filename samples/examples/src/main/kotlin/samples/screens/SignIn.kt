package samples.screens.signin

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.window.core.layout.WindowSizeClass
import androidx.window.core.layout.computeWindowSizeClass

/** The whole screen. On a wide window the form sits in a card in the middle, instead of filling the width. */
@Composable
private fun SignInScreen(sizeClass: WindowSizeClass) {
    val email = rememberTextFieldState("ada@example.com")
    val password = rememberTextFieldState("")
    var remember by remember { mutableStateOf(true) }

    if (sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)) {
        Box(
            Modifier.fillMaxSize().background(MaterialTheme.colorScheme.surfaceContainer),
            contentAlignment = Alignment.Center,
        ) {
            ElevatedCard(Modifier.width(420.dp)) {
                SignInForm(email, password, remember, { remember = it }, Modifier.padding(32.dp))
            }
        }
    } else {
        SignInForm(email, password, remember, { remember = it }, Modifier.fillMaxSize().padding(24.dp))
    }
}

/** The form itself. It takes its state from the screen, so the screen decides where it goes. */
@Composable
private fun SignInForm(
    email: TextFieldState,
    password: TextFieldState,
    remember: Boolean,
    onRememberChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier, verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Trail Notes", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Sign in to sync your notes",
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(state = email, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        OutlinedSecureTextField(
            state = password,
            label = { Text("Password") },
            supportingText = { Text("At least 8 characters") },
            modifier = Modifier.fillMaxWidth(),
        )
        Row(verticalAlignment = Alignment.CenterVertically) {
            // The checkbox and its label toggle together: the whole row is clickable.
            Row(
                Modifier.toggleable(value = remember, onValueChange = onRememberChange, role = Role.Checkbox),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Checkbox(checked = remember, onCheckedChange = null)
                Text("Remember me", Modifier.padding(start = 8.dp))
            }
            Spacer(Modifier.weight(1f))
            TextButton(onClick = { /* reset password */ }) { Text("Forgot password?") }
        }
        Button(onClick = { /* sign in */ }, modifier = Modifier.fillMaxWidth()) { Text("Sign in") }
        Row(verticalAlignment = Alignment.CenterVertically) {
            HorizontalDivider(Modifier.weight(1f))
            Text("or", Modifier.padding(horizontal = 12.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
            HorizontalDivider(Modifier.weight(1f))
        }
        OutlinedButton(onClick = { /* open sign-up */ }, modifier = Modifier.fillMaxWidth()) { Text("Create an account") }
    }
}

// example: screen.signin.phone
// title: Sign in on a phone: the form fills the screen
@Composable
fun SignInPhone() {
    // In an app: val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 360, heightDp = 640)
    Box(Modifier.size(360.dp, 640.dp).screenEdge()) { SignInScreen(sizeClass) }
}

// example: screen.signin.wide
// title: Sign in on a wide window: the form in a card in the middle
@Composable
fun SignInWide() {
    val sizeClass = WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp = 960, heightDp = 640)
    Box(Modifier.size(960.dp, 640.dp).screenEdge()) { SignInScreen(sizeClass) }
}

/** Only for the pictures: a thin line where the screen ends. */
@Composable
private fun Modifier.screenEdge(): Modifier {
    return border(1.dp, MaterialTheme.colorScheme.outlineVariant)
}
