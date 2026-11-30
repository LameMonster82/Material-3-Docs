---
api: MutableInteractionSource
summary: An InteractionSource you can also write events into. The type of every `interactionSource` parameter.
get: Create one with `remember { MutableInteractionSource() }`.
---

A [[InteractionSource]] that events can also be added to. Components take one in their `interactionSource` parameter and write press, hover and focus events into it. You read them out.

```kotlin
val interactionSource = remember { MutableInteractionSource() }
val pressed by interactionSource.collectIsPressedAsState()
Button(onClick = {}, interactionSource = interactionSource) {
    Text(if (pressed) "Release to send" else "Hold to send")
}
```

Always create it in `remember`, or a new one is made on every recomposition and the state is lost.

See [[InteractionSource]] for how to read the states and the events.

## member emit
Adds an event, like `PressInteraction.Press(offset)`. A `suspend` function. Useful in tests, or to show a pressed state from code.

## member tryEmit
Adds an event without suspending. Returns `false` if it couldn't.
