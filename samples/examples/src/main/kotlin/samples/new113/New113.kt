package samples.new113

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.material3.carousel.CarouselParallaxScrollEffectState
import androidx.compose.material3.carousel.carouselParallaxScrollEffect
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/* ---------------- Scrollbar ---------------- */

// example: scrollbar.basic
// title: A list with a scrollbar that shows the position
@Composable
fun ScrollbarBasic() {
    // Starts scrolled down a little, only so the picture shows the thumb away from the top.
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = 6)
    LazyColumn(
        state = listState,
        modifier = Modifier
            .size(320.dp, 280.dp)
            .nonInteractiveScrollbar(
                // Lazy lists and scroll states provide this; it is null only for custom scrollables.
                state = listState.scrollIndicatorState!!,
                orientation = Orientation.Vertical,
                // The scrollbar normally fades out when scrolling stops. Kept visible for the picture.
                isFadeEnabled = false,
            ),
    ) {
        itemsIndexed(List(30) { "Message ${it + 1}" }) { _, text ->
            ListItem { Text(text) }
        }
    }
}

/* ---------------- Time pickers ---------------- */

// example: timepicker.scroll
// title: TimeScroll: hours and minutes on two scroll wheels
// theme: expressive
@Composable
fun TimePickerScroll() {
    val state = rememberTimePickerState(initialHour = 14, initialMinute = 30, is24Hour = true)
    TimeScroll(state = state, shapes = TimePickerDefaults.shapes())
}

// example: timepicker.vibrantdialog
// title: A vibrant time picker dialog with a TimeScroll inside
// theme: expressive
@Composable
fun TimePickerVibrantDialog() {
    val state = rememberTimePickerState(initialHour = 7, initialMinute = 45, is24Hour = true)
    // The Box only gives the picture a size. In an app, show the dialog when a state is true.
    Box(Modifier.size(380.dp, 420.dp)) {
        VibrantTimePickerDialog(
            onDismissRequest = {},
            confirmButton = { TextButton(onClick = { /* use state.hour, state.minute */ }) { Text("OK") } },
            dismissButton = { TextButton(onClick = {}) { Text("Cancel") } },
        ) {
            TimeScroll(state = state, shapes = TimePickerDefaults.shapes())
        }
    }
}

/* ---------------- Menu items you can check or select ---------------- */

// example: menu.checkable
// title: A checkable item and a group of selectable items
// theme: expressive
@Composable
fun MenuCheckable() {
    var showHidden by remember { mutableStateOf(true) }
    var sortBy by remember { mutableStateOf("Date") }
    val sorts = listOf("Name", "Date", "Size")
    Box(Modifier.size(280.dp, 340.dp)) {
        Box {
            IconButton(onClick = {}) { Icon(Icons.Filled.MoreVert, "View options") }
            DropdownMenuPopup(expanded = true, onDismissRequest = {}) {
                DropdownMenuGroup(shapes = MenuDefaults.groupShape(index = 0, count = 2)) {
                    // Like a checkbox: toggles, and shows a check mark when on.
                    CheckableDropdownMenuItem(
                        checked = showHidden,
                        onCheckedChange = { showHidden = it },
                        text = { Text("Show hidden files") },
                        shapes = MenuDefaults.itemShape(index = 0, count = 1),
                        checkedLeadingIcon = { Icon(Icons.Filled.Check, null) },
                    )
                }
                Spacer(Modifier.height(MenuDefaults.GroupSpacing))
                DropdownMenuGroup(shapes = MenuDefaults.groupShape(index = 1, count = 2)) {
                    // Like radio buttons: one of the group is selected.
                    sorts.forEachIndexed { index, sort ->
                        SelectableDropdownMenuItem(
                            selected = sort == sortBy,
                            onClick = { sortBy = sort },
                            text = { Text("Sort by ${sort.lowercase()}") },
                            shapes = MenuDefaults.itemShape(index = index, count = sorts.size),
                            selectedLeadingIcon = { Icon(Icons.Filled.Check, null) },
                        )
                    }
                }
            }
        }
    }
}

/* ---------------- Toggle button sizes ---------------- */

// example: togglebutton.sizes
// title: The same toggle button in each ToggleButtonSize
// theme: expressive
@Composable
fun ToggleButtonSizes() {
    val sizes = listOf(
        "XS" to ToggleButtonSize.ExtraSmall,
        "S" to ToggleButtonSize.Small,
        "M" to ToggleButtonSize.Medium,
        "L" to ToggleButtonSize.Large,
    )
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
        sizes.forEach { (label, size) ->
            var on by remember { mutableStateOf(label == "M") }
            ToggleButton(
                checked = on,
                onCheckedChange = { on = it },
                buttonSize = size,
                icon = { Icon(Icons.Filled.Star, contentDescription = null) },
            ) { Text(label) }
        }
    }
}

/* ---------------- Carousel parallax ---------------- */

private val photoColors = listOf(Color(0xFF8E6CEF), Color(0xFFEF6C8E), Color(0xFF6CB4EF), Color(0xFF6CEF9B), Color(0xFFEFC36C))
private val photoWidths = listOf(220, 140, 180, 120, 200)

// example: carousel.parallax
// title: A LazyRow of different widths with the carousel parallax effect
// theme: expressive
@Composable
fun CarouselParallax() {
    val listState = rememberLazyListState()
    val effect = remember(listState) { CarouselParallaxScrollEffectState(listState) }
    LazyRow(
        state = listState,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.width(400.dp).height(180.dp),
    ) {
        itemsIndexed(photoColors) { index, color ->
            Box(
                Modifier
                    .width(photoWidths[index].dp)
                    .fillMaxHeight()
                    // Clips the item with the shape and moves its content a little while it scrolls.
                    .carouselParallaxScrollEffect(index = index, state = effect, shape = MaterialTheme.shapes.extraLarge)
                    .background(color),
            )
        }
    }
}
