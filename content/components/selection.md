---
title: Text selection
api: SelectionContainer
variants: [DisableSelection]
familyTitle: Selection
section: foundation
category: Text
summary: Lets the user select and copy text.
form1: Basic | Selection handled for you.
form2: With a state | You can read or clear the selection.
---

Text in Compose can't be selected by default. Wrap it in a `SelectionContainer` to let the user select and copy it.

```kotlin
SelectionContainer {
    Column {
        Text("Order number")
        Text("A-1042-7731")
    }
}
```

The selection can go across several `Text`s inside the container. To keep a part from being selected, wrap it in [[DisableSelection]].

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param state
Holds the current selection, so you can read or clear it.

## param content
The text that can be selected.

## variant DisableSelection
Inside a `SelectionContainer`, text in a `DisableSelection` can't be selected. Use it for labels next to the value the user would copy.
