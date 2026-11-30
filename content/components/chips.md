---
title: Chips
api: AssistChip
variants: [FilterChip, InputChip, SuggestionChip, ElevatedAssistChip, ElevatedFilterChip, ElevatedSuggestionChip]
familyTitle: Chip types
category: Selection
thumb: chip.variants
summary: Small elements for actions, filters, entered items and suggestions.
form1: Basic | Takes one `shape`.
form2: Expressive | Takes `shapes`: separate shapes for rest, selected and pressed.
---

Chips are small, compact elements. There are four types, each for a different job:

- `AssistChip`: a quick action related to the content, like "Add to calendar".
- `FilterChip`: turns a filter on or off. Can be selected.
- `InputChip`: an item the user entered, like a person in a "To" field. Can be selected and removed.
- `SuggestionChip`: a suggested reply or search.

::example chip.variants

Assist, filter and suggestion chips also come in an elevated version with a shadow, for chips on top of images or busy backgrounds.

## param onClick
Called when the chip is clicked. For a filter chip, flip your state here.

## param label
The text of the chip. Usually one short `Text`.

## param selected
Whether the chip is selected. Only on `FilterChip` and `InputChip`. You keep this state yourself.

::example chip.filter.toggle

## param leadingIcon
An icon before the label. Size it with `IconSize` from the chip's defaults object, for example [[AssistChipDefaults.IconSize]].
A filter chip often shows a checkmark here only while selected.

::example chip.assist.icon

## param trailingIcon
An icon after the label. On input chips, usually a close icon to remove the item.

## param avatar
A picture of a person or thing, before the label. Only on `InputChip`.

::example chip.input.avatar

## param icon
An icon before the label. Only on `SuggestionChip`.

## param modifier
Changes size, padding, or position of the chip. See the [Modifier guide](../guides/modifier.html).

## param enabled
Set to `false` to make the chip gray and not clickable.

::example chip.disabled

## param shape
Sets the outline. Default: the theme's `small` shape (8 dp corners).
See the [Shapes guide](../guides/shapes.html).

## param shapes
Sets shapes for rest, selected and pressed. Takes a [[ChipShapes]].

## param colors
Sets the container, label and icon colors.
Make one with the chip's defaults object, for example [[FilterChipDefaults.filterChipColors]].

## param elevation
Sets the shadow height. Default: flat. Use the `elevated…` functions in the defaults object for a raised chip.

## param border
Draws an outline. Unselected chips have one by default. Selected filter chips do not.

## param horizontalArrangement
Space between the icons and the label.

## param contentPadding
Space between the edge of the chip and its content.

## param interactionSource
Lets you observe or control press, hover and focus states. Leave it `null` unless your code must react to them. See [[InteractionSource]].

## variant FilterChip
A chip that turns on and off, like a filter in a search.

::example chip.filter.toggle

## variant InputChip
A chip for something the user entered, like a contact in a "To" field.

::example chip.input.avatar

## variant SuggestionChip
A chip with a suggested reply or action, often made by the app.

::example chip.suggestion

## variant ElevatedAssistChip
An `AssistChip` with a fill and a shadow instead of an outline.

::example chip.elevated.assist

## variant ElevatedFilterChip
A `FilterChip` with a fill and a shadow instead of an outline.

::example chip.elevated.filter

## variant ElevatedSuggestionChip
A `SuggestionChip` with a fill and a shadow instead of an outline.

::example chip.elevated.suggestion
