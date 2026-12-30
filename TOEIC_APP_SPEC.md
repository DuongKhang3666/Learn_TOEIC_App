# ĐẶC TẢ DỰ ÁN: APP ANDROID HỌC TOEIC 4 KỸ NĂNG (dùng cá nhân)

> **File này là "nguồn sự thật" cho toàn bộ dự án.** Claude đọc file này ở đầu mỗi phiên làm việc, làm theo đúng thứ tự giai đoạn, tick checklist khi xong, và ghi lại các quyết định mới vào mục [Nhật ký quyết định](#14-nhật-ký-quyết-định--tiến-độ).
>
> Ngày tạo: 2026-12-04 · Người dùng: 1 người (chủ dự án) · Không phát hành công khai, không thương mại.

---

## Mục lục

1. [Mục tiêu & phạm vi](#1-mục-tiêu--phạm-vi)
2. [Kiến thức nền về bài thi TOEIC](#2-kiến-thức-nền-về-bài-thi-toeic)
3. [Công nghệ được chọn](#3-công-nghệ-được-chọn)
4. [Kiến trúc & cấu trúc thư mục](#4-kiến-trúc--cấu-trúc-thư-mục)
5. [Danh sách chức năng chi tiết](#5-danh-sách-chức-năng-chi-tiết)
6. [Thuật toán cốt lõi](#6-thuật-toán-cốt-lõi)
7. [Cơ sở dữ liệu](#7-cơ-sở-dữ-liệu)
8. [Nội dung học (content) & quy trình tạo](#8-nội-dung-học-content--quy-trình-tạo)
9. [Tích hợp AI (tùy chọn)](#9-tích-hợp-ai-tùy-chọn)
10. [Màn hình & điều hướng](#10-màn-hình--điều-hướng)
11. [Lộ trình thực hiện theo giai đoạn](#11-lộ-trình-thực-hiện-theo-giai-đoạn)
12. [Kiểm thử & tiêu chí hoàn thành](#12-kiểm-thử--tiêu-chí-hoàn-thành)
13. [Quy tắc làm việc cho Claude](#13-quy-tắc-làm-việc-cho-claude)
14. [Nhật ký quyết định & tiến độ](#14-nhật-ký-quyết-định--tiến-độ)

---

## 1. Mục tiêu & phạm vi

### 1.1 Mục tiêu

- Một app Android **chạy offline là chính**, giúp 1 người học TOEIC đủ **4 kỹ năng**: Nghe (Listening), Đọc (Reading), Nói (Speaking), Viết (Writing).
- Có **bài test đầu vào (placement test)** để ước tính điểm hiện tại.
- Có **lộ trình theo các mốc điểm** (0 → 990 cho L&R, 0 → 200 cho mỗi S/W), tự sinh kế hoạch học theo mục tiêu + ngày thi.
- Có **đầy đủ chức năng tương đương các app TOEIC phổ biến hiện nay**: luyện theo Part, thi thử full test có hẹn giờ, từ vựng flashcard lặp lại ngắt quãng (SRS), ngữ pháp, nghe chép chính tả, shadowing, sổ tay lỗi sai, thống kê, streak, nhắc học, chấm Nói/Viết bằng AI.

### 1.2 Ngoài phạm vi (không làm)

- Không đăng nhập/tài khoản, không server riêng, không đồng bộ đám mây, không quảng cáo, không thanh toán.
- Không phát hành lên Google Play. Cài đặt bằng APK qua `adb` hoặc copy file.
- **Không sao chép đề thi có bản quyền** (ETS, sách Economy, Hackers, ETS 2024…). Toàn bộ nội dung là **tự soạn/tự sinh** theo đúng format TOEIC (xem mục 8).

### 1.3 Môi trường máy hiện có (đã kiểm tra 2026-12-04)

| Thành phần                                | Trạng thái                                                                              |
| ----------------------------------------- | --------------------------------------------------------------------------------------- |
| Thư mục dự án `D:\Work_space\Learn_TOEIC` | Trống (chỉ có file này), chưa là git repo                                               |
| JDK                                       | Temurin **JDK 25** ở `C:\Program Files\Eclipse Adoptium\jdk-25...`                      |
| Android SDK                               | Có, `ANDROID_HOME=%LOCALAPPDATA%\Android\Sdk`                           |
| adb                                       | Có (platform-tools)                                                                     |
| Android Studio                            | Không thấy ở `C:\Program Files\Android\Android Studio` (có thể cài nơi khác / chưa cài) |

> Lưu ý: Gradle/AGP có thể chưa hỗ trợ chạy trên JDK 25 tùy phiên bản. Giai đoạn 0 phải kiểm tra; nếu lỗi thì dùng **JDK 21** (cài thêm Temurin 21 hoặc dùng JBR của Android Studio) và đặt `org.gradle.java.home` trong `gradle.properties` (file local, không commit đường dẫn cá nhân nếu sau này chia sẻ).

---

## 2. Kiến thức nền về bài thi TOEIC

App phải mô phỏng **đúng cấu trúc đề thi mới (từ 2019)**.

### 2.1 TOEIC Listening & Reading (200 câu, 120 phút, 10–990 điểm)

| Phần                       | Part | Tên                   | Số câu | Mô tả                                                                                                                                  |
| -------------------------- | ---- | --------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| Listening (45 phút, 5–495) | 1    | Photographs           | 6      | Nhìn ảnh, nghe 4 câu mô tả (A–D), chọn câu đúng. Đáp án **không in ra**.                                                               |
|                            | 2    | Question–Response     | 25     | Nghe 1 câu hỏi + 3 câu đáp (A–C). Không in ra.                                                                                         |
|                            | 3    | Conversations         | 39     | 13 đoạn hội thoại × 3 câu; một số câu có biểu đồ/bảng (graphic). Câu hỏi + đáp án in ra.                                               |
|                            | 4    | Talks                 | 30     | 10 bài nói × 3 câu; có câu kèm graphic.                                                                                                |
| Reading (75 phút, 5–495)   | 5    | Incomplete Sentences  | 30     | Điền từ vào câu (ngữ pháp + từ vựng).                                                                                                  |
|                            | 6    | Text Completion       | 16     | 4 đoạn văn × 4 chỗ trống, có 1 câu "chọn câu phù hợp để chèn".                                                                         |
|                            | 7    | Reading Comprehension | 54     | Đoạn đơn (29 câu, 10 đoạn) + đoạn kép/ba (25 câu, 5 bộ). Có câu "chèn câu vào vị trí [1]–[4]", câu tin nhắn/chat "ý người viết là gì". |

Giọng đọc Listening: **Mỹ, Anh, Canada, Úc** xen kẽ.

### 2.2 TOEIC Speaking (11 câu, ~20 phút, 0–200)

| Câu  | Dạng                                                          | Chuẩn bị            | Trả lời       | Thang chấm |
| ---- | ------------------------------------------------------------- | ------------------- | ------------- | ---------- |
| 1–2  | Read a text aloud                                             | 45s                 | 45s           | 0–3        |
| 3–4  | Describe a picture                                            | 45s                 | 30s           | 0–3        |
| 5–7  | Respond to questions                                          | 3s                  | 15s, 15s, 30s | 0–3        |
| 8–10 | Respond to questions using information provided (lịch, bảng…) | đọc 45s, mỗi câu 3s | 15s, 15s, 30s | 0–3        |
| 11   | Express an opinion                                            | 45s                 | 60s           | 0–5        |

### 2.3 TOEIC Writing (8 câu, ~60 phút, 0–200)

| Câu | Dạng                                                    | Thời gian           | Thang chấm |
| --- | ------------------------------------------------------- | ------------------- | ---------- |
| 1–5 | Write a sentence based on a picture (dùng 2 từ cho sẵn) | 8 phút cho cả 5 câu | 0–3        |
| 6–7 | Respond to a written request (email)                    | 10 phút/câu         | 0–4        |
| 8   | Write an opinion essay (≥300 từ khuyến nghị)            | 30 phút             | 0–5        |

---

## 3. Công nghệ được chọn

| Hạng mục              | Lựa chọn                                                                                                     | Lý do                                                        |
| --------------------- | ------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------ |
| Ngôn ngữ              | **Kotlin** (2.x, trình biên dịch K2)                                                                         | Ngôn ngữ chính thức của Android, an toàn null, coroutine.    |
| UI                    | **Jetpack Compose + Material 3**                                                                             | UI khai báo, dễ làm dark mode, animation.                    |
| Kiến trúc             | **MVVM + Clean-lite** (UI → ViewModel → UseCase (khi cần) → Repository → DAO/Source)                         | Đủ tách lớp để test, không quá nặng cho app 1 người.         |
| DI                    | **Hilt**                                                                                                     | Chuẩn của Android.                                           |
| Bất đồng bộ           | Coroutines + Flow / StateFlow                                                                                |                                                              |
| Database              | **Room (SQLite)** + FTS4 cho tìm kiếm từ vựng                                                                | Offline, có migration, query bằng Flow.                      |
| Cài đặt nhẹ           | **DataStore (Preferences)**                                                                                  | Mục tiêu điểm, giờ nhắc, theme, tốc độ audio…                |
| ~~Bí mật (API key)~~  | ~~Android Keystore + AES-GCM~~ — đã gỡ (2026-12-06, không dùng AI, mục 9)                                     |                                                              |
| Điều hướng            | **Navigation Compose** (type-safe routes với `@Serializable`)                                                |                                                              |
| JSON                  | **kotlinx.serialization**                                                                                    | Đọc content JSON, backup/restore.                            |
| Audio phát            | **Media3 ExoPlayer**                                                                                         | Phát mp3 có sẵn, đổi tốc độ 0.5–2.0x, lặp A-B.               |
| Audio sinh giọng      | **Android TextToSpeech** (offline) với nhiều locale en-US/en-GB/en-AU/en-CA; hỗ trợ file mp3 sinh sẵn nếu có | Không cần file audio có bản quyền.                           |
| Ghi âm                | **MediaRecorder** (AAC/m4a)                                                                                  | Cho phần Speaking, Shadowing.                                |
| Nhận dạng giọng nói   | **Android SpeechRecognizer** (ưu tiên on-device nếu máy hỗ trợ)                                              | Ra transcript để chấm Nói, kiểm tra phát âm.                 |
| ~~Mạng (chỉ cho AI)~~ | ~~Ktor Client~~ — đã gỡ (2026-12-06): app không gọi mạng                                                     |                                                              |
| Ảnh                   | **Coil 3**                                                                                                   | Load ảnh Part 1, Speaking 3–4, Writing 1–5 từ assets/bộ nhớ. |
| Biểu đồ               | **Vico** (Compose charts)                                                                                    | Biểu đồ điểm theo thời gian, độ chính xác theo Part.         |
| Tác vụ nền            | **WorkManager**                                                                                              | Nhắc học hằng ngày, tính streak, backup tự động.             |
| Markdown              | Thư viện render Markdown cho Compose (vd. `compose-markdown` / `multiplatform-markdown-renderer`)            | Bài giảng ngữ pháp, giải thích.                              |
| Test                  | JUnit5/JUnit4, Turbine, MockK, Room in-memory test, Compose UI test                                          |                                                              |
| Build                 | Gradle Kotlin DSL + **Version Catalog** (`libs.versions.toml`), KSP                                          |                                                              |
| SDK                   | `minSdk 26` (Android 8.0), `compile/targetSdk` = bản ổn định mới nhất có trong SDK máy                       |                                                              |
| Công cụ sinh nội dung | **Python 3** script trong `tools/content-gen/` gọi Claude API                                                | Sinh câu hỏi JSON theo schema, chạy trên PC.                 |

> Phiên bản cụ thể của AGP/Kotlin/thư viện: chọn **bản ổn định mới nhất** tại thời điểm Giai đoạn 0, ghi vào `libs.versions.toml` và ghi lại ở mục 14.

---

## 4. Kiến trúc & cấu trúc thư mục

Dùng **1 module `app`** chia package rõ ràng (đủ cho dự án cá nhân, build nhanh). Nếu sau này quá lớn mới tách module.

```
Learn_TOEIC/
├─ TOEIC_APP_SPEC.md            ← file này
├─ CLAUDE.md                    ← (tạo ở GĐ0) trỏ về file spec + lệnh build/test
├─ settings.gradle.kts, build.gradle.kts, gradle/libs.versions.toml
├─ app/
│  └─ src/main/
│     ├─ assets/
│     │  ├─ content/            ← JSON nội dung (manifest.json + các file theo loại)
│     │  ├─ images/             ← ảnh Part 1, Speaking, Writing, graphic Part 3/4/7
│     │  └─ audio/              ← (tùy chọn) mp3 sinh sẵn
│     └─ java/com/khang/toeic/
│        ├─ TOEICApp.kt, MainActivity.kt
│        ├─ core/
│        │  ├─ database/        ← Room DB, entities, DAOs, migrations, converters
│        │  ├─ datastore/       ← UserPreferences
│        │  ├─ model/           ← domain model (Question, Test, Attempt, Vocab…)
│        │  ├─ content/         ← ContentSeeder, ContentValidator, JSON DTO
│        │  ├─ audio/           ← AudioPlayer (ExoPlayer), TtsEngine, Recorder
│        │  ├─ speech/          ← SpeechToText
│        │  ├─ scoring/         ← ScoreConverter, PlacementEstimator, SwScoring
│        │  ├─ srs/             ← SM-2 scheduler
│        │  ├─ designsystem/    ← theme, color, typography, component chung
│        │  └─ util/
│        ├─ feature/
│        │  ├─ onboarding/      ← chọn mục tiêu, làm placement test
│        │  ├─ home/            ← dashboard hôm nay
│        │  ├─ roadmap/         ← lộ trình theo mốc điểm, kế hoạch học
│        │  ├─ practice/        ← luyện theo Part (L1–L7)
│        │  ├─ test/            ← test engine: placement / mini / full test, review
│        │  ├─ vocab/           ← flashcard, SRS, mini-game, sổ từ
│        │  ├─ grammar/         ← bài giảng + bài tập
│        │  ├─ listening/       ← dictation, shadowing
│        │  ├─ speaking/        ← luyện & thi Speaking
│        │  ├─ writing/         ← luyện & thi Writing
│        │  ├─ notebook/        ← sổ lỗi sai, bookmark
│        │  ├─ stats/           ← thống kê
│        │  └─ settings/        ← cài đặt, backup/restore, API key
│        └─ navigation/         ← NavHost, routes, bottom bar
└─ tools/
   └─ content-gen/              ← script Python sinh & kiểm tra nội dung
      ├─ schemas/               ← JSON Schema cho từng loại content
      ├─ prompts/               ← prompt mẫu cho từng Part
      ├─ generate.py, validate.py, build_assets.py
      └─ README.md
```

**Quy ước:**

- Mỗi màn hình = `XxxScreen` (Composable thuần, nhận state + callback) + `XxxViewModel` (expose `StateFlow<XxxUiState>`, nhận `XxxEvent`).
- Repository là interface trong `core/…`, implementation inject qua Hilt.
- Không gọi DAO trực tiếp từ ViewModel.
- Tất cả chuỗi giao diện bằng **tiếng Việt** (strings.xml); nội dung học bằng tiếng Anh, giải thích tiếng Việt.

---

## 5. Danh sách chức năng chi tiết

Ký hiệu ưu tiên: **P0** = bắt buộc cho bản dùng được đầu tiên (MVP) · **P1** = nên có · **P2** = làm sau nếu còn thời gian.

### 5.1 Onboarding & Placement test (P0)

- [ ] Màn chào: nhập tên hiển thị, **điểm mục tiêu** (chọn mốc: 450/550/650/750/850/900+ hoặc nhập số), **ngày thi dự kiến** (tùy chọn), **số phút học/ngày** (15/30/45/60/90).
- [x] **Placement test L&R** (31 phút, 52 câu, đủ 7 Part): *(6 đề A–F × 52 câu PLACEMENT-only, mỗi Part ≈ 1/4 đề thật: L 26 = P1 2 ảnh, P2 6, P3 9, P4 9; R 26 = P5 8, P6 4, P7 14 — 3 đoạn đơn 2/3/4 câu + 1 bộ đa đoạn 5 câu (2026-12-23). Làm lại thì luân phiên đề lâu chưa làm nhất thay cho rút ngẫu nhiên)*
  - Listening 22 câu: P1 ×3, P2 ×7, P3 ×6 (2 hội thoại), P4 ×6 (2 bài nói).
  - Reading 28 câu: P5 ×12, P6 ×4 (1 đoạn), P7 ×12 (3 đoạn đơn ×2–3 câu + 1 bộ đoạn kép ×5 câu).
  - Câu hỏi phân bố độ khó 1–5 (xem 6.2), rút ngẫu nhiên từ ngân hàng placement, không trùng với lần làm trước nếu đủ câu.
- [ ] **Placement S&W rút gọn** (tùy chọn, ~10 phút): Speaking Q1 (đọc to), Q3 (tả ảnh), Q11 (nêu quan điểm); Writing Q1–2 (câu theo ảnh), Q6 (email). Chấm bằng AI nếu đã bật, không thì tự chấm theo rubric.
- [ ] Màn kết quả: điểm ước tính L/R/tổng (dạng khoảng, vd. "≈ 485 (440–530)"), điểm S/W nếu có, **trình độ hiện tại** theo mốc, điểm mạnh/yếu theo Part, nút "Tạo lộ trình".
- [x] Có thể làm lại placement test bất kỳ lúc nào từ màn Thi thử.

### 5.2 Lộ trình theo mốc điểm & kế hoạch học (P0)

Các mốc (level) cố định:

| Level | Khoảng L&R | Tên       | Trọng tâm                                                                                           |
| ----- | ---------- | --------- | --------------------------------------------------------------------------------------------------- |
| L0    | 10–250     | Mất gốc   | Phát âm, 500 từ cơ bản, thì cơ bản, từ loại, câu đơn; Part 1, 2, 5 dễ                               |
| L1    | 255–450    | Nền tảng  | 600 từ TOEIC theo chủ đề, ngữ pháp cốt lõi (thì, bị động, so sánh, giới từ), chiến thuật Part 1/2/5 |
| L2    | 455–600    | Trung cấp | Paraphrase, nghe ý chính P3/P4, mệnh đề quan hệ, liên từ, P6, P7 đoạn đơn                           |
| L3    | 605–750    | Khá       | Từ vựng nâng cao, câu graphic, câu ý định người nói, P7 đoạn kép, quản lý thời gian                 |
| L4    | 755–900    | Giỏi      | Bẫy đáp án, collocation, tốc độ đọc 150+ wpm, full test có hẹn giờ                                  |
| L5    | 905–990    | Xuất sắc  | Luyện đề khó, giảm lỗi bất cẩn, giọng Anh/Úc                                                        |

Mốc S&W: 0–90 / 100–120 / 130–150 / 160–180 / 190–200 (gắn mô tả năng lực tương tự ETS proficiency level, viết bằng lời của mình).

- [x] Màn **Lộ trình**: hiển thị các level dạng bản đồ/timeline, level hiện tại, level mục tiêu, % hoàn thành mỗi level.
- [x] Mỗi level gồm các **Unit** (bài học): lý thuyết ngữ pháp/chiến thuật → bộ từ vựng → bài luyện → mini test cuối unit (≥70% để mở unit kế tiếp; có thể bỏ qua khóa nếu muốn).
- [x] **Kế hoạch học tự sinh** (xem 6.5): từ điểm hiện tại, mục tiêu, ngày thi, số phút/ngày → danh sách nhiệm vụ mỗi ngày (vd. "Ôn 20 thẻ từ · 15 câu Part 5 · 1 đoạn Part 3 · 1 bài dictation").
- [x] Tự điều chỉnh kế hoạch theo kết quả (Part yếu được tăng tỉ trọng), ngày bỏ lỡ được dồn hợp lý (không dồn quá 150% thời lượng/ngày).

### 5.3 Luyện tập theo Part — Listening & Reading (P0)

- [ ] Chọn Part 1–7 → chọn số câu (10/20/30 hoặc theo bộ), độ khó, chủ đề (tùy chọn), "chỉ câu chưa làm" / "câu từng sai".
- [ ] **Chế độ Luyện tập**: hiện đáp án ngay sau mỗi câu, cho nghe lại, chỉnh tốc độ 0.75/1.0/1.25/1.5x, xem transcript, dịch, giải thích.
- [ ] Mỗi câu sau khi trả lời hiển thị: đáp án đúng, **giải thích tiếng Việt** (vì sao đúng, vì sao các đáp án khác sai/bẫy), **transcript** (Listening) có highlight câu chứa đáp án, **bản dịch**, **từ vựng đáng chú ý** (bấm để thêm vào flashcard).
- [ ] Tap vào từ bất kỳ trong transcript/đoạn văn → popup nghĩa (từ DB nội bộ; nếu không có và bật AI/online thì tra thêm) + nút "Thêm vào sổ từ".
- [ ] Ghi lại thời gian làm từng câu.
- [ ] Bookmark câu, ghi chú cá nhân.

### 5.4 Thi thử (P0)

- [ ] **Full test L&R**: 200 câu, 120 phút, đúng thứ tự Part, audio phát 1 lần liên tục (không tua, không dừng) như thi thật; Reading tự do chuyển câu.
- [x] **Mini test**: 100 câu / 60 phút (nửa đề, đủ Part). *(2 đề, lấy nửa mỗi Part của full test 1/2)*
- [x] **Test theo kỹ năng**: chỉ Listening (100 câu) hoặc chỉ Reading (100 câu). *(2 đề mỗi loại = phần L/R của full test 1/2)*
- [ ] Phiếu trả lời (answer sheet) dạng lưới, đánh dấu (flag) câu cần xem lại, đồng hồ đếm ngược, cảnh báo còn 5 phút, tự nộp khi hết giờ.
- [ ] **Lưu tiến trình** nếu thoát giữa chừng (tiếp tục sau; với full test thi thật thì cho phép nhưng đánh dấu "bị gián đoạn").
- [ ] Kết quả: điểm quy đổi L/R/tổng (6.1), số câu đúng từng Part, thời gian trung bình/câu, so sánh với lần trước, biểu đồ.
- [ ] **Review**: xem lại từng câu như chế độ luyện tập, lọc "câu sai", "câu đã flag", "câu bỏ trống".
- [ ] **Full test Speaking** (11 câu, đúng thời gian chuẩn bị/trả lời) và **Full test Writing** (8 câu, đúng giờ). (P1)

### 5.5 Từ vựng (P0)

- [ ] Bộ từ theo **chủ đề TOEIC** (Văn phòng, Hợp đồng, Marketing, Tài chính, Nhân sự, Du lịch, Nhà hàng, Sản xuất, Mua sắm, Y tế, Bất động sản, Sự kiện, Công nghệ…) và theo **level** L0–L5. Mục tiêu tổng ≥ 2.000 từ/cụm (MVP ≥ 600).
- [ ] Mỗi từ: từ, phiên âm IPA, từ loại, nghĩa Việt, định nghĩa Anh ngắn, ví dụ Anh–Việt, collocation, word family (vd. _apply / application / applicant / applicable_), từ đồng nghĩa dùng để paraphrase, phát âm (TTS, chọn giọng US/UK).
- [ ] **Flashcard SRS** (SM-2, xem 6.4): thẻ mới/thẻ đến hạn mỗi ngày, 4 nút Again/Hard/Good/Easy, giới hạn thẻ mới/ngày (mặc định 15).
- [ ] Kiểu ôn: lật thẻ, chọn nghĩa (trắc nghiệm), nghe – gõ từ (spelling), điền từ vào câu, ghép cặp (matching game). (P1 cho mini-game)
- [ ] **Sổ từ cá nhân**: từ thêm từ bài làm/tra cứu, tìm kiếm FTS, lọc theo trạng thái (mới/đang học/đã thuộc).
- [ ] Phát âm thử: bấm mic đọc từ → SpeechRecognizer so khớp → đúng/sai. (P1)

### 5.6 Ngữ pháp (P0)

- [ ] ~30 chủ đề ngữ pháp TOEIC theo level: từ loại & vị trí từ loại, 12 thì (trọng tâm hay thi), hòa hợp chủ–vị, bị động, danh động từ/to-V, phân từ, mệnh đề quan hệ, mệnh đề trạng ngữ, liên từ/giới từ dễ nhầm (_despite/although, during/while…_), câu điều kiện, so sánh, đại từ, mạo từ & lượng từ, đảo ngữ, giả định, cụm động từ hay gặp…
- [ ] Mỗi chủ đề: bài giảng Markdown ngắn gọn (công thức, dấu hiệu nhận biết trong đề, mẹo làm Part 5/6, ví dụ) + 10–20 câu bài tập dạng Part 5 gắn `skill_tag` của chủ đề.
- [ ] Thống kê độ chính xác theo từng chủ đề ngữ pháp (từ mọi câu Part 5/6 đã làm có `skill_tag`).

### 5.7 Luyện Nghe chuyên sâu (P1)

- [x] **Nghe chép chính tả (Dictation)**: nghe từng câu trong transcript (Part 1–4), gõ lại; so sánh từng từ (diff), tô màu đúng/sai/thiếu; nghe lại từng câu, chỉnh tốc độ; gợi ý chữ cái đầu.
- [x] **Shadowing**: phát từng câu → ghi âm người dùng nhại lại → phát so sánh bản gốc/bản ghi; nhận dạng giọng nói để chấm % khớp từ.
- [x] Lặp đoạn A–B, nghe toàn bài với transcript chạy theo (karaoke-style, theo mốc thời gian từng câu nếu có, nếu TTS thì phát từng câu một).
- [x] Chọn giọng ưu tiên (US/UK/AU/CA) cho TTS. *(Cài đặt → Giọng đọc; hiện số giọng offline từng accent)*

### 5.8 Speaking (P0 cho luyện tập, P1 cho AI)

- [x] Luyện từng dạng Q1–Q11 với **đồng hồ chuẩn bị & trả lời đúng chuẩn**, âm báo bắt đầu/kết thúc như thi thật.
- [x] Ghi âm câu trả lời, nghe lại, lưu lịch sử.
- [x] Transcript bằng SpeechRecognizer (hiển thị để tự đối chiếu).
- [x] Q1–2 (đọc to): so khớp transcript với văn bản gốc → % chính xác, từ đọc sai/bỏ sót, tốc độ (từ/phút).
- [x] Mỗi đề có **câu trả lời mẫu** (nghe bằng TTS) + **khung trả lời / template** + từ vựng gợi ý.
- [ ] ~~**Chấm AI**~~ (bỏ — xem mục 9, không tích hợp AI): gửi đề + transcript (+ số liệu tốc độ, độ dài, % khớp) → điểm theo thang chuẩn của câu, nhận xét về nội dung, ngữ pháp, từ vựng, mạch lạc, gợi ý bản nâng cấp. Lưu ý trong UI: AI chấm dựa trên transcript, **không đánh giá được ngữ điệu/phát âm chính xác**.
- [x] Không có AI: **tự chấm** theo checklist rubric của từng dạng câu.

### 5.9 Writing (P0 cho luyện tập, P1 cho AI)

- [x] Luyện từng dạng Q1–Q8 với đồng hồ chuẩn, ô soạn thảo có đếm từ, tắt gợi ý bàn phím nếu có thể (`KeyboardOptions(autoCorrect = false)`).
- [x] Q1–5: ảnh + 2 từ bắt buộc → kiểm tra cục bộ câu có chứa đủ 2 từ (cho phép biến thể dạng từ).
- [x] Bài mẫu + template email/essay + cụm từ nối hay dùng.
- [ ] ~~**Chấm AI**~~ (bỏ — mục 9): điểm theo thang câu, danh sách lỗi (đoạn gốc → sửa → giải thích tiếng Việt), nhận xét theo tiêu chí, bài viết lại ở mức cao hơn 1 bậc, ước tính điểm Writing 0–200.
- [x] Lưu lịch sử bài viết + điểm để xem tiến bộ.

### 5.10 Sổ tay lỗi sai & Bookmark (P0)

- [ ] Tự động gom mọi câu làm sai (từ luyện tập, thi thử, placement) vào **Sổ lỗi sai**, nhóm theo Part / chủ đề ngữ pháp / loại bẫy.
- [ ] "Làm lại câu sai": tạo phiên luyện tập từ các câu sai; trả lời đúng 2 lần liên tiếp (cách nhau ≥ 1 ngày) → đánh dấu "đã khắc phục".
- [ ] Bookmark câu hỏi, từ vựng, bài ngữ pháp, kèm ghi chú.

### 5.11 Thống kê & động lực (P0 cho thống kê cơ bản)

- [x] Dashboard: điểm ước tính hiện tại (cập nhật theo bài gần nhất, xem 6.3), biểu đồ điểm theo thời gian, độ chính xác từng Part (radar/bar), thời gian học mỗi ngày (heatmap kiểu GitHub), số từ đã thuộc, số câu đã làm.
- [x] **Streak** ngày học liên tục (≥ 1 nhiệm vụ hoặc ≥ 10 phút/ngày), mục tiêu hằng ngày, XP. (P1: huy hiệu thành tích)
- [x] **Dự đoán**: với tốc độ hiện tại, ước tính ngày đạt mục tiêu.

### 5.12 Cài đặt & tiện ích (P0/P1)

- [x] Nhắc học hằng ngày (giờ tùy chọn, WorkManager + notification; xin quyền `POST_NOTIFICATIONS`). (P0)
- [x] Theme sáng/tối/theo hệ thống, cỡ chữ (5 mức 0,85–1,5×, nhân với cỡ chữ hệ thống). (P0)
- [x] Giọng TTS ưu tiên, tốc độ mặc định, kiểm tra TTS engine có giọng tiếng Anh chưa (hướng dẫn cài nếu thiếu). (P0)
- [x] ~~Bật/tắt AI, nhập & kiểm tra **Claude API key**, chọn model, giới hạn số lần gọi/ngày. (P1)~~ → bỏ (không dùng AI, mục 9).
- [x] **Sao lưu/khôi phục** toàn bộ tiến độ ra file JSON (SAF – chọn nơi lưu, vd. Google Drive qua trình chọn file), backup tự động hàng tuần vào thư mục app. (P1)
- [x] **Nhập nội dung bổ sung**: chọn file `.zip` (JSON + ảnh + audio) theo đúng schema → validate → import. (P1)
- [x] Xóa dữ liệu / reset tiến độ (có xác nhận 2 bước). (P1)

---

## 6. Thuật toán cốt lõi

### 6.1 Quy đổi điểm L&R (raw → scaled)

ETS không công bố bảng quy đổi chính thức và bảng thay đổi theo từng đề. App dùng **bảng ước tính**, nội suy tuyến tính giữa các mốc, làm tròn đến bội số của 5, kẹp trong [5, 495]. Luôn ghi "điểm ước tính" trên UI.

| Số câu đúng (/100) | 0   | 10  | 20  | 30  | 40  | 50  | 60  | 70  | 80  | 90  | 95  | 100 |
| ------------------ | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- | --- |
| Listening          | 5   | 30  | 85  | 140 | 195 | 250 | 305 | 365 | 420 | 470 | 495 | 495 |
| Reading            | 5   | 15  | 60  | 115 | 165 | 215 | 270 | 325 | 385 | 440 | 475 | 495 |

- Đề ngắn hơn 100 câu/kỹ năng (mini test): quy về tỉ lệ `raw × 100 / tổng câu` rồi tra bảng; hiển thị thêm khoảng sai số (±30 cho 50 câu, ±50 cho ≤25 câu).
- Bảng đặt trong `core/scoring/ScoreTables.kt`, có unit test cho các mốc và tính đơn điệu tăng.

### 6.2 Ước tính điểm từ Placement test

Mỗi câu có `difficulty` 1–5 (1 ≈ mức 200–300, 3 ≈ 550–650, 5 ≈ 850+). Dùng mô hình **Rasch (IRT 1 tham số)** đơn giản:

1. Gán độ khó `b` cho câu: `b = {1:-2.0, 2:-1.0, 3:0.0, 4:1.0, 5:2.0}`.
2. Ước lượng năng lực `θ` của từng kỹ năng (L, R) bằng MLE với Newton–Raphson (giới hạn θ ∈ [-4, 4]; nếu đúng hết/sai hết thì dùng MAP với prior N(0,1)).
   `P(đúng) = 1 / (1 + e^-(θ - b))`
3. Quy θ → điểm scaled: nội suy theo bảng `θ: -3→5, -2→60, -1→160, 0→275, 1→380, 2→455, 3→495` (riêng mỗi kỹ năng, cùng bảng ban đầu; có thể hiệu chỉnh sau).
4. Khoảng tin cậy từ sai số chuẩn `SE = 1/sqrt(Σ P(1-P))` → đổi θ±SE sang điểm.
5. Kết quả Part yếu: Part có tỉ lệ đúng thấp hơn trung bình ≥ 15 điểm % → gợi ý ưu tiên.

### 6.3 Điểm ước tính "hiện tại" trên Dashboard

- Lấy trung bình có trọng số của: full/mini test gần nhất (trọng số 1.0, giảm 10%/tuần tuổi), placement (0.6), và độ chính xác luyện tập 14 ngày gần nhất theo Part quy về điểm (0.3).
- Chỉ hiển thị khi có ít nhất 1 placement hoặc 1 bài test.

### 6.4 SRS từ vựng — SM-2 (biến thể Anki)

- Trạng thái thẻ: `NEW → LEARNING → REVIEW` (+ `RELEARNING` khi quên).
- Learning steps: 1 phút → 10 phút → (Good) chuyển REVIEW với interval 1 ngày; Easy → 4 ngày.
- REVIEW: `EF` khởi đầu 2.5, min 1.3.
  - Again: lapses+1, EF −0.2, quay về RELEARNING (10 phút), interval mới = max(1, interval × 0.5).
  - Hard: interval × 1.2, EF −0.15.
  - Good: interval × EF.
  - Easy: interval × EF × 1.3, EF +0.15.
- Thêm ngẫu nhiên ±5% (fuzz) cho interval ≥ 3 ngày. Giới hạn thẻ mới/ngày và tổng ôn/ngày (cài đặt).
- Từ "đã thuộc" = interval ≥ 21 ngày.
- Code trong `core/srs/Sm2Scheduler.kt`, thuần Kotlin, có unit test.

### 6.5 Sinh kế hoạch học

Đầu vào: điểm hiện tại `S0`, mục tiêu `ST`, ngày thi (hoặc mặc định 90 ngày), phút/ngày `M`, độ chính xác từng Part.

1. Xác định chuỗi level cần đi qua (L hiện tại → L mục tiêu) và danh sách Unit.
2. Phân bổ số ngày cho mỗi level tỉ lệ với khối lượng Unit; nếu không đủ ngày → cảnh báo "mục tiêu khó đạt", đề xuất tăng phút/ngày hoặc lùi ngày thi.
3. Mỗi ngày: chia `M` phút theo tỉ lệ mặc định — Từ vựng 25%, Ngữ pháp/Part 5–6 20%, Listening 30%, Reading P7 15%, S/W 10% — rồi **điều chỉnh**: Part có độ chính xác thấp nhất +10%, Part cao nhất −10%.
4. Mỗi 7 ngày chèn 1 mini test; mỗi 14 ngày (từ L3 trở lên) chèn 1 full test; 2 tuần cuối trước ngày thi: tăng full test & ôn lỗi sai.
5. Kế hoạch được tạo lại khi: làm xong test mới, đổi mục tiêu, bỏ lỡ ≥ 3 ngày.
   Code trong `feature/roadmap/domain/PlanGenerator.kt`, thuần Kotlin, có unit test.

### 6.6 Chấm cục bộ (không cần AI)

- **Diff từ** (Dictation, Read-aloud, Shadowing): chuẩn hóa (lowercase, bỏ dấu câu, số → chữ), thuật toán LCS/Levenshtein theo từ → % khớp, danh sách từ thiếu/thừa/sai.
- **Tốc độ nói**: số từ transcript / thời lượng ghi âm.
- **Writing Q1–5**: kiểm tra 2 từ bắt buộc (cho phép biến thể đuôi -s/-ed/-ing), có ≥ 1 động từ chia (heuristic), chữ hoa đầu câu, dấu chấm cuối.

### 6.7 Quy đổi S&W

- Speaking: tổng điểm thô tối đa = 10×3 + 5 = 35 → scaled ≈ `round_to_10(raw / 35 × 200)`, hiệu chỉnh nhẹ theo bảng (raw 0→0, 10→60, 20→120, 28→160, 32→180, 35→200), nội suy.
- Writing: tối đa = 5×3 + 2×4 + 5 = 28 → bảng (0→0, 8→60, 15→110, 21→150, 25→180, 28→200).
- Ghi rõ "ước tính".

---

## 7. Cơ sở dữ liệu

### 7.1 Nguyên tắc

- **Nội dung** (câu hỏi, từ vựng, bài ngữ pháp, đề S/W) dùng **ID dạng chuỗi ổn định** (vd. `p5_0001`, `voc_office_0012`) để khi cập nhật nội dung không mất tiến độ.
- **Dữ liệu người dùng** (attempt, answer, review, response…) dùng `Long` autoincrement, tham chiếu nội dung bằng ID chuỗi.
- Bảng `content_meta` lưu version nội dung; khi app có `manifest.json` version mới hơn → upsert nội dung, **không đụng** dữ liệu người dùng.
- Mọi thay đổi schema = Room migration có test (không dùng `fallbackToDestructiveMigration` sau khi đã dùng thật).
- Bật `exportSchema = true`, lưu schema JSON trong `app/schemas/`.

### 7.2 Bảng nội dung

**question_group** — nhóm câu dùng chung ngữ liệu (1 ảnh P1, 1 hội thoại P3, 1 đoạn P6/P7…; câu P2/P5 là group có 1 câu)
| Cột | Kiểu | Ghi chú |
|---|---|---|
| id | TEXT PK | `p3_g0001` |
| part | INT | 1–7 |
| passage | TEXT? | Đoạn văn (P6, P7) — Markdown; P7 đoạn kép lưu JSON mảng các văn bản |
| passage_type | TEXT? | email, notice, article, chat, ad, form, schedule… |
| transcript | TEXT? | Listening: JSON mảng `{speaker, accent, text}` theo câu |
| audio_ref | TEXT? | đường dẫn mp3 trong assets nếu có; null → dùng TTS từ transcript |
| image_ref | TEXT? | ảnh P1 / graphic P3, P4, P7 |
| translation_vi | TEXT? | bản dịch transcript/đoạn văn |
| topic | TEXT | chủ đề |
| difficulty | INT | 1–5 |
| usage | TEXT | `PRACTICE` / `PLACEMENT` / `TEST` (câu dành cho đề không lộ ở luyện tập) |
| source | TEXT | `generated` / `handmade` / `imported` |

**question**
| Cột | Kiểu | Ghi chú |
|---|---|---|
| id | TEXT PK | `p3_g0001_q2` |
| group_id | TEXT FK | |
| part | INT | |
| order_in_group | INT | |
| stem | TEXT? | câu hỏi (P1, P2 có thể null vì nghe) |
| options | TEXT | JSON mảng 3–4 phương án (P1/P2 lưu text để hiện sau khi trả lời) |
| answer_index | INT | 0–3 |
| explanation_vi | TEXT | |
| skill_tag | TEXT? | vd. `grammar.relative_clause`, `listening.inference`, `reading.insert_sentence` |
| trap_tag | TEXT? | vd. `similar_sound`, `repeated_word`, `wrong_tense` |
| difficulty | INT | 1–5 |
| key_vocab | TEXT? | JSON mảng từ khóa đáng chú ý |

**test** (id TEXT, type `PLACEMENT|FULL|MINI|LISTENING|READING|SPEAKING|WRITING|UNIT`, title, duration_sec, level?) và **test_item** (test_id, item_id, order) — `item_id` trỏ tới question_group hoặc sw_task.

**vocab**: id, word, ipa_us, ipa_uk, pos, meaning_vi, definition_en, example_en, example_vi, collocations (JSON), word_family (JSON), synonyms (JSON), topic, level, audio_ref?. Kèm bảng **vocab_fts** (FTS4 trên word, meaning_vi).

**grammar_topic**: id, title, level, order, content_md, skill_tag (liên kết câu hỏi bài tập).

**roadmap_unit**: id, level, order, title, description, grammar_topic_ids (JSON), vocab_topic, practice_spec (JSON: part + số câu + độ khó), unit_test_id.

**sw_task**: id, skill `SPEAKING|WRITING`, task_no (1–11 / 1–8), prompt, image_ref?, info_text? (bảng/lịch cho Q8–10, email cho W6–7), required_words? (W1–5), prep_sec, response_sec, sample_answer, template, useful_phrases (JSON), difficulty, usage.

**content_meta**: key TEXT PK, value TEXT (content_version, seeded_at…).

### 7.3 Bảng người dùng

| Bảng                 | Cột chính                                                                                                                                                                                                                                                                                                                 |
| -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **attempt**          | id, test_id?, kind (`PLACEMENT/FULL/MINI/PRACTICE/UNIT/REVIEW_MISTAKES`), part_filter?, started_at, finished_at?, status (`IN_PROGRESS/DONE/INTERRUPTED`), elapsed_ms, listening_raw?, listening_total?, reading_raw?, reading_total?, listening_scaled?, reading_scaled?, est_low?, est_high?, current_index (để resume) |
| **attempt_answer**   | id, attempt_id FK, question_id, selected_index?, is_correct, time_ms, flagged, answered_at                                                                                                                                                                                                                                |
| **mistake**          | question_id PK, first_wrong_at, wrong_count, correct_streak, last_correct_at?, status (`OPEN/FIXED`)                                                                                                                                                                                                                      |
| **bookmark**         | id, item_type (`QUESTION/VOCAB/GRAMMAR/SW_TASK`), item_id, note?, created_at                                                                                                                                                                                                                                              |
| **vocab_card**       | vocab_id PK, state, ease, interval_days, reps, lapses, due_at, last_review_at?, added_by (`SYSTEM/USER`)                                                                                                                                                                                                                  |
| **vocab_review_log** | id, vocab_id, rating, reviewed_at, prev_interval, new_interval                                                                                                                                                                                                                                                            |
| **sw_response**      | id, task_id, attempt_id?, audio_path?, transcript?, text?, duration_ms, local_metrics (JSON), ai_score?, ai_max?, ai_feedback (JSON)?, self_score?, created_at                                                                                                                                                            |
| **dictation_log**    | id, group_id, sentence_index, user_text, accuracy, created_at                                                                                                                                                                                                                                                             |
| **unit_progress**    | unit_id PK, status (`LOCKED/OPEN/DONE`), best_score, completed_at?                                                                                                                                                                                                                                                        |
| **study_plan**       | id, created_at, start_score, target_score, exam_date, daily_minutes, active                                                                                                                                                                                                                                               |
| **plan_task**        | id, plan_id, date, type (`VOCAB/GRAMMAR/PRACTICE/DICTATION/SHADOWING/SPEAKING/WRITING/MINI_TEST/FULL_TEST/MISTAKES`), spec (JSON), minutes, done, done_at?                                                                                                                                                                |
| **daily_stat**       | date PK (yyyy-MM-dd), study_ms, questions, correct, cards_reviewed, xp                                                                                                                                                                                                                                                    |
| ~~**ai_usage**~~     | Đã xoá ở DB v5 (2026-12-06, không dùng AI)                                                                                                                                                                                                                                                                                 |

DataStore: display_name, target_score, exam_date, daily_minutes, onboarding_done, theme, font_scale, preferred_accent, tts_rate, reminder_time, reminder_enabled, new_cards_per_day, max_reviews_per_day, ai_enabled, ai_model, ai_daily_limit, encrypted_api_key.

---

## 8. Nội dung học (content) & quy trình tạo

> Đây là phần **tốn công nhất**. App không có nội dung tốt thì vô dụng. Nội dung phải **tự soạn/tự sinh**, đúng format, không chép đề có bản quyền.

### 8.1 Định dạng

- `assets/content/manifest.json`: `{ "version": 1, "questionFiles": [...], "vocabFiles": [...], "grammarFiles": [...], "swTaskFiles": [...], "testFiles": [...], "roadmapFiles": [...] }` — mỗi loại nội dung một danh sách file.
- Mỗi file là mảng object khớp đúng các class `@Serializable` trong `core/model/Content.kt` (`QuestionGroup`, `VocabItem`, `GrammarTopic`, `SwTask`, `TestDefinition`, `RoadmapUnit`). JSON Schema cho công cụ sinh nội dung (GĐ9) phải sinh ra từ / khớp với các class này.
- Quy ước: Part 5 chỗ trống là `-------` (7 dấu gạch); Part 6 chỗ trống trong passage là `[[1]]`…`[[4]]`; `answer` là chỉ số 0-based; ảnh chưa có thì dùng `imageDescription`.
- Tăng `version` mỗi khi sửa nội dung để app tự nạp lại (tiến độ học và nội dung `IMPORTED` được giữ nguyên).
- Ảnh: `assets/images/<id>.webp` (≤ 1280px, chất lượng 80). Audio (nếu có): `assets/audio/<group_id>.mp3`.

### 8.2 Mục tiêu số lượng

> Hiện có (2026-12-06, đạt mức "Đầy đủ"): P1 120 ảnh, P2 500, P3 200 hội thoại, P4 150 bài nói, P5 1.000, P6 100 đoạn, P7 200 + 60, placement 300 (6 đề × 50), full test 10 (kèm Listening/Reading test 10 + 10), mini 10, đề cuối unit 20, từ vựng 2.003, ngữ pháp 30 chủ đề, S/W 20 + 20 bộ. Validator 0 lỗi, 0 cảnh báo.

| Loại           | MVP (Giai đoạn 1–3)                   | Đầy đủ        |
| -------------- | ------------------------------------- | ------------- |
| Part 1         | 30 ảnh                                | 120           |
| Part 2         | 150 câu                               | 500           |
| Part 3         | 40 hội thoại (120 câu)                | 200 hội thoại |
| Part 4         | 30 bài nói (90 câu)                   | 150 bài       |
| Part 5         | 300 câu                               | 1.000         |
| Part 6         | 30 đoạn (120 câu)                     | 100 đoạn      |
| Part 7         | 60 đoạn đơn + 15 bộ đoạn kép/ba       | 200 + 60      |
| Placement pool | 120 câu (dư để random) — hiện 312 (6 đề × 52) | 300           |
| Full test      | 2 đề (200 câu, không trùng luyện tập) | 10 đề         |
| Từ vựng        | 600                                   | 2.000+        |
| Ngữ pháp       | 30 chủ đề × 10 câu                    | 30 × 20       |
| Speaking tasks | 5 bộ đề (55 task)                     | 20 bộ         |
| Writing tasks  | 5 bộ đề (40 task)                     | 20 bộ         |

### 8.3 Quy trình sinh nội dung (`tools/content-gen/`)

> **Đã thay đổi ở GĐ9 (xem 14.2):** không gọi Claude API (mục 9). Nội dung được viết tay bằng định dạng gọn (`.q`, `.v`, `.md`, `.sw`) trong `tools/content-gen/src/`, `build.py` kiểm tra + xuất assets; các bước 2, 4, 6 và "kiểm tra chéo bằng AI" ở bước 3 bỏ qua. Hướng dẫn: `tools/content-gen/README.md`.

1. **Schema trước**: viết JSON Schema cho từng loại (bắt buộc đủ trường, `answer_index` hợp lệ, số phương án đúng theo Part: P2 = 3, còn lại = 4).
2. **Sinh bằng Claude API** (script Python, chạy trên PC, dùng API key của chủ dự án đặt trong biến môi trường `ANTHROPIC_API_KEY`, **không commit key**):
   - Prompt riêng cho từng Part (trong `prompts/`), yêu cầu output JSON theo schema, kèm giải thích tiếng Việt, độ khó, topic, skill_tag, trap_tag.
   - Mỗi lần sinh một lô nhỏ (vd. 10 câu) theo chủ đề + độ khó để đa dạng; lưu thô vào `tools/content-gen/out/raw/`.
   - Part 3/4: sinh transcript có gán `speaker` (M/W) + `accent` (US/UK/AU/CA) để TTS đổi giọng.
   - Part 1, Speaking Q3–4, Writing Q1–5: **ảnh** lấy từ nguồn giấy phép tự do (Pexels/Unsplash — chủ dự án tự tải về `tools/content-gen/images_in/`), script gửi ảnh cho Claude (vision) để sinh 4 câu mô tả / câu hỏi / 2 từ bắt buộc. Có thể thay bằng ảnh tự chụp.
   - Graphic P3/P4/P7 (bảng, lịch, biểu đồ): sinh dữ liệu dạng JSON/Markdown table và **render trong app bằng Compose** (không cần ảnh).
3. **Kiểm tra tự động** (`validate.py`): đúng schema, không trùng ID, không trùng nội dung (so khớp gần đúng), đáp án đúng nằm trong options, phân bố vị trí đáp án đúng A/B/C/D cân bằng (±5%), độ dài hợp lý; **kiểm tra chéo** bằng một lượt gọi AI thứ hai: cho AI làm lại câu hỏi mà không biết đáp án → nếu khác đáp án đã gán thì đánh dấu `needs_review`.
4. **Duyệt tay** (tùy chọn): file `needs_review.json` để chủ dự án/Claude xem lại.
5. `build_assets.py`: gộp, nén ảnh sang webp, tăng `version` trong manifest, copy vào `app/src/main/assets/`.
6. Từ vựng: Claude tự soạn danh sách theo chủ đề TOEIC + level, sinh đầy đủ trường, IPA kiểm tra lại bằng lượt AI thứ hai.

### 8.4 Audio

- **Mặc định**: TTS trên máy lúc chạy, chia transcript theo câu, mỗi speaker một `Voice` (lọc theo locale & giới tính nếu engine hỗ trợ; nếu không đủ giọng thì đổi pitch/rate để phân biệt).
- Thêm khoảng lặng giữa các câu (Part 2: 1.5s sau câu hỏi, ~5s giữa các câu như đề thật trong chế độ thi; Part 3/4: 8s cho mỗi câu hỏi sau bài nghe).
- Phát số câu & câu hỏi ("Number 32. What are the speakers mainly discussing?") trong chế độ thi giống đề thật.
- **Tùy chọn nâng cấp chất lượng**: tạo sẵn mp3 trên PC bằng engine TTS chất lượng cao, đặt vào `assets/audio/` → app ưu tiên dùng file nếu tồn tại.
- Giai đoạn 0 kiểm tra máy của chủ dự án có giọng en-US/en-GB/en-AU trong Google TTS chưa.

---

## 9. Tích hợp AI (tùy chọn) : bỏ qua chức năng này vì nó không thực tế do chi phí phát sinh cao, đồng thời quy định làm các tính năng mà không đụng đến việc dùng tích hợp AI.

- **App vẫn dùng đầy đủ khi không có AI** (trừ chấm điểm tự động Nói/Viết → thay bằng tự chấm + bài mẫu).
- Nhà cung cấp: **Claude API** (Anthropic Messages API, `POST https://api.anthropic.com/v1/messages`, header `x-api-key`, `anthropic-version`). Model mặc định cho chấm: `claude-sonnet-5-5`; lựa chọn tiết kiệm: `claude-haiku-5-5`. Cho phép đổi trong Cài đặt. Trước khi code phần này, kiểm tra lại tài liệu API hiện hành (định dạng request, structured output/JSON).
- ~~API key do chủ dự án nhập trong Cài đặt → mã hóa bằng Android Keystore.~~ Không còn API key (không dùng AI); app không xin quyền INTERNET.
- Dùng cho:
  1. Chấm Speaking (theo transcript + chỉ số cục bộ) → JSON `{score, max, criteria:{...}, feedback_vi, improved_answer}`.
  2. Chấm Writing → JSON `{score, max, errors:[{original, corrected, explanation_vi}], feedback_vi, improved_version, estimated_scaled}`.
  3. (P2) Giải thích sâu thêm 1 câu hỏi, tra từ không có trong DB, hỏi đáp "Tại sao đáp án C sai?".
- Prompt chấm đặt trong `core/ai/prompts/`, chứa rubric đầy đủ của từng dạng câu (viết bằng lời của mình dựa trên mô tả công khai về tiêu chí chấm), yêu cầu trả **chỉ JSON**; parse lỗi → thử lại 1 lần → báo lỗi thân thiện.
- Giới hạn: số lần gọi/ngày (mặc định 30), timeout 60s, hiển thị trạng thái đang chấm, lưu kết quả để không chấm lại.
- Quyền `INTERNET` chỉ dùng cho AI (và tra từ online nếu bật).

---

## 10. Màn hình & điều hướng

**Bottom navigation (5 tab):** Trang chủ · Luyện tập · Thi thử · Từ vựng · Cá nhân

```
Onboarding ─► Mục tiêu ─► Placement test ─► Kết quả ─► Tạo lộ trình ─► Trang chủ

Trang chủ
 ├─ Thẻ "Hôm nay": danh sách nhiệm vụ kế hoạch (tick hoàn thành) ─► mở thẳng bài tương ứng
 ├─ Điểm ước tính + mục tiêu + thanh tiến độ, Streak
 ├─ Lối tắt: Ôn từ đến hạn (badge số thẻ), Làm lại câu sai, Tiếp tục bài dở
 └─ Lộ trình (Roadmap) ─► Level ─► Unit ─► Lý thuyết / Từ vựng / Luyện / Unit test

Luyện tập
 ├─ Listening: Part 1 · 2 · 3 · 4 · Dictation · Shadowing
 ├─ Reading: Part 5 · 6 · 7
 ├─ Speaking: Q1–2 · Q3–4 · Q5–7 · Q8–10 · Q11
 ├─ Writing: Q1–5 · Q6–7 · Q8
 ├─ Ngữ pháp: danh sách chủ đề ─► bài giảng ─► bài tập
 └─ Sổ lỗi sai · Bookmark

Thi thử
 ├─ Placement test · Mini test · Full test L&R · Listening test · Reading test
 ├─ Speaking test · Writing test
 └─ Lịch sử bài thi ─► Kết quả ─► Review

Từ vựng
 ├─ Ôn tập hôm nay (SRS) · Học từ mới
 ├─ Bộ từ theo chủ đề / level
 ├─ Sổ từ cá nhân (tìm kiếm)
 └─ Mini-game

Cá nhân
 ├─ Thống kê chi tiết
 ├─ Kế hoạch học (sửa mục tiêu, ngày thi, phút/ngày)
 └─ Cài đặt (nhắc học, theme, giọng đọc, AI, sao lưu/khôi phục, nhập nội dung, giới thiệu)
```

**Màn làm bài (dùng chung cho luyện tập & thi):** thanh trên (thời gian, câu x/y, nút phiếu trả lời, flag) · khu nội dung (ảnh/đoạn văn/graphic, cuộn được; P6/P7 chia đôi màn hình khi xoay ngang) · thanh audio (chế độ luyện tập: play/pause, tua 5s, tốc độ, lặp; chế độ thi: chỉ hiển thị tiến trình) · các nút đáp án lớn dễ bấm · nút Trước/Sau/Nộp bài.

**Thiết kế:** Material 3, màu chủ đạo xanh dương đậm + màu phụ cam cho điểm nhấn; màu theo kỹ năng (Nghe/Đọc/Nói/Viết) nhất quán toàn app; hỗ trợ dark mode; font dễ đọc cho đoạn văn dài (line-height 1.5); vùng chạm ≥ 48dp.

---

## 11. Lộ trình thực hiện theo giai đoạn

Mỗi giai đoạn kết thúc phải: **build được**, **test pass**, **cài lên máy chạy thử được**, cập nhật mục 14. Tick `[x]` khi xong từng việc.

### Giai đoạn 0 — Môi trường & khung dự án
- [x] Kiểm tra JDK/Gradle/AGP tương thích (JDK 25 vs 21), cài SDK platform & build-tools cần thiết qua `sdkmanager` nếu thiếu. → JDK 25 chạy được; AGP tự cài SDK Platform 37.1.
- [x] `git init`, `.gitignore` chuẩn Android (loại trừ `local.properties`, `*.keystore`, `tools/content-gen/out/`, `.env`).
- [x] Tạo dự án Gradle Kotlin DSL + version catalog, package `com.khang.toeic`, Compose + M3, Hilt, Room, KSP, Navigation, Serialization, DataStore, Media3, Coil, Vico, WorkManager, Ktor.
- [x] Theme (sáng/tối), bottom nav 5 tab với màn hình placeholder. (Chọn theme lưu bằng DataStore.)
- [x] Tạo `CLAUDE.md` (lệnh build/test/cài, trỏ về file spec).
- [x] Cấu hình `./gradlew assembleDebug`, `./gradlew testDebugUnitTest`, `./gradlew lint` chạy được; cài APK lên điện thoại qua `adb install -r`. → Đã cài & chạy trên emulator `Medium_Phone_API_36.1`; **chưa cài lên điện thoại thật** (chưa có thiết bị kết nối).
- **Xong khi:** app mở được trên điện thoại, chuyển 5 tab, đổi theme. → Đạt trên emulator.

### Giai đoạn 1 — Lớp dữ liệu & nội dung mẫu

- [x] Entities + DAOs + Database + converters + migration framework (mục 7). → 23 bảng, schema xuất ra `app/schemas/`; bảng FTS4 `vocab_fts` (tokenizer unicode61, gõ không dấu vẫn tìm được).
- [x] DataStore `UserPreferences`; `SecureKeyStore` (Keystore AES-GCM) + `ApiKeyRepository`. *(gỡ 2026-12-06 cùng Ktor và bảng `ai_usage`, vì không tích hợp AI)*
- [x] JSON Schema + DTO + `ContentSeeder` (seed lần đầu & khi version tăng, chạy trong coroutine, có màn loading) + `ContentValidator` (chạy trong unit test với toàn bộ assets). → "Schema" chính là các class `@Serializable` trong `core/model/Content.kt`, parse strict (sai tên trường là lỗi).
- [x] Bộ nội dung **mẫu nhỏ** viết tay để phát triển: mỗi Part 10 câu, 50 từ vựng, 3 chủ đề ngữ pháp, 1 bộ Speaking, 1 bộ Writing, 1 mini placement. → 75 câu L&R (P1 10, P2 10, P3 12, P4 12, P5 10, P6 8, P7 13), 50 từ, 3 bài ngữ pháp, 11 câu Speaking, 8 câu Writing, 5 đề, 7 unit lộ trình.
- [x] Repository cho từng miền. → Repository nội dung (câu hỏi, từ vựng, ngữ pháp, S/W, đề, lộ trình). Repository tiến độ (attempt, mistake, SRS…) sẽ viết cùng tính năng ở GĐ2+ (DAO đã có).
- **Xong khi:** unit test DAO + seeder + validator pass; dữ liệu hiển thị được ở màn debug. → Đạt: 19 unit test + 9 instrumented test pass; màn "Dữ liệu nội dung (debug)" trong tab Cá nhân (chỉ bản debug).

### Giai đoạn 2 — Test engine L&R + chấm điểm + Placement

- [x] `AudioPlayer` (ExoPlayer) + `TtsEngine` (đa giọng, đọc tuần tự transcript, khoảng lặng, callback tiến trình) + hàng đợi phát cho chế độ thi. → `core/audio`: `AudioScriptBuilder` (kịch bản thuần, có unit test), `TtsEngine`, `AudioClipPlayer`, `ListeningPlayer`.
- [x] Màn làm bài chung (mục 10) cho cả 7 Part, chế độ Luyện tập & Thi; render graphic (bảng/lịch) bằng Compose.
- [x] Hẹn giờ, phiếu trả lời, flag, lưu/khôi phục bài dở (kể cả khi app bị kill — lưu sau mỗi câu).
- [x] `ScoreConverter` (6.1), `PlacementEstimator` (6.2) + unit test.
- [x] Onboarding + Placement test + màn kết quả.
- [x] Màn kết quả bài thi + Review từng câu (giải thích, transcript, dịch). Kèm tab Thi thử (danh sách đề, Thi/Luyện, lịch sử) và Trang chủ (bài dở, điểm gần nhất, mục tiêu).
- **Xong khi:** làm trọn placement test trên điện thoại, ra điểm ước tính hợp lý; bài dở resume được.

### Giai đoạn 3 — Luyện tập theo Part, Sổ lỗi sai, Bookmark

- [x] Màn chọn Part + bộ lọc (số câu, độ khó, chưa làm, từng sai).
- [x] Feedback tức thì, tap-to-lookup từ, thêm vào sổ từ.
- [x] Sổ lỗi sai (tự động), làm lại câu sai, quy tắc "đã khắc phục"; Bookmark + ghi chú.
- [x] Mini test / Full test / Listening test / Reading test từ `tests.json`; Lịch sử bài thi (làm xong ở GĐ2).
- **Xong khi:** luyện được mọi Part; câu sai xuất hiện trong sổ và làm lại được.

### Giai đoạn 4 — Từ vựng (SRS) & Ngữ pháp

- [x] `Sm2Scheduler` (6.4) + unit test.
- [x] Học từ mới, ôn đến hạn, lật thẻ, chọn nghĩa, nghe–gõ; sổ từ cá nhân + tìm kiếm FTS.
- [x] Ngữ pháp: danh sách chủ đề → bài giảng Markdown → bài tập; thống kê theo `skill_tag`.
- [ ] (P1) Mini-game ghép cặp, phát âm thử từ. *(để sau)*
- **Xong khi:** ôn thẻ theo lịch đúng sau nhiều ngày (test bằng đồng hồ giả lập); học được bài ngữ pháp.

### Giai đoạn 5 — Lộ trình, Kế hoạch học, Thống kê, Streak, Nhắc học

- [x] `roadmap.json` (level → unit), màn Lộ trình, mở khóa unit, unit test.
- [x] `PlanGenerator` (6.5) + unit test; thẻ "Hôm nay" trên Trang chủ; tự tạo lại kế hoạch.
- [x] Ghi `daily_stat`, streak, XP; Dashboard thống kê với Vico (điểm theo thời gian, độ chính xác Part, heatmap).
- [x] Điểm ước tính hiện tại (6.3), dự đoán ngày đạt mục tiêu.
- [x] Nhắc học hằng ngày (WorkManager + notification, xin quyền).
- **Xong khi:** mở app mỗi ngày thấy nhiệm vụ phù hợp; streak & biểu đồ đúng.

### Giai đoạn 6 — Nghe chuyên sâu: Dictation & Shadowing

- [x] Dictation theo câu với diff từ (6.6), gợi ý, lịch sử độ chính xác.
- [x] `Recorder` + `SpeechToText`; Shadowing: nghe → ghi âm → so sánh → % khớp.
- [x] Lặp A–B, transcript chạy theo câu.
- **Xong khi:** làm được 1 bài dictation và 1 bài shadowing trọn vẹn trên điện thoại (xin quyền micro đúng cách).

### Giai đoạn 7 — Speaking & Writing (+ AI)

- [x] Màn luyện Speaking từng dạng: đồng hồ chuẩn bị/trả lời, âm báo, ghi âm, transcript, chỉ số cục bộ, bài mẫu, tự chấm theo rubric.
- [x] Màn luyện Writing: editor đếm từ, timer, kiểm tra cục bộ W1–5, bài mẫu, template.
- [x] Full test Speaking (11 câu liên tục) & Writing (8 câu); quy đổi điểm (6.7).
- [ ] ~~`AiClient` (Ktor) + prompt chấm + parse JSON + giới hạn/ngày + màn nhập/kiểm tra API key.~~ Bỏ theo mục 9 (không tích hợp AI).
- [x] ~~Hiển thị feedback AI (điểm, lỗi sửa, bài nâng cấp)~~ → thay bằng chỉ số cục bộ + bài mẫu + tự chấm; lịch sử bài nói/viết.
- **Xong khi:** làm 1 đề Speaking + 1 đề Writing đầy đủ, có điểm (AI hoặc tự chấm) lưu lại.

### Giai đoạn 8 — Cài đặt, Sao lưu, Hoàn thiện

- [x] Màn Cài đặt đầy đủ (mục 5.12).
- [x] Backup/Restore JSON (SAF) + backup tự động hằng tuần; Import gói nội dung `.zip`.
- [x] Rà soát UX: trạng thái trống, loading, lỗi; xoay màn hình; dark mode; cỡ chữ lớn; xử lý mất audio focus/cuộc gọi đến khi đang thi. *(cuộc gọi thật cần thử trên điện thoại)*
- [x] Hiệu năng: không lag khi danh sách lớn (LazyColumn + paging nếu cần), khởi động < 2s sau lần seed đầu. *(emulator: cold start ≈ 1,7–2,1 s; debug build)*
- **Xong khi:** backup → xóa app → cài lại → restore → tiến độ còn nguyên.

### Giai đoạn 9 — Mở rộng nội dung (chạy song song từ GĐ3)

- [x] Viết `tools/content-gen` hoàn chỉnh (schema, ~~prompt, generate~~, validate, ~~kiểm tra chéo~~, build). *(không AI: nội dung viết tay, xem 14.2)*
- [x] Đạt số lượng **MVP** ở bảng 8.2 *(P1 30 · P2 150 · P3 40 · P4 30 · P5 300 · P6 30 · P7 60 + 15 · từ vựng 602 · ngữ pháp 30 chủ đề ≥ 10 câu · S/W 5 + 5 bộ)*, sau đó tăng dần tới mức "Đầy đủ". *(mức Đầy đủ: làm dần sau)*
- [x] 2 → 10 full test không trùng ngân hàng luyện tập. *(đã có 2 đề × 200 câu, chỉ dùng cho thi)*
- **Xong khi:** đủ nội dung MVP, validator pass 100%, tỉ lệ `needs_review` đã xử lý hết.

### Giai đoạn 10 — Kiểm thử tổng & bản phát hành cá nhân

- [x] Chạy toàn bộ unit test + UI test chính (onboarding → placement → kết quả; làm 1 Part; ôn thẻ). *(109 unit + 42 instrumented, gồm `MainFlowsTest` 3 luồng chạy trên app thật)*
- [x] ~~Tạo keystore release cá nhân~~ Build `assembleRelease` có R8/minify, ký bằng khoá debug của máy (không cần keystore, 2026-12-06). *(còn: cài lên điện thoại)*
- [x] Viết `README.md`: cách build, cài, cập nhật nội dung, backup.
- **Xong khi:** dùng thật liên tục 7 ngày không crash (kiểm tra bằng log/ghi nhận của chủ dự án).

### Giai đoạn 11 — Khắc phục 5 điểm yếu (sau khi đủ nội dung)

Thứ tự đã thống nhất với chủ dự án (2026-12-06): #4 → #1 → #5 → #3 → #2.

- [x] **#4 Hiệu chỉnh điểm:** màn "Hiệu chỉnh điểm" (Cài đặt) nhập điểm thật L/R + ngày + nguồn (thi thật / sách ETS / khác); ghép với bài Full/Mini/Placement gần nhất trong ±30 ngày; 1 cặp → dịch đều, ≥ 2 cặp → hồi quy tuyến tính (độ dốc kẹp 0,7–1,3) mỗi phần, sai số = RMS phần dư (≥ ±25). Áp dụng cho kết quả bài test, điểm hiện tại, xu hướng, thống kê, kế hoạch.
- [x] **#1 Audio chất lượng cao offline:** sinh mp3 trên PC bằng TTS neural mã nguồn mở (Piper), mỗi nhãn giọng (W US, M UK…) ↔ 1 giọng cố định; đóng gói `.zip` nhập qua Import gói (GĐ8); thiếu file thì dùng TTS Android. *(xong: 12.357 câu, 2 gói `toeic-voice-1.zip` 91 MB + `-2.zip` 51 MB trong `tools/tts-gen/build/`; emulator: nhập 2 gói qua Cài đặt (9.728 + 2.629 file, không lỗi), Cài đặt báo 12.357 câu, luyện Part 3 phát bằng bộ giải mã mp3; còn: nghe thử chất lượng trên điện thoại)*
- [x] **#5 Phản hồi tự động S/W theo luật:** Writing — chính tả (SpellCheckerSession), số từ, độ dài câu, từ lặp, từ nối, độ phủ cụm từ; Speaking — từ/phút, từ đệm, độ phủ từ khóa câu mẫu (từ transcript); rubric chi tiết; xuất bài cho giáo viên. *(`SwCoach` + `DeviceSpellChecker`; thẻ "Nhận xét tự động" ở luyện Speaking/Writing, nút "Gửi cho giáo viên" chia sẻ văn bản; rubric giữ checklist 4 tiêu chí/dạng. Trong đề đầy đủ chưa hiện nhận xét)*
- [x] **#3 Soát độ khó:** checklist bẫy kiểu ETS theo Part; viết lại ~30 % câu Part 3/4/7 của đề 3–10; xuất thống kê đúng/sai từng câu để chỉnh `d=`. *(`tools/content-gen/TRAPS.md`; mỗi đề 3–10 viết lại câu hỏi + đáp án của 4 nhóm P3, 3 nhóm P4, 4 bộ P7 = 88 nhóm, ≈ 280/984 câu; Cài đặt → Thống kê từng câu → CSV; `recalibrate.py`)*
- [x] **#2 Ảnh thật Part 1:** ảnh CC0 từ Wikimedia Commons (`tools/photos/commons.py` chỉ tìm file có tuyên bố CC0), chọn ảnh trước rồi viết lại mô tả/4 đáp án/giải thích theo ảnh cho 170 nhóm (60 nhóm đề 1–10 + 110 nhóm luyện tập); `build_pack.py` đóng `toeic-photos.zip` (≈45 MB, kèm CREDITS.txt).
- **Xong khi:** cả 5 mục xong, unit test pass, đã thử trên emulator.

### Giai đoạn 12 — Cải thiện cách học (sau rà soát 2026-12-08)

- [x] **#1 Ôn lỗi giãn cách:** câu sai đến hạn sau 1/3/7 ngày (`MistakeSchedule`); trả lời đúng chỉ tính khi đã đến hạn và khác ngày, đúng 3 lần đến hạn → FIXED; Trang chủ báo số câu đến hạn, "Ôn lỗi" lấy câu đến hạn trước (DB v6: `mistake.nextReviewAt`).
- [x] **#2 Điểm yếu theo kỹ năng/bẫy:** Thống kê liệt kê tối đa 5 skillTag/trapTag có ≥ 6 câu và < 80 % đúng, nút "Luyện" tạo bài ≤ 12 câu đúng tag (câu chưa làm trước).
- [x] **#3 Tốc độ đọc + luyện tính giờ:** giây/câu Part 5/6/7 theo tuần (mục tiêu 20/30/60 s), công tắc "Tính giờ" ở luyện Part 5–7 (DB v6: `attempt.timeLimitMs`).
- [x] **#4 Làm lại đề:** đề đã làm hiện ghi chú + hỏi xác nhận; lần làm lại không tính vào ước tính điểm, xu hướng, hiệu chỉnh (`Retakes.firstAttempts`). *(Bỏ: ghép đề mới từ kho luyện)*
- [x] **#5 Tra từ trong câu hỏi:** chạm từ (luyện/xem lại, không ở chế độ thi) → nghĩa + "Thêm vào flashcard" (đã có); màn chi tiết từ thêm "Gặp trong câu hỏi của app" — tối đa 3 câu chứa từ, câu Part 5 điền sẵn đáp án (`InAppExamples`).
- [x] **#6 Nhỏ:** nghe lại từng câu thoại trong transcript Part 3/4 (âm thanh TTS/gói giọng; nhóm có file audio riêng thì không); transcript vẫn ẩn tới khi trả lời xong cả nhóm (chế độ "nghe trước"); 2 tuần cuối kế hoạch có đề full mỗi 3 ngày (trừ ngày trước thi) và ôn lỗi mỗi ngày; lịch sử đề Speaking/Writing hiện chênh lệch so với lần trước; 3 ảnh đen trắng (f4_p1_03, f10_p1_06, p1_ph_040) thay bằng ảnh màu CC0.
- **Xong khi:** cả 6 mục xong, unit + instrumented test pass, đã thử trên emulator.

### Giai đoạn 13 — Bám đề thật, đủ số lượng, giao diện và cách học (sau so sánh với app trên store, 2026-12-22)

- [x] **#1 Tỉ lệ như đề thật (theo đề mẫu ETS và bố cục công bố của IIBC):** cả 20 đề full theo bố cục 6/25/39/30/30/16/54; Part 3 mỗi đề 2 hội thoại 3 người, 2 câu hàm ý, biểu đồ ở hội thoại 11–13; Part 4 3 câu hàm ý ở bài 1–8, biểu đồ ở bài 9–10; Part 6 mỗi đoạn 1 câu chèn câu; Part 7 10 đoạn đơn (2/2/2/2/3/3/3/4/4/4 câu) + 2 đoạn kép + 3 đoạn ba, 2 câu chèn câu, 2 chat có câu hàm ý, 3 câu từ đồng nghĩa trong ngữ cảnh. Kho luyện cũng được bổ sung theo tỉ lệ này (P3 3 người/biểu đồ, P4 hàm ý, P7 đoạn ba, chèn câu, từ trong ngữ cảnh).
- [x] **#2 Số lượng:** 20 đề full (+ 20 Listening, 20 Reading, 20 mini test), từ vựng 3.008 từ / 19 chủ đề, Part 1 luyện tập 200 nhóm ảnh thật (310 ảnh CC0 gồm cả đề), tổng 8.997 câu hỏi.
- [x] **#3 Giao diện:** Trang chủ một nút "Học tiếp", vòng mục tiêu ngày, dải 7 ngày; chuyển cảnh, rung phản hồi (tắt theo "giảm chuyển động"); font Lexend (OFL).
- [x] **#4 Cách học:** FSRS-6 thay SM-2 (DB v7), hoàn tác lần chấm, danh sách "từ hay quên", bài gõ từ theo nghĩa; bản web cùng thay đổi.
- [x] **#5 Không cần nhập gói:** ảnh Part 1 (334 ảnh, ≈ 47 MB) nằm trong `assets/images` (commit); giọng neural nằm trong `app/packs/tts` (thư mục assets phụ, không commit) và được đóng vào APK. Gói `.zip` nhập thêm vẫn dùng được và được ưu tiên.
- [x] **#6 Placement và đề cuối unit theo đề thật:** placement 6 đề × 52 câu, mỗi Part ≈ 1/4 đề thật (P1 2 ảnh, P2 6, P3 3 hội thoại, P4 3 bài nói có biểu đồ ở bài cuối, P5 8, P6 1 đoạn có chèn câu, P7 2/3/4 câu + 1 bộ đa đoạn 5 câu), 31 phút. Đề cuối unit gồm đúng các Part unit luyện, chia theo tỉ lệ đề thật. Mọi nhóm Part 1 có ảnh (thay 10 nhóm mẫu chỉ có mô tả bằng `p1_ph_211–220`).
- **Xong khi:** validator 0 lỗi / 0 cảnh báo, unit test pass, instrumented test pass trên emulator.

### Giai đoạn 14 — Theo các tính năng của app học tiếng Trung cùng chủ dự án (2026-12-30)

Đối chiếu với `DuongKhang3666/Learn_Chinese_Language_App` (bản 2.5.3), lấy những gì hợp với TOEIC, làm cho cả Android và web:
- [x] **#1 Từ dễ nhầm:** các nhóm từ hay nhầm trong Part 5/6 (affect/effect, rise/raise, among/between, despite/although…), mỗi nhóm có cách phân biệt, ví dụ, câu điền từ; trang từ có dòng "Dễ nhầm với…".
- [x] **#2 Tìm chỗ sai:** câu có một chỗ sai, chạm vào chỗ sai để xem câu đúng và lý do, chia theo chủ điểm ngữ pháp.
- [x] **#3 Bài trắc nghiệm từ vựng cố định:** mỗi chủ đề chia bài khoảng 10 từ, 4 dạng (chọn nghĩa, chọn từ, nghe chọn từ, trộn), nhớ điểm cao nhất, từ 70% là đạt, chỉ ra bài nên làm tiếp.
- [x] **#4 Ghép câu:** xem nghĩa tiếng Việt, chạm các từ để ghép câu ví dụ tiếng Anh; bài cố định theo chủ đề, nhớ điểm.
- [x] **#5 Đóng vai Part 3:** chọn một người nói, app đọc phần người kia, đến lượt bạn chỉ hiện nghĩa tiếng Việt.
- [x] **#6 XP, huy hiệu, tỉ lệ nhớ thực tế, dự báo ôn 14 ngày,** mức ghi nhớ mong muốn chỉnh được 80–95%.
- [x] **#7 Từ của tôi:** tự thêm từ, điền sẵn nghĩa nếu có trong kho, vào flashcard.
- [x] **#8 Hướng dẫn sử dụng** trong app, có nút mở thẳng từng mục; bản web nhắc sao lưu khi quá 7 ngày.
- **Xong khi:** unit test pass, instrumented test pass trên emulator, bản web chạy không lỗi console.

**Thứ tự MVP dùng được sớm nhất:** GĐ0 → 1 → 2 → 3 → 4 (+ nội dung MVP từ GĐ9). Sau đó GĐ5 → 6 → 7 → 8 → 10.

---

## 12. Kiểm thử & tiêu chí hoàn thành

**Unit test bắt buộc** (thuần Kotlin, chạy nhanh):

- `ScoreConverter`: các mốc bảng, đơn điệu tăng, kẹp biên, quy đổi đề ngắn.
- `PlacementEstimator`: đúng hết/sai hết, kết quả hợp lý với bộ đáp án giả lập theo năng lực cho trước.
- `Sm2Scheduler`: chuỗi rating → interval/EF mong đợi; dùng `Clock` inject được.
- `PlanGenerator`: phân bổ phút đúng tổng, chèn mini/full test đúng chu kỳ, cảnh báo khi không đủ ngày.
- `WordDiff`, chuẩn hóa văn bản, kiểm tra từ bắt buộc W1–5.
- `ContentValidator` trên toàn bộ assets thật.
- Parse JSON phản hồi AI (trường thiếu, JSON lỗi).

**Instrumented test:** DAO (in-memory Room), migration test, 3–5 Compose UI test cho luồng chính.

**Definition of Done cho mỗi tính năng:**

1. Đúng mô tả trong spec (hoặc spec đã được cập nhật nếu có thay đổi hợp lý).
2. Build không lỗi, không warning mới nghiêm trọng; lint không lỗi mức error.
3. Có unit test cho logic không phải UI.
4. Đã chạy trên thiết bị/emulator, kiểm tra cả sáng & tối.
5. Không crash khi xoay màn hình / quay lại app sau nền.
6. Cập nhật checklist và mục 14.

---

## 13. Quy tắc làm việc cho Claude

1. **Đầu mỗi phiên:** đọc file này (đặc biệt mục 11 & 14) để biết đang ở giai đoạn nào; không nhảy giai đoạn khi giai đoạn trước chưa "Xong khi".
2. Làm **từng việc nhỏ**, build + test sau mỗi việc. Không viết hàng nghìn dòng rồi mới build.
3. **Commit** sau mỗi việc hoàn chỉnh khi chủ dự án đồng ý cơ chế commit (message tiếng Anh ngắn gọn, dạng `feat: ...`, `fix: ...`). Không push đi đâu khi chưa được yêu cầu.
4. Khi cần quyết định lớn chưa có trong spec (đổi thư viện, đổi schema đáng kể, cần chi phí API) → **hỏi chủ dự án**, rồi ghi vào mục 14.
5. Không đưa API key, keystore, đường dẫn cá nhân vào code/commit.
6. Nội dung học: **không chép đề/sách có bản quyền**; chỉ tự soạn hoặc sinh mới.
7. Chuỗi giao diện tiếng Việt có dấu; code, tên biến, commit bằng tiếng Anh; comment khi cần giải thích "tại sao".
8. Trước khi cài lên điện thoại, kiểm tra `adb devices`; nếu không có thiết bị thì dùng emulator hoặc báo chủ dự án cắm máy/bật USB debugging.
9. Khi một giai đoạn xong: báo cáo ngắn (đã làm gì, cách thử, việc còn lại) và cập nhật mục 14.
10. Nếu thấy spec có chỗ sai/thiếu/không khả thi → đề xuất sửa spec trước, không lặng lẽ làm khác.

---

## 14. Nhật ký quyết định & tiến độ

### 14.1 Câu hỏi cần chủ dự án xác nhận (có giá trị mặc định nếu chưa trả lời)

| #   | Câu hỏi                                                                                      | Mặc định                                     |
| --- | -------------------------------------------------------------------------------------------- | -------------------------------------------- |
| Q1  | Điện thoại dùng Android phiên bản mấy? Có bật được USB debugging không?                      | Giả định Android ≥ 8.0, cài qua USB          |
| Q2  | Có dùng Claude API (tốn phí theo lượt) cho chấm Nói/Viết và sinh nội dung không?             | Có, nhưng app vẫn chạy được khi tắt AI       |
| Q3  | Đã cài Android Studio chưa (để xem emulator/Logcat)?                                         | Không bắt buộc; Claude build bằng Gradle CLI |
| Q4  | Điểm hiện tại ước chừng & mục tiêu, ngày thi dự kiến?                                        | Nhập trong app lúc onboarding                |
| Q5  | Ảnh cho Part 1/Speaking/Writing: tự tải ảnh miễn phí bản quyền hay chấp nhận ít ảnh lúc đầu? | Bắt đầu với ~30 ảnh, bổ sung dần             |
| Q6  | Cho phép Claude `git commit` sau mỗi việc?                                                   | Có, chỉ commit local                         |

### 14.2 Nhật ký quyết định

| Ngày       | Quyết định                                                                  | Lý do                                               |
| ---------- | --------------------------------------------------------------------------- | --------------------------------------------------- |
| 2026-12-04 | Kotlin + Jetpack Compose + Room + Hilt, 1 module                            | Chuẩn Android hiện đại, đủ đơn giản cho app cá nhân |
| 2026-12-04 | TTS on-device làm nguồn audio mặc định, hỗ trợ mp3 sinh sẵn                 | Không có audio bản quyền; dùng offline              |
| 2026-12-04 | Nội dung tự sinh bằng Claude API + kiểm tra chéo, không chép đề             | Tránh vi phạm bản quyền, chủ động số lượng          |
| 2026-12-04 | Điểm quy đổi là "ước tính" (bảng tự định nghĩa, IRT đơn giản cho placement) | ETS không công bố bảng quy đổi                      |
| 2026-12-04 | Phiên bản build: Gradle 9.8.2, AGP 9.5.3 (Kotlin tích hợp sẵn), Kotlin 2.4.21, KSP 2.3.15, Hilt 2.61, Compose BOM 2026.12.00, Room 2.8.5, Navigation 2.10.2, Media3 1.11.1, Coil 3.6.3, Ktor 3.6.2, Vico 3.4.0 | Bản ổn định mới nhất lúc khởi tạo; giữ Kotlin 2.4.21 (thay vì 2.5.0) để chắc chắn tương thích KSP |
| 2026-12-04 | compileSdk 37.1 (`minorApiLevel = 1`), targetSdk 37, minSdk 26 | Compose 1.13 bắt buộc compileSdk ≥ 37.1 |
| 2026-12-04 | `ksp.incremental=false` | KSP incremental lỗi "Number of loaded files in snapshots differs" với AGP 9.5 + KSP 2.3.15 |
| 2026-12-04 | Unit test dùng DataStore giả trong bộ nhớ (`InMemoryPreferencesDataStore`) | DataStore dùng file không ghi đè được file khi chạy JVM trên Windows |
| 2026-12-04 | Icon điều hướng là vector drawable tự khai báo (không dùng material-icons-extended) | Thư viện icons-extended nặng và đã ngừng phát triển |
| 2026-12-04 | Manifest chia theo loại nội dung (questionFiles, vocabFiles…) thay vì một mảng `files` | Loader biết file nào parse theo kiểu nào, không cần đoán |
| 2026-12-04 | Model nội dung dùng chung cho JSON và domain (`core/model/Content.kt`), entity Room riêng | Bớt một lớp DTO; tên cột Room giữ camelCase theo tên thuộc tính |
| 2026-12-04 | Bảng tiến độ tham chiếu nội dung bằng id chuỗi, KHÔNG dùng foreign key | Nạp lại nội dung (xóa + chèn) không làm mất tiến độ |
| 2026-12-04 | Nạp lại nội dung = xóa mọi nội dung có `source != IMPORTED` rồi chèn lại trong 1 transaction | Đơn giản, nguyên tử; nội dung người dùng tự nhập được giữ |
| 2026-12-04 | Nội dung lỗi validator → không nạp, app hiện màn lỗi; nội dung cũ giữ nguyên | Không bao giờ đưa dữ liệu hỏng vào DB |
| 2026-12-04 | DAO/seeder test chạy instrumented trên emulator (không dùng Robolectric) | Room trên Android cần Context; tránh thêm thư viện |
| 2026-12-04 | DB v2 bằng AutoMigration(1→2): thêm `attempt.mode` (EXAM/PRACTICE) và `attempt.interrupted`; có MigrationTest | Phân biệt Thi/Luyện, đánh dấu bài thi bị gián đoạn mà không mất dữ liệu cũ |
| 2026-12-04 | Chỉ một bài dở được tiếp tục: bắt đầu bài mới thì các bài IN_PROGRESS khác chuyển INTERRUPTED | Trang chủ/tab Thi thử chỉ cần một nút "Làm tiếp", tránh rác |
| 2026-12-04 | "Luyện" một đề lưu kind = PRACTICE (không tính là placement/mock) | Điểm ước tính ở Trang chủ chỉ lấy từ bài thi thật |
| 2026-12-04 | Chế độ Thi: audio điều khiển trang phần nghe (phát 1 lần, hết đoạn tự sang trang, trang đã qua bị khóa); phần đọc chuyển trang tự do. Rời app giữa phần nghe → dừng audio, lưu `interrupted`, quay lại thì phát lại đoạn hiện tại từ đầu | Giống thi thật nhưng không phạt khi bị gián đoạn ngoài ý muốn |
| 2026-12-04 | Đồng hồ chế độ Thi là đếm ngược cho cả đề (gồm phần nghe), tự nộp khi hết giờ; chế độ Luyện đếm lên | Đơn giản; đề mẫu 20 phút vẫn đủ (phần nghe trên emulator ≈ 9,5 phút) |
| 2026-12-04 | Sổ lỗi sai cập nhật khi nộp bài: sai → OPEN (wrongCount+1, streak=0); đúng ở ngày khác lần đúng trước → streak+1, đủ 2 → FIXED; câu bỏ trống không vào sổ | Theo 5.10; câu bỏ trống thường là hết giờ, không phải lỗi kiến thức |
| 2026-12-04 | Placement chấm bằng IRT (Rasch, MLE; MAP với prior N(0,1) khi đúng hết/sai hết); đề khác dùng bảng quy đổi theo % đúng | Placement ngắn, cần tận dụng độ khó từng câu |
| 2026-12-04 | Giọng đọc: chọn voice theo accent (US/GB/AU/CA) và giới tính đoán từ tên voice Google TTS; thiếu voice thì dùng en-US + đổi cao độ (nam 0.85, nữ 1.15) | Emulator chỉ có voice en-US; vẫn phân biệt được người nói |
| 2026-12-04 | Không có giọng TTS tiếng Anh → hộp thoại "Mở cài đặt giọng đọc" hoặc "Bỏ qua phần nghe" (Thi: chỉ chấm phần đọc) | Không chặn người dùng khi máy thiếu dữ liệu giọng |
| 2026-12-04 | `Clock` được inject (TimeModule) | Test được quy tắc "khác ngày" của sổ lỗi sai |
| 2026-12-04 | Chế độ Luyện: câu trả lời đầu tiên cập nhật sổ lỗi sai + daily_stat ngay khi chọn (không đợi nộp); nộp bài chỉ cộng thời gian học + XP phiên. Chế độ Thi vẫn cập nhật khi nộp | Phiên luyện hay bị bỏ dở; không đếm trùng |
| 2026-12-04 | Phiên luyện (Part / làm lại câu sai / câu đã lưu) không tính điểm quy đổi; màn kết quả chỉ hiện "Đúng x/y" + độ chính xác theo Part | Vài câu luyện không đủ để ước tính điểm TOEIC |
| 2026-12-04 | Chọn câu luyện theo nhóm (group): lọc độ khó/chủ đề/nguồn, ưu tiên nhóm chưa làm rồi xáo trộn, lấy nhóm đến khi đủ số câu (P3/4/6/7 có thể vượt vài câu) | Không cắt rời hội thoại/đoạn văn |
| 2026-12-04 | Làm lại câu sai chỉ giữ đúng các câu sai trong nhóm (`restrictTo`), trừ Part 6 giữ nguyên nhóm vì chỗ trống đánh số theo vị trí; tối đa 30 câu/phiên, phần nghe trước | Tập trung vào lỗi; đoạn Part 6 thiếu câu sẽ sai số thứ tự |
| 2026-12-04 | Tra từ: chạm từ trong đoạn văn/transcript/câu hỏi (chỉ chế độ Luyện, Xem lại, Chi tiết câu) → tìm trong kho từ theo dạng gốc đơn giản (`WordForms`: -s/-es/-ies/-ed/-ing/-ly); "Thêm vào sổ từ" tạo thẻ SRS origin=USER đến hạn ngay | Không cần từ điển ngoài; chế độ Thi giữ điều kiện thi thật |
| 2026-12-04 | Bookmark + ghi chú và tra từ dùng chung một `QuestionToolsViewModel` cho mọi màn hiển thị câu hỏi | Không lặp code giữa phiên luyện, xem lại, chi tiết câu |
| 2026-12-04 | SRS: "Học từ mới" lấy thẻ NEW người dùng tự thêm trước, rồi từ chưa có thẻ theo level → chủ đề → chữ cái; giới hạn `newCardsPerDay` tính theo số từ có lần ôn đầu tiên trong hôm nay. "Ôn tập" lấy thẻ đến hạn (đang học trước), tối đa `maxReviewsPerDay` − số lượt đã ôn hôm nay | Từ người dùng chủ động thêm thường là từ cần nhất; giới hạn đếm theo log nên không phụ thuộc cách thêm thẻ |
| 2026-12-04 | Trong một phiên, thẻ còn ở bước học (LEARNING/RELEARNING) đến hạn trong ≤ 30 phút được đưa lại cuối hàng đợi | Học xong bước 1 ph/10 ph ngay trong phiên như Anki |
| 2026-12-04 | Kiểu bài ôn: Lật thẻ (tự chấm 4 nút, hiện khoảng cách), Chọn nghĩa, Nghe–gõ, Điền vào câu (câu ví dụ che từ, nhận cả dạng biến đổi), Trộn (xoay vòng). Bài trắc nghiệm: đúng = Tốt, sai = Quên. Từ mới luôn hiện bằng thẻ lật. Không có TTS → Nghe–gõ đổi sang Chọn nghĩa; từ không có câu ví dụ chứa nó → Điền câu đổi sang Chọn nghĩa | Tự chấm chỉ hợp lý khi đã biết từ; trắc nghiệm chấm khách quan |
| 2026-12-04 | Mỗi lượt ôn: +1 `cardsReviewed`, +1 XP; thời gian học cộng theo từng thẻ, tối đa 3 phút/thẻ | Phiên bị bỏ dở vẫn được tính; để máy mở không cộng giờ ảo |
| 2026-12-04 | Số thẻ đến hạn/tóm tắt hôm nay re-query mỗi phút (ticker trong repository) | Thẻ hết bước học và qua ngày mới tự hiện, không cần rời màn hình |
| 2026-12-04 | Sổ từ = mọi từ có thẻ; lọc Trong sổ / Mới / Đang học / Đã thuộc (interval ≥ 21 ngày) / Chưa học; tìm bằng FTS (Anh/Việt không dấu). Xóa khỏi sổ (mất lịch ôn) chỉ ở màn chi tiết từ, có hỏi lại | Tránh xóa nhầm khi lướt danh sách |
| 2026-12-04 | Ngữ pháp: bài tập = câu Part 5 có đúng `skillTag` + đoạn Part 6 chứa câu đó (giữ nguyên đoạn), ưu tiên chưa làm, ~10 câu; độ chính xác theo `skillTag` tính trên mọi lần trả lời (thi + luyện) | Dùng lại kho câu sẵn có, không cần bộ bài tập riêng |
| 2026-12-04 | Bài giảng Markdown hiển thị bằng renderer tự viết (heading, đoạn, list, quote, bảng cuộn ngang, **đậm**/*nghiêng* lồng nhau, `code`); thêm 3 bài tự viết (mệnh đề quan hệ, V-ing/to V, từ nối) → nội dung v2 | Không thêm thư viện; mọi `skillTag` ngữ pháp trong kho câu đều có bài giảng |
| 2026-12-04 | Unit hoàn thành khi bài kiểm tra unit (attempt kind UNIT, testId = `unitTestId` hoặc id unit) đạt ≥ 70 %; trạng thái DONE tính từ kết quả, `unit_progress` chỉ lưu unit tự mở khóa. Mở: unit dưới level hiện tại, unit đầu tiên từ level hiện tại, unit sau unit DONE, unit tự mở. Unit không có đề riêng → bài kiểm tra ghép từ các `practice` của unit, chế độ Thi | Không trùng dữ liệu; vẫn kiểm tra được unit chưa có đề viết sẵn |
| 2026-12-04 | Kiểm tra unit và phiên luyện không có điểm quy đổi nhưng vẫn lưu số câu đúng (L/R raw) → lịch sử hiện "x/y" thay vì 0/y | Số câu ít, điểm quy đổi vô nghĩa |
| 2026-12-04 | Kế hoạch: tạo 28 ngày tới; mỗi ngày chia phút theo 6.5 (S/W 10 % → ôn câu sai nếu có, không thì sang Listening vì GĐ7 chưa có); Part yếu nhất (≥ 5 câu) +10 % cho nhóm của nó, mạnh nhất −10 %; Part nghe yếu nhất xuất hiện gấp đôi. Mỗi ngày thứ 7 có mini test; full test chỉ khi kho có đề FULL. Ước lượng chi phí 30 phút/điểm (~50 giờ/100 điểm) để cảnh báo "khó đạt" — chỉ hiện khi đã có điểm | Đơn giản, chạy được với kho nội dung nhỏ; không cảnh báo sai khi chưa biết trình độ |
| 2026-12-04 | Tạo lại kế hoạch khi: đổi mục tiêu/ngày thi/phút mỗi ngày, có test có điểm mới, ≥ 3 ngày bỏ lỡ (ngày có nhiệm vụ mà không làm và học < 10 phút, xét tối đa 7 ngày), hoặc hết nhiệm vụ cho hôm nay. Phút chưa làm của ngày bỏ lỡ (tối đa 2 ngày) dồn sang các ngày tới, mỗi ngày ≤ 150 % | Theo 6.5; tránh dồn quá tải |
| 2026-12-04 | Nhiệm vụ tự đánh dấu xong từ dữ liệu hôm nay: thẻ đã ôn, số câu đã làm theo Part (mọi phiên), số câu làm lại trong phiên ôn câu sai, mini/full test đã nộp; vẫn tick tay được. Mục tiêu thẻ từ không vượt số thẻ có thể học hôm nay (đến hạn + mới còn được phép) | Không bắt người dùng tick lại việc đã làm |
| 2026-12-04 | Streak: ngày có ≥ 1 nhiệm vụ xong hoặc học ≥ 10 phút; hôm nay chưa học chưa làm mất streak | Theo 5.11 |
| 2026-12-04 | Điểm "hiện tại" (6.3) làm tròn 5; luyện tập 14 ngày chỉ được tính khi cả Nghe và Đọc có ≥ 10 câu (khoảng ±60). Dự đoán ngày đạt mục tiêu = hồi quy tuyến tính các bài có điểm trong 120 ngày, cần ≥ 2 bài cách nhau ≥ 7 ngày, tăng < 0,05 điểm/ngày coi như chưa tiến bộ | Tránh dự đoán từ dữ liệu quá ít |
| 2026-12-04 | Nhắc học: WorkManager periodic 24 h có initial delay tới giờ chọn (đổi giờ → CANCEL_AND_REENQUEUE); worker bỏ qua nếu hôm nay đã "active". Xin `POST_NOTIFICATIONS` khi bật; WorkManager khởi tạo qua `Configuration.Provider` (HiltWorkerFactory) | Một job duy nhất, không nhắc khi đã học |
| 2026-12-04 | Thống kê đặt ở Cá nhân (và chạm vào thẻ điểm/streak ở Trang chủ); biểu đồ Vico (đường điểm, cột độ chính xác P1–P7), heatmap tự vẽ 18 tuần. Cá nhân có thêm "Kế hoạch học" (mục tiêu, ngày thi, phút/ngày — dùng chung component với onboarding) | Theo sơ đồ màn hình mục 10 |
| 2026-12-05 | Câu luyện nghe: Part 1 = 4 câu mô tả (giọng nữ, accent ưu tiên), Part 2 = câu hỏi + 3 câu đáp (giọng ngược giới), Part 3–4 = transcript tách câu (giữ "Mr./Dr./A.M.", số thập phân), mỗi câu giữ giọng người nói. Phát bằng TTS từng câu kể cả nhóm có `audioRef` | Không có mốc thời gian trong file audio; TTS cho phép phát lại đúng một câu |
| 2026-12-05 | Diff từ: chuẩn hóa (lowercase, bỏ dấu câu, "a.m."→"am", gạch nối/"/" → khoảng trắng, số/%/$/giờ/thứ tự → chữ, mở rộng "n't/'re/'ll/'d/'m/it's", ok→okay) rồi Levenshtein theo từ: từ gần giống (≤ 1/3 ký tự khác) = SAI, khác hẳn = THIẾU + THỪA. % khớp = đúng / (số từ đáp án + số từ thừa) | Gõ thừa không được 100 %; lỗi chính tả nhỏ vẫn chỉ ra từ đúng |
| 2026-12-05 | Shadowing tách 2 thao tác: "Ghi âm" (MediaRecorder AAC/m4a trong cache, tối đa 30 s, nghe lại/so sánh gốc → bản ghi) và "Nói để chấm" (SpeechRecognizer của máy, chọn kết quả n-best khớp nhất). Hỏi quyền micro bằng hộp giải thích trước, bị từ chối thì hiện nút mở Cài đặt | Ghi âm và nhận dạng không dùng chung micro ổn định trên mọi máy |
| 2026-12-05 | `dictation_log` thêm cột `mode` (DICTATION/SHADOWING) → DB v3 (AutoMigration 2→3 + test). Mỗi câu chấm +1 XP; thời gian học cộng giữa các thao tác, tối đa 2 phút/lần. Độ khớp của bài = trung bình kết quả mới nhất mỗi câu (câu chưa làm = 0) | Dùng một bảng cho cả hai chế độ; lịch sử từng câu vẫn đủ |
| 2026-12-05 | Kế hoạch: ~35 % thời gian Listening mỗi ngày (≥ 3 phút) thành nhiệm vụ Chính tả (ngày chẵn, 1,5 câu/phút) hoặc Shadowing (ngày lẻ, 2 câu/phút); tự tick theo số câu đã chấm hôm nay | Theo ví dụ "1 bài dictation" ở 5.10 |
| 2026-12-05 | Nút Back trên thanh tiêu đề chỉ pop khi màn đang RESUMED | Bấm Back 2 lần nhanh (hoặc Space trên bàn phím cứng) từng pop 2 màn giữa lúc chuyển cảnh → tab trống |
| 2026-12-05 | GĐ7 không dùng AI (mục 9): Speaking/Writing chấm bằng chỉ số cục bộ + bài mẫu + **tự chấm theo checklist** 4 tiêu chí mỗi dạng; điểm gợi ý = số tiêu chí đạt / 4 × điểm tối đa câu (S: Q1–10 = 3, Q11 = 5; W: Q1–5 = 3, Q6–7 = 4, Q8 = 5), người học chọn điểm cuối. Quy đổi theo bảng 6.7, nội suy, làm tròn 10, ghi "ước tính" | Không phát sinh chi phí; tự chấm có khung giúp ổn định hơn chấm cảm tính |
| 2026-12-05 | Speaking: chạy như đề thật (bíp → chuẩn bị → bíp → trả lời → bíp), được "Bỏ qua chuẩn bị"/"Kết thúc sớm" (bỏ qua lệnh dừng trong 1 s đầu phần trả lời để không lỡ tay). Trong lúc trả lời vừa ghi âm (m4a lưu ở files/sw_audio, tối đa 90 s) vừa nhận dạng liên tục từng câu; có công tắc tắt từng thứ vì một số máy không cho dùng micro song song. Q1–2: % đọc đúng bằng diff từ (6.6); mọi câu: số từ và từ/phút (110–170 = ổn) | Cần cả bản ghi để tự nghe lại lẫn transcript để đo; chưa kiểm chứng được micro song song trên emulator |
| 2026-12-05 | Writing Q1–5 kiểm tra cục bộ: đủ 2 từ bắt buộc (chấp nhận -s/-es/-ed/-ing, -ies/-ied, gấp đôi phụ âm và ~50 động từ bất quy tắc), có động từ chia (trợ động từ/khuyết thiếu, quá khứ bất quy tắc, -ed, từ sau đại từ chủ ngữ, từ -s sau danh từ), viết hoa đầu, chấm cuối, chỉ 1 câu. Luyện riêng 1 câu Q1–5 được 1/5 của 8 phút; ô soạn tắt autocorrect | Heuristic đơn giản, ưu tiên không báo sai câu đúng |
| 2026-12-05 | Đề đầy đủ: bảng mới `sw_test_result` (DB v4, AutoMigration 3→4 + test); câu trả lời là `sw_response` với `attemptId` = id đề. Writing chia 4 phần (Q1–5 chung 8 phút, Q6, Q7 10 phút, Q8 30 phút), hết giờ tự sang phần sau; câu bỏ trống vẫn lưu để chấm 0 nhưng không tính là "lần làm". Thoát giữa đề (hoặc app bị tắt) thì bỏ cả lượt. Làm xong sang màn tự chấm, chấm đủ mới tính điểm; chấm lại sau đó thì điểm tự cập nhật | Không đụng bảng attempt của L&R (thống kê L&R không bị lẫn) |
| 2026-12-05 | Kế hoạch: phần S/W 10 % (khi kho có đề S/W) luân phiên Speaking (2 phút/câu) → Writing (4 phút/câu) → ôn câu sai (nếu còn câu sai); tự tick theo số câu S/W đã lưu hôm nay | Thay cho cách tạm ở GĐ5 (S/W → ôn câu sai/Listening) |
| 2026-12-05 | Sao lưu = 1 file JSON `{format:"toeic-backup", version, dbVersion, createdAt, tables, content, preferences}`: dump chung mọi dòng của các bảng tiến độ (danh sách `USER_TABLES`, có test bắt buộc mọi bảng mới phải được xếp loại), nội dung `IMPORTED` (không kèm file media), và DataStore kèm kiểu từng giá trị. Không có `ai_usage`, API key, bản ghi âm. Khôi phục trong 1 transaction: xoá rồi chèn lại, chỉ các cột đang có (backup cũ vẫn dùng được), file hỏng/không hợp lệ hoặc từ bản app mới hơn → từ chối, dữ liệu cũ giữ nguyên; `audioPath` không còn file thì đặt null | Không phải sửa code backup mỗi khi thêm cột; một lỗi giữa chừng không làm mất tiến độ |
| 2026-12-05 | Backup tự động: WorkManager 7 ngày/lần (pin không yếu, còn bộ nhớ) vào `files/backups/auto-*.json`, giữ 4 bản; Cài đặt có "Tạo bản ngay" và "Khôi phục bản gần nhất". Ghi chú rõ bản tự động mất khi gỡ app (system backup vẫn tắt) | Bản tự động để lỡ tay xoá; muốn chuyển máy/cài lại phải sao lưu ra file |
| 2026-12-05 | Gói nội dung `.zip`: `manifest.json` (ở gốc hoặc trong 1 thư mục) + các file JSON cùng schema mục 8 + `images/`, `audio/`. Đọc vào bộ nhớ (tối đa 300 MB, chặn đường dẫn `..`), parse strict + ContentValidator, từ chối nếu trùng id với nội dung có sẵn; hợp lệ hết mới ghi. Dòng nhập đánh dấu `IMPORTED` (reseed không xoá); media chép vào `files/content/`, ảnh/audio ưu tiên file đã nhập rồi mới tới assets | Gói lỗi không để lại nửa vời; không ghi đè nội dung gốc |
| 2026-12-05 | Xoá tiến độ: 2 hộp xác nhận (lần 2 ghi "không thể hoàn tác"); xoá mọi bảng tiến độ + bản ghi âm, giữ cài đặt và nội dung; kế hoạch tự tạo lại | Theo 5.12 |
| 2026-12-05 | Audio focus: mọi lần phát qua `ListeningPlayer` giữ focus (GAIN_TRANSIENT, bỏ qua duck); mất focus (cuộc gọi, app khác) hoặc rút tai nghe → dừng phát. Chế độ thi: dừng đồng hồ, lưu, hiện hộp "Âm thanh bị gián đoạn", bấm Tiếp tục thì phát lại đoạn nghe từ đầu; luyện tập: chỉ dừng, bấm phát lại | Giống xử lý khi rời app (5.5) |
| 2026-12-05 | Cỡ chữ app = cỡ chữ hệ thống × hệ số trong Cài đặt (áp dụng qua `LocalDensity` ở MainActivity). Nhãn thanh điều hướng giới hạn 1,15× và 1 dòng; vòng chữ cái A–D to theo cỡ chữ | Cỡ "Lớn nhất" làm nhãn tab xuống dòng và chữ tràn khỏi vòng |
| 2026-12-05 | Theme chuyển từ tab Cá nhân sang màn Cài đặt (Cá nhân có thẻ "Cài đặt"); giọng ưu tiên, tốc độ mặc định (0,5–1,5×), số thẻ mới/ôn tối đa mỗi ngày cũng ở đây | Gom cài đặt một chỗ |
| 2026-12-05 | Part "cần luyện thêm" ở màn kết quả: có ≥ 2 câu và (thấp hơn mức chung của bài ≥ 15 điểm % **hoặc** dưới 60 %) | Bài chỉ có 1 Part (luyện tập) trước đây luôn báo "Tốt lắm!" kể cả khi đúng 1/10 |
| 2026-12-06 | GĐ9 không dùng AI (mục 9): `tools/content-gen` là bộ parse + validate + build cho nội dung **viết tay** ở định dạng gọn (`.q` câu hỏi, `.v` từ vựng, `.md` ngữ pháp, `.sw` Speaking/Writing; tests/roadmap vẫn JSON). Bỏ prompt/generate, kiểm tra chéo bằng AI và `needs_review`; thay bằng validator chặt hơn (cấu trúc từng Part, trùng id, gần trùng nội dung, giải thích không được nhắc "(A)–(D)", phân bố đáp án ±5 %, đáp án đúng không được dài nhất quá 45 %, ví dụ từ vựng phải chứa từ, chủ đề ngữ pháp ≥ 10 câu, đủ task mỗi bộ S/W, full test chỉ dùng nhóm TEST và đúng số câu mỗi Part) | Không phát sinh chi phí; mọi câu đều được viết và soát bằng tay, không copy đề ETS |
| 2026-12-06 | Vị trí đáp án đúng không do người viết chọn: luôn viết đáp án đúng trước, build đặt nó ở `sha1(SLOT_SALT + id) % số phương án`. Ổn định theo id (sửa câu khác không làm xê dịch); `SLOT_SALT = "s90:"` được chọn (dò 300 giá trị) để mọi Part lệch ≤ 4 % so với đều. Phương án dạng vị trí `[1]`..`[4]` (câu chèn P7) giữ thứ tự tự nhiên | Người viết hay vô thức dồn đáp án vào A/B; đổi salt thì toàn bộ vị trí đổi theo, lần này chấp nhận vì app chưa dùng thật |
| 2026-12-06 | Full test: nhóm câu `u=TEST` có id `f1_` / `f2_`, `tests.json` dùng `itemsPrefix` để tự gom theo Part. Full test không có dòng dịch `tr:` (giải thích tiếng Việt vẫn đủ); kho luyện có dịch | Giảm khối lượng viết; khi xem lại đề vẫn có giải thích từng câu |
| 2026-12-06 | ~~Placement giữ nguyên đề mẫu 19 nhóm từ GĐ2 (không mở rộng lên pool 120 câu ở GĐ9)~~ — thay bằng quyết định "2 đề placement" bên dưới | Thang quy đổi placement đã hiệu chỉnh theo đề này; mở rộng pool để sau |
| 2026-12-06 | Lộ trình mở rộng lên 22 unit (giữ nguyên id 7 unit cũ để không mất tiến độ), mỗi chủ đề ngữ pháp thuộc đúng 1 unit; chỉ `u_l1_01` có unit test riêng, các unit khác hoàn thành theo phần luyện | Đủ phủ 30 chủ đề; unit test cho mọi unit cần thêm nhóm câu riêng, làm sau |
| 2026-12-06 | UI test chính (`MainFlowsTest`) chạy trên app thật (Hilt + DB thật + nội dung đóng gói), không giả lập. Bật Android Test Orchestrator với `clearPackageData` để mỗi test bắt đầu như lần cài đầu (onboarding + seed). Máy không có giọng TTS tiếng Anh thì test bấm "Bỏ qua phần nghe"; placement nộp sớm qua Phiếu trả lời | Kiểm tra đúng luồng người dùng; orchestrator xoá dữ liệu nên README cảnh báo không chạy instrumented test trên điện thoại đang dùng thật |
| 2026-12-06 | R8: giữ tên (`-keepnames`) các enum dùng làm tham số route (DrillMode, SwSkill, StudyKind, StudyMode) | Navigation type-safe tìm enum theo tên lớp lúc dựng graph; bản release bị crash ngay khi mở app |
| 2026-12-06 | ~~Ký release bằng keystore riêng qua `keystore.properties`~~ — thay bằng quyết định "ký bằng khoá debug" bên dưới | |
| 2026-12-06 | Placement = 2 đề A/B × 50 câu (`pl1_`, `pl2_`), usage PLACEMENT (không xuất hiện ở luyện tập, chép chính tả hay đề khác), 35 phút. Bố cục L 25 (P1 3, P2 7, P3 3 hội thoại, P4 2 bài nói) + R 25 (P5 12, P6 1 đoạn, P7 3 đoạn đơn 2/3/4 câu) — khác 22/28 của 5.1 để cân hai kỹ năng cho IRT; mỗi Part rải độ khó 1–5 (độ khó từng câu qua `d=`). Onboarding dùng đề A; "Làm lại" ở Trang chủ chọn đề lâu chưa làm nhất (`leastRecentlyTaken`) thay cho rút ngẫu nhiên | Đề cố định dễ kiểm định hơn câu rút ngẫu nhiên; 2 đề đủ để làm lại không trùng câu; pool 120 câu làm dần |
| 2026-12-06 | Mini test 1–2 (100 câu/60 phút) = nửa mỗi Part của full test 1/2 (nhóm lẻ, P2 thêm câu 02, P7 6 đoạn đơn + 2 bộ đa đoạn); Listening/Reading test 1–2 = phần L/R của full test 1/2 (`itemsPrefix` + `parts`). Không viết câu mới | Đáp ứng 5.3 ngay với kho TEST có sẵn; đổi lại các đề này trùng câu với full test cùng số (ghi rõ trong tiêu đề số đề) |
| 2026-12-06 | Kế hoạch tuần chọn mini/full test lâu chưa làm nhất thay cho luôn đề đầu tiên | Tránh làm lại cùng một mini test mỗi tuần |
| 2026-12-06 | Chép chính tả / shadowing chỉ lấy nhóm PRACTICE | Trước đó liệt kê cả hội thoại của full test, làm lộ đề |
| 2026-12-06 | Gỡ phần AI còn sót: `ApiKeyRepository`, `SecureKeyStore` (+ test), bảng `ai_usage` (DB v5, AutoMigration 4→5 với `@DeleteTable`, có migration test), thư viện Ktor | Mục 9 đã chốt không tích hợp AI; bớt code chết và quyền/thư viện mạng không dùng |
| 2026-12-06 | Đề cuối unit viết riêng cho 20 unit Level 1–5 (`ut_lX_YY_`, usage TEST, ~10 câu: unit ngữ pháp/từ vựng 10 câu Part 5 hoặc kèm Part 2/Part 6; unit nghe/đọc là Part 3–4 có biểu đồ, Part 7 đoạn đơn/đa đoạn), 10–15 phút. Giữ id `unit_l1_u1_test` nhưng thay câu (trước dùng câu luyện tập). Level 0 vẫn dùng bài kiểm tra ghép tự động từ câu luyện tập | Không lộ câu kiểm tra khi luyện; đo đúng chủ đề của unit. Level 0 chỉ là làm quen Part 1–2 |
| 2026-12-06 | Màn Kết quả là màn duy nhất trong stack (sau placement ở onboarding): nút Back hệ thống về Trang chủ thay vì thoát app | Trước đó bấm Back thoát ra launcher |
| 2026-12-06 | Lint: tắt `PluralsCandidate` (tiếng Việt không có số nhiều). Enum tham số route giữ tên bằng `@Keep` tại khai báo thay cho `-keepnames` trong proguard. versionName 1.0.0 | Hết cảnh báo không có ý nghĩa; quy tắc giữ tên nằm cạnh code |
| 2026-12-06 | Giữ Kotlin 2.4.21: đã thử 2.5.0 nhưng Hilt 2.61 báo "Metadata version 2.5.0, maximum supported 2.4.0" | Chờ Hilt bản hỗ trợ Kotlin 2.5 |
| 2026-12-06 | Bản release ký bằng khoá debug của máy (`signingConfigs.debug`), bỏ cấu hình keystore riêng | Chủ dự án chỉ dùng cá nhân, không phát hành; không phải giữ keystore/mật khẩu. Đổi lại: sang máy tính khác phải sao lưu → gỡ → cài → khôi phục (hoặc chép `~/.android/debug.keystore`) |
| 2026-12-06 | Bổ sung nội dung theo đợt hướng tới mức "Đầy đủ" của 8.2, ưu tiên kho cạn sớm nhất theo kế hoạch hằng ngày (P1/P2/P5 12 câu/ngày, 15 từ mới/ngày). Đợt 1: P5 +210 (7 câu × 30 chủ đề, mỗi chủ đề ≥ 15 câu), P2 +100, P1 +30, từ vựng +198. Vị trí đáp án vẫn băm theo id; khi một Part lệch chữ cái thì đổi id vài câu mới thay vì đổi SLOT_SALT (đổi salt sẽ xáo đáp án của mọi câu cũ) | Kho P1/P2 cạn sau 3 ngày/2 tuần, P5 sau ~1 tháng; viết tay nên phải chia đợt |
| 2026-12-06 | Full test 3–10 viết mới hoàn toàn (không ghép từ kho luyện): mỗi đề 3 file `fN_listening.q`, `fN_reading_56.q`, `fN_reading_7.q`, usage TEST, đúng 6/25/39/30/30/16/54; mỗi đề đăng ký kèm `listening_test_N` và `reading_test_N` qua `itemsPrefix` + `parts`. Mini test vẫn chỉ có 1–2 | Không lộ câu đề thi khi luyện; Listening/Reading test có ngay mà không viết thêm |
| 2026-12-06 | Placement mở rộng lên 6 đề × 50 câu (`pl1_`…`pl6_`, đề A–F) cùng bố cục với đề A/B; "Làm lại" vẫn chọn đề lâu chưa làm nhất | Đạt pool 300 câu của 8.2 mà không đổi thang quy đổi; 6 lần làm lại không trùng câu |
| 2026-12-06 | Câu đề thi/placement trùng hoặc gần trùng câu luyện tập (validator "same text as…") được viết lại cho cụ thể hơn trước khi commit, không chấp nhận cảnh báo | Tránh người học gặp lại câu đã luyện trong đề đo trình độ |
| 2026-12-06 | Hiệu chỉnh điểm lưu điểm thật trong DataStore (`real_scores`, mỗi dòng `ngày|L|R|nguồn`), không thêm bảng Room; hiệu chỉnh tính lại mỗi lần từ điểm thô đã lưu của bài test (không ghi đè `listeningScaled`/`readingScaled`) | Không cần migration; sao lưu/khôi phục đã gồm DataStore; xóa điểm thật là về lại ước tính thô |
| 2026-12-06 | Gói giọng đọc: mỗi câu thoại ↔ file `tts/<key>.mp3`, `key` = SHA-1 (10 byte đầu) của `giọng|giới|biến thể|câu đã chuẩn hóa`; `ListeningPlayer` phát file nếu có, không thì TTS máy. Danh sách câu xuất bằng unit test `SpeechLinesExportTest` (dựng đúng `AudioScriptBuilder` + `DrillSentences` cho kho luyện và mọi đề, giọng dẫn US), sinh bằng `tools/tts-gen/generate.py` (Piper + lameenc, mp3 32 kbps), chia gói ≤ 90 MB vì importer đọc cả zip vào RAM. Piper không có giọng Úc/Canada: AU dùng giọng Anh khác với UK, CA dùng giọng Mỹ khác với US (sửa trong `voices.json`) | Không cần bảng tra; đổi nội dung chỉ cần xuất lại và sinh phần thiếu. Giọng dẫn UK/AU/CA và câu Speaking vẫn dùng TTS máy |
| 2026-12-06 | Nhận xét S/W theo luật (`SwCoach`, thuần Kotlin): Writing — chính tả bằng SpellCheckerSession của máy (không có thì báo), số từ (email 100–200, luận ≥ 300), độ dài câu, từ lặp, từ nối, cụm từ gợi ý, lời chào/kết + số câu hỏi đề yêu cầu (đọc "ask TWO questions"), số đoạn, ví dụ; Speaking — từ/phút, khoảng lặng *ước tính* (transcript không có mốc thời gian: so số từ với 150 từ/phút), từ đệm, độ phủ 12 từ khóa của câu mẫu. "Gửi cho giáo viên" = Intent chia sẻ văn bản (không kèm file ghi âm vì chưa có FileProvider) | Không AI, chạy offline; chỉ là gợi ý soát lỗi, điểm vẫn do người học tự chấm |
| 2026-12-06 | Soát độ khó: chỉ viết lại phần câu hỏi/đáp án (giữ transcript và đoạn đọc) của các nhóm P3 01/04/07/10, P4 02/05/08, P7 02/05/08/12 ở đề 3–10 theo `TRAPS.md` — đáp án đúng diễn đạt lại, ≥ 1 phương án sai lặp từ trong bài, thêm câu hàm ý / NOT / đổi thời gian / nhầm người nói, gắn trapTag; `d=` của các nhóm này tăng 1 bậc. Thống kê CSV dùng tỉ lệ đúng *lần đầu*; `recalibrate.py` đổi `d=` tối đa 1 bậc mỗi lần chạy | Câu dễ đoán vì đáp án lặp nguyên văn và phương án sai lạc đề; một người học nên số liệu nhiễu, chỉnh từ từ |
| 2026-12-07 | Ảnh Part 1 lấy từ Wikimedia Commons, chỉ file mang tuyên bố CC0 (P275=Q6938433), tải bản thu nhỏ 1280 px qua API công khai; Unsplash/Pexels cần API key/tài khoản nên không dùng. Ảnh gốc không commit (`originals/`), `photos.json` ghi nguồn + tác giả. Tránh ảnh người nổi tiếng/chính khách | Miễn phí, không cần tài khoản, giấy phép rõ ràng; ảnh đúng cảnh hiếm nên viết lại câu theo ảnh thay vì tìm ảnh theo câu |
| 2026-12-08 | Ôn lỗi giãn cách 1/3/7 ngày thay cho "đúng 3 lần liên tiếp"; lần làm lại cùng một đề chỉ để luyện, chỉ lần đầu mỗi đề vào ước tính/hiệu chỉnh; DB v6 dùng AutoMigration (thêm 2 cột có mặc định) | Đúng liên tiếp trong cùng buổi không chứng tỏ đã nhớ; làm lại đề đã biết đáp án làm điểm ước tính cao giả |
| 2026-12-22 | "Đề thật" = đề mẫu ETS (TOEIC L&R Sample Test) + bố cục công bố của IIBC; không chép câu ETS mà viết câu mới theo đúng thành phần từng Part (số câu, 3 người nói, hàm ý, biểu đồ, chèn câu, từ trong ngữ cảnh, số câu mỗi bộ Part 7). Placement `pl1–6` và đề cuối unit `ut_` giữ bố cục riêng (đo trình độ nhanh), không đổi theo tỉ lệ này | Tỉ lệ khớp đề thật mà không vi phạm bản quyền; placement/unit là bài ngắn có mục đích khác |
| 2026-12-22 | Flashcard chuyển sang FSRS-6 (trọng số mặc định), thẻ cũ suy ra stability/difficulty từ interval/ease (DB v7, AutoMigration) | FSRS là thuật toán mặc định của Anki hiện nay, ít lượt ôn hơn cho cùng mức nhớ |
| 2026-12-23 | Đề 11–20 viết mới, mỗi câu kiểm tra trùng với kho luyện và đề khác bằng validator trước khi commit; Part 1 dùng ảnh CC0 có sẵn trong kho ứng viên đã tìm (API tìm kiếm Commons báo bận), chỉ tải ảnh đã chọn | Không lặp câu; không phụ thuộc API tìm kiếm |
| 2026-12-23 | Gói ảnh Part 1 thu nhỏ còn tối đa 1024 px, JPEG chất lượng 75: 310 ảnh ≈ 43 MB (1280 px / 80 là 85 MB) | Vẫn nét trên màn hình điện thoại, tải và nhập nhanh hơn |
| 2026-12-23 | Ảnh Part 1 và giọng neural đóng sẵn trong APK: ảnh commit vào `assets/images` (≈ 47 MB); giọng (≈ 18.000 câu, vài trăm MB) để trong `app/packs/tts`, thêm làm `assets.srcDir` và gitignore, `tools/tts-gen/generate.py` đồng bộ thư mục này. `SpeechClips` tìm gói nhập trước, rồi `assets/tts` (danh sách tên đọc một lần); `ContentFiles` đã sẵn fallback ảnh trong assets | Chủ dự án muốn cài xong là dùng, không phải nhập gói. Giọng không commit để repo không phình; bản build từ mã nguồn không có giọng thì đọc bằng TTS máy. Bản web cũng hiện ảnh (copy vào site, service worker cache khi xem) |
| 2026-12-23 | Placement 52 câu (L 26 + R 26) theo tỉ lệ đề thật thay cho 50 câu bố cục riêng; bỏ 1 câu P2, 4 câu P5, 3 nhóm P1 cũ (không ảnh) mỗi đề, thêm 2 nhóm P1 có ảnh, 1 bài nói có biểu đồ, 1 bộ P7 đa đoạn. Ước tính Rasch không phụ thuộc số câu nên giữ nguyên | Bài đầu vào phản ánh đúng đề thật, có đủ dạng biểu đồ và đọc nhiều đoạn |
| 2026-12-23 | Đề cuối unit: chỉ gồm các Part mà unit luyện (`practice` trong roadmap), số câu chia theo tỉ lệ đề thật (P2+P5 5+5, P3+P5 6+5, P4+P5 6+5, P5+P6 6+4, P5+P7 4+7, P1+P5 2+8, P3+P7 6+9); 10–15 câu, 10–15 phút | Trước đó hầu hết là 10 câu Part 5 dù unit luyện cả nghe/đọc |
| 2026-12-23 | Chuyển động thống nhất (`core/designsystem/component/Motion.kt`): chuyển màn theo Material shared axis X (trượt 30 dp + mờ), đổi tab bottom bar theo fade through, thanh tab trượt ẩn/hiện; câu/nhóm câu và thẻ từ vựng trượt ngang khi sang câu mới (ngược chiều khi lùi); chọn sai thì đáp án rung, đáp án đúng nảy nhẹ; thanh tiến độ và vòng mục tiêu đầy dần từ 0 (sửa lỗi vòng mục tiêu không chạy vì `animateFloatAsState` bắt đầu ở giá trị đích); điểm số đếm lên; Trang chủ và màn kết quả hiện lần lượt từ trên xuống (một lần, không lặp khi quay lại); thẻ xuất hiện/biến mất theo dữ liệu thì mở/thu gọn. Mọi hiệu ứng tắt khi máy bật "Xóa ảnh động". Web: màn mới và phần giải thích mờ dần + trượt lên, theo `prefers-reduced-motion` | Chủ dự án muốn app mượt và sinh động hơn. Thời lượng 150–400 ms, easing emphasized của Material 3; không dùng hiệu ứng trang trí hay lặp vô hạn để không làm phân tâm khi làm bài |
| 2026-12-23 | Bản web có icon: `web/js/icons.js` là SVG inline lấy đúng path từ `res/drawable/ic_*.xml` của app (cùng bộ Material Icons, thêm vài icon cùng bộ: forum, article, edit, subject, search, event, school, download, upload, delete, more, info). Thanh tab có icon + nền viên thuốc cho tab đang chọn; thẻ và danh sách có ô icon màu (Listening xanh dương, Reading xanh lá; mỗi nhóm chức năng một màu, sáng/tối riêng); chủ đề từ vựng, cấp ngữ pháp/lộ trình, câu Speaking/Writing dùng ô chữ cái/số; nút chính có icon. Không dùng emoji | Chủ dự án thấy bản web trống, thiếu ký hiệu. Dùng chung bộ icon với app Android để hai bản nhất quán; tông màu theo ý nghĩa thay vì trang trí |
| 2026-12-23 | Web: trang dài chia theo loại bằng thanh chip cố định dưới thanh tiêu đề (cuộn ngang, nhớ lựa chọn trong lần dùng): Thi thử (Đề full / Listening / Reading / Mini / Đầu vào / Lịch sử; đề hiện dạng lưới số, chạm để chọn Làm bài thi hoặc Luyện tập trong bảng dưới), chủ đề từ vựng (Tất cả / Trong sổ / theo cấp, mỗi lần 50 từ), Ngữ pháp và Lộ trình (theo cấp; lộ trình mở sẵn cấp gần điểm hiện tại), Speaking/Writing (theo bộ, mở bộ chưa làm xong), Sổ câu sai và Xem lại đáp án (theo Part). Chủ đề từ vựng thành lưới 2 cột có icon theo chủ đề (cùng bộ với Trang chủ, Thêm); 28 ngày gần nhất thành biểu đồ cột. Trang mới mở ở đầu, Quay lại trả về đúng chỗ đang cuộn | Chủ dự án thấy trang Thi thử và các danh sách quá dài, khó dùng |
| 2026-12-23 | Phiên bản 1.1.0 (versionCode 2): APK release kèm sẵn ảnh Part 1 và toàn bộ giọng neural (≈ 270 MB), đăng ở GitHub Releases; README có ảnh giao diện chụp từ bản web (khung iPhone, dữ liệu học mẫu) trong `docs/screenshots` | Bản 1.0.0 cần nhập gói ảnh/giọng riêng; người xem repo cần thấy giao diện trước khi cài |
| 2026-12-30 | GĐ14 theo app học tiếng Trung của chủ dự án: nội dung mới viết tay trong `tools/content-gen/src/extras` (66 nhóm từ dễ nhầm, 150 câu tìm chỗ sai theo 15 chủ điểm, `guide.json` dùng chung Android và web), xuất ra `assets/content/{confusables,errors,guide}.json`, không vào manifest/Room, app đọc thẳng file | Nhỏ, chỉ đọc; khỏi đổi schema nội dung và bộ nạp, web dùng lại đúng file |
| 2026-12-30 | Bài cố định (trắc nghiệm từ, ghép câu, từ dễ nhầm, tìm chỗ sai): điểm cao nhất lưu ở bảng `practice_score` (DB v8, AutoMigration 7→8, có trong sao lưu); bài từ vựng chia theo chủ đề + cấp, mỗi bài ~10 từ theo thứ tự cố định (cấp, từ, id), đuôi ngắn gộp vào bài trước; từ 70% là đạt; XP mỗi bài = số câu đúng + 5 | Bài không đổi giữa các lần làm thì điểm cao nhất mới có nghĩa; giống app tiếng Trung |
| 2026-12-30 | Ghép câu dùng câu ví dụ của từ vựng (5–14 từ); đóng vai dùng hội thoại Part 3 luyện tập có bản dịch khớp từng câu (274 nhóm), không dùng câu của đề thi | Có sẵn câu + nghĩa viết tay; không lộ đề |
| 2026-12-30 | Mức ghi nhớ mong muốn của FSRS chỉnh 80–95% (mặc định 90%) trong Cài đặt; tỉ lệ nhớ thực tế = lượt ôn thẻ đã có khoảng cách ≥ 1 ngày trong 30 ngày, trả lời khác Quên; cần ≥ 30 lượt mới nhận xét (lệch > 5 điểm so với mục tiêu) | Giống app tiếng Trung; ít lượt thì tỉ lệ không đáng tin |
| 2026-12-30 | XP cấp l cần 50·l·(l−1) XP, danh hiệu theo cấp; 27 huy hiệu Android (từ đã thuộc, chuỗi ngày, đề full, số câu, bài đạt, unit, XP, điểm ước tính), web 24 huy hiệu (web không theo dõi unit) | Dùng số liệu đã có, không cần bảng mới |
| 2026-12-30 | "Từ của tôi" lưu như từ vựng IMPORTED (topic `mine`, id `my_<millis>`) nên sao lưu và nạp lại nội dung đều giữ; từ đã có trong kho thì chỉ thêm thẻ. Web lưu trong `S.myWords` và nhắc sao lưu khi quá 7 ngày | Dùng lại đường dữ liệu từ nhập, không thêm bảng |

### 14.3 Tiến độ

| Giai đoạn                     | Trạng thái      | Ghi chú |
| ----------------------------- | --------------- | ------- |
| GĐ0 Môi trường & khung | ✅ Xong (2026-12-04) | Đã kiểm tra trên emulator; còn cài thử lên điện thoại thật |
| GĐ1 Dữ liệu & nội dung mẫu | ✅ Xong (2026-12-04) | 28 test pass; nội dung mẫu v1 |
| GĐ2 Test engine + Placement | ✅ Xong (2026-12-04) | 35 unit + 13 instrumented test pass; đã làm trọn placement trên emulator (ra kết quả, resume sau khi kill app); còn thử trên điện thoại thật |
| GĐ3 Luyện Part + Lỗi sai | ✅ Xong (2026-12-04) | 46 unit + 15 instrumented test pass; đã thử trên emulator: luyện Part 5/Part 3, sổ lỗi sai (nhóm theo Part/kỹ năng), làm lại câu sai, bookmark + ghi chú, tra từ + thêm sổ từ. Kho từ mẫu còn nhỏ nên nhiều từ chưa tra được |
| GĐ4 Từ vựng + Ngữ pháp | ✅ Xong (2026-12-04) | 62 unit + 19 instrumented test pass (ôn thẻ qua nhiều ngày bằng đồng hồ giả lập); đã thử trên emulator: học từ mới, 4 kiểu bài + trộn, sổ từ + tìm không dấu, chi tiết từ, thẻ đến hạn ở Trang chủ, bài giảng ngữ pháp → bài tập → độ chính xác. Mini-game + phát âm (P1) để sau |
| GĐ5 Lộ trình + Thống kê | ✅ Xong (2026-12-04) | 89 unit + 25 instrumented test pass (kế hoạch, tự tick, bỏ lỡ 3 ngày, unit DONE/mở khóa). Đã thử trên emulator: thẻ Hôm nay + tự cập nhật tiến độ, Lộ trình/Unit/kiểm tra unit, Thống kê (Vico + heatmap), đổi kế hoạch ở Cá nhân, xin quyền + thông báo nhắc học hiện đúng giờ. Kho câu mẫu nhỏ nên một số nhiệm vụ (vd. 12 câu Part 5) chưa đủ câu |
| GĐ6 Dictation + Shadowing | ✅ Xong (2026-12-05) | 99 unit + 28 instrumented test pass (diff từ, tách câu, migration v3, kế hoạch tự tick). Đã thử trên emulator: dictation trọn câu (gợi ý, tốc độ, tô màu diff, lịch sử), shadowing (karaoke + lặp A–B, xin quyền micro, ghi âm m4a, nghe lại/so sánh, nhận dạng giọng nói báo "không nghe rõ" vì mic emulator im lặng). Chấm % bằng giọng thật cần thử trên điện thoại |
| GĐ7 Speaking + Writing (không AI) | ✅ Xong (2026-12-05) | 108 unit + 32 instrumented test pass (chấm/quy đổi, kiểm tra câu W1–5, kế hoạch S/W, repository, migration v4). Đã thử trên emulator: luyện Speaking Q1 (đếm giờ, bíp, ghi âm m4a, tự chấm, câu mẫu), Writing Q1 (kiểm tra trực tiếp), đề Writing 8 câu → tự chấm → ≈ 120/200, đề Speaking 11 câu → ≈ 130/200, thoát giữa đề, nhiệm vụ Speaking tự tick. Transcript giọng thật (và ghi âm + nhận dạng cùng lúc) cần thử trên điện thoại |
| GĐ8 Cài đặt + Backup + Polish | ✅ Xong (2026-12-05) | 108 unit + 39 instrumented test pass (sao lưu → xoá → khôi phục giống hệt, file hỏng không đụng dữ liệu, giữ 4 bản tự động, import gói + media + trùng id + gói hỏng). Đã thử trên emulator: sao lưu ra Downloads → gỡ app → cài lại → khôi phục → tiến độ + theme tối + cỡ chữ còn nguyên; nhập gói .zip; tạo bản tự động; xoá tiến độ 2 bước; xoay màn hình; cỡ chữ lớn nhất. Mất audio focus do cuộc gọi thật cần thử trên điện thoại |
| GĐ9 Nội dung | ✅ Xong MVP (2026-12-06) | Nội dung viết tay, không AI. Kho luyện: P1 30 nhóm, P2 150, P3 40 (120 câu), P4 30 (90), P5 300, P6 30 (120), P7 60 đoạn đơn + 15 đoạn kép/ba; 2 full test × 200 câu (TEST-only, đúng 6/25/39/30/30/16/54); 602 từ / 15 chủ đề; 30 chủ đề ngữ pháp; 5 bộ Speaking + 5 bộ Writing; lộ trình 22 unit phủ đủ 30 chủ đề. Validator: 0 lỗi, 0 cảnh báo. 109 unit + 39 instrumented test pass (BundledContentTest kiểm tra assets bằng ContentValidator của app). Emulator: app seed content v14 (861 nhóm) không lỗi. Placement giữ nguyên bản mẫu (19 nhóm); mức "Đầy đủ" của 8.2 làm dần sau |
| GĐ10 Kiểm thử & Release | 🟡 Đang làm (2026-12-06) | Xong: 109 unit + 42 instrumented test pass (thêm `MainFlowsTest`: onboarding → placement → kết quả, luyện Part 5, học thẻ từ mới; chạy qua Test Orchestrator xoá dữ liệu trước mỗi test), lint 0 lỗi, `assembleRelease` có R8 (APK ≈ 4 MB). Đã chạy bản release (ký tạm bằng khoá debug) trên emulator: sửa crash khởi động do R8 đổi tên enum tham số route; các màn chính, full test, sao lưu/khôi phục đều chạy. README.md xong. Còn: cài bản release lên điện thoại và dùng thật 7 ngày không crash. Sau rà soát: placement 2 đề × 50 câu, mini/Listening/Reading test 100 câu, gỡ AI (DB v5) — 114 unit + 40 instrumented test pass, đã thử placement A → làm lại ra đề B và danh sách đề trên emulator. Tiếp: 20 đề cuối unit viết riêng, sửa Back ở màn Kết quả sau onboarding, lint 0 lỗi / 5 cảnh báo, version 1.0.0; 114 unit + 40 instrumented test pass; bản release (R8, ký tạm khoá debug) mở được và làm được đề cuối unit trên emulator |
| Nội dung mức "Đầy đủ" (8.2) | ✅ Xong (2026-12-06) | Đợt bổ sung viết tay, không AI: kho luyện P1 120 / P2 500 / P3 200 / P4 150 / P5 1.000 / P6 100 / P7 200 + 60; từ vựng 2.003; S/W 20 + 20 bộ; full test 10 (+ Listening/Reading test 10 + 10); placement 6 đề × 50. Validator 0 lỗi / 0 cảnh báo, manifest v122, unit test pass sau mỗi đợt. Mini test 3–10 = nửa mỗi Part của full test 3–10 (cùng cách chọn như mini 1–2). Emulator: 40 instrumented test pass (gồm BundledContentTest), app mở và seed gói mới không lỗi. Còn: thử trên điện thoại thật |
| GĐ11 Khắc phục 5 điểm yếu | ✅ Xong (2026-12-07) | #4 hiệu chỉnh điểm, #5 nhận xét S/W, #3 soát độ khó (88 nhóm viết lại, manifest v130) xong. #1 gói giọng Piper 12.357 câu (2 zip, 142 MB) nhập và phát được trên emulator. #2: 170 ảnh CC0 (Wikimedia Commons), 170 nhóm Part 1 viết lại theo ảnh, `toeic-photos.zip` 45 MB nhập trên emulator → 170 ảnh, bài luyện Part 1 hiện ảnh thật. Validator 0 lỗi/0 cảnh báo, unit test pass |
| GĐ12 Cải thiện cách học | ✅ Xong (2026-12-08) | 6 mục ở 11/GĐ12; unit test pass sau mỗi mục, 41 instrumented test pass trên emulator (gồm ôn lỗi 1/3/7 ngày), app cài và mở được với DB v6; ảnh màu: gói `toeic-photos.zip` dựng lại (170 ảnh), manifest v138 |
| GĐ13 Bám đề thật + số lượng + UI + cách học | ✅ Xong (2026-12-23) | 20 đề full đúng thành phần đề thật, kho luyện cân lại tỉ lệ; placement 52 câu và đề cuối unit theo tỉ lệ đề thật; 3.008 từ; Part 1 200 nhóm luyện tập, mọi nhóm Part 1 có ảnh (334 ảnh); ảnh + giọng neural nằm sẵn trong APK; tổng 9.022 câu, validator 0 lỗi / 0 cảnh báo, manifest v162; FSRS-6 (DB v7), Trang chủ mới, Lexend; unit test pass |
| GĐ14 Theo app học tiếng Trung | ✅ Xong (2026-12-30) | 8 mục ở 11/GĐ14 trên Android và web: 66 nhóm từ dễ nhầm, 150 câu tìm chỗ sai, trắc nghiệm từ và ghép câu theo bài cố định, đóng vai Part 3, XP/huy hiệu/tỉ lệ nhớ/dự báo 14 ngày, mức ghi nhớ 80–95%, Từ của tôi, hướng dẫn sử dụng; DB v8; content-gen 0 lỗi / 0 cảnh báo, manifest v163; 165 unit test + 44 instrumented test pass trên emulator (gồm migrate 7→8); đã mở thử các màn mới trên emulator; web chạy hết các màn mới không lỗi console; phiên bản 1.2.0 (versionCode 3) |
