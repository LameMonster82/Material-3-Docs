---
title: Lazy lists
api: LazyColumn
variants: [LazyRow]
familyTitle: List types
section: foundation
category: Lists and grids
summary: A scrolling list that only creates the items on screen.
also: [rememberLazyListState, LazyListState]
---

A `LazyColumn` is a vertical list that scrolls. It is **lazy**: it only creates the items you can see, and a few more. A list with 10 000 items is as fast as one with 10.

Unlike a [[Column]], you don't call composables directly inside. You describe the items with `item { }` and `items(list) { }`:

```kotlin
LazyColumn(
    contentPadding = PaddingValues(16.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp),
) {
    item { Text("Messages", style = MaterialTheme.typography.titleLarge) }
    items(messages, key = { it.id }) { message ->
        ListItem { Text(message.subject) }
    }
}
```

The content lambda runs in a [[LazyListScope]]:

- `item { }`: one item, like a header.
- `items(list) { element -> }`: one item per element of a list.
- `items(count) { index -> }`: a number of items.
- `itemsIndexed(list) { index, element -> }`: with the position.
- `stickyHeader { }`: a header that stays at the top while its section scrolls.

Give items a `key`, like an ID. Then the list keeps each item's state and scroll position right when items are added, removed or moved.

To scroll from code or read the scroll position, pass a `state` from `rememberLazyListState()`. Its `animateScrollToItem(index)` is a `suspend` function.

Don't put a `LazyColumn` inside a `Column` with `verticalScroll`: both want to scroll, and it crashes. Put all content in the one `LazyColumn` instead.

## Longer Example

A contact list grouped by first letter. It uses most of what lazy lists offer:

- `stickyHeader` for the letters, so the current letter stays at the top.
- `items(..., key = { it.id })` so each row keeps its state when the list changes.
- `Modifier.animateItem()` so rows slide into place when items are added or removed.
- A `LazyListState`, to scroll back to the top from a button.
- `derivedStateOf`, so the button only recomposes when it should appear or disappear, not on every scrolled pixel. See the [State guide](../guides/state.html#derived-state).

::example lists.longer.lazycolumn

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param state
Reads and controls the scroll position. Create it with [[rememberLazyListState]].

## param contentPadding
Space around all items, inside the scroll area. Items scroll through it, so the first and last items are not cut off. Better than `Modifier.padding` for lists.

## param reverseLayout
Set to `true` to start at the bottom, like a chat. Items are still given in order; the first one is at the bottom.

## param verticalArrangement
The space between items: `Arrangement.spacedBy(8.dp)`.

## param horizontalArrangement
The space between items: `Arrangement.spacedBy(8.dp)`.

## param horizontalAlignment
How items narrower than the list line up: start, center or end.

## param verticalAlignment
How items lower than the row line up: top, center or bottom.

## param flingBehavior
How the list slows down after a swipe. To snap to items, use `rememberSnapFlingBehavior(state)`.

## param userScrollEnabled
Set to `false` to stop the user from scrolling. You can still scroll from code.

## param overscrollEffect
What shows when the user scrolls past the end, like a stretch. Pass `null` for none.

## param content
The items: calls to `item`, `items` and `stickyHeader`.

## param cacheWindow
How far ahead and behind the visible area items are prepared and kept. By default nothing is cached while the list is not scrolling. Increase it if fast scrolling stutters.

## variant LazyRow
The same, horizontal. Use it for a scrolling row of cards or images.

```kotlin
LazyRow(
    contentPadding = PaddingValues(horizontal = 16.dp),
    horizontalArrangement = Arrangement.spacedBy(8.dp),
) {
    items(photos) { photo -> PhotoCard(photo) }
}
```
