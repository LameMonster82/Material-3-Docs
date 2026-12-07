---
title: Pager
api: HorizontalPager
variants: [VerticalPager]
familyTitle: Pager types
section: foundation
category: Lists and grids
summary: Pages the user swipes through one at a time.
also: [rememberPagerState, PagerState]
---

A `HorizontalPager` shows one page at a time; the user swipes left and right to change pages. Use it for onboarding screens, a photo viewer, or content under [[PrimaryTabRow|tabs]].

```kotlin
val pagerState = rememberPagerState(pageCount = { 3 })
HorizontalPager(state = pagerState) { page ->
    Text("Page ${page + 1}")
}
```

Like a lazy list, it only creates the pages near the current one.

Read the current page with `pagerState.currentPage`. Change it from code with `pagerState.animateScrollToPage(2)`, a `suspend` function. To link it with tabs, select the tab of `pagerState.currentPage`, and scroll the pager in the tab's `onClick`.

To show a part of the next page, set `contentPadding = PaddingValues(horizontal = 32.dp)` or a smaller `pageSize`.

## param state
The current page and the number of pages. Create it with [[rememberPagerState]].

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param contentPadding
Space around the pages. Lets the neighbor pages peek in at the sides.

## param pageSize
How big each page is. `PageSize.Fill` (default) fills the pager; `PageSize.Fixed(200.dp)` shows several pages at once.

## param beyondViewportPageCount
How many pages outside the screen are created in advance. More makes swiping smoother but uses more memory.

## param pageSpacing
The space between pages.

## param verticalAlignment
How pages lower than the pager line up.

## param horizontalAlignment
How pages narrower than the pager line up.

## param flingBehavior
How the pager snaps to a page after a swipe.

## param userScrollEnabled
Set to `false` to stop swiping. Change pages from code instead.

## param reverseLayout
Set to `true` to go the other way.

## param key
A stable key per page, so pages keep their state when the list of pages changes.

## param pageNestedScrollConnection
How scrolling inside a page works together with the pager. Rarely changed.

## param snapPosition
Where a page snaps to: start, center or end.

## param overscrollEffect
What shows when the user swipes past the last page. Pass `null` for none.

## param pageContent
What each page shows. Gets the page number, starting at 0.

## param bringIntoViewSpec
How the pager scrolls when something inside a page asks to be shown, like a focused text field.

## variant VerticalPager
The same, swiping up and down. Like short-video apps.
