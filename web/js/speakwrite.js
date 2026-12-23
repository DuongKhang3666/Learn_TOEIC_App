// Speaking & Writing practice: timers, recording (Speaking), word count (Writing), self-scoring, history.
import { C, S, save, esc, fmtClock, fmtDateTime, speak, stopSpeech } from './core.js';
import { ui, ic, tile, filterBar, bindFilter, picks } from './ui.js';

export const maxScore = (t) => t.skill === 'SPEAKING' ? (t.taskNo === 11 ? 5 : 3) : (t.taskNo <= 5 ? 3 : t.taskNo <= 7 ? 4 : 5);
const V = () => document.getElementById('view');
const words = (s) => (s.trim().match(/[A-Za-z0-9'’-]+/g) || []).length;

export function renderSwHub(skill) {
  ui({ title: skill === 'SPEAKING' ? 'Speaking' : 'Writing', back: true, tab: 'practice' });
  const tasks = C.sw.filter((t) => t.skill === skill);
  const sets = [...new Set(tasks.map((t) => t.setId))];
  const last = (id) => S.sw.filter((r) => r.taskId === id).sort((a, b) => b.at - a.at)[0];
  const key = 'sw-' + skill;
  const scored = (s) => tasks.filter((t) => t.setId === s && last(t.id)).length;
  const firstOpen = sets.find((s) => scored(s) < tasks.filter((t) => t.setId === s).length) || sets[0];
  const cur = picks[key] || firstOpen;
  const icon = skill === 'SPEAKING' ? ['mic', 'orange'] : ['keyboard', 'teal'];
  V().innerHTML = filterBar(key, sets.map((s, i) => ({ key: s, label: `Bộ ${i + 1}`, count: scored(s) ? `${scored(s)}/${tasks.filter((t) => t.setId === s).length}` : null })), cur) +
    `<p class="small muted">Mỗi bộ có ${skill === 'SPEAKING' ? 11 : 8} câu theo đúng dạng đề thật. Làm xong tự chấm theo thang điểm của câu.</p>
    <div class="card list">${tasks.filter((t) => t.setId === cur).sort((a, b) => a.taskNo - b.taskNo).map((t) => { const l = last(t.id);
      return `<a class="list-item" href="#/sw/task/${t.id}">${tile(...icon)}<div class="grow"><b>Câu ${t.taskNo}</b><div class="small muted">${esc(t.prompt.slice(0, 80))}…</div></div>${l ? `<span class="tag">${l.score}/${maxScore(t)}</span>` : ''}${ic('chevron_right', 'chev')}</a>`; }).join('')}</div>`;
  bindFilter(V(), key, () => renderSwHub(skill));
}

let rec = null, timerId = null;
export function renderSwTask(id) {
  const t = C.swById.get(id); if (!t) return history.back();
  const speaking = t.skill === 'SPEAKING';
  ui({ title: `${speaking ? 'Speaking' : 'Writing'} · Câu ${t.taskNo}`, back: true, tabs: false });
  const st = { phase: 'ready', left: 0, audioUrl: null, text: '', saved: false };
  const hist = () => S.sw.filter((r) => r.taskId === id).sort((a, b) => b.at - a.at);
  const stopAll = () => { clearInterval(timerId); if (rec && rec.state !== 'inactive') rec.stop(); stopSpeech(); };
  const countdown = (sec, onDone) => { st.left = sec; clearInterval(timerId); timerId = setInterval(() => {
    if (!document.getElementById('swtask')) return stopAll();
    st.left--; const el = document.getElementById('clock'); if (el) el.textContent = fmtClock(st.left * 1000); if (st.left <= 0) { clearInterval(timerId); onDone(); } }, 1000); };
  const beep = () => { try { const ctx = new (window.AudioContext || window.webkitAudioContext)(); const o = ctx.createOscillator(); o.frequency.value = 880; o.connect(ctx.destination); o.start(); o.stop(ctx.currentTime + 0.25); } catch { /* no audio */ } };

  async function startResponse() {
    st.phase = 'answer'; beep();
    if (speaking) {
      try {
        const stream = await navigator.mediaDevices.getUserMedia({ audio: true });
        const chunks = []; rec = new MediaRecorder(stream);
        rec.ondataavailable = (e) => chunks.push(e.data);
        rec.onstop = () => { stream.getTracks().forEach((x) => x.stop()); st.audioUrl = URL.createObjectURL(new Blob(chunks, { type: rec.mimeType })); draw(); };
        rec.start();
      } catch { st.noMic = true; }
    }
    draw(); countdown(t.responseSec, finishResponse);
  }
  function finishResponse() { clearInterval(timerId); if (rec && rec.state !== 'inactive') rec.stop(); st.phase = 'done'; draw(); }

  const draw = () => {
    const h = hist(); const max = maxScore(t);
    V().innerHTML = `<div id="swtask">
      <div class="card"><p style="white-space:pre-wrap">${esc(t.prompt)}</p>
        ${t.infoText ? `<div class="passage">${esc(t.infoText)}</div>` : ''}
        ${t.imageDescription ? `<div class="photo"><div class="small muted">Ảnh (mô tả)</div>${esc(t.imageDescription)}</div>` : ''}
        ${(t.requiredWords || []).length ? `<p><b>Từ bắt buộc:</b> ${t.requiredWords.map(esc).join(' / ')}</p>` : ''}
        ${speaking && t.taskNo >= 5 ? `<button class="btn sm" id="hear">${ic('volume')}Nghe đề</button>` : ''}</div>
      ${st.phase === 'ready' ? `<button class="btn primary block" id="start">${ic(speaking ? 'mic' : 'keyboard')}Bắt đầu (${t.prepSec ? `chuẩn bị ${t.prepSec}s, ` : ''}${speaking ? 'trả lời' : 'viết'} ${fmtClock(t.responseSec * 1000)})</button>` : ''}
      ${st.phase === 'prep' ? `<p class="center muted">Chuẩn bị</p><div class="timer" id="clock">${fmtClock(st.left * 1000)}</div><button class="btn block" id="skip">Bắt đầu trả lời ngay</button>` : ''}
      ${st.phase === 'answer' ? `<p class="center muted">${speaking ? (st.noMic ? 'Không dùng được micro — vẫn nói để luyện' : 'Đang ghi âm') : 'Đang viết'}</p><div class="timer" id="clock">${fmtClock(st.left * 1000)}</div>` : ''}
      ${!speaking && st.phase !== 'ready' ? `<textarea id="txt" ${st.phase === 'done' ? 'readonly' : ''} placeholder="Viết câu trả lời…">${esc(st.text)}</textarea><p class="small muted" id="wc">${words(st.text)} từ</p>` : ''}
      ${st.phase === 'answer' ? `<button class="btn primary block" id="end">${ic(speaking ? 'stop' : 'check')}${speaking ? 'Dừng' : 'Nộp'}</button>` : ''}
      ${st.phase === 'done' ? `
        ${st.audioUrl ? `<audio controls src="${st.audioUrl}" style="width:100%"></audio><p class="small muted">Bản ghi chỉ giữ tới khi rời màn này.</p>` : ''}
        <div class="card"><h3>Câu mẫu</h3><p>${esc(t.sampleAnswer)}</p>${speaking ? `<button class="btn sm" id="sample">${ic('volume')}Nghe câu mẫu</button>` : ''}
          <h3 style="margin-top:10px">Cách làm</h3><p class="small">${esc(t.template)}</p>
          ${(t.usefulPhrases || []).length ? `<h3 style="margin-top:10px">Cụm từ hữu ích</h3><p class="small">${t.usefulPhrases.map(esc).join(' · ')}</p>` : ''}</div>
        <h2>Tự chấm (0–${max})</h2><div class="chips">${Array.from({ length: max + 1 }, (_, i) => `<button class="chip" data-s="${i}" ${st.saved ? 'disabled' : ''}>${i}</button>`).join('')}</div>
        ${st.saved ? '<p class="ok">Đã lưu điểm.</p>' : ''}<button class="btn block" id="again">${ic('replay')}Làm lại</button>` : ''}
      ${h.length ? `<h2>Lịch sử</h2>${h.slice(0, 20).map((r, i) => { const prev = h[i + 1]; const d = prev ? r.score - prev.score : null;
        return `<div class="list-item"><span class="grow small">${fmtDateTime(r.at)}${r.text ? ` · ${words(r.text)} từ` : ''}</span>${d != null ? `<span class="small ${d >= 0 ? 'ok' : 'bad'}">${d > 0 ? '+' : ''}${d} so với lần trước</span>` : ''}<b>${r.score}/${max}</b></div>`; }).join('')}` : ''}</div>`;
    const $ = (s) => document.getElementById(s);
    $('hear')?.addEventListener('click', () => speak([{ text: t.prompt }]));
    $('sample')?.addEventListener('click', () => speak([{ text: t.sampleAnswer }]));
    $('start')?.addEventListener('click', () => { if (t.prepSec) { st.phase = 'prep'; draw(); countdown(t.prepSec, startResponse); } else startResponse(); });
    $('skip')?.addEventListener('click', () => { clearInterval(timerId); startResponse(); });
    $('end')?.addEventListener('click', finishResponse);
    $('again')?.addEventListener('click', () => { Object.assign(st, { phase: 'ready', audioUrl: null, text: '', saved: false }); draw(); });
    const ta = $('txt'); if (ta) { ta.oninput = () => { st.text = ta.value; $('wc').textContent = words(ta.value) + ' từ'; }; if (st.phase === 'answer') ta.focus(); }
    V().querySelectorAll('[data-s]').forEach((b) => b.onclick = () => { S.sw.push({ taskId: id, at: Date.now(), score: +b.dataset.s, text: speaking ? null : st.text }); save(); st.saved = true; draw(); });
  };
  draw();
}
