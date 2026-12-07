---
title: ViewModel
summary: Keep a screen's state and logic in a ViewModel: StateFlow, events, viewModelScope, SavedStateHandle, and one ViewModel per screen.
order: 2
---

A [[ViewModel]] holds a screen's state and the work behind it, outside the composables. Composables show the state and report what the user does; the ViewModel decides what happens.

## Example

```kotlin
class CounterViewModel : ViewModel() {
    private val _count = MutableStateFlow(0)
    val count: StateFlow<Int> = _count.asStateFlow()

    fun increment() { _count.update { it + 1 } }
}

@Composable
fun CounterRoute() {
    val viewModel = viewModel { CounterViewModel() }
    val count by viewModel.count.collectAsStateWithLifecycle()
    Button(onClick = viewModel::increment) { Text("Clicked $count times") }
}
```

## Setup

```kotlin
commonMain.dependencies {
    implementation("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose:2.11.0")   // viewModel()
    implementation("org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose:2.11.0")     // collectAsStateWithLifecycle
}
jvmMain.dependencies {
    // Desktop only: Dispatchers.Main, which viewModelScope uses.
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:<coroutines version>")
}
```

Without `kotlinx-coroutines-swing`, the first `viewModelScope.launch` on desktop crashes with "Module with the Main dispatcher is missing". Projects from the Kotlin Multiplatform wizard already have it. Use the same version as `kotlinx-coroutines-core` in your project.

## When to use one

`remember` and `rememberSaveable` are enough for state that belongs to one composable: whether a menu is open, what is typed in a field. See the [State guide](state.html).

Use a ViewModel when the state:

- comes from somewhere else, like a database, a server, or files;
- needs work that must not stop when the UI is rebuilt, like loading or saving;
- is shared by several composables of one screen.

A ViewModel **outlives the composables**: on Android it survives screen rotation, and its coroutines keep running while the screen is rebuilt.

## A full screen

::picture viewmodel.notes

The code below is one file: the UI state, the ViewModel, the entry point that connects them, and the screen.

::source samples/viewmodel/NotesViewModel.kt

The parts:

- **UI state:** one immutable data class with everything the screen shows. The screen redraws from it; nothing else.
- **StateFlow:** the ViewModel keeps a private `MutableStateFlow` and exposes a read-only `StateFlow`. Only the ViewModel changes the state, with `update { it.copy(...) }`.
- **Events:** plain functions, like `add(text)`. The screen calls them; the ViewModel changes the state. State flows down, events flow up.
- **Route and screen:** `NotesRoute` gets the ViewModel and connects it. `NotesScreen` gets only state and callbacks, so you can preview and test it with any state.

## Getting a ViewModel: viewModel()

[[viewModel]] creates the ViewModel the first time, and returns the same instance after that:

```kotlin
val vm = viewModel { NotesViewModel(repository) }        // the lambda creates it once
```

Pass what it needs into the lambda: a repository, an ID. For two ViewModels of the same class in one place, pass a `key`:

```kotlin
val left = viewModel(key = "left") { PanelViewModel() }
val right = viewModel(key = "right") { PanelViewModel() }
```

To reuse a way of creating a ViewModel, make a factory with [[viewModelFactory]] and pass it as `factory`.

## Reading state: collectAsStateWithLifecycle

```kotlin
val uiState by viewModel.uiState.collectAsStateWithLifecycle()
```

[[collectAsStateWithLifecycle]] turns a `StateFlow` into Compose state, like `collectAsState()`. It also **pauses while the screen is in the background**, so a flow from a database or the network does no work nobody sees.

You can also keep state in the ViewModel with `mutableStateOf` and read it directly. Both work; `StateFlow` keeps the ViewModel free of Compose, so it can be shared with non-Compose code and tested with plain coroutines.

## Doing work: viewModelScope

```kotlin
fun refresh() {
    viewModelScope.launch {
        _uiState.update { it.copy(loading = true) }
        val notes = repository.load()
        _uiState.update { it.copy(notes = notes, loading = false) }
    }
}
```

[[viewModelScope]] is cancelled when the ViewModel is cleared, so work stops when nobody needs it, and not earlier.

## Surviving process death: SavedStateHandle

On Android the system can stop the app in the background and recreate it later. The ViewModel is then new and empty. Keep small things the user would miss in a [[SavedStateHandle]]:

```kotlin
class EditorViewModel(private val savedState: SavedStateHandle) : ViewModel() {
    val draft: StateFlow<String> = savedState.getStateFlow("draft", "")
    fun onDraftChange(text: String) { savedState["draft"] = text }
}

val vm = viewModel { EditorViewModel(createSavedStateHandle()) }
```

## Where a ViewModel lives

Every ViewModel lives in a [[ViewModelStoreOwner]] and is cleared with it. Which owner `viewModel()` uses decides how long the ViewModel lives:

| Owner | ViewModel lives |
| --- | --- |
| The app's Activity (Android) or window | As long as the app or window. Shared by all screens |
| A Navigation 3 entry, with [[rememberViewModelStoreNavEntryDecorator]] | As long as the screen is on the back stack |
| Your own, from [[rememberViewModelStoreOwner]] | As long as that part of the UI |

With Navigation 3, give **each screen its own ViewModels**. Otherwise every note screen would share one `NoteViewModel`, and it would never be cleared:

```kotlin
NavDisplay(
    backStack = backStack,
    entryDecorators = listOf(
        rememberSaveableStateHolderNavEntryDecorator(),
        rememberViewModelStoreNavEntryDecorator(),      // from lifecycle-viewmodel-navigation3
    ),
    entryProvider = entryProvider {
        entry<NoteDetail> { key ->
            val vm = viewModel { NoteViewModel(key.id) }   // one per NoteDetail entry
            NoteScreen(vm)
        }
    },
)
```

See the [Navigation guide](navigation.html).

## Reacting to the lifecycle

To start and stop things when the screen becomes visible or goes to the background, like a camera or a refresh, use [[LifecycleResumeEffect]] or [[LifecycleStartEffect]].

## Rules of thumb

- Don't pass the ViewModel deep into the UI. Get it once in the screen's entry point, pass state and callbacks down.
- Don't keep composables, `Context` or other UI objects in a ViewModel. It outlives them.
- Don't create a ViewModel with its constructor in a composable (`NotesViewModel()`). That makes a new one on every recomposition. Use `viewModel { }`.

## Read more

- [Common ViewModel](https://kotlinlang.org/docs/multiplatform/compose-viewmodel.html) and [Lifecycle](https://kotlinlang.org/docs/multiplatform/compose-lifecycle.html) in Compose Multiplatform (JetBrains)
- [ViewModel overview](https://developer.android.com/topic/libraries/architecture/viewmodel) (Android Developers)

## Summary

| You want | Write |
| --- | --- |
| A ViewModel | `class XViewModel(...) : ViewModel()` |
| Get it in a composable | `val vm = viewModel { XViewModel(...) }` |
| Expose state | `private val _s = MutableStateFlow(...)`, `val s = _s.asStateFlow()` |
| Read state in Compose | `val s by vm.s.collectAsStateWithLifecycle()` |
| Change state | `_s.update { it.copy(...) }` |
| Background work | `viewModelScope.launch { }` |
| Keep a value through process death | `SavedStateHandle` from `createSavedStateHandle()` |
| One ViewModel per Navigation 3 screen | `rememberViewModelStoreNavEntryDecorator()` |
