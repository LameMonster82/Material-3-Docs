---
title: NavDisplay
api: NavDisplay
parts: [entryProvider, rememberNavBackStack]
familyTitle: Navigation 3 parts
section: foundation
category: Navigation
summary: Shows the screen on top of your back stack, and animates between screens. Navigation 3.
also: [NavKey, NavEntry, NavBackStack, SceneStrategy, Scene, SinglePaneSceneStrategy, rememberSaveableStateHolderNavEntryDecorator, NavEntryDecorator]
form1: With a back stack | The usual form: a list of keys, and how to turn each key into a screen.
form2: With entries | You turn the keys into entries yourself, with `rememberDecoratedNavEntries`.
form3: With a scene state | Full control. You compute the scene and the back gesture state yourself.
---

`NavDisplay` is the center of **Navigation 3**. You keep a **back stack**: a list of keys, one per screen. `NavDisplay` shows the screen of the last key, and animates when the list changes.

```kotlin
val backStack = remember { mutableStateListOf<Any>(NoteList) }

NavDisplay(
    backStack = backStack,
    onBack = { backStack.removeLastOrNull() },
    entryProvider = entryProvider {
        entry<NoteList> { NoteListScreen(onOpen = { id -> backStack.add(NoteDetail(id)) }) }
        entry<NoteDetail> { key -> NoteDetailScreen(key.id) }
    },
)
```

- **Go forward:** add a key. `backStack.add(NoteDetail(1))`.
- **Go back:** remove the last key. `backStack.removeLastOrNull()`. The system back gesture calls `onBack`.
- **Anything else** is a list change too: replace the top, clear back to the start, reorder.

::example nav3.start

::example nav3.detail

The screens themselves know nothing about navigation. They take callbacks like `onOpen`, and the code around `NavDisplay` changes the back stack.

Navigation 3 is in separate libraries: `org.jetbrains.androidx.navigation3:navigation3-ui` (with the runtime). See the [Navigation guide](../guides/navigation.html) for keys, saving the back stack, dialogs, list-detail layouts, tabs and results.

## Longer Example

An app with a bottom bar and **one back stack per tab**. Each tab keeps its place when the user switches tabs. Tapping the current tab again goes back to its first screen. Back on a tab's first screen goes to the first tab.

There is one `NavDisplay`; it shows the back stack of the selected tab.

::example nav3.tabs

## param backStack
Your list of keys. The last one is shown. Use a list Compose can watch, like `mutableStateListOf<Any>(...)` or [[rememberNavBackStack]], so a change shows on screen.

## param entries
The entries to show, already made from keys. For the form without a back stack.

## param sceneState
The scene to show, computed by `rememberSceneState(...)`. For full control.

## param navigationEventState
The state of the back gesture, from `rememberNavigationEventState(sceneState)`. For full control.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param contentAlignment
Where screens smaller than the display go. Default: top start.

## param onBack
Called when the user goes back: the back gesture, the back button, or Escape. The default removes the last key, if `backStack` is a `MutableList`.

## param entryDecorators
Adds things around every screen. The default keeps each screen's `rememberSaveable` state while it is on the back stack. Add `rememberResultEventBusNavEntryDecorator()` to pass results back. Keep the default in the list when you add your own.

## param sceneStrategies
Decides how entries are arranged: one screen at a time, a dialog over a screen, or panes side by side. The first strategy that wants the top entries wins; if none does, the top entry fills the display. See [[SceneStrategy]].

## param sceneDecoratorStrategies
Adds things around whole scenes, like a shared top bar. Rarely needed.

## param sharedTransitionScope
Lets elements fly from one screen to the next. Pass the scope of a `SharedTransitionLayout`.

## param sizeTransform
How the size animates when the new screen has a different size.

## param transitionSpec
The animation when a key is added. The default depends on the platform: none on desktop and web, a slide on iOS. A screen can set its own with `metadata = NavDisplay.transitionSpec { ... }`.

## param popTransitionSpec
The animation when a key is removed.

## param predictivePopTransitionSpec
The animation while the user drags the predictive back gesture on Android.

## param entryProvider
Turns a key into a screen. Build it with [[entryProvider]]: one `entry<Key> { }` per key class.

## param fallback
Called for a key that has no `entry`. The default throws an error, so a missing screen is found early.

## param builder
The `entry<Key> { key -> ... }` calls, one per key class. Optional `metadata` per entry, like `DialogSceneStrategy.dialog()`.

## param configuration
Lists every key class, so the back stack can be saved. Required outside Android. See the [Navigation guide](../guides/navigation.html#saving-the-back-stack).

## param elements
The first keys on the back stack, like the start screen.

## variant entryProvider
Builds the function that turns keys into screens. Inside, call `entry<Key> { key -> Screen(...) }` once per key class. The key object is passed in, so a screen gets its arguments from it.

```kotlin
entryProvider {
    entry<NoteList> { NoteListScreen(...) }
    entry<NoteDetail> { key -> NoteDetailScreen(key.id) }
    entry<ConfirmDelete>(metadata = DialogSceneStrategy.dialog()) { key -> ConfirmDialog(key.id) }
}
```

## variant rememberNavBackStack
A back stack that is saved: it survives rotation and the app being stopped in the background. Keys must be `@Serializable` and implement [[NavKey]]. Outside Android you must pass a `configuration` that lists all key classes. See the [Navigation guide](../guides/navigation.html#saving-the-back-stack).
