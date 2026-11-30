package samples.progress

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ContainedLoadingIndicator
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.LinearWavyProgressIndicator
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalSlider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

/* ---------------- Progress ---------------- */

// example: progress.linear
// title: Linear: known progress and unknown
@Composable
fun ProgressLinear() {
    Column(Modifier.width(280.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
        LinearProgressIndicator(progress = { 0.6f }, modifier = Modifier.width(280.dp))
        LinearProgressIndicator(modifier = Modifier.width(280.dp))
    }
}

// example: progress.circular
// title: Circular: known progress and unknown
@Composable
fun ProgressCircular() {
    Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
        CircularProgressIndicator(progress = { 0.6f })
        CircularProgressIndicator()
    }
}

// example: progress.wavy
// title: Wavy indicators
// theme: expressive
@Composable
fun ProgressWavy() {
    Row(horizontalArrangement = Arrangement.spacedBy(24.dp), verticalAlignment = Alignment.CenterVertically) {
        LinearWavyProgressIndicator(progress = { 0.6f }, modifier = Modifier.width(200.dp))
        CircularWavyProgressIndicator(progress = { 0.6f })
    }
}

// example: progress.colors
// title: Colors and a round end
@Composable
fun ProgressColors() {
    LinearProgressIndicator(
        progress = { 0.4f },
        color = MaterialTheme.colorScheme.tertiary,
        trackColor = MaterialTheme.colorScheme.tertiaryContainer,
        strokeCap = StrokeCap.Round,
        modifier = Modifier.width(280.dp).height(8.dp),
    )
}

// example: loading.basic
// title: Loading indicator, plain and contained
// theme: expressive
@Composable
fun LoadingBasic() {
    Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
        LoadingIndicator()
        ContainedLoadingIndicator()
    }
}

/* ---------------- Slider ---------------- */

// example: slider.basic
// title: A slider from 0 to 1
@Composable
fun SliderBasic() {
    var volume by remember { mutableFloatStateOf(0.4f) }
    Slider(value = volume, onValueChange = { volume = it }, modifier = Modifier.width(280.dp))
}

// example: slider.steps
// title: Steps and a range
@Composable
fun SliderSteps() {
    var rating by remember { mutableFloatStateOf(3f) }
    Column(Modifier.width(280.dp)) {
        Text("Rating: ${rating.roundToInt()}")
        Slider(
            value = rating,
            onValueChange = { rating = it },
            valueRange = 1f..5f,
            steps = 3, // 3 stops between 1 and 5: 2, 3 and 4
        )
    }
}

// example: slider.range
// title: Pick a range with two thumbs
@Composable
fun SliderRange() {
    var price by remember { mutableStateOf(20f..60f) }
    Column(Modifier.width(280.dp)) {
        Text("€${price.start.roundToInt()} – €${price.endInclusive.roundToInt()}")
        RangeSlider(value = price, onValueChange = { price = it }, valueRange = 0f..100f)
    }
}

// example: slider.colors
// title: Tertiary colors
@Composable
fun SliderColorsExample() {
    var value by remember { mutableFloatStateOf(0.7f) }
    Slider(
        value = value,
        onValueChange = { value = it },
        colors = SliderDefaults.colors(
            thumbColor = MaterialTheme.colorScheme.tertiary,
            activeTrackColor = MaterialTheme.colorScheme.tertiary,
        ),
        modifier = Modifier.width(280.dp),
    )
}

// example: slider.vertical
// title: A vertical slider
// theme: expressive
@Composable
fun SliderVertical() {
    val state = remember { SliderState(value = 0.3f) }
    VerticalSlider(state = state, modifier = Modifier.height(200.dp))
}
