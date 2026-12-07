// Builds the static site in site/ from:
//   api/material3.json        extracted API (samples/extractor)
//   content/**/*.md           hand-written text
//   samples/examples/...      example code (pictures rendered by samples/examples)
//
// Run: node tools/build.mjs
import fs from 'node:fs';
import path from 'node:path';
import { marked } from 'marked';

const ROOT = path.resolve(import.meta.dirname, '..');
const OUT = path.join(ROOT, 'site');
const api = JSON.parse(fs.readFileSync(path.join(ROOT, 'api', 'material3.json'), 'utf8'));
const decls = api.decls;
const LIBS = Object.fromEntries(api.libraries.map((l) => [l.id, l]));
const M3 = api.libraries.find((l) => l.primary);
const M3_VERSION = M3.coords.split(':')[2];
const TYPE_KINDS = new Set(['class', 'interface', 'object', 'enum', 'typealias', 'annotation']);

/* ------------------------------------------------------------------ */
/* Index                                                              */
/* ------------------------------------------------------------------ */

const byFq = new Map();
const children = new Map();
for (const d of decls) {
  d.params ??= [];
  d.refs ??= {};
  d.experimental ??= [];
  (byFq.get(d.fq) ?? byFq.set(d.fq, []).get(d.fq)).push(d);
  if (d.parent) (children.get(d.parent) ?? children.set(d.parent, []).get(d.parent)).push(d);
}

/** An entity is something with its own page: a type, or a top-level function/property (all overloads). */
const entities = new Map();
for (const [fq, ds] of byFq) {
  const type = ds.find((d) => TYPE_KINDS.has(d.kind));
  const top = ds.filter((d) => !d.parent);
  if (type) {
    entities.set(fq, { fq, name: type.name, kind: 'type', type, factories: top.filter((d) => d.kind === 'function'), lib: type.lib });
  } else if (top.length) {
    const fns = top.filter((d) => d.kind === 'function');
    const props = top.filter((d) => d.kind === 'property');
    if (fns.length) entities.set(fq, { fq, name: fns[0].name, kind: 'function', overloads: fns, lib: fns[0].lib });
    else if (props.length) entities.set(fq, { fq, name: props[0].name, kind: 'property', prop: props[0], lib: props[0].lib });
  }
}
for (const e of entities.values()) {
  e.primary = LIBS[e.lib]?.primary ?? false;
  e.composable = e.kind === 'function' && e.overloads.some((d) => d.composable) && /^[A-Z]/.test(e.name);
  e.members = e.kind === 'type' ? (children.get(e.fq) ?? []) : [];
  const all = e.kind === 'type' ? [e.type] : e.kind === 'function' ? e.overloads : [e.prop];
  e.experimental = all.every((d) => d.experimental.length) ? [...new Set(all.flatMap((d) => d.experimental))] : [];
  e.deprecated = all.every((d) => d.deprecated) ? all[0].deprecated : null;
}

/** Resolves a fq name (type, member or nested member) to { entity, anchor }. */
function target(fq) {
  if (entities.has(fq)) return { entity: entities.get(fq), anchor: null };
  const d = byFq.get(fq)?.[0];
  if (d?.parent) {
    const up = target(d.parent);
    if (up) return { entity: up.entity, anchor: up.anchor ?? d.name };
  }
  return null;
}

/** Simple name -> entity fqs, primary library first. */
const bySimple = new Map();
for (const e of entities.values()) (bySimple.get(e.name) ?? bySimple.set(e.name, []).get(e.name)).push(e.fq);
for (const list of bySimple.values()) list.sort((a, b) => entities.get(b).primary - entities.get(a).primary);

/** Resolves "Name", "Owner.member" or a fq name written by a human. */
function resolveName(name) {
  if (byFq.has(name)) return target(name);
  const fq = bySimple.get(name)?.[0];
  if (fq) return target(fq);
  const dot = name.lastIndexOf('.');
  if (dot > 0) {
    const owner = resolveName(name.slice(0, dot));
    if (owner && !owner.anchor) {
      const memberFq = `${owner.entity.fq}.${name.slice(dot + 1)}`;
      if (byFq.has(memberFq)) return target(memberFq);
      // An extension function: Modifier.padding -> androidx.compose.foundation.layout.padding
      const member = name.slice(dot + 1);
      const ext = (bySimple.get(member) ?? []).map((f) => entities.get(f))
        .find((e) => e.kind === 'function' && e.overloads.some((d) => d.receiver === owner.entity.name));
      if (ext) return { entity: ext, anchor: null };
    }
  }
  return null;
}

/* ------------------------------------------------------------------ */
/* Which pages exist                                                  */
/* ------------------------------------------------------------------ */

// All of material3, plus anything material3 mentions (and their supertypes, subtypes and constants).
const pages = new Set([...entities.values()].filter((e) => e.primary).map((e) => e.fq));
const addRefsOf = (d) => Object.values(d.refs).forEach((fq) => { const t = target(fq); if (t) pages.add(t.entity.fq); });
for (const d of decls) if (LIBS[d.lib].primary) addRefsOf(d);
// Everything a content file documents gets a page, with the types it mentions (Row, LazyColumn, ...).
for (const dir of ['components', 'types']) {
  for (const c of readDir(dir)) {
    // "also: [rememberLazyListState]" gives related functions a page without documenting them here.
    for (const n of [].concat(c.meta.api ?? [], c.meta.variants ?? [], c.meta.parts ?? [], c.meta.also ?? [])) {
      const t = resolveName(n);
      if (!t) continue; // reported later, with the file name
      pages.add(t.entity.fq);
      const e = t.entity;
      for (const d of e.kind === 'function' ? e.overloads : e.kind === 'type' ? [e.type, ...e.members] : [e.prop]) addRefsOf(d);
    }
  }
}
// Every Modifier function gets a page, so the Modifier guide can link them all.
for (const e of entities.values()) if (e.kind === 'function' && !e.deprecated && e.overloads.some((d) => d.receiver === 'Modifier')) pages.add(e.fq);
for (let changed = true; changed;) {
  changed = false;
  for (const fq of [...pages]) {
    const e = entities.get(fq);
    if (e.kind !== 'type') continue;
    for (const st of e.type.supertypes ?? []) {
      const t = resolveRef(st.split('<')[0].trim(), e.type);
      if (t && !pages.has(t.entity.fq)) { pages.add(t.entity.fq); changed = true; }
    }
  }
}
// Subtypes and top-level constants of types we document (CircleShape, CutCornerShape, ...).
{
  const documentedTypes = new Set([...pages].filter((fq) => entities.get(fq).kind === 'type'));
  for (const e of entities.values()) {
    if (pages.has(e.fq)) continue;
    if (e.kind === 'type' && (e.type.supertypes ?? []).some((st) => documentedTypes.has(resolveRef(st.split('<')[0].trim(), e.type)?.entity.fq))) pages.add(e.fq);
    if (e.kind === 'property' && documentedTypes.has(resolveRef(baseType(e.prop.type ?? ''), e.prop)?.entity.fq)) pages.add(e.fq);
  }
}

function baseType(t) {
  return (t ?? '').replace(/^@\w+\s+/, '').replace(/[?]$/, '').split('<')[0].trim();
}
function resolveRef(simple, d) {
  const head = simple.split('.')[0];
  const fq = d.refs?.[head];
  if (!fq) return null;
  const rest = simple.slice(head.length);
  return target(fq + rest) ?? target(fq);
}

/* ------------------------------------------------------------------ */
/* Relations                                                          */
/* ------------------------------------------------------------------ */

const subtypes = new Map(); // type fq -> entity fqs
const producers = new Map(); // type fq -> decls returning / holding it
const usedBy = new Map(); // type fq -> [{decl, param}]
const push = (m, k, v) => (m.get(k) ?? m.set(k, []).get(k)).push(v);

for (const fq of pages) {
  const e = entities.get(fq);
  if (e.kind === 'type') {
    for (const st of e.type.supertypes ?? []) {
      const t = resolveRef(st.split('<')[0].trim(), e.type);
      if (t) push(subtypes, t.entity.fq, fq);
    }
  }
}
const visible = (d) => pages.has(target(d.fq)?.entity.fq) && !d.deprecated;
for (const d of decls) {
  if (!visible(d)) continue;
  const produced = d.kind === 'function' ? d.returns : d.kind === 'property' ? d.type : null;
  if (produced && !(d.kind === 'property' && d.fromConstructor)) {
    const t = resolveRef(baseType(produced), d);
    if (t && !t.anchor && t.entity.fq !== d.parent) push(producers, t.entity.fq, d);
  }
  const ps = d.kind === 'function' ? d.params : [];
  for (const p of ps) {
    // Only the outer type counts: `shape: Shape` uses Shape; `content: @Composable () -> Unit` uses nothing.
    const t = resolveRef(baseType(p.type), d);
    if (t && !t.anchor) push(usedBy, t.entity.fq, { decl: d, param: p.name });
  }
  if (d.kind === 'type' && d.ctor) {
    for (const p of d.ctor) {
      const t = resolveRef(baseType(p.type), d);
      if (t && !t.anchor && t.entity.fq !== d.fq) push(usedBy, t.entity.fq, { decl: d, param: p.name, ctor: true });
    }
  }
}

/* ------------------------------------------------------------------ */
/* Content                                                            */
/* ------------------------------------------------------------------ */

function readMd(file) {
  const raw = fs.readFileSync(file, 'utf8').replace(/\r\n/g, '\n');
  const m = raw.match(/^---\n([\s\S]*?)\n---\n?/);
  const meta = {};
  if (m) {
    for (const line of m[1].split('\n')) {
      const kv = line.match(/^(\w+):\s*(.*)$/);
      if (!kv) continue;
      let v = kv[2].trim();
      if (v.startsWith('[')) v = v.slice(1, -1).split(',').map((s) => s.trim()).filter(Boolean);
      meta[kv[1]] = v;
    }
  }
  const body = m ? raw.slice(m[0].length) : raw;
  // "## param shape", "## member squareShape" sections belong to API items; the rest is the intro.
  // "## variant VerticalFloatingToolbar": text and examples shown only on that variant's page.
  const sections = { param: {}, member: {}, variant: {} };
  const parts = body.split(/^## (param|member|variant) (\S+)\s*$/m);
  const intro = parts[0];
  for (let i = 1; i < parts.length; i += 3) sections[parts[i]][parts[i + 1]] = parts[i + 2].trim();
  // A "## Longer Example" section in the intro moves to the end of the page, after the parameters.
  const endAt = intro.search(/^## Longer Example\s*$/m);
  const end = endAt >= 0 ? intro.slice(endAt).trim() : '';
  return { meta, intro: (endAt >= 0 ? intro.slice(0, endAt) : intro).trim(), end, ...sections, file: path.relative(ROOT, file) };
}

function readDir(dir) {
  const d = path.join(ROOT, 'content', dir);
  if (!fs.existsSync(d)) return [];
  return fs.readdirSync(d).filter((f) => f.endsWith('.md')).map((f) => ({ slug: f.replace(/\.md$/, ''), ...readMd(path.join(d, f)) }));
}

const components = readDir('components');
const typeDocs = readDir('types');
const guides = readDir('guides');
const screens = readDir('screens').sort((a, b) => Number(a.meta.order ?? 99) - Number(b.meta.order ?? 99));
/** Component fq -> screens that list it in `uses`. */
const screensUsing = new Map();
for (const sc of screens) for (const n of [].concat(sc.meta.uses ?? [])) {
  const t = resolveName(n);
  if (!t) throw new Error(`${sc.file}: unknown name '${n}' in uses`);
  (screensUsing.get(t.entity.fq) ?? screensUsing.set(t.entity.fq, []).get(t.entity.fq)).push(sc);
}

/** fq -> content doc. A component doc can cover several functions (variants). */
const docFor = new Map();
for (const c of [...components, ...typeDocs]) {
  for (const name of [].concat(c.meta.api ?? [], c.meta.variants ?? [], c.meta.parts ?? [])) {
    const t = resolveName(name);
    if (!t) throw new Error(`${c.file}: unknown api name '${name}'`);
    if (!docFor.has(t.entity.fq)) docFor.set(t.entity.fq, c);
  }
}

/* ------------------------------------------------------------------ */
/* Examples                                                           */
/* ------------------------------------------------------------------ */

const examples = new Map();
{
  const dir = path.join(ROOT, 'samples', 'examples', 'src', 'main', 'kotlin', 'samples');
  const walk = (d) => fs.readdirSync(d, { withFileTypes: true }).flatMap((f) => (f.isDirectory() ? walk(path.join(d, f.name)) : [path.join(d, f.name)]));
  for (const file of fs.existsSync(dir) ? walk(dir).filter((f) => f.endsWith('.kt')) : []) {
    const text = fs.readFileSync(file, 'utf8').replace(/\r\n/g, '\n');
    const re = /\/\/ example:\s*(\S+)\n((?:\/\/.*\n)*)/g;
    for (let m; (m = re.exec(text));) {
      const id = m[1];
      const header = m[2];
      const title = header.match(/\/\/ title:\s*(.*)/)?.[1] ?? id;
      const theme = header.match(/\/\/ theme:\s*(\S+)/)?.[1] ?? 'baseline';
      const fnStart = text.indexOf('fun ', m.index + m[0].length);
      const open = text.indexOf('{', text.indexOf(')', fnStart));
      let depth = 0, i = open;
      for (; i < text.length; i++) {
        if (text[i] === '{') depth++;
        else if (text[i] === '}' && --depth === 0) break;
      }
      const lines = text.slice(open + 1, i).replace(/^\n/, '').replace(/\s+$/, '').split('\n');
      const indent = Math.min(...lines.filter((l) => l.trim()).map((l) => l.match(/^ */)[0].length));
      let code = lines.map((l) => l.slice(indent)).join('\n');
      // Private helpers in the same file that the example calls are shown below it.
      for (const h of text.matchAll(/(?:\/\*\*[\s\S]*?\*\/\n)?(?:@\w+\n)*private fun (?:[\w.]+\.)?(\w+)\b/g)) { // also extension functions: Modifier.screenEdge
        if (!new RegExp(`\\b${h[1]}\\(`).test(code)) continue;
        const hOpen = text.indexOf('{', text.indexOf(')', h.index + h[0].length));
        let dd = 0, j = hOpen;
        for (; j < text.length; j++) {
          if (text[j] === '{') dd++;
          else if (text[j] === '}' && --dd === 0) break;
        }
        code += '\n\n' + text.slice(h.index, j + 1).replace(/^private /m, '');
      }
      // One-line private values (val LocalSpacing = ...) are shown above it, with their comments.
      const vals = [];
      for (const h of text.matchAll(/((?:\/\/.*\n|\/\*\*.*\*\/\n)*)private val (\w+)\b.*\n/g)) {
        if (new RegExp(`\\b${h[2]}\\b`).test(code)) vals.push(h[0].replace(/^private /m, '').trimEnd());
      }
      if (vals.length) code = vals.join('\n') + '\n\n' + code;
      examples.set(id, { id, title, theme, code, file: path.relative(ROOT, file) });
    }
  }
}

function pngSize(file) {
  try {
    const b = fs.readFileSync(file);
    return { w: b.readUInt32BE(16), h: b.readUInt32BE(20) };
  } catch {
    return null;
  }
}

/* ------------------------------------------------------------------ */
/* HTML helpers                                                       */
/* ------------------------------------------------------------------ */

const esc = (s) => String(s ?? '').replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;');
// File names are fq names. Windows and macOS file systems ignore case, so Layout.html and
// layout.html (Modifier.layout) would be one file. The lower-case one gets a suffix.
const caseClash = (() => {
  const byLower = new Map();
  for (const fq of entities.keys()) (byLower.get(fq.toLowerCase()) ?? byLower.set(fq.toLowerCase(), []).get(fq.toLowerCase())).push(fq);
  const out = new Set();
  for (const list of byLower.values()) if (list.length > 1) for (const fq of list) if (/^[a-z]/.test(fq.split('.').pop())) out.add(fq);
  return out;
})();
const slugOf = (fq) => (caseClash.has(fq) ? fq + '-fn' : fq);

/** Page-relative URL builder. `from` is the output path of the current page, e.g. "api/x.html". */
const KOTLIN_KEYWORDS = new Set(('fun val var if else when for while do return true false null class object interface '
  + 'private internal public override sealed data enum abstract open in is as by get set this it vararg import package '
  + 'try catch finally throw break continue suspend inline crossinline noinline reified typealias companion init constructor lateinit const').split(' '));

function makeLinker(from) {
  const up = '../'.repeat(from.split('/').length - 1);
  const url = (p) => up + p;
  const toTarget = (t) => url(`api/${slugOf(t.entity.fq)}.html`) + (t.anchor ? `#${t.anchor}` : '');
  const hrefFq = (fq) => {
    const t = target(fq);
    return t && pages.has(t.entity.fq) ? toTarget(t) : null;
  };

  /** Escapes code and links every name that resolves through `refs` (or the global index if `refs` is null). */
  function code(text, refs, { hl = true } = {}) {
    let out = '';
    // Comments, strings, annotations and numbers are highlighted (when hl) and never linked.
    const re = /(\/\/[^\n]*|\/\*[\s\S]*?\*\/)|("(?:\\.|[^"\\\n])*"|'(?:\\.|[^'\\\n])')|(@[A-Za-z_]\w*)|(\b0x[0-9A-Fa-f_]+L?\b|\b\d[\d_]*(?:\.\d+)?(?:[eE][+-]?\d+)?[fFL]?\b)|[A-Za-z_][A-Za-z0-9_]*(?:\.[A-Za-z_][A-Za-z0-9_]*)*/g;
    let last = 0;
    for (let m; (m = re.exec(text));) {
      out += esc(text.slice(last, m.index));
      last = m.index + m[0].length;
      const cls = m[1] ? 'cm' : m[2] ? 'st' : m[3] ? 'an' : m[4] ? 'nu' : null;
      if (cls) { out += hl ? `<span class="${cls}">${esc(m[0])}</span>` : esc(m[0]); continue; }
      if (hl && KOTLIN_KEYWORDS.has(m[0])) { out += `<span class="kw">${m[0]}</span>`; continue; }
      const parts = m[0].split('.');
      // Link the longest prefix that resolves; leave the rest as plain text.
      let done = false;
      for (let n = parts.length; n > 0 && !done; n--) {
        const head = parts[0];
        if (!/^[A-Z]/.test(head) && n === parts.length && parts.length === 1 && refs) break;
        const name = parts.slice(0, n).join('.');
        let href = null;
        if (refs) {
          const base = refs[head];
          if (base) href = hrefFq(base + (n > 1 ? '.' + parts.slice(1, n).join('.') : '')) ?? (n === 1 ? hrefFq(base) : null);
        } else if (/^[A-Z]/.test(head) || n > 1) {
          const t = resolveName(name);
          if (t && pages.has(t.entity.fq)) href = toTarget(t);
        }
        if (href) {
          out += `<a href="${href}">${esc(name)}</a>` + esc(n < parts.length ? '.' + parts.slice(n).join('.') : '');
          done = true;
        }
      }
      if (!done) out += esc(m[0]);
    }
    return out + esc(text.slice(last));
  }

  /** Markdown with [[Name]] links and ::example lines. */
  function md(src, opts = {}) {
    if (!src) return '';
    let s = src.replace(/^::example\s+(\S+)\s*$/gm, (_, id) => `\n<!--EX:${id}-->\n`);
    // "::picture id": the picture only. "::source path": a whole Kotlin file from samples/examples/src/main/kotlin.
    s = s.replace(/^::picture\s+(\S+)\s*$/gm, (_, id) => `\n<!--PIC:${id}-->\n`);
    s = s.replace(/^::source\s+(\S+)\s*$/gm, (_, p) => `\n<!--SRC:${p}-->\n`);
    s = s.replace(/\[\[([^\]|]+)(?:\|([^\]]+))?\]\]/g, (_, name, label) => {
      const t = resolveName(name.trim());
      if (!t || !pages.has(t.entity.fq)) throw new Error(`${opts.file ?? 'content'}: unknown link [[${name}]]`);
      return `<a href="${toTarget(t)}"><code class="ref">${esc(label ?? name.trim())}</code></a>`;
    });
    let html = opts.inline ? marked.parseInline(s) : marked.parse(s);
    // Link names inside `code` spans too.
    html = html.replace(/<code>([^<]*)<\/code>/g, (whole, inner) => {
      if (/<a /.test(whole)) return whole;
      const txt = inner.replace(/&amp;/g, '&').replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&quot;/g, '"');
      return `<code>${code(txt, null, { hl: false })}</code>`;
    });
    // Code blocks: link names too.
    html = html.replace(/<pre><code([^>]*)>([\s\S]*?)<\/code><\/pre>/g, (_, attrs, inner) => {
      const txt = inner.replace(/&amp;/g, '&').replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&quot;/g, '"').replace(/&#39;/g, "'");
      return `<pre><code${attrs}>${code(txt, null, { hl: !/language-text/.test(attrs) })}</code></pre>`;
    });
    // Examples last: their code is already linked.
    return html.replace(/<!--EX:(\S+?)-->/g, (_, id) => example(id, opts.file))
      .replace(/<!--PIC:(\S+?)-->/g, (_, id) => example(id, opts.file, { picture: true }))
      .replace(/<!--SRC:(\S+?)-->/g, (_, p) => source(p, opts.file));
  }

  /** A whole example file, without the package line, imports and example markers. */
  function source(rel, file) {
    const p = path.join(ROOT, 'samples', 'examples', 'src', 'main', 'kotlin', rel);
    if (!fs.existsSync(p)) throw new Error(`${file ?? 'content'}: no source file '${rel}'`);
    const text = fs.readFileSync(p, 'utf8').replace(/\r\n/g, '\n')
      .replace(/^(package|import) .*\n/gm, '')
      .replace(/^\/\/ (example|title|theme):.*\n/gm, '')
      .replace(/^\n+/, '').replace(/\n{3,}/g, '\n\n');
    return `<pre class="source"><code>${code(text.trimEnd(), null)}</code></pre>`;
  }

  function example(id, file, { picture = false } = {}) {
    const ex = examples.get(id);
    if (!ex) throw new Error(`${file ?? 'content'}: unknown example '${id}'`);
    const size = pngSize(path.join(ROOT, 'img', `${id}-light.png`));
    if (!size) console.warn(`  ! no picture for ${id} (run: npm run render)`);
    const dim = size ? ` width="${size.w / 2}" height="${size.h / 2}"` : '';
    const tag = ex.theme === 'expressive' ? '<span class="tag">Expressive theme</span>' : '';
    return `<figure class="example" id="ex-${esc(id)}">
<figcaption>${esc(ex.title)}${tag}</figcaption>
<picture><source srcset="${url(`img/${id}-dark.png`)}" media="(prefers-color-scheme: dark)"><img src="${url(`img/${id}-light.png`)}" alt="${esc(ex.title)}"${dim} loading="lazy"></picture>
${picture ? '' : `<pre><code>${code(ex.code, null)}</code></pre>`}
</figure>`;
  }

  /** Library docs (KDoc) -> HTML: [Name] becomes a link, images are dropped. */
  function kdoc(text, d, { first = false } = {}) {
    if (!text) return '';
    let s = text.replace(/!\[[^\]]*\]\([^)]*\)/g, '').replace(/@sample\s+\S+/g, '').trim();
    if (first) s = s.split(/\n\s*\n/)[0];
    s = s.replace(/\[([A-Za-z_][\w.]*)\](?!\()/g, (_, n) => '`' + n + '`');
    let html = first ? marked.parseInline(s.replace(/\n/g, ' ')) : marked.parse(s);
    return html.replace(/<code>([^<]*)<\/code>/g, (_, inner) => `<code>${code(inner.replace(/&amp;/g, '&').replace(/&lt;/g, '<').replace(/&gt;/g, '>'), d?.refs ?? null, { hl: false })}</code>`);
  }

  return { url, code, md, kdoc, hrefFq, toTarget, example };
}

/* "Since" labels: api/versions/<lib>-<version>.txt lists the names in older releases
   (written by ./gradlew :extractor:run -Psince). The oldest one is the baseline: no label. */
const SINCE = (() => {
  const dir = path.join(ROOT, 'api', 'versions');
  const byLib = {};
  if (!fs.existsSync(dir)) return byLib;
  const vkey = (v) => v.split(/[.-]/).map((x) => (/^\d+$/.test(x) ? x.padStart(5, '0') : x)).join('.');
  for (const f of fs.readdirSync(dir)) {
    const m = f.match(/^(.+)-(\d+\.\d+\.\d+(?:-[\w.]+)?)\.txt$/);
    if (!m) continue;
    (byLib[m[1]] ??= []).push({ v: m[2], keys: new Set(fs.readFileSync(path.join(dir, f), 'utf8').split('\n')) });
  }
  for (const list of Object.values(byLib)) list.sort((a, b) => vkey(a.v).localeCompare(vkey(b.v)));
  return byLib;
})();
const minor = (v) => v.split('.').slice(0, 2).join('.');
/** "1.10" if `key` first appeared after the baseline release, else null. */
function sinceOf(key, lib) {
  const list = SINCE[lib];
  if (!list || !key) return null;
  if (list[0].keys.has(key)) return null;
  for (const { v, keys } of list.slice(1)) if (keys.has(key)) return minor(v);
  return minor(LIBS[lib].coords.split(':')[2]); // new in the current version
}
const sinceTag = (v, cls = 'tag since') => (v ? `<span class="${cls}" title="Added in version ${v} of ${'this library'}">Since ${v}</span>` : '');

function tags(x, { since = true } = {}) {
  const out = [];
  if (since && x.fq && x.lib) {
    const v = sinceOf(x.fq, x.lib);
    // A member of a new type is new too; only label it if it came later than its type.
    if (v && !(x.parent && sinceOf(x.parent, x.lib) === v)) out.push(sinceTag(v));
  }
  for (const e of x.experimental ?? []) out.push(`<span class="tag warn" title="Needs @OptIn(${esc(e)}::class)">Experimental</span>`);
  if (x.deprecated) out.push(`<span class="tag warn" title="${esc(x.deprecated)}">Deprecated</span>`);
  return out.join('');
}

const slugify = (s) => s.toLowerCase().replace(/<[^>]+>/g, '').replace(/&[a-z]+;/g, '').replace(/[^a-z0-9]+/g, '-').replace(/^-|-$/g, '');

/** Gives every h2/h3 an id and builds the side menu from them. */
function withToc(body) {
  const ids = new Set([...body.matchAll(/ id="([^"]+)"/g)].map((m) => m[1]));
  body = body.replace(/<(h[23])((?: [^>]*)?)>([\s\S]*?)<\/\1>/g, (whole, tag, attrs, inner) => {
    if (/ id="/.test(attrs)) return whole;
    let id = slugify(inner) || 'section', n = 2;
    while (ids.has(id)) id = `${slugify(inner)}-${n++}`;
    ids.add(id);
    return `<${tag}${attrs} id="${id}">${inner}</${tag}>`;
  });
  const items = [...body.matchAll(/<(h[23])([^>]*) id="([^"]+)"([^>]*)>([\s\S]*?)<\/\1>/g)]
    // h3s only for parameters and members; guide h3s are too fine-grained.
    .filter((m) => m[1] === 'h2' || /class="param"|data-toc=/.test(m[2] + m[4]) || /^<code>/.test(m[5]))
    .map((m) => {
      const label = (m[2] + m[4]).match(/data-toc="([^"]+)"/)?.[1] ?? m[5].replace(/<span class="(tag|label)[^"]*"[^>]*>.*?<\/span>/g, '').replace(/<[^>]+>/g, '').trim();
      return `<li class="${m[1]}"><a href="#${m[3]}">${label}</a></li>`;
    });
  if (items.length < 3) return { body, toc: '' };
  return { body, toc: `<aside class="toc"><details open><summary>On this page</summary><ul>${items.join('')}</ul></details></aside>` };
}

function layout(file, title, rawBody) {
  const L = makeLinker(file);
  const { body, toc } = withToc(rawBody);
  return `<!doctype html>
<html lang="en">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>${esc(title)} · M3 Compose Docs</title>
<link rel="preconnect" href="https://fonts.googleapis.com">
<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
<link rel="stylesheet" href="https://fonts.googleapis.com/css2?family=Inter:ital,opsz,wght@0,14..32,100..900;1,14..32,100..900&amp;family=Source+Code+Pro:ital,wght@0,200..900;1,200..900&amp;display=swap">
<link rel="stylesheet" href="${L.url('style.css')}">
</head>
<body>
<header><nav>
<a class="home" href="${L.url('index.html')}">M3 Compose Docs</a>
<a href="${L.url('index.html')}">Gallery</a>
<a href="${L.url('guides/index.html')}">Guides</a>
<a href="${L.url('screens/index.html')}">Screens</a>
<a href="${L.url('all.html')}">All APIs</a>
<div class="search"><input id="q" type="search" placeholder="Search (press /)" autocomplete="off" aria-label="Search the docs" data-root="${L.url('')}"><div id="results" hidden></div></div>
<span class="version">material3 ${esc(M3_VERSION)}</span>
</nav></header>
<div class="page${toc ? ' has-toc' : ''}">
${toc}
<main>
${body}
</main>
</div>
<script>
// Side menu: collapsed on narrow screens, open on wide ones.
const t = document.querySelector('.toc details');
if (t && matchMedia('(max-width: 1099px)').matches) t.open = false;
// Following a link to a closed parameter opens it.
const reveal = () => { const el = location.hash && document.getElementById(decodeURIComponent(location.hash.slice(1))); const d = el && el.closest('details.param'); if (d) { d.open = true; el.scrollIntoView(); } };
addEventListener('hashchange', reveal);
reveal();
</script>
<script src="${L.url('search.js')}" defer></script>
</body>
</html>
`;
}

const written = [];
function write(file, title, body) {
  const full = path.join(OUT, file);
  fs.mkdirSync(path.dirname(full), { recursive: true });
  fs.writeFileSync(full, layout(file, title, body));
  written.push(full);
  searchEntries.push(searchEntry(file, title, body));
}

/** One search entry per page: title, kind, headings and plain text. */
const searchEntries = [];
function searchEntry(file, title, body) {
  const plain = (h) => h.replace(/<(script|style)[\s\S]*?<\/\1>|<span class="label">[^<]*<\/span>/g, ' ')
    .replace(/<\/?(p|h\d|li|ul|ol|pre|div|figure|figcaption|details|summary|tr|td|th|table|br)\b[^>]*>/g, ' ')
    .replace(/<[^>]+>/g, '')
    .replace(/&lt;/g, '<').replace(/&gt;/g, '>').replace(/&quot;/g, '"').replace(/&#39;/g, "'").replace(/&amp;/g, '&')
    .replace(/\s+/g, ' ').trim();
  const kindText = body.match(/<p class="kind">([^<]*)/)?.[1]?.replace(/\s*·.*$/, '').trim();
  const hand = !/class="todo"/.test(body.slice(0, 3000));
  const k = file.startsWith('guides/') ? 'Guide'
    : file.startsWith('screens/') ? 'Screen'
    : !kindText ? 'Page'
    // Any page described by a file in content/components, even when it is an object too (NavDisplay).
    : hand && docFor.get(file.replace(/^api\/|\.html$/g, ''))?.file.includes('components') ? 'Component'
    : kindText;
  const h = [...body.matchAll(/<h[23][^>]*>([\s\S]*?)<\/h[23]>/g)].map((m) => plain(m[1])).join(' · ');
  // Drop the crumbs, the h1 and the kind line. Pages without hand-written text get a shorter text.
  const text = plain(body.replace(/<p class="crumbs">[\s\S]*?<\/p>|<h1>[\s\S]*?<\/h1>|<p class="kind">[\s\S]*?<\/p>/g, ' '));
  return { u: file.replace(/\\/g, '/'), t: title, k, h: h.slice(0, 1500), x: text.slice(0, hand ? 6000 : 600) };
}

/* ------------------------------------------------------------------ */
/* Signatures                                                         */
/* ------------------------------------------------------------------ */

function paramLine(p, d, L, href) {
  const name = href ? `<a class="pref" href="${href}">${esc(p.name)}</a>` : esc(p.name);
  return `${p.vararg ? '<span class="kw">vararg</span> ' : ''}${name}: ${L.code(p.type, d.refs)}${p.default != null ? ' = ' + L.code(p.default, d.refs) : ''}`;
}

function fnSignature(d, L, { name, paramHref } = {}) {
  const head = [];
  if (d.composable) head.push('<span class="kw">@Composable</span>');
  const recv = d.receiver ? L.code(d.receiver, d.refs) + '.' : '';
  const tp = d.typeParams?.length ? `&lt;${esc(d.typeParams.join(', '))}&gt; ` : '';
  const ps = d.params;
  const line = (p) => paramLine(p, d, L, paramHref?.[p.name]);
  const args = ps.length === 0 ? '()' : ps.length <= 2 && ps.every((p) => p.default == null && p.type.length < 30)
    ? `(${ps.map(line).join(', ')})`
    : `(\n${ps.map((p) => '    ' + line(p)).join(',\n')},\n)`;
  const ret = d.returns && d.returns !== 'Unit' ? ': ' + L.code(d.returns, d.refs) : '';
  head.push(`<span class="kw">fun</span> ${tp}${recv}${esc(name ?? d.name)}${args}${ret}`);
  return head.join('\n');
}

function propSignature(d, L) {
  const kw = d.const ? 'const val' : 'val';
  const recv = d.receiver ? L.code(d.receiver, d.refs) + '.' : '';
  const type = d.type ? ': ' + L.code(d.type, d.refs) : '';
  return `<span class="kw">${d.composable ? '@Composable ' : ''}${kw}</span> ${recv}${esc(d.name)}${type}`;
}

function typeSignature(e, L) {
  const t = e.type;
  const mods = (t.modifiers ?? []).filter((m) => m !== 'expect');
  const kw = t.kind === 'typealias' ? 'typealias' : t.kind === 'enum' ? 'enum class' : t.kind === 'annotation' ? 'annotation class' : t.kind;
  const tp = t.typeParams?.length ? `&lt;${esc(t.typeParams.join(', '))}&gt;` : '';
  let s = `<span class="kw">${[...mods, kw].join(' ')}</span> ${esc(t.name)}${tp}`;
  if (t.ctor?.length) s += `(\n${t.ctor.map((p) => '    ' + paramLine(p, t, L)).join(',\n')},\n)`;
  if (t.kind === 'typealias') s += ' = ' + L.code(t.type ?? '', t.refs);
  if (t.supertypes?.length) s += ' : ' + t.supertypes.map((st) => L.code(st, t.refs)).join(', ');
  return s;
}

function ownerLabel(d) {
  // "ButtonDefaults.shape", "Button", "RoundedCornerShape"
  if (!d.parent) return d.name;
  const p = byFq.get(d.parent)?.[0];
  return `${p ? ownerLabel(p) : d.parent.split('.').pop()}.${d.name}`;
}

/* ------------------------------------------------------------------ */
/* Pages                                                              */
/* ------------------------------------------------------------------ */

function libNote(e) {
  return LIBS[e.lib] === M3 ? '' : ` · from <code>${esc(LIBS[e.lib].coords)}</code>`;
}

function introBlock(doc, L, srcDecl) {
  if (doc?.intro) return L.md(doc.intro, { file: doc.file });
  const summary = srcDecl?.doc ? `<p class="source-doc">${L.kdoc(srcDecl.doc, srcDecl, { first: true })}</p>` : '';
  return `<p class="todo">No hand-written docs yet.</p>${summary}`;
}

/** One parameter: an h3 heading with a Required/Optional label, then the default and the text. */
function paramBlock(p, d, doc, L, id, formSince = null) {
  const label = (p.default == null ? '<span class="label">Required</span>' : '<span class="label">Optional</span>')
    // A parameter added later than its function gets its own label.
    + (() => { const v = sinceOf(`${d.fq}(${p.name}`, d.lib); return v && v !== sinceOf(d.fq, d.lib) && v !== formSince ? sinceTag(v, 'label since') : ''; })();
  // "## param content@Badge" applies to one function only; "## param content" to all.
  const own = doc?.param?.[`${p.name}@${d.name}`] ?? doc?.param?.[p.name];
  const text = own ? L.md(own, { file: doc.file })
    : d.paramDocs?.[p.name] ? `<p class="source-doc">${L.kdoc(d.paramDocs[p.name], d, { first: true })}</p>` : '<p class="todo">Not described.</p>';
  const def = p.default != null ? `<p class="default">Default: <code>${L.code(p.default, d.refs)}</code></p>` : '';
  return `<details class="param"><summary><h3 class="param" id="${id}" data-toc="${esc(p.name)}"><code><span class="pname">${esc(p.name)}</span>: ${L.code(p.type, d.refs)}</code>${label}</h3></summary>\n<div class="param-body">${def}${text}</div></details>`;
}

function functionPage(e) {
  const file = `api/${slugOf(e.fq)}.html`;
  const L = makeLinker(file);
  const doc = docFor.get(e.fq);
  const overloads = e.overloads.filter((d) => !d.deprecated);
  const shown = overloads.length ? overloads : e.overloads;
  const first = shown[0];

  // Family: a component doc can list variants (FilledTonalButton, ...) that share its parameters.
  // Parts (NavigationBarItem, Tab) are pieces used inside the main component.
  const partNames = [].concat(doc?.meta.parts ?? []);
  const memberNames = [].concat(doc?.meta.variants ?? [], partNames);
  const family = memberNames.length ? [doc.meta.api, ...memberNames].map((n) => resolveName(n).entity) : null;
  const main = family?.[0];
  const isVariant = main && main.fq !== e.fq;
  const isPart = isVariant && partNames.some((n) => resolveName(n).entity.fq === e.fq);
  const mainHref = isVariant ? L.toTarget({ entity: main }) : null;

  let b = `<p class="crumbs">${esc(first.pkg)}</p>
<h1>${esc(e.name)}${tags(e)}</h1>
<p class="kind">${e.composable ? 'Composable function' : 'Function'}${libNote(e)}</p>\n`;
  b += isPart
    ? `<p>A part of <a href="${mainHref}"><code>${esc(main.name)}</code></a>. See that page for an overview and examples.</p>`
    : isVariant
    ? `<p>One of the <a href="${mainHref}#family">${esc(doc.meta.familyTitle ?? main.name + ' family').toLowerCase()}</a>. It works like <a href="${mainHref}"><code>${esc(main.name)}</code></a>. Only the parameters that differ are described here.</p>`
    : introBlock(doc, L, first);
  if (isVariant && doc.variant?.[e.name]) b += L.md(doc.variant[e.name], { file: doc.file });

  // Where each parameter is described: here (#param-x), or on an earlier overload / the main component.
  const described = new Map(); // "name:type" -> href
  const usedIds = new Set();
  const mainParams = isVariant ? (main.overloads ?? main.factories ?? []).flatMap((d) => d.params) : [];
  // A new overload of an older function gets one label on its heading, not one per parameter.
  const sigSince = (d) => sinceOf(`${d.fq}{${d.params.map((p) => p.name).sort().join(',')}}`, d.lib);
  const someOld = shown.some((d) => !sigSince(d));
  shown.forEach((d, i) => {
    const formSince = someOld && shown.length > 1 && sigSince(d) !== sinceOf(d.fq, d.lib) ? sigSince(d) : null;
    const plan = d.params.map((p) => {
      const key = `${p.name}:${p.type}`;
      if (described.has(key)) return { p, href: described.get(key), where: 'above' };
      const m = mainParams.find((q) => q.name === p.name && q.type === p.type);
      // Same name and type as the main component = same use. Only the default may differ.
      if (m) return { p, href: `${mainHref}#param-${p.name}`, where: main.name, otherDefault: m.default !== p.default && p.default != null };
      let id = `param-${p.name}`;
      for (let n = 2; usedIds.has(id); n++) id = `param-${p.name}-${n}`;
      usedIds.add(id);
      described.set(key, `#${id}`);
      return { p, href: `#${id}`, id };
    });

    // Content can name each form: "form1: Basic | One-line description".
    let title = 'Parameters', desc = '';
    if (shown.length > 1) {
      const [t, ...rest] = (doc?.meta[`form${i + 1}`] ?? '').split('|');
      desc = rest.join('|').trim();
      if (t.trim()) title = esc(t.trim());
      else {
        const others = shown.filter((x) => x !== d);
        const unique = d.params.filter((p) => others.every((o) => !o.params.some((q) => q.name === p.name)));
        title = unique.length ? `With ${unique.map((p) => `<code>${esc(p.name)}</code>`).join(', ')}` : `Form ${i + 1}`;
      }
    }
    b += `\n<h2 id="${title === 'Parameters' ? 'parameters' : 'form-' + slugify(title)}">${title}${sinceTag(formSince)}${tags(d, { since: false })}</h2>\n`;
    if (desc) b += `<p>${L.md(desc, { inline: true, file: doc.file })}</p>`;
    const hrefs = Object.fromEntries(plan.map((x) => [x.p.name, x.href]));
    b += `<pre class="sig"><code>${fnSignature(d, L, { paramHref: hrefs })}</code></pre>\n`;
    for (const x of plan) if (x.id) b += paramBlock(x.p, d, doc, L, x.id, formSince) + '\n';
    const same = plan.filter((x) => !x.id);
    const diffDefaults = same.filter((x) => x.otherDefault);
    if (diffDefaults.length) {
      b += `<p>Defaults that differ from <a href="${mainHref}"><code>${esc(main.name)}</code></a>:</p>\n<ul>${diffDefaults.map((x) => `<li><a href="${x.href}"><code>${esc(x.p.name)}</code></a> = <code>${L.code(x.p.default, d.refs)}</code></li>`).join('')}</ul>\n`;
    }
    if (same.length) {
      const groups = new Map();
      for (const x of same) (groups.get(x.where) ?? groups.set(x.where, []).get(x.where)).push(x);
      for (const [where, xs] of groups) {
        const whereHtml = where === 'above' ? 'above' : `in <a href="${mainHref}"><code>${esc(where)}</code></a>`;
        b += `<p class="same">Same as ${whereHtml}: ${xs.map((x) => `<a href="${x.href}"><code>${esc(x.p.name)}</code></a>`).join(', ')}.</p>\n`;
      }
    }
  });

  if (!isVariant && doc?.end) b += '\n' + L.md(doc.end, { file: doc.file });

  if (family) {
    b += `\n<h2 id="family">${esc(doc.meta.familyTitle ?? 'Related functions')}</h2>\n<ul>`;
    for (const f of family) {
      b += `<li>${f.fq === e.fq ? `<strong><code>${esc(f.name)}</code></strong>` : `<a href="${L.toTarget({ entity: f })}"><code>${esc(f.name)}</code></a>`}</li>`;
    }
    b += '</ul>';
  }

  // Example screens that use this component (or its family).
  const usedIn = [...new Set((family ?? [e]).flatMap((f) => screensUsing.get(f.fq) ?? []))];
  if (usedIn.length) b += `
<h2 id="example-screens">Example screens</h2>
<ul>${usedIn.map((sc) => `<li><a href="${L.url('screens/' + sc.slug + '.html')}">${esc(sc.meta.title)}</a>: ${L.md(sc.meta.summary ?? '', { inline: true, file: sc.file })}</li>`).join('')}</ul>`;

  const defaults = resolveName(`${(main ?? e).name}Defaults`);
  if (defaults && pages.has(defaults.entity.fq)) b += `\n<h2 id="see-also">See also</h2>\n<ul><li><a href="${L.toTarget(defaults)}"><code>${esc(defaults.entity.name)}</code></a>: default values and helper functions for <code>${esc(e.name)}</code>.</li></ul>`;
  if (!doc && first.doc) b += `\n<details><summary>Library docs</summary>${L.kdoc(first.doc, first)}</details>`;
  // Extension functions are titled with their receiver: "Modifier.padding".
  const recv = shown.every((d) => d.receiver && d.receiver === first.receiver) ? first.receiver + "." : "";
  write(file, recv + e.name, b);
}

function propertyPage(e) {
  const file = `api/${slugOf(e.fq)}.html`;
  const L = makeLinker(file);
  const d = e.prop;
  const doc = docFor.get(e.fq);
  const b = `<p class="crumbs">${esc(d.pkg)}</p>
<h1>${esc(e.name)}${tags(e)}</h1>
<p class="kind">Top-level property${libNote(e)}</p>
${introBlock(doc, L, d)}
<pre class="sig"><code>${propSignature(d, L)}${d.value ? ' = ' + L.code(d.value, d.refs) : ''}</code></pre>`;
  write(file, e.name, b);
}

function listWithMore(items, limit = 25) {
  if (items.length <= limit) return `<ul>${items.join('')}</ul>`;
  return `<ul>${items.slice(0, limit).join('')}</ul><details><summary>${items.length - limit} more</summary><ul>${items.slice(limit).join('')}</ul></details>`;
}

function typePage(e) {
  const file = `api/${slugOf(e.fq)}.html`;
  const L = makeLinker(file);
  const t = e.type;
  const doc = docFor.get(e.fq);
  const kindWord = { class: 'Class', interface: 'Interface', object: 'Object', enum: 'Enum', typealias: 'Type alias', annotation: 'Annotation' }[t.kind];
  const mods = (t.modifiers ?? []).filter((m) => ['sealed', 'abstract', 'value', 'data', 'fun'].includes(m));
  let b = `<p class="crumbs">${esc(t.pkg)}</p>
<h1>${esc(e.name)}${tags(e)}</h1>
<p class="kind">${[...mods.map((m) => m[0].toUpperCase() + m.slice(1)), kindWord].join(' ').replace(/^(\w)(.*) (\w)/, (_, a, r, c) => a + r + ' ' + c.toLowerCase())}${libNote(e)}</p>
${introBlock(doc, L, t)}
<pre class="sig"><code>${typeSignature(e, L)}</code></pre>`;

  // Is a: walk supertypes.
  const chain = [];
  const walk = (x, depth) => {
    for (const st of x.supertypes ?? []) {
      const r = resolveRef(st.split('<')[0].trim(), x);
      const name = st.split('<')[0].trim();
      chain.push(`<li style="margin-left:${depth * 16}px">${r && pages.has(r.entity.fq) ? `<a href="${L.toTarget(r)}"><code>${esc(name)}</code></a>` : `<code>${esc(name)}</code>`}</li>`);
      if (r?.entity.kind === 'type' && depth < 6) walk(r.entity.type, depth + 1);
    }
  };
  walk(t, 0);
  if (chain.length) b += `\n<h2 id="is-a">Is a</h2>\n<ul class="plain">${chain.join('')}</ul>`;

  const subsOf = (fq) => (subtypes.get(fq) ?? []).map((x) => entities.get(x)).filter((s) => !s.deprecated)
    .sort((a, b) => b.primary - a.primary || a.name.localeCompare(b.name));
  const subs = subsOf(e.fq);
  if (subs.length) {
    // A tree: Shape > CornerBasedShape > RoundedCornerShape, CutCornerShape, ...
    const tree = (list, depth) => `<ul${depth ? '' : ' class="plain"'}>${list.map((s) => {
      const kids = depth < 4 ? subsOf(s.fq) : [];
      return `<li><a href="${L.toTarget({ entity: s })}"><code>${esc(s.name)}</code></a>${s.primary ? '' : ` <span class="muted">${esc(s.lib)}</span>`}${firstLine(s, L)}${kids.length ? tree(kids, depth + 1) : ''}</li>`;
    }).join('')}</ul>`;
    b += `\n<h2 id="kinds">Kinds of ${esc(e.name)}</h2>\n<p>Anywhere a <code>${esc(e.name)}</code> is expected, you can pass any of these.</p>${tree(subs, 0)}`;
  }

  // A function with the same name as the type (MaterialTheme { }): show its parameters.
  const composableFactories = e.factories.filter((f) => f.composable && !f.deprecated);
  if (composableFactories.length && doc) {
    const seen = new Set();
    composableFactories.forEach((d, i) => {
      const [t, ...rest] = (doc.meta[`form${i + 1}`] ?? "").split("|");
      const title = composableFactories.length > 1 && t.trim() ? esc(t.trim()) : `${esc(e.name)} { }`;
      b += `
<h2 id="form-${slugify(title)}">${title}${tags(d, { since: false })}</h2>
`;
      if (rest.length) b += `<p>${L.md(rest.join("|").trim(), { inline: true, file: doc.file })}</p>`;
      b += `<pre class="sig"><code>${fnSignature(d, L, { paramHref: Object.fromEntries(d.params.map((p) => [p.name, `#param-${p.name}`])) })}</code></pre>
`;
      for (const p of d.params) { if (seen.has(p.name)) continue; seen.add(p.name); b += paramBlock(p, d, doc, L, `param-${p.name}`) + '\n'; }
    });
    // Like a component page: the Longer Example and the family (NavDisplay is an object and a function).
    if (doc.end) b += '\n' + L.md(doc.end, { file: doc.file });
    const members = [].concat(doc.meta.variants ?? [], doc.meta.parts ?? []).map((n) => resolveName(n)).filter(Boolean);
    if (members.length) {
      b += `\n<h2 id="family">${esc(doc.meta.familyTitle ?? 'Related functions')}</h2>\n<ul><li><strong><code>${esc(e.name)}</code></strong></li>${members.map((t) => `<li><a href="${L.toTarget(t)}"><code>${esc(t.entity.name)}</code></a></li>`).join('')}</ul>`;
    }
  }

  // How to get one.
  const make = [];
  if (t.ctor && t.kind === 'class' && !(t.modifiers ?? []).includes('abstract') && !(t.modifiers ?? []).includes('sealed')) {
    make.push(`<li><code>${esc(e.name)}(${t.ctor.map((p) => esc(p.name)).join(', ')})</code> <span class="muted">constructor</span></li>`);
  }
  for (const f of e.factories.filter((f) => !f.deprecated)) {
    make.push(`<li><code>${esc(e.name)}(${f.params.map((p) => esc(p.name) + ': ' + L.code(p.type, f.refs)).join(', ')})</code></li>`);
  }
  // Grouped by owner: "ButtonDefaults: shape, squareShape, shapes()".
  const prod = (producers.get(e.fq) ?? []).filter((d) => !(d.kind === 'function' && !d.parent && d.fq === e.fq));
  const byOwner = new Map();
  for (const d of prod) {
    const owner = d.parent ? ownerLabel(byFq.get(d.parent)[0]) : '';
    (byOwner.get(owner) ?? byOwner.set(owner, { lib: d.lib, list: [] }).get(owner)).list.push(d);
  }
  const memberLink = (d) => {
    const href = L.hrefFq(d.fq);
    const label = d.kind === 'function' ? `${d.name}()` : d.name;
    const html = href ? `<a href="${href}"><code>${esc(label)}</code></a>` : `<code>${esc(label)}</code>`;
    return html + (d.experimental.length ? '<sup class="muted" title="Experimental">exp</sup>' : '');
  };
  const prodItems = [...byOwner.entries()]
    .sort(([a, x], [c, y]) => LIBS[y.lib].primary - LIBS[x.lib].primary || (a === '') - (c === '') || a.localeCompare(c))
    .map(([owner, { list }]) => {
      const seen = new Set();
      const uniq = list.filter((d) => !seen.has(d.name) && seen.add(d.name));
      if (!owner) return uniq.map((d) => `<li>${memberLink(d)}</li>`).join('');
      const ownerHref = L.hrefFq(list[0].parent);
      const ownerHtml = ownerHref ? `<a href="${ownerHref}"><code>${esc(owner)}</code></a>` : `<code>${esc(owner)}</code>`;
      return `<li>${ownerHtml}: ${uniq.map(memberLink).join(', ')}</li>`;
    });
  if (make.length || prodItems.length || subs.length) {
    b += `\n<h2 id="get">How to get one</h2>`;
    if (doc?.meta.get) b += L.md(doc.meta.get, { file: doc.file });
    if (make.length) b += `<h4>Create it</h4><ul>${make.join('')}</ul>`;
    if (prodItems.length) b += `<h4>Ready-made values and functions that return it</h4>${listWithMore(prodItems)}`;
    if (subs.length && t.kind !== 'class') b += `<p>Or create one of the <a href="#kinds">kinds listed above</a>.</p>`;
  }

  // Used by.
  const uses = usedBy.get(e.fq) ?? [];
  if (uses.length) {
    const groups = new Map();
    for (const u of uses) {
      const label = u.ctor ? u.decl.name : ownerLabel(u.decl);
      const g = groups.get(label) ?? groups.set(label, { decl: u.decl, params: new Set() }).get(label);
      g.params.add(u.param);
    }
    const items = [...groups.entries()]
      .sort(([a, x], [b2, y]) => LIBS[y.decl.lib].primary - LIBS[x.decl.lib].primary || (y.decl.composable && /^[A-Z]/.test(y.decl.name)) - (x.decl.composable && /^[A-Z]/.test(x.decl.name)) || a.localeCompare(b2))
      .map(([label, g]) => {
        const href = L.hrefFq(g.decl.fq);
        const ps = [...g.params].map((p) => (href && !g.decl.parent && g.decl.kind === 'function' ? `<a href="${href.split('#')[0]}#param-${p}">${esc(p)}</a>` : esc(p))).join(', ');
        return `<li>${href ? `<a href="${href}"><code>${esc(label)}</code></a>` : `<code>${esc(label)}</code>`} <span class="muted">(${ps})</span></li>`;
      });
    b += `\n<h2 id="used-by">Used by</h2>\n<p>Parameters that take a <code>${esc(e.name)}</code>.</p>${listWithMore(items, 30)}`;
  }

  // Members.
  const members = e.members.filter((m) => !m.deprecated);
  if (t.entries?.length) b += `\n<h2 id="values">Values</h2>\n<ul class="cols">${t.entries.map((n) => `<li><code>${esc(n)}</code></li>`).join('')}</ul>`;
  const props = members.filter((m) => m.kind === 'property');
  const fns = members.filter((m) => m.kind === 'function');
  const nested = members.filter((m) => TYPE_KINDS.has(m.kind));
  const memberBlock = (m, sig) => {
    const own = doc?.member?.[m.name];
    const text = own ? L.md(own, { file: doc.file }) : m.doc ? `<p class="source-doc">${L.kdoc(m.doc, m, { first: true })}</p>` : '';
    return `<h3 id="${esc(m.name)}"><code>${esc(m.name)}</code>${tags(m)}</h3>\n<pre class="sig"><code>${sig}</code></pre>\n${text}`;
  };
  const seenAnchors = new Set();
  const once = (m, html) => { if (seenAnchors.has(m.name)) return html.replace(/<h3 id="[^"]*">.*?<\/h3>\n/, ''); seenAnchors.add(m.name); return html; };
  if (props.length) b += `\n<h2 id="properties">Properties</h2>\n` + props.map((m) => once(m, memberBlock(m, propSignature(m, L)))).join('\n');
  if (fns.length) b += `\n<h2 id="functions">Functions</h2>\n` + fns.map((m) => once(m, memberBlock(m, fnSignature(m, L)))).join('\n');
  if (nested.length) b += `\n<h2 id="nested">Nested types</h2>\n<ul>${nested.map((m) => { const h = L.hrefFq(m.fq); return `<li>${h ? `<a href="${h}"><code>${esc(m.name)}</code></a>` : `<code>${esc(m.name)}</code>`}</li>`; }).join('')}</ul>`;
  if (!doc && t.doc) b += `\n<details><summary>Library docs</summary>${L.kdoc(t.doc, t)}</details>`;
  write(file, e.name, b);
}

function firstLine(e, L) {
  const doc = docFor.get(e.fq);
  if (doc?.meta.summary) return ' — ' + L.md(doc.meta.summary, { inline: true, file: doc.file });
  return '';
}

/* ------------------------------------------------------------------ */
/* Index pages                                                        */
/* ------------------------------------------------------------------ */

function galleryPage() {
  const file = 'index.html';
  const L = makeLinker(file);
  const cats = new Map();
  const foundation = new Map(); // "section: foundation": building blocks, listed without pictures
  for (const c of components) {
    const m = c.meta.section === 'foundation' ? foundation : cats;
    const cat = c.meta.category ?? 'Other';
    (m.get(cat) ?? m.set(cat, []).get(cat)).push(c);
  }
  let b = `<h1>Material 3 for Compose</h1>
<p class="lead">Every component, what each parameter does, and how the types connect.</p>
<p class="muted">For Compose Multiplatform <code>${esc(M3.coords)}</code>. Start with the <a href="guides/index.html">guides</a> if you are new.</p>
<p class="disclaimer"><strong>AI disclaimer:</strong> everything here, the text, examples, pictures and tools, was written with AI (Claude). It can contain mistakes, and is open to corrections and changes.</p>`;
  // Order from content/gallery.md: "# Section", "## Category", "- Title".
  const order = { Foundation: { cats: [], items: [] }, Material: { cats: [], items: [] } };
  {
    let sec = null;
    const text = fs.readFileSync(path.join(ROOT, 'content', 'gallery.md'), 'utf8').replace(/\r\n/g, '\n');
    for (const line of text.split('\n')) {
      let m;
      if ((m = line.match(/^# (.+)$/))) sec = order[m[1].trim()] ?? null;
      else if (sec && (m = line.match(/^## (.+)$/))) sec.cats.push(m[1].trim());
      else if (sec && (m = line.match(/^- (.+)$/))) sec.items.push(m[1].trim());
    }
    const known = new Set(components.map((c) => c.meta.title));
    for (const s of Object.values(order)) for (const t of s.items) if (!known.has(t)) console.warn(`  ! content/gallery.md: no page titled '${t}'`);
  }
  const rankIn = (list, x) => { const i = list.indexOf(x); return i < 0 ? 999 : i; };
  const sortCats = (m, sec) => [...m].sort((a, x) => rankIn(sec.cats, a[0]) - rankIn(sec.cats, x[0]) || a[0].localeCompare(x[0]));
  const sortItems = (list, sec) => list.sort((a, x) => rankIn(sec.items, a.meta.title) - rankIn(sec.items, x.meta.title) || a.meta.title.localeCompare(x.meta.title));

  if (foundation.size) {
    b += `\n<h2 id="foundation">Foundation</h2>\n<p>The building blocks: layouts, lists, images and plain text. They come from Compose Foundation and UI, work in any theme, and Material is built on them.</p>`;
    for (const [cat, list] of sortCats(foundation, order.Foundation)) {
      b += `\n<h3 id="foundation-${slugify(cat)}" data-toc="${esc(cat)}">${esc(cat)}</h3>\n<ul class="flist">`;
      for (const c of sortItems(list, order.Foundation)) {
        b += `<li><a href="${L.toTarget(resolveName(c.meta.api))}">${esc(c.meta.title)}</a> <span class="muted">${L.md(c.meta.summary ?? '', { inline: true, file: c.file })}</span></li>`;
      }
      b += '</ul>';
    }
  }
  b += `\n<h2 id="material">Material components</h2>\n<p>The Material 3 and Expressive components, with pictures.</p>`;
  for (const [cat, list] of sortCats(cats, order.Material)) {
    b += `\n<h3 id="material-${slugify(cat)}" data-toc="${esc(cat)}">${esc(cat)}</h3>\n<div class="gallery">`;
    for (const c of sortItems(list, order.Material)) {
      const t = resolveName(c.meta.api);
      const thumb = c.meta.thumb;
      const size = thumb && pngSize(path.join(ROOT, 'img', `${thumb}-light.png`));
      const img = thumb ? `<picture><source srcset="img/${thumb}-dark.png" media="(prefers-color-scheme: dark)"><img src="img/${thumb}-light.png" alt=""${size ? ` width="${size.w / 2}" height="${size.h / 2}"` : ''}></picture>` : '';
      b += `<a href="${L.toTarget(t)}"><div class="thumb">${img}</div><div class="name">${esc(c.meta.title)}</div><div class="desc">${L.md(c.meta.summary ?? '', { inline: true, file: c.file })}</div></a>`;
    }
    b += '</div>';
  }
  if (screens.length) {
    b += `\n<h2 id="screens">Screens</h2>\n<p>Complete example screens that put the components together, on a phone and on a wide window.</p>\n<div class="gallery">${screens.map((sc) => screenCard(sc, L)).join('')}</div>`;
  }
  const documented = new Set([...docFor.keys()]);
  const rest = [...entities.values()].filter((e) => e.primary && e.composable && !documented.has(e.fq) && !e.deprecated).sort((a, x) => a.name.localeCompare(x.name));
  if (rest.length) b += `\n<h2>Not written yet</h2>\n<p>These have generated pages with parameters, types and links, but no hand-written text or pictures yet.</p>\n<ul class="cols">${rest.map((e) => `<li><a href="${L.toTarget({ entity: e })}">${esc(e.name)}</a>${e.experimental.length ? ' <span class="muted">(exp.)</span>' : ''}</li>`).join('')}</ul>`;
  write(file, 'Gallery', b);
}

/** A gallery card for a screen, with its phone picture. */
function screenCard(sc, L) {
  const thumb = sc.meta.thumb;
  const size = thumb && pngSize(path.join(ROOT, 'img', `${thumb}-light.png`));
  const img = thumb ? `<picture><source srcset="${L.url(`img/${thumb}-dark.png`)}" media="(prefers-color-scheme: dark)"><img src="${L.url(`img/${thumb}-light.png`)}" alt=""${size ? ` width="${size.w / 2}" height="${size.h / 2}"` : ''}></picture>` : '';
  return `<a href="${L.url(`screens/${sc.slug}.html`)}"><div class="thumb">${img}</div><div class="name">${esc(sc.meta.title)}</div><div class="desc">${L.md(sc.meta.summary ?? '', { inline: true, file: sc.file })}</div></a>`;
}

/** content/screens/*.md: full example screens, with phone and wide pictures. */
function screenPages() {
  const file = 'screens/index.html';
  const L = makeLinker(file);
  write(file, 'Screens', `<h1>Screens</h1>
<p class="lead">Complete screens built only from the parts in these docs. Each one has a picture on a phone and on a wide window, and the full code.</p>
<div class="gallery">${screens.map((sc) => screenCard(sc, L)).join('')}</div>`);
  for (const sc of screens) {
    const f = `screens/${sc.slug}.html`;
    const SL = makeLinker(f);
    // "Built with" goes before the "## Full code" section, which is long.
    const cut = sc.intro.search(/^## Full code\s*$/m);
    const [head, tail] = cut >= 0 ? [sc.intro.slice(0, cut), sc.intro.slice(cut)] : [sc.intro, ''];
    let b = `<p class="crumbs"><a href="index.html">Screens</a></p>\n<h1>${esc(sc.meta.title)}</h1>\n${SL.md(head, { file: sc.file })}`;
    const uses = [].concat(sc.meta.uses ?? []).map((n) => resolveName(n));
    if (uses.length) {
      b += `\n<h2 id="built-with">Built with</h2>\n<ul class="cols">${uses.map((t) => `<li><a href="${SL.toTarget(t)}"><code>${esc(t.entity.name)}</code></a></li>`).join('')}</ul>`;
    }
    b += SL.md(tail, { file: sc.file });
    write(f, sc.meta.title, b);
  }
}

function guidesIndex() {
  const file = 'guides/index.html';
  const L = makeLinker(file);
  const list = guides.sort((a, b) => (Number(a.meta.order ?? 99) - Number(b.meta.order ?? 99)));
  const b = `<h1>Guides</h1>
<p class="lead">Topics that cut across many components.</p>
<ul>${list.map((g) => `<li><a href="${g.slug}.html">${esc(g.meta.title)}</a>${g.meta.summary ? ' — ' + L.md(g.meta.summary, { inline: true, file: g.file }) : ''}</li>`).join('')}</ul>`;
  write(file, 'Guides', b);
  for (const g of list) {
    const f = `guides/${g.slug}.html`;
    const GL = makeLinker(f);
    write(f, g.meta.title, `<p class="crumbs"><a href="index.html">Guides</a></p>\n<h1>${esc(g.meta.title)}</h1>\n${GL.md(g.intro, { file: g.file })}`);
  }
}

function allPage() {
  const file = 'all.html';
  const L = makeLinker(file);
  const list = [...pages].map((fq) => entities.get(fq)).filter((e) => !e.deprecated);
  const group = (title, xs) => `<h2>${title} <span class="muted">(${xs.length})</span></h2>\n<ul class="cols">${xs.sort((a, b) => a.name.localeCompare(b.name) || b.primary - a.primary).map((e) => `<li data-n="${esc(e.name.toLowerCase())}"><a href="${L.toTarget({ entity: e })}">${esc(e.name)}</a>${e.primary ? '' : ` <span class="muted">${esc(e.lib)}</span>`}</li>`).join('')}</ul>`;
  const b = `<h1>All APIs</h1>
<p>Everything in material3, plus the types from other Compose libraries that material3 uses.</p>
<input type="search" id="filter" placeholder="Filter by name" autocomplete="off">
${group('Components', list.filter((e) => e.composable && e.primary))}
${group('Types', list.filter((e) => e.kind === 'type'))}
${group('Functions', list.filter((e) => e.kind === 'function' && !(e.composable && e.primary)))}
${group('Values', list.filter((e) => e.kind === 'property'))}
<script>
const f = document.getElementById('filter');
f.addEventListener('input', () => {
  const q = f.value.trim().toLowerCase();
  for (const li of document.querySelectorAll('li[data-n]')) li.hidden = q && !li.dataset.n.includes(q);
});
</script>`;
  write(file, 'All APIs', b);
}

/* ------------------------------------------------------------------ */
/* Run                                                                */
/* ------------------------------------------------------------------ */

for (const f of fs.existsSync(path.join(OUT, 'api')) ? fs.readdirSync(path.join(OUT, 'api')) : []) fs.rmSync(path.join(OUT, 'api', f));
fs.mkdirSync(OUT, { recursive: true });
fs.copyFileSync(path.join(ROOT, 'style', 'site.css'), path.join(OUT, 'style.css'));
fs.copyFileSync(path.join(ROOT, 'style', 'search.js'), path.join(OUT, 'search.js'));
// Pictures are rendered into img/ (committed), so the site builds with Node only, no Java.
fs.cpSync(path.join(ROOT, 'img'), path.join(OUT, 'img'), { recursive: true });

let errors = 0;
for (const fq of pages) {
  const e = entities.get(fq);
  try {
    if (e.kind === 'type') typePage(e);
    else if (e.kind === 'function') functionPage(e);
    else propertyPage(e);
  } catch (err) {
    errors++;
    console.error(`! ${fq}: ${err.message}`);
  }
}
galleryPage();
guidesIndex();
screenPages();
allPage();

// Search index: a script, not JSON, so it also loads when the site is opened from disk (file://).
fs.writeFileSync(path.join(OUT, 'search-index.js'), 'window.SEARCH_INDEX = ' + JSON.stringify(searchEntries) + ';\n');

// Link check: every relative href/src must point to a file we wrote (or an image that exists).
const existing = new Set(written.map((f) => path.normalize(f)));
let broken = 0;
for (const f of written) {
  const html = fs.readFileSync(f, 'utf8');
  for (const m of html.matchAll(/(?:href|src|srcset)="([^"#]+)(?:#([^"]*))?"/g)) {
    const link = m[1];
    if (/^(https?:|mailto:)/.test(link)) continue;
    const abs = path.normalize(path.resolve(path.dirname(f), link));
    if (!existing.has(abs) && !fs.existsSync(abs)) {
      if (!/\.png$/.test(abs)) { broken++; if (broken <= 20) console.error(`broken link in ${path.relative(OUT, f)}: ${link}`); }
    }
  }
}
console.log(`Wrote ${written.length} pages (${pages.size} API pages, ${components.length} component docs, ${guides.length} guides, ${examples.size} examples).`);
if (broken || errors) {
  console.error(`${broken} broken links, ${errors} page errors.`);
  process.exit(1);
}
