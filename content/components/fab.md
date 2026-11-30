---
title: Floating action button
api: FloatingActionButton
variants: [SmallFloatingActionButton, MediumFloatingActionButton, LargeFloatingActionButton, ExtendedFloatingActionButton, SmallExtendedFloatingActionButton, MediumExtendedFloatingActionButton, LargeExtendedFloatingActionButton]
familyTitle: FAB types
category: Actions
thumb: fab.basic
summary: The main action of a screen, as a floating icon button.
form1: With content | You place the icon and text yourself.
form2: Icon and text | Takes `icon` and `text` separately, and can collapse to the icon.
---

A floating action button (FAB) shows the most important action on a screen, like "Compose" or "Add".
Use one per screen at most. It usually sits in the bottom end corner, in the `floatingActionButton` slot of a `Scaffold`.

::example fab.basic

FABs come in four sizes, plus an extended version with text. See [FAB types](#family).

::example fab.sizes

Expressive adds small, medium and large extended FABs. They take the same parameters as the extended FAB.

## param onClick
Called when the FAB is clicked.

## param content
What the FAB shows. Usually one `Icon` with a `contentDescription`, because there is no text to explain it.
On medium and large FABs, size the icon with `FloatingActionButtonDefaults.MediumIconSize` or `LargeIconSize`.

## param icon
The icon of an extended FAB.

## param text
The label of an extended FAB. Hidden when `expanded` is `false`.

::example fab.extended

## param expanded
Shows or hides the text. Set it to `false` while the user scrolls down, to make the FAB small. The change is animated.

::example fab.extended.collapsed

## param modifier
Changes size, padding, or position of the FAB. See the [Modifier guide](../guides/modifier.html).

## param shape
Sets the outline. Each size has its own default in [[FloatingActionButtonDefaults]].
See the [Shapes guide](../guides/shapes.html).

## param containerColor
The background color. Default: the theme's `primaryContainer`.

::example fab.color

## param contentColor
The icon and text color. Default: the matching "on" color for `containerColor`, from `contentColorFor`.

## param elevation
Sets the shadow height. Use [[FloatingActionButtonDefaults.loweredElevation]] when the FAB sits inside a bar or should not float.

::example fab.elevation.lowered

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant SmallFloatingActionButton
A smaller FAB, 40 dp.

::example fab.small

## variant MediumFloatingActionButton
A medium FAB, 80 dp. Expressive.

::example fab.medium

## variant LargeFloatingActionButton
A large FAB, 96 dp.

::example fab.large

## variant ExtendedFloatingActionButton
A FAB with a text label. Set `expanded` to `false` to show only the icon, for example while the user scrolls.

::example fab.extended

## variant SmallExtendedFloatingActionButton
An Expressive extended FAB, small size.

::example fab.extended.small

## variant MediumExtendedFloatingActionButton
An Expressive extended FAB, medium size.

::example fab.extended.medium

## variant LargeExtendedFloatingActionButton
An Expressive extended FAB, large size.

::example fab.extended.large
