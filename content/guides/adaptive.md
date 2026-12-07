---
title: Adaptive layouts
summary: Window size classes, switching between a navigation bar and a rail, and list-detail layouts.
order: 10
---

An adaptive app changes its layout with the window size: a bar at the bottom on a phone, a rail at the side on a tablet, two panes on a desktop. On desktop, the user can resize the window at any time, so this matters there too.

## Example

```kotlin
@Composable
fun App() {
    val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    if (sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)) {
        RailLayout()
    } else {
        BarLayout()
    }
}
```

## Setup

The adaptive APIs are in separate libraries. Add them in `build.gradle.kts`:

```kotlin
commonMain.dependencies {
    implementation("org.jetbrains.compose.material3.adaptive:adaptive:1.4.0-alpha01")            // size classes
    implementation("org.jetbrains.compose.material3.adaptive:adaptive-layout:1.4.0-alpha01")     // pane layouts
    implementation("org.jetbrains.compose.material3.adaptive:adaptive-navigation:1.4.0-alpha01") // navigators
}
```

Most of it is experimental. Add `@OptIn(ExperimentalMaterial3AdaptiveApi::class)` where you use it.

## Window size classes

Don't use exact pixel or dp widths in your layout code. Use a **window size class**: a small number of size groups that all apps share.

| Width class | Window width | Typical device |
| --- | --- | --- |
| Compact | under 600 dp | Phone held upright |
| Medium | 600 – 839 dp | Tablet held upright, foldable |
| Expanded | 840 – 1199 dp | Tablet held sideways, small desktop window |
| Large | 1200 – 1599 dp | Desktop |
| Extra-large | 1600 dp and more | Large desktop |

Heights have classes too: compact under 480 dp, medium up to 899 dp, expanded from 900 dp.

Get the current class with [[currentWindowAdaptiveInfoV2]]. It updates when the window changes size.

```kotlin
val sizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
```

Compare it with a breakpoint. "At least" means: this size or bigger.

```kotlin
sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)    // 600 dp or wider
sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND)  // 840 dp or wider
sizeClass.isHeightAtLeastBreakpoint(WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND)  // 480 dp or taller
```

Use `currentWindowAdaptiveInfoV2`, not `currentWindowAdaptiveInfo`. The old one has no large and extra-large classes, and is deprecated.

## Bar or rail

The most common change: a [[NavigationBar]] at the bottom on compact windows, a [[NavigationRail]] at the side on wider ones.

Read the size class once, at the top of your app, and pass it down. Then your layouts are easy to preview and test with any size.

::example adaptive.nav.compact

::example adaptive.nav.medium

The pictures make the size class by hand with `WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(widthDp, heightDp)`. That is also how you test a layout at a given size. Don't use the `WindowSizeClass(minWidthDp, minHeightDp)` constructor for this: it doesn't round to a breakpoint, so the pane layouts below treat 360 dp as a huge window.

There is also a ready-made `NavigationSuiteScaffold` that switches between bar, rail and drawer for you. It is in another library (`material3-adaptive-navigation-suite`), and not covered here yet.

## Pane layouts

On wide windows, show more than one thing at once. Two layouts do this for you:

- [[ListDetailPaneScaffold]]: a list, and the item the user picked. Like a mail app.
- [[SupportingPaneScaffold]]: main content, and related content at the side. Like a recipe with similar recipes.

::example adaptive.listdetail.expanded

On a phone, the same code shows one pane at a time:

::example adaptive.listdetail.compact

Both work with a **navigator**, a [[ThreePaneScaffoldNavigator]]. It reads the window size, keeps track of what is open and how to go back, and tells the scaffold which panes to show. You never write "if wide" yourself.

```kotlin
val navigator = rememberListDetailPaneScaffoldNavigator<Int>()
val scope = rememberCoroutineScope()

// When the user picks an item:
scope.launch { navigator.navigateTo(ListDetailPaneScaffoldRole.Detail, itemId) }

// The open item:
val openId = navigator.currentDestination?.contentKey
```

Each pane's content goes inside an [[AnimatedPane]], so it animates when panes appear and disappear.

If you use Navigation 3, you don't need a navigator: [[ListDetailSceneStrategy]] shows the list and detail entries of your back stack side by side. See the [Navigation guide](navigation.html#list-and-detail-side-by-side).

## Back

On a phone, the detail pane covers the list. The user needs a way back:

- A back button in the detail pane. Show it when `navigator.canNavigateBack()` is `true`, and call `navigator.navigateBack()`.
- The system back gesture on Android, and the Escape key or back button elsewhere.

For the system back, use `NavigationBackHandler` from `org.jetbrains.androidx.navigationevent:navigationevent-compose`:

```kotlin
NavigationBackHandler(
    state = rememberNavigationEventState(NavigationEventInfo.None),
    isBackEnabled = navigator.canNavigateBack(),
    onBackCompleted = { scope.launch { navigator.navigateBack() } },
)
```

The older `BackHandler` from `androidx.compose.ui.backhandler` still works, but is deprecated.

## Foldables

[[WindowAdaptiveInfo]] also has a `windowPosture`: whether a foldable is half open like a laptop (`isTabletop`), and where its hinge is. The pane layouts already keep panes off the hinge. You only need it for your own layouts.

## Summary

| You want | Write |
| --- | --- |
| The size class | `currentWindowAdaptiveInfoV2().windowSizeClass` |
| Check "tablet or bigger" | `sizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)` |
| Bar or rail | `if (...) NavigationRail { } else NavigationBar { }` |
| List and detail | `ListDetailPaneScaffold` + `rememberListDetailPaneScaffoldNavigator()` |
| Content with a side pane | `SupportingPaneScaffold` + `rememberSupportingPaneScaffoldNavigator()` |
| A size class for a test or preview | `WindowSizeClass.BREAKPOINTS_V2.computeWindowSizeClass(360, 640)` |
