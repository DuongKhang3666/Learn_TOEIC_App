// Practice and test sessions, result and review.
import { C, S, save, esc, LETTERS, uid, fmtClock, recordAnswer, logDay, scoreAttempt, speak, stopSpeech, scriptFor, audioSupported, firstAttempts, SCORED } from './core.js';
import { ui, go, wordsHtml, bindLookup, ic, tile, filterBar, bindFilter, picks } from './ui.js';

const PART_ICON = { 1: 'image', 2: 'forum', 3: 'headphones', 4: 'volume', 5: 'edit', 6: 'subject', 7: 'article' };

// ------------------------------------------------------------ start
export function startAttempt({ kind, testId = null, title, mode, groupIds, limitMs = null }) {
  const groups = groupIds.map((id) => C.groupById.get(id)).filter(Boolean);
  const a = { id: uid(), kind, testId, title, mode, groupIds: groups.map((g) => g.id), qids: groups.flatMap((g) => g.questions.map((q) => q.id)),
    answers: {}, page: 0, startedAt: Date.now(), elapsedMs: 0, limitMs, finishedAt: null, heard: {} };
  S.attempts = S.attempts.filter((x) => x.finishedAt); // one session in progress at a time
  S.attempts.push(a); save();
  go('/session/' + a.id);
}
export const inProgress = () => S.attempts.find((a) => !a.finishedAt) || null;
const byId = (id) => S.attempts.find((a) => a.id === id);

// ------------------------------------------------------------ rendering one group
function material(g, firstNo, { reveal, exam }) {
  let h = '';
  if (g.part === 1) {
    // Real photo when the group has one; the written description stays as the fallback (and for screen readers).
    h += g.imageRef
      ? `<img class="photo-img" src="images/${encodeURIComponent(g.imageRef)}" alt="${esc(g.imageDescription || '')}" onerror="const d=document.createElement('div');d.className='photo';d.textContent=this.alt;this.replaceWith(d)">`
      : `<div class="photo"><div class="small muted">Ảnh (mô tả)</div>${esc(g.imageDescription || '')}</div>`;
  }
  if (g.graphic) {
    const t = g.graphic;
    h += `<div class="passage"><div class="ptitle">${esc(t.title || '')}</div><table class="graphic"><tr>${(t.columns || []).map((c) => `<th>${esc(c)}</th>`).join('')}</tr>${(t.rows || []).map((r) => `<tr>${r.map((c) => `<td>${esc(c)}</td>`).join('')}</tr>`).join('')}</table></div>`;
  }
  for (const p of g.passages || []) {
    let text = p.text || '';
    if (g.part === 6) { let n = firstNo; text = esc(text).replace(/-------/g, () => `<b>(${n++})</b> -------`); }
    else text = exam ? esc(text) : wordsHtml(text);
    const showTitle = p.title && !(p.text || '').trim().startsWith(p.title);
    h += `<div class="passage">${showTitle ? `<div class="ptitle">${esc(p.title)}</div>` : ''}${text}</div>`;
  }
  return h;
}
function audioBar(g, a, exam) {
  if (g.part > 4) return '';
  if (!audioSupported()) return `<div class="audio small muted">Trình duyệt không hỗ trợ đọc tiếng Anh.</div>`;
  const used = exam && a.heard[g.id];
  return `<div class="audio">${ic('headphones', 'lead')}<button class="btn primary sm" data-act="play" ${used ? 'disabled' : ''}>${ic(used ? 'check' : 'play')}${used ? 'Đã nghe' : exam ? 'Nghe (1 lần)' : 'Nghe'}</button>
    ${exam ? '' : `<button class="btn sm" data-act="stop">${ic('stop')}Dừng</button>`}
    ${exam ? '' : `<select data-act="rate" style="width:auto">${[0.75, 0.9, 1, 1.1, 1.25].map((r) => `<option value="${r}" ${S.settings.rate == r ? 'selected' : ''}>${r}×</option>`).join('')}</select>`}</div>`;
}
function transcript(g) {
  if (!(g.transcript || []).length) return '';
  return `<div class="card"><h3>Transcript</h3>${g.transcript.map((l, i) => `<div class="line" data-line="${i}"><div class="grow"><b>${esc(l.speaker)}${l.accent ? ` (${esc(l.accent)})` : ''}:</b> ${wordsHtml(l.text)}</div>
    ${g.part >= 3 ? `<button class="btn sm icon-only" data-act="line" data-i="${i}" aria-label="Nghe lại câu này">${ic('replay')}</button>` : ''}</div>`).join('')}
    ${g.translationVi ? `<p class="small muted" style="white-space:pre-wrap;margin-top:8px">${esc(g.translationVi)}</p>` : ''}</div>`;
}
function question(q, no, g, ans, { reveal, exam }) {
  const hideText = g.part <= 2 && !reveal;
  const opts = q.options.map((o, i) => {
    let cls = 'opt';
    if (reveal) { if (i === q.answer) cls += ' right'; else if (ans?.sel === i) cls += ' wrong'; } else if (ans?.sel === i) cls += ' sel';
    return `<button class="${cls}" data-q="${q.id}" data-i="${i}" ${reveal ? 'disabled' : ''}><b>${LETTERS[i]}</b><span>${hideText ? '' : esc(o)}</span></button>`;
  }).join('');
  const verdict = reveal && ans ? (ans.correct ? '<span class="verdict-ok">Đúng</span>' : '<span class="verdict-bad">Sai</span>') : reveal ? '<span class="muted">Chưa trả lời</span>' : '';
  const stem = q.stem && g.part !== 6 ? (exam || !reveal ? esc(q.stem) : wordsHtml(q.stem)) : (g.part === 6 ? `Chỗ trống (${no})` : '');
  return `<div class="q"><div class="stem">${no}. ${stem}</div>${opts}
    ${reveal ? `<div class="expl">${verdict}<br>${esc(q.explanationVi)}</div>` : ''}</div>`;
}
const firstNumbers = (a) => { const m = {}; let n = 1; for (const id of a.groupIds) { m[id] = n; n += C.groupById.get(id).questions.length; } return m; };

// ------------------------------------------------------------ session
let timer = null;
export function renderSession(id) {
  const a = byId(id);
  if (!a || a.finishedAt) return go('/');
  const exam = a.mode === 'exam';
  const nums = firstNumbers(a);
  ui({ title: a.title, back: true, tabs: false });
  clearInterval(timer);
  let last = Date.now();
  const tick = () => {
    const now = Date.now(); a.elapsedMs += now - last; last = now;
    const tr = document.getElementById('topright');
    if (a.limitMs) { const left = a.limitMs - a.elapsedMs; tr.textContent = fmtClock(left); if (left <= 0) { clearInterval(timer); finish(a); } }
    else tr.textContent = fmtClock(a.elapsedMs);
  };
  timer = setInterval(() => { if (!document.getElementById('session')) { clearInterval(timer); stopSpeech(); save(); return; } tick(); if (a.elapsedMs % 10000 < 1000) save(); }, 1000);
  tick();

  const draw = () => {
    const g = C.groupById.get(a.groupIds[a.page]);
    const allAnswered = g.questions.every((q) => a.answers[q.id]);
    const reveal = (q) => !exam && a.answers[q.id];
    const view = document.getElementById('view');
    view.innerHTML = `<div id="session">
      <div class="row small muted"><span class="grow"><span class="tag">Part ${g.part}</span> nhóm ${a.page + 1}/${a.groupIds.length}</span><span>${Object.keys(a.answers).length}/${a.qids.length} câu</span></div>
      ${audioBar(g, a, exam)}
      ${material(g, nums[g.id], { exam })}
      ${g.questions.map((q, i) => question(q, nums[g.id] + i, g, a.answers[q.id], { reveal: reveal(q), exam })).join('')}
      ${!exam && allAnswered ? transcript(g) : ''}
      ${!exam && g.part >= 5 && allAnswered && g.translationVi ? `<div class="card small" style="white-space:pre-wrap"><h3>Bản dịch</h3>${esc(g.translationVi)}</div>` : ''}
      <div class="pager"><button class="btn" data-act="prev" ${a.page === 0 ? 'disabled' : ''}>${ic('chevron_left')}Trước</button>
        ${a.page < a.groupIds.length - 1 ? `<button class="btn primary" data-act="next">Tiếp${ic('chevron_right', 'after')}</button>` : `<button class="btn primary" data-act="submit">${ic('check')}Nộp bài</button>`}</div>
      ${exam ? `<h2>Danh sách nhóm câu</h2><div class="navgrid">${a.groupIds.map((gid, i) => `<button data-go="${i}" class="${C.groupById.get(gid).questions.every((q) => a.answers[q.id]) ? 'done' : ''} ${i === a.page ? 'cur' : ''}">${nums[gid]}</button>`).join('')}</div>` : ''}
      <button class="btn block" data-act="submit" style="margin-top:20px">${ic(exam ? 'check' : 'flag')}${exam ? 'Nộp bài' : 'Kết thúc'}</button></div>`;
    window.scrollTo(0, 0);
    view.querySelectorAll('.opt').forEach((b) => b.onclick = () => {
      const q = C.qById.get(b.dataset.q); const sel = +b.dataset.i;
      if (!exam && a.answers[q.id]) return;
      const correct = sel === q.answer;
      a.answers[q.id] = { sel, correct, ms: 0 };
      if (!exam) { recordAnswer(q.id, correct); logDay(1, correct ? 1 : 0, 0); }
      save(); const y = window.scrollY; draw(); window.scrollTo(0, y);
    });
    const on = (act, fn) => view.querySelectorAll(`[data-act="${act}"]`).forEach((b) => b.onclick = fn);
    const hl = (i) => view.querySelectorAll('.line').forEach((el) => el.classList.toggle('on', +el.dataset.line === i));
    on('play', () => { if (exam) { a.heard[g.id] = true; save(); view.querySelector('[data-act="play"]').disabled = true; } speak(scriptFor(g), { onLine: hl }); });
    on('stop', stopSpeech);
    view.querySelectorAll('[data-act="rate"]').forEach((s) => s.onchange = () => { S.settings.rate = +s.value; save(); });
    view.querySelectorAll('[data-act="line"]').forEach((b) => b.onclick = () => { const l = g.transcript[+b.dataset.i]; speak([{ text: l.text, accent: l.accent, gender: /^W/.test(l.speaker) ? 'F' : 'M', line: +b.dataset.i }], { onLine: hl }); });
    on('prev', () => { stopSpeech(); a.page--; save(); draw(); });
    on('next', () => { stopSpeech(); a.page++; save(); draw(); });
    view.querySelectorAll('[data-go]').forEach((b) => b.onclick = () => { stopSpeech(); a.page = +b.dataset.go; save(); draw(); });
    on('submit', () => {
      const left = a.qids.length - Object.keys(a.answers).length;
      if (!confirm(left ? `Còn ${left} câu chưa trả lời. Nộp bài?` : 'Nộp bài?')) return;
      clearInterval(timer); finish(a);
    });
    bindLookup(view);
  };
  draw();
}

function finish(a) {
  stopSpeech();
  a.finishedAt = Date.now();
  if (a.mode === 'exam') {
    let c = 0;
    for (const qid of a.qids) { const x = a.answers[qid]; if (x) { recordAnswer(qid, x.correct); if (x.correct) c++; } }
    logDay(Object.keys(a.answers).length, c, a.elapsedMs);
  } else logDay(0, 0, a.elapsedMs);
  a.score = scoreAttempt(a);
  save();
  go('/result/' + a.id, true);
}

// ------------------------------------------------------------ result + review
export function renderResult(id) {
  const a = byId(id); if (!a) return go('/');
  ui({ title: 'Kết quả', back: true, tabs: true });
  const s = a.score || scoreAttempt(a);
  const correct = a.qids.filter((q) => a.answers[q]?.correct).length;
  const parts = {};
  for (const qid of a.qids) { const p = C.groupOfQ.get(qid).part; const t = parts[p] || (parts[p] = [0, 0]); t[1]++; if (a.answers[qid]?.correct) t[0]++; }
  const scoredKind = SCORED.includes(a.kind);
  const retake = scoredKind && firstAttempts().find((x) => x.testId === a.testId)?.id !== a.id;
  const est = (x, label) => x ? `<div class="card center">${tile(label === 'Listening' ? 'headphones' : 'article', label === 'Listening' ? 'blue' : 'green')}<div class="small muted">${label}</div><div class="big">${x.score}</div>${x.low !== x.high ? `<div class="small muted">${x.low}–${x.high}</div>` : ''}</div>` : '';
  document.getElementById('view').innerHTML = `
    <div class="card hero"><div class="row">${tile('chart', 'blue')}<h3 class="grow" style="margin:0">${esc(a.title)}</h3></div><p>${ic('check', 'inl')}${correct}/${a.qids.length} câu đúng · ${ic('timer', 'inl')}${fmtClock(a.elapsedMs)}</p>
      ${scoredKind && s.total ? `<p class="big">≈ ${s.total}</p><p class="small muted">Điểm ước tính (bảng quy đổi xấp xỉ, không phải điểm chính thức).</p>` : ''}
      ${retake ? '<p class="small">Đây là lần làm lại: không tính vào điểm ước tính.</p>' : ''}</div>
    ${scoredKind ? `<div class="grid2">${est(s.L, 'Listening')}${est(s.R, 'Reading')}</div>` : ''}
    <h2>Theo Part</h2>${Object.entries(parts).map(([p, [c, t]]) => `<div class="card"><div class="row">${tile(PART_ICON[p], p <= 4 ? 'blue' : 'green')}<span class="grow">Part ${p}</span><b>${c}/${t}</b></div><div class="bar"><i style="width:${Math.round(c * 100 / t)}%"></i></div></div>`).join('')}
    <a class="btn primary block" href="#/review/${a.id}">${ic('note')}Xem lại đáp án</a><a class="btn block" href="#/">${ic('home')}Về trang chủ</a>`;
}

export function renderReview(id, onlyWrong = false) {
  const a = byId(id); if (!a) return go('/');
  ui({ title: 'Xem lại', back: true, tabs: false });
  const nums = firstNumbers(a);
  const matching = a.groupIds.map((gid) => C.groupById.get(gid)).filter((g) => g && (!onlyWrong || g.questions.some((q) => !a.answers[q.id]?.correct)));
  // Long tests: one Part at a time (a full test is 200 questions).
  const parts = [...new Set(matching.map((g) => g.part))].sort();
  const key = 'review-' + id;
  const curPart = parts.length > 1 && matching.length > 12 ? (parts.includes(+picks[key]) ? +picks[key] : parts[0]) : null;
  const groups = curPart ? matching.filter((g) => g.part === curPart) : matching;
  const wrongIn = (p) => matching.filter((g) => g.part === p).reduce((n, g) => n + g.questions.filter((q) => !a.answers[q.id]?.correct).length, 0);
  document.getElementById('view').innerHTML = (curPart ? filterBar(key, parts.map((p) => ({ key: p, label: `Part ${p}`, count: wrongIn(p) ? `${wrongIn(p)} sai` : null })), curPart) : '') +
    `<div class="chips"><a class="chip ${onlyWrong ? '' : 'on'}" href="#/review/${a.id}">Tất cả</a><a class="chip ${onlyWrong ? 'on' : ''}" href="#/review/${a.id}/wrong">Chỉ câu sai</a></div>` +
    groups.map((g) => `<div class="card gcard"><span class="tag">Part ${g.part}</span>${audioBar(g, a, false)}${material(g, nums[g.id], {})}${transcript(g)}
      ${g.questions.map((q, i) => question(q, nums[g.id] + i, g, a.answers[q.id], { reveal: true })).join('')}</div>`).join('');
  const view = document.getElementById('view');
  bindFilter(view, key, () => renderReview(id, onlyWrong));
  view.querySelectorAll('.gcard').forEach((card, idx) => {
    const g = groups[idx]; if (!g) return;
    const hl = (i) => card.querySelectorAll('.line').forEach((el) => el.classList.toggle('on', +el.dataset.line === i));
    card.querySelector('[data-act="play"]')?.addEventListener('click', () => speak(scriptFor(g), { onLine: hl }));
    card.querySelector('[data-act="stop"]')?.addEventListener('click', stopSpeech);
    card.querySelectorAll('[data-act="line"]').forEach((b) => b.onclick = () => { const l = g.transcript[+b.dataset.i]; speak([{ text: l.text, accent: l.accent, line: +b.dataset.i }], { onLine: hl }); });
  });
  bindLookup(view);
}
