package samples.button

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// example: button.shape.default
// title: Default shape (fully rounded)
@Composable
fun ButtonShapeDefault() {
    Button(onClick = {}) {
        Text("Default")
    }
}

// example: button.shape.rounded
// title: Rounded corners with a fixed size
@Composable
fun ButtonShapeRounded() {
    Button(onClick = {}, shape = RoundedCornerShape(8.dp)) {
        Text("8 dp corners")
    }
}

// example: button.shape.square
// title: The Material square shape
@Composable
fun ButtonShapeSquare() {
    Button(onClick = {}, shape = ButtonDefaults.squareShape) {
        Text("Square")
    }
}

// example: button.shape.theme
// title: A shape from the theme
@Composable
fun ButtonShapeTheme() {
    Button(onClick = {}, shape = MaterialTheme.shapes.small) {
        Text("Theme small")
    }
}

// example: button.shape.percent
// title: Corners as a percent of the height
@Composable
fun ButtonShapePercent() {
    Button(onClick = {}, shape = RoundedCornerShape(percent = 25)) {
        Text("25 %")
    }
}

// example: button.shape.corners
// title: Different corners
@Composable
fun ButtonShapeCorners() {
    Button(
        onClick = {},
        shape = RoundedCornerShape(topStart = 20.dp, bottomEnd = 20.dp),
    ) {
        Text("Leaf")
    }
}

// example: button.shape.cut
// title: Cut corners
@Composable
fun ButtonShapeCut() {
    Button(onClick = {}, shape = CutCornerShape(8.dp)) {
        Text("Cut")
    }
}

// example: button.shape.polygon
// title: An Expressive shape from MaterialShapes
// theme: expressive
@Composable
fun ButtonShapePolygon() {
    Button(
        onClick = {},
        shape = MaterialShapes.Cookie9Sided.toShape(),
        contentPadding = PaddingValues(0.dp),
        modifier = Modifier.size(72.dp),
    ) {
        Icon(Icons.Filled.Favorite, contentDescription = "Like")
    }
}

// example: button.shapes.default
// title: Shape that changes when pressed
// theme: expressive
@Composable
fun ButtonShapesDefault() {
    Button(onClick = {}, shapes = ButtonDefaults.shapes()) {
        Text("Press me")
    }
}

// example: button.shapes.custom
// title: Your own resting and pressed shapes
// theme: expressive
@Composable
fun ButtonShapesCustom() {
    Button(
        onClick = {},
        shapes = ButtonDefaults.shapes(
            shape = ButtonDefaults.squareShape,
            pressedShape = RoundedCornerShape(4.dp),
        ),
    ) {
        Text("Square, tighter when pressed")
    }
}
