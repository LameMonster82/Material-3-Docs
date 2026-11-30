---
title: Popup and Dialog
api: Popup
variants: [Dialog]
familyTitle: Windows
section: foundation
category: Windows
summary: Show content above everything else, as a popup or a dialog window.
form1: Aligned | Placed by alignment and offset, relative to its parent.
form2: With a position provider | You compute the position yourself.
---

A `Popup` shows content on top of the rest of the screen, placed next to where it is in your layout. Material's menus and tooltips use it.

```kotlin
Box {
    IconButton(onClick = { open = true }) { Icon(Icons.Filled.Info, "Info") }
    if (open) {
        Popup(alignment = Alignment.TopEnd, onDismissRequest = { open = false }) {
            Surface(shadowElevation = 4.dp) { Text("Saved 2 minutes ago", Modifier.padding(8.dp)) }
        }
    }
}
```

A popup is shown while it is in the composition. Keep a `Boolean` state and wrap it in `if`.

Prefer the Material versions when they fit: [[DropdownMenu]] for a list of actions, [[PlainTooltip]] for a short hint, [[AlertDialog]] for a question.

## param alignment
Where the popup goes, relative to its parent: `Alignment.TopEnd` puts it at the top end corner.

## param offset
Moves the popup from its aligned position, in pixels.

## param popupPositionProvider
Computes the position yourself, from the parent's bounds and the popup's size.

## param onDismissRequest
Called when the user taps outside or presses back or Escape. Set your state to `false` here.

## param properties
Whether the popup takes focus, closes on outside taps, and more. See `PopupProperties` or `DialogProperties`.

## param content
What the popup or dialog shows. Give it a background, like a `Surface`; it has none.

## variant Dialog
A `Dialog` shows content in the middle of the screen, with a dim layer behind it. The user can't use the rest of the app until it closes.

```kotlin
if (showDialog) {
    Dialog(onDismissRequest = { showDialog = false }) {
        Surface(shape = MaterialTheme.shapes.extraLarge) { MyForm() }
    }
}
```

In Material apps, [[AlertDialog]] and [[BasicAlertDialog]] give you the right shape, colors and button layout.
