---
api: SearchBarScrollState
summary: How far a search bar has scrolled away. Used by the bar's scroll behavior, and saved when the app is recreated.
get: Use [[rememberSearchBarScrollState]], and pass it to `SearchBarDefaults.enterAlwaysSearchBarScrollBehavior(scrollState = ...)`.
---

A search bar at the top of a screen can hide while the user scrolls down, and come back when they scroll up. The scroll behavior does that; a `SearchBarScrollState` holds how far it is hidden.

```kotlin
val scrollBehavior = SearchBarDefaults.enterAlwaysSearchBarScrollBehavior(
    scrollState = rememberSearchBarScrollState(),
)
Scaffold(
    modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
    topBar = { AppBarWithSearch(state = searchState, inputField = { ... }, scrollBehavior = scrollBehavior) },
) { padding -> LazyColumn(contentPadding = padding) { ... } }
```

You usually don't read it yourself. Create it with `rememberSearchBarScrollState()` so the position is saved when the screen rotates. The default `scrollState` of the scroll behavior already does that, so pass your own only to read or set it.

New in material3 1.13. Before, the offsets were part of `SearchBarScrollBehavior`.

## member scrollOffset
How far the bar is pushed up, in pixels. 0 is fully shown.

## member scrollOffsetLimit
The most the bar can be pushed up: its height, as a negative number.

## member contentOffset
How far the content under the bar has scrolled.
