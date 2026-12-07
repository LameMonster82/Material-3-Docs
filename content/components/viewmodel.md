---
title: viewModel()
api: viewModel
parts: [collectAsStateWithLifecycle, rememberViewModelStoreNavEntryDecorator, rememberViewModelStoreOwner]
familyTitle: ViewModel parts
section: foundation
category: State
summary: Get a ViewModel in a composable, and read its state. Lifecycle library.
also: [ViewModel, SavedStateHandle, viewModelScope, viewModelFactory, ViewModelStoreOwner, LocalViewModelStoreOwner, createSavedStateHandle]
form1: Reified | The class is the type you ask for. Pass a factory or extras if it needs them.
form2: With a class | The class is passed as a value.
form3: With an initializer | You create the ViewModel yourself in a lambda. The easiest form.
---

`viewModel()` gets a [[ViewModel]] for the current screen. The first call creates it; later calls, and recompositions, get the **same instance**, until its owner is cleared.

```kotlin
@Composable
fun NotesRoute(repository: NotesRepository) {
    val viewModel = viewModel { NotesViewModel(repository) }
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    NotesScreen(uiState, onAdd = viewModel::add, onDelete = viewModel::delete)
}
```

::picture viewmodel.notes

- The lambda form creates the ViewModel with the arguments it needs. Inside, `createSavedStateHandle()` gives a [[SavedStateHandle]].
- [[collectAsStateWithLifecycle]] turns its `StateFlow` into Compose state, and stops collecting while the screen is in the background.
- Pass state and callbacks down to the screen, not the ViewModel. Then the screen can be previewed and tested without one.

**Which owner?** A ViewModel lives in the nearest [[ViewModelStoreOwner]]: on Android usually the Activity, otherwise the app's window. All screens under one owner share its ViewModels. With Navigation 3, add [[rememberViewModelStoreNavEntryDecorator]] so every screen gets its own, cleared when it leaves the back stack.

Library: `org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-compose`. See the [ViewModel guide](../guides/viewmodel.html).

## param viewModelStoreOwner
Where the ViewModel lives. Default: the nearest owner, from [[LocalViewModelStoreOwner]].

## param key
Tells apart two ViewModels of the same class in one owner, like `key = "note-$id"`. Without it, both calls get the same instance.

## param factory
Creates the ViewModel. Make one with [[viewModelFactory]]. Not needed for the lambda form.

## param extras
Extra values for the factory, like the saved state. The default comes from the owner.

## param modelClass
The ViewModel class, like `NotesViewModel::class`.

## param initializer
Creates the ViewModel: `{ NotesViewModel(repository) }`. Runs only once per owner and key. Inside, `createSavedStateHandle()` gives a [[SavedStateHandle]].

## param lifecycleOwner
Whose lifecycle decides when to collect. Default: the current screen, from `LocalLifecycleOwner`.

## param lifecycle
The lifecycle that decides when to collect, given directly.

## param minActiveState
Collect only while the lifecycle is at least in this state. Default: `STARTED`, which means visible.

## param context
The coroutine context to collect in. Rarely changed.

## param initialValue
The value until the first one arrives, for a `Flow` that is not a `StateFlow`.

## param viewModelStoreProvider
Creates one store per entry. For custom setups; the default is fine.

## param parent
The owner above this one. ViewModels not found here are looked up there.

## param savedStateRegistryOwner
Where saved state, like `SavedStateHandle`, is stored.

## param defaultArgs
Starting values for `SavedStateHandle`.

## param defaultCreationExtras
Extras passed to factories by default.

## param defaultFactory
The factory used when `viewModel()` gets none.

## param provider
Creates the store for this owner.

## variant collectAsStateWithLifecycle
Turns a `StateFlow` (or a `Flow` with an `initialValue`) into Compose state. It collects only while the screen is at least started, and pauses in the background, which saves work and battery. Prefer it over `collectAsState()` for flows from a ViewModel.

```kotlin
val uiState by viewModel.uiState.collectAsStateWithLifecycle()
```

Library: `org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose`.

## variant rememberViewModelStoreNavEntryDecorator
A [[NavDisplay]] entry decorator that gives **each back stack entry its own ViewModels**. A ViewModel created in a screen is cleared when its key is removed from the back stack. Add it to `entryDecorators`, next to the default one:

```kotlin
NavDisplay(
    backStack = backStack,
    entryDecorators = listOf(
        rememberSaveableStateHolderNavEntryDecorator(),
        rememberViewModelStoreNavEntryDecorator(),
    ),
    entryProvider = entryProvider {
        entry<NoteDetail> { key -> NoteScreen(viewModel { NoteViewModel(key.id) }) }
    },
)
```

Library: `org.jetbrains.androidx.lifecycle:lifecycle-viewmodel-navigation3`.

## variant rememberViewModelStoreOwner
Creates your own [[ViewModelStoreOwner]] for a part of the screen. ViewModels created under it are cleared when it leaves the composition. Provide it with `CompositionLocalProvider(LocalViewModelStoreOwner provides owner)`. Most apps don't need this; Navigation 3's decorator does it per screen.
