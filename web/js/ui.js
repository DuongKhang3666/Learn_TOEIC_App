// Shell helpers: top bar, navigation, tap-to-lookup sheet, tiny Markdown renderer.
import { esc, lookup, inAppExamples, S, save, newCard, speak, C } from './core.js';
import { ic, tile } from './icons.js';

// Icons in the shell (tabs, back button), same as the Android app.
const TAB_ICONS = { home: 'home', practice: 'practice', tests: 'exam', vocab: 'vocab', more: 'more' };
document.querySelectorAll('#tabs a').forEach((a) => a.insertAdjacentHTML('afterbegin', ic(TAB_ICONS[a.dataset.tab])));
document.getElementById('back').innerHTML = ic('arrow_back');

/** A tappable card: icon tile, title, optional subtitle, chevron. */
export const linkCard = (href, icon, tone, title, sub = '', extra = '') => `<a class="card link" href="${href}"><div class="row">${icon ? tile(icon, tone) : ''}
  <div class="grow"><b>${title}</b>${sub ? `<div class="small muted">${sub}</div>` : ''}</div>${extra}${ic('chevron_right', 'chev')}</div></a>`;
/** Tile with one or two characters instead of an icon (levels, topics). */
export const monoTile = (text, tone) => `<span class="tile mono t-${tone}">${esc(text)}</span>`;
export const TONES = ['blue', 'green', 'orange', 'purple', 'teal', 'red'];

// ------------------------------------------------------------ filter bar
/** Last pick per filter bar, so coming back to a page shows the same category (this visit only). */
export const picks = {};
/**
 * A row of category chips that stays under the top bar and scrolls sideways; shows one category of a long page at a time.
 * options: [{ key, label, count? }]. Clicking calls onPick(key) after storing it in picks[name].
 */
export function filterBar(name, options, current) {
  return `<div class="filters" data-filter="${name}">${options.map((o) => `<button class="chip ${String(o.key) === String(current) ? 'on' : ''}" data-key="${esc(o.key)}">${esc(o.label)}${o.count != null ? `<span class="n">${o.count}</span>` : ''}</button>`).join('')}</div>`;
}
export function bindFilter(root, name, onPick) {
  const bar = root.querySelector(`[data-filter="${name}"]`); if (!bar) return;
  bar.querySelector('.chip.on')?.scrollIntoView({ inline: 'center', block: 'nearest' });
  bar.querySelectorAll('.chip').forEach((b) => b.onclick = () => { picks[name] = b.dataset.key; onPick(b.dataset.key); window.scrollTo(0, 0); });
}
/** Shows [html] in the bottom sheet; tapping outside closes it. */
export function openSheet(html) {
  const sheet = document.getElementById('sheet');
  sheet.innerHTML = html; sheet.hidden = false; document.getElementById('scrim').hidden = false;
  sheet.querySelectorAll('[data-close]').forEach((b) => b.onclick = closeSheet);
  return sheet;
}
document.getElementById('scrim').onclick = () => closeSheet();
export { ic, tile };

export function go(path, replace = false) {
  const url = '#' + path;
  if (replace) location.replace(url); else location.hash = url;
}
export function ui({ title, back = false, tabs = true, tab = null }) {
  document.getElementById('title').textContent = title;
  document.getElementById('back').hidden = !back;
  document.getElementById('topright').textContent = '';
  document.body.classList.toggle('no-tabs', !tabs);
  document.querySelectorAll('#tabs a').forEach((a) => a.classList.toggle('on', a.dataset.tab === tab));
  closeSheet();
}
document.getElementById('back').onclick = () => history.length > 1 ? history.back() : go('/');

// ------------------------------------------------------------ lookup
export const wordsHtml = (text) => String(text ?? '').split(/([A-Za-z][A-Za-z'’-]*)/).map((part, i) => (i % 2 ? `<span class="word">${esc(part)}</span>` : esc(part))).join('');
export function bindLookup(root) {
  root.querySelectorAll('.word').forEach((el) => el.onclick = (e) => { e.stopPropagation(); showWord(el.textContent.replace(/[’'-]+$/, '')); });
}
export function showWord(word) {
  const v = lookup(word);
  const sheet = document.getElementById('sheet');
  if (!v) { sheet.innerHTML = `<p>Không có "<b>${esc(word)}</b>" trong kho từ vựng.</p><button class="btn block" data-close>Đóng</button>`; }
  else {
    const has = !!S.cards[v.id];
    sheet.innerHTML = wordCard(v) + `<button class="btn ${has ? '' : 'primary'} block" data-add ${has ? 'disabled' : ''}>${has ? 'Đã có trong flashcard' : 'Thêm vào flashcard'}</button>
      <a class="btn block" href="#/word/${v.id}">Xem chi tiết</a><button class="btn block" data-close>Đóng</button>`;
    sheet.querySelector('[data-add]').onclick = (e) => { S.cards[v.id] = newCard(); save(); e.target.disabled = true; e.target.textContent = 'Đã có trong flashcard'; e.target.classList.remove('primary'); };
  }
  sheet.hidden = false; document.getElementById('scrim').hidden = false;
  sheet.querySelector('[data-close]').onclick = closeSheet;
  sheet.querySelector('[data-say]')?.addEventListener('click', () => speak([{ text: v.word }]));
}
export function closeSheet() { const s = document.getElementById('sheet'); s.hidden = true; s.innerHTML = ''; document.getElementById('scrim').hidden = true; }
export function wordCard(v, full = false) {
  const ex = full ? inAppExamples(v.word) : [];
  return `<div class="row"><div class="grow"><span style="font-size:1.5rem;font-weight:700">${esc(v.word)}</span> <i class="muted">${esc(v.pos || '')}</i>
    <div class="muted small">${esc(v.ipaUs || v.ipaUk || '')}</div></div><button class="btn sm" data-say>${ic('volume')}Nghe</button></div>
    <p style="font-size:1.1rem;color:var(--brand)">${esc(v.meaningVi)}</p>
    ${v.definitionEn ? `<p><i>${esc(v.definitionEn)}</i></p>` : ''}
    ${v.exampleEn ? `<p>“${esc(v.exampleEn)}”</p>${v.exampleVi ? `<p class="small muted">${esc(v.exampleVi)}</p>` : ''}` : ''}
    ${(v.collocations || []).length ? `<p class="small"><b>Cụm từ:</b> ${esc(v.collocations.join(' · '))}</p>` : ''}
    ${full && (v.wordFamily || []).length ? `<p class="small"><b>Họ từ:</b> ${esc(v.wordFamily.join(', '))}</p>` : ''}
    ${full && (v.synonyms || []).length ? `<p class="small"><b>Đồng nghĩa:</b> ${esc(v.synonyms.join(', '))}</p>` : ''}
    ${ex.length ? `<h3 style="margin-top:12px">Gặp trong câu hỏi của app</h3>${ex.map((s) => `<p class="small">• ${esc(s)}</p>`).join('')}` : ''}`;
}

// ------------------------------------------------------------ markdown (headings, lists, tables, bold/italic, quotes, code)
export function md(src) {
  const inline = (s) => esc(s).replace(/`([^`]+)`/g, '<code>$1</code>').replace(/\*\*([^*]+)\*\*/g, '<b>$1</b>').replace(/(^|[^*])\*([^*]+)\*/g, '$1<i>$2</i>');
  const lines = src.replace(/\r/g, '').split('\n'); let out = ''; let i = 0;
  while (i < lines.length) {
    const l = lines[i];
    if (/^\s*\|/.test(l)) {
      const rows = []; while (i < lines.length && /^\s*\|/.test(lines[i])) rows.push(lines[i++]);
      const cells = (r) => r.trim().replace(/^\||\|$/g, '').split('|').map((c) => c.trim());
      const body = rows.filter((r) => !/^\s*\|?\s*:?-{2,}/.test(r));
      out += '<table>' + body.map((r, k) => '<tr>' + cells(r).map((c) => k === 0 ? `<th>${inline(c)}</th>` : `<td>${inline(c)}</td>`).join('') + '</tr>').join('') + '</table>';
      continue;
    }
    let m;
    if ((m = l.match(/^(#{1,3})\s+(.*)/))) out += `<h${m[1].length}>${inline(m[2])}</h${m[1].length}>`;
    else if (/^\s*[-*]\s+/.test(l)) { out += '<ul>'; while (i < lines.length && /^\s*[-*]\s+/.test(lines[i])) out += `<li>${inline(lines[i++].replace(/^\s*[-*]\s+/, ''))}</li>`; out += '</ul>'; continue; }
    else if (/^\s*\d+\.\s+/.test(l)) { out += '<ol>'; while (i < lines.length && /^\s*\d+\.\s+/.test(lines[i])) out += `<li>${inline(lines[i++].replace(/^\s*\d+\.\s+/, ''))}</li>`; out += '</ol>'; continue; }
    else if (/^>\s?/.test(l)) out += `<blockquote>${inline(l.replace(/^>\s?/, ''))}</blockquote>`;
    else if (l.trim()) out += `<p>${inline(l)}</p>`;
    i++;
  }
  return out;
}
export { C };
