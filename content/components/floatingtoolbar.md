---
title: Floating toolbar
api: HorizontalFloatingToolbar
variants: [VerticalFloatingToolbar]
familyTitle: Floating toolbar types
category: Actions
thumb: toolbar.fab
summary: An Expressive toolbar that floats over the content, with an optional FAB.
form1: Basic | Actions only.
form2: With FAB | Actions plus a floating action button next to them.
---

A floating toolbar holds actions for the current screen. It floats above the content, so it can show and hide while the user scrolls.

::example toolbar.basic

With a FAB, the toolbar collapses into the FAB while the user scrolls, and opens again when they scroll back.

::example toolbar.fab

Place it with `Modifier.align(...)` in a `Box`, or in the `floatingActionButton` slot of a [[Scaffold]].

## param expanded
Whether the toolbar is open. With a FAB, a closed toolbar shows only the FAB.

## param content
The actions. Usually `IconButton`s.

## param floatingActionButton
The FAB next to the toolbar. Use `FloatingToolbarDefaults.StandardFloatingActionButton` or `VibrantFloatingActionButton`.

## param floatingActionButtonPosition
Which side the FAB sits on.

## param leadingContent
Items at the start, shown only while the toolbar is open.

## param trailingContent
Items at the end, shown only while the toolbar is open.

## param scrollBehavior
Hides or collapses the toolbar while the user scrolls. Get one from `FloatingToolbarDefaults.exitAlwaysScrollBehavior(...)`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param colors
Sets toolbar and FAB colors. Use [[FloatingToolbarDefaults.standardFloatingToolbarColors]] or [[FloatingToolbarDefaults.vibrantFloatingToolbarColors]] for a stronger color. "Vibrant" means the Expressive style; see [Vibrant means Expressive](../guides/reading.html#vibrant-means-expressive).

## param contentPadding
Space between the edge of the toolbar and its content.

## param shape
Sets the outline. Default: fully round.

## param animationSpec
How the toolbar animates when it opens and closes.

## param expandedShadowElevation
The shadow while the toolbar is open.

## param collapsedShadowElevation
The shadow while the toolbar is closed.

## variant VerticalFloatingToolbar
The same toolbar, with items top to bottom. Use it at the side of the screen.

::example toolbar.vertical
