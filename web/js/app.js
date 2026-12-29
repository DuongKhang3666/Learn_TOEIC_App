import { C, S, save, esc, loadContent, loadStore, replaceStore, resetStore, shuffle, isPractice, dueMistakes, openMistakes, currentEstimate,
  firstAttempts, dueCards, newCard, review, leeches, LEECH_LAPSES, fmtDate, fmtDateTime, todayKey, speak, stopSpeech, DAY, uid, logReview } from './core.js';
import { extraRoutes, setTopicNamer, mergeMyWords, appendConfusables, statsExtras, backupReminder } from './extras.js';
import { ui, go, md, wordCard, bindLookup, ic, tile, linkCard, TONES, filterBar, bindFilter, picks, openSheet } from './ui.js';
import { startAttempt, inProgress, renderSession, renderResult, renderReview } from './session.js';
import { renderSwHub, renderSwTask } from './speakwrite.js';

const V = () => document.getElementById('view');
const PART_NAMES = { 1: 'Mô tả tranh', 2: 'Hỏi – đáp', 3: 'Hội thoại', 4: 'Bài nói', 5: 'Hoàn thành câu', 6: 'Hoàn thành đoạn văn', 7: 'Đọc hiểu' };
const TOPICS = { office: 'Văn phòng', hr: 'Nhân sự', finance: 'Tài chính', marketing: 'Marketing', travel: 'Du lịch', dining: 'Ăn uống', shopping: 'Mua sắm',
  manufacturing: 'Sản xuất', health: 'Sức khỏe', housing: 'Nhà ở', transportation: 'Giao thông', technology: 'Công nghệ', events: 'Sự kiện', general: 'Chung', business: 'Kinh doanh',
  retail: 'Bán lẻ', shipping: 'Vận chuyển hàng', contracts: 'Hợp đồng', management: 'Quản lý', media: 'Truyền thông', mine: 'Từ của tôi' };
// Same icon family and tones as the Home and More pages.
const TOPIC_ICON = { office: ['work', 'blue'], hr: ['people', 'purple'], finance: ['money', 'green'], marketing: ['trending_up', 'orange'], travel: ['flight', 'teal'],
  dining: ['restaurant', 'orange'], shopping: ['cart', 'red'], retail: ['cart', 'red'], manufacturing: ['build', 'blue'], health: ['hospital', 'red'],
  housing: ['home', 'teal'], transportation: ['car', 'purple'], technology: ['computer', 'blue'], events: ['event', 'purple'], general: ['vocab', 'teal'],
  business: ['business', 'green'], shipping: ['shipping', 'orange'], contracts: ['note', 'green'], management: ['chart', 'purple'], media: ['image', 'orange'],
  mine: ['playlist_add', 'teal'] };
const topicTile = (t) => tile(...(TOPIC_ICON[t] || ['vocab', 'blue']));
const LEVEL_TONE = (l) => TONES[Math.max(0, l - 1) % TONES.length];
const topicName = (t) => TOPICS[t] || t;
setTopicNamer(topicName);
// Listening Parts blue, Reading Parts green: the colour says which section at a glance.
const PART_ICON = { 1: 'image', 2: 'forum', 3: 'headphones', 4: 'volume', 5: 'edit', 6: 'subject', 7: 'article' };
const partTone = (p) => (p <= 4 ? 'blue' : 'green');
const SKILL_NAMES = [
  [/^listening\.(photo_action|photo_state)$/, 'Nghe: mô tả tranh'],
  [/^listening\.(wh_question|choice|choice_question|negative_question|statement|yes_no|tag_question|indirect_question)$/, 'Nghe: dạng câu hỏi Part 2'],
  [/^listening\.(request|offer|suggestion)$/, 'Nghe: đề nghị / yêu cầu / gợi ý'],
  [/^listening\.(main_idea|purpose)$/, 'Nghe: ý chính / mục đích'],
  [/^listening\.implied_meaning$/, 'Nghe: hàm ý câu nói'],
  [/^listening\.(inference|intention)$/, 'Nghe: suy luận'],
  [/^listening\.next_action$/, 'Nghe: hành động tiếp theo'],
  [/^listening\.graphic$/, 'Nghe: câu có biểu đồ'],
  [/^listening\./, 'Nghe: chi tiết'],
  [/^reading\.(purpose|main_idea)$/, 'Đọc: mục đích / ý chính'],
  [/^reading\.implied_meaning$/, 'Đọc: hàm ý trong tin nhắn'],
  [/^reading\.(inference|intention)$/, 'Đọc: suy luận'],
  [/^reading\.(vocab_in_context|synonym|paraphrase)$/, 'Đọc: từ đồng nghĩa trong ngữ cảnh'],
  [/^reading\.sentence_insertion$/, 'Đọc: chèn câu'],
  [/^reading\.cross_reference$/, 'Đọc: liên kết nhiều đoạn'],
  [/^reading\.not_true$/, 'Đọc: câu NOT true'],
  [/^reading\./, 'Đọc: chi tiết'],
  [/^vocab\./, 'Từ vựng'],
];
const SKILL_VI = (t) => {
  if (!t) return '';
  const hit = SKILL_NAMES.find(([re]) => re.test(t));
  if (hit) return hit[1];
  return t.startsWith('grammar.') ? 'Ngữ pháp: ' + t.slice(8).replace(/_/g, ' ') : t.split('.').pop().replace(/_/g, ' ');
};

// ------------------------------------------------------------ onboarding
function onboarding() {
  ui({ title: 'Chào mừng bạn', tabs: false });
  const st = { target: 650, minutes: 30, exam: '' };
  const draw = () => {
    V().innerHTML = `<p class="muted">Vài thông tin để app lên kế hoạch học. Có thể đổi lại trong Cài đặt.</p>
      <h2>Điểm mục tiêu (L&amp;R)</h2><div class="chips">${[450, 550, 650, 750, 850, 900].map((t) => `<button class="chip ${st.target === t ? 'on' : ''}" data-t="${t}">${t === 900 ? '900+' : t}</button>`).join('')}</div>
      <h2>Ngày thi dự kiến (tùy chọn)</h2><input type="date" id="exam" value="${st.exam}">
      <h2>Thời gian học mỗi ngày</h2><div class="chips">${[15, 30, 45, 60, 90].map((m) => `<button class="chip ${st.minutes === m ? 'on' : ''}" data-m="${m}">${m} phút</button>`).join('')}</div>
      <button class="btn primary block" id="go" style="margin-top:24px">Bắt đầu</button>
      <p class="small muted">Dữ liệu chỉ lưu trong trình duyệt này. Trên iPhone: bấm Chia sẻ → "Thêm vào MH chính" để dùng như app và học offline.</p>`;
    V().querySelectorAll('[data-t]').forEach((b) => b.onclick = () => { st.target = +b.dataset.t; draw(); });
    V().querySelectorAll('[data-m]').forEach((b) => b.onclick = () => { st.minutes = +b.dataset.m; draw(); });
    document.getElementById('exam').onchange = (e) => st.exam = e.target.value;
    document.getElementById('go').onclick = () => { S.profile = { target: st.target, minutes: st.minutes, examDate: st.exam || null, createdAt: Date.now() }; save(); go('/', true); };
  };
  draw();
}

// ------------------------------------------------------------ home
function home() {
  if (!S.profile) return onboarding();
  ui({ title: 'Learn TOEIC', tab: 'home' });
  const est = currentEstimate(); const cur = inProgress();
  const due = dueMistakes().length, open = openMistakes().length, cards = dueCards().length;
  const days = S.profile.examDate ? Math.ceil((new Date(S.profile.examDate) - Date.now()) / DAY) : null;
  const t = S.days[todayKey()] || { q: 0, c: 0, ms: 0 };
  const plan = todayPlan(days, due, cards);
  const goal = S.profile.minutes || 30; const mins = Math.round(t.ms / 60000);
  const pct = Math.min(1, mins / goal);
  const week = [6, 5, 4, 3, 2, 1, 0].map((b) => { const k = todayKey(Date.now() - b * DAY); const d = new Date(Date.now() - b * DAY);
    return { on: (S.days[k]?.ms || 0) >= 600000, today: b === 0, label: ['CN', 'T2', 'T3', 'T4', 'T5', 'T6', 'T7'][d.getDay()] }; });
  // "Học tiếp": the open test, else due mistakes / cards, else the first plan item, else the placement test.
  const next = cur ? `#/session/${cur.id}` : !firstAttempts().length ? null : cards ? '#/vocab/study' : due ? '#/mistakes' : plan[0].href;
  V().innerHTML = `
    <div class="card hero home-hero"><div class="row">
      <div class="ring" style="--p:${pct}"><div><b>${mins}</b><span>/ ${goal} phút</span></div></div>
      <div class="grow"><b>${mins >= goal ? 'Đã đạt mục tiêu hôm nay' : `Còn ${goal - mins} phút để đạt mục tiêu hôm nay`}</b>
        <div class="week">${week.map((w) => `<span class="${w.on ? 'on' : ''} ${w.today ? 'today' : ''}"><i></i>${w.label}</span>`).join('')}</div></div></div>
      ${next ? `<a class="btn primary block big-btn" href="${next}">${ic('play')}Học tiếp</a>` : `<button class="btn primary block big-btn" id="placement2">${ic('play')}Học tiếp</button>`}</div>
    ${backupReminder()}
    ${cur ? linkCard(`#/session/${cur.id}`, 'replay', 'orange', 'Tiếp tục bài đang làm', `${esc(cur.title)} · ${Object.keys(cur.answers).length}/${cur.qids.length} câu`) : ''}
    <div class="card"><div class="row">${tile('chart', 'blue')}<div class="grow"><div class="small muted">Điểm ước tính hiện tại</div>
      <div class="big">${est.total ? '≈ ' + est.total : '—'}</div><div class="small muted">${est.total ? `L ${est.L.score} · R ${est.R.score}` : 'Làm bài test đầu vào để có điểm'} · mục tiêu ${S.profile.target}</div></div>
      ${days != null ? `<div class="center"><div class="small muted">${ic('event')}</div><div class="big">${Math.max(0, days)}</div><div class="small muted">ngày tới kỳ thi</div></div>` : ''}</div></div>
    ${!firstAttempts().length ? `<button class="btn primary block" id="placement">${ic('school')}Làm bài test đầu vào (52 câu)</button>` : ''}
    <h2>Hôm nay</h2><p class="small muted">${t.q} câu · ${t.q ? Math.round(t.c * 100 / t.q) : 0}% đúng · ${Math.round(t.ms / 60000)} phút</p>
    ${plan.map((p) => linkCard(p.href, p.icon, p.tone, p.title, p.sub)).join('')}
    <h2>Ôn tập</h2>
    <div class="grid2"><a class="card link" href="#/mistakes"><div class="row">${tile('error_book', 'red')}<div class="big">${due}</div></div><div class="small muted">câu sai đến hạn ôn (${open} đang mở)</div></a>
    <a class="card link" href="#/vocab/study"><div class="row">${tile('vocab', 'purple')}<div class="big">${cards}</div></div><div class="small muted">thẻ từ đến hạn</div></a></div>`;
  document.getElementById('placement')?.addEventListener('click', startPlacement);
  document.getElementById('placement2')?.addEventListener('click', startPlacement);
}
function todayPlan(daysLeft, dueM, dueC) {
  const out = [];
  out.push({ title: 'Từ vựng', sub: dueC ? `${dueC} thẻ đến hạn + từ mới` : `${S.settings.newPerDay} từ mới`, href: '#/vocab/study', icon: 'vocab', tone: 'purple' });
  const final = daysLeft != null && daysLeft <= 14;
  if (dueM) out.push({ title: 'Ôn câu sai', sub: `${dueM} câu đến hạn`, href: '#/mistakes', icon: 'error_book', tone: 'red' });
  if (final) out.push({ title: 'Đề thi thử', sub: 'Hai tuần cuối: làm đề full mỗi 3 ngày', href: '#/tests', icon: 'exam', tone: 'orange' });
  const weak = partAccuracy().filter((p) => p.t >= 10).sort((a, b) => a.c / a.t - b.c / b.t)[0];
  const lp = weak && weak.part <= 4 ? weak.part : [1, 2, 3, 4][new Date().getDate() % 4];
  out.push({ title: `Luyện nghe Part ${lp}`, sub: PART_NAMES[lp], href: `#/practice/${lp}`, icon: PART_ICON[lp], tone: 'blue' });
  out.push({ title: 'Ngữ pháp Part 5', sub: '10 câu', href: '#/practice/5', icon: 'edit', tone: 'green' });
  out.push({ title: 'Đọc hiểu Part 7', sub: PART_NAMES[7], href: '#/practice/7', icon: 'article', tone: 'green' });
  return out;
}
function startPlacement() {
  const tests = C.tests.filter((t) => t.type === 'PLACEMENT');
  const used = new Map(S.attempts.filter((a) => a.finishedAt).map((a) => [a.testId, a.finishedAt]));
  const t = tests.slice().sort((a, b) => (used.get(a.id) || 0) - (used.get(b.id) || 0))[0];
  startAttempt({ kind: 'PLACEMENT', testId: t.id, title: t.title, mode: 'exam', groupIds: t.items, limitMs: t.durationSec * 1000 });
}

// ------------------------------------------------------------ practice
function practiceHub() {
  ui({ title: 'Luyện tập', tab: 'practice' });
  const acc = Object.fromEntries(partAccuracy().map((p) => [p.part, p]));
  V().innerHTML = `<h2>Listening</h2>${[1, 2, 3, 4].map(partLink).join('')}<h2>Reading</h2>${[5, 6, 7].map(partLink).join('')}
    <h2>Từ và ngữ pháp</h2><div class="grid2">${[['#/lessons/vq', 'quiz', 'blue', 'Trắc nghiệm từ', 'Bài 10 từ theo chủ đề'], ['#/confusables', 'compare', 'orange', 'Từ dễ nhầm', 'affect hay effect?'],
      ['#/errors', 'spellcheck', 'red', 'Tìm chỗ sai', 'Chạm vào từ sai'], ['#/lessons/sb', 'puzzle', 'green', 'Ghép câu', 'Xếp từ thành câu']]
      .map(([h, i, t, a, b]) => `<a class="card link tool" href="${h}">${tile(i, t)}<b>${a}</b><span class="small muted">${b}</span></a>`).join('')}</div>
    <h2>Khác</h2>${linkCard('#/mistakes', 'error_book', 'red', 'Sổ tay câu sai', 'Ôn giãn cách 1 → 3 → 7 ngày')}
    ${linkCard('#/grammar', 'school', 'purple', 'Ngữ pháp', `${C.grammar.length} chủ đề`)}
    ${linkCard('#/roleplay', 'forum', 'orange', 'Đóng vai', 'Nói phần của bạn trong hội thoại Part 3')}
    ${linkCard('#/sw/SPEAKING', 'mic', 'orange', 'Speaking', 'Ghi âm theo đúng dạng đề, tự chấm')}${linkCard('#/sw/WRITING', 'keyboard', 'teal', 'Writing', 'Viết theo đúng dạng đề, tự chấm')}`;
  function partLink(p) { const a = acc[p]; return linkCard(`#/practice/${p}`, PART_ICON[p], partTone(p), `Part ${p} · ${PART_NAMES[p]}`,
    `${C.groups.filter((g) => g.part === p && isPractice(g)).length} nhóm câu${a ? ` · ${Math.round(a.c * 100 / a.t)}% đúng (${a.t} câu)` : ''}`); }
}
function practiceSetup(part) {
  ui({ title: `Part ${part} · ${PART_NAMES[part]}`, back: true, tab: 'practice' });
  const pool = C.groups.filter((g) => g.part === part && isPractice(g));
  const topics = [...new Set(pool.map((g) => g.topic))];
  const st = { count: part <= 2 || part === 5 ? 10 : 3, topic: null, diff: null, timed: false };
  const seen = new Set(S.attempts.flatMap((a) => Object.keys(a.answers)));
  const draw = () => {
    V().innerHTML = `<h2>Số nhóm câu</h2><div class="chips">${[3, 5, 10, 20].map((n) => `<button class="chip ${st.count === n ? 'on' : ''}" data-n="${n}">${n}</button>`).join('')}</div>
      <h2>Độ khó</h2><div class="chips">${[null, 1, 2, 3, 4, 5].map((d) => `<button class="chip ${st.diff === d ? 'on' : ''}" data-d="${d}">${d ?? 'Tất cả'}</button>`).join('')}</div>
      <h2>Chủ đề</h2><div class="chips"><button class="chip ${!st.topic ? 'on' : ''}" data-tp="">Tất cả</button>${topics.map((t) => `<button class="chip ${st.topic === t ? 'on' : ''}" data-tp="${t}">${esc(topicName(t))}</button>`).join('')}</div>
      ${part >= 5 ? `<label class="row card"><span class="grow">Tính giờ (${{ 5: 20, 6: 30, 7: 60 }[part]} giây/câu)</span><input type="checkbox" id="timed" ${st.timed ? 'checked' : ''}></label>` : ''}
      <button class="btn primary block" id="start" style="margin-top:18px">${ic('play')}Bắt đầu</button><p class="small muted">Câu chưa làm được ưu tiên.</p>`;
    V().querySelectorAll('[data-n]').forEach((b) => b.onclick = () => { st.count = +b.dataset.n; draw(); });
    V().querySelectorAll('[data-d]').forEach((b) => b.onclick = () => { st.diff = b.dataset.d === 'null' ? null : +b.dataset.d; draw(); });
    V().querySelectorAll('[data-tp]').forEach((b) => b.onclick = () => { st.topic = b.dataset.tp || null; draw(); });
    document.getElementById('timed')?.addEventListener('change', (e) => st.timed = e.target.checked);
    document.getElementById('start').onclick = () => {
      let gs = pool.filter((g) => (!st.topic || g.topic === st.topic) && (!st.diff || g.difficulty === st.diff));
      if (!gs.length) return alert('Không có câu nào khớp bộ lọc.');
      const fresh = shuffle(gs.filter((g) => !g.questions.some((q) => seen.has(q.id)))); const old = shuffle(gs.filter((g) => g.questions.some((q) => seen.has(q.id))));
      gs = [...fresh, ...old].slice(0, st.count);
      const n = gs.reduce((s, g) => s + g.questions.length, 0);
      startAttempt({ kind: 'PRACTICE', title: `Luyện Part ${part}`, mode: 'practice', groupIds: gs.map((g) => g.id), limitMs: st.timed ? n * { 5: 20, 6: 30, 7: 60 }[part] * 1000 : null });
    };
  };
  draw();
}
function partAccuracy() {
  const t = {};
  for (const a of S.attempts) for (const [qid, x] of Object.entries(a.answers)) { const g = C.groupOfQ.get(qid); if (!g) continue; const p = t[g.part] || (t[g.part] = { part: g.part, c: 0, t: 0 }); p.t++; if (x.correct) p.c++; }
  return Object.values(t);
}

// ------------------------------------------------------------ mistakes
function mistakes() {
  ui({ title: 'Sổ tay câu sai', back: true, tab: 'practice' });
  const open = openMistakes().sort((a, b) => a[1].next - b[1].next); const due = dueMistakes();
  const fixed = Object.values(S.mistakes).filter((m) => m.status === 'FIXED').length;
  V().innerHTML = `<div class="card hero"><div class="row">${tile('error_book', 'red')}<div class="grow"><b>${due.length}</b> câu đến hạn · ${open.length} đang mở · ${fixed} đã sửa</div></div>
    <p class="small muted">Câu sai được ôn lại sau 1, 3 rồi 7 ngày. Đúng 3 lần vào ngày đến hạn thì coi là đã sửa.</p></div>
    ${filterBar('mistakes', [{ key: 'all', label: 'Tất cả', count: open.length }, ...[1, 2, 3, 4, 5, 6, 7].map((p) => ({ key: String(p), label: `Part ${p}`, count: open.filter(([q]) => C.groupOfQ.get(q)?.part === p).length })).filter((o) => o.count)], picks.mistakes || 'all')}
    <button class="btn primary block" id="review" ${open.length ? '' : 'disabled'}>${ic('replay')}${due.length ? `Ôn ${Math.min(due.length, 20)} câu đến hạn` : 'Ôn các câu đang mở'}</button>
    <div class="card list">${open.filter(([qid]) => !picks.mistakes || picks.mistakes === 'all' || String(C.groupOfQ.get(qid)?.part) === picks.mistakes).slice(0, 60).map(([qid, m]) => { const q = C.qById.get(qid); const g = C.groupOfQ.get(qid); if (!q) return '';
      return `<div class="list-item">${tile(PART_ICON[g.part], partTone(g.part))}<div class="grow"><span class="small">${esc((q.stem || g.transcript?.[0]?.text || q.options[q.answer]).slice(0, 90))}</span>
      <div class="small muted">Part ${g.part} · sai ${m.wrong} lần · ${m.next <= Date.now() ? 'đến hạn' : 'ôn ngày ' + fmtDate(m.next)} · ${m.streak}/3</div></div></div>`; }).join('') || '<p class="muted center pad">Không có câu nào.</p>'}</div>`;
  bindFilter(V(), 'mistakes', mistakes);
  document.getElementById('review').onclick = () => {
    const ids = (due.length ? due : open.map(([id]) => id)).slice(0, 20);
    const gids = [...new Set(ids.map((q) => C.groupOfQ.get(q)?.id).filter(Boolean))];
    startAttempt({ kind: 'MISTAKES', title: 'Ôn câu sai', mode: 'practice', groupIds: gids });
  };
}

// ------------------------------------------------------------ tests
/** Short label of a test inside its category: "1".."20", or the form letter of a placement test. */
const testNo = (t, i) => (t.title.match(/số\s*(\d+)/) || t.title.match(/đề\s+([A-Z])\b/) || [, i + 1])[1];
function tests() {
  ui({ title: 'Thi thử', tab: 'tests' });
  const done = new Set(S.attempts.filter((a) => a.finishedAt && a.mode === 'exam').map((a) => a.testId));
  const best = {}; for (const a of S.attempts) if (a.finishedAt && a.testId && a.score?.total) best[a.testId] = Math.max(best[a.testId] || 0, a.score.total);
  const TYPES = [['FULL', 'Đề full', 'exam', 'orange'], ['LISTENING', 'Listening', 'headphones', 'blue'],
    ['READING', 'Reading', 'article', 'green'], ['MINI', 'Mini test', 'timer', 'teal'], ['PLACEMENT', 'Đầu vào', 'school', 'purple']];
  const hist = S.attempts.filter((a) => a.finishedAt).sort((a, b) => b.finishedAt - a.finishedAt).slice(0, 30);
  const cur = picks.tests || 'FULL';
  const options = [...TYPES.map(([k, label]) => ({ key: k, label, count: C.tests.filter((t) => t.type === k).length })), { key: 'HIST', label: 'Lịch sử', count: hist.length }];
  let body;
  if (cur === 'HIST') {
    body = hist.length ? hist.map((a) => `<a class="list-item" href="#/result/${a.id}">${tile('chart', 'blue')}<div class="grow"><b>${esc(a.title)}</b><div class="small muted">${fmtDateTime(a.finishedAt)}</div></div>
      <b>${a.score?.total ? '≈ ' + a.score.total : `${a.qids.filter((q) => a.answers[q]?.correct).length}/${a.qids.length}`}</b>${ic('chevron_right', 'chev')}</a>`).join('') : '<p class="muted center pad">Chưa có bài nào.</p>';
  } else {
    const [, , , tone] = TYPES.find(([k]) => k === cur);
    const list = C.tests.filter((t) => t.type === cur);
    const sub = `${(list[0].title.match(/\((\d+) câu\)/) || [, list[0].items.length])[1]} câu · ${Math.round(list[0].durationSec / 60)} phút`;
    const nDone = list.filter((t) => done.has(t.id)).length;
    body = `<p class="small muted">${sub} · đã làm ${nDone}/${list.length} đề. Chạm vào đề để chọn làm bài thi hoặc luyện tập.</p>
      <div class="testgrid">${list.map((t, i) => `<button class="tcell ${done.has(t.id) ? 'done' : ''}" data-test="${t.id}">
        <span class="tnum t-${tone}">${testNo(t, i)}</span>
        <span class="small">${best[t.id] ? `≈ ${best[t.id]}` : done.has(t.id) ? `${ic('check', 'inl')}Đã làm` : 'Chưa làm'}</span></button>`).join('')}</div>`;
  }
  V().innerHTML = filterBar('tests', options, cur) + body;
  bindFilter(V(), 'tests', tests);
  V().querySelectorAll('[data-test]').forEach((b) => b.onclick = () => {
    const t = C.tests.find((x) => x.id === b.dataset.test);
    const sheet = openSheet(`<div class="row">${tile(...TYPES.find(([k]) => k === t.type).slice(2, 4))}<div class="grow"><b>${esc(t.title)}</b>
        <div class="small muted">${Math.round(t.durationSec / 60)} phút${done.has(t.id) ? ' · đã làm, làm lại không tính vào điểm ước tính' : ''}</div></div></div>
      <p class="small muted" style="margin-top:12px">Làm bài thi: tính giờ, mỗi đoạn nghe phát một lần, có điểm ước tính. Luyện tập: không tính giờ, xem đáp án ngay sau mỗi câu.</p>
      <button class="btn primary block" data-mode="exam">${ic('timer')}Làm bài thi</button>
      <button class="btn block" data-mode="practice">${ic('practice')}Luyện tập</button>
      <button class="btn block ghost" data-close>Đóng</button>`);
    sheet.querySelector('[data-mode="exam"]').onclick = () => {
      if (done.has(t.id) && !confirm('Bạn đã làm đề này. Lần làm lại không tính vào điểm ước tính. Tiếp tục?')) return;
      startAttempt({ kind: t.type, testId: t.id, title: t.title, mode: 'exam', groupIds: t.items, limitMs: t.durationSec * 1000 });
    };
    sheet.querySelector('[data-mode="practice"]').onclick = () => startAttempt({ kind: 'PRACTICE', testId: null, title: t.title + ' (luyện)', mode: 'practice', groupIds: t.items });
  });
}

// ------------------------------------------------------------ vocab
function vocabHub() {
  ui({ title: 'Từ vựng', tab: 'vocab' });
  const due = dueCards().length; const total = Object.keys(S.cards).length;
  const known = Object.values(S.cards).filter((c) => c.ivl >= 21).length;
  const count = (t) => C.vocab.filter((v) => v.topic === t).length;
  const topics = [...new Set(C.vocab.map((v) => v.topic))].sort((a, b) => (a === 'general') - (b === 'general') || count(b) - count(a));
  V().innerHTML = `<div class="card hero"><div class="row">${tile('vocab', 'purple')}<div class="grow"><b>${due}</b> thẻ đến hạn · ${total} từ trong sổ · ${known} đã thuộc</div></div>
      <a class="btn primary block" href="#/vocab/study">${ic('play')}Học ngay</a>
      <a class="btn block" href="#/vocab/study/type">${ic('keyboard')}Ôn kiểu nhìn nghĩa, gõ từ</a></div>
    ${linkCard('#/mywords', 'playlist_add', 'teal', 'Từ của tôi', `${(S.myWords || []).length} từ tự thêm · từ gặp ngoài đời`)}
    ${leeches().length ? linkCard('#/vocab/leeches', 'lightbulb', 'red', 'Từ hay quên', `${leeches().length} từ đã quên từ ${LEECH_LAPSES} lần trở lên. Xem lại ví dụ và tự đặt câu với chúng.`) : ''}
    <label class="search">${ic('search')}<input type="search" id="q" placeholder="Tìm từ (tiếng Anh hoặc tiếng Việt)"></label><div id="res"></div>
    <h2>Chủ đề</h2><div class="topicgrid">${topics.map((t) => `<a class="card link topic" href="#/vocab/topic/${t}">${topicTile(t)}<b>${esc(topicName(t))}</b>
      <span class="small muted">${count(t)} từ${C.vocab.some((v) => v.topic === t && S.cards[v.id]) ? ` · ${C.vocab.filter((v) => v.topic === t && S.cards[v.id]).length} trong sổ` : ''}</span></a>`).join('')}</div>`;
  document.getElementById('q').oninput = (e) => {
    const s = e.target.value.trim().toLowerCase();
    document.getElementById('res').innerHTML = s.length < 2 ? '' : C.vocab.filter((v) => v.word.toLowerCase().startsWith(s) || v.meaningVi.toLowerCase().includes(s)).slice(0, 30).map(wordRow).join('');
  };
}
const wordRow = (v) => `<a class="list-item" href="#/word/${v.id}"><div class="grow"><b>${esc(v.word)}</b> <i class="small muted">${esc(v.pos || '')}</i><div class="small muted">${esc(v.meaningVi)}</div></div>${S.cards[v.id] ? '<span class="tag">Trong sổ</span>' : ''}</a>`;
function vocabTopic(t, shown = 50) {
  ui({ title: topicName(t), back: true, tab: 'vocab' });
  const all = C.vocab.filter((v) => v.topic === t).sort((a, b) => (a.level || 0) - (b.level || 0) || a.word.localeCompare(b.word));
  const levels = [...new Set(all.map((v) => v.level || 0))].sort((a, b) => a - b);
  const key = 'topic-' + t; const cur = picks[key] || 'all';
  const list = cur === 'all' ? all : cur === 'mine' ? all.filter((v) => S.cards[v.id]) : all.filter((v) => String(v.level || 0) === cur);
  const options = [{ key: 'all', label: 'Tất cả', count: all.length }, { key: 'mine', label: 'Trong sổ', count: all.filter((v) => S.cards[v.id]).length },
    ...levels.map((l) => ({ key: String(l), label: `Cấp ${l}`, count: all.filter((v) => (v.level || 0) === l).length }))];
  V().innerHTML = filterBar(key, options, cur) + `<div class="row card hero">${topicTile(t)}<div class="grow"><b>${list.length} từ</b><div class="small muted">${cur === 'all' ? 'Sắp theo cấp, từ dễ đến khó' : options.find((o) => o.key === cur).label}</div></div></div>
    <button class="btn primary block" id="addall">${ic('add')}Thêm ${list.length} từ này vào flashcard</button>
    <div class="card list">${list.slice(0, shown).map(wordRow).join('') || '<p class="muted center pad">Không có từ nào.</p>'}</div>
    ${list.length > shown ? `<button class="btn block" id="more">Xem thêm ${Math.min(50, list.length - shown)} từ (còn ${list.length - shown})</button>` : ''}`;
  bindFilter(V(), key, () => vocabTopic(t));
  document.getElementById('more')?.addEventListener('click', () => { const y = window.scrollY; vocabTopic(t, shown + 50); window.scrollTo(0, y); });
  document.getElementById('addall').onclick = () => { let n = 0; for (const v of list) if (!S.cards[v.id]) { S.cards[v.id] = newCard(); n++; } save(); alert(`Đã thêm ${n} từ.`); vocabTopic(t, shown); };
}
function wordDetail(id) {
  const v = C.vocabById.get(id); if (!v) return go('/vocab');
  ui({ title: v.word, back: true, tab: 'vocab' });
  const c = S.cards[id];
  V().innerHTML = `<div class="card">${wordCard(v, true)}</div>
    ${c ? `<p class="small muted">${c.state === 'NEW' ? 'Thẻ mới, chưa học' : `Ôn lại: ${fmtDateTime(c.due)} · khoảng ${Math.round(c.ivl)} ngày`}</p><button class="btn block" id="rm">${ic('delete')}Xóa khỏi flashcard</button>`
      : `<button class="btn primary block" id="add">${ic('add')}Thêm vào flashcard</button>`}`;
  V().querySelectorAll('[data-say]').forEach((b) => b.onclick = () => speak([{ text: v.word }]));
  appendConfusables(V(), v.word);
  document.getElementById('add')?.addEventListener('click', () => { S.cards[id] = newCard(); save(); wordDetail(id); });
  document.getElementById('rm')?.addEventListener('click', () => { if (confirm('Xóa từ này khỏi flashcard?')) { delete S.cards[id]; save(); wordDetail(id); } });
}
function vocabLeeches() {
  ui({ title: 'Từ hay quên', back: true, tab: 'vocab' });
  const ids = leeches();
  V().innerHTML = ids.length ? ids.map((id) => C.vocabById.get(id)).filter(Boolean).map((v) => wordRow(v).replace('</a>', `<span class="tag bad">quên ${S.cards[v.id].lapses} lần</span></a>`)).join('')
    : '<p class="muted center pad">Chưa có từ nào bị quên nhiều lần.</p>';
}
const hint = (w) => [...w].map((ch, i) => (i === 0 || !/[a-z]/i.test(ch) ? ch : '_')).join(' ');
const norm = (x) => x.trim().toLowerCase().replace(/\s+/g, ' ');
/** Flashcards. mode 'type' = see the meaning, type the word (review cards only; new words are always shown first). */
function study(mode) {
  const typing = mode === 'type';
  ui({ title: typing ? 'Nhìn nghĩa, gõ từ' : 'Học flashcard', back: true, tabs: false });
  const today = todayKey(); S.newToday = S.newToday?.day === today ? S.newToday : { day: today, n: 0 };
  let queue = shuffle(dueCards());
  const newLeft = typing ? 0 : Math.max(0, S.settings.newPerDay - S.newToday.n);
  let fresh = Object.entries(S.cards).filter(([, c]) => c.state === 'NEW').sort((a, b) => a[1].addedAt - b[1].addedAt).map(([id]) => id);
  if (fresh.length < newLeft) { // fill from the easiest words not in the notebook yet
    for (const v of C.vocab.slice().sort((a, b) => (a.level || 0) - (b.level || 0))) { if (fresh.length >= newLeft) break; if (!S.cards[v.id]) { S.cards[v.id] = newCard(); fresh.push(v.id); } }
  }
  queue = [...queue, ...fresh.slice(0, newLeft)];
  let flipped = false, done = 0, typed = null; let last = null; // last = what Undo puts back
  const rate = (id, c, r) => {
    last = { id, prev: { ...c }, queue: queue.slice(), newInc: c.state === 'NEW', done };
    if (c.state === 'NEW') S.newToday.n++;
    S.revlog = S.revlog || []; last.revlog = S.revlog.slice(); last.days = JSON.stringify(S.days[todayKey()] || null);
    if (c.state !== 'NEW') logReview(c.ivl, r); else logReview(0, r);
    S.cards[id] = review(c, r); save(); done++; queue.shift(); flipped = false; typed = null;
    navigator.vibrate?.(r === 1 ? [30, 40, 30] : 15);
    draw();
  };
  const undo = () => {
    if (!last) return;
    S.cards[last.id] = last.prev; if (last.newInc) S.newToday.n--; queue = last.queue; S.revlog = last.revlog;
    if (last.days !== 'null') S.days[todayKey()] = JSON.parse(last.days); else delete S.days[todayKey()]; done = last.done; last = null; flipped = false; typed = null; save(); draw();
  };
  const undoBtn = () => (last ? `<button class="btn block ghost" id="undo">${ic('undo')}Hoàn tác thẻ vừa chấm</button>` : '');
  const draw = () => {
    const now = Date.now();
    const learning = Object.entries(S.cards).filter(([id, c]) => (c.state === 'LEARNING' || c.state === 'RELEARNING') && c.due <= now + 60000 && !queue.includes(id)).map(([id]) => id);
    queue.push(...learning);
    if (!queue.length) {
      V().innerHTML = `<div class="card center pad"><div class="done-mark">${tile('check', 'green')}</div><h3>Xong phần hôm nay</h3><p class="muted">${done} lượt ôn.</p><a class="btn primary" href="#/vocab">Về Từ vựng</a></div>${undoBtn()}`;
      document.getElementById('undo')?.addEventListener('click', undo);
      return;
    }
    const id = queue[0]; const v = C.vocabById.get(id); const c = S.cards[id];
    if (!v) { queue.shift(); delete S.cards[id]; return draw(); }
    const asType = typing && c.state !== 'NEW';
    let front;
    if (asType) {
      front = `<div class="w2">${esc(v.meaningVi)}</div><div class="muted">(${esc(v.pos || '')}) ${esc(hint(v.word))}</div>
        <input id="typed" autocomplete="off" autocapitalize="off" spellcheck="false" placeholder="Gõ từ tiếng Anh" ${typed !== null ? 'disabled' : ''} value="${esc(typed ?? '')}">`;
      if (typed !== null) {
        const ok = norm(typed) === norm(v.word);
        front += `<p class="${ok ? 'ok' : 'bad'}"><b>${ok ? 'Đúng' : 'Chưa đúng'}: ${esc(v.word)}</b></p>${wordCard(v)}`;
      }
    } else front = flipped ? wordCard(v) : `<div class="w">${esc(v.word)}</div><div class="muted">${esc(v.ipaUs || '')}</div>`;
    const answered = asType ? typed !== null : flipped;
    V().innerHTML = `<div class="progress"><i style="width:${Math.round(100 * done / (done + queue.length))}%"></i></div>
      <p class="small muted center">Còn ${queue.length} thẻ ${c.state === 'NEW' ? '· <span class="tag">Từ mới</span>' : ''}</p>
      <div class="card flash ${answered ? 'turn' : ''}">${front}</div>
      ${asType ? (typed === null ? `<button class="btn primary block" id="check">${ic('check')}Kiểm tra</button>` : `<button class="btn primary block" id="next">Tiếp${ic('chevron_right', 'after')}</button>`)
        : flipped ? `<div class="rate">${['Quên', 'Khó', 'Được', 'Dễ'].map((l, i) => `<button class="btn ${i === 2 ? 'primary' : ''}" data-r="${i + 1}">${l}</button>`).join('')}</div>`
          : `<button class="btn primary block" id="flip">${ic('repeat')}Xem nghĩa</button>`}${undoBtn()}`;
    if (!asType) speakIfFront(v, flipped);
    V().querySelectorAll('[data-say]').forEach((b) => b.onclick = () => speak([{ text: v.word }]));
    document.getElementById('flip')?.addEventListener('click', () => { flipped = true; draw(); });
    document.getElementById('undo')?.addEventListener('click', undo);
    const input = document.getElementById('typed');
    const check = () => { if (!input.value.trim()) return; typed = input.value; navigator.vibrate?.(norm(typed) === norm(v.word) ? 15 : [30, 40, 30]); draw(); try { speak([{ text: v.word }]); } catch { /* iOS */ } };
    if (input && typed === null) { input.focus(); input.onkeydown = (e) => { if (e.key === 'Enter') check(); }; }
    document.getElementById('check')?.addEventListener('click', check);
    document.getElementById('next')?.addEventListener('click', () => rate(id, c, norm(typed) === norm(v.word) ? 3 : 1));
    V().querySelectorAll('[data-r]').forEach((b) => b.onclick = () => rate(id, c, +b.dataset.r));
  };
  draw();
}
function speakIfFront(v, flipped) { if (!flipped) try { speak([{ text: v.word }]); } catch { /* needs a tap on iOS */ } }

// ------------------------------------------------------------ grammar
function grammar() {
  ui({ title: 'Ngữ pháp', back: true, tab: 'practice' });
  const levels = [...new Set(C.grammar.map((g) => g.level))].sort((a, b) => a - b);
  const cur = picks.grammar || String(levels[0]);
  const list = C.grammar.filter((g) => cur === 'all' || String(g.level) === cur);
  V().innerHTML = filterBar('grammar', [...levels.map((l) => ({ key: String(l), label: `Cấp ${l}`, count: C.grammar.filter((g) => g.level === l).length })), { key: 'all', label: 'Tất cả', count: C.grammar.length }], cur) +
    `<div class="card list">${list.map((g) => `<a class="list-item" href="#/grammar/${g.id}">${tile('school', LEVEL_TONE(g.level))}<div class="grow"><b>${esc(g.title)}</b><div class="small muted">Cấp ${g.level}</div></div>${ic('chevron_right', 'chev')}</a>`).join('')}</div>`;
  bindFilter(V(), 'grammar', grammar);
}
function grammarTopic(id) {
  const g = C.grammar.find((x) => x.id === id); if (!g) return go('/grammar');
  ui({ title: g.title, back: true, tab: 'practice' });
  const pool = C.groups.filter((x) => x.part === 5 && isPractice(x) && x.questions[0].skillTag === g.skillTag);
  V().innerHTML = `<div class="md">${md(g.contentMd)}</div>${pool.length ? `<button class="btn primary block" id="ex">${ic('practice')}Làm ${Math.min(10, pool.length)} câu luyện tập</button>` : ''}`;
  document.getElementById('ex')?.addEventListener('click', () => startAttempt({ kind: 'PRACTICE', title: g.title, mode: 'practice', groupIds: shuffle(pool).slice(0, 10).map((x) => x.id) }));
}

// ------------------------------------------------------------ stats
function stats() {
  ui({ title: 'Thống kê', back: true, tab: 'more' });
  const est = currentEstimate(); const parts = partAccuracy().sort((a, b) => a.part - b.part);
  const skills = {}; const traps = {};
  for (const a of S.attempts) for (const [qid, x] of Object.entries(a.answers)) { const q = C.qById.get(qid); if (!q) continue;
    for (const [map, tag] of [[skills, q.skillTag], [traps, q.trapTag]]) if (tag) { const s = map[tag] || (map[tag] = { tag, c: 0, t: 0 }); s.t++; if (x.correct) s.c++; } }
  const weak = [...Object.values(skills).map((s) => ({ ...s, kind: 'skill' })), ...Object.values(traps).map((s) => ({ ...s, kind: 'trap' }))]
    .filter((s) => s.t >= 6 && s.c / s.t < 0.8).sort((a, b) => a.c / a.t - b.c / b.t).slice(0, 5);
  const days = Array.from({ length: 28 }, (_, i) => { const k = todayKey(Date.now() - (27 - i) * DAY); return [k, S.days[k] || { q: 0, ms: 0 }]; });
  let streak = 0; for (let d = Date.now(); S.days[todayKey(d)]?.q || S.days[todayKey(d)]?.ms; d -= DAY) streak++;
  const hist = firstAttempts().filter((a) => a.score?.total);
  V().innerHTML = `<div class="grid2"><div class="card center">${tile('chart', 'blue')}<div class="small muted">Ước tính</div><div class="big">${est.total || '—'}</div></div>
      <div class="card center">${tile('fire', 'orange')}<div class="small muted">Chuỗi ngày học</div><div class="big">${streak}</div></div></div>
    ${statsExtras()}
    <h2>Điểm qua các bài thi</h2>${hist.length ? hist.map((a) => `<div class="list-item"><span class="grow">${esc(a.title)} <span class="small muted">${fmtDate(a.finishedAt)}</span></span><b>${a.score.total}</b></div>`).join('') : '<p class="muted">Chưa có bài thi tính điểm.</p>'}
    <h2>Tỉ lệ đúng theo Part</h2>${parts.length ? parts.map((p) => `<div class="card"><div class="row">${tile(PART_ICON[p.part], partTone(p.part))}<span class="grow">Part ${p.part}</span><b>${Math.round(p.c * 100 / p.t)}%</b><span class="small muted">${p.t} câu</span></div><div class="bar"><i style="width:${p.c * 100 / p.t}%"></i></div></div>`).join('') : '<p class="muted">Chưa có dữ liệu.</p>'}
    <h2>Điểm yếu</h2>${weak.length ? weak.map((w, i) => `<div class="card"><div class="row"><div class="grow"><b>${esc(SKILL_VI(w.tag))}</b><div class="small muted">${w.kind === 'trap' ? 'Bẫy' : 'Kỹ năng'} · ${Math.round(w.c * 100 / w.t)}% đúng (${w.t} câu)</div></div><button class="btn sm" data-w="${i}">${ic('practice')}Luyện</button></div></div>`).join('') : '<p class="muted">Cần ít nhất 6 câu mỗi dạng để xác định điểm yếu.</p>'}
    <h2>28 ngày gần nhất</h2>${daysChart(days)}`;
  V().querySelectorAll('[data-w]').forEach((b) => b.onclick = () => {
    const w = weak[+b.dataset.w]; const field = w.kind === 'trap' ? 'trapTag' : 'skillTag';
    const seen = new Set(S.attempts.flatMap((a) => Object.keys(a.answers)));
    const gs = shuffle(C.groups.filter((g) => isPractice(g) && g.questions.some((q) => q[field] === w.tag))).sort((a, b) => (a.questions.some((q) => seen.has(q.id)) ? 1 : 0) - (b.questions.some((q) => seen.has(q.id)) ? 1 : 0));
    const pick = []; let n = 0; for (const g of gs) { if (n >= 12) break; pick.push(g.id); n += g.questions.length; }
    startAttempt({ kind: 'PRACTICE', title: 'Luyện: ' + SKILL_VI(w.tag), mode: 'practice', groupIds: pick });
  });
}

/** Minutes per day as bars (tap a bar to see the day), instead of a long list. */
function daysChart(days) {
  const max = Math.max(1, ...days.map(([, x]) => x.ms));
  const total = days.reduce((n, [, x]) => n + x.ms, 0);
  return `<div class="card"><div class="days">${days.map(([d, x]) => `<i title="${d}: ${x.q} câu, ${Math.round(x.ms / 60000)} phút" style="height:${x.ms ? Math.max(6, Math.round(100 * x.ms / max)) : 0}%"></i>`).join('')}</div>
    <div class="small muted">${days.filter(([, x]) => x.ms || x.q).length} ngày có học · tổng ${Math.round(total / 60000)} phút · ${days.reduce((n, [, x]) => n + x.q, 0)} câu</div></div>`;
}

// ------------------------------------------------------------ more + settings
function more() {
  ui({ title: 'Thêm', tab: 'more' });
  V().innerHTML = ['#/stats|Thống kê|Điểm, tỉ lệ đúng, điểm yếu|chart|blue', '#/roadmap|Lộ trình|Các unit theo mốc điểm|route|teal', '#/grammar|Ngữ pháp|Bài giảng + bài tập|school|purple',
    '#/sw/SPEAKING|Speaking|Ghi âm, tự chấm|mic|orange', '#/sw/WRITING|Writing|Viết, tự chấm|keyboard|teal', '#/mistakes|Sổ tay câu sai|Ôn giãn cách|error_book|red', '#/settings|Cài đặt|Giọng đọc, sao lưu|settings|blue',
    '#/guide|Hướng dẫn sử dụng|Mỗi ngày học gì, nên luyện mục nào|help|green']
    .map((s) => { const [h, t, d, i, tone] = s.split('|'); return linkCard(h, i, tone, t, d); }).join('') +
    `<p class="small muted center">Nội dung v${C.version} · dữ liệu lưu trong trình duyệt</p>`;
}
function roadmap() {
  ui({ title: 'Lộ trình', back: true, tab: 'more' });
  const levels = [...new Set(C.roadmap.map((u) => u.level))].sort((a, b) => a - b);
  const est = currentEstimate().total;
  const guess = est ? (est < 300 ? 0 : est < 450 ? 1 : est < 600 ? 2 : est < 750 ? 3 : est < 850 ? 4 : 5) : levels[0];
  const cur = picks.roadmap || String(levels.includes(guess) ? guess : levels[0]);
  V().innerHTML = filterBar('roadmap', levels.map((l) => ({ key: String(l), label: `Cấp ${l}`, count: C.roadmap.filter((u) => u.level === l).length })), cur) +
    C.roadmap.filter((u) => String(u.level) === cur).map((u, i) => `<div class="card"><div class="row">${tile('route', LEVEL_TONE(u.level))}<div class="grow"><div class="small muted">Unit ${i + 1}</div><b>${esc(u.title)}</b></div></div><p class="small muted">${esc(u.description || '')}</p>
    <div class="chips">${(u.grammarTopicIds || []).map((g) => `<a class="chip" href="#/grammar/${g}">${ic('school', 'inl')}${esc(C.grammar.find((x) => x.id === g)?.title || g)}</a>`).join('')}
    ${(u.practice || []).map((p) => `<a class="chip" href="#/practice/${p.part}">${ic(PART_ICON[p.part], 'inl')}Part ${p.part}</a>`).join('')}</div></div>`).join('');
  bindFilter(V(), 'roadmap', roadmap);
}
function settings() {
  ui({ title: 'Cài đặt', back: true, tab: 'more' });
  const s = S.settings;
  V().innerHTML = `<h2>Giọng đọc</h2><div class="chips">${['US', 'UK', 'AU', 'CA'].map((a) => `<button class="chip ${s.accent === a ? 'on' : ''}" data-a="${a}">${a}</button>`).join('')}</div>
    <div class="chips">${[0.75, 0.9, 1, 1.1, 1.25].map((r) => `<button class="chip ${s.rate == r ? 'on' : ''}" data-r="${r}">${r}×</button>`).join('')}</div>
    <button class="btn block" id="test">${ic('volume')}Nghe thử</button>
    <h2>Từ mới mỗi ngày</h2><div class="chips">${[5, 10, 15, 20, 30].map((n) => `<button class="chip ${s.newPerDay === n ? 'on' : ''}" data-n="${n}">${n}</button>`).join('')}</div>
    <h2>Mức ghi nhớ mong muốn: <span id="retv">${Math.round((s.retention || 0.9) * 100)}</span>%</h2>
    <input type="range" id="ret" min="80" max="95" step="1" value="${Math.round((s.retention || 0.9) * 100)}" style="width:100%">
    <p class="small muted">Cao hơn thì nhớ chắc hơn nhưng phải ôn nhiều thẻ hơn mỗi ngày.</p>
    <h2>Mục tiêu</h2><div class="chips">${[450, 550, 650, 750, 850, 900].map((t) => `<button class="chip ${S.profile?.target === t ? 'on' : ''}" data-t="${t}">${t}</button>`).join('')}</div>
    <input type="date" id="exam" value="${S.profile?.examDate || ''}">
    <h2>Sao lưu</h2><button class="btn block" id="export">${ic('download')}Sao lưu ra file</button><label class="btn block">${ic('upload')}Khôi phục từ file<input type="file" id="import" accept=".json,application/json" hidden></label>
    <p class="small muted">Dữ liệu nằm trong trình duyệt. Safari có thể xóa dữ liệu của trang web lâu không mở; hãy sao lưu định kỳ.</p>
    <h2>Khác</h2><button class="btn block" id="reset" style="color:var(--bad);border-color:var(--bad)">${ic('delete')}Xóa toàn bộ tiến độ</button>`;
  const re = () => { save(); settings(); };
  V().querySelectorAll('[data-a]').forEach((b) => b.onclick = () => { s.accent = b.dataset.a; re(); });
  V().querySelectorAll('[data-r]').forEach((b) => b.onclick = () => { s.rate = +b.dataset.r; re(); });
  V().querySelectorAll('[data-n]').forEach((b) => b.onclick = () => { s.newPerDay = +b.dataset.n; re(); });
  V().querySelectorAll('[data-t]').forEach((b) => b.onclick = () => { S.profile.target = +b.dataset.t; re(); });
  document.getElementById('ret').oninput = (e) => { document.getElementById('retv').textContent = e.target.value; };
  document.getElementById('ret').onchange = (e) => { s.retention = +e.target.value / 100; save(); };
  document.getElementById('exam').onchange = (e) => { S.profile.examDate = e.target.value || null; save(); };
  document.getElementById('test').onclick = () => speak([{ text: 'Welcome to your TOEIC practice. The meeting has been moved to Thursday afternoon.' }]);
  document.getElementById('export').onclick = async () => {
    const blob = new Blob([JSON.stringify({ app: 'learn-toeic-web', at: Date.now(), data: S })], { type: 'application/json' });
    S.lastBackupAt = Date.now(); save();
    const name = `toeic-backup-${todayKey()}.json`; const file = new File([blob], name, { type: 'application/json' });
    if (navigator.canShare?.({ files: [file] })) { try { await navigator.share({ files: [file] }); return; } catch { /* fall back to download */ } }
    const a = document.createElement('a'); a.href = URL.createObjectURL(blob); a.download = name; a.click();
  };
  document.getElementById('import').onchange = async (e) => {
    const f = e.target.files[0]; if (!f) return;
    try { const j = JSON.parse(await f.text()); if (j.app !== 'learn-toeic-web' || !j.data) throw new Error('Không phải file sao lưu của app');
      if (!confirm('Thay toàn bộ tiến độ hiện tại bằng file này?')) return; replaceStore(j.data); alert('Đã khôi phục.'); go('/'); }
    catch (err) { alert('File không hợp lệ: ' + err.message); }
  };
  document.getElementById('reset').onclick = () => { if (confirm('Xóa toàn bộ tiến độ? Không thể hoàn tác.') && confirm('Chắc chắn?')) { resetStore(); go('/'); } };
}

// ------------------------------------------------------------ router
const routes = [
  [/^\/$/, home], [/^\/practice$/, practiceHub], [/^\/practice\/(\d)$/, (p) => practiceSetup(+p)], [/^\/mistakes$/, mistakes],
  [/^\/tests$/, tests], [/^\/session\/(\w+)$/, renderSession], [/^\/result\/(\w+)$/, renderResult], [/^\/review\/(\w+)$/, (id) => renderReview(id)],
  [/^\/review\/(\w+)\/wrong$/, (id) => renderReview(id, true)], [/^\/vocab$/, vocabHub], [/^\/vocab\/study$/, () => study()], [/^\/vocab\/study\/type$/, () => study('type')], [/^\/vocab\/leeches$/, vocabLeeches], [/^\/vocab\/topic\/(\w+)$/, vocabTopic],
  [/^\/word\/([\w-]+)$/, wordDetail], [/^\/grammar$/, grammar], [/^\/grammar\/(\w+)$/, grammarTopic], [/^\/stats$/, stats], [/^\/more$/, more],
  [/^\/roadmap$/, roadmap], [/^\/settings$/, settings], [/^\/sw\/(SPEAKING|WRITING)$/, renderSwHub], [/^\/sw\/task\/([\w-]+)$/, renderSwTask],
  ...extraRoutes,
];
// Each new screen fades and rises a little into place (CSS .enter; off with reduced motion).
function enterView() {
  const v = V();
  v.classList.remove('enter');
  void v.offsetWidth;
  v.classList.add('enter');
}
// Each history entry remembers its scroll position: new pages open at the top, Back returns to where you were.
let scrollTick = 0;
if ('scrollRestoration' in history) history.scrollRestoration = 'manual';
window.addEventListener('scroll', () => { clearTimeout(scrollTick); scrollTick = setTimeout(() => history.replaceState({ ...(history.state || {}), y: window.scrollY }, ''), 80); }, { passive: true });
function route() {
  stopSpeech();
  const y = history.state?.y;
  setTimeout(() => window.scrollTo(0, y || 0), 0);
  const path = location.hash.replace(/^#/, '') || '/';
  if (!S.profile && path !== '/') return go('/', true);
  for (const [re, fn] of routes) { const m = path.match(re); if (m) { fn(...m.slice(1)); enterView(); return; } }
  go('/', true);
}

(async () => {
  loadStore();
  try { await loadContent(); mergeMyWords(); } catch (e) { V().innerHTML = `<p class="bad pad center">Không tải được nội dung (${esc(e.message)}). Kiểm tra kết nối rồi mở lại.</p>`; return; }
  window.addEventListener('hashchange', route);
  route();
  if ('serviceWorker' in navigator) navigator.serviceWorker.register('sw.js').catch(() => {});
})();
export { uid };
