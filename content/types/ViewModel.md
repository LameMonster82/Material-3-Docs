---
api: ViewModel
summary: Holds a screen's state and logic, and outlives the composables that show it.
get: Extend it with your own class, and get an instance in a composable with [[viewModel]].
---

A `ViewModel` holds the state of a screen and the work behind it: loading data, saving changes, reacting to events. It is a plain Kotlin class that extends `ViewModel`:

```kotlin
class NotesViewModel(private val repository: NotesRepository) : ViewModel() {
    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()

    fun add(text: String) { /* change _uiState, save in viewModelScope */ }
}
```

Why not just `remember`? A ViewModel **lives longer than the composables**. On Android it survives screen rotation, and work started in [[viewModelScope]] keeps running while the screen is rebuilt. It is cleared only when its owner is: the Activity finishing, or with Navigation 3, its entry leaving the back stack.

::picture viewmodel.notes

Rules of thumb:

- Expose state as a read-only `StateFlow`, and change it only inside the ViewModel.
- Expose events as functions: `add(text)`, `delete(id)`.
- Don't keep composables, `Context`, or anything from the UI in a ViewModel. It outlives them.

Two more things every ViewModel has:

- [[viewModelScope]]: a coroutine scope that is cancelled when the ViewModel is cleared. Launch loading and saving here. On desktop it needs `kotlinx-coroutines-swing`; see the guide.
- `onCleared()`: override it to release resources just before the ViewModel is cleared.

See the [ViewModel guide](../guides/viewmodel.html).

## member addCloseable
Adds something to close when the ViewModel is cleared, like a connection.

## member getCloseable
Returns a closeable added with a key.
