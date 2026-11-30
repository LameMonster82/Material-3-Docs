// Site search. The index (search-index.js) holds the title, headings and text of every page.
// It is loaded with a <script> tag on first use, so search also works when the site is opened
// from disk (file://), where fetch() is blocked.
(() => {
  const input = document.getElementById('q');
  const box = document.getElementById('results');
  if (!input || !box) return;
  const root = input.dataset.root;
  let index = null, loading = null, active = -1;

  const load = () => loading ??= new Promise((ok, fail) => {
    const s = document.createElement('script');
    s.src = root + 'search-index.js';
    s.onload = () => {
      index = window.SEARCH_INDEX;
      // Lower-case copies for matching, made once.
      for (const p of index) { p.xl = p.x.toLowerCase(); p.hl = p.h.toLowerCase(); }
      ok();
    };
    s.onerror = fail;
    document.head.appendChild(s);
  });

  const esc = (s) => s.replace(/[&<>"]/g, (c) => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;' }[c]));
  const mark = (text, words) => {
    let out = esc(text);
    for (const w of words) out = out.replace(new RegExp(w.replace(/[.*+?^${}()|[\]\\]/g, '\\$&'), 'gi'), (m) => `<mark>${m}</mark>`);
    return out;
  };

  function score(p, words) {
    const t = p.t.toLowerCase();
    const q = words.join(' ');
    let s = 0;
    if (t === q) s += 1000;
    else if (t.startsWith(q) || t.endsWith('.' + q)) s += 300;
    else if (t.includes(q)) s += 150;
    for (const w of words) {
      let hit = false;
      if (t.includes(w)) { s += 40; hit = true; }
      if (p.hl.includes(w)) { s += 15; hit = true; }
      const n = p.xl.split(w).length - 1;
      if (n) { s += Math.min(n, 10); hit = true; }
      if (!hit) return 0; // every word must appear somewhere
    }
    return s + (p.k === 'Guide' ? 20 : p.k === 'Component' ? 15 : 0);
  }

  function snippet(p, words) {
    const i = Math.max(0, Math.min(...words.map((w) => { const j = p.xl.indexOf(w); return j < 0 ? Infinity : j; })));
    if (!isFinite(i)) return p.x.slice(0, 140);
    const start = Math.max(0, i - 50);
    return (start ? '…' : '') + p.x.slice(start, start + 160) + '…';
  }

  function render() {
    const words = input.value.toLowerCase().split(/\s+/).filter(Boolean);
    if (!words.length) { box.hidden = true; return; }
    if (!index) { box.hidden = false; box.innerHTML = '<p class="muted">Loading…</p>'; load().then(render); return; }
    const hits = index.map((p) => [score(p, words), p]).filter(([s]) => s > 0).sort((a, b) => b[0] - a[0]).slice(0, 30);
    active = hits.length ? 0 : -1;
    box.hidden = false;
    box.innerHTML = hits.length
      ? hits.map(([, p], i) => `<a class="hit${i === 0 ? ' active' : ''}" href="${root + p.u}"><span class="hit-title">${mark(p.t, words)}</span> <span class="muted">${esc(p.k)}</span><span class="hit-text">${mark(snippet(p, words), words)}</span></a>`).join('')
      : '<p class="muted">Nothing found.</p>';
  }

  input.addEventListener('input', render);
  input.addEventListener('focus', () => { load(); if (input.value) render(); });
  input.addEventListener('keydown', (e) => {
    const links = [...box.querySelectorAll('a.hit')];
    if (e.key === 'ArrowDown' || e.key === 'ArrowUp') {
      if (!links.length) return;
      e.preventDefault();
      links[active]?.classList.remove('active');
      active = (active + (e.key === 'ArrowDown' ? 1 : -1) + links.length) % links.length;
      links[active].classList.add('active');
      links[active].scrollIntoView({ block: 'nearest' });
    } else if (e.key === 'Enter' && links[active]) {
      location.href = links[active].href;
    } else if (e.key === 'Escape') {
      box.hidden = true; input.blur();
    }
  });
  document.addEventListener('click', (e) => { if (!e.target.closest('.search')) box.hidden = true; });
  // "/" focuses the search box, like on many docs sites.
  document.addEventListener('keydown', (e) => {
    if (e.key === '/' && document.activeElement !== input && !/INPUT|TEXTAREA/.test(document.activeElement.tagName)) { e.preventDefault(); input.focus(); }
  });
})();
