package samples.resources

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageShader
import androidx.compose.ui.graphics.ShaderBrush
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import org.jetbrains.compose.resources.imageResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import samples.res.Res
import samples.res.app_name
import samples.res.greeting
import samples.res.ic_rocket
import samples.res.landscape
import samples.res.launch
import samples.res.leaf
import samples.res.tile

// example: res.image
// title: A PNG from composeResources/drawable, cropped to fill a rounded box
@Composable
fun ResImage() {
    Image(
        painter = painterResource(Res.drawable.landscape),
        contentDescription = "Hills at sunset",
        contentScale = ContentScale.Crop,
        modifier = Modifier.size(280.dp, 160.dp).clip(MaterialTheme.shapes.large),
    )
}

// example: res.scale
// title: The same image with Fit, Crop and FillBounds
@Composable
fun ResScale() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        listOf(ContentScale.Fit, ContentScale.Crop, ContentScale.FillBounds).forEach { scale ->
            Image(
                painter = painterResource(Res.drawable.landscape),
                contentDescription = null,
                contentScale = scale,
                modifier = Modifier.size(120.dp).background(MaterialTheme.colorScheme.surfaceContainerHighest),
            )
        }
    }
}

// example: res.icon
// title: An XML vector and an SVG as icons
@Composable
fun ResIcon() {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        // Icon tints the drawing with the content color. Good for one-color icons.
        Button(onClick = {}) {
            Icon(painterResource(Res.drawable.ic_rocket), contentDescription = null, Modifier.size(ButtonDefaults.IconSize))
            Spacer(Modifier.size(ButtonDefaults.IconSpacing))
            Text(stringResource(Res.string.launch))
        }
        IconButton(onClick = {}) {
            Icon(painterResource(Res.drawable.ic_rocket), contentDescription = "Launch")
        }
        // Image keeps the colors of the file. Use it for colored icons.
        Image(painterResource(Res.drawable.leaf), contentDescription = "Leaf", Modifier.size(32.dp))
    }
}

// example: res.texture
// title: A small PNG repeated as a background texture
@Composable
fun ResTexture() {
    val tile = imageResource(Res.drawable.tile)
    Box(
        Modifier
            .size(280.dp, 140.dp)
            .clip(MaterialTheme.shapes.large)
            .background(ShaderBrush(ImageShader(tile, TileMode.Repeated, TileMode.Repeated))),
        contentAlignment = Alignment.Center,
    ) {
        Surface(shape = MaterialTheme.shapes.medium) {
            Text("Text on a texture", Modifier.padding(12.dp))
        }
    }
}

// example: res.strings
// title: Text from composeResources/values/strings.xml
@Composable
fun ResStrings() {
    Column {
        Text(stringResource(Res.string.app_name), style = MaterialTheme.typography.titleLarge)
        // %1$s in the XML is replaced by the first argument.
        Text(stringResource(Res.string.greeting, "Ada"))
    }
}
