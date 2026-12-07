---
api: ResultEventBus
summary: Passes a result from one Navigation 3 screen back to an earlier one, like a picked color.
get: Add `rememberResultEventBusNavEntryDecorator()` to the `entryDecorators` of NavDisplay; read it with `LocalResultEventBus.current`.
---

Sometimes a screen opens another to get an answer: a color picker, a contact chooser. A `ResultEventBus` carries the answer back.

```kotlin
NavDisplay(
    backStack = backStack,
    entryDecorators = listOf(
        rememberSaveableStateHolderNavEntryDecorator(),   // keep the default
        rememberResultEventBusNavEntryDecorator(),
    ),
    entryProvider = entryProvider {
        entry<Home> {
            var color by remember { mutableStateOf("none") }
            ResultEffect<String> { picked -> color = picked }   // receives results of type String
            Button(onClick = { backStack.add(ColorPicker) }) { Text("Color: $color") }
        }
        entry<ColorPicker> {
            val bus = LocalResultEventBus.current
            Button(onClick = { bus.sendResult("Blue"); backStack.removeLastOrNull() }) { Text("Blue") }
        }
    },
)
```

Results are matched by type. For two results of the same type, use the forms with a `resultKey` string.

For data the whole app shares, a shared state holder or ViewModel is often simpler than results.

## member sendResult
Sends a result. The waiting `ResultEffect` of the same type receives it.

## member removeResult
Drops a result that was sent but not received yet.

## member conflateAsState
The latest result as a `State`, with a default value until one arrives.
