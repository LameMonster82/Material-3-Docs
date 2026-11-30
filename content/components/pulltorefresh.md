---
title: Pull to refresh
api: PullToRefreshBox
category: Communication
thumb: pulltorefresh.refreshing
summary: Reloads content when the user pulls down at the top of a list.
---

Pull to refresh lets the user reload a list by pulling it down from the top. An indicator shows while it loads.

Wrap a scrollable list in a `PullToRefreshBox`. Keep a `Boolean` for "loading" yourself:

1. In `onRefresh`, set it to `true` and start loading.
2. When loading is done, set it back to `false`.

::example pulltorefresh.refreshing

## Longer Example

Pull down to load new messages. While loading, `isRefreshing` is `true` and the indicator spins.

- `onRefresh` starts the loading in a coroutine and sets `refreshing` back to `false` when it is done.
- The new message is added at the top; `Modifier.animateItem()` moves the others down smoothly.
- The `LazyColumn` fills the box. A list shorter than the box still has to be the full height, or the pull gesture can't start.

::example lists.longer.refresh

## param isRefreshing
Whether content is loading. The indicator shows while this is `true`. Pass your state here.

## param onRefresh
Called when the user pulls far enough and lets go. Start loading here.

## param content
The list. It must be scrollable, like a `LazyColumn`.

## param state
The pull distance. Create it with `rememberPullToRefreshState()`. Needed only for a custom indicator.

## param indicator
The spinner shown while pulling and loading. Default: `PullToRefreshDefaults.Indicator`.
For an Expressive look, use `PullToRefreshDefaults.LoadingIndicator`.

## param contentAlignment
How the content lines up inside the box.

## param enabled
Set to `false` to turn off pulling.

## param threshold
How far the user must pull before letting go starts a refresh.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).
