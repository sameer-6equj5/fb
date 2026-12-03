# A12 Mistake Bank: wrong-question notebook with OCR and spaced revision (L12)

Round 2b deep dive, 2026-11-18 (IST). Sources fetched tonight: Google suggest, Google Play search and detail pages (curl, gl=in), AppGoblin app pages, iTunes Search API (IN, US), ML Kit and Play policy docs, HN Algolia. Round 1 inputs: note 01 (P3, I2), long list §1 theme 9 and the L12 row. Labels: [P] = primary page fetched tonight; [R1] = carried over from Round 1; [est] = estimate.

## 1. Verdict snapshot

**KEEP as an alternate only. If it is built, make it bilingual (Hindi/English) and multi-exam, with JEE/NEET (and NEET PG) as the ASO and search entry point, and bundle it with L36 Paper Mock as the differentiator.** Treat SSC/banking in Hindi as a *hypothesis* for the weekend test, not the lead: Testbook's saved-question complaints support it, but there is no search demand ("ssc mistake", "bank exam mistake", "galti notebook" and "गलत प्रश्न" all return nothing relevant). Do not promote it to the shortlist.
- Why: the practice is real. JEE/NEET coaching blogs (Narayana, Aakash, PrepLadder, Edufever) teach "mistake notebooks", and Google suggest completes "mistake notebook for neet/jee" and "error book for neet/jee". But about 10 dedicated Android apps (2026 release verified for 3) and about 15 iOS apps (mostly 2026) exist with no organic traction. The best one, Missnote, has about 1.7K installs in 6 months and 191 MAU. The closest copy of our exact spec (JEE/NEET, error types, spaced revision) launched in Oct 2026 and has 44 installs. Demand for a *standalone app* looks thin, and willingness to pay is weak.
- Not a drop: there is no hard blocker. Feasibility is easy (ML Kit, photo picker, share sheet, WorkManager, widget) and there are no policy blockers. The upside is capped, though. Re-score is **22.5 (was 25.5)**.

## 2. Demand evidence

### Takeaway
Demand for the *practice* (an error or mistake notebook) is visible in JEE/NEET search completions, mainstream coaching blogs and Testbook reviews. Demand for a *dedicated app* is weak: a dozen 2026 entrants together show only low-thousands of installs. The strongest adjacent signal is an Indian spaced-revision app (Reviser) at 17K installs in 10 months.

### Cited Findings
- **Google suggest (gl=in, hl=en, fetched 2026-11-18) [P].** The practice is searched by exam name. Suggest returns no volumes, so these show only that the queries exist:
  - "mistake notebook for" → "mistake notebook for neet", "mistake notebook for jee", "how to make mistake notebook for neet", "how to make mistake notebook for jee" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=mistake%20notebook%20for)
  - "error book for" → "error book for neet", "error book for jee", "error book for studying", "error book format", "error book for physics", "common error book for ssc cgl" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=error%20book%20for)
  - "error notebook" → "error notebook jee", "error notebook template", "error notebook means", "error notebook gaokao" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=error%20notebook)
  - "mistake notebook neet" → "mistake notebook neet pg", "error notebook neet" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=mistake%20notebook%20neet)
  - "mistake diary" → "mdcat mistake diary", "nearpeer mistake diary". Pakistan's MDCAT prep platform Nearpeer appears to ship a "mistake diary", so test-prep vendors already bundle the feature — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=mistake%20diary)
  - App-intent phrasing is modest. The bare query "mistake notebook" (hl=en, gl=ng; the suggestions look global, not Nigeria-specific) completes to "mistake notebook neet", "…template", "…chinese", "…learning", "…jee", "…app", "…pdf", "…reddit", "…neet pg". So "app" is one of several intents, alongside "template" and "pdf" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=ng&q=mistake%20notebook). "mistake book app" → "error book app". "wrong question book app", "revision app for ssc" and "error log app for" return **no completions** — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=wrong%20question%20book%20app)
  - **SSC/banking and Hindi probes return nothing relevant.** "ssc mistake" gives only steno-typing and registration mistakes; "bank exam mistake" gives "bank exam error detection questions" (grammar); "galti notebook" gives none; "गलत प्रश्न" gives only true/false-question phrases — [ssc](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=ssc%20mistake), [hindi](https://suggestqueries.google.com/complete/search?client=firefox&hl=hi&gl=in&q=%E0%A4%97%E0%A4%B2%E0%A4%A4%20%E0%A4%AA%E0%A5%8D%E0%A4%B0%E0%A4%B6%E0%A5%8D%E0%A4%A8). Indonesia: "buku catatan kesalahan" → only "buku catatan kesalahan siswa" (a school-discipline book); "catatan soal salah" gives none — [suggest id](https://suggestqueries.google.com/complete/search?client=firefox&hl=id&gl=id&q=buku%20catatan%20kesalahan).
- **Coaching and topper content (web search, 2026-11-18; advice pieces, not data).** The practice is mainstream JEE/NEET coaching advice:
  - Narayana's "The 'Error Loop': How JEE & NEET Toppers Fix Mistakes Faster" — [Narayana](https://www.narayanacoachingcenters.in/blog/?p=1319)
  - Edufever's "the right way to maintain a mistake notebook for NEET UG to score 650". It advises tagging each error as conceptual, careless, guessing or time pressure, not recopying full solutions, and revising weekly and intensively in the last 1-2 months — [Edufever](https://www.edufever.com/the-right-way-to-maintain-a-mistake-notebook-for-neet-ug-to-score-650)
  - PrepLadder's "How to Create and Use a Mistake Notebook for NEET PG" — [PrepLadder](https://www.prepladder.com/neet-pg-study-material/preparation-strategy/how-to-use-mistake-notebook-for-neet-pg)
  - Nprep (nursing) — [Nprep](https://nprep.in/blogs/the-decision-to-create-a-mistake-notebook-and-shift-from-scattered-learning-to-structured-approach)
  - Aakash — [Aakash](https://www.aakash.ac.in/blog/wp-json/wp/v2/posts/271473)
  - A guide recommending a one-page error log reviewed "twice a week for 15–20 minutes" (search snippet; source attribution unclear)
  - None of these are SSC/banking sources.
  - "testbook saved questions" exists as a completion — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=testbook%20saved%20questions)
- **Testbook reviews (India App Store) [R1].** 7 of 38 low-star reviews (18%) are missing-feature requests, mostly about saved questions: "i desperately need filter option in saved questions". Four most-helpful reviews ask for subject-wise or custom-folder saved questions. Most of these are iOS/iPad users, so the Android folder gap is unverified — [Testbook feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1666802218/sortby=mostrecent/json), [most helpful](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1666802218/sortby=mosthelpful/json).
- **Adjacent install demand (AppGoblin, 2026-11) [P].** Reviser: Study & Remember (Indian dev POR7AL, chapter-level spaced revision) was released 2026-01-06. It has about 17K installs, 158 ratings (4.6 on Play), 1.1K MAU, +1.1K installs per month, and the trend is "Declining" — [AppGoblin](https://appgoblin.info/apps/com.por7al.reviser), [Play](https://play.google.com/store/apps/details?id=com.por7al.reviser&hl=en&gl=in).
- **Incumbent bundling [P].** MARKS: IIT JEE & NEET Prep (1M+ installs, 4.6★, 74.2K reviews) lists "Bookmark important questions and [add] them to your notebooks". One review says it helps with "analysing mistakes and identifying weak topics" — [Play](https://play.google.com/store/apps/details?id=com.scoremarks.marks&hl=en&gl=in).
- **Supply flood as a demand signal [P].** iTunes India returned 14 results for "mistake notebook" and 11 for "error notebook". Nearly all were released in 2026, and **every dedicated app has 0 ratings**: ErrorBank, Errata, Missnote, MistakeBook GCSE ₹199, Demistake AI, My Mistakes Notebook, MistakeKit, DSE MistakeBook, QuickErrNote, Error Pilot, Yanlış Defteri and others — [iTunes IN](https://itunes.apple.com/search?term=mistake+notebook&country=in&entity=software&limit=15), [iTunes IN error notebook](https://itunes.apple.com/search?term=error+notebook&country=in&entity=software&limit=15). In the US, "Error Note" ($0.99, 2025-12) and "Errly: AI Tutor & Error Book" also have 0 ratings — [iTunes US](https://itunes.apple.com/search?term=mistake+notebook&country=us&entity=software&limit=10).
- **HN Algolia [P].** "error notebook", "mistake notebook" and "wrong answer journal" return no relevant stories; all hits are about Jupyter. No developer or maker discussion of this niche — [HN](https://hn.algolia.com/api/v1/search?query=mistake%20notebook&tags=story).

### Inferences
- The strongest pull comes from JEE/NEET aspirants ("mistake notebook for neet/jee" plus "how to make…"), and the advice is toppers' paper-notebook advice ("how to make" queries). Most of these people want a *method*, not an app. That fits the weak app-intent completions.
- SSC/banking demand looks more like "common error book for ssc cgl", which is English grammar "spot the error" content, not a personal mistake log. The direct SSC/Hindi probes returned nothing. The SSC angle therefore rests only on the Testbook saved-question complaints, so it is a hypothesis to test, not the entry point.
- Users see the coaching advice (tag by error type, revise weekly) as a *paper or template* habit, so the app competes with a ₹30 notebook and free templates more than with other apps.
- Missnote's 1.7K installs in 6 months and Reviser's 17K in 10 months suggest that an ASO-optimised, localised entrant could reach low tens of thousands of installs a year. It is unlikely to get much beyond that without content or influencer distribution [est].

### Gaps
- YouTube, Reddit and Play reviews are not reachable tonight, so "error notebook" topper-video view counts are **not verified**.
- Google suggest gives no search volumes. Volumes would need Keyword Planner or Play Console store-listing experiments.
- Demand in Indonesia, the Philippines and Nigeria was not tested. "buku kesalahan" on gl=in returned only grammar and religion books, so it is not the right phrase (Indonesian "buku catatan soal salah"? unverified).

## 3. Competitors verified

### Takeaway
The market is crowded with tiny 2026 apps, and **one already matches the L12 spec almost word for word** (My Mistakes Notebook: JEE & NEET, Oct 2026, 44 installs). Nobody has scale except general tools (AnkiDroid 10M+) and content incumbents with bookmark-to-notebook features (MARKS 1M+, Testbook). Nobody targets Hindi SSC/banking users, but probes found no search demand there either, so this is untested white space, not proven demand.

### Cited Findings (Play data fetched 2026-11-18 from play.google.com gl=in; installs from AppGoblin estimates where available)

| App | Store link | Installs | Rating | Price model | Account needed? | Released / last update | Biggest weakness |
|---|---|---|---|---|---|---|---|
| Missnote: Exam Mistake Log (Mooncode, KR) | [Play](https://play.google.com/store/apps/details?id=com.mooncode.missnote&hl=en&gl=in) / [AppGoblin](https://appgoblin.info/apps/com.mooncode.missnote) | Play 1K+; AppGoblin about 1.7K, +371/mo, 191 MAU | no rating shown (AppGoblin: "Ratings not yet available") | Free + IAP, no ads | unverified | 2026-05-06 / 2026-10-21 | Generic (photo, scanner, tags, notebooks); no exam-specific taxonomy or Hindi; review text not reachable |
| MistakeBook (Wu Wei Shuo, TW) | [Play](https://play.google.com/store/apps/details?id=com.btpastry.mistakebook&hl=en&gl=in) / [AppGoblin](https://appgoblin.info/apps/com.btpastry.mistakebook) | about 404, 40 MAU | none | Free + IAP + ads | No: "stored locally on your device, and the app works offline" | 2026-03-13 / 2026-10-30 | Camera/crop/mask/spaced review is solid, but no OCR search and not India-focused |
| My Mistakes Notebook: JEE & NEET (Turkce Uygulama Merkezi; package yanlisdefterim) | [Play](https://play.google.com/store/apps/details?id=com.wallex.yanlisdefterim&hl=en&gl=in) / [AppGoblin](https://appgoblin.info/apps/com.wallex.yanlisdefterim) | about 44, 22 MAU (Play 50+) | no rating shown (AppGoblin: not yet available) | Free + IAP, no ads | unverified | 2026-10-05 / 2026-11-12 | **Same spec as L12**: photo, crop, subject tags, "silly mistake, concept gap, calculation error or time pressure", spaced revision, "right three times in a row = mastered", reminders. English only, JEE/NEET only, new |
| Reviser: Study & Remember (POR7AL, IN) | [Play](https://play.google.com/store/apps/details?id=com.por7al.reviser&hl=en&gl=in) / [AppGoblin](https://appgoblin.info/apps/com.por7al.reviser) | about 17K, 1.1K MAU | 4.6 (158 ratings) | Free + IAP, no ads | unverified | 2026-01-06 / 2026-10-20 | Topic-level, not question-level. Reviews: "can't find any option to edit the texts after I have already logged it"; wants "a visual Calendar layout"; "pls free the option where we can adjust the frequency… I am ready to see ads for that cuz i am student" |
| MARKS: IIT JEE & NEET Prep (ScoreMarks) | [Play](https://play.google.com/store/apps/details?id=com.scoremarks.marks&hl=en&gl=in) | 1M+ | 4.6 (74.2K reviews) | Free + IAP (no ads label) | yes (content platform; unverified) | — / 2026-10-09 | Notebooks work only for MARKS' own PYQ bank, not for outside mocks or books. Review: "this new version is pathetic… complexes have been made to reach questions" |
| AnkiDroid | [Play](https://play.google.com/store/apps/details?id=com.ichi2.anki&hl=en&gl=in) | 10M+ | 4.7 (169K reviews) | Free, open source | No | — / 2026-10-18 | Generic flashcards. Making image-occlusion or question cards from screenshots is laborious, and Anki is called "outdated, unintuitive interface" [R1 snippet](https://nibble-app.com/blog/anki-review) |
| ReQuizNote: Worksheet Eraser (KR) | [Play](https://play.google.com/store/apps/details?id=kr.koat.requiz&hl=en&gl=in) | 100+ | none | IAP + ads | unverified | — / 2026-11-17 | Erases handwriting on worksheets to re-solve them; Korean school focus |
| Question Notes (samapp) | [Play](https://play.google.com/store/apps/details?id=com.samapp.questionnotes&hl=en&gl=in) | 100+ | unverified (scraped value likely from a similar-app card) | IAP | unverified | — / 2026-07-30 | Tiny |
| Mistake Coach: Study Review | [Play](https://play.google.com/store/apps/details?id=com.mistakecoach.app&hl=en&gl=in) | 50+ | none | Free (no IAP/ads label) | unverified | — / 2026-08-13 | Tiny |
| Mastery Book: JEE/NEET Tracker | [Play](https://play.google.com/store/apps/details?id=com.neocognizantlabs.masterybook&hl=en&gl=in) | 50+ | none | IAP | unverified | — / 2026-02-23 (stale) | Tiny, stale |
| MistakeBook: Exam Flashcards | [Play](https://play.google.com/store/apps/details?id=com.mistakebook.examflashcards&hl=en&gl=in) | 10+ | unverified | ads | unverified | — / 2026-10-16 | Tiny |
| Errorly: Mistake Tracker | [Play](https://play.google.com/store/apps/details?id=com.kulliongames.errorly&hl=en&gl=in) | 5+ | none | IAP | unverified | — / 2026-10-10 | Tiny |
| Failnote (life-mistake journal) | [Play](https://play.google.com/store/apps/details?id=com.app.failnote&hl=en&gl=in) | 50+ | unverified | IAP + ads | unverified | — / 2026-10-09 | Not exam-focused |
| iOS: about 15 dedicated 0-rating apps (ErrorBank, Errata, Missnote, MistakeBook GCSE ₹199, MistakeBook ×2, MistakeKit, DSE MistakeBook, QuickErrNote, Error Pilot, Yanlış Defteri, My Mistakes Notebook, Demistake AI, Error Note, Errly…) | [iTunes IN](https://itunes.apple.com/search?term=mistake+notebook&country=in&entity=software&limit=15) | n/a (0 ratings each) | 0 | mostly free; MistakeBook GCSE ₹199 and Error Note $0.99 paid | — | mostly 2026 (Demistake 2025-04, Error Note 2025-12) | No traction anywhere |
| Substitutes: paper notebook; Notion/Sheets templates (e.g. DailyForm Student Planner OS has a "Mistake Log — sort each miss as concept, slip, or time"); phone gallery album; in-app bookmarks (Testbook, MARKS) | [DailyForm Notion](https://dailyform.notion.site/DailyForm-Student-Planner-OS-Template-6b7154d24aaf8271ba8a818a3725df58) | n/a | n/a | free | Notion account | — | No scheduling or widget on paper or gallery; Notion is heavy on low-end phones and needs an account. No standalone Notion "mistake notebook" template found in search |

- Play search result lists used: ["mistake notebook"](https://play.google.com/store/search?q=mistake%20notebook&c=apps&hl=en&gl=in), "error notebook", "mistake book exam", "mistake tracker study", "error book jee neet". The last one returned content apps (Errorless NCERT books, Allen, Vedantu, MARKS), not mistake logs. A Hindi query ("galat prashn") found nothing relevant [P].
- Play ratings for small apps: the scraper took the first "Rated X stars" on each page, which can belong to a similar-apps card. Only the Reviser, MARKS and AnkiDroid ratings (which match review counts) are trusted.
- Testbook (54.7M installs [R1](https://appgoblin.info/apps/com.testbook.tbapp)) already has save/bookmark on Android. The gap is organisation and revision, and that is unverified on Android [R1].

### Inferences
- Apply the gap rule: we searched and found only tiny or stale dedicated apps, so **G = 4**, with a crowding caveat. Expect 3-5 more clones in the next 6 months. Our moat is not features. It is (a) Hindi and regional languages via the 78-language pipeline, (b) multi-exam taxonomies (JEE/NEET first; SSC/banking as a test) (Quant/Reasoning/English/GA; "silly/concept/time/guess"), (c) share-sheet capture from test apps and Telegram PDFs, and (d) ASO speed.
- None of the dedicated apps seems to use OCR for *search*. That is a small but real differentiator: finding "that profit-and-loss question" six weeks later.

### Gaps
- Play review text for Missnote could not be extracted because the Play page shows no review snippets for small apps, so user complaints about dedicated mistake apps are unknown.
- Competitor IAP prices: the Play page "₹… per item" strings could not be tied to each app reliably, so they are not reported.
- Whether Missnote, Reviser or the JEE/NEET notebook need an account: unverified (data-safety pages not fetched).

## 4. Feasibility

### Takeaway
Tier A, fully offline, all standard APIs. The key design choice is **image-first, OCR as an index**. ML Kit reads Latin and Devanagari but does not claim support for math notation, so keep the cropped image as the card and use OCR text only for search and auto-tagging.

### Cited Findings
- ML Kit Text Recognition v2 supports Latin, Chinese, **Devanagari**, Japanese and Korean. Bundled `com.google.mlkit:text-recognition-devanagari:16.0.1` adds about 4 MB per script per architecture. The unbundled Play-services version adds about 260 KB, but the model downloads on first use and returns no results until then. **minSdk 23.** Each character should be at least 16×16 px, and above 24×24 gives no gain — [ML Kit v2 Android](https://developers.google.com/ml-kit/vision/text-recognition/v2/android).
- The ML Kit Devanagari recognizer supports Hindi, Marathi and Nepali (Sanskrit experimental). The languages page does not say whether it also reads Latin/English, so mixed Hindi-English questions may need both recognizers — [ML Kit v2 languages](https://developers.google.com/ml-kit/vision/text-recognition/v2/languages).
- The ML Kit page does not mention math or equation recognition, or handwriting — [same](https://developers.google.com/ml-kit/vision/text-recognition/v2/android).
- Photo access: apps targeting API 33+ may use READ_MEDIA_IMAGES only if their core function needs broad media access. Everyone else must use the Android Photo Picker (Android 11+, backported to older and Go devices). Full compliance has been mandatory since 2025-05-28 — [Play Photo & Video Permissions](https://support.google.com/googleplay/android-developer/answer/14115180).
- Screenshot blocking: a Testbook help-centre article titled "why am I not able to take a screenshot" exists (search-result title; the page now returns 404, there is no Wayback snapshot, and its content is unverified). A search snippet said Testbook offers screenshots only during live classes via a camera icon. That implies other screens block capture, likely with FLAG_SECURE, but it is **not confirmed** — [Testbook help (404 tonight)](https://intercom.help/testbook-da1e94f5d0c5/en/articles/6655231-why-am-i-not-able-to-take-a-screenshot). FLAG_SECURE makes captures black — [Sauce Labs doc (search snippet)](https://docs.saucelabs.com/mobile-apps/features/bypass-screenshot/).

### Inferences: exact build
- **Capture paths:**
  1. `ACTION_SEND`/`ACTION_SEND_MULTIPLE` intent filter for `image/*` and `application/pdf`, so users can share a screenshot, a Telegram image or a PDF page.
  2. Photo Picker (`PickVisualMedia`), so no media permission is needed.
  3. CameraX in-app capture of a printed book, a paper mock or *another phone's screen* (the workaround if a test app blocks screenshots). Only the CAMERA permission is needed, at runtime.
  4. `PdfRenderer` to pick a page from a question-paper PDF.
- **Processing:** crop (an open-source crop library or a Compose implementation), then ML Kit Latin plus Devanagari recognisers on-device. Run both, because Latin coverage of the Devanagari model is undocumented, and merge or keep the higher-confidence result; check this in the bench test. Store the image file plus OCR text in Room with an FTS4 table for search. Auto-suggest a subject from keyword dictionaries (e.g. "ratio", "compound interest" → Quant; "syllogism" → Reasoning). Use Gemini Nano/ML Kit GenAI only where AICore exists, optionally.
- **Revision:** Leitner-style 1-3-7-21-60 days, with "got it / missed again". Use WorkManager for the daily digest notification (POST_NOTIFICATIONS on 13+) and a Glance home-screen widget ("5 due today", tap to review). No exact alarms are needed, which avoids the SCHEDULE_EXACT_ALARM policy.
- **Offline:** 100%. Bundle the Latin and Devanagari models (about 8 MB per arch) so OCR works on first launch with no Play-services download. Back up with Android Auto Backup (≤25 MB, so images are too big) plus a manual ZIP export/import via SAF. PDF export uses `PdfDocument`.
- **minSdk 23-26** covers essentially all active Indian devices [est; device-share figure not fetched tonight].
- **Math accuracy:** OCR will mangle fractions, exponents and Greek letters in JEE/NEET questions. That is fine if the image is the card. SSC/banking questions are mostly plain text and numbers, so OCR search works better there. That makes SSC/banking a good OCR fit if the weekend test shows demand.

### Gaps
- No measured ML Kit accuracy figures for Hindi exam text or screenshots were found tonight. A 30-screenshot bench test on day 1 is recommended.
- Whether Testbook, Adda247 or PW Android test screens set FLAG_SECURE: **unverified**. Test this on a device during validation.

## 5. Play policy & legal risks

- **Photo/Video permission.** Do not declare READ_MEDIA_IMAGES; use the Photo Picker and the share sheet — [policy](https://support.google.com/googleplay/android-developer/answer/14115180). Mitigation: designed out.
- **Copyright of captured questions.** Questions from Testbook, Adda247 or coaching books are third-party content. Personal, private study notes are low risk, but **any sharing or "community question bank" feature would turn this into redistributing copyrighted mock content**. Mitigation: no cloud and no sharing in v1; export goes only to the user's own PDF. Avoid naming Testbook, Adda247 or PW in the listing to stay clear of trademark and impersonation issues — [Play Impersonation policy](https://support.google.com/googleplay/android-developer/answer/9888374) (page title verified: "Impersonation - Play Console Help").
- **Circumventing FLAG_SECURE.** Never use Accessibility or MediaProjection to grab protected screens. That would breach the other app's protection and risk Play's Accessibility/Deceptive Behaviour rules. Mitigation: support only user-initiated screenshots, the camera and the share sheet.
- **Families/Designed for Families.** NEET/JEE students are often under 18. Do not target children (set the audience to 18+ or 13+ "not designed for children") to avoid Families policy and AdMob child-directed treatment. If 13-17 are included, ads must be family-safe — [Play Families policy](https://support.google.com/googleplay/android-developer/answer/9893335) (page title verified: "Google Play Families Policies").
- **DPDP Act (India).** No data leaves the device, so there is minimal exposure. Keep the Data safety form at "no data collected", apart from AdMob, which collects device IDs and must be declared.

## 6. Money

### Takeaway
Expect lifetime ₹99-₹149 in India and an ad-supported free tier. Revenue will be small (AppGoblin puts every competitor at "<$10K/month", and a typical figure is far below that). Higher-WTP markets (Turkey's "yanlış defteri" culture, Korea's "오답노트", GCSE in the UK) are already occupied by local clones.

### Cited Findings
- MistakeBook – GCSE Revision is **₹199 paid upfront** on iOS India (0 ratings) — [iTunes](https://itunes.apple.com/search?term=mistake+notebook&country=in&entity=software&limit=15). Error Note (US) costs $0.99 upfront (0 ratings) — [iTunes US](https://itunes.apple.com/search?term=mistake+notebook&country=us&entity=software&limit=10).
- Every Play competitor is free with IAP. Missnote, Reviser and the JEE/NEET notebook have no ads, and MistakeBook TW and ReQuizNote have ads. AppGoblin estimates "$<10K monthly revenue" for each, which is only a ceiling bucket — [AppGoblin Missnote](https://appgoblin.info/apps/com.mooncode.missnote), [Reviser](https://appgoblin.info/apps/com.por7al.reviser).
- A Reviser user offers to watch ads rather than pay ("I am ready to see ads for that cuz i am student") — [Play](https://play.google.com/store/apps/details?id=com.por7al.reviser&hl=en&gl=in).
- India IAP revenue is about $0.03 per download, versus more than $0.20 in SEA/LatAm. Android payers skew to lifetime purchases. India banner eCPM is about 1/5-1/10 of the US. Cross-idea anchors are ₹49-299 — [long list §1 theme 9, citing R1 note 12](/fsx/shamiul.sheikh/an/research_notes/Serverless%20Android%20app%20opportunities/round-2/00_longlist.md).

### Inferences
- **Model:** free tier with up to 50 questions plus a banner on the list screen only (never during revision). Lifetime Pro at **₹99 (IN), IDR 29K, PHP 99, NGN 1,500 [est, regional anchors not verified tonight]** unlocks unlimited questions, PDF export, the widget themes, backup ZIP and the error-type analytics. Run a ₹149 test later.
- **Realistic year-1 numbers [est]:** 10-30K installs if ASO and Hindi work, at 1-2% conversion × ₹99 ≈ ₹10-60K (US$120-700) plus a small amount of AdMob. This is a portfolio app, not a business.

## 7. MVP build plan (solo, Kotlin/Compose)

**v1 features (3.5-4.5 weeks):**
1. Capture: share sheet (image/PDF), Photo Picker, CameraX, crop. (1 wk)
2. ML Kit OCR in Latin and Devanagari, Room plus FTS search, auto-subject suggestion from SSC/bank/JEE/NEET keyword lists. (0.5 wk)
3. Tagging: exam preset → subject → topic, error type (silly / concept / formula / time / guess), source (mock name, free text), optional answer image or text. (0.5 wk)
4. Revision engine: 1-3-7-21-60 Leitner, review screen (question first, tap to reveal the answer), streak, WorkManager daily notification, Glance widget. (1 wk)
5. Stats: mistakes by topic and error type, the "top 5 weak topics" this month. PDF export per topic. ZIP backup/restore. (0.5 wk)
6. Billing lifetime unlock, AdMob banner, localisation (Hindi first, then the 78 languages), Robolectric tests for the scheduler. (0.5-1 wk)

**Reused from FeedBlock:** Play Billing module and paywall, AdMob integration and consent (UMP), the 78-language localisation pipeline, Robolectric test setup, onboarding and settings scaffolding, notification channels. **Not reused:** the Accessibility/overlay engine (none needed).

**v2 ideas:** "Paper Mock" (L36) PDF plus OMR, where wrong answers drop straight into the bank. That is the only feature that turns this from "yet another mistake notebook" into a workflow nobody has. Also a re-test mode that shuffles 20 due questions as a timed mini-mock, and Gemini Nano topic tagging where available.

## 8. Weekend validation test

1. **Sat AM:** Play search "mistake notebook", "error book", "galti" and "SSC revision" on a real Indian Android account. Note the top 10 and read Missnote's and Reviser's 1-3★ reviews on-device. Also confirm whether Testbook, Adda247 and PW mock-solution screens block screenshots (FLAG_SECURE) and whether they have a "share question" button.
2. **Sat PM:** run an OCR bench test. Use 30 screenshots (10 SSC Quant/Reasoning in English, 10 Hindi-medium SSC/railway questions, 10 JEE/NEET) through an ML Kit sample app and score character accuracy and topic auto-tag hit rate. Kill-or-pivot rule: if Hindi accuracy is below 85%, drop OCR search for Hindi and stay image-only.
3. **Sun:** create a Play Console store listing with custom store listings or a pre-registration page in Hindi and in English, with 5 screenshots (Figma mock). Also post a 30-second demo reel or poll in 3-5 SSC/banking Telegram groups and Instagram aspirant pages, asking "Would you pay ₹99 lifetime for this?"
4. **Pass bar:** ≥200 pre-registrations or waitlist sign-ups in 7 days, or a store-listing install-intent CTR above the Education category median in Console. Otherwise, keep it as a portfolio filler or fold it into L36.

## 9. Key numbers

- About 10 dedicated Android mistake-notebook apps (2026 release verified for 3) plus about 15 iOS apps (mostly 2026), every iOS one at 0 ratings. The best Android one, Missnote, has about 1.7K installs in 6 months (+371/mo, 191 MAU). The exact-spec JEE/NEET clone has 44 installs. Reviser (Indian, topic revision) has 17K installs and 1.1K MAU and is declining.
- Incumbents: Testbook 54.7M, MARKS 1M+ (with notebooks), AnkiDroid 10M+. 18% of Testbook's low-star reviews are missing-feature requests, mostly about saved questions.
- Bundled ML Kit Devanagari adds about 4 MB per arch at minSdk 23. Price anchor: ₹199 paid upfront (iOS GCSE clone); planned ₹99 lifetime.

## 10. Re-score (1-5; Total = 1.5·P + 1.5·G + R + W + B + F)

| Dim | R1 | R2 | Justification |
|---|---|---|---|
| P pain | 3 | 3 | Real habit (toppers' error notebooks, Testbook requests), but paper notebooks and bookmarks partly solve it |
| G alternatives gap | 4 | 4 | Searched: only tiny or stale dedicated apps (≤1.7K installs). Caveat: an exact-spec clone exists and generic tools (Anki, MARKS notebooks) cover parts |
| R reach | 4 | 3 | Huge aspirant base, but app-intent search is weak ("wrong question book app" has no completions) and about 10 Android entrants got little organic pull |
| W willingness to pay | 3 | 2 | India about $0.03 IAP per download; student says "ready to see ads… cuz i am student"; all competitors in the <$10K/mo bucket |
| B build speed | 4 | 4 | 3.5-4.5 weeks with standard APIs; no backend |
| F fit | 4 | 3 | Reuses billing, ads and l10n, but none of FeedBlock's engine. CameraX, OCR and SRS are new skills |
| **Total** | **25.5** | **22.5** | **−3.0.** Stays an alternate; it would rise if bundled with L36 Paper Mock (a unique workflow) |

## 11. Open questions

- Do Testbook, Adda247 and PW Android solution screens block screenshots? If yes, the share-sheet path is dead for the biggest sources and capture becomes camera-only, which is clunkier.
- Hindi-medium ML Kit accuracy on real SSC screenshots (bench test needed).
- Missnote's user complaints and IAP price (needs on-device Play reading).
- Is there separate demand in Indonesia (UTBK/CPNS), the Philippines (board exams) and Nigeria (JAMB/WAEC)? Local-language suggest probes have not been run.
- Is bundling with L36 Paper Mock (PDF plus OMR, with wrong answers auto-filed) the better single product? It is likely the strongest differentiator, but it is untested.
