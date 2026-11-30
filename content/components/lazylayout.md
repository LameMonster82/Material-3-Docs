---
title: LazyLayout
api: LazyLayout
section: foundation
category: Advanced
summary: The base for writing your own lazy layout, like a custom lazy grid or a circle of items.
---

`LazyLayout` is what [[LazyColumn]], [[LazyVerticalGrid]] and [[HorizontalPager]] are built on. It creates only the items that are needed, and you decide where each one goes.

You need it only for a scrolling arrangement that none of the lazy lists, grids and pagers can do, like a calendar with items positioned by time, or items on a circle. You handle scrolling yourself.

The parts:

- An **item provider** knows how many items there are and how to create each one.
- A **measure policy** decides which items are visible, measures them, and places them.
- Optional **prefetch** creates items just before they scroll into view.

The API is low level and may still change.

## Read more

- [LazyLayout reference](https://developer.android.com/reference/kotlin/androidx/compose/foundation/lazy/layout/LazyLayout.composable) (Android Developers)
- [Custom LazyLayout with Jetpack Compose](https://medium.com/ackee/custom-lazylayout-with-jetpack-compose-83a33f765eb) (Ackee blog): a full example, including scrolling
- [Lists and grids](https://developer.android.com/develop/ui/compose/lists) (Android Developers): check whether a built-in lazy layout does the job first

## param itemProvider
Returns the provider of the items: the count, and the content of each item by index.

## param modifier
Changes size, padding, or position. Add scrolling here, for example with `Modifier.scrollable`.

## param prefetchState
Lets you create items in advance, before they become visible.

## param measurePolicy
Decides which items to measure and where to place them. Gets the constraints; measure an item with `compose(index)` and `measure`.
