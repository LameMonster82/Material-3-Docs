---
api: NavEntry
summary: One screen of a NavDisplay: a key, its content, and metadata.
get: Usually made for you by [[entryProvider]], from `entry<Key> { }`.
---

A `NavEntry` is what [[NavDisplay]] shows for one key of the back stack: the key, the composable content, and metadata that tells scene strategies how to show it.

You rarely create one yourself. [[entryProvider]] makes one per key from your `entry<Key> { key -> ... }` calls.

Metadata is a map of extra information, read by the scene strategies and by `NavDisplay`:

- `DialogSceneStrategy.dialog()`: show this entry in a dialog.
- `ListDetailSceneStrategy.listPane()` and `detailPane()`: place it in a list-detail layout.
- `NavDisplay.transitionSpec { ... }`: its own animation.

Several can be combined with `+`, since they are maps.

## member Content
Draws the entry's screen.

## member contentKey
A stable ID for the entry's content. Saved state, like `rememberSaveable`, is kept per content key. By default it comes from the key.

## member metadata
The extra information described above.
