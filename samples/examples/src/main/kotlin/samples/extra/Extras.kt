package samples.extra

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MediumFlexibleTopAppBar
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.PrimaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// example: topappbar.flexible
// title: A medium flexible bar with subtitle
// theme: expressive
@Composable
fun TopAppBarFlexible() {
    MediumFlexibleTopAppBar(
        title = { Text("Photos") },
        subtitle = { Text("1,204 items") },
        navigationIcon = {
            IconButton(onClick = {}) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        },
        // The outline only shows the size of the bar.
        modifier = Modifier.width(360.dp).border(1.dp, MaterialTheme.colorScheme.outlineVariant),
    )
}

// example: textfield.secure
// title: A password field
@Composable
fun TextFieldSecure() {
    OutlinedSecureTextField(
        state = rememberTextFieldState("hunter2"),
        label = { Text("Password") },
    )
}

// example: tabs.scrollable
// title: Scrollable tabs
@Composable
fun TabsScrollable() {
    var selected by remember { mutableIntStateOf(2) }
    val titles = listOf("All", "Music", "Podcasts", "Audiobooks", "Radio", "Live")
    PrimaryScrollableTabRow(selectedTabIndex = selected, modifier = Modifier.width(360.dp)) {
        titles.forEachIndexed { index, title ->
            Tab(selected = selected == index, onClick = { selected = index }, text = { Text(title) })
        }
    }
}
