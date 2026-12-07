---
api: ToggleButtonSize
summary: The size of a toggle button, from extra small to extra large. Sets height, shapes, padding and icon size together.
get: Use one of the values, like `ToggleButtonSize.Medium`, in the `buttonSize` parameter.
---

A `ToggleButtonSize` picks one of the five Expressive button sizes for a [[ToggleButton]] and its types. One value changes everything that depends on the size: the height, the default shapes, the padding, and the size of the `icon`.

::example togglebutton.sizes

`Modifier.size` or `Modifier.heightIn` still work, but then the shapes and padding don't follow. Prefer `buttonSize`.

New in material3 1.13.

## member ExtraSmall
The smallest size, for dense toolbars.

## member Small
The default size.

## member Medium
A larger size, for main actions.

## member Large
A large size.

## member ExtraLarge
The largest size, for a single main action on a screen.

## member height
The height of the button at this size.
