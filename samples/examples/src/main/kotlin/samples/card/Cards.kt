package samples.card

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// example: card.basic
// title: A basic card
@Composable
fun CardBasic() {
    Card(modifier = Modifier.width(280.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Trip to Lisbon", style = MaterialTheme.typography.titleMedium)
            Text("3 nights · 12–15 May", style = MaterialTheme.typography.bodyMedium)
        }
    }
}

// example: card.variants
// title: The three card types
@Composable
fun CardVariants() {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        Card(Modifier.width(140.dp)) { Text("Filled", Modifier.padding(16.dp)) }
        ElevatedCard(Modifier.width(140.dp)) { Text("Elevated", Modifier.padding(16.dp)) }
        OutlinedCard(Modifier.width(140.dp)) { Text("Outlined", Modifier.padding(16.dp)) }
    }
}

// example: card.clickable
// title: A clickable card
@Composable
fun CardClickable() {
    Card(onClick = { /* open details */ }, modifier = Modifier.width(280.dp)) {
        Text("Tap to open", Modifier.padding(16.dp))
    }
}

// example: card.content.actions
// title: Text and actions
@Composable
fun CardWithActions() {
    OutlinedCard(Modifier.width(280.dp)) {
        Column(Modifier.padding(16.dp)) {
            Text("Delete file?", style = MaterialTheme.typography.titleMedium)
            Text("This can't be undone.", style = MaterialTheme.typography.bodyMedium)
        }
        Row(Modifier.padding(horizontal = 8.dp)) {
            TextButton(onClick = {}) { Text("Cancel") }
            TextButton(onClick = {}) { Text("Delete") }
        }
    }
}

// example: card.colors.custom
// title: Tertiary container colors
@Composable
fun CardColors() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.tertiaryContainer,
            contentColor = MaterialTheme.colorScheme.onTertiaryContainer,
        ),
        modifier = Modifier.width(280.dp),
    ) {
        Text("Tip: drag to reorder", Modifier.padding(16.dp))
    }
}

// example: card.elevation.raised
// title: More shadow
@Composable
fun CardRaised() {
    ElevatedCard(
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 8.dp),
        modifier = Modifier.width(280.dp),
    ) {
        Text("Raised card", Modifier.padding(16.dp))
    }
}

// example: card.border.primary
// title: A colored outline
@Composable
fun CardBorder() {
    Card(
        border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
        modifier = Modifier.width(280.dp),
    ) {
        Text("Selected plan", Modifier.padding(16.dp))
    }
}

// example: card.shape.large
// title: Larger corners from the theme
@Composable
fun CardShape() {
    Card(shape = MaterialTheme.shapes.extraLarge, modifier = Modifier.width(280.dp)) {
        Text("28 dp corners", Modifier.padding(24.dp))
    }
}

// example: card.enabled.false
// title: A disabled clickable card
@Composable
fun CardDisabled() {
    Card(onClick = {}, enabled = false, modifier = Modifier.width(280.dp)) {
        Text("Not available", Modifier.padding(16.dp))
    }
}
