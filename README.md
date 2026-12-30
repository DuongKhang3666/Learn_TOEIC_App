# Learn TOEIC — tự học TOEIC 4 kỹ năng trên Android và iPhone

Ứng dụng cá nhân để tự học **TOEIC Listening & Reading** và **Speaking & Writing**: app Android và bản web (PWA) cho iPhone, máy tính.
Chạy hoàn toàn **offline**, **không AI**, **không quảng cáo**, **không tài khoản**, không dịch vụ trả phí.
Mọi câu hỏi, từ vựng và bài ngữ pháp được viết riêng cho app; không chứa nội dung có bản quyền của ETS.

- **Bản web cho iPhone / máy tính:** <https://duongkhang3666.github.io/Learn_TOEIC_App/app/>
- **Tải APK Android:** [Releases](https://github.com/DuongKhang3666/Learn_TOEIC_App/releases/latest)
- **Trang giới thiệu:** <https://duongkhang3666.github.io/Learn_TOEIC_App/>
- **Thiết kế chi tiết và nhật ký tiến độ:** [TOEIC_APP_SPEC.md](TOEIC_APP_SPEC.md)

| | |
|---|---|
| Phiên bản | 1.1.0 |
| Android | 8.0 trở lên (minSdk 26, targetSdk 37) |
| Dung lượng APK | ≈ 270 MB, kèm toàn bộ nội dung, ảnh Part 1 và giọng đọc neural |
| iPhone, iPad, máy tính | Bản web, thêm vào màn hình chính là dùng như app |
| Ngôn ngữ giao diện | Tiếng Việt |
| Dữ liệu | Chỉ lưu trên máy; sao lưu ra file JSON |

## Giao diện

Ảnh chụp bản web ở kích thước iPhone, với dữ liệu học mẫu của khoảng một tháng.

<table>
<tr>
<td align="center"><img src="docs/screenshots/home.jpg" width="200" alt="Trang chủ"><br><sub>Trang chủ: mục tiêu ngày, điểm ước tính, việc hôm nay</sub></td>
<td align="center"><img src="docs/screenshots/practice.jpg" width="200" alt="Luyện tập"><br><sub>Luyện theo Part, kèm tỉ lệ đúng</sub></td>
<td align="center"><img src="docs/screenshots/part1.jpg" width="200" alt="Part 1"><br><sub>Part 1 có ảnh thật, giải thích tiếng Việt</sub></td>
<td align="center"><img src="docs/screenshots/part3.jpg" width="200" alt="Part 3"><br><sub>Part 3: đáp án, câu trích dẫn, transcript</sub></td>
</tr>
<tr>
<td align="center"><img src="docs/screenshots/tests.jpg" width="200" alt="Thi thử"><br><sub>Thi thử chia theo loại đề, lưới số đề</sub></td>
<td align="center"><img src="docs/screenshots/result.jpg" width="200" alt="Kết quả"><br><sub>Kết quả: điểm quy đổi L/R, theo Part</sub></td>
<td align="center"><img src="docs/screenshots/vocab.jpg" width="200" alt="Từ vựng"><br><sub>Từ vựng: 19 chủ đề, thẻ đến hạn</sub></td>
<td align="center"><img src="docs/screenshots/flashcard.jpg" width="200" alt="Flashcard"><br><sub>Flashcard FSRS-6</sub></td>
</tr>
<tr>
<td align="center"><img src="docs/screenshots/stats.jpg" width="200" alt="Thống kê"><br><sub>Thống kê: điểm các bài thi, tỉ lệ theo Part</sub></td>
<td align="center"><img src="docs/screenshots/roadmap.jpg" width="200" alt="Lộ trình"><br><sub>Lộ trình theo cấp, unit và Part cần luyện</sub></td>
<td align="center"><img src="docs/screenshots/speaking.jpg" width="200" alt="Speaking"><br><sub>Speaking: 20 bộ đề, chia theo bộ</sub></td>
<td align="center"><img src="docs/screenshots/home-dark.jpg" width="200" alt="Giao diện tối"><br><sub>Giao diện tối</sub></td>
</tr>
</table>

---

## Chức năng

### Bắt đầu và lộ trình
- **Onboarding:** nhập điểm mục tiêu (450 → 900+), ngày thi dự kiến và số phút học mỗi ngày.
- **Placement test:** 6 đề × 52 câu (đề A–F), mỗi Part bằng khoảng 1/4 đề thật (P1 2 ảnh · P2 6 · P3 3 hội thoại · P4 3 bài nói · P5 8 · P6 1 đoạn · P7 3 đoạn đơn + 1 bộ đa đoạn), ước tính điểm L&R ban đầu. Khi làm lại, app chọn đề lâu chưa làm nhất.
- **Lộ trình theo mốc điểm:** 22 unit phủ 30 chủ đề ngữ pháp, mỗi unit có bài kiểm tra cuối unit. Bài kiểm tra gồm đúng các Part mà unit luyện, chia số câu theo tỉ lệ đề thật (ví dụ Part 2 + Part 5 là 5 + 5, Part 3 + Part 5 là 2 hội thoại + 5 câu).
- **Kế hoạch hằng ngày tự sinh:**
  - Thời gian chia cho từ vựng, ngữ pháp, nghe, đọc và Speaking/Writing, nghiêng về Part yếu nhất.
  - Nhiệm vụ tự đánh dấu là xong khi bạn học. Nếu bỏ lỡ vài ngày, phần còn thiếu được dồn bù.
  - Hai tuần cuối trước ngày thi: đề full mỗi 3 ngày và ôn lỗi mỗi ngày.
- **Nhắc học** bằng thông báo theo giờ bạn chọn.

### Luyện Listening & Reading (Part 1–7)
- **Luyện theo Part**, theo chủ đề hoặc độ khó.
  - Chế độ luyện tập hiện đáp án và giải thích tiếng Việt ngay.
  - Chế độ thi chỉ cho nghe một lần, không xem gì cho tới khi nộp bài.
- **Audio:**
  - Giọng neural (Piper) thu sẵn cho mọi câu thoại, nằm ngay trong APK, không cần mạng; câu nào thiếu thì đọc bằng TTS của máy.
  - Có giọng Mỹ, Anh, Úc, Canada; chỉnh được tốc độ 0.75×–1.25×.
- **Transcript Part 3/4:**
  - Ẩn cho tới khi bạn trả lời xong cả nhóm câu, để bạn nghe trước rồi mới đọc.
  - Câu đang phát được tô sáng; nút ▶ để **nghe lại riêng một câu thoại**.
- **Part 1 có ảnh thật:** 334 ảnh CC0 từ Wikimedia Commons, có sẵn trong app (mọi nhóm Part 1: 200 nhóm luyện tập, 6 ảnh mỗi đề full, placement và đề cuối unit).
- **Tra từ ngay trong câu hỏi:** chạm vào một từ để xem nghĩa, phiên âm, ví dụ và **thêm vào flashcard**. Chức năng này tắt ở chế độ thi.
- **Luyện tính giờ** cho Part 5–7, theo nhịp 20 / 30 / 60 giây mỗi câu.
- **Bookmark và ghi chú** cho từng câu.

### Thi thử
- **20 đề full** (200 câu, 120 phút), đúng bố cục đề thật: 6 / 25 / 39 / 30 / 30 / 16 / 54 câu cho Part 1–7.
- **20 đề Listening** và **20 đề Reading** riêng (mỗi đề 100 câu).
- **Mini test** để kiểm tra nhanh.
- **Quy đổi điểm:** từ số câu đúng ra thang điểm 5–495 cho mỗi phần (bảng quy đổi xấp xỉ).
- **Hiệu chỉnh theo điểm thật:** nhập điểm thi thật hoặc điểm sách ETS để app điều chỉnh cách quy đổi.
- **Làm dở:**
  - Bài đang làm được tự lưu; tiếp tục được sau khi thoát app.
  - Khi có cuộc gọi đến, bài thi tạm dừng.
- **Xem lại từng câu:** đáp án, giải thích, transcript, bản dịch.
- **Làm lại đề:** app cảnh báo trước. Lần làm lại không tính vào điểm ước tính, vì bạn đã biết đáp án.

### Sổ tay lỗi sai (ôn giãn cách)
- **Lưu tự động:** câu làm sai được đưa vào sổ ngay.
- **Lịch ôn giãn cách:** câu sai đến hạn ôn sau **1 → 3 → 7 ngày**.
  - Trả lời đúng chỉ được tính khi câu đã đến hạn và khác ngày với lần trước.
  - Đúng 3 lần đến hạn thì câu được đánh dấu "đã sửa".
- **Trang chủ** báo số câu đến hạn; nút "Ôn lỗi" lấy những câu đến hạn trước.

### Từ vựng và ngữ pháp
- **Kho từ:** 3.008 từ, 19 chủ đề. Mỗi từ có phiên âm US/UK, nghĩa tiếng Việt, định nghĩa, ví dụ, cụm từ đi kèm và họ từ.
- **Ví dụ thật:** mỗi từ kèm các câu trong chính app có dùng từ đó (mục "Gặp trong câu hỏi của app").
- **Flashcard SRS** theo thuật toán FSRS-6 (thuật toán mặc định của Anki hiện nay), có hoàn tác lần chấm và danh sách "từ hay quên".
  - Bài học trộn nhiều dạng: thẻ lật, chọn nghĩa, điền từ, nghe rồi viết.
- **Ngữ pháp:** 30 chủ đề, mỗi chủ đề có bài giảng và bài tập Part 5.
- **Từ của tôi:** tự thêm từ gặp ngoài đời vào flashcard; nếu từ đã có trong kho, app điền sẵn nghĩa.

### Bài luyện cố định (nhớ điểm cao nhất, từ 70% là đạt)
- **Trắc nghiệm từ:** mỗi chủ đề và cấp chia thành bài 10 từ, 4 dạng (chọn nghĩa, chọn từ, nghe chọn từ, trộn); app chỉ ra bài nên làm tiếp.
- **Từ dễ nhầm:** 66 nhóm hay gặp ở Part 5/6 (affect/effect, rise/raise, lie/lay…), mỗi nhóm có cách phân biệt, ví dụ có giọng đọc và câu luyện điền từ. Trang từ vựng có mục "Dễ nhầm với".
- **Tìm chỗ sai:** 150 câu theo 15 chủ điểm ngữ pháp; chạm vào từ dùng sai để xem câu đúng, nghĩa và lý do.
- **Ghép câu:** xem nghĩa tiếng Việt rồi chạm các từ để ghép lại câu tiếng Anh.
- **Đóng vai Part 3:** chọn một người nói, app đọc phần người kia; đến lượt bạn chỉ hiện nghĩa tiếng Việt để bạn tự nói, rồi xem và nghe câu mẫu.

### Luyện nghe chuyên sâu
- **Dictation (nghe chép):** nghe từng câu rồi gõ lại; chỗ sai được tô màu theo từng từ, có gợi ý.
- **Shadowing (nghe nhại):**
  - Chữ chạy theo audio kiểu karaoke; lặp lại được một đoạn A–B.
  - Ghi âm giọng bạn để nghe lại và so sánh.
  - Chấm % khớp bằng nhận dạng giọng nói của máy.

### Speaking & Writing (tự chấm, không AI)
- **Kho đề:** 20 bộ Speaking (11 câu) và 20 bộ Writing (8 câu), theo đúng dạng câu và thời gian của đề thật.
- **Speaking:**
  - Đếm giờ chuẩn bị và trả lời, có tiếng bíp; ghi âm câu trả lời.
  - Transcript tự động, đo số từ mỗi phút, đếm từ đệm, kiểm tra độ phủ từ khóa so với câu mẫu.
- **Writing:**
  - Kiểm tra chính tả bằng bộ kiểm tra của máy.
  - Đếm số từ, độ dài câu, từ lặp, từ nối; kiểm tra lời chào/kết và đủ ý đề yêu cầu.
- **Chấm điểm:** bạn tự chấm theo rubric, app quy đổi ra thang 0–200.
- **Lịch sử:** xem điểm tăng/giảm so với lần trước; gửi bài làm cho giáo viên qua nút chia sẻ.

### Thống kê
- **Điểm và tiến độ:** điểm ước tính hiện tại kèm khoảng sai số, xu hướng điểm, dự báo tới ngày thi.
- **Tỉ lệ đúng:** theo Part và theo từng kỹ năng.
- **Điểm yếu:** liệt kê tối đa 5 kỹ năng hoặc kiểu bẫy làm sai nhiều nhất, mỗi mục có nút **"Luyện"** tạo bài tập đúng dạng đó.
- **Tốc độ đọc:** số giây mỗi câu của Part 5/6/7 theo tuần, so với mục tiêu.
- **Chuỗi ngày học** và heatmap thời gian học.
- **Cấp XP và huy hiệu:** XP từ thẻ ôn, câu đã làm và bài đạt; 27 huy hiệu theo từ đã thuộc, chuỗi ngày, đề full, unit, điểm ước tính.
- **Tỉ lệ nhớ thực tế** của flashcard trong 30 ngày so với mục tiêu, và **dự báo số thẻ cần ôn** 14 ngày tới.

### Cài đặt và tiện ích
- **Giao diện:** sáng, tối hoặc theo hệ thống; chỉnh cỡ chữ.
- **Chuyển động:** chuyển màn trượt/mờ dần, thanh tiến độ và số điểm chạy lên, câu sai rung nhẹ; tự tắt khi máy bật chế độ giảm chuyển động.
- **Audio:** chọn giọng và tốc độ đọc.
- **Flashcard:** số thẻ mới, số lượt ôn tối đa mỗi ngày, mức ghi nhớ mong muốn 80–95%.
- **Hướng dẫn sử dụng** ngay trong app, mỗi mục có nút mở thẳng màn liên quan.
- **Sao lưu và khôi phục:**
  - Sao lưu thủ công ra một file JSON.
  - Tự động sao lưu mỗi 7 ngày, giữ 4 bản gần nhất.
- **Nhập gói `.zip`** (tùy chọn): gói nội dung, giọng đọc hoặc ảnh bổ sung; file trong gói được dùng trước file có sẵn.
- **Thống kê từng câu:** xuất ra file CSV.

---

## Nội dung có sẵn

| Loại | Số lượng |
|---|---|
| Kho luyện tập | P1 200 · P2 500 · P3 274 · P4 150 · P5 1.000 · P6 100 · P7 313 đoạn (209 đơn, 104 kép/ba) |
| Đề thi | 20 full · 20 Listening · 20 Reading · 20 mini test · 6 placement (tổng cộng 9.022 câu hỏi) |
| Từ vựng | 3.008 từ / 19 chủ đề |
| Ngữ pháp | 30 chủ đề |
| Speaking / Writing | 20 + 20 bộ đề |

Ảnh Part 1 (≈ 47 MB, 334 ảnh) và giọng đọc neural (≈ 18.600 câu, ≈ 216 MB) **nằm sẵn trong APK**, cài xong là dùng, không cần nhập gì thêm.
Ảnh được commit trong `app/src/main/assets/images`. Giọng đọc quá lớn để commit nên nằm trong `app/packs/tts`
(không commit): bản build từ mã nguồn cần chạy `tools/tts-gen` trước, nếu không app đọc bằng TTS của máy.

## Công nghệ

Kotlin · Jetpack Compose (Material 3) · Hilt · Room · DataStore · Navigation Compose (route type-safe) ·
Media3 · Coil · Vico (biểu đồ). Kiến trúc MVVM: mỗi màn hình có một `XxxScreen` và một `XxxViewModel`,
ViewModel đưa trạng thái ra giao diện qua `StateFlow`; repository là lớp duy nhất làm việc với DAO.

---

## Bản web (iPhone, iPad, máy tính)

Mở <https://duongkhang3666.github.io/Learn_TOEIC_App/app/> bằng Safari, bấm **Chia sẻ → Thêm vào MH chính**.
App chạy toàn màn hình và học được cả khi không có mạng (PWA, service worker lưu sẵn toàn bộ nội dung).

Bản web dùng **cùng bộ nội dung** với app Android (đọc trực tiếp `app/src/main/assets/content`), gồm:
- Luyện Part 1–7 theo độ khó, chủ đề; luyện tính giờ Part 5–7; tra từ bằng cách chạm và thêm vào flashcard.
- Nghe bằng giọng đọc có sẵn của máy (Web Speech), chọn giọng US/UK/AU/CA và tốc độ; transcript hiện sau khi trả lời, nghe lại từng câu thoại Part 3/4.
- Thi thử: đề full, Listening, Reading, mini test, bài test đầu vào; bấm giờ, nghe 1 lần, chấm và quy đổi điểm, xem lại đáp án; lần làm lại không tính điểm.
- Sổ tay câu sai ôn giãn cách 1 → 3 → 7 ngày, flashcard FSRS-6, ngữ pháp, lộ trình.
- Các bài luyện mới: trắc nghiệm từ, từ dễ nhầm, tìm chỗ sai, ghép câu, đóng vai Part 3, từ của tôi, hướng dẫn sử dụng; cấp XP, huy hiệu, tỉ lệ nhớ, dự báo ôn 14 ngày, mức ghi nhớ chỉnh được.
- Speaking (ghi âm bằng micro, nghe lại) và Writing (đếm từ), câu mẫu, tự chấm, lịch sử điểm.
- Thống kê: điểm ước tính, tỉ lệ đúng theo Part, điểm yếu kèm nút "Luyện", số câu và phút học mỗi ngày.
- Sao lưu/khôi phục ra file JSON; Trang chủ nhắc sao lưu khi đã quá 7 ngày.
- Giao diện gọn cho điện thoại: icon Material cùng bộ với app Android, các trang dài (thi thử, từ vựng, ngữ pháp, lộ trình, Speaking/Writing, sổ câu sai, xem lại đáp án) chia theo loại bằng thanh chọn phía trên; giao diện sáng/tối theo máy.

Khác với app Android: đọc bằng giọng có sẵn của máy (không có giọng neural), chưa có dictation/shadowing, chưa có nhận dạng giọng nói và nhận xét tự động S/W,
bản ghi Speaking không được lưu lại, tiến độ lưu trong trình duyệt (Safari có thể xóa dữ liệu của trang lâu không mở — nên sao lưu định kỳ)
và không chuyển qua lại được với app Android.

Mã nguồn trong `web/` (HTML/CSS/JS thuần, không cần build). Chạy thử trên máy:

```
python tools/web/build_site.py          # ghép docs/ + web/ + nội dung vào build/site
python -m http.server 8765 -d build/site   # mở http://localhost:8765/app/
```

Mỗi lần push lên `main` thay đổi `docs/`, `web/` hoặc nội dung, GitHub Actions tự build và deploy lên GitHub Pages.

## Cài APK lên điện thoại

1. Tải `app-release.apk` ở mục [Releases](https://github.com/DuongKhang3666/Learn_TOEIC_App/releases/latest).
2. Mở file trên điện thoại và cho phép *Cài ứng dụng không rõ nguồn gốc*.
3. APK được ký bằng khoá debug. Nếu đã cài một bản ký bằng khoá khác, hãy sao lưu trong app → gỡ bản cũ → cài bản mới → khôi phục.

## Tự build

Cần:
- JDK 17 trở lên.
- Android SDK có platform **37.1**, đã đặt biến `ANDROID_HOME`.
- Python 3.11 trở lên, nếu muốn build lại nội dung.

```
./gradlew assembleDebug              # app/build/outputs/apk/debug/app-debug.apk
./gradlew assembleRelease            # app/build/outputs/apk/release/app-release.apk (R8)
./gradlew testDebugUnitTest          # unit test
./gradlew connectedDebugAndroidTest  # instrumented test — XOÁ dữ liệu app, chỉ chạy trên emulator
./gradlew lintDebug
```

Để APK có giọng neural, trước khi build hãy xuất danh sách câu và tạo giọng (cần `pip install -r tools/tts-gen/requirements.txt`):

```
TTS_LINES_OUT=$PWD/tools/tts-gen/build/lines.tsv ./gradlew testDebugUnitTest --tests '*SpeechLinesExportTest*'
python tools/tts-gen/generate.py     # tạo mp3 còn thiếu, chép vào app/packs/tts
```

Khi thêm một enum làm tham số route điều hướng, phải gắn `@Keep` cho enum đó; nếu không, bản release sẽ crash lúc khởi động.

## Cập nhật nội dung

Toàn bộ nội dung là file nguồn viết tay trong `tools/content-gen/src`. Định dạng file được mô tả trong
[tools/content-gen/README.md](tools/content-gen/README.md).

```
cd tools/content-gen
python build.py --check   # chỉ kiểm tra
python build.py           # kiểm tra và ghi vào app/src/main/assets/content
```

Lần mở app tiếp theo sẽ tự nạp nội dung mới; tiến độ học vẫn được giữ nguyên.

## Cấu trúc thư mục

```
app/src/main/java/com/khang/toeic/
  core/       data, database (Room), datastore, content, audio, scoring, SRS, backup, design system
  feature/    onboarding, home, practice, test, vocab, grammar, listening, speakwrite,
              roadmap, stats, settings, mistakes, bookmarks, questiontools
  navigation/ route type-safe + NavHost
tools/content-gen/   nguồn nội dung, validator, script build
tools/tts-gen/       sinh giọng đọc Piper, chép vào app/packs/tts
tools/photos/        tìm ảnh CC0, thu nhỏ vào app/src/main/assets/images
docs/                trang giới thiệu (GitHub Pages), docs/screenshots: ảnh giao diện
web/                 bản web PWA cho iPhone (deploy tại /app/)
tools/web/           script ghép site cho GitHub Pages
```

## Giấy phép và nguồn

- **Nội dung học:** tự soạn, không sao chép đề hoặc sách có bản quyền. "TOEIC" là nhãn hiệu của ETS; app này không liên quan đến ETS.
- **Ảnh Part 1:** CC0 từ Wikimedia Commons; nguồn và tác giả của từng ảnh ghi trong `tools/photos/photos.json`.
- **Mục đích:** app dùng cho học tập cá nhân.
