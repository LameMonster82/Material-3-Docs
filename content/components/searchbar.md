---
title: Search bar
api: SearchBar
variants: [DockedSearchBar, AppBarWithSearch, ExpandedFullScreenSearchBar, ExpandedFullScreenContainedSearchBar, ExpandedDockedSearchBar, ExpandedDockedSearchBarWithGap]
familyTitle: Search bar types
category: Text input
thumb: searchbar.basic
summary: A search field that opens a view with suggestions and results.
form1: State | The newer form. Takes a `SearchBarState`. Pair it with an expanded search bar.
form2: Expanded flag | The older form. Takes `expanded` and shows results inside itself.
---

A search bar is a field for searching. When the user taps it, it opens a view for suggestions and results.

In the newer form, the work is split in two:

1. A collapsed `SearchBar` (or `AppBarWithSearch` at the top of a screen) shows the field.
2. An expanded bar shows results: `ExpandedFullScreenSearchBar` on phones, `ExpandedDockedSearchBar` on wider screens. Pass it the same state and field.

Both get a `SearchBarState` from `rememberSearchBarState()`. The text lives in a `TextFieldState`.

::example searchbar.basic

Make the field with `SearchBarDefaults.InputField`. Pass it the text state, the search bar state, and `onSearch`, which runs when the user presses the search key.

## param state
Whether the bar is collapsed or expanded. Create it with `rememberSearchBarState()`. Share it between the collapsed and the expanded bar.

## param inputField
The text field. Use `SearchBarDefaults.InputField(...)`.

## param expanded
Whether the older search bar is open. Pass your state here.

## param onExpandedChange
Called when the older search bar opens or closes. Update your state here.

## param content
Suggestions or results, shown while the bar is expanded. Placed in a `Column`.

## param navigationIcon
A button before the field in `AppBarWithSearch`, like back or menu.

## param actions
Buttons after the field in `AppBarWithSearch`.

## param scrollBehavior
Hides `AppBarWithSearch` while the user scrolls.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param shape
Sets the outline. Default: fully round.

## param collapsedShape
The outline of the field before the full-screen bar opens.

## param dropdownShape
The outline of the results panel under a docked bar with a gap.

## param dropdownGapSize
The gap between the field and the results panel.

## param dropdownScrimColor
The color of the dim layer behind the results panel.

## param colors
Sets the container and field colors. Make one with [[SearchBarDefaults.colors]].

## param tonalElevation
Tints the background a little toward the primary color.

## param shadowElevation
The size of the shadow under the bar.

## param contentPadding
Space between the edge of the app bar and its content.

## param windowInsets
Space kept free for system bars. The default is usually right.

## param properties
Window options for the expanded bar, like whether back closes it.

## variant DockedSearchBar
A search bar whose results open as a drop-down under the field, not over the whole screen. This is the older API: you keep the `query` and `expanded` state yourself.

::example searchbar.docked

## variant AppBarWithSearch
A top app bar with a search field in the middle and room for icons on both sides.

::example searchbar.appbar

## variant ExpandedFullScreenSearchBar
What a `SearchBar` turns into when the user taps it: a full screen with the field and your results. Pass it the same `state` and field as the `SearchBar`.

::example searchbar.expanded.fullscreen

## variant ExpandedFullScreenContainedSearchBar
Like `ExpandedFullScreenSearchBar`, but the field keeps its pill shape and the results sit in a box under it.

::example searchbar.expanded.contained

## variant ExpandedDockedSearchBar
The results open as a drop-down that is joined to the field.

::example searchbar.expanded.docked

## variant ExpandedDockedSearchBarWithGap
The results open as a separate drop-down, with a small gap under the field.

::example searchbar.expanded.gap
