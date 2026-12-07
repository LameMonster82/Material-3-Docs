---
title: Lifecycle effects
api: LifecycleResumeEffect
variants: [LifecycleStartEffect, LifecycleEventEffect]
familyTitle: Lifecycle effects
section: foundation
category: State
summary: Run code when the screen becomes visible or active, and clean up when it stops. Lifecycle library.
also: [LocalLifecycleOwner, dropUnlessResumed]
form1: One key | Restarts when `key1` changes.
form2: Two keys | Restarts when `key1` or `key2` changes.
form3: Three keys | Restarts when any of the three keys changes.
form4: Any number of keys | Restarts when any key changes.
---

A screen has a **lifecycle**: it is created, started (visible), resumed (in front and active), paused, and stopped. These effects run code at those moments, like `LaunchedEffect` runs code when a composable appears.

```kotlin
LifecycleResumeEffect(Unit) {
    camera.start()             // when the screen is resumed
    onPauseOrDispose {
        camera.stop()          // when it is paused, or leaves the composition
    }
}
```

- `LifecycleResumeEffect`: on resume, and `onPauseOrDispose` on pause. For things that must stop as soon as the screen is not in front: a camera, a sensor, a video.
- [[LifecycleStartEffect]]: on start, and `onStopOrDispose` on stop. For things to do while the screen is visible at all: refreshing data, listening for updates.
- [[LifecycleEventEffect]]: one event only, like `Lifecycle.Event.ON_RESUME`. No cleanup.

On Android the lifecycle follows the Activity. On desktop it follows the window. With Navigation 3, a screen under another one in the back stack is stopped.

For data from a ViewModel, `collectAsStateWithLifecycle()` already pauses collecting in the background; you don't need an effect for that. See [[viewModel]].

Library: `org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose`.

## param key1
Restarts the effect when this value changes: the clean-up runs, then the effect again. Use `Unit` to run it once per resume.

## param key2
A second value that restarts the effect.

## param key3
A third value that restarts the effect.

## param keys
Any number of values that restart the effect.

## param lifecycleOwner
Whose lifecycle to follow. Default: the current screen, from `LocalLifecycleOwner`.

## param effects
The code to run. It must end with `onPauseOrDispose { }` or `onStopOrDispose { }`, the clean-up.

## param event
The one lifecycle event to react to, like `Lifecycle.Event.ON_START`.

## param onEvent
Called each time the event happens.

## variant LifecycleStartEffect
Runs when the screen is started (visible), with `onStopOrDispose { }` for clean-up when it is stopped.

## variant LifecycleEventEffect
Calls `onEvent` each time one lifecycle event happens. No clean-up.
