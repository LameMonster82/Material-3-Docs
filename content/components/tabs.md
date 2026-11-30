---
title: Tabs
api: PrimaryTabRow
variants: [SecondaryTabRow, PrimaryScrollableTabRow, SecondaryScrollableTabRow]
parts: [Tab, LeadingIconTab]
familyTitle: Tab types
category: Navigation
thumb: tabs.primary
summary: Switch between related views on the same screen.
form1: Text and icon | Takes `text` and `icon`. Use this one.
form2: Custom content | You place the content yourself.
---

Tabs switch between related views on the same screen, like "Flights", "Hotels" and "Cars".

Use a `PrimaryTabRow` at the top of a screen, under the top app bar. Use a `SecondaryTabRow` for tabs inside a part of the screen.
Inside, add one `Tab` per view. You keep the selected index in a variable.

::example tabs.primary

::example tabs.secondary

## param selectedTabIndex
The index of the selected tab. The indicator moves to it.

Use a scrollable row when there are many tabs, or their labels are long.

::example tabs.scrollable

## param tabs
The tabs. Add one [[Tab]] for each view. They share the width equally.
For many tabs that need to scroll, use `PrimaryScrollableTabRow` instead.

## param selected
Whether this tab is selected. Usually `index == selectedIndex`.

## param onClick
Called when the tab is clicked. Set your selected index here.

## param text
The name of the tab. Keep it short.

## param icon
An icon above the text, or alone.

::example tabs.icons

## param content
The content of a tab when you don't use `text` and `icon`. Items are placed in a `Column`.

## param modifier
Changes size, padding, or position. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the tab gray and not clickable.

## param containerColor
The background color of the row.

## param contentColor
The color of the tabs. Default: the theme's `primary` for primary tabs.

## param selectedContentColor
The text and icon color of the selected tab.

## param unselectedContentColor
The text and icon color of the other tabs.

## param indicator
The line under the selected tab. Change it only for a custom look. The defaults are in [[TabRowDefaults]].

## param divider
The line under the whole row. Pass `{}` for none.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## param scrollState
Controls scrolling of a scrollable row.

## param edgePadding
Space before the first tab and after the last tab of a scrollable row.

## param minTabWidth
The narrowest a tab can be in a scrollable row.

## variant SecondaryTabRow
Tabs inside a part of the screen, under primary tabs or in a card. The indicator is a thin line across the whole tab.

::example tabs.secondary

## variant PrimaryScrollableTabRow
Primary tabs that scroll sideways when they do not fit.

::example tabs.scrollable

## variant SecondaryScrollableTabRow
Secondary tabs that scroll sideways when they do not fit.

::example tabs.secondary.scrollable
