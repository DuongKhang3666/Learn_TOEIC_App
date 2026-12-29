// Content, storage, scoring, SRS, audio — shared by every view.

// ------------------------------------------------------------ helpers
export const esc = (s) => String(s ?? '').replace(/[&<>"']/g, (c) => ({ '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }[c]));
export const LETTERS = 'ABCD';
export const DAY = 86400000;
export const todayKey = (t = Date.now()) => { const d = new Date(t); return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`; };
export const startOfDay = (t = Date.now()) => { const d = new Date(t); d.setHours(0, 0, 0, 0); return d.getTime(); };
export const fmtDate = (t) => new Date(t).toLocaleDateString('vi-VN');
export const fmtDateTime = (t) => new Date(t).toLocaleString('vi-VN', { dateStyle: 'short', timeStyle: 'short' });
export const fmtClock = (ms) => { const s = Math.max(0, Math.round(ms / 1000)); const h = Math.floor(s / 3600); const m = Math.floor((s % 3600) / 60); const x = s % 60;
  return (h ? h + ':' + String(m).padStart(2, '0') : m) + ':' + String(x).padStart(2, '0'); };
export const shuffle = (a) => { a = a.slice(); for (let i = a.length - 1; i > 0; i--) { const j = Math.floor(Math.random() * (i + 1)); [a[i], a[j]] = [a[j], a[i]]; } return a; };
export const uid = () => Date.now().toString(36) + Math.random().toString(36).slice(2, 7);

// ------------------------------------------------------------ content
export const C = { groups: [], groupById: new Map(), groupOfQ: new Map(), qById: new Map(), tests: [], vocab: [], vocabById: new Map(),
  grammar: [], sw: [], swById: new Map(), roadmap: [], version: 0 };

export async function loadContent() {
  const get = (f) => fetch('content/' + f).then((r) => { if (!r.ok) throw new Error(f); return r.json(); });
  const m = await get('manifest.json');
  C.version = m.version;
  const [qs, vocab, grammar, sw, tests, roadmap] = await Promise.all([
    Promise.all(m.questionFiles.map(get)), Promise.all(m.vocabFiles.map(get)), Promise.all(m.grammarFiles.map(get)),
    Promise.all(m.swTaskFiles.map(get)), Promise.all(m.testFiles.map(get)), Promise.all(m.roadmapFiles.map(get))]);
  C.groups = qs.flat();
  for (const g of C.groups) {
    C.groupById.set(g.id, g);
    for (const q of g.questions) { C.qById.set(q.id, q); C.groupOfQ.set(q.id, g); }
  }
  C.vocab = vocab.flat(); for (const v of C.vocab) C.vocabById.set(v.id, v);
  C.grammar = grammar.flat().sort((a, b) => a.level - b.level || a.order - b.order);
  C.sw = sw.flat(); for (const t of C.sw) C.swById.set(t.id, t);
  C.tests = tests.flat(); C.roadmap = roadmap.flat();
}
export const isPractice = (g) => !g.usage;
export const sectionOf = (part) => (part <= 4 ? 'L' : 'R');

// ------------------------------------------------------------ storage
const KEY = 'toeic-web-v1';
const blank = () => ({ profile: null, settings: { accent: 'US', rate: 1, newPerDay: 15 }, attempts: [], mistakes: {}, cards: {},
  bookmarks: {}, sw: [], days: {} });
export let S = blank();
export function loadStore() { try { S = Object.assign(blank(), JSON.parse(localStorage.getItem(KEY) || '{}')); } catch { S = blank(); } }
export function save() { try { localStorage.setItem(KEY, JSON.stringify(S)); } catch (e) { alert('Không lưu được dữ liệu: ' + e.message); } }
export function replaceStore(obj) { S = Object.assign(blank(), obj); save(); }
export function resetStore() { S = blank(); save(); }
export function logDay(questions = 0, correct = 0, ms = 0) {
  const d = today();
  d.q += questions; d.c += correct; d.ms += ms; d.xp += correct;
}
/** Today's entry; xp starts from the day's correct answers for days saved before XP existed. */
function today() {
  const k = todayKey(); const d = S.days[k] || (S.days[k] = { q: 0, c: 0, ms: 0, xp: 0 });
  if (d.xp == null) d.xp = d.c || 0;
  return d;
}
/** XP like the Android app: 1 per correct answer and per card, 5 per finished practice set. */
export function addXp(n) { today().xp += n; }
/** Review log for the measured retention (Stats): time, previous interval in days, rating. Last 60 days kept. */
export function logReview(prevIvl, rating, now = Date.now()) {
  S.revlog = [...(S.revlog || []).filter((r) => r.t >= now - 60 * DAY), { t: now, p: prevIvl || 0, r: rating }];
  addXp(1);
}

// ------------------------------------------------------------ mistakes: spaced 1/3/7 days, fixed after 3 due reviews
const INTERVALS = [1, 3, 7];
export function recordAnswer(qid, correct, now = Date.now()) {
  const m = S.mistakes[qid];
  if (!correct) {
    S.mistakes[qid] = { wrong: (m?.wrong || 0) + 1, streak: 0, status: 'OPEN', next: startOfDay(now) + DAY, lastAt: now };
    return;
  }
  if (!m || m.status !== 'OPEN') return;
  if (now < m.next || todayKey(m.lastAt) === todayKey(now)) return; // not due yet / same day
  const streak = m.streak + 1;
  S.mistakes[qid] = { ...m, streak, lastAt: now, status: streak >= 3 ? 'FIXED' : 'OPEN',
    next: startOfDay(now) + INTERVALS[Math.min(streak, 2)] * DAY };
}
export const openMistakes = () => Object.entries(S.mistakes).filter(([, m]) => m.status === 'OPEN');
export const dueMistakes = (now = Date.now()) => openMistakes().filter(([, m]) => m.next <= now).map(([id]) => id);

// ------------------------------------------------------------ scoring (approximate, like the Android app)
const LT = [[0, 5], [10, 30], [20, 85], [30, 140], [40, 195], [50, 250], [60, 305], [70, 365], [80, 420], [90, 470], [95, 495], [100, 495]];
const RT = [[0, 5], [10, 15], [20, 60], [30, 115], [40, 165], [50, 215], [60, 270], [70, 325], [80, 385], [90, 440], [95, 475], [100, 495]];
function interp(t, x) { if (x <= t[0][0]) return t[0][1]; for (let i = 1; i < t.length; i++) if (t[i][0] >= x) {
  const [x0, y0] = t[i - 1], [x1, y1] = t[i]; return y0 + (y1 - y0) * (x - x0) / (x1 - x0); } return t[t.length - 1][1]; }
export function scaled(section, correct, total) {
  if (!total) return null;
  const s = Math.min(495, Math.max(5, Math.round(interp(section === 'L' ? LT : RT, correct * 100 / total) / 5) * 5));
  const margin = total >= 100 ? 0 : total >= 50 ? 30 : total > 25 ? 40 : 50;
  return { score: s, low: Math.max(5, s - margin), high: Math.min(495, s + margin) };
}
export function scoreAttempt(a) {
  const tally = { L: [0, 0], R: [0, 0] };
  for (const qid of a.qids) { const g = C.groupOfQ.get(qid); if (!g) continue; const t = tally[sectionOf(g.part)]; t[1]++; if (a.answers[qid]?.correct) t[0]++; }
  const L = tally.L[1] ? scaled('L', ...tally.L) : null, R = tally.R[1] ? scaled('R', ...tally.R) : null;
  return { L, R, lRaw: tally.L, rRaw: tally.R, total: L && R ? L.score + R.score : null };
}
export const SCORED = ['FULL', 'MINI', 'PLACEMENT', 'LISTENING', 'READING'];
/** First finished attempt per test only: a retake knows the answers. */
export function firstAttempts() {
  const seen = new Set(); const out = [];
  for (const a of S.attempts.filter((a) => a.finishedAt && SCORED.includes(a.kind)).sort((x, y) => x.finishedAt - y.finishedAt)) {
    if (seen.has(a.testId)) continue; seen.add(a.testId); out.push(a);
  }
  return out;
}
export function currentEstimate() {
  let L = null, R = null;
  for (const a of firstAttempts()) { const s = a.score || scoreAttempt(a); if (s.L) L = s.L; if (s.R) R = s.R; }
  return { L, R, total: L && R ? L.score + R.score : null };
}

// ------------------------------------------------------------ FSRS-6 flashcards (same as the Android app)
// Default FSRS-6 weights (Anki 25.07 / py-fsrs 6). Memory state: s = stability (days), d = difficulty 1-10.
const MIN = 60000; const STEPS = [1, 10]; const RELEARN = [10];
const W = [0.212, 1.2931, 2.3065, 8.2956, 6.4133, 0.8334, 3.0194, 0.001, 1.8722, 0.1666, 0.796,
  1.4835, 0.0614, 0.2629, 1.6483, 0.6014, 1.8729, 0.5425, 0.0912, 0.0658, 0.1542];
const DECAY = -W[20]; const FACTOR = 0.9 ** (1 / DECAY) - 1;
/** Desired retention from Settings (80–95 %, default 90 %). */
const RETENTION = () => Math.min(0.95, Math.max(0.8, S.settings.retention || 0.9));
export const LEECH_LAPSES = 3;
export function newCard(now = Date.now()) { return { state: 'NEW', ease: 2.5, ivl: 0, step: 0, reps: 0, lapses: 0, due: now, addedAt: now, s: 0, d: 0 }; }
const clampD = (x) => Math.min(10, Math.max(1, x));
const initS = (g) => Math.max(W[g - 1], 0.001);
const initD = (g, clamp = true) => { const x = W[4] - Math.exp(W[5] * (g - 1)) + 1; return clamp ? clampD(x) : x; };
const nextD = (d, g) => { const damped = d + (-W[6] * (g - 3)) * (10 - d) / 9; return clampD(W[7] * initD(4, false) + (1 - W[7]) * damped); };
const retr = (t, s) => (s <= 0 ? 0 : (1 + FACTOR * t / s) ** DECAY);
const recallS = (d, s, r, g) => s * (1 + Math.exp(W[8]) * (11 - d) * s ** -W[9] * (Math.exp((1 - r) * W[10]) - 1) * (g === 2 ? W[15] : 1) * (g === 4 ? W[16] : 1));
const forgetS = (d, s, r) => Math.min(W[11] * d ** -W[12] * ((s + 1) ** W[13] - 1) * Math.exp((1 - r) * W[14]), s / Math.exp(W[17] * W[18]));
const shortS = (s, g) => { let inc = Math.exp(W[17] * (g - 3 + W[18])) * s ** -W[19]; if (g >= 3) inc = Math.max(inc, 1); return s * inc; };
const interval = (s) => Math.min(36500, Math.max(1, s / FACTOR * (RETENTION() ** (1 / DECAY) - 1)));
function fuzz(days) {
  if (days < 2.5) return days;
  let delta = 1; for (const [a, b, f] of [[2.5, 7, 0.15], [7, 20, 0.1], [20, Infinity, 0.05]]) delta += f * Math.max(Math.min(days, b) - a, 0);
  const lo = Math.max(2, Math.round(days - delta)); const hi = Math.round(days + delta);
  return Math.floor(lo + Math.random() * (hi - lo + 1));
}
/** A card last scheduled by SM-2: stability from its interval, difficulty from its ease. */
function seed(c) {
  if (c.s > 0 || c.state === 'NEW') return c;
  return { ...c, s: Math.max(c.ivl || 0, c.state === 'REVIEW' ? 1 : 0.5), d: clampD(5 + (2.5 - (c.ease || 2.5)) * 4) };
}
export function review(card, rating, now = Date.now()) {
  let c = seed({ ...card }); const g = rating;
  const t = c.last ? Math.max(0, now - c.last) / DAY : 0;
  if (c.state === 'NEW' || !(c.s > 0)) { c.s = initS(g); c.d = initD(g); }
  else {
    const r = retr(t, c.s); const d0 = c.d; c.d = nextD(d0, g);
    c.s = t < 1 ? shortS(c.s, g) : g === 1 ? forgetS(d0, c.s, r) : recallS(d0, c.s, r, g);
  }
  c.s = Math.min(36500, Math.max(0.001, c.s));
  const toReview = () => { const days = fuzz(Math.max(1, Math.round(interval(c.s)))); c = { ...c, state: 'REVIEW', step: 0, ivl: days, due: now + days * DAY }; };
  const steps = (list) => {
    if (g === 1) { c.step = 0; c.due = now + list[0] * MIN; }
    else if (g === 2) { const cur = list[Math.min(c.step, list.length - 1)]; const nx = list[c.step + 1] ?? cur * 1.5; c.due = now + ((cur + nx) / 2) * MIN; }
    else if (g === 3 && c.step + 1 < list.length) { c.step++; c.due = now + list[c.step] * MIN; }
    else toReview();
  };
  if (c.state === 'NEW' || c.state === 'LEARNING') { c.state = 'LEARNING'; steps(STEPS); }
  else if (c.state === 'RELEARNING') steps(RELEARN);
  else if (g === 1) c = { ...c, state: 'RELEARNING', step: 0, lapses: c.lapses + 1, ivl: Math.max(1, interval(c.s)), due: now + RELEARN[0] * MIN };
  else toReview();
  c.reps++; c.last = now; return c;
}
export const leeches = () => Object.entries(S.cards).filter(([, c]) => (c.lapses || 0) >= LEECH_LAPSES).sort((a, b) => b[1].lapses - a[1].lapses).map(([id]) => id);
export const dueCards = (now = Date.now()) => Object.entries(S.cards).filter(([, c]) => c.state !== 'NEW' && c.due <= now).map(([id]) => id);

// ------------------------------------------------------------ word lookup
export function lookup(word) {
  const w = word.toLowerCase().replace(/[’']s$/, '');
  const cands = [w, w.replace(/ies$/, 'y'), w.replace(/es$/, ''), w.replace(/s$/, ''), w.replace(/ied$/, 'y'), w.replace(/ed$/, ''), w.replace(/d$/, ''),
    w.replace(/ing$/, ''), w.replace(/ing$/, 'e'), w.replace(/([a-z])\1(ed|ing)$/, '$1'), w.replace(/ly$/, ''), w.replace(/ily$/, 'y')];
  for (const c of cands) { const v = C.vocab.find((x) => x.word.toLowerCase() === c); if (v) return v; }
  return null;
}
let exampleIndex = null;
/** Up to 3 sentences from the app's own questions that use the word (Part 5 blank filled in). */
export function inAppExamples(word, max = 3) {
  if (!exampleIndex) { exampleIndex = [];
    for (const q of C.qById.values()) { if (!q.stem) continue;
      const s = q.stem.includes('-------') ? q.stem.replace('-------', q.options[q.answer]) : q.stem;
      if (/[.?!]$/.test(s.trim()) && s.length >= 20 && s.length <= 220) exampleIndex.push(s.trim()); } }
  const re = new RegExp('(^|[^\\p{L}])' + word.replace(/[.*+?^${}()|[\]\\]/g, '\\$&') + '($|[^\\p{L}])', 'iu');
  return [...new Set(exampleIndex.filter((s) => re.test(s)))].sort((a, b) => a.length - b.length).slice(0, max);
}

// ------------------------------------------------------------ audio (Web Speech API; iOS needs a tap before the first sentence)
let voices = [];
function refreshVoices() { voices = speechSynthesis.getVoices().filter((v) => v.lang && v.lang.toLowerCase().startsWith('en')); }
if ('speechSynthesis' in window) { refreshVoices(); speechSynthesis.onvoiceschanged = refreshVoices; }
const LANG = { US: 'en-US', UK: 'en-GB', AU: 'en-AU', CA: 'en-CA' };
const FEMALE = /samantha|karen|moira|tessa|serena|victoria|allison|ava|susan|zira|female|catherine|kate|fiona|libby|sonia|jenny|aria|google us english|google uk english female/i;
const MALE = /daniel|alex|fred|tom|oliver|arthur|aaron|gordon|rishi|david|mark|male|guy|ryan|google uk english male/i;
export function pickVoice(accent = 'US', gender) {
  if (!voices.length) refreshVoices();
  const lang = LANG[accent] || 'en-US';
  let pool = voices.filter((v) => v.lang.replace('_', '-').toLowerCase() === lang.toLowerCase());
  if (!pool.length) pool = voices.filter((v) => v.lang.toLowerCase().startsWith(accent === 'US' || accent === 'CA' ? 'en-us' : 'en-gb'));
  if (!pool.length) pool = voices;
  const byGender = gender ? pool.filter((v) => (gender === 'F' ? FEMALE : MALE).test(v.name)) : [];
  return byGender[0] || pool[0] || null;
}
export const audioSupported = () => 'speechSynthesis' in window;
let playToken = 0;
/** Speak segments in order: {text, accent, gender, line} or {pause: ms}. onLine(i|null) highlights transcript lines. */
export function speak(segments, { onLine, onEnd } = {}) {
  stopSpeech(); const token = ++playToken; let i = 0;
  const next = () => {
    if (token !== playToken) return;
    if (i >= segments.length) { onLine?.(null); onEnd?.(); return; }
    const s = segments[i++];
    if (s.pause) { setTimeout(next, s.pause); return; }
    const u = new SpeechSynthesisUtterance(s.text);
    const v = pickVoice(s.accent || S.settings.accent, s.gender);
    if (v) { u.voice = v; u.lang = v.lang; } else u.lang = LANG[s.accent] || 'en-US';
    u.rate = S.settings.rate || 1;
    u.onstart = () => token === playToken && s.line != null && onLine?.(s.line);
    u.onend = () => setTimeout(next, 250); u.onerror = () => setTimeout(next, 50);
    speechSynthesis.speak(u);
  };
  next();
  return token;
}
export function stopSpeech() { playToken++; if ('speechSynthesis' in window) speechSynthesis.cancel(); }
export const isPlaying = (token) => token === playToken && speechSynthesis.speaking;

/** What is heard for a Listening group (practice: no test-book directions). */
export function scriptFor(g) {
  const out = []; const narr = S.settings.accent;
  const gender = (sp) => (/^W|woman|female/i.test(sp) ? 'F' : /^M|man/i.test(sp) ? 'M' : undefined);
  const opts = (o, accent, g2) => o.forEach((t, i) => { out.push({ text: `${LETTERS[i]}. ${t}`, accent, gender: g2 }); out.push({ pause: 500 }); });
  if (g.part === 1) opts(g.questions[0].options, narr, g.id.length % 2 ? 'F' : 'M');
  else if (g.part === 2) {
    let last = { accent: narr };
    (g.transcript || []).forEach((l, i) => { last = l; out.push({ text: l.text, accent: l.accent, gender: gender(l.speaker), line: i }); });
    out.push({ pause: 700 });
    const g0 = gender(last.speaker); opts(g.questions[0].options, last.accent === 'US' ? 'UK' : 'US', g0 === 'F' ? 'M' : 'F');
  } else if (g.part <= 4) (g.transcript || []).forEach((l, i) => out.push({ text: l.text, accent: l.accent, gender: gender(l.speaker), line: i }));
  return out;
}
