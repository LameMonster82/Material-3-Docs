# Material 3 Compose Docs

Human-readable, interlinked docs for Compose Multiplatform Material 3 (incl. Expressive).

Open `site/index.html` in a browser.

## Build

```
npm install
npm run all        # extract API, render pictures, build site
npm run extract    # api/material3.json from the sources jars in ~/.gradle/caches
npm run render     # img/*.png from samples/examples (committed, copied into site/img by the build)
npm run build      # site/*.html
```

A JDK is needed for `extract` and `render`. `tools/gradle.mjs` uses `JAVA_HOME`, or the JBR bundled with the VS Code Kotlin extension.

## Layout

- `content/` hand-written text. See `content/STYLE.md`.
- `samples/examples/` example code. Each example becomes a picture and a code block.
- `samples/extractor/` reads the library sources and writes `api/material3.json`.
- `tools/build.mjs` builds the site and fails on broken links.

See `CONTRIBUTING.md` for how to add to the docs, and the rules they follow.
