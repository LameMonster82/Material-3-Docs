---
title: Theme
api: MaterialTheme
variants: [MaterialExpressiveTheme]
familyTitle: Theme types
category: Layout
thumb: theme.custom
summary: Sets colors, fonts, shapes and motion for everything inside it.
form1: Without motion | Colors, shapes and fonts.
form2: With motion | Also takes a `motionScheme`.
---

A theme sets the colors, fonts, shapes and motion that all Material components inside it use. Wrap your whole app in one.
The [Theming guide](../guides/theming.html) explains dark mode, nested themes and adding your own values.

Read the current values anywhere with `MaterialTheme.colorScheme`, `MaterialTheme.typography`, `MaterialTheme.shapes` and `MaterialTheme.motionScheme`.

::example theme.custom

`MaterialExpressiveTheme` turns on the Expressive defaults: livelier motion and the Expressive component looks. Use it if your app uses Expressive components.

## param colorScheme
All colors of the theme. Use `lightColorScheme(...)` or `darkColorScheme(...)`, and pass only the colors you want to change.
Pick between them with `isSystemInDarkTheme()`. See the [Colors guide](../guides/colors.html).

## param typography
All text styles of the theme. Create one with `Typography(...)` and pass only the styles you want to change. See the [Typography guide](../guides/typography.html).

## param shapes
The corner sizes of the theme. See the [Shapes guide](../guides/shapes.html).

## param motionScheme
How animations feel. `MotionScheme.standard()` is calm. `MotionScheme.expressive()` is bouncier.

## param content
Your app. Everything inside uses this theme.

## variant MaterialExpressiveTheme
The theme for Expressive apps. Values you leave out use the Expressive defaults, including the springy motion.

::example theme.expressive
