---
title: Wide navigation rail
api: WideNavigationRail
variants: [ModalWideNavigationRail]
parts: [WideNavigationRailItem]
familyTitle: Types and parts
category: Navigation
thumb: widerail.expanded
summary: The Expressive navigation rail. Expands into a wider panel with labels.
---

The wide navigation rail is the Expressive version of the [[NavigationRail]]. It can collapse to a narrow rail, or expand to a wider panel with labels next to icons, like a drawer.

The rail's state decides if it is expanded. Create it with `rememberWideNavigationRailState()`, and call `expand()`, `collapse()` or `toggle()` on it from a coroutine, for example from a menu button in the `header`.

::example widerail.expanded

`ModalWideNavigationRail` opens over the content with a dim layer, like a modal drawer. Use it on smaller screens.

## param content
The items. Add one [[WideNavigationRailItem]] for each destination.

## param state
Whether the rail is expanded or collapsed.

## param header
Something above the items, like a menu button or a FAB.

## param railExpanded
Whether the rail is expanded. Pass `state.targetValue == WideNavigationRailValue.Expanded`, so the item lays out to match.

## param selected
Whether this item is the current destination.

## param onClick
Called when the item is clicked. Set your selected index and navigate here.

## param icon
The icon of the item.

## param label
The name of the destination.

## param iconPosition
Where the icon sits: above the label, or before it. Default: above when collapsed, before when expanded.

## param indicatorPadding
Space around the selection indicator.

## param hideOnCollapse
Set to `true` for a modal rail that hides completely when collapsed.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the item gray and not clickable.

## param shape
Sets the outline of the rail.

## param collapsedShape
The outline of a modal rail while collapsed.

## param expandedShape
The outline of a modal rail while expanded.

## param expandedHeaderTopPadding
Extra space above the header while a modal rail is expanded.

## param expandedProperties
Window options for the expanded modal rail, like whether back collapses it.

## param colors
Sets rail and item colors. Make one with [[WideNavigationRailDefaults.colors]] for the rail, or `WideNavigationRailItemDefaults.colors()` for items.

## param windowInsets
Space kept free for system bars. The default is usually right.

## param arrangement
Where the items sit: at the top (default) or centered.

## param contentPadding
Space between the edge of the rail and its content.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant ModalWideNavigationRail
A wide rail that opens over the content, with a dim layer, like a modal drawer. Set `hideOnCollapse = true` to hide it fully when closed.

::example widerail.modal
