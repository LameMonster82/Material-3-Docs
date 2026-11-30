---
title: Icon
api: Icon
category: Basics
thumb: icon.basic
summary: Shows an icon in the color of the surrounding component.
form1: Vector | Takes an `ImageVector`, like `Icons.Filled.Star`.
form2: Bitmap | Takes an `ImageBitmap`.
form3: Painter | Takes a `Painter`, for example from a resource file.
form4: Painter, changing tint | Takes `tint` as a function, for colors that animate often.
---

`Icon` draws a small image in one color. By default it is 24 dp and takes the color of the surrounding component, so an icon inside a button gets the button's text color.

::example icon.basic

Material icons are in the `Icons` object, for example `Icons.Filled.Star`. The basic set comes with `material-icons-core`. For your own icons, use a vector resource and `painterResource()`.

## param imageVector
The icon, for example `Icons.Filled.Star`.

## param bitmap
The icon as a bitmap image.

## param painter
The icon as a `Painter`, for example `painterResource(Res.drawable.my_icon)`.

## param contentDescription
What the icon means, for screen readers. Like "Delete" or "Settings".
Pass `null` when the icon is only decoration, or when a text next to it already says the same.

## param modifier
Changes size, padding, or position of the icon. Set the size with `Modifier.size(...)`.

## param tint
The color. Default: `LocalContentColor`, the color of the surrounding component.
Pass `Color.Unspecified` to draw the image in its own colors.
