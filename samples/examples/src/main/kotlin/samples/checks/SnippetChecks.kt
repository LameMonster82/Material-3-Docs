// Code shown in content pages without a picture. Kept here only so it compiles; never rendered.

package samples.checks

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.animation.animateBounds
import androidx.compose.animation.togetherWith
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass
import androidx.compose.runtime.setValue
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateFloat
import androidx.compose.foundation.background
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.graphicsLayer

@Composable
fun GridSnippet() {
    Grid(
        config = {
            column(120.dp)   // a fixed column
            column(1.fr)     // takes the rest
            row(48.dp)
            row(48.dp)
            gap(8.dp)
        },
    ) {
        Text("Name")
        Text("Ada Lovelace")
        Text("Notes", Modifier.gridItem(row = 2, column = 1))
        Text("First programmer", Modifier.gridItem(row = 2, column = 2))
    }
}

@Composable
fun FlexBoxSnippet() {
    FlexBox(
        config = FlexBoxConfig {
            direction(FlexDirection.Row)
            wrap(FlexWrap.Wrap)
            gap(8.dp)
        },
    ) {
        Text("Grows", Modifier.flex { grow(1f) })
        Text("Fixed")
        Text("Shrinks first", Modifier.flex { shrink(2f) })
    }
}

@Composable
private fun Item(modifier: Modifier) = Text("Item", modifier)

@OptIn(androidx.compose.animation.ExperimentalSharedTransitionApi::class)
@Composable
fun LookaheadSnippet(wide: Boolean) {
    androidx.compose.ui.layout.LookaheadScope {
        val itemModifier = Modifier.animateBounds(this)
        if (wide) Row { Item(itemModifier); Item(itemModifier) }
        else Column { Item(itemModifier); Item(itemModifier) }
    }
}

@Composable private fun Header() = Text("Header")
@Composable private fun Body(headerHeight: Int) = Text("Body below $headerHeight px")

@Composable
fun SubcomposeSnippet() {
    androidx.compose.ui.layout.SubcomposeLayout { constraints ->
        val header = subcompose("header") { Header() }.map { it.measure(constraints) }
        val headerHeight = header.sumOf { it.height }
        val body = subcompose("body") { Body(headerHeight) }.map { it.measure(constraints) }
        layout(constraints.maxWidth, constraints.maxHeight) {
            header.forEach { it.place(0, 0) }
            body.forEach { it.place(0, headerHeight) }
        }
    }
}

/* ---------- Animation guide ---------- */

@Composable
fun AnimSnippets(selected: Boolean, expanded: Boolean, visible: Boolean, count: Int) {
    val size by androidx.compose.animation.core.animateDpAsState(if (selected) 64.dp else 48.dp, label = "size")
    val color by androidx.compose.animation.animateColorAsState(
        if (selected) androidx.compose.material3.MaterialTheme.colorScheme.primary
        else androidx.compose.material3.MaterialTheme.colorScheme.surfaceVariant,
        label = "color",
    )
    Box(Modifier.size(size).background(color))

    val alpha by androidx.compose.animation.core.animateFloatAsState(
        targetValue = if (selected) 1f else 0.4f,
        animationSpec = androidx.compose.animation.core.tween(durationMillis = 300),
        label = "alpha",
    )
    val bouncy by androidx.compose.animation.core.animateDpAsState(
        targetValue = if (selected) 16.dp else 0.dp,
        animationSpec = androidx.compose.animation.core.spring(
            dampingRatio = androidx.compose.animation.core.Spring.DampingRatioMediumBouncy,
            stiffness = androidx.compose.animation.core.Spring.StiffnessLow,
        ),
        label = "offset",
    )
    val themed by androidx.compose.animation.core.animateDpAsState(
        targetValue = if (selected) 16.dp else 0.dp,
        animationSpec = androidx.compose.material3.MaterialTheme.motionScheme.defaultSpatialSpec(),
        label = "themed",
    )

    androidx.compose.animation.AnimatedVisibility(
        visible = visible,
        enter = androidx.compose.animation.fadeIn() + androidx.compose.animation.expandVertically(),
        exit = androidx.compose.animation.fadeOut() + androidx.compose.animation.shrinkVertically(),
    ) { Text("Details") }

    androidx.compose.animation.AnimatedContent(targetState = count, label = "count") { value -> Text("$value") }
    androidx.compose.animation.Crossfade(targetState = selected, label = "fade") { s -> Text(if (s) "On" else "Off") }

    Column(Modifier.animateContentSize()) { Text(if (expanded) "Long text..." else "Short") }

    val transition = androidx.compose.animation.core.rememberInfiniteTransition(label = "pulse")
    val pulse by transition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1f,
        animationSpec = androidx.compose.animation.core.infiniteRepeatable(
            androidx.compose.animation.core.tween(800),
            androidx.compose.animation.core.RepeatMode.Reverse,
        ),
        label = "pulse",
    )
    Text("Live", Modifier.graphicsLayer { this.alpha = pulse * alpha; translationX = bouncy.toPx() + themed.toPx() })
}

@Composable
fun AnimatableSnippet(target: Float) {
    val offset = remember { androidx.compose.animation.core.Animatable(0f) }
    androidx.compose.runtime.LaunchedEffect(target) {
        offset.animateTo(target)
    }
    Text("Moves", Modifier.graphicsLayer { translationX = offset.value })
}

/* ---------- Navigation 3 guide ---------- */

@kotlinx.serialization.Serializable
data object HomeKey : androidx.navigation3.runtime.NavKey

@kotlinx.serialization.Serializable
data class ItemKey(val id: Int) : androidx.navigation3.runtime.NavKey

/** Lists every key class, so the back stack can be saved on all platforms. */
val navConfig = androidx.savedstate.serialization.SavedStateConfiguration {
    serializersModule = kotlinx.serialization.modules.SerializersModule {
        polymorphic(androidx.navigation3.runtime.NavKey::class) {
            subclass(HomeKey::class, HomeKey.serializer())
            subclass(ItemKey::class, ItemKey.serializer())
        }
    }
}

@Composable
fun SavedBackStackSnippet() {
    val backStack = androidx.navigation3.runtime.rememberNavBackStack(navConfig, HomeKey)
    androidx.navigation3.ui.NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = androidx.navigation3.runtime.entryProvider {
            entry<HomeKey> { androidx.compose.material3.Button(onClick = { backStack.add(ItemKey(7)) }) { Text("Open") } }
            entry<ItemKey> { key -> Text("Item ${key.id}") }
        },
    )
}

data object ColorPicker

@Composable
fun ResultSnippet() {
    val backStack = remember { androidx.compose.runtime.mutableStateListOf<Any>(HomeKey) }
    androidx.navigation3.ui.NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator(),
            androidx.navigation3.runtime.result.rememberResultEventBusNavEntryDecorator(),
        ),
        entryProvider = androidx.navigation3.runtime.entryProvider {
            entry<HomeKey> {
                var color by remember { androidx.compose.runtime.mutableStateOf("none") }
                // Called when the picker sends a String.
                androidx.navigation3.runtime.result.ResultEffect<String> { picked -> color = picked }
                androidx.compose.material3.Button(onClick = { backStack.add(ColorPicker) }) { Text("Color: $color") }
            }
            entry<ColorPicker> {
                val bus = androidx.navigation3.runtime.result.LocalResultEventBus.current
                androidx.compose.material3.Button(onClick = {
                    bus.sendResult("Blue")
                    backStack.removeLastOrNull()
                }) { Text("Blue") }
            }
        },
    )
}

@Composable
fun TransitionSnippet(backStack: androidx.compose.runtime.snapshots.SnapshotStateList<Any>) {
    androidx.navigation3.ui.NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        transitionSpec = {
            androidx.compose.animation.slideInHorizontally { it } togetherWith androidx.compose.animation.slideOutHorizontally { -it }
        },
        popTransitionSpec = {
            androidx.compose.animation.slideInHorizontally { -it } togetherWith androidx.compose.animation.slideOutHorizontally { it }
        },
        entryProvider = androidx.navigation3.runtime.entryProvider {
            entry<HomeKey> { Text("Home") }
            // This screen fades instead.
            entry<ItemKey>(metadata = androidx.navigation3.ui.NavDisplay.transitionSpec {
                androidx.compose.animation.fadeIn() togetherWith androidx.compose.animation.fadeOut()
            }) { Text("Item") }
        },
    )
}

/* ---------- ViewModel guide ---------- */

/** Keeps the draft text through process death with a SavedStateHandle. */
class EditorViewModel(private val savedState: androidx.lifecycle.SavedStateHandle) : androidx.lifecycle.ViewModel() {
    val draft: kotlinx.coroutines.flow.StateFlow<String> = savedState.getStateFlow("draft", "")
    fun onDraftChange(text: String) { savedState["draft"] = text }
}

@Composable
fun EditorSnippet() {
    val vm = androidx.lifecycle.viewmodel.compose.viewModel { EditorViewModel(createSavedStateHandle()) }
    val draft by vm.draft.collectAsStateWithLifecycle()
    Text(draft)
}

/** A ViewModel that needs an argument: the id of the note it shows. */
class NoteViewModel(val noteId: Int) : androidx.lifecycle.ViewModel()

@Composable
fun PerScreenViewModelSnippet() {
    val backStack = remember { androidx.compose.runtime.mutableStateListOf<Any>(HomeKey) }
    androidx.navigation3.ui.NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator(),
            // Each entry gets its own ViewModels, cleared when the entry leaves the back stack.
            androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = androidx.navigation3.runtime.entryProvider {
            entry<HomeKey> { Text("Home") }
            entry<ItemKey> { key ->
                val vm = androidx.lifecycle.viewmodel.compose.viewModel { NoteViewModel(key.id) }
                Text("Note ${vm.noteId}")
            }
        },
    )
}

val notesFactory = androidx.lifecycle.viewmodel.viewModelFactory {
    initializer { EditorViewModel(createSavedStateHandle()) }
}

@Composable
fun LifecycleSnippet(onRefresh: () -> Unit) {
    // Runs when the screen is resumed (shown and in front), and again each time it comes back.
    androidx.lifecycle.compose.LifecycleResumeEffect(Unit) {
        onRefresh()
        onPauseOrDispose { }
    }
}

/* ---------- Search bar that hides on scroll (material3 1.13) ---------- */

@Composable
fun SearchBarScrollSnippet() {
    val textState = androidx.compose.foundation.text.input.rememberTextFieldState()
    val searchState = androidx.compose.material3.rememberSearchBarState()
    // Saved scroll position of the bar; survives recreation.
    val scrollState = androidx.compose.material3.rememberSearchBarScrollState()
    val scrollBehavior = androidx.compose.material3.SearchBarDefaults.enterAlwaysSearchBarScrollBehavior(scrollState = scrollState)
    androidx.compose.material3.Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            androidx.compose.material3.AppBarWithSearch(
                state = searchState,
                inputField = {
                    androidx.compose.material3.SearchBarDefaults.InputField(
                        textFieldState = textState,
                        searchBarState = searchState,
                        onSearch = {},
                    )
                },
                scrollBehavior = scrollBehavior,
            )
        },
    ) { padding ->
        androidx.compose.foundation.lazy.LazyColumn(contentPadding = padding) {
            items(50) { Text("Result $it") }
        }
    }
}
