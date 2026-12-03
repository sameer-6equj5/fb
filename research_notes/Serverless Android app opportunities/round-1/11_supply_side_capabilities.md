# 11 - Supply side: new / under-used Android capabilities (2025-2026) and the app opportunities they open

Researcher notes, Round 1. Data pulled 2026-11-18 (IST morning). Official docs were fetched directly; GitHub numbers come from the GitHub search API (open issues, sorted by reactions; figures below are "+1" counts and comment counts at fetch time). Web-search budget ran out mid-session, so some planned lookups are in section 5 as gaps.

Format note: the coordinator's 5-section structure is used. Capability-to-opportunity mapping is in section 1 (as "capability facts and limits") and section 2.

---

## 1. Pain points found (here: capability facts + unmet needs seen in FOSS issue trackers)

### 1A. Capability facts, limits, device share (what a solo dev can use today)

**On-device generative AI (Gemini Nano via AICore / ML Kit GenAI)**
- ML Kit GenAI now lists: Prompt API (`GenerativeModel`, text + image input, typed structured output, tool declarations), agentic `AgentRunner`, Summarization, Proofreading, Rewriting, Image description, Speech recognition, Speech translation, Text-to-speech, Embeddings (pairs with AndroidX AppSearch for meaning-based search). [ML Kit GenAI overview](https://developers.google.com/ml-kit/genai)
- Hard limits stated by Google: inference only when the app is the top foreground app (background/foreground-service use returns `BACKGROUND_USE_BLOCKED`); per-app short-term quota (`BUSY`) and a longer battery quota (`PER_APP_BATTERY_USE_QUOTA_EXCEEDED`), exact values not published; outputs differ between Nano versions. [ML Kit GenAI overview](https://developers.google.com/ml-kit/genai)
- Devices: Prompt API / agents need Gemini Nano 2/3/4 depending on device. Nano 4 = Pixel 10/11, Galaxy S25/S26, Z-series, Tab S12 and flagships from Honor, iQOO, Lenovo, Motorola, OnePlus, OPPO, POCO, realme, Sharp, Sony, vivo, Xiaomi. Nano 2 = POCO/realme/Redmi/vivo/Xiaomi models (e.g. Xiaomi 15). Nano 3 = Pixel 9, some OPPO Reno 14-16 Pro, realme GT 7T, Googlebooks. Summarization/proofreading/rewriting/image description run on a broader list (Pixel 9-11, Galaxy S25-S26, many other brands). [ML Kit GenAI overview](https://developers.google.com/ml-kit/genai)
- So the list is flagship-only: no mid-range/low-end Redmi/Samsung A-series/Tecno/Infinix are named. (Inference; the doc does not list every model, and says support "will expand".) Google publishes no "% of Android devices with Gemini Nano" figure that I could find.
- Summarization: English, Japanese, Korean only; ~4,000 input tokens (~3,000 English words); 1-3 bullets; API 26+; not supported on unlocked bootloaders; AICore app required; beta (`1.0.0-beta1`), "no SLA or deprecation policy". [Summarization docs](https://developers.google.com/ml-kit/genai/summarization/android.md.txt)
- Proofreading: English, Japanese, French, German, Italian, Spanish, Korean; input < 256 tokens (short chat messages only). [Proofreading docs](https://developers.google.com/ml-kit/genai/proofreading/android.md.txt)
- Speech recognition (GenAI): "Basic" mode = traditional on-device recogniser, API 31+, 15 locales (only en-US not beta). "Advanced" mode = Gemini Nano-based, only Pixel 10/11 and devices on specific Snapdragon/Dimensity/Exynos 2600 chipsets, 21 locales (nine beta incl. hi-IN, ar-SA, id-ID, tr-TR, vi-VN); alpha status; may need a network connection once to download models. [Speech recognition docs](https://developers.google.com/ml-kit/genai/speech-recognition/android.md.txt)
- Prompt API is alpha/beta; "performs best on Pixel 10"; nano-v3 shares architecture with Gemma 3n so you can prototype off-device. [Android Dev Blog Oct 2025](https://android-developers.googleblog.com/2025/10/ml-kit-genai-prompt-api-alpha-release.html). Docs page itself says beta, no SLA. [Prompt API doc](https://developers.google.com/ml-kit/genai/prompt/android.md.txt)
- Google I/O 2026 recap (May 2026): Nano 4 reachable via AICore developer preview; Prompt API gaining Structured Output and Prefix Caching; orchestration modes PREFER_ON_DEVICE / PREFER_CLOUD / ONLY_ON_DEVICE / ONLY_CLOUD; LiteRT-LM for bringing your own fine-tuned small model. [Android Dev Blog May 2026](https://android-developers.googleblog.com/2026/05/android-ai-intelligence-system.html)
- Firebase AI Logic hybrid inference (on-device first, cloud fallback): experimental; BoM 34.10.0+; on-device capped at 4,000 tokens, single-turn text / text + one bitmap / structured output only (no multi-turn, no tools on-device); only English and Korean validated; foreground only; model download must be triggered by your code. Page does not state Spark/Blaze terms for the cloud fallback (Gemini API on the cloud path has a billing requirement on one tier). [Firebase hybrid docs](https://firebase.google.com/docs/ai-logic/hybrid/android/get-started)
- AppFunctions (Android 16+): apps expose functions (`@AppFunctionDeclaration`) to agents like Gemini, "mobile equivalent of MCP tools"; experimental; to have Gemini call them you must apply to the "Connected Apps Platform developer preview"; other apps cannot discover them (privileged `EXECUTE_APP_FUNCTIONS` only for system assistants). [AppFunctions docs](https://developer.android.com/ai/appfunctions)

**Bring-your-own small LLM (Gemma etc.) - works on non-Nano phones**
- LiteRT-LM: "production-ready orchestration layer" for LLMs; Kotlin API stable for Android; CPU/GPU/NPU; models: Gemma 4 E2B (2,583 MB download) and E4B (3,654 MB), Gemma 3n E2B (2,965 MB) / E4B (4,235 MB), Gemma3-1B, FunctionGemma, phi-4-mini, Qwen2.5/3; EmbeddingGemma 2 (165-485 MB). [LiteRT-LM overview](https://developers.google.com/edge/litert-lm/overview)
- Speed (official table): Gemma 4 E2B on Galaxy S26 Ultra ~47 tok/s decode (CPU), 52 (GPU), time-to-first-token 1.8 s CPU / 0.3 s GPU; Gemma-3n-E2B on Galaxy S24 Ultra 16 tok/s decode. Those are flagship phones; no low-end numbers published. Peak CPU memory for Gemma 4 E2B on S26 Ultra 1,733 MB (CPU). [LiteRT-LM overview](https://developers.google.com/edge/litert-lm/overview)
- Official minimum RAM is not stated. Third-party blogs claim 4-6 GB RAM; one reports Gemma 4 E2B on a 4 GB Galaxy S22 CPU-only. Treat as unverified. (Search result snippets, e.g. [DEV post](https://dev.to/rahul_patwa_f99f19cd1519b/gemma-4-on-android-complete-developer-guide-to-on-device-ai-f5b))
- Practical consequence: a 2.5-4 GB model download is a big ask on metered/low-end phones; the app must ship the model via download or Play delivery, and licence (Gemma terms) applies. (Inference.)
- I could not confirm the fate of "MediaPipe LLM Inference" - its docs page redirected and the LiteRT-LM page does not mention MediaPipe. Assume LiteRT-LM is the current path (inference).

**Classic ML Kit (all run on-device; free)**
- On-device APIs: text recognition (Latin, Chinese, Devanagari, Japanese, Korean), translation (50+ languages, same models as Google Translate offline), barcode scanning, face detection, pose detection, smart reply, language ID, selfie segmentation. [ML Kit guides](https://developers.google.com/ml-kit/guides), [Text recognition v2](https://developers.google.com/ml-kit/vision/text-recognition/v2), [Translation](https://developers.google.com/ml-kit/language/translation)
- Document Scanner API: capture, auto-crop, orientation, filters, stain/finger removal ("Full" mode); UI and models delivered by Google Play services (small APK); no camera permission needed in your app; fully on-device; page-count limit and gallery import options. [Doc scanner](https://developers.google.com/ml-kit/vision/doc-scanner)
- Not verified from the fetched pages: entity extraction on-device status, min Android version for doc scanner.

**Android system speech**
- `createOnDeviceSpeechRecognizer` added in API 31; on-device language-support status API (`RecognitionSupport`) from API 33; download via `triggerModelDownload`; Android 14 added in-stream language switching. No official per-version offline language list - check `checkRecognitionSupport` at runtime. Some OEM ROMs strip the system ASR so `isOnDeviceRecognitionAvailable` must be checked. (Search summary of [SpeechRecognizer reference](https://developer.android.com/reference/android/speech/SpeechRecognizer) and a [blog](https://xckevin.github.io/en/blog/android-on-device-speech-recognition/); blog claims about Android 16 unverified.)

**Surfaces**
- Glance (widgets in Compose): "in active development"; not interoperable with normal Compose UI. [Glance docs](https://developer.android.com/develop/ui/compose/glance)
- Quick Settings tiles: `TileService`; label max 18 chars; recommends max 2 tiles/app; tiles should be for frequent interactive actions; `requestAddTileService()` (Android 13+) prompts user to add; active mode lets you update exactly once per listening window. [QS tiles docs](https://developer.android.com/develop/ui/views/quicksettings-tiles)
- Android 16: progress-centric notifications (`Notification.ProgressStyle`) aimed at rideshare/delivery/navigation journeys, also shown on lock screen; Photo Picker back to API 19 plus embedded picker and cloud search APIs; Health Connect adds `ACTIVITY_INTENSITY` and FHIR medical records; companion-device presence callbacks (BLE in range); `JobScheduler` pending-reason introspection. [Android 16 features](https://developer.android.com/about/versions/16/features)
- Android Auto / Automotive via Car App Library: officially supported categories listed on the page are navigation, POI, IoT, weather; must pass driver-distraction review before listing. I could not verify newer 2025-26 categories (search budget ran out). [Car apps guide](https://developer.android.com/training/cars/apps)
- Wear OS: the developer page I tried 404'd; nothing verified here. Evidence of demand: AntennaPod "Wear OS app" 43 thumbs-up (see 1B).
- Accessibility: Play limits AccessibilityService/`isAccessibilityTool` to apps whose main purpose is helping people with disabilities; others need in-app prominent disclosure + consent + Play Console declaration; no autonomous plan-and-act automation (deterministic rule-based allowed). Relevant to FeedBlock-style apps. [Play Console help](https://support.google.com/googleplay/android-developer/answer/10964491)
- Credential Manager: unified passkeys / passwords / Sign in with Google / digital credentials; passkeys need a "relying party server" - so true passkey sign-in is not serverless; for serverless use Google sign-in + Firebase Auth. [Credential Manager docs](https://developer.android.com/identity/sign-in/credential-manager)
- Notifications: Android 13+ runtime `POST_NOTIFICATIONS`; notification updates are rate-limited; direct reply and Smart Reply (on-watch ML) supported. [Notification docs](https://developer.android.com/training/notify-user/build-notification)

**Health Connect**
- Built into framework from Android 14; on 13 and lower the user installs the Health Connect app; SDK supports API 26+, the Health Connect app API 28+; background read needs a separate permission and a feature check; default read window = 30 days before permission granted unless history permission; Play Console data-type declaration required and a privacy-policy rationale activity. Data types include steps, sleep, heart rate, exercise routes, skin temperature, mindfulness, FHIR medical records. [Health Connect get started](https://developer.android.com/health-and-fitness/health-connect/get-started), [overview](https://developer.android.com/health-and-fitness/health-connect)

**Share of Android devices that can use each feature (Android version mix)**
- Oct 2026 snapshot (Android Studio distribution data via press): Android 16 25.4%, 14 15.3%, 15 14.7%, 13 11.8%, 11 10.5%, 12 9.6%, Android 17 ~1%; ~43.6% still on Android 13 or older (so Health Connect needs separate install, AppFunctions unavailable (needs 16+), QS add-prompt unavailable below 13). [Android Authority Oct 2026](https://androidauthority.com/android-distribution-numbers-october-2026-3729798), [Beebom](https://gadgets.beebom.com/news/google-android-17-adoption-figures-october-2026); Dec 2025 snapshot had Android 16 at 7.5% ([9to5Google](https://9to5google.com/2026/01/30/android-16-is-on-7-5-of-devices-in-latest-distribution-numbers-update/)). Note this is Google's Play-store-device distribution, not global incl. China.

### 1B. Unmet needs hinted by FOSS Android issue trackers (open issues, most +1 reactions; counted Nov 2026)

| App | Request (thumbs-up / comments) | Link | Hint |
|---|---|---|---|
| Fossify Calendar | CalDAV Task support (161 / 59) | [#36](https://github.com/FossifyOrg/Calendar/issues/36) | Tasks inside calendar is the biggest gap in FOSS calendars |
| Etar Calendar | Show tasks in calendar (37 / 18); export/import all events (20 / 31); per-instance delete of recurring events (17); configurable reminders (16); month widget (15) | [#83](https://github.com/Etar-Group/Etar-Calendar/issues/83), [#553](https://github.com/Etar-Group/Etar-Calendar/issues/553), [#97](https://github.com/Etar-Group/Etar-Calendar/issues/97) | Calendar + tasks + reminders + widgets |
| Fossify Phone | Call recording (76 / 55); visual voicemail (31); missed-call notification (16) | [#17](https://github.com/FossifyOrg/Phone/issues/17), [#48](https://github.com/FossifyOrg/Phone/issues/48) | Call recording is blocked by platform/Play policy (Play restrictions on call recording apps - from general knowledge, not verified here) |
| Fossify Messages | Spam folder (36 / 54); see "sent time" of received SMS (27); automatic backup (13 / 24) | [#59](https://github.com/FossifyOrg/Messages/issues/59), [#56](https://github.com/FossifyOrg/Messages/issues/56), [#1](https://github.com/FossifyOrg/Messages/issues/1) | On-device spam classification + SMS backup |
| Fossify Keyboard | Autocorrect / suggestion strip (53 / 32); Gboard-style emoji search (43); swipe typing (23) | [#58](https://github.com/FossifyOrg/Keyboard/issues/58), [#23](https://github.com/FossifyOrg/Keyboard/issues/23), [#94](https://github.com/FossifyOrg/Keyboard/issues/94) | Private keyboards lack prediction; small on-device models could fill it |
| Fossify Voice Recorder | Offline privacy-respecting speech-to-text (13 / 10); Quick Settings tile (10) | [#34](https://github.com/FossifyOrg/Voice-Recorder/issues/34), [#20](https://github.com/FossifyOrg/Voice-Recorder/issues/20) | Direct match with ML Kit speech / Gemma audio |
| Fossify Gallery | Tags (22); Motion photo (19); offline LLM search of media (11 / 16) | [#26](https://github.com/FossifyOrg/Gallery/issues/26), [#19](https://github.com/FossifyOrg/Gallery/issues/19) | Semantic gallery search via on-device embeddings |
| Fossify Notes | Replace tabs with list/grid (11 / 28); tick checkboxes from widget (8); reminders (5 / 11) | [#27](https://github.com/FossifyOrg/Notes/issues/27), [#63](https://github.com/FossifyOrg/Notes/issues/63) | Widgets + reminders |
| Markor | todo.txt reminders / due-date notifications (15); editing widget (4) | [#716](https://github.com/gsantner/markor/issues/716), [#156](https://github.com/gsantner/markor/issues/156) | Reminders on plain-text tasks |
| Aegis (beemdevelopment) | Archive (13); home-screen widgets (11); paper backup via QR (12); passkey support (10); encrypted backup without app password (9) | [#624](https://github.com/beemdevelopment/Aegis/issues/624), [#1193](https://github.com/beemdevelopment/Aegis/issues/1193), [#1137](https://github.com/beemdevelopment/Aegis/issues/1137), [#1281](https://github.com/beemdevelopment/Aegis/issues/1281) | Small counts; widgets and passkeys are the new-tech hints |
| Catima (CatimaLoyalty/Android) | Automatic vault export to cloud (13); barcode-showing widget (9); multi-device sync (9, plus #20 6); loyalty-company database (0 up, 41 comments) | [#1464](https://github.com/CatimaLoyalty/Android/issues/1464), [#737](https://github.com/CatimaLoyalty/Android/issues/737), [#791](https://github.com/CatimaLoyalty/Android/issues/791), [#89](https://github.com/CatimaLoyalty/Android/issues/89) | Sync/backup without a server = Firebase or user's cloud folder |
| Breezy Weather | Backup/restore config (18); pick location per widget (11); air-pollution widget (7); extra hourly data in widget (7) | [#231](https://github.com/breezy-weather/breezy-weather/issues/231), [#391](https://github.com/breezy-weather/breezy-weather/issues/391), [#523](https://github.com/breezy-weather/breezy-weather/issues/523) | Widgets are the main surface |
| Organic Maps | Public-transport routing (83 / 82); track-follow navigation (81 / 80); speed-limit sign incl. Android Auto (70); bookmark sync / online backup (64 / 117); night-mode sync incl. Android Auto (51); traffic data (44) | [#5331](https://github.com/organicmaps/organicmaps/issues/5331), [#1360](https://github.com/organicmaps/organicmaps/issues/1360), [#622](https://github.com/organicmaps/organicmaps/issues/622) | Sync/backup (117 comments) = classic Firebase-sized need; transit routing is too heavy for solo |
| OsmAnd | Traffic-jam avoidance (85 / 102); indoor maps (60); import contact addresses (47) | [#6878](https://github.com/osmandapp/OsmAnd/issues/6878) | Maps = too heavy |
| NewPipe | Blacklist videos/channels/keywords (68 / 57); sort videos by views/date (62); bulk download (60); sync with FreeTube (48); Material 3 design (60) | [#1815](https://github.com/TeamNewPipe/NewPipe/issues/1815), [#5482](https://github.com/TeamNewPipe/NewPipe/issues/5482), [#3249](https://github.com/TeamNewPipe/NewPipe/issues/3249) | Keyword/channel filtering is a FeedBlock-adjacent need |
| AntennaPod | Multiple/user-definable queues (112 / 87); keep newest N episodes per podcast (48); Wear OS app (43); custom chapter marks/timed annotations (40); loudness normalisation (33) | [#2648](https://github.com/AntennaPod/AntennaPod/issues/2648), [#4264](https://github.com/AntennaPod/AntennaPod/issues/4264), [#1946](https://github.com/AntennaPod/AntennaPod/issues/1946) | Wear OS gap; annotations |
| Mihon (manga) | Cross-device syncing (56 / 9); F-Droid availability (33 / 63) | [#1432](https://github.com/mihonapp/mihon/issues/1432) | Cross-device sync is requested by FOSS users but FOSS avoids servers |
| Joplin | F-Droid availability (129 / 250); hierarchical tags (121); copy-code button (49) | [#15](https://github.com/laurent22/joplin/issues/15), [#375](https://github.com/laurent22/joplin/issues/375) | Mostly desktop-heavy |

Caveat: "+1" counts are small in absolute terms (most < 100); these are signals of gaps in FOSS apps, not mass-market proof. Etar #83 and Fossify Calendar #36 (tasks) are the standouts at 37 and 161. Searches for Gadgetbridge and Kvaesitso returned nothing usable (API error / repo moved).

Cross-cutting patterns from 1B: (1) widgets/QS tiles requested repeatedly (Aegis, Catima, Breezy, Notes, Markor, Voice Recorder tile, Etar); (2) backup/sync without a server (Catima, Organic Maps, Mihon, Fossify Messages); (3) offline AI features requested by FOSS users (Voice Recorder STT, Gallery LLM search, Keyboard autocorrect); (4) tasks + reminders attached to calendar/notes (Etar, Fossify Calendar, Markor, Fossify Notes).

### 1C. Firebase Spark vs Blaze (as of Nov 2026)

- Firestore (Standard): Spark = 1 GiB stored, 10 GiB/month egress, 20K writes/day, 50K reads/day, 20K deletes/day; Blaze keeps the same free amount then bills per Google Cloud pricing. One free database per project; daily quota resets near midnight Pacific. [Firebase pricing](https://firebase.google.com/pricing), [Firestore quotas page](https://firebase.google.com/docs/firestore/pricing)
- Auth: 50K MAU free (50 for SAML/OIDC); phone (SMS) auth "Not applicable" on Spark - SMS OTP login needs Blaze and is billed per SMS. [Firebase pricing](https://firebase.google.com/pricing)
- FCM: no-cost on both plans, no limits listed. [Firebase pricing](https://firebase.google.com/pricing)
- Cloud Storage for Firebase: requires Blaze. Effective 3 Feb 2026 existing projects on Spark lost access to buckets (API calls fail 402/403); new `.firebasestorage.app` buckets: always-free 5 GB-months stored, 100 GB/month downloads, 5K upload ops, 50K download ops, only in us-central1/us-east1/us-west1; legacy `.appspot.com`: 5 GB, 1 GB/day download, 20K uploads/day, 50K downloads/day. [Storage FAQ](https://firebase.google.com/docs/storage/faqs-storage-changes-announced-sept-2024), [pricing](https://firebase.google.com/pricing)
- Realtime Database: Spark = 100 simultaneous connections, 1 GB stored, 10 GB/month downloaded; Blaze 200K connections/db, then $5/GB stored, $1/GB downloaded. [Firebase pricing](https://firebase.google.com/pricing)
- Remote Config: 100K fetch requests/day free; Blaze overage $0.06 per 10K fetches (100,001 to 10M/day) effective 1 Sept 2026. Spark stays capped at 100K/day. [Firebase pricing](https://firebase.google.com/pricing)
- Cloud Functions: not available on Spark; Blaze free: 2M invocations/month, 400K GB-s, 200K CPU-s, then $0.40/million invocations. [Firebase pricing](https://firebase.google.com/pricing)
- Hosting: Spark 10 GB storage, 360 MB/day transfer. No-cost quotas are per project, not per app. [Firebase pricing](https://firebase.google.com/pricing)
- Firestore offline persistence on Android: on by default; 100 MB default cache threshold (min 1 MB, can be unlimited); offline writes sync on reconnect, last-write-wins per document; offline queries only run on cached docs; automatic cache indexing disabled by default. This is the practical "local-first" layer; no CRDT is provided (conflict = last write wins). [Firestore offline docs](https://firebase.google.com/docs/firestore/manage-data/enable-offline)
- Firestore Blaze unit prices were NOT retrievable from the fetched pages (Google Cloud pricing page truncated). From memory (unverified, labelled): us-central1 ~$0.03/100K reads, $0.09/100K writes, $0.01/100K deletes, $0.18/GiB-month (nam5 roughly double). Round 2 should verify at https://cloud.google.com/firestore/pricing.
- Implication for Tier B: Spark effectively means Firestore + Auth (Google/anonymous/email) + FCM + Remote Config + RTDB; do not plan on Storage (Blaze) or phone-OTP auth or Functions. Blaze is a card on file, with free tier retained; so "free at launch" is still possible only if the design avoids Storage.

---

## 2. Candidate app ideas (capability -> opportunity)

Scores: P = pain, R = reach, W = willingness to pay, B = build speed, F = fit with builder (each 1-5; initial, subjective).

1. **Offline voice notes with transcript + summary (working title: "TalkNote Offline")** - Tier A.
   - Solution: record, transcribe on-device, optional summary/action items, search over transcripts, QS tile + widget to start recording.
   - Why existing fail: FOSS Voice Recorder has the request open (STT 13 thumbs-up, tile 10) [#34](https://github.com/FossifyOrg/Voice-Recorder/issues/34), [#20](https://github.com/FossifyOrg/Voice-Recorder/issues/20); cloud transcribers need uploads/subscriptions (general knowledge; competitors not store-verified in this note).
   - APIs: ML Kit GenAI Speech Recognition (Basic API 31+, 15 locales; Advanced only newest devices, 21 locales incl. hi-IN beta), platform on-device `SpeechRecognizer`, LiteRT-LM Gemma with audio for wider devices; summarization only EN/JA/KO on Nano, so use Gemma/LiteRT-LM for other languages. TileService, Glance.
   - Regions: India (Hinglish gap - Android testing of Hindi-English code-switching exists: [HackerNoon](https://hackernoon.com/testing-androids-on-device-speech-recognition-with-hindi-english-code-switching), not read in full), Africa/LatAm where data is expensive. Localisation pipeline is an edge.
   - Scores: P3 R4 W3 B3 F4.

2. **Meaning-based private gallery / screenshot search (working title: "FindShot")** - Tier A.
   - Solution: index screenshots/photos on-device using Embeddings API + AppSearch (and image description / OCR text), search by natural language; optionally find and clean old screenshots.
   - Evidence: Fossify Gallery #19 "integrate offline LLM for searching media" (11 / 16) [link](https://github.com/FossifyOrg/Gallery/issues/19); Android 16 photo picker gets cloud search APIs (Google is moving this into the system, which compresses the window) [Android 16](https://developer.android.com/about/versions/16/features).
   - APIs: ML Kit GenAI Embedding + Image description (Nano devices only), ML Kit text recognition (all devices, 5 scripts), Photo Picker (API 19+ back-compat) to avoid broad storage permission. Foreground-only limit for GenAI means indexing must run with app open or use non-GenAI embedding model (EmbeddingGemma via LiteRT-LM 165-485 MB).
   - Scores: P3 R4 W3 B2 F3.

3. **Calendar-with-tasks, local-first (working title: "DayTasks")** - Tier A (or Tier B for sync).
   - Evidence: top FOSS calendar asks are tasks: Fossify Calendar 161 thumbs-up, Etar 37 [#36](https://github.com/FossifyOrg/Calendar/issues/36), [#83](https://github.com/Etar-Group/Etar-Calendar/issues/83); also reminders config 16, export/import 20.
   - Edge: natural-language quick-add via Prompt API (Nano devices) with plain parser fallback; AppFunctions "createTask/createCalendarEvent" for Gemini (Android 16+, preview) [docs](https://developer.android.com/ai/appfunctions); Glance month/agenda widget (Etar #162, 15).
   - Competition is heavy (Google Calendar/Tasks, Samsung, TickTick) so the angle is private + FOSS-like + students (exam countdown) not generic.
   - Scores: P3 R5 W3 B3 F4.

4. **Offline document scanner + OCR + translate (working title: "ScanLite")** - Tier A.
   - Solution: scan to PDF, selectable text in Devanagari/Latin/CJK, offline translation (50+ languages), no ads on the scan path.
   - APIs: ML Kit Document Scanner (no camera permission, models via Play services), Text recognition v2, Translation. Works on any Play-services device (low-end OK; doc says "wide range of devices").
   - Competitors not store-verified here; the category is crowded (CamScanner-type apps) - angle is no watermark/no account + student exam-form/ID workflows.
   - Scores: P3 R5 W3 B4 F5.

5. **Widget-first micro-utilities (barcode/loyalty widget, 2FA widget, checklist widget)** - Tier A.
   - Evidence: widget requests across trackers - Catima barcode widget #737 (9), Aegis widgets #1193 (11), Fossify Notes tick-from-widget #63 (8), Breezy per-widget location #391 (11), Etar month widget (15). Glance is the Compose path but "in active development" and not interoperable with normal Compose. [Glance](https://developer.android.com/develop/ui/compose/glance)
   - Scores: P2 R3 W2 B5 F4. (Likely more as a feature set than a standalone paid app.)

6. **Local spam-SMS / promo classifier (working title: "SMS Sorter")** - Tier A.
   - Evidence: Fossify Messages spam folder 36 / 54 [#59](https://github.com/FossifyOrg/Messages/issues/59); India has heavy promo/OTP/spam SMS (general knowledge; not sourced here).
   - Risk: Play restricts SMS permissions to default SMS handler apps (general policy knowledge; verify in Round 2). Alternative surface: NotificationListener-based digest (also needs policy review).
   - Scores: P3 R4 W2 B3 F3.

7. **Private smart-reply / rewrite keyboard or share-sheet tool** - Tier A.
   - Evidence: keyboard autocorrect 53 thumbs-up, emoji search 43 in Fossify Keyboard [#58](https://github.com/FossifyOrg/Keyboard/issues/58), [#23](https://github.com/FossifyOrg/Keyboard/issues/23). ML Kit Rewriting/Proofreading offers tone change but proofreading input < 256 tokens and 7 languages; foreground only; flagship devices only. A share-sheet "Rewrite / fix grammar / summarise" target avoids keyboard-trust problems.
   - Scores: P2 R3 W3 B3 F3.

8. **Health Connect companion dashboards (sleep/steps/weight trends, exam-period wellbeing)** - Tier A.
   - Facts: built-in Android 14+, installable on 9-13; Play data-type declaration needed; 30-day default read window. [get started](https://developer.android.com/health-and-fitness/health-connect/get-started). Crowded (Google Fit/Fitbit/Samsung). Unmet demand not found in trackers.
   - Scores: P2 R3 W3 B3 F3.

9. **Local-first shared lists / group tracker (Tier B)** - e.g. shared grocery/expense/study-group checklists.
   - Firestore offline cache on by default; Spark 50K reads and 20K writes per day total per project; with Google sign-in + anonymous auth no Blaze. Rough capacity estimate (my arithmetic, labelled): if an active user triggers ~100 reads + 20 writes/day, 20K writes/day caps at ~1,000 DAU and 50K reads at ~500 DAU; use snapshot listeners sparingly and cache to stretch. Blaze unit prices not verified (see 1C).
   - Evidence of demand for sync: Catima #791 (9), #1464 (13), Organic Maps bookmark sync (64 / 117 comments), Mihon cross-device sync 56.
   - Scores: P3 R3 W3 B3 F4.

10. **Offline private AI assistant on Gemma (LiteRT-LM) for specific niche (study Q&A, local-language writing helper)** - Tier A.
   - Facts: Gemma 4 E2B 2.6 GB download, ~47-52 tok/s on S26 Ultra (flagship); no low-end data; Google AI Edge Gallery exists; F-Droid forum thread suggests Google AI Edge Gallery and OlliteRT are not on F-Droid and users look for private AI apps there. [LiteRT-LM](https://developers.google.com/edge/litert-lm/overview), [F-Droid forum thread](https://forum.f-droid.org/t/searching-for-an-open-source-ai-app-on-f-droid-without-an-api-key-with-internet-access/34387)
   - Risk: big download, low-end RAM, generic chat already available from Google; niche value must come from a domain (e.g. exam question generator from a user's own PDFs in Hindi/Bengali) - quality of small models in 78 languages is an open question.
   - Scores: P2 R3 W3 B2 F3.

11. **Wear OS companion for a podcast/timer/focus app** - Tier A. AntennaPod "Wear OS app" 43 thumbs-up [#4264](https://github.com/AntennaPod/AntennaPod/issues/4264). Wear market size not researched. Scores: P2 R2 W2 B2 F2.

---

## 3. Surprising leads (for Round 2)

- **Foreground-only Gemini Nano**: all ML Kit GenAI inference is blocked in background (`BACKGROUND_USE_BLOCKED`) - means ideas that need "always-on notification summarising" cannot use Nano; they need bring-your-own model, or user-initiated flows. [ML Kit GenAI](https://developers.google.com/ml-kit/genai)
- **Language gap in GenAI APIs**: Summarization EN/JA/KO only; Proofreading 7 languages; hybrid only EN/KO validated; advanced speech 21 locales. Everything outside is a gap - a 78-language localisation pipeline plus Gemma/LiteRT-LM could be a niche edge in Hindi, Bengali, Swahili, Hausa, Yoruba, Amharic, Arabic, Indonesian apps (needs model-quality check; not researched).
- **AppFunctions** (Android 16+, only 25.4% of devices in Oct 2026, preview, Gemini only via application to Connected Apps program): early-mover discoverability channel for simple utility apps (tasks, notes, timers). [AppFunctions](https://developer.android.com/ai/appfunctions)
- **Firebase Storage now Blaze-only (3 Feb 2026) and phone-OTP auth Blaze-only**: for India-style Tier B apps the usual "phone login" pattern is out on Spark - use Google sign-in/anonymous; any photo/file sharing needs Blaze. [Storage FAQ](https://firebase.google.com/docs/storage/faqs-storage-changes-announced-sept-2024)
- **Remote Config pricing change effective 1 Sep 2026** (Blaze: $0.06 per 10K fetches above 100K/day) - cheap but matters if used as a kill-switch/ads-config at scale. [pricing](https://firebase.google.com/pricing)
- **F-Droid tightening**: May 2026 cleanup archived apps with target SDK < 24 not installable on Android 15+, and Oct 2026 newsletter says inclusion rules are being tightened with many apps waiting - FOSS catalogue is shrinking at the old end, leaving maintenance gaps (calendar, SMS, voice recorder forks like Fossify already fill part). [F-Droid TWIF May 2026](https://f-droid.org/en/2026/05/22/twif.html), [Oct 2026](https://f-droid.org/is/2026/10/16/twif.html)
- **Gemini Nano on mid-range**: Nano 2 list includes Redmi/POCO/vivo/realme/Xiaomi models, which matters for India; exact models not enumerated in the page I read; worth fetching the device-support page. [ML Kit GenAI](https://developers.google.com/ml-kit/genai)
- **Photo Picker search** coming in Android 16 (cloud search APIs) - reduces room for third-party gallery-search apps that rely on permission-less access. [Android 16](https://developer.android.com/about/versions/16/features)
- **Fossify Phone call recording (76 thumbs-up)** - biggest FOSS ask outside calendars but blocked by platform/policy; unverified policy angle worth a Round 2 check.

---

## 4. Stats collected

| Stat | Value | Source | Year |
|---|---|---|---|
| Firestore free quota (Spark) | 20K writes/day, 50K reads/day, 20K deletes/day, 1 GiB, 10 GiB/month egress | [Firebase pricing](https://firebase.google.com/pricing) | 2026 |
| Auth free MAU on Spark | 50K (phone auth not applicable) | [Firebase pricing](https://firebase.google.com/pricing) | 2026 |
| FCM cost | No-cost, no limits listed | [Firebase pricing](https://firebase.google.com/pricing) | 2026 |
| Cloud Storage | Blaze required since 3 Feb 2026; new buckets 5 GB-months, 100 GB/month download free (US regions) | [Storage FAQ](https://firebase.google.com/docs/storage/faqs-storage-changes-announced-sept-2024) | 2026 |
| RTDB Spark | 100 simultaneous connections, 1 GB, 10 GB/month | [Firebase pricing](https://firebase.google.com/pricing) | 2026 |
| Remote Config | 100K fetch/day free; $0.06/10K above on Blaze from 1 Sep 2026 | [Firebase pricing](https://firebase.google.com/pricing) | 2026 |
| Cloud Functions | Not on Spark; Blaze 2M invocations/month free | [Firebase pricing](https://firebase.google.com/pricing) | 2026 |
| Firestore offline cache default | 100 MB | [Firestore offline](https://firebase.google.com/docs/firestore/manage-data/enable-offline) | 2026 |
| Android version share Oct 2026 | A16 25.4%, A14 15.3%, A15 14.7%, A13 11.8%, A11 10.5%, A12 9.6%, A17 ~1%; 43.6% on <=13 | [Android Authority](https://androidauthority.com/android-distribution-numbers-october-2026-3729798) (via search summary, page not opened) | 2026 |
| Android 16 share Dec 2025 | 7.5% | [9to5Google](https://9to5google.com/2026/01/30/android-16-is-on-7-5-of-devices-in-latest-distribution-numbers-update/) | 2026 |
| Gemini Nano summarization limit | ~4,000 tokens; languages EN/JA/KO | [Docs](https://developers.google.com/ml-kit/genai/summarization/android.md.txt) | 2026 |
| Proofreading limit | < 256 tokens; 7 languages | [Docs](https://developers.google.com/ml-kit/genai/proofreading/android.md.txt) | 2026 |
| Firebase hybrid on-device cap | 4,000 tokens; EN/KO validated | [Docs](https://firebase.google.com/docs/ai-logic/hybrid/android/get-started) | 2026 |
| Advanced speech recognition locales | 21 (9 beta); basic 15 | [Docs](https://developers.google.com/ml-kit/genai/speech-recognition/android.md.txt) | 2026 |
| Gemma 4 E2B model download | 2,583 MB; E4B 3,654 MB | [LiteRT-LM](https://developers.google.com/edge/litert-lm/overview) | 2026 |
| Gemma 4 E2B decode speed, S26 Ultra | 47 tok/s CPU, 52 tok/s GPU; TTFT 1.8 s / 0.3 s | [LiteRT-LM](https://developers.google.com/edge/litert-lm/overview) | 2026 |
| Gemma-3n-E2B decode, S24 Ultra | 16 tok/s | [LiteRT-LM](https://developers.google.com/edge/litert-lm/overview) | 2026 |
| ML Kit translation languages | "more than 50" | [Docs](https://developers.google.com/ml-kit/language/translation) | 2026 |
| ML Kit text recognition scripts | 5 (Latin, Chinese, Devanagari, Japanese, Korean) | [Docs](https://developers.google.com/ml-kit/vision/text-recognition/v2) | 2026 |
| Top FOSS issue: Fossify Calendar CalDAV tasks | 161 thumbs-up / 59 comments | [#36](https://github.com/FossifyOrg/Calendar/issues/36) | 2026 |
| Top FOSS issue: AntennaPod multiple queues | 112 / 87 | [#2648](https://github.com/AntennaPod/AntennaPod/issues/2648) | 2026 |
| Top FOSS issue: Organic Maps public transport | 83 / 82; bookmark sync 64 / 117 | [#5331](https://github.com/organicmaps/organicmaps/issues/5331), [#622](https://github.com/organicmaps/organicmaps/issues/622) | 2026 |
| Fossify Phone call recording | 76 / 55 | [#17](https://github.com/FossifyOrg/Phone/issues/17) | 2026 |
| NewPipe blacklist/keyword filter | 68 / 57 | [#1815](https://github.com/TeamNewPipe/NewPipe/issues/1815) | 2026 |
| Fossify Keyboard autocorrect | 53 / 32 | [#58](https://github.com/FossifyOrg/Keyboard/issues/58) | 2026 |
| Mihon cross-device sync | 56 / 9 | [#1432](https://github.com/mihonapp/mihon/issues/1432) | 2026 |
| Fossify Voice Recorder offline STT | 13 / 10 | [#34](https://github.com/FossifyOrg/Voice-Recorder/issues/34) | 2026 |
| Fossify Gallery offline LLM search | 11 / 16 | [#19](https://github.com/FossifyOrg/Gallery/issues/19) | 2026 |
| Share of devices with Gemini Nano | unknown - not published in sources found | - | - |

---

## 5. Sources searched and gaps

**Fetched and used:** developers.google.com/ml-kit (genai overview, summarization, proofreading, speech recognition, prompt API doc, doc scanner, translation, text recognition, guides); developer.android.com (Android 16 features, AppFunctions, Gemini Nano overview, Health Connect overview + get-started, Glance, QS tiles, notifications, Credential Manager, Car apps); developers.google.com/edge/litert-lm; firebase.google.com (pricing, Firestore pricing/quotas page, Storage FAQ, Firestore offline, AI Logic hybrid); support.google.com Play AccessibilityService policy; Android Developers Blog (Oct 2025 Prompt API alpha; May 2026 I/O recap); GitHub search API for issues in ~20 repos; F-Droid forum and TWIF newsletters (via search).

**Gaps / not done:**
- No official figure for the share of Android devices with Gemini Nano/AICore; device list pages gave brand-level lists only, not per-model, and Galaxy S25 placement (Nano 2 vs 3) is inconsistent between cached versions of the docs (search summary). The list is flagship-heavy; low-end phones not supported.
- Minimum RAM for Gemma/LiteRT-LM not stated officially; third-party claims (4-6 GB) unverified. MediaPipe LLM Inference status not confirmed (doc page redirected; LiteRT-LM page silent).
- Firestore Blaze unit prices not retrieved from official pages (figures in 1C/idea 9 are from memory, flagged unverified).
- Android Auto: only the base category list verified (navigation, POI, IoT, weather); 2025-26 expansions (e.g. video/games/communication) not checked. Wear OS page 404'd; Wear market and tile/complication limits not researched.
- Not researched: WorkManager limits, CRDT libraries (Automerge/Yjs/Loro on Android), Photo Picker doc details beyond the Android 16 page, notification-listener Play policy, share-sheet/Direct Share, lock-screen/AOD surfaces, Android 16 live updates API beyond the feature summary. Credential Manager passkeys need a relying-party server so they are not a serverless feature (docs terminology).
- Reddit (r/androiddev, r/fossdroid) and Play Store competitor pages were not accessed; competitor claims (install counts, ratings, pricing) are therefore not verified - do not quote them. Web search budget exhausted partway through.
- GitHub numbers are open issues only, thumbs-up reactions only, for a hand-picked list of repos; Gadgetbridge and Kvaesitso queries failed; Fossify File Manager, Contacts, Clock not queried.
