package samples.pickers

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DateRangePicker
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TimeInput
import androidx.compose.material3.TimePicker
import androidx.compose.material3.TimePickerLayoutType
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.HorizontalUncontainedCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberDateRangePickerState
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/* ---------------- Date picker ---------------- */

// example: datepicker.basic
// title: A date picker with a selected date
@Composable
fun DatePickerBasic() {
    // Dates are milliseconds since 1970 (UTC). This is 12 May 2026.
    val state = rememberDatePickerState(initialSelectedDateMillis = 1_778_544_000_000L)
    DatePicker(state = state, modifier = Modifier.width(360.dp))
    // Read the choice with state.selectedDateMillis
}

// example: datepicker.range
// title: Pick a start and end date
@Composable
fun DatePickerRange() {
    val state = rememberDateRangePickerState(
        initialSelectedStartDateMillis = 1_778_544_000_000L,
        initialSelectedEndDateMillis = 1_778_803_200_000L,
    )
    DateRangePicker(state = state, modifier = Modifier.size(360.dp, 520.dp))
}

/* ---------------- Time picker ---------------- */

// example: timepicker.basic
// title: A clock dial
@Composable
fun TimePickerBasic() {
    val state = rememberTimePickerState(initialHour = 9, initialMinute = 30, is24Hour = false)
    TimePicker(state = state, layoutType = TimePickerLayoutType.Vertical)
    // Read the choice with state.hour and state.minute
}

// example: timepicker.input
// title: Type the time instead
@Composable
fun TimePickerInput() {
    val state = rememberTimePickerState(initialHour = 18, initialMinute = 45, is24Hour = true)
    TimeInput(state = state)
}

/* ---------------- Carousel ---------------- */

// example: carousel.multibrowse
// title: A carousel with large and small items
@Composable
fun CarouselMultiBrowse() {
    val colors = listOf(Color(0xFF8E6CEF), Color(0xFFEF6C8E), Color(0xFF6CB4EF), Color(0xFF6CEF9B), Color(0xFFEFC36C))
    HorizontalMultiBrowseCarousel(
        state = rememberCarouselState { colors.size },
        preferredItemWidth = 186.dp,
        itemSpacing = 8.dp,
        modifier = Modifier.width(360.dp).height(200.dp),
    ) { index ->
        // maskClip gives each item the rounded shape that changes while scrolling.
        Box(
            Modifier.fillMaxSize().maskClip(MaterialTheme.shapes.extraLarge).background(colors[index]),
            contentAlignment = Alignment.Center,
        ) { Text("Photo ${index + 1}", color = Color.White) }
    }
}

// example: carousel.uncontained
// title: Items of the same width
@Composable
fun CarouselUncontained() {
    val colors = listOf(Color(0xFF8E6CEF), Color(0xFFEF6C8E), Color(0xFF6CB4EF), Color(0xFF6CEF9B))
    HorizontalUncontainedCarousel(
        state = rememberCarouselState { colors.size },
        itemWidth = 150.dp,
        itemSpacing = 8.dp,
        modifier = Modifier.width(360.dp).height(160.dp),
    ) { index ->
        Box(Modifier.fillMaxSize().maskClip(MaterialTheme.shapes.extraLarge).background(colors[index]))
    }
}

/* ---------------- Pull to refresh ---------------- */

// example: pulltorefresh.refreshing
// title: A list while refreshing
@Composable
fun PullToRefreshRefreshing() {
    PullToRefreshBox(
        isRefreshing = true, // normally your state, true while loading
        onRefresh = { /* start loading */ },
        modifier = Modifier.size(360.dp, 260.dp),
    ) {
        LazyColumn(Modifier.fillMaxSize()) {
            items(5) { i -> ListItem(headlineContent = { Text("Message ${i + 1}") }) }
        }
    }
}

/* ---------------- Swipe to dismiss ---------------- */

// example: swipe.basic
// title: The background shown while swiping
@Composable
fun SwipeBasic() {
    // Swiped open only for this picture. Normally: rememberSwipeToDismissBoxState()
    val state = rememberSwipeToDismissBoxState(initialValue = SwipeToDismissBoxValue.EndToStart)
    SwipeToDismissBox(
        state = state,
        backgroundContent = {
            Box(
                Modifier.fillMaxSize().background(MaterialTheme.colorScheme.errorContainer).padding(horizontal = 20.dp),
                contentAlignment = Alignment.CenterEnd,
            ) { Icon(Icons.Filled.Delete, contentDescription = "Delete") }
        },
        onDismiss = { direction -> /* remove the item */ },
        modifier = Modifier.width(360.dp),
    ) {
        ListItem(headlineContent = { Text("Swipe me") })
    }
}

/* ---------------- Theme ---------------- */

// example: theme.custom
// title: Your own colors
@Composable
fun ThemeCustom() {
    val myColors: ColorScheme = lightColorScheme(
        primary = Color(0xFF00696B),
        onPrimary = Color.White,
        secondaryContainer = Color(0xFFCCE8E8),
        onSecondaryContainer = Color(0xFF051F20),
    )
    MaterialTheme(colorScheme = myColors) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {}) { Text("Primary") }
            FilledTonalButton(onClick = {}) { Text("Tonal") }
            OutlinedButton(onClick = {}) { Text("Outlined") }
        }
    }
}
