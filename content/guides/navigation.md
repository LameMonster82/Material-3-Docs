---
title: Navigation
summary: Move between screens with Navigation 3: a back stack you own, keys, NavDisplay, dialogs, list-detail, tabs and results.
order: 4
---

Navigation 3 is the navigation library for Compose. It has one big idea: **the back stack is a plain list that you own.** Each item is a **key** that names a screen. To navigate, you change the list; [[NavDisplay]] shows the screen of the last key.

## Example

```kotlin
data object NoteList
data class NoteDetail(val id: Int)

@Composable
fun NotesApp() {
    val backStack = remember { mutableStateListOf<Any>(NoteList) }

    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<NoteList> { NoteListScreen(onOpen = { id -> backStack.add(NoteDetail(id)) }) }
            entry<NoteDetail> { key -> NoteDetailScreen(key.id) }
        },
    )
}
```

::example nav3.start

::example nav3.detail

## Setup

```kotlin
commonMain.dependencies {
    implementation("org.jetbrains.androidx.navigation3:navigation3-ui:1.2.0")
    // Only for list-detail and supporting pane scenes:
    implementation("org.jetbrains.compose.material3.adaptive:adaptive-navigation3:1.4.0-alpha01")
}
```

Navigation 3 works in Compose Multiplatform since 1.10, on Android, iOS, desktop and web.

## Keys

A key names a screen and carries its arguments:

- A `data object` for a screen without arguments: `data object Settings`.
- A `data class` for a screen with arguments: `data class NoteDetail(val id: Int)`.

Keys are normal Kotlin classes, so arguments are type-checked. There are no route strings to build or parse.

Keep keys small: pass an ID, not the whole note. The screen loads the rest.

## Showing screens: entryProvider

[[NavDisplay]] needs to know which screen belongs to which key. [[entryProvider]] builds that with one `entry` per key class:

```kotlin
entryProvider {
    entry<NoteList> { NoteListScreen(...) }
    entry<NoteDetail> { key -> NoteDetailScreen(key.id) }
}
```

The lambda gets the key, so the screen reads its arguments from it. Each `entry` makes a [[NavEntry]].

## Moving around

Every navigation is a list change:

| You want | Write |
| --- | --- |
| Open a screen | `backStack.add(NoteDetail(4))` |
| Go back | `backStack.removeLastOrNull()` |
| Replace the current screen | `backStack[backStack.lastIndex] = Login` |
| Back to the start | `backStack.removeRange(1, backStack.size)` |
| Start over, like after logging out | `backStack.clear(); backStack.add(Login)` |

Pass **callbacks** into your screens, like `onOpen: (Int) -> Unit`, and change the back stack in the `entry`. Then screens don't depend on the navigation code, and are easy to preview.

## Back

`onBack` is called for the back gesture on Android, the back button, and Escape on desktop. Usually it removes the last key. When the back stack has one key left, `NavDisplay` lets the system handle back, so the app closes as usual on Android.

On Android, `NavDisplay` also animates the predictive back gesture: the user sees the screen below while dragging.

## Saving the back stack

A back stack in `remember` is lost when the app is recreated: on Android when the screen rotates, or when the system stops the app in the background. [[rememberNavBackStack]] saves it. Its keys must be `@Serializable` and implement [[NavKey]]:

```kotlin
@Serializable data object NoteList : NavKey
@Serializable data class NoteDetail(val id: Int) : NavKey
```

Outside Android, it must also know all key classes. List them once in a configuration:

```kotlin
val navConfig = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(NoteList::class, NoteList.serializer())
            subclass(NoteDetail::class, NoteDetail.serializer())
        }
    }
}

val backStack = rememberNavBackStack(navConfig, NoteList)
```

Add the `kotlin("plugin.serialization")` Gradle plugin for `@Serializable`. When you add a screen, add its key to the list, or saving fails at runtime.

## Dialogs

A dialog can be a key on the back stack too. Pass a [[DialogSceneStrategy]] and mark the entry:

```kotlin
NavDisplay(
    backStack = backStack,
    sceneStrategies = listOf(DialogSceneStrategy()),
    entryProvider = entryProvider {
        entry<ConfirmDelete>(metadata = DialogSceneStrategy.dialog()) { key -> ConfirmDeleteContent(key.id) }
    },
)
```

::example nav3.dialog

The screen below stays visible behind the dim layer. Back closes the dialog. See [[SceneStrategy]] for how strategies decide what to show.

## List and detail side by side

On wide windows, show the list and the open item together. [[ListDetailSceneStrategy]] reads `listPane()` and `detailPane()` metadata from the entries:

::example nav3.listdetail.wide

The back stack is the same as on a phone; only the layout changes. See [[rememberListDetailSceneStrategy]] and the [Adaptive layouts guide](adaptive.html).

## Tabs: one back stack per tab

For a bottom bar or rail, keep one back stack per tab and show the selected one. Each tab keeps its place while the user is in another tab. The Longer Example on the [[NavDisplay]] page shows the full code:

::example nav3.tabs

## Animations

The default animation depends on the platform: none on desktop and web, an iOS-style slide on iOS, and the system style on Android. Set your own for all screens with `transitionSpec` (going forward) and `popTransitionSpec` (going back):

```kotlin
NavDisplay(
    backStack = backStack,
    transitionSpec = { slideInHorizontally { it } togetherWith slideOutHorizontally { -it } },
    popTransitionSpec = { slideInHorizontally { -it } togetherWith slideOutHorizontally { it } },
    entryProvider = entryProvider {
        // One screen with its own animation:
        entry<Settings>(metadata = NavDisplay.transitionSpec { fadeIn() togetherWith fadeOut() }) { ... }
    },
)
```

See the [Animation guide](animation.html) for `fadeIn`, `slideIn` and the rest.

## Passing a result back

To get an answer from a screen, like a picked color, use a [[ResultEventBus]]: the picker calls `sendResult`, and the screen below receives it in `ResultEffect`. It needs `rememberResultEventBusNavEntryDecorator()` in `entryDecorators`.

## Screen state

`rememberSaveable` inside a screen is kept while its key is on the back stack, even when another screen covers it. It is dropped when the key is removed. This comes from the default entry decorator, `rememberSaveableStateHolderNavEntryDecorator()`. Keep it in the list when you pass your own `entryDecorators`.

For a ViewModel per screen, add [[rememberViewModelStoreNavEntryDecorator]] from `lifecycle-viewmodel-navigation3`. See the [ViewModel guide](viewmodel.html#where-a-viewmodel-lives).

## Deep links

Version 1.2 adds types to turn a link, like `notes://note/4`, into a back stack: [[DeepLinkMatcher]], [[DeepLinkRequest]] and [[DeepLinkUri]]. They are new, and the official docs below cover them in more detail.

## Read more

- [Navigation 3](https://developer.android.com/guide/navigation/navigation-3) and [Understand and implement the basics](https://developer.android.com/guide/navigation/navigation-3/basics) (Android Developers)
- [Navigation 3 in Compose Multiplatform](https://kotlinlang.org/docs/multiplatform/compose-navigation-3.html) (JetBrains): setup for all platforms, and a link to the recipes sample

## Summary

| You want | Write |
| --- | --- |
| A back stack | `remember { mutableStateListOf<Any>(Start) }` |
| A saved back stack | `rememberNavBackStack(config, Start)` with `@Serializable` keys |
| Show it | `NavDisplay(backStack, onBack = { ... }, entryProvider = entryProvider { entry<Key> { } })` |
| Open a screen | `backStack.add(Key(...))` |
| Go back | `backStack.removeLastOrNull()` |
| A dialog destination | `DialogSceneStrategy()` + `metadata = DialogSceneStrategy.dialog()` |
| List and detail side by side | `rememberListDetailSceneStrategy()` + `listPane()` / `detailPane()` |
| A result from a screen | `ResultEffect<T> { }` + `sendResult(...)` |
