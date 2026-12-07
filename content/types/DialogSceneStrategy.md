---
api: DialogSceneStrategy
summary: Shows back stack entries marked as dialogs in a dialog window, over the screen below.
get: Create it with `DialogSceneStrategy()` and pass it in `sceneStrategies`.
---

With a `DialogSceneStrategy`, a dialog is just another key on the back stack. Back closes it, like any screen.

1. Pass `sceneStrategies = listOf(DialogSceneStrategy())` to [[NavDisplay]].
2. Mark the dialog's entry: `entry<ConfirmDelete>(metadata = DialogSceneStrategy.dialog()) { ... }`.
3. Open it with `backStack.add(ConfirmDelete(id))`, close it with `backStack.removeLastOrNull()`.

::example nav3.dialog

The entry's content is the dialog's inside: give it a background, like a `Surface` with `MaterialTheme.shapes.extraLarge`. The screen below stays visible behind the dim layer.

For a quick question inside one screen, an [[AlertDialog]] with a `Boolean` state is simpler. Use a dialog entry when the dialog is a destination of its own: it can be opened from several places, or should come back after rotation.

## member dialog
The metadata that marks an entry as a dialog. Pass `DialogProperties` to change, for example, whether tapping outside closes it.

## member DialogKey
The metadata key behind `dialog()`. For your own strategies.
