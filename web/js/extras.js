// Extra practice (same as the Android app, GĐ14): fixed vocab quiz lessons, sentence builder, confusable words,
// find the error, Part 3 role play, my words, the in-app guide, XP levels, badges, retention and the review forecast.
import { C, S, save, esc, shuffle, speak, stopSpeech, logDay, addXp, DAY, startOfDay, newCard, firstAttempts } from './core.js';
import { ui, go, ic, tile, linkCard, filterBar, bindFilter, picks } from './ui.js';

const V = () => document.getElementById('view');
let topicName = (t) => t;
/** app.js passes its topic names in (avoids a circular import). */
export function setTopicNamer(fn) { topicName = fn; }

// ------------------------------------------------------------ content (confusables.json, errors.json, guide.json)
const X = { conf: null, errors: null, guide: null };
let loading = null;
export function loadExtras() {
  if (X.conf) return Promise.resolve();
  if (!loading) {
    const get = (f) => fetch('content/' + f).then((r) => { if (!r.ok) throw new Error(f); return r.json(); });
    loading = Promise.all([get('confusables.json'), get('errors.json'), get('guide.json')]).then(([a, b, c]) => { X.conf = a; X.errors = b; X.guide = c; });
  }
  return loading;
}
/** Runs a view once the extra content is there; shows a short wait the first time. */
function withExtras(fn) {
  return (...args) => {
    if (X.conf) return fn(...args);
    const hash = location.hash;
    V().innerHTML = '<p class="muted center pad">Đang tải…</p>';
    loadExtras().then(() => { if (location.hash === hash) fn(...args); })
      .catch((e) => { V().innerHTML = `<p class="bad pad center">Không tải được nội dung (${esc(e.message)}).</p>`; });
  };
}
export function confusablesFor(word) {
  const w = String(word).trim().toLowerCase();
  return (X.conf || []).filter((g) => g.words.some((x) => x.toLowerCase() === w));
}
/** Word detail: "Dễ nhầm với" links, added once the content has loaded. */
export function appendConfusables(container, word) {
  loadExtras().then(() => {
    const groups = confusablesFor(word); if (!groups.length || !container.isConnected) return;
    container.insertAdjacentHTML('beforeend', `<h2>Dễ nhầm với</h2>${groups.map((g) => linkCard(`#/confusable/${g.id}`, 'compare', 'orange', esc(g.words.join(' / ')), esc(g.summary))).join('')}`);
  }).catch(() => {});
}

// ------------------------------------------------------------ fixed sets: best score, pass at 70 %
export const PASS_PCT = 70; const SET_SIZE = 10;
const scoreOf = (id) => S.scores?.[id];
const pct = (s) => (s && s.total ? Math.floor(s.best * 100 / s.total) : 0);
const passed = (id) => { const s = scoreOf(id); return !!s && pct(s) >= PASS_PCT; };
function record(id, correct, total) {
  S.scores = S.scores || {};
  const old = S.scores[id];
  S.scores[id] = { best: Math.max(old?.best || 0, correct), total, attempts: (old?.attempts || 0) + 1, lastAt: Date.now() };
  logDay(total, correct, 0); addXp(5); save();
  return S.scores[id];
}
/** Sets of about 10; a short tail joins the previous set. */
export function chunk(items, size = SET_SIZE) {
  if (items.length <= size) return items.length ? [items] : [];
  const sets = []; for (let i = 0; i < items.length; i += size) sets.push(items.slice(i, i + size));
  if (sets.length > 1 && sets[sets.length - 1].length < size / 2) { const tail = sets.pop(); sets[sets.length - 1] = sets[sets.length - 1].concat(tail); }
  return sets;
}
const badge = (id) => { const s = scoreOf(id);
  return s ? `<span class="tag ${pct(s) >= PASS_PCT ? 'ok-tag' : 'warn-tag'}">${pct(s) >= PASS_PCT ? ic('check', 'inl') : ''}${pct(s)}%</span>` : '<span class="tag muted-tag">Chưa làm</span>'; };
const setRow = (href, icon, tone, title, sub, id, isNext) =>
  linkCard(href, icon, tone, title, (isNext ? '<b class="next-mark">Nên làm tiếp</b> · ' : '') + sub, badge(id)).replace('class="card link"', `class="card link${isNext ? ' next' : ''}"`);
const progressLine = (ids) => `<p class="small muted">Đã đạt ${ids.filter(passed).length}/${ids.length} bài · từ 70% là đạt</p>`;

function resultHtml(correct, total, id, nextHref) {
  const s = scoreOf(id); const p = total ? Math.floor(correct * 100 / total) : 0;
  return `<div class="card center pad"><div class="done-mark">${tile(p >= PASS_PCT ? 'trophy' : 'replay', p >= PASS_PCT ? 'green' : 'orange')}</div>
    <div class="big">${p}%</div><p>Đúng ${correct}/${total} câu</p>
    <p class="small muted">${pct(s) >= PASS_PCT ? 'Đạt' : 'Chưa đạt (cần 70%)'}. Điểm cao nhất: ${s.best}/${s.total}</p>
    ${nextHref ? `<a class="btn primary block" href="${nextHref}">Bài tiếp theo${ic('chevron_right', 'after')}</a>` : ''}
    <button class="btn block" id="retry">${ic('replay')}Làm lại</button><button class="btn block" id="done">Xong</button></div>`;
}
function bindResult(retry) {
  document.getElementById('retry').onclick = retry;
  document.getElementById('done').onclick = () => history.back();
}
const say = (text) => { try { speak([{ text }]); } catch { /* iOS needs a tap first */ } };
const progressBar = (i, n) => `<div class="progress"><i style="width:${Math.round(100 * i / n)}%"></i></div><p class="small muted">Câu ${i + 1}/${n}</p>`;

/**
 * Multiple choice run: questions = [{ prompt (html), options: [text], answer, feedback: [text], sayText, onShow }].
 * At the end the result is saved under setId.
 */
function runChoice(questions, setId, nextHref, again) {
  let i = 0, picked = null, correct = 0;
  const draw = () => {
    if (i >= questions.length) { record(setId, correct, questions.length); V().innerHTML = resultHtml(correct, questions.length, setId, nextHref); bindResult(again); return; }
    const q = questions[i];
    V().innerHTML = progressBar(i, questions.length) + `<div class="card prompt">${q.prompt}</div>` +
      q.options.map((o, k) => `<button class="opt ${picked == null ? '' : k === q.answer ? 'right' : k === picked ? 'wrong' : 'dim'}" data-k="${k}" ${picked != null ? 'disabled' : ''}><span>${esc(o)}</span></button>`).join('') +
      (picked == null ? '' : `<div class="expl"><span class="${picked === q.answer ? 'verdict-ok' : 'verdict-bad'}">${picked === q.answer ? 'Đúng' : 'Sai'}</span>${q.feedback.filter(Boolean).map((f) => `<div>${esc(f)}</div>`).join('')}</div>
        <div class="pager"><button class="btn" id="say">${ic('volume')}Nghe</button><button class="btn primary" id="next">Câu tiếp${ic('chevron_right', 'after')}</button></div>`);
    V().querySelectorAll('[data-say]').forEach((b) => b.onclick = () => say(b.dataset.say));
    V().querySelectorAll('.opt').forEach((b) => b.onclick = () => {
      if (picked != null) return; picked = +b.dataset.k; if (picked === q.answer) correct++;
      navigator.vibrate?.(picked === q.answer ? 15 : [30, 40, 30]); if (q.sayText) say(q.sayText); draw();
    });
    document.getElementById('say')?.addEventListener('click', () => say(q.sayText || ''));
    document.getElementById('next')?.addEventListener('click', () => { i++; picked = null; draw(); window.scrollTo(0, 0); if (questions[i]?.onShow) questions[i].onShow(); });
  };
  draw(); questions[0]?.onShow?.();
}

// ------------------------------------------------------------ confusable words
const confusables = withExtras(() => {
  ui({ title: 'Từ dễ nhầm', back: true, tab: 'practice' });
  const levels = [...new Set(X.conf.map((g) => g.level))].sort();
  const cur = picks.conf || 'all';
  const list = cur === 'all' ? X.conf : X.conf.filter((g) => String(g.level) === cur);
  const ids = list.map((g) => 'cf:' + g.id); const next = ids.find((id) => !passed(id));
  V().innerHTML = filterBar('conf', [{ key: 'all', label: 'Tất cả', count: X.conf.length }, ...levels.map((l) => ({ key: String(l), label: `Cấp ${l}`, count: X.conf.filter((g) => g.level === l).length }))], cur) +
    `<p class="small muted">${X.conf.length} nhóm từ hay nhầm trong Part 5, 6</p>${progressLine(ids)}` +
    list.map((g) => setRow(`#/confusable/${g.id}`, 'compare', 'orange', esc(g.words.join(' / ')), esc(g.summary), 'cf:' + g.id, 'cf:' + g.id === next)).join('');
  bindFilter(V(), 'conf', confusables);
});
const bold = (text, word) => esc(text).replace(new RegExp(word.replace(/[.*+?^${}()|[\]\\]/g, '\\$&'), 'gi'), (m) => `<b>${m}</b>`);
const confusable = withExtras((id) => {
  const g = X.conf.find((x) => x.id === id); if (!g) return go('/confusables', true);
  ui({ title: g.words.join(' / '), back: true, tab: 'practice' });
  V().innerHTML = `<p>${esc(g.summary)}</p>` + g.notes.map((n) => `<div class="card"><div class="row"><b class="grow" style="font-size:1.3rem">${esc(n.word)}</b>
      <button class="btn sm icon-only" data-say="${esc(n.word)}" aria-label="Nghe">${ic('volume')}</button></div><p>${esc(n.usage)}</p>
      ${n.examples.map((e) => `<div class="line"><div class="grow">${bold(e.en, n.word)}<div class="small muted"><i>${esc(e.vi)}</i></div></div><button class="btn sm icon-only" data-say="${esc(e.en)}" aria-label="Nghe">${ic('volume')}</button></div>`).join('')}</div>`).join('') +
    `<a class="btn primary block" href="#/confusable/${g.id}/practice">${ic('quiz')}Luyện tập (${g.fills.length} câu)</a>
    ${g.grammarId && C.grammar.some((x) => x.id === g.grammarId) ? `<a class="btn block" href="#/grammar/${g.grammarId}">${ic('school')}Xem bài ngữ pháp liên quan</a>` : ''}`;
  V().querySelectorAll('[data-say]').forEach((b) => b.onclick = () => say(b.dataset.say));
});
const confusablePractice = withExtras((id) => {
  const i = X.conf.findIndex((x) => x.id === id); const g = X.conf[i]; if (!g) return go('/confusables', true);
  ui({ title: g.words.join(' / '), back: true, tabs: false });
  const full = (f) => f.sentence.replace('___', f.answer);
  const qs = shuffle(g.fills).map((f) => { const options = shuffle(g.words);
    return { prompt: `<p class="stem">${esc(f.sentence).replace('___', '<b class="blank">_____</b>')}</p>`, options, answer: options.indexOf(f.answer), feedback: [full(f), f.vi], sayText: full(f) }; });
  const next = X.conf[i + 1];
  runChoice(qs, 'cf:' + g.id, next ? `#/confusable/${next.id}` : null, () => confusablePractice(id));
});

// ------------------------------------------------------------ find the error
const errorTopics = () => { const m = new Map(); for (const e of X.errors) { if (!m.has(e.topic)) m.set(e.topic, { id: e.topic, name: e.topicName, grammarId: e.grammarId, n: 0 }); m.get(e.topic).n++; } return [...m.values()]; };
const errors = withExtras(() => {
  ui({ title: 'Tìm chỗ sai', back: true, tab: 'practice' });
  const topics = errorTopics(); const ids = topics.map((t) => 'er:' + t.id); const next = ids.find((id) => !passed(id));
  V().innerHTML = `<p class="small muted">${X.errors.length} câu, chạm vào từ dùng sai</p>${progressLine(ids)}` +
    topics.map((t) => setRow(`#/errors/${t.id}`, 'spellcheck', 'red', esc(t.name), `${t.n} câu`, 'er:' + t.id, 'er:' + t.id === next)).join('');
});
const errorSet = withExtras((topic) => {
  const topics = errorTopics(); const k = topics.findIndex((t) => t.id === topic); const t = topics[k]; if (!t) return go('/errors', true);
  ui({ title: t.name, back: true, tabs: false });
  const items = shuffle(X.errors.filter((e) => e.topic === topic));
  let i = 0, tapped = null, correct = 0;
  const nextT = topics[k + 1];
  const draw = () => {
    if (i >= items.length) {
      record('er:' + topic, correct, items.length);
      V().innerHTML = resultHtml(correct, items.length, 'er:' + topic, nextT ? `#/errors/${nextT.id}` : null) +
        (C.grammar.some((x) => x.id === t.grammarId) ? `<a class="btn block" href="#/grammar/${t.grammarId}">${ic('school')}Xem bài ngữ pháp liên quan</a>` : '');
      bindResult(() => errorSet(topic)); return;
    }
    const e = items[i]; const right = tapped != null && e.wrong.includes(tapped);
    V().innerHTML = progressBar(i, items.length) + '<p class="small muted">Chạm vào từ dùng sai trong câu.</p>' +
      `<div class="tokens">${e.tokens.map((w, k2) => `<button class="tok ${tapped == null ? '' : e.wrong.includes(k2) ? 'wrong' : k2 === tapped ? 'missed' : ''}" data-k="${k2}" ${tapped != null ? 'disabled' : ''}>${esc(w)}</button>`).join('')}</div>` +
      (tapped == null ? '' : `<div class="expl"><span class="${right ? 'verdict-ok' : 'verdict-bad'}">${right ? 'Đúng' : 'Sai'}</span><div><b>Câu đúng:</b> ${esc(e.correct)}</div><div class="muted">${esc(e.vi)}</div><div>${esc(e.reason)}</div></div>
        <div class="pager"><button class="btn" id="say">${ic('volume')}Nghe</button><button class="btn primary" id="next">Câu tiếp${ic('chevron_right', 'after')}</button></div>`);
    V().querySelectorAll('.tok').forEach((b) => b.onclick = () => {
      if (tapped != null) return; tapped = +b.dataset.k; if (e.wrong.includes(tapped)) correct++;
      navigator.vibrate?.(e.wrong.includes(tapped) ? 15 : [30, 40, 30]); say(e.correct); draw();
    });
    document.getElementById('say')?.addEventListener('click', () => say(e.correct));
    document.getElementById('next')?.addEventListener('click', () => { i++; tapped = null; draw(); window.scrollTo(0, 0); });
  };
  draw();
});

// ------------------------------------------------------------ vocab quiz lessons + sentence builder (same order as Android)
const SPACE = /\s+/;
const usableForBuilder = (v) => v.exampleEn && v.exampleVi && (() => { const n = v.exampleEn.trim().split(SPACE).length; return n >= 5 && n <= 14; })();
const cmp = (a, b) => (a < b ? -1 : a > b ? 1 : 0);
function lessonWords(kind) {
  return C.vocab.filter((v) => v.topic !== 'mine' && (kind !== 'sb' || usableForBuilder(v)))
    .sort((a, b) => (a.level || 0) - (b.level || 0) || cmp(a.word.toLowerCase(), b.word.toLowerCase()) || cmp(a.id, b.id));
}
const lessonsOf = (kind, topic, level) => chunk(lessonWords(kind).filter((v) => v.topic === topic && (v.level || 0) === level));
const lessonId = (kind, topic, level, i) => `${kind}:${topic}:${level}:${i + 1}`;
const MODES = [['MIXED', 'Trộn'], ['MEANING', 'Chọn nghĩa'], ['WORD', 'Chọn từ'], ['LISTEN', 'Nghe chọn từ']];

function lessons(kind) {
  const quiz = kind === 'vq';
  ui({ title: quiz ? 'Trắc nghiệm từ' : 'Ghép câu', back: true, tab: 'practice' });
  const words = lessonWords(kind);
  const counts = {}; for (const v of words) counts[v.topic] = (counts[v.topic] || 0) + 1;
  const topics = Object.keys(counts).sort((a, b) => counts[b] - counts[a]);
  const tKey = 'lessons-' + kind; const topic = topics.includes(picks[tKey]) ? picks[tKey] : topics[0];
  const levels = [...new Set(words.filter((v) => v.topic === topic).map((v) => v.level || 0))].sort((a, b) => a - b);
  const lKey = tKey + '-level'; const level = levels.includes(+picks[lKey]) ? +picks[lKey] : levels[0];
  const mode = picks.quizMode || 'MIXED';
  const list = lessonsOf(kind, topic, level); const ids = list.map((_, i) => lessonId(kind, topic, level, i)); const next = ids.find((id) => !passed(id));
  V().innerHTML = filterBar(tKey, topics.map((t) => ({ key: t, label: topicName(t), count: counts[t] })), topic) +
    `<p class="small muted">${quiz ? 'Bài 10 từ theo chủ đề' : 'Chạm các từ để ghép thành câu'} · từ 70% là đạt</p>
    ${levels.length > 1 ? `<div class="chips">${levels.map((l) => `<button class="chip ${l === level ? 'on' : ''}" data-l="${l}">Cấp ${l}</button>`).join('')}</div>` : ''}
    ${quiz ? `<div class="chips">${MODES.map(([k, l]) => `<button class="chip ${k === mode ? 'on' : ''}" data-m="${k}">${l}</button>`).join('')}</div>` : ''}
    ${progressLine(ids)}` +
    list.map((ws, i) => setRow(quiz ? `#/quiz/${topic}/${level}/${i}/${mode}` : `#/builder/${topic}/${level}/${i}`, quiz ? 'quiz' : 'puzzle', quiz ? 'blue' : 'green',
      `Bài ${i + 1}`, `${esc(ws[0].word)} … ${esc(ws[ws.length - 1].word)}`, ids[i], ids[i] === next)).join('');
  bindFilter(V(), tKey, () => { delete picks[lKey]; lessons(kind); });
  V().querySelectorAll('[data-l]').forEach((b) => b.onclick = () => { picks[lKey] = b.dataset.l; lessons(kind); });
  V().querySelectorAll('[data-m]').forEach((b) => b.onclick = () => { picks.quizMode = b.dataset.m; lessons(kind); });
}

function vocabQuiz(topic, level, index, mode) {
  level = +level; index = +index;
  ui({ title: `Trắc nghiệm từ · Bài ${index + 1}`, back: true, tabs: false });
  const all = lessonsOf('vq', topic, level); const lesson = all[index]; if (!lesson) return go('/lessons/vq', true);
  const topicWords = lessonWords('vq').filter((v) => v.topic === topic);
  const pool = topicWords.length >= 8 ? topicWords : lessonWords('vq');
  const types = ['MEANING', 'WORD', 'LISTEN'];
  const qs = shuffle(lesson).map((w) => {
    const type = mode === 'MIXED' ? types[Math.floor(Math.random() * 3)] : mode;
    const seen = new Set(); const others = [];
    for (const v of shuffle(pool)) { if (others.length >= 3) break;
      const key = type === 'MEANING' ? v.meaningVi : v.word.toLowerCase();
      if (v.id === w.id || v.word.toLowerCase() === w.word.toLowerCase() || v.meaningVi === w.meaningVi || seen.has(key)) continue; seen.add(key); others.push(v); }
    const opts = shuffle([...others, w]);
    const prompt = type === 'MEANING' ? `<div class="small muted">Nghĩa của từ này là gì?</div><div class="w">${esc(w.word)}</div><div class="muted">${esc(w.ipaUs || '')} · ${esc(w.pos || '')}</div>`
      : type === 'WORD' ? `<div class="small muted">Từ nào có nghĩa này?</div><div class="w2">${esc(w.meaningVi)}</div>`
        : `<div class="small muted">Nghe rồi chọn từ đúng</div><button class="btn primary" data-say="${esc(w.word)}">${ic('volume')}Nghe</button>`;
    return { prompt, options: opts.map((o) => (type === 'MEANING' ? o.meaningVi : o.word)), answer: opts.indexOf(w),
      feedback: [`${w.word} ${w.ipaUs || ''} (${w.pos || ''}): ${w.meaningVi}`, w.exampleEn, w.exampleVi], sayText: type === 'WORD' ? w.word : w.exampleEn || w.word,
      onShow: type === 'WORD' ? null : () => say(w.word) };
  });
  runChoice(qs, lessonId('vq', topic, level, index), all[index + 1] ? `#/quiz/${topic}/${level}/${index + 1}/${mode}` : null, () => vocabQuiz(topic, level, index, mode));
}

function builder(topic, level, index) {
  level = +level; index = +index;
  ui({ title: `Ghép câu · Bài ${index + 1}`, back: true, tabs: false });
  const all = lessonsOf('sb', topic, level); const lesson = all[index]; if (!lesson) return go('/lessons/sb', true);
  const items = shuffle(lesson).map((v) => { const words = v.exampleEn.trim().split(SPACE); let tiles = shuffle(words);
    for (let t = 0; t < 10 && tiles.join(' ') === words.join(' ') && new Set(words).size > 1; t++) tiles = shuffle(words);
    return { en: v.exampleEn.trim(), vi: v.exampleVi, words, tiles }; });
  const setId = lessonId('sb', topic, level, index); const nextHref = all[index + 1] ? `#/builder/${topic}/${level}/${index + 1}` : null;
  let i = 0, placed = [], checked = false, right = false, correct = 0;
  const draw = () => {
    if (i >= items.length) { record(setId, correct, items.length); V().innerHTML = resultHtml(correct, items.length, setId, nextHref); bindResult(() => builder(topic, level, index)); return; }
    const it = items[i];
    V().innerHTML = progressBar(i, items.length) + `<p class="small muted">Ghép câu tiếng Anh có nghĩa:</p><p class="stem">${esc(it.vi)}</p>
      <div class="answer-area ${checked ? (right ? 'right' : 'wrong') : ''}">${placed.map((k) => `<button class="tok on" data-out="${k}" ${checked ? 'disabled' : ''}>${esc(it.tiles[k])}</button>`).join('')}</div>
      <div class="tokens">${it.tiles.map((w, k) => `<button class="tok ${placed.includes(k) ? 'used' : ''}" data-in="${k}" ${placed.includes(k) || checked ? 'disabled' : ''}>${esc(w)}</button>`).join('')}</div>` +
      (!checked ? `<div class="pager"><button class="btn" id="clear" ${placed.length ? '' : 'disabled'}>Xoá hết</button><button class="btn primary" id="check" ${placed.length === it.tiles.length ? '' : 'disabled'}>${ic('check')}Kiểm tra</button></div>`
        : `<div class="expl"><span class="${right ? 'verdict-ok' : 'verdict-bad'}">${right ? 'Đúng' : 'Sai'}</span><div><b>Câu đúng:</b> ${esc(it.en)}</div></div>
        <div class="pager"><button class="btn" id="say">${ic('volume')}Nghe</button><button class="btn primary" id="next">Câu tiếp${ic('chevron_right', 'after')}</button></div>`);
    V().querySelectorAll('[data-in]').forEach((b) => b.onclick = () => { placed.push(+b.dataset.in); draw(); });
    V().querySelectorAll('[data-out]').forEach((b) => b.onclick = () => { placed = placed.filter((k) => k !== +b.dataset.out); draw(); });
    document.getElementById('clear')?.addEventListener('click', () => { placed = []; draw(); });
    document.getElementById('check')?.addEventListener('click', () => {
      checked = true; right = placed.map((k) => it.tiles[k]).join(' ') === it.words.join(' '); if (right) correct++;
      navigator.vibrate?.(right ? 15 : [30, 40, 30]); say(it.en); draw();
    });
    document.getElementById('say')?.addEventListener('click', () => say(it.en));
    document.getElementById('next')?.addEventListener('click', () => { i++; placed = []; checked = false; right = false; draw(); window.scrollTo(0, 0); });
  };
  draw();
}

// ------------------------------------------------------------ Part 3 role play
function roleLines(g) {
  const vi = (g.translationVi || '').split('\n').filter((l) => l.trim());
  if (!g.transcript?.length || vi.length !== g.transcript.length) return null;
  return g.transcript.map((t, i) => ({ speaker: t.speaker, accent: t.accent, en: t.text, vi: vi[i].replace(/^\s*[A-Za-z0-9]{1,3}\s*:\s*/, '') }));
}
const speakerName = (sp) => (/^W/i.test(sp) ? 'Người nói nữ' : /^M/i.test(sp) ? 'Người nói nam' : 'Người nói ' + sp) + (sp.length > 1 && /^[WM]/i.test(sp) ? ' ' + sp.slice(1) : '');
const genderOf = (sp) => (/^W/i.test(sp) ? 'F' : 'M');
function roleplayList() {
  ui({ title: 'Đóng vai', back: true, tab: 'practice' });
  const groups = C.groups.filter((g) => g.part === 3 && !g.usage && roleLines(g));
  const counts = {}; for (const g of groups) counts[g.topic] = (counts[g.topic] || 0) + 1;
  const bucket = (g) => (counts[g.topic] < 5 ? 'other' : g.topic); // topics with only a few conversations share one chip
  const topics = [...new Set(groups.map(bucket))].sort((a, b) => (a === 'other') - (b === 'other') || counts[b] - counts[a]);
  const cur = topics.includes(picks.roleplay) ? picks.roleplay : topics[0];
  V().innerHTML = filterBar('roleplay', topics.map((t) => ({ key: t, label: t === 'other' ? 'Chủ đề khác' : topicName(t), count: groups.filter((g) => bucket(g) === t).length })), cur) +
    '<p class="small muted">Nói phần của bạn trong hội thoại Part 3. Người kia do app đọc.</p>' +
    groups.filter((g) => bucket(g) === cur).map((g) => linkCard(`#/roleplay/${g.id}`, 'forum', 'orange', esc(g.transcript[0].text.slice(0, 90)), `${g.transcript.length} câu thoại`)).join('');
  bindFilter(V(), 'roleplay', roleplayList);
}
function roleplay(id) {
  const g = C.groupById.get(id); const lines = g && roleLines(g); if (!lines) return go('/roleplay', true);
  ui({ title: 'Đóng vai', back: true, tabs: false });
  const speakers = [...new Set(lines.map((l) => l.speaker))];
  let me = null, shown = 0, revealed = false, playing = false, finished = false;
  const play = (l, then) => { playing = true; draw(); speak([{ text: l.en, accent: l.accent, gender: genderOf(l.speaker) }], { onEnd: () => { playing = false; then?.(); draw(); } }); };
  const advance = () => {
    if (playing || finished) return;
    if (shown >= lines.length) { finished = true; revealed = true; draw(); return; }
    shown++; revealed = false; const l = lines[shown - 1];
    if (l.speaker !== me) play(l, advance); else draw();
  };
  const start = (sp) => { stopSpeech(); me = sp; shown = 0; revealed = false; playing = false; finished = false; advance(); };
  const draw = () => {
    if (!me) {
      V().innerHTML = '<h2>Bạn muốn đóng vai ai?</h2>' + speakers.map((sp) => `<button class="btn primary block" data-sp="${esc(sp)}">${esc(speakerName(sp))}</button>`).join('');
      V().querySelectorAll('[data-sp]').forEach((b) => b.onclick = () => start(b.dataset.sp)); return;
    }
    const cur = lines[shown - 1]; const myTurn = !finished && cur?.speaker === me;
    V().innerHTML = `<div class="chat">${lines.slice(0, shown).map((l, k) => { const mine = l.speaker === me; const hidden = mine && k === shown - 1 && !revealed && !finished;
      return `<div class="bubble ${mine ? 'mine' : ''}"><div class="row small"><b class="grow">${esc(speakerName(l.speaker))}</b>${hidden ? '' : `<button class="btn sm icon-only" data-line="${k}" aria-label="Nghe">${ic('volume')}</button>`}</div>
        ${hidden ? '' : `<div>${esc(l.en)}</div>`}<div class="small muted"><i>${esc(l.vi)}</i></div></div>`; }).join('')}</div>` +
      (finished ? `<p>Hết hội thoại. Bạn có thể đổi vai để luyện phần còn lại.</p><div class="pager"><button class="btn" id="again">${ic('replay')}Làm lại</button><button class="btn primary" id="swap">Đổi vai</button></div>`
        : myTurn ? `<p class="small" style="color:var(--brand)"><b>Đến lượt bạn. Nói câu có nghĩa trên bằng tiếng Anh.</b></p><div class="pager">
          ${revealed ? `<button class="btn" id="listen" ${playing ? 'disabled' : ''}>${ic('volume')}Nghe mẫu</button>` : '<button class="btn" id="reveal">Hiện câu tiếng Anh</button>'}
          <button class="btn primary" id="next" ${playing ? 'disabled' : ''}>Tiếp${ic('chevron_right', 'after')}</button></div>` : '');
    V().lastElementChild?.scrollIntoView?.({ block: 'end', behavior: 'smooth' });
    V().querySelectorAll('[data-line]').forEach((b) => b.onclick = () => { const l = lines[+b.dataset.line]; speak([{ text: l.en, accent: l.accent, gender: genderOf(l.speaker) }]); });
    document.getElementById('reveal')?.addEventListener('click', () => { revealed = true; draw(); });
    document.getElementById('listen')?.addEventListener('click', () => play(cur));
    document.getElementById('next')?.addEventListener('click', advance);
    document.getElementById('again')?.addEventListener('click', () => start(me));
    document.getElementById('swap')?.addEventListener('click', () => start(speakers.find((s) => s !== me) || me));
  };
  draw();
}

// ------------------------------------------------------------ my words (kept in the backup with the rest of S)
/** Adds the learner's own words to the word list after the content loads. */
export function mergeMyWords() {
  for (const v of S.myWords || []) if (!C.vocabById.has(v.id)) { C.vocab.push(v); C.vocabById.set(v.id, v); }
}
function myWords() {
  ui({ title: 'Từ của tôi', back: true, tab: 'vocab' });
  const list = (S.myWords || []).slice().sort((a, b) => cmp(a.word.toLowerCase(), b.word.toLowerCase()));
  V().innerHTML = `<p class="small muted">Tự thêm từ gặp ngoài đời; từ mới vào luôn flashcard.</p>
    <div class="card"><h3>${ic('playlist_add', 'inl')}Thêm từ</h3>
      <input type="text" id="w" placeholder="Từ tiếng Anh" autocomplete="off" autocapitalize="off" spellcheck="false"><div id="exists"></div>
      <input type="text" id="m" placeholder="Nghĩa tiếng Việt"><input type="text" id="p" placeholder="Từ loại (n, v, adj, adv…)">
      <input type="text" id="e" placeholder="Câu ví dụ (không bắt buộc)"><input type="text" id="ev" placeholder="Nghĩa của câu ví dụ (không bắt buộc)">
      <button class="btn primary block" id="save" disabled>${ic('add')}Lưu và thêm vào flashcard</button></div>
    <h2>${list.length} từ</h2>` + (list.length ? `<div class="card list">${list.map((v) => `<div class="list-item"><a class="grow" href="#/word/${v.id}" style="color:inherit;text-decoration:none"><b>${esc(v.word)}</b> <i class="small muted">${esc(v.pos)}</i><div class="small muted">${esc(v.meaningVi)}</div></a>
      <button class="btn sm icon-only" data-del="${v.id}" aria-label="Xoá từ">${ic('delete')}</button></div>`).join('')}</div>` : '<p class="muted">Chưa có từ nào.</p>');
  const $ = (id) => document.getElementById(id);
  const check = () => { $('save').disabled = !($('w').value.trim() && $('m').value.trim()); };
  $('w').oninput = () => {
    check(); const w = $('w').value.trim().toLowerCase();
    const hits = w ? C.vocab.filter((v) => v.topic !== 'mine' && v.word.toLowerCase() === w).slice(0, 3) : [];
    $('exists').innerHTML = hits.length ? `<p class="small" style="color:var(--brand)"><b>Từ này đã có trong kho của app:</b></p>${hits.map((v) => `<div class="list-item"><div class="grow">${esc(v.word)} (${esc(v.pos)}): ${esc(v.meaningVi)}</div>
      <button class="btn sm" data-add="${v.id}" ${S.cards[v.id] ? 'disabled' : ''}>${S.cards[v.id] ? 'Đã có' : 'Thêm vào flashcard'}</button></div>`).join('')}` : '';
    $('exists').querySelectorAll('[data-add]').forEach((b) => b.onclick = () => { S.cards[b.dataset.add] = newCard(); save(); b.disabled = true; b.textContent = 'Đã có'; });
  };
  $('m').oninput = check;
  $('save').onclick = () => {
    const v = { id: 'my_' + Date.now(), word: $('w').value.trim(), pos: $('p').value.trim() || 'n', meaningVi: $('m').value.trim(),
      exampleEn: $('e').value.trim() || null, exampleVi: $('ev').value.trim() || null, collocations: [], wordFamily: [], synonyms: [], topic: 'mine', level: 1 };
    S.myWords = [...(S.myWords || []), v]; S.cards[v.id] = newCard(); save(); mergeMyWords(); myWords();
  };
  V().querySelectorAll('[data-del]').forEach((b) => b.onclick = () => {
    if (!confirm('Xoá từ này?')) return; const id = b.dataset.del;
    S.myWords = (S.myWords || []).filter((v) => v.id !== id); delete S.cards[id];
    C.vocab = C.vocab.filter((v) => v.id !== id); C.vocabById.delete(id); save(); myWords();
  });
}

// ------------------------------------------------------------ guide (guide.json, shared with Android)
const TARGETS = { roadmap: '#/roadmap', tests: '#/tests', vocab: '#/vocab', settings: '#/settings', vocab_quiz: '#/lessons/vq', confusables: '#/confusables',
  errors: '#/errors', builder: '#/lessons/sb', roleplay: '#/roleplay', stats: '#/stats', mistakes: '#/mistakes', mywords: '#/mywords' };
const GO_ICON = { roadmap: ['route', 'teal'], tests: ['exam', 'blue'], vocab: ['vocab', 'purple'], settings: ['settings', 'blue'], vocab_quiz: ['quiz', 'blue'],
  confusables: ['compare', 'orange'], errors: ['spellcheck', 'red'], builder: ['puzzle', 'green'], roleplay: ['forum', 'orange'], stats: ['chart', 'blue'], mistakes: ['error_book', 'red'] };
const guide = withExtras(() => {
  ui({ title: 'Hướng dẫn sử dụng', back: true, tab: 'more' });
  const block = (b) => (b.p ? `<p>${esc(b.p)}</p>` : '') + (b.steps ? `<ol>${b.steps.map((s) => `<li>${esc(s)}</li>`).join('')}</ol>` : '') +
    (b.list ? b.list.map(([k, v]) => `<p><b>${esc(k)}</b><br><span class="muted">${esc(v)}</span></p>`).join('') : '') +
    (b.go ? b.go.map(([t, s, k]) => linkCard(TARGETS[k] || '#/', ...(GO_ICON[k] || ['chevron_right', 'blue']), esc(t), esc(s))).join('') : '');
  V().innerHTML = X.guide.map((s, i) => `<details class="card guide" ${i === 0 ? 'open' : ''}><summary><div class="grow"><b>${esc(s.title)}</b><div class="small muted">${esc(s.sub)}</div></div>${ic('expand_more', 'chev')}</summary>
    ${s.blocks.filter((b) => b.only !== 'android').map(block).join('')}</details>`).join('');
});

// ------------------------------------------------------------ XP, badges, retention, review forecast (Thống kê)
const xpOfDay = (d) => (d.xp != null ? d.xp : d.c || 0);
export const totalXp = () => Object.values(S.days).reduce((n, d) => n + xpOfDay(d), 0);
export const forLevel = (l) => 50 * l * (l - 1);
export function xpLevel(xp) { let l = 1; while (forLevel(l + 1) <= xp) l++; return { level: l, xp, floor: forLevel(l), ceiling: forLevel(l + 1) }; }
const TITLES = [[1, 'Người mới'], [3, 'Học viên'], [5, 'Chăm chỉ'], [8, 'Vững vàng'], [12, 'Thành thạo'], [16, 'Cao thủ'], [20, 'Bậc thầy']];
const titleOf = (l) => TITLES.filter(([n]) => l >= n).pop()[1];
const BADGES = [
  ['words', 'vocab', 'Thuộc %d từ', [10, 100, 300, 1000, 2000]], ['streak', 'fire', 'Học %d ngày liền', [3, 7, 30, 100]],
  ['tests', 'exam', 'Làm %d đề full', [1, 5, 20]], ['questions', 'check', 'Làm %d câu', [100, 1000, 5000]],
  ['sets', 'quiz', 'Đạt %d bài luyện', [1, 10, 50, 150]], ['xp', 'trophy', 'Đạt %d XP', [1000, 10000]], ['score', 'chart', 'Điểm ước tính %d', [500, 700, 900]]];
function longestStreak() {
  const keys = Object.keys(S.days).filter((k) => S.days[k].q || S.days[k].ms).sort(); let best = 0, run = 0, prev = null;
  for (const k of keys) { const t = new Date(k + 'T00:00:00').getTime(); run = prev != null && Math.round((t - prev) / DAY) === 1 ? run + 1 : 1; best = Math.max(best, run); prev = t; }
  return best;
}
function measures() {
  const scored = firstAttempts().filter((a) => a.score?.total);
  return { words: Object.values(S.cards).filter((c) => c.ivl >= 21).length, streak: longestStreak(),
    tests: firstAttempts().filter((a) => a.kind === 'FULL').length, questions: Object.values(S.days).reduce((n, d) => n + (d.q || 0), 0),
    sets: Object.keys(S.scores || {}).filter(passed).length, xp: totalXp(), score: Math.max(0, ...scored.map((a) => a.score.total)) };
}
export function retention(days = 30) {
  const since = startOfDay() - (days - 1) * DAY; const log = (S.revlog || []).filter((r) => r.t >= since && r.p >= 1);
  return { ok: log.filter((r) => r.r > 1).length, all: log.length };
}
export function forecast(days = 14) {
  const start = startOfDay(); const out = Array(days).fill(0);
  for (const c of Object.values(S.cards)) if (c.state !== 'NEW' && c.due < start + days * DAY) out[Math.min(days - 1, Math.max(0, Math.floor((c.due - start) / DAY)))]++;
  return out;
}
/** Extra cards for the Stats page. */
export function statsExtras() {
  const xp = totalXp(); const lv = xpLevel(xp); const m = measures();
  const target = Math.round((S.settings.retention || 0.9) * 100); const r = retention(); const rate = r.all ? Math.round(r.ok * 100 / r.all) : 0;
  const advice = r.all < 30 ? `Cần ít nhất 30 lượt ôn từ đã thuộc để đánh giá (hiện có ${r.all}). Mục tiêu: ${target}%.`
    : rate < target - 5 ? 'Thấp hơn mục tiêu: nên chọn Quên khi không nhớ thật sự, và đừng thêm quá nhiều từ mới mỗi ngày.'
      : rate > target + 5 ? 'Cao hơn mục tiêu khá nhiều: có thể tăng số từ mới mỗi ngày.' : 'Gần đúng mục tiêu. Cứ giữ nhịp này.';
  const fc = forecast(); const max = Math.max(1, ...fc);
  const badges = BADGES.flatMap(([k, icon, label, goals]) => goals.map((g) => ({ icon, label: label.replace('%d', g), goal: g, value: m[k] })));
  const on = badges.filter((b) => b.value >= b.goal).length;
  return `<div class="card"><div class="row">${tile('trophy', 'orange')}<div class="grow"><b>Cấp ${lv.level} · ${titleOf(lv.level)}</b>
      <div class="small muted">${xp} XP · còn ${lv.ceiling - xp} XP lên cấp</div></div></div><div class="bar"><i style="width:${Math.round(100 * (xp - lv.floor) / (lv.ceiling - lv.floor))}%"></i></div></div>
    <h2>Tỉ lệ nhớ thực tế (30 ngày)</h2><div class="card">${r.all >= 30 ? `<div class="big">${rate}% <span class="small muted">(mục tiêu ${target}%)</span></div>` : ''}<p class="small">${advice}</p></div>
    <h2>Dự báo thẻ cần ôn 14 ngày tới</h2><div class="card"><div class="small muted">Tổng ${fc.reduce((a, b) => a + b, 0)} thẻ · hôm nay ${fc[0]}</div>
      ${fc.some(Boolean) ? '' : '<p class="small muted">Chưa có thẻ đã học nào đến hạn trong 14 ngày tới.</p>'}
      <div class="forecast" ${fc.some(Boolean) ? '' : 'hidden'}>${fc.map((n, i) => `<div><span>${n || ''}</span><i style="height:${n ? Math.max(4, Math.round(80 * n / max)) : 2}px" class="${n ? '' : 'zero'}"></i><small>${new Date(startOfDay() + i * DAY).getDate()}</small></div>`).join('')}</div></div>
    <h2>Thành tích</h2><p class="small muted">Đã mở ${on}/${badges.length} huy hiệu</p>
    <div class="badges">${badges.map((b) => `<div class="badge ${b.value >= b.goal ? 'on' : ''}">${ic(b.icon)}<b>${esc(b.label)}</b>${b.value >= b.goal ? '' : `<small>${Math.min(b.value, b.goal)}/${b.goal}</small>`}</div>`).join('')}</div>`;
}

// ------------------------------------------------------------ backup reminder (web data lives in the browser)
export function backupReminder() {
  if (!S.profile) return '';
  const last = S.lastBackupAt || S.profile.createdAt || Date.now();
  const days = Math.floor((Date.now() - last) / DAY);
  if (days < 7) return '';
  return linkCard('#/settings', 'download', 'red', S.lastBackupAt ? `Đã ${days} ngày chưa sao lưu` : 'Chưa sao lưu lần nào',
    'Dữ liệu chỉ nằm trong trình duyệt này. Mở Cài đặt để sao lưu ra file.');
}

export const extraRoutes = [
  [/^\/confusables$/, confusables], [/^\/confusable\/(\w+)$/, confusable], [/^\/confusable\/(\w+)\/practice$/, confusablePractice],
  [/^\/errors$/, errors], [/^\/errors\/(\w+)$/, errorSet], [/^\/lessons\/(vq|sb)$/, lessons],
  [/^\/quiz\/(\w+)\/(\d+)\/(\d+)\/(MIXED|MEANING|WORD|LISTEN)$/, vocabQuiz], [/^\/builder\/(\w+)\/(\d+)\/(\d+)$/, builder],
  [/^\/roleplay$/, roleplayList], [/^\/roleplay\/([\w-]+)$/, roleplay], [/^\/mywords$/, myWords], [/^\/guide$/, guide],
];
