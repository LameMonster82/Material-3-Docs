---
api: SceneStrategy
summary: Decides how NavDisplay arranges the top entries of the back stack.
get: Use a ready-made one, like [[DialogSceneStrategy]] or `rememberListDetailSceneStrategy()`, or implement your own.
---

A **scene** is what [[NavDisplay]] shows at one time: one screen, a dialog over a screen, or two panes side by side. A `SceneStrategy` looks at the entries on the back stack and decides on a scene.

`NavDisplay` tries its `sceneStrategies` in order. The first one that returns a scene wins. If none does, the top entry fills the display ([[SinglePaneSceneStrategy]]).

| Strategy | Shows |
| --- | --- |
| [[SinglePaneSceneStrategy]] | The top entry, full size. The fallback |
| [[DialogSceneStrategy]] | Entries marked `dialog()` in a dialog, over the screen below |
| [[ListDetailSceneStrategy]] | List and detail entries side by side on wide windows |
| [[SupportingPaneSceneStrategy]] | Main and supporting entries side by side |

Strategies decide by the entries' **metadata**, set with `entry<Key>(metadata = ...)`. The back stack stays a plain list of keys.

Combine strategies by listing them: `sceneStrategies = listOf(DialogSceneStrategy(), listDetail)`, or with `then`.

## member calculateScene
Returns a scene for the given entries, or `null` to let the next strategy decide.
