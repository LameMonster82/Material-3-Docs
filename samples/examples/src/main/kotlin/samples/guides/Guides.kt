package samples.guides

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/* ---------------- Colors ---------------- */

/** One colored box with its name, in the matching "on" color. */
@Composable
private fun Swatch(name: String, color: Color, onColor: Color, modifier: Modifier = Modifier) {
    Box(modifier.background(color).padding(8.dp)) {
        Text(name, color = onColor, style = MaterialTheme.typography.labelMedium)
    }
}

// example: colors.roles
// title: The main color roles, each with its "on" color for text
@Composable
fun ColorRoles() {
    val c = MaterialTheme.colorScheme
    Column(Modifier.width(640.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Swatch("primary", c.primary, c.onPrimary, Modifier.weight(1f).height(56.dp))
            Swatch("secondary", c.secondary, c.onSecondary, Modifier.weight(1f).height(56.dp))
            Swatch("tertiary", c.tertiary, c.onTertiary, Modifier.weight(1f).height(56.dp))
            Swatch("error", c.error, c.onError, Modifier.weight(1f).height(56.dp))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Swatch("primaryContainer", c.primaryContainer, c.onPrimaryContainer, Modifier.weight(1f).height(56.dp))
            Swatch("secondaryContainer", c.secondaryContainer, c.onSecondaryContainer, Modifier.weight(1f).height(56.dp))
            Swatch("tertiaryContainer", c.tertiaryContainer, c.onTertiaryContainer, Modifier.weight(1f).height(56.dp))
            Swatch("errorContainer", c.errorContainer, c.onErrorContainer, Modifier.weight(1f).height(56.dp))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
            Swatch("surface", c.surface, c.onSurface, Modifier.weight(1f).height(56.dp))
            Swatch("surfaceVariant", c.surfaceVariant, c.onSurfaceVariant, Modifier.weight(1f).height(56.dp))
            Swatch("inverseSurface", c.inverseSurface, c.inverseOnSurface, Modifier.weight(1f).height(56.dp))
            Swatch("outline", c.outline, c.surface, Modifier.weight(1f).height(56.dp))
        }
    }
}

// example: colors.surfaces
// title: Surface containers, from lowest to highest
@Composable
fun ColorSurfaces() {
    val c = MaterialTheme.colorScheme
    Column(Modifier.width(320.dp)) {
        Swatch("surfaceContainerLowest", c.surfaceContainerLowest, c.onSurface, Modifier.fillMaxWidth())
        Swatch("surfaceContainerLow", c.surfaceContainerLow, c.onSurface, Modifier.fillMaxWidth())
        Swatch("surfaceContainer", c.surfaceContainer, c.onSurface, Modifier.fillMaxWidth())
        Swatch("surfaceContainerHigh", c.surfaceContainerHigh, c.onSurface, Modifier.fillMaxWidth())
        Swatch("surfaceContainerHighest", c.surfaceContainerHighest, c.onSurface, Modifier.fillMaxWidth())
    }
}

// example: colors.content
// title: Text and icons take the "on" color of the Surface around them
@Composable
fun ColorContent() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        // No color on Text or Icon: both use onPrimaryContainer.
        Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = MaterialTheme.shapes.medium) {
            Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Filled.Favorite, contentDescription = null)
                Text("primaryContainer")
            }
        }
        // Same code, other background: both use onTertiary.
        Surface(color = MaterialTheme.colorScheme.tertiary, shape = MaterialTheme.shapes.medium) {
            Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Filled.Favorite, contentDescription = null)
                Text("tertiary")
            }
        }
    }
}

// example: colors.component
// title: Change one color of one component
@Composable
fun ColorComponent() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = {}) { Text("Default") }
        Button(
            onClick = {},
            // Pick from the theme, so it still works in dark mode.
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.tertiary,
                contentColor = MaterialTheme.colorScheme.onTertiary,
            ),
        ) { Text("Tertiary") }
    }
}

/* ---------------- Typography ---------------- */

// example: type.scale
// title: The 15 text styles of the theme
@Composable
fun TypeScale() {
    val t = MaterialTheme.typography
    val styles = listOf(
        "displayLarge" to t.displayLarge, "displayMedium" to t.displayMedium, "displaySmall" to t.displaySmall,
        "headlineLarge" to t.headlineLarge, "headlineMedium" to t.headlineMedium, "headlineSmall" to t.headlineSmall,
        "titleLarge" to t.titleLarge, "titleMedium" to t.titleMedium, "titleSmall" to t.titleSmall,
        "bodyLarge" to t.bodyLarge, "bodyMedium" to t.bodyMedium, "bodySmall" to t.bodySmall,
        "labelLarge" to t.labelLarge, "labelMedium" to t.labelMedium, "labelSmall" to t.labelSmall,
    )
    Column {
        styles.forEach { (name, style) -> Text(name, style = style) }
    }
}

// example: type.emphasized
// title: Regular and emphasized styles
// theme: expressive
@Composable
fun TypeEmphasized() {
    val t = MaterialTheme.typography
    Column {
        Text("titleLarge", style = t.titleLarge)
        Text("titleLargeEmphasized", style = t.titleLargeEmphasized)
        Spacer(Modifier.height(8.dp))
        Text("bodyLarge", style = t.bodyLarge)
        Text("bodyLargeEmphasized", style = t.bodyLargeEmphasized)
    }
}

// example: type.use
// title: Pick a style for each Text
@Composable
fun TypeUse() {
    Column(Modifier.width(300.dp)) {
        Text("Trip to Lisbon", style = MaterialTheme.typography.headlineSmall)
        Text("12 – 18 May", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(8.dp))
        // No style: Text uses bodyLarge from the theme.
        Text("Four days of old streets, tiles and the sea.")
        // Change one thing of a style with copy().
        Text("Booked", style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold))
    }
}

// example: type.custom
// title: A theme with a serif font for headlines
@Composable
fun TypeCustom() {
    val base = Typography()
    // Change only the styles you need. The others keep their defaults.
    val typography = Typography(
        headlineSmall = base.headlineSmall.copy(fontFamily = FontFamily.Serif),
        titleLarge = base.titleLarge.copy(fontFamily = FontFamily.Serif, fontSize = 24.sp),
    )
    MaterialTheme(typography = typography) {
        Column {
            Text("Serif headline", style = MaterialTheme.typography.headlineSmall)
            Text("Serif title", style = MaterialTheme.typography.titleLarge)
            Text("Body text keeps the default font.")
        }
    }
}

/* ---------------- Theming ---------------- */

// example: theme.lightdark
// title: The same button in a light and a dark color scheme
@Composable
fun ThemeLightDark() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        MaterialTheme(colorScheme = lightColorScheme()) {
            Surface(shape = MaterialTheme.shapes.medium) {
                Button(onClick = {}, Modifier.padding(16.dp)) { Text("Light") }
            }
        }
        MaterialTheme(colorScheme = darkColorScheme()) {
            Surface(shape = MaterialTheme.shapes.medium) {
                Button(onClick = {}, Modifier.padding(16.dp)) { Text("Dark") }
            }
        }
    }
}

// example: theme.nested
// title: A nested theme changes one part of the screen
@Composable
fun ThemeNested() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = {}) { Text("App theme") }
        // Copy the current colors and change one. Everything inside uses the new primary.
        MaterialTheme(colorScheme = MaterialTheme.colorScheme.copy(primary = Color(0xFF006A60))) {
            Button(onClick = {}) { Text("Nested theme") }
        }
    }
}

/** Your own theme value: a spacing that is not part of Material. */
private val LocalSpacing = staticCompositionLocalOf { 8.dp }

// example: theme.local
// title: Add your own theme value with a CompositionLocal
@Composable
fun ThemeLocal() {
    CompositionLocalProvider(LocalSpacing provides 24.dp) {
        // Anything inside can read LocalSpacing.current.
        Row(horizontalArrangement = Arrangement.spacedBy(LocalSpacing.current)) {
            OutlinedButton(onClick = {}) { Text("One") }
            OutlinedButton(onClick = {}) { Text("Two") }
        }
    }
}
