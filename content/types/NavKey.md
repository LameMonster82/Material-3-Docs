---
api: NavKey
summary: Marks a class as a key of a saved Navigation 3 back stack.
get: Implement it on your own key classes, and add `@Serializable`.
---

A key names a screen and holds its arguments, like `NoteDetail(id = 4)`. Keys are plain Kotlin classes: a `data object` for a screen without arguments, a `data class` for one with arguments.

`NavKey` is a marker interface with nothing to implement. You need it only when you save the back stack with [[rememberNavBackStack]]; then each key also needs `@Serializable`:

```kotlin
@Serializable data object NoteList : NavKey
@Serializable data class NoteDetail(val id: Int) : NavKey
```

A back stack in `remember { mutableStateListOf<Any>() }` accepts any keys, `NavKey` or not, but is lost when the app is recreated.

Keep keys small: an ID, not the whole object. The screen loads the rest.

See the [Navigation guide](../guides/navigation.html#keys).
