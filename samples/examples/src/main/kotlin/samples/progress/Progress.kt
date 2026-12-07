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
import androidx.compose.material3.rememberRangeSliderState
import androidx.compose.material3.rememberSliderState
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
    // The state holds the value. onValueChange gets each new value while dragging;
    // write it back to accept it.
    val volume = rememberSliderState(value = 0.4f)
    Slider(state = volume, onValueChange = { volume.value = it }, modifier = Modifier.width(280.dp))
}

// example: slider.steps
// title: Steps and a range
@Composable
fun SliderSteps() {
    // 3 stops between 1 and 5: 2, 3 and 4.
    val rating = rememberSliderState(value = 3f, steps = 3, trackRange = 1f..5f)
    Column(Modifier.width(280.dp)) {
        Text("Rating: ${rating.value.roundToInt()}")
        Slider(state = rating, onValueChange = { rating.value = it })
    }
}

// example: slider.range
// title: Pick a range with two thumbs
@Composable
fun SliderRange() {
    val price = rememberRangeSliderState(startValue = 20f, endValue = 60f, trackRange = 0f..100f)
    Column(Modifier.width(280.dp)) {
        Text("€${price.startValue.roundToInt()} – €${price.endValue.roundToInt()}")
        RangeSlider(
            state = price,
            onValueChange = { range ->
                price.startValue = range.start
                price.endValue = range.endInclusive
            },
        )
    }
}

// example: slider.colors
// title: Tertiary colors
@Composable
fun SliderColorsExample() {
    val value = rememberSliderState(value = 0.7f)
    Slider(
        state = value,
        onValueChange = { value.value = it },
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
    val state = rememberSliderState(value = 0.3f)
    // The state holds the value; onValueChange decides what to do with a new one.
    VerticalSlider(state = state, onValueChange = { state.value = it }, modifier = Modifier.height(200.dp))
}
