---
title: Bottom sheet
api: ModalBottomSheet
variants: [BottomSheetScaffold, BottomSheet]
familyTitle: Bottom sheet types
category: Containment
thumb: sheet.modal
summary: A panel that slides up from the bottom of the screen.
---

A bottom sheet slides up from the bottom and shows extra content or actions.

- `ModalBottomSheet` covers the screen with a dim layer. The user must close it to go on. Use it for a list of actions, like "Share with".
- `BottomSheetScaffold` keeps a sheet at the bottom of a screen, partly visible. The user can drag it up. Use it for content that belongs with the screen, like a map's list of places.

::example sheet.modal

`BottomSheet` is the sheet on its own, without a scaffold or dim layer, for your own layouts.

A modal sheet is shown while it is in the composition. Keep a `Boolean` state and wrap it in `if (showSheet) { ... }`.
To close it with an animation, call `sheetState.hide()` from a coroutine, then set your state to `false`.

## param onDismissRequest
Called when the user swipes the sheet down, taps outside, or presses back. Set your state to `false` here.

## param content
What the sheet shows. Items are placed in a `Column`.

## param sheetContent
What the sheet of a `BottomSheetScaffold` shows.

## param sheetState
Controls and reads the position of the sheet: hidden, partly open or fully open.
Create it with `rememberBottomSheetState(...)`.

## param scaffoldState
Holds the sheet state and the snackbar state of a `BottomSheetScaffold`. Create it with `rememberBottomSheetScaffoldState()`.

## param sheetPeekHeight
How much of the sheet shows when it is down.

## param sheetMaxWidth
The widest the sheet can be. On wide screens it is centered.

## param sheetGesturesEnabled
Set to `false` to stop the user from dragging the sheet.

## param sheetSwipeEnabled
Set to `false` to stop the user from dragging the sheet.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param shape
Sets the outline. Default: rounded top corners.

## param sheetShape
Sets the outline of the sheet.

## param containerColor
The background color.

## param sheetContainerColor
The background color of the sheet.

## param contentColor
The default color for text and icons inside.

## param sheetContentColor
The default color for text and icons in the sheet.

## param tonalElevation
Tints the background a little toward the primary color.

## param sheetTonalElevation
Tints the sheet a little toward the primary color.

## param sheetShadowElevation
The size of the shadow above the sheet.

## param scrimColor
The color of the dim layer behind a modal sheet.

## param dragHandle
The small bar at the top that shows the sheet can be dragged. Pass `null` to hide it.

## param sheetDragHandle
The small bar at the top of the sheet. Pass `null` to hide it.

## param contentWindowInsets
Space kept free for system bars inside the sheet.

## param properties
Window options for the modal sheet, like whether back closes it.

## param topBar
A bar at the top of a `BottomSheetScaffold`, like in a [[Scaffold]].

## param snackbarHost
Where snackbars appear in a `BottomSheetScaffold`.

## param state
The position of a `BottomSheet`. Create it with `rememberBottomSheetState(...)`.

## param maxWidth
The widest the sheet can be.

## param gesturesEnabled
Set to `false` to stop the user from dragging the sheet.

## param backHandlerEnabled
Set to `false` so back does not close the sheet.

## param shadowElevation
The size of the shadow above the sheet.

## variant BottomSheetScaffold
A screen layout with a sheet that is always there. Part of it shows at the bottom; the user drags it up.

::example sheet.scaffold

## variant BottomSheet
Only the sheet: no dim layer, no window, no scaffold. Place it yourself in your layout.

::example sheet.standalone
