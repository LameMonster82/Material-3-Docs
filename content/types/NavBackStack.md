---
api: NavBackStack
summary: A back stack of NavKeys that Compose watches and that can be saved.
get: Use [[rememberNavBackStack]].
---

A `NavBackStack` is a `MutableList` of [[NavKey]]s. Like `mutableStateListOf`, changes to it update the screen. Unlike it, [[rememberNavBackStack]] saves it, so it survives rotation and the app being stopped.

Use it like any list:

```kotlin
backStack.add(NoteDetail(4))          // go forward
backStack.removeLastOrNull()          // go back
backStack.removeAll { it is NoteDetail }   // close all notes
```

See the [Navigation guide](../guides/navigation.html#saving-the-back-stack).
