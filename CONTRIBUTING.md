# Contributing

How to add to these docs, and the rules they follow.

> **AI disclaimer:** everything in this project — the text, the examples, the pictures, the build tools and this
> guide — was written with AI (Claude). It can contain mistakes. Corrections and changes are welcome: if
> something is wrong, unclear or missing, fix it or open an issue.

## The goal

Material 3 Compose docs that a person can learn from. The official docs are generated and scattered; these explain
what each part does, how the types connect, and show real pictures.

## Rules

### Writing

- **Simple, short, to the point.** Like the GNOME (GTK, Adwaita) docs. Short sentences, present tense, plain words.
- Say what something **does** and **when to use it**. Leave out marketing words and history.
- At most two lines per parameter. If it needs more, it belongs in the intro or a guide.
- Link every type, component and guide you mention: `[[Name]]` for API pages, normal Markdown links for guides.
- Check facts against the library sources (the sources jars in `~/.gradle/caches`), not memory. When a source
  says something different from what you expected, the source wins. Say so in the text if it surprises.
- Code shown on the site must compile. Examples are compiled and rendered; other snippets go in
  `samples/examples/src/main/kotlin/samples/checks/SnippetChecks.kt` so they compile too.

### Look

- Plain: one background color, simple text and links, like rendered Markdown. No framework.
- Fonts from Google Fonts: Inter for text, Source Code Pro for code. Code blocks get Kotlin syntax highlighting.
- Light and dark mode for the site and for every picture.

### Component pages

- **Pictures are real screenshots**, rendered from the Kotlin example next to them. Never drawn by hand.
- The main page of a component shows **one picture with all its variants**. Each variant page has **its own picture**.
- Parameters are **h3 headings inside closed `<details>`**, with a thin line between them.
  Each has a small outlined **Required** or **Optional** label. Do not split them into "Required" and "Optional" sections.
- The signature at the top links each parameter name to its description.
- A component with several forms (overloads) names each form by what it is, like **Basic** and **Expressive**,
  not "With shape". Set them with `form1: Basic | One line`.
- **Variants document only their new parameters**, unless a parameter is used differently. The rest says
  "Same as in Button".
- The list of variants (like "Button types") goes **at the bottom, above "See also"**, names only, no defaults.
- Do not make one topic the focus of a page when a guide covers it. Example: the Button page links to the
  **Shapes guide** instead of explaining shapes itself.
- Text taken from the library's own KDoc gets an outlined **docs** label, not "From the library docs:".
- A complete, realistic example goes in a section named **Longer Example**.
- Small helpers that don't deserve their own page share one page, but still get a picture each.
- Advanced or experimental pieces (Grid, FlexBox, SubcomposeLayout, …) get a short page with a **Read more**
  section linking to the official JetBrains and Android docs or good blog posts.
- Foundation pages (Row, Box, LazyColumn, …) don't need pictures.

### Guides

- Each guide starts with an **Example** section (not "The short answer"), then explains, then ends with a
  **Summary** table: "You want | Write".
- Link to outside tools where they help, like the
  [Material Theme Builder](https://material-foundation.github.io/material-theme-builder/) in the Theming guide.

### Gallery

- Ordered by **importance**, set in `content/gallery.md`: **Foundation first**, then Material (Basics, Layout,
  Actions, …). Most important items first within each category.
- Thumbnails use `object-fit: contain`, so nothing is cut off.
- **Screens** show complete example screens, each with a **phone and a wide** picture.

### Since labels

- Only for things added **recently**. Anything already in the baseline release (material3/foundation 1.7, late
  2024) gets no label. No "Since 1.0".

## Layout of the project

| Folder | What |
| --- | --- |
| `content/components/` | One Markdown file per component page (and its variants and parts) |
| `content/types/` | Text for type pages (Shape, ButtonShapes, NavKey, …) |
| `content/guides/` | Guides |
| `content/screens/` | Example screens |
| `content/gallery.md` | Order of the gallery |
| `content/STYLE.md` | Reference of all front matter keys and Markdown syntax |
| `samples/examples/` | Kotlin examples. Each marked example becomes a picture |
| `samples/extractor/` | Reads the library sources, writes `api/material3.json` and `api/versions/` |
| `img/` | Rendered pictures. **Committed**, because the site host can't render them |
| `tools/build.mjs` | Builds `site/` and fails on broken links |

## Recipes

### Build and look at the site

```
npm install
npm run build          # site/ from content, api data and img/ (Node only)
```

Open `site/index.html`. A JDK is only needed for `extract` and `render`; `tools/gradle.mjs` finds `JAVA_HOME` or the
JBR bundled with the VS Code Kotlin extension.

### Add an example with a picture

1. Write a `@Composable` function in `samples/examples/src/main/kotlin/samples/...` with markers above it:
   ```kotlin
   // example: button.tonal
   // title: A tonal button
   // theme: expressive        (optional)
   @Composable
   fun ButtonTonal() { FilledTonalButton(onClick = {}) { Text("Add to cart") } }
   ```
2. Render it: `node tools/gradle.mjs :examples:run -Ponly=button.tonal` (a prefix renders several).
3. Look at both pictures in `img/` (`-light.png` and `-dark.png`).
4. Show it on a page with `::example button.tonal` (picture and code), or `::picture button.tonal` (picture only).

Private helper functions and one-line private values in the same file are shown with the code automatically.
For a picture that needs a state you can't click (an open drawer, a pressed button, a wide window), set that
state in code and add the comment `// Only for this picture: ...`.

### Add or change a component page

1. Create `content/components/<name>.md` with front matter (`title`, `api`, `variants`, `category`, `thumb`,
   `summary`, `form1`…). See `content/STYLE.md` for every key.
2. Write the intro, then `## param <name>` sections. `npm run build` lists parameters without text as "Not described".
3. Give each variant a `## variant <Name>` section with its own `::example`.
4. Add the title to `content/gallery.md` where it belongs by importance.

### Add a guide

Create `content/guides/<name>.md` with `title`, `summary` and `order`. Start with `## Example`, end with
`## Summary`. Put snippets that have no picture in `SnippetChecks.kt` and make sure they compile:
`node tools/gradle.mjs :examples:compileKotlin`.

### Add an example screen

Write one Kotlin file in `samples/examples/src/main/kotlin/samples/screens/` with `screen.<id>.phone` and
`screen.<id>.wide` examples, and `content/screens/<id>.md` with `uses: [...]`, `::picture` for both pictures and
`::source samples/screens/<File>.kt` under `## Full code`.

### Add a library

1. Add a `Lib(...)` to `LIBS` in `samples/extractor/src/main/kotlin/m3docs/Extract.kt`. `primary = true` gives
   every declaration a page. Use `repo = "https://dl.google.com/android/maven2"` for androidx libraries.
   If the Compose Multiplatform sources jar is empty, read the androidx one instead. Sources jars missing from the Gradle cache
   are downloaded from `repo` into `.cache/sources/`.
2. Add the dependency to `samples/examples/build.gradle.kts` so examples can use it.
3. `npm run extract`.

### Update the library versions or the Since labels

1. Change the versions in `LIBS`, then `npm run extract`.
2. For the labels, list older releases in `SINCE_VERSIONS` and run
   `node tools/gradle.mjs :extractor:run -Psince`. It downloads their sources and writes `api/versions/`.
3. `npm run render` and `npm run build`, and look for broken links.

### Publish

1. Commit `content/`, `api/`, `img/` and any code changes. **Always commit new or changed pictures in `img/`.**
2. Cloudflare Pages: build command `npm ci && npm run build`, output directory `site`, `NODE_VERSION=22`.

## Checklist before a commit

- [ ] `npm run build` ends without broken links or page errors.
- [ ] New or changed pictures are rendered, look right in light and dark, and are in `img/`.
- [ ] New snippets compile.
- [ ] Facts were checked against the library sources.
- [ ] Text follows the writing rules above.
