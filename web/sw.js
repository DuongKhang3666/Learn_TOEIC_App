// Offline cache. VERSION is replaced at build time (content version + build stamp).
const VERSION = '__VERSION__';
const CACHE = 'toeic-' + VERSION;
const SHELL = ['./', 'index.html', 'style.css', 'manifest.webmanifest', 'js/app.js', 'js/core.js', 'js/ui.js', 'js/session.js', 'js/speakwrite.js', 'js/icons.js', 'js/extras.js',
  'fonts/lexend.woff2', 'icons/icon-180.png', 'icons/icon-192.png', 'icons/icon-512.png', 'content/manifest.json', 'content/q_part1.json', 'content/q_part2.json',
  'content/q_part3.json', 'content/q_part4.json', 'content/q_part5.json', 'content/q_part6.json', 'content/q_part7.json', 'content/vocab.json',
  'content/grammar.json', 'content/sw.json', 'content/tests.json', 'content/roadmap.json',
  'content/confusables.json', 'content/errors.json', 'content/guide.json'];
self.addEventListener('install', (e) => { e.waitUntil(caches.open(CACHE).then((c) => c.addAll(SHELL)).then(() => self.skipWaiting())); });
self.addEventListener('activate', (e) => {
  e.waitUntil(caches.keys().then((keys) => Promise.all(keys.filter((k) => k !== CACHE).map((k) => caches.delete(k)))).then(() => self.clients.claim()));
});
self.addEventListener('fetch', (e) => {
  if (e.request.method !== 'GET') return;
  e.respondWith(caches.match(e.request, { ignoreSearch: true }).then((hit) => hit || fetch(e.request).then((res) => {
    if (res.ok && new URL(e.request.url).origin === location.origin) { const copy = res.clone(); caches.open(CACHE).then((c) => c.put(e.request, copy)); }
    return res;
  })));
});
