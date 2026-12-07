---
api: SavedStateHandle
summary: Key-value storage in a ViewModel that survives the app being stopped and recreated.
get: In the lambda of [[viewModel]], call `createSavedStateHandle()` and pass it to your ViewModel.
---

A ViewModel survives rotation, but not the system stopping the app in the background. A `SavedStateHandle` does: values in it are saved with the screen and come back when the app is recreated. Use it for small things the user would lose: a draft, a selected tab, a search query.

```kotlin
class EditorViewModel(private val savedState: SavedStateHandle) : ViewModel() {
    val draft: StateFlow<String> = savedState.getStateFlow("draft", "")
    fun onDraftChange(text: String) { savedState["draft"] = text }
}

val vm = viewModel { EditorViewModel(createSavedStateHandle()) }
```

Store only small, simple values: strings, numbers, small data classes made `@Serializable`. Large data belongs in a database or file; save its ID here.

It works like `rememberSaveable`, but for the ViewModel. See the [State guide](../guides/state.html#remembersaveable).

## member get
Reads a value: `savedState.get<String>("draft")`.

## member set
Writes a value: `savedState["draft"] = text`.

## member getStateFlow
The value as a `StateFlow`, with a default. Changes through `set` update the flow.

## member getMutableStateFlow
The value as a `MutableStateFlow`: setting its `value` also saves it.

## member contains
`true` if a value is stored under the key.

## member remove
Removes a value.

## member keys
All stored keys.
