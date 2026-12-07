# Writing style

These docs are read by people who want to get something done. Write like the GNOME developer docs: short, plain, exact.

## Rules

- Short sentences. One idea each.
- Present tense, active voice. "Sets the corner shape." Not "This parameter will be used to set…".
- Start parameter text with a verb: "Sets…", "Controls…", "Called when…".
- One or two lines per parameter. Put the rest in an example.
- No selling. Avoid: easy, simply, just, powerful, seamless, beautiful, delightful.
- Say what happens, not what it is "for". "Shows a shadow under the button." Not "Provides elevation semantics."
- Name the default and what it looks like: "Default: fully rounded."
- Link every API name: `[[ButtonDefaults.shape]]`. Plain `code` spans are linked automatically when the name is known.
- If something is experimental, the page says so. Don't repeat it in the text.

## Files

```
content/components/<name>.md   one per component (or family of components)
content/types/<Name>.md         one per type that needs explaining
content/guides/<topic>.md       cross-cutting topics
```

Front matter keys:

| Key | Used in | Meaning |
| --- | --- | --- |
| `api` | components, types | The API this file documents, e.g. `Button` or `ButtonDefaults` |
| `variants` | components | Other functions in the same family. They share parameter text. |
| `familyTitle` | components | Heading for the family list |
| `parts` | components | Pieces used inside the main component, like `NavigationBarItem`. They share parameter text. |
| `title`, `summary` | all | Shown in the gallery and lists |
| `category` | components | Gallery section |
| `thumb` | components | Example id used as the gallery picture |
| `form1`, `form2` | components | Title and one line for each overload, split by a pipe: `Basic` pipe `Takes one shape.` |
| `get` | types | Text shown above "How to get one" |
| `order` | guides | Position in the guide list |

Sections:

- `## param <name>`: text for a parameter. `## param <name>@<Function>` applies to one function of the family only.
- `## member <name>`: text for a property or function of a type.
- Front matter `also: [Name, ...]`: gives related APIs a page (like `rememberLazyListState`) without documenting them on this page.
- `## variant <Name>`: text and `::example` lines shown only on the page of that variant or part. Use it to give every variant its own picture.
- `::example <id>` on its own line: inserts the picture and code of an example.
- `[[Name]]` or `[[Name|label]]`: link to an API page.

## Examples

Examples live in `samples/examples/src/main/kotlin/samples/`. Each one is a `@Composable` function:

```kotlin
// example: button.shape.rounded
// title: Rounded corners with a fixed size
// theme: expressive        (optional)
@Composable
fun ButtonShapeRounded() {
    Button(onClick = {}, shape = RoundedCornerShape(8.dp)) { Text("8 dp corners") }
}
```

The page shows the function body as the code. Keep it short and complete.

## Gallery order

`content/gallery.md` sets the order of sections, categories and pages in the gallery, most important first. A new page not listed there goes to the end of its category. Foundation pages (`section: foundation`) are listed without pictures.
- A `## Longer Example` heading in the intro (before the `## param` sections) moves to the end of the main component page, after the parameters. Use it for a complete, realistic example.

## Screens

`content/screens/<slug>.md` describes one complete example screen. Its code is one file in `samples/examples/src/main/kotlin/samples/screens/`, with two marked examples: `screen.<id>.phone` and `screen.<id>.wide`.

- Front matter: `title`, `summary`, `order`, `thumb` (the phone picture) and `uses: [Scaffold, TopAppBar, ...]`. Each name in `uses` gets a "Built with" link, and that component's page lists the screen under "Example screens".
- `::picture <id>` shows an example's picture without its code.
- `::source samples/screens/File.kt` shows a whole Kotlin file, without the package line and imports. Put it under `## Full code`.
