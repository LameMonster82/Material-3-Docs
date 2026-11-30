package samples.basics

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp

/* ---------------- Text ---------------- */

// example: text.basic
// title: Text with a theme style
@Composable
fun TextBasic() {
    Column {
        Text("Headline", style = MaterialTheme.typography.headlineSmall)
        Text("Body text in the default style.")
        Text("Label", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
    }
}

// example: text.overflow
// title: Cut off long text with an ellipsis
@Composable
fun TextOverflowExample() {
    Text(
        "This sentence is too long to fit on one line in this narrow space.",
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = Modifier.width(240.dp),
    )
}

// example: text.styled
// title: Different styles in one text
@Composable
fun TextStyled() {
    Text(
        buildAnnotatedString {
            append("Delivery ")
            withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append("tomorrow") }
            append(", before ")
            withStyle(SpanStyle(color = MaterialTheme.colorScheme.primary)) { append("12:00") }
        },
    )
}

// example: text.align
// title: Centered text
@Composable
fun TextAlignExample() {
    Text(
        "Centered text that wraps onto a second line.",
        textAlign = TextAlign.Center,
        modifier = Modifier.width(220.dp),
    )
}

/* ---------------- Icon ---------------- */

// example: icon.basic
// title: Icons with and without a tint
@Composable
fun IconBasic() {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Icon(Icons.Filled.Star, contentDescription = "Favorite")
        Icon(Icons.Filled.Star, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Icon(Icons.Filled.Star, contentDescription = null, modifier = Modifier.size(40.dp))
    }
}

/* ---------------- Surface ---------------- */

// example: surface.basic
// title: Color, shape, shadow and outline
@Composable
fun SurfaceBasic() {
    Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.medium) {
            Text("Colored", Modifier.padding(16.dp))
        }
        Surface(shadowElevation = 6.dp, shape = MaterialTheme.shapes.medium) {
            Text("Shadow", Modifier.padding(16.dp))
        }
        Surface(border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline), shape = MaterialTheme.shapes.medium) {
            Text("Outline", Modifier.padding(16.dp))
        }
    }
}

// example: surface.clickable
// title: A clickable surface
@Composable
fun SurfaceClickable() {
    Surface(
        onClick = {},
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = CircleShape,
    ) {
        Text("Tap me", Modifier.padding(horizontal = 20.dp, vertical = 10.dp))
    }
}

/* ---------------- Divider ---------------- */

// example: divider.horizontal
// title: A line between items
@Composable
fun DividerHorizontal() {
    Column(Modifier.width(240.dp)) {
        Text("First", Modifier.padding(12.dp))
        HorizontalDivider()
        Text("Second", Modifier.padding(12.dp))
    }
}

// example: divider.vertical
// title: A vertical line in a row
@Composable
fun DividerVertical() {
    Row(Modifier.height(IntrinsicSize.Min), verticalAlignment = Alignment.CenterVertically) {
        Text("Left", Modifier.padding(12.dp))
        VerticalDivider()
        Text("Right", Modifier.padding(12.dp))
    }
}

/* ---------------- Badge ---------------- */

// example: badge.basic
// title: A count and a dot
@Composable
fun BadgeBasic() {
    Row(horizontalArrangement = Arrangement.spacedBy(32.dp)) {
        BadgedBox(badge = { Badge { Text("8") } }) {
            Icon(Icons.Filled.Email, contentDescription = "8 new messages")
        }
        BadgedBox(badge = { Badge() }) {
            Icon(Icons.Filled.Notifications, contentDescription = "New notifications")
        }
    }
}

/* ---------------- ListItem ---------------- */

// example: listitem.basic
// title: One, two and three lines
@Composable
fun ListItemBasic() {
    Column(Modifier.width(360.dp)) {
        ListItem(headlineContent = { Text("One line") })
        HorizontalDivider()
        ListItem(
            headlineContent = { Text("Two lines") },
            supportingContent = { Text("Supporting text") },
        )
        HorizontalDivider()
        ListItem(
            overlineContent = { Text("OVERLINE") },
            headlineContent = { Text("Three lines") },
            supportingContent = { Text("Supporting text that is a bit longer") },
        )
    }
}

// example: listitem.leading.trailing
// title: Leading icon and trailing control
@Composable
fun ListItemLeadingTrailing() {
    var on by remember { mutableStateOf(true) }
    ListItem(
        headlineContent = { Text("Notifications") },
        supportingContent = { Text("Sounds and banners") },
        leadingContent = { Icon(Icons.Filled.Notifications, contentDescription = null) },
        trailingContent = { Switch(checked = on, onCheckedChange = { on = it }) },
        modifier = Modifier.width(360.dp),
    )
}

// example: listitem.avatar
// title: An avatar and a trailing text
@Composable
fun ListItemAvatar() {
    ListItem(
        headlineContent = { Text("Alex Doe") },
        supportingContent = { Text("See you at 6?") },
        leadingContent = {
            Surface(shape = CircleShape, color = MaterialTheme.colorScheme.primaryContainer) {
                Icon(Icons.Filled.Person, contentDescription = null, Modifier.padding(8.dp))
            }
        },
        trailingContent = { Text("12:30") },
        modifier = Modifier.width(360.dp),
    )
}

// example: listitem.checkbox
// title: A whole row that toggles
// theme: expressive
@Composable
fun ListItemCheckable() {
    var checked by remember { mutableStateOf(true) }
    ListItem(
        checked = checked,
        onCheckedChange = { checked = it },
        leadingContent = { Checkbox(checked = checked, onCheckedChange = null) },
        supportingContent = { Text("The whole row is clickable") },
        modifier = Modifier.width(360.dp),
    ) {
        Text("Show previews")
    }
}

// example: listitem.colors
// title: A highlighted item
@Composable
fun ListItemColorsExample() {
    ListItem(
        headlineContent = { Text("Selected") },
        leadingContent = { Icon(Icons.Filled.Favorite, contentDescription = null) },
        colors = androidx.compose.material3.ListItemDefaults.colors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
        ),
        modifier = Modifier.width(360.dp),
    )
}

/* ---------------- Box helper for sizing ---------------- */

// example: badge.navbar
// title: A badge on a navigation icon
@Composable
fun BadgeOnIcon() {
    Box(Modifier.padding(8.dp)) {
        BadgedBox(badge = { Badge { Text("999+") } }) {
            Icon(Icons.Filled.Email, contentDescription = "Many messages")
        }
    }
}
