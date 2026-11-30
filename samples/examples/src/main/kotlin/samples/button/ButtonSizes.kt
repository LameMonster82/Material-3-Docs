package samples.button

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// example: button.size.expressive
// title: Expressive sizes
// theme: expressive
@Composable
fun ButtonSizes() {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        SizedButton("Extra small", ButtonDefaults.ExtraSmallContainerHeight)
        SizedButton("Small", ButtonDefaults.MinHeight)
        SizedButton("Medium", ButtonDefaults.MediumContainerHeight)
        SizedButton("Large", ButtonDefaults.LargeContainerHeight)
    }
}

/** One button sized for [height]. Each *For(height) helper picks matching values. */
@Composable
private fun SizedButton(label: String, height: Dp) {
    Button(
        onClick = {},
        modifier = Modifier.heightIn(height),
        shapes = ButtonDefaults.shapesFor(height),
        contentPadding = ButtonDefaults.contentPaddingFor(height),
    ) {
        Text(label, style = ButtonDefaults.textStyleFor(height))
    }
}
