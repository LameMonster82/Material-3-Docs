---
title: Button group
api: ButtonGroup
category: Actions
thumb: buttongroup.connected
summary: An Expressive row of buttons that react to each other when pressed.
---

A button group is a row of related buttons. There are two kinds:

- **Standard**: separate buttons. When one is pressed, it grows and its neighbors shrink a little. Use `ButtonGroup`.
- **Connected**: joined buttons where one option is picked, like a segmented button. Use a `Row` of [[ToggleButton]]s with connected shapes.

::example buttongroup.connected

For a connected group, give each button the shape for its position from [[ButtonGroupDefaults]]: `connectedLeadingButtonShapes()` for the first, `connectedMiddleButtonShapes()` for the middle ones, and `connectedTrailingButtonShapes()` for the last. Use `ButtonGroupDefaults.ConnectedSpaceBetween` as the gap.

`ButtonGroup` takes items, not composables. Add them with `clickableItem` and `toggleableItem`. Items that don't fit move into an overflow menu.

::example buttongroup.standard

## param content
The items. Add them with `clickableItem(onClick, label)`, `toggleableItem(checked, label, onCheckedChange)`, or `customItem` for anything else.

## param overflowIndicator
The button that opens the menu of items that don't fit. Use `ButtonGroupDefaults.OverflowIndicator(menuState)`.

## param modifier
Changes size, padding, or position. The width decides how many items fit.

## param expandedRatio
How much a pressed button grows, as a part of its width. Default: 0.15 (15 %).

## param horizontalArrangement
Space between the buttons.

## param verticalAlignment
How buttons of different heights line up.
