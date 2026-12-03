# A24 (alternate L24): Offline read-aloud for PDFs / articles / notes / page photos

Round 2b deep dive. Researched 2026-11-18, 05:43-06:15 IST. Web search was not used. Sources were fetched directly: AppGoblin, iTunes search and review RSS, Google suggest, HN Algolia, Stack Exchange, Lemmy, developer.android.com, Play Console help, ML Kit docs, Hugging Face (Piper voices), Wikipedia, and vendor pricing pages. Google Play pages and reviews, Reddit, and YouTube were not reachable. "Snippet" means only a short extract was read.

---

## 1. Verdict snapshot

**Pivot, and narrow it to an Indian-language "notes → audio" study listener, then re-score down from 24.5 to 22.0. Do not drop it.**
- The pain is real, but it is about subscription and limit traps in premium reader apps. The core feature (offline system-TTS read-aloud of PDFs and web pages with highlighting and one-time pricing) already exists for free. @Voice Aloud Reader has 13.9M installs, was updated 2026-11-12, and sells a $20 permanent licence. Google's Reading mode (2M installs) and TalkBack's Select to Speak are also free. A generic "offline Speechify" therefore has a weak gap.
- The remaining gap is narrower. It means Hindi and Indic text done well (Devanagari OCR, Hinglish and number handling), study workflows (chapter queue, repeat or revise loops, MP3 export for commutes, notes and photos turned into playlists), and a modern, simple UI with no ads mid-listen. That makes it a niche, India-first play, which the brief allows. No hard blocker was found.

## 2. Demand evidence (≥3 kinds)

**A. Review complaints about incumbents (iOS feeds, US/GB; India feed came back empty).** Counts are regex keyword hits in the latest about 100 reviews (2 pages), not hand-classified complaints. "sub" = subscri/cancel/charg/trial/refund/expensive/price/pay/money/$; "voice" = any mention of voice/robot/bot; "limit" = limit/minute/hours/word.

| App (iOS id) | Window | Low (1-3★) / pulled | sub | voice | limit | Source |
|---|---|---|---|---|---|---|
| Speechify US (1209815023) | 2026-10-27..11-15 | 82/100 | 52 | 21 | 8 | [RSS](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1209815023/sortby=mostrecent/json) |
| Speechify GB | 2026-06-22..11-14 | 71/100 | 41 | 19 | 8 | [RSS](https://itunes.apple.com/gb/rss/customerreviews/page=1/id=1209815023/sortby=mostrecent/json) |
| Voice Dream (496177674) US | 2025-11-21..2026-11-15 | 66/100 | 37 | 30 | 10 | [RSS](https://itunes.apple.com/us/rss/customerreviews/page=1/id=496177674/sortby=mostrecent/json) |
| "Voice Aloud Reader - Audio PDF" (1446876360) US (iOS developer not checked; Hyperionics' @Voice is Android-only as far as I know) | 2025-09-27..2026-11-06 | 58/100 | 29 | 33 | 21 | [RSS](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1446876360/sortby=mostrecent/json) |
| ElevenReader (6479373050) US | 2026-09-29..11-15 | 47/100 | 17 | 19 | 15 | [RSS](https://itunes.apple.com/us/rss/customerreviews/page=1/id=6479373050/sortby=mostrecent/json) |
| NaturalReader (1487572960) US | 2026-07-09..11-14 | 39/100 | 19 | 15 | 13 | [RSS](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1487572960/sortby=mostrecent/json) |
| (Round 1) Speechify, 150-review pull | 2026-10-17..11-15 | 122/150 | 52 | – | – | [09] |

Representative quotes (all 2026):
- Speechify: "the free voices sound very robotic... Any of the voices that are actually listenable are part of a premium trial... harder as a student with no money" (2★, 11-12); "Good luck using [it] on a plane without the Internet" (1★, 11-07); "3 days free trial then it's £135 pounds for a year" (2★ GB, 09-21); a dyslexic user says scanning each page was tedious (3★ GB, 10-24); "I scanned an entire book in only for it to completely disappear" (2★, 11-12).
- NaturalReader: "App doesn't work offline. Like on an airplane…" (1★, 11-06); "a very small daily limit" (3★, 11-05); "give you 5 minutes... with the natural voice, then force you to either pay" (1★, 10-14); "30 minutes inputing the documents for my class... only play 30 seconds" (1★, 07-09).
- Voice Aloud Reader iOS: "i paid $10 for the monthly subscription... after like 3 days it said i hit my limit" (1★, 08-29); "wait 30 minutes or watch 2 ads" (1★, 07-24); "I THOUGHT I was buying a pay-once product... To get a better quality voice... SUBSCRIPTION" (1★, 06-29).
- Voice Dream: "I paid for lifetime access prior to the integration of AI and now the voice I paid for does not work anymore" (1★, 06-30); "The voice is robotic, the same one u can get for free with ur iPhone" (1★, 08-30).
- ElevenReader: "When down to your last 5-10 minutes of listening time, every ten seconds it will stop your audio... to purchase ultra" (1★, 11-05); "I pay $11 a month" (3★, 10-17).

**Caveat on the "robotic" theme.** The free and system voices that users call "robotic" are what this app would use. The complaints count against paywalls and limits, not in favour of system TTS. Low shares sit beside high average ratings (Speechify US 4.66★ on 529,087 ratings; [iTunes search](https://itunes.apple.com/search?term=naturalreader&country=us&entity=software&limit=5)). So the reviews show what bothers people, not that people are leaving.

**B. Search phrasing (Google suggest, gl=in, fetched 2026-11-18).**
- "pdf read aloud app" → "…free", "…for android", "…free download", "…reddit" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=pdf+read+aloud+app&hl=en&gl=in)).
- "speechify alternative" → "…free", "…free reddit", "…android", "…open source", "…cheaper" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=speechify+alternative&hl=en&gl=in)). This is direct evidence of the "left Speechify" audience.
- "text to speech app hindi" → "best…", "free… hindi app", "hindi text to speech app for android" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=text+to+speech+app+hindi&hl=en&gl=in)).
- "pdf to audio" → "pdf to audio converter hindi", "…tamil", "pdf to audiobook" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=pdf+to+audio&hl=en&gl=in)).
- "pdf ko audio me" → "…kaise sune", "…kaise convert kare"; "pdf padhne wala app" → "pdf ko padhne wala app" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=pdf+ko+audio+me&hl=en&gl=in)).
- "tamil text to speech" → "…app", "…google", "…ai free" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=tamil+text+to+speech&hl=en&gl=in)).
- "voice aloud reader" → "…mod premium", "…apk", "…for pc" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=voice+aloud+reader&hl=en&gl=in)). People search to get the incumbent's premium for free.
- **Negative result:** these returned no suggestions at all: "pdf read aloud app hindi", "notes padh ke sunane wala app", "pdf sunne wala app", "hindi pdf reader with voice", "pdf ko bolkar". The Hinglish phrasing the brief assumed is not a common query, and the real phrasing is "pdf ko audio me kaise sune".

**C. Install velocity of incumbents (AppGoblin estimates, crawled 2026-11-16/17).** Speechify Android adds +51K/week and +172K/4 weeks. @Voice adds +22K/week and +81K/4 weeks, "above average growth". ElevenReader adds +115K/4 weeks. Google Reading mode adds +23K/4 weeks. These numbers show a large, still-growing category on Android. Links are in the §3 table.

**D. Builder and forum requests (weak).** Nostr post "Someone please help me build this: Text-to-Speech reader app for Android" wants local processing and "no subscriptions, ads, or tracking", with 0 replies (2025) ([nostr](https://nostr.at/nevent1qqsqsvgdpjny4qlpe4c5c5tssg5vntjycd5yc4m5t5j7stgvdjmydlscr4q3n), from [10]). HN "Show HN: Yapit – PDF and webpage reader with TTS that doesn't suck" got 5 points; its maker says "Every TTS tool I tried broke on complex formatting... page numbers in the middle of sentences" (2026-04) ([HN](https://news.ycombinator.com/item?id=47660043)). "Ask HN: Free text-to-speech desktop software with OCR?" got 9 points and 1 comment (2023) ([HN](https://news.ycombinator.com/item?id=37015741)). "Show HN: Readwise Reader" got 326 points and 156 comments (2022), though that was not TTS-specific ([HN](https://news.ycombinator.com/item?id=34006202)). On SE, "Personal google play books, how to make them voice-readable?" has 18,626 views ([android.SE](https://android.stackexchange.com/questions/111935)) and "Ebook to AudioBook Converter" has 3,157 views ([softwarerecs](https://softwarerecs.stackexchange.com/questions/1559)), both old (2013-15). The Lemmy search found nothing relevant (the only on-topic post was "Best self-hosted FOSS text-to-speech?" with 16 points; [lemmy.zip](https://lemmy.zip/post/43981947)). **Forum signal is weak.**

**E. Pocket refugees.** The Pocket service ended on 2025-07-08 ([TechCrunch](https://techcrunch.com/2025/05/27/read-it-later-app-pocket-is-shutting-down-here-are-the-best-alternatives/), via [09]). On HN, "Pocket is shutting down – best alternatives" got 11 points ([HN](https://news.ycombinator.com/item?id=44132716)) and "Woomarks, transfer your Pocket links" got 44 points ([HN](https://news.ycombinator.com/item?id=45094936)). I found no evidence that Pocket users specifically want TTS. Pocket did have a "Listen" feature, but that is from my memory and is unverified. **Weak link: treat Pocket as a secondary acquisition angle only.**

## 3. Competitors verified

| App | Store link | Installs (AppGoblin est.) | Rating | Price model | Account? | Last update | Biggest weakness (evidence) |
|---|---|---|---|---|---|---|---|
| @Voice Aloud Reader (Hyperionics) | [AppGoblin](https://appgoblin.info/apps/com.hyperionics.avar) | 13.9M; +81K/4 wk; 279K MAU | 4.38★ (138K) | Free with ads (7 ad networks); Premium = separate paid licence app ([avarLic](https://appgoblin.info/apps/com.hyperionics.avarLic), 124K installs) or a **$20 permanent licence** from the developer ([hyperionics.com](https://www.hyperionics.com/atVoice/)); the Play price of the licence app was not read | No | 2026-11-12 | The site says it highlights sentence or word and does on-device text processing, so its features overlap almost fully. Weakness is unverified (Play reviews unreachable). The suggest results "voice aloud reader mod premium" show users dodging the paywall or ads. From memory, its UI is dated and complex, but that is unverified |
| Speechify | [AppGoblin](https://appgoblin.info/apps/com.cliffweitzman.speechify2) | 14.4M; +172K/4 wk; 532K MAU | 4.13★ (293K) | Free tier ("10 robotic sounding voices", up to 1.5x); Premium **$29/mo or $139/yr** ([pricing](https://speechify.com/pricing/)); trial-charge complaints | Yes (signup; "15 minutes just to create the account", iOS review) | 2026-10-27 | Paywall and trial traps, only robotic voices free, needs internet (§2A) |
| ElevenReader (ElevenLabs) | [AppGoblin](https://appgoblin.info/apps/io.elevenlabs.readerapp) | 3.7M; +115K/4 wk | 4.54★ (72K) | Free listening-hours cap; paid "Ultra"; "$11 a month" (review) | Yes (assumed, unverified) | 2026-11-09 | Cloud voices, listening limits, audio interrupted by upsells (§2A) |
| NaturalReader | Android package not found (tried com.naturalsoft.naturalreader, com.naturalreader.naturalreader); iOS 9,256 US ratings, 4.55 ([iTunes](https://itunes.apple.com/search?term=naturalreader&country=us&entity=software&limit=5)) | Android: unknown | – | Subscription with character limits ("even the Plus and Pro plans have character limits"); pricing page unreadable | Yes (family account mentioned) | – | Daily limits, does not work offline (§2A) |
| Google Reading mode | [AppGoblin](https://appgoblin.info/apps/com.google.android.accessibility.reader) | 2M; +23K/4 wk; 168K MAU | **3.37★** (6.2K) | Free, no ads | No | 2026-09-21 | Built for low vision, blindness and dyslexia, with contrast, text size and TTS ([description via AppGoblin](https://appgoblin.info/apps/com.google.android.accessibility.reader)). It works on what is on screen and is not a library, queue or PDF reader. The low rating suggests UX problems; the reasons are unverified |
| Android Accessibility Suite (TalkBack + Select to Speak) | [AppGoblin](https://appgoblin.info/apps/com.google.android.marvin.talkback) | 18.5B (preinstalled) | 4.21★ | Free | No | 2026-11-04 | Select to Speak's camera OCR read-aloud covers only Catalan, Danish, Dutch, English, Finnish, French, German, Hungarian, Italian, Latin, Norwegian, Polish, Portuguese, Romanian, Spanish, Swedish, Tagalog and Turkish, with **no Indian language** ([Google Help 7349565](https://support.google.com/accessibility/android/answer/7349565?hl=en)). It reads screen selections and has no background queue or bookmarks |
| T2S (hesoft.T2S) | [AppGoblin](https://appgoblin.info/apps/hesoft.T2S) | not parsed (crawl failed) | – | Ads + IAP | No | **2023-01-02 (stale)** | Abandoned |
| Speech Recognition & Synthesis (Google TTS engine) | [AppGoblin](https://appgoblin.info/apps/com.google.android.tts) | 23.8B, 897M MAU | 4.16★ | Free | No | 2026-11-10 | This is the engine we would use, not a competitor |

iOS-only or other: Voice Dream (subscription after AI rework; "early adopter punished"), plus a long tail of 0-12-rating "PDF read aloud" apps on the IN storefront ([iTunes IN search](https://itunes.apple.com/search?term=pdf+read+aloud&country=in&entity=software&limit=15)). **I found no Android app positioned for Hindi or Indic study notes**, but Play search itself was unreachable, so this is unproven.

## 4. Feasibility

- **TTS engine:** `android.speech.tts.TextToSpeech` uses the system engine (Google "Speech Recognition & Synthesis", 23.8B installs, preinstalled on most GMS phones; [AppGoblin](https://appgoblin.info/apps/com.google.android.tts)). Users install offline voice data via Settings › Text-to-speech output › Install voice data ([Google Help 6006983](https://support.google.com/accessibility/android/answer/6006983?hl=en)). Wikipedia lists Google TTS support for Hindi, Bengali (IN/BD), Tamil, Telugu, Marathi, Gujarati, Kannada, Malayalam, Punjabi, Odia, Urdu (IN), Assamese, plus Bodo, Dogri, Kashmiri, Konkani, Maithili, Manipuri, Sanskrit, Santali and Sindhi ([Wikipedia](https://en.wikipedia.org/wiki/Speech_Recognition_%26_Synthesis)). That list has no per-item citations, and **which of these have offline (non-network) voices, and how good they sound, is unverified.** At runtime, check `getVoices()` and `Voice.isNetworkConnectionRequired()` and guide the user to download voices. Samsung and other OEM engines vary.
- **Highlight-follow:** `UtteranceProgressListener.onRangeStart(utteranceId, start, end, frame)` was added in API 26 ([docs](https://developer.android.com/reference/android/speech/tts/UtteranceProgressListener)). Engine support for range callbacks varies; this is untested for Indic voices.
- **PDF text:** `PdfRenderer.Page.getTextContents()` (text ordered left-to-right, top-to-bottom) was added in **API 35** ([docs](https://developer.android.com/reference/android/graphics/pdf/PdfRenderer.Page)). **`PdfRendererPreV`** provides it on older devices: "Added in API level 35, Also in S Extensions 13", i.e. Android 12+ devices with SDK extension 13 ([docs](https://developer.android.com/reference/android/graphics/pdf/PdfRendererPreV)). The fallback is a bundled library (pdfbox-android, Apache-2.0, from memory) or OCR of the rendered bitmap. Android 12+ is about 78% of devices (Oct 2026: A16 25.4, A15 14.7, A14 15.3, A13 11.8, A12 9.6, A17 ~1; secondary [Android Authority](https://androidauthority.com/android-distribution-numbers-october-2026-3729798) via [11]). I found no share figure for SDK extension 13. Recommendation: minSdk 26 with a library fallback.
- **OCR (photo of page):** ML Kit Text Recognition v2 runs on-device and supports Latin plus **Devanagari (Hindi, Marathi, Nepali)**, Chinese, Japanese and Korean ([ML Kit languages](https://developers.google.com/ml-kit/vision/text-recognition/v2/languages)). My grep found no Tamil, Bengali or Telugu on that page, so those scripts would need Tesseract (tessdata files) or similar. The quality and APK-size cost of that is unverified. For Indic text, supporting Hindi first is the practical path.
- **Bundled neural voices (optional v2):** Piper voices exist for hi_IN (pratham, priyamvada, rohan), bn_BD, ml_IN, mr_IN, ne_NP, te_IN and ur_PK, but **not Tamil, Gujarati, Kannada or Punjabi** ([HF voices.json](https://huggingface.co/rhasspy/piper-voices/raw/main/voices.json)). Licences are a risk. The hi_IN pratham dataset is **CC BY-NC-SA 4.0 (non-commercial)** ([model card](https://huggingface.co/rhasspy/piper-voices/raw/main/hi/hi_IN/pratham/medium/MODEL_CARD)). Other Hindi and Telugu cards point to the IIT Madras IndicTTS licence (not read) or CC BY-SA. **Keep v1 on system TTS.**
- **Background playback:** use a foreground service of type `mediaPlayback` with permission `FOREGROUND_SERVICE_MEDIA_PLAYBACK` and no runtime prerequisites ([FGS types](https://developer.android.com/develop/background-work/services/fgs/service-types)), plus MediaSession (Media3) for lock-screen and headset controls. A sleep timer and speed control (`setSpeechRate`) are trivial.
- **Input:** share-sheet target (`ACTION_SEND` text/URL, `application/pdf`, `image/*`), Storage Access Framework file picker, clipboard. For a URL, fetch it once and run readability extraction (this is the only network use, and it is user-initiated). Otherwise there is no INTERNET permission. Optional "offline mode" builds could drop it.
- **Export to MP3/WAV:** `TextToSpeech.synthesizeToFile(CharSequence, Bundle, ParcelFileDescriptor, String)` is standard API; input is capped by `getMaxSpeechInputLength()`, so chunk the text ([docs](https://developer.android.com/reference/android/speech/tts/TextToSpeech)), so export works offline. Engines may be slow for long texts; untested.
- **Permissions:** none special. No Accessibility Service needed, so FeedBlock's main policy burden is avoided.

## 5. Play policy & legal risks

| Risk | Official link | Mitigation |
|---|---|---|
| Foreground-service type declaration (targetSdk 34+): must declare each FGS type in Play Console › App content with description and video. Media playback must be user-initiated | [Play Help 13392821](https://support.google.com/googleplay/android-developer/answer/13392821?hl=en) | Only start the FGS on user tap of Play; record a short video |
| Copyright: user-imported PDFs/books are the user's own material; exporting MP3 of copyrighted books could be seen as facilitating infringement (no specific policy text checked) | [Play IP policy](https://support.google.com/googleplay/android-developer/answer/9888072) (not fetched tonight) | Local-only, no sharing hub, "for personal use" text; no bundled content |
| Voice model licences (Piper NC datasets, IndicTTS licence) | [pratham card](https://huggingface.co/rhasspy/piper-voices/raw/main/hi/hi_IN/pratham/medium/MODEL_CARD) | Use system TTS in v1; vet each model licence before bundling |
| Trademark ("Speechify alternative" in listing) | Play metadata policy (not fetched) | Avoid competitor names in the title; use "free, offline, one-time" wording |
| Accessibility claims (marketing to dyslexic or low-vision users) | – | Don't claim medical or assistive certification; test with TalkBack |

No hard blocker was found.

## 6. Money

- **Price anchors:** Speechify $29/mo or $139/yr US ([pricing](https://speechify.com/pricing/)) and £135/yr GB (review, 2026-09-21). ElevenReader about $11/mo (review). Voice Aloud Reader iOS $9.99 one-time plus $10/mo for premium voices (reviews). NaturalReader "$100" (review, unverified). **@Voice $20 permanent** ([hyperionics](https://www.hyperionics.com/atVoice/)). Round 1 India anchors were ₹49-299 lifetime, India IAP about $0.03 per download, and banner eCPM 1/5-1/10 of the US ([12]).
- **Model:** free core with Pro as a one-time purchase. In India that would be ₹149-249 (an estimate inside the [12] band). Globally $4.99-9.99, which undercuts @Voice's $20 and Speechify's $139/yr. The Pro tier would hold MP3 export, unlimited library and queue, OCR batch, Hindi OCR, revision loops and themes. Avoid ads during playback, since that is a key complaint about competitors. A non-playing banner on the library screen is optional.
- **Realistic expectation (inference):** @Voice reportedly makes "$10K+ monthly revenue est." on ads ([AppGoblin](https://appgoblin.info/apps/com.hyperionics.avar)), but it took 13 years to reach 13.9M installs. A new entrant should expect low thousands of installs per month only with good ASO in Hindi and English, and a 0.5-2% Pro conversion. That is pocket money unless it ranks for "pdf to audio converter hindi". This is a niche-income app, not a primary one.

## 7. MVP build plan (solo; about 5-6 weeks)

- **Wk 1:** share-sheet and file intake, then text extraction (plain text and URL readability; PDF via PdfRendererPreV or pdfbox fallback). Header and footer and page-number stripping, which addresses the Yapit complaint.
- **Wk 2:** TTS player service (mediaPlayback FGS, Media3 MediaSession, lock-screen controls, speed 0.5-3x, sleep timer). Sentence chunking with resume position. Highlight-follow via `onRangeStart`, falling back to sentence-level highlighting.
- **Wk 3:** library and queue (Room), bookmarks, "continue where I left", a voice checker that lists offline voices per language and deep-links to Install voice data, and Hindi or English auto-detection (ML Kit language ID, from memory).
- **Wk 4:** camera and photo OCR (ML Kit v2 Latin + Devanagari), multi-page photo batches, editable OCR text.
- **Wk 5:** Pro via Play Billing (reuse FeedBlock's code), MP3 export via `synthesizeToFile`, repeat-section and revision loop. Localise the UI into 78 languages (reuse the pipeline).
- **Wk 6:** Robolectric tests, listing ASO (Hindi and English), FGS declaration video, 12-tester closed test.
- **Reused from FeedBlock:** Billing, AdMob (optional), localisation pipeline, test harness, Compose UI kit. No Accessibility Service, so fit is lower than for FeedBlock-engine ideas.

## 8. Weekend validation test

1. **Voice reality check (Sat AM):** on 3 cheap phones (Redmi, Samsung A-series, Realme), download offline voice data for hi, ta, bn, te, mr and play a 2-minute Hindi coaching-notes passage in airplane mode. Log `getVoices()`/`isNetworkConnectionRequired()`, `onRangeStart` support and a subjective 1-5 quality score. **Kill condition:** if Hindi offline voices are unusable or `onRangeStart` is missing on Google TTS for Hindi, the India wedge fails.
2. **PDF reality check:** collect 10 real aspirant PDFs (coaching notes, NCERT, current-affairs compilations, Hindi-medium PDFs) and test text extraction. Measure the share that are image-only (needing OCR) and the share of Hindi PDFs whose legacy fonts (e.g. Kruti Dev) extract as gibberish. This is a known risk for Hindi PDFs from memory, unverified. If more than half are bad, Devanagari OCR becomes a v1 must-have.
3. **Demand smoke test (Sun):** post a 30-second screen recording ("PDF ko audio me sune — offline, Hindi, no subscription") in 3-5 Telegram or WhatsApp aspirant groups and r/UPSC (if Reddit is reachable), with a Google Form waitlist. Target: ≥100 sign-ups or ≥30 "want" replies in 48 h.
4. **Competitor gap check:** install @Voice and Reading mode. Run the same Hindi PDF and a photo of a Hindi page through each and note what fails (OCR, highlighting, UI steps). If @Voice handles Hindi PDFs and highlighting well, narrow further to OCR-first ("photo of notes → audio") or drop.

## 9. Key numbers

- Incumbents: @Voice 13.9M installs, $20 one-time, free with ads. Speechify 14.4M, $139/yr. ElevenReader 3.7M. All are growing at +81K to +172K installs per 4 weeks (AppGoblin, Nov 2026).
- Speechify iOS: 82/100 low reviews in US and 71/100 in GB, with 52 and 41 hits on money or subscription keywords. "pdf to audio converter hindi/tamil" and "speechify alternative free/android" are live suggest phrases. The Hinglish "notes padh ke sunane wala app" is not.
- Indic OCR on-device is Devanagari only (ML Kit v2), and Google camera read-aloud has no Indian language. Piper has no Tamil voice, and the Hindi voice is NC-licensed.

## 10. Re-score (1-5)

| Criterion | R1 | R2 | Why |
|---|---|---|---|
| Pain (P) | 4 | 4 | Strong, repeated paywall and limit and "doesn't work offline" complaints across 5 apps and 2 storefronts (§2A) |
| Alternatives gap (G) | 3 | **2** | @Voice (free with ads, $20 lifetime, highlighting, offline), Google Reading mode and Select to Speak are all free. The gap is only Indic and study-workflow UX |
| Reach (R) | 4 | 4 | Category installs are huge and growing. India aspirant phrasing exists ("pdf ko audio me kaise sune", "pdf to audio converter hindi") |
| WTP (W) | 3 | **2** | Anchor is a $20 one-time incumbent and India WTP is low ([12]). Subscription users exist but would not pay us a subscription |
| Build speed (B) | 3 | **4** | Standard APIs (TTS, Media3, PdfRendererPreV, ML Kit OCR). No special permissions. 5-6 weeks |
| Fit (F) | 4 | **3** | Reuses Billing, l10n and tests but not the Accessibility or overlay engine. New domain (media service, PDF parsing) |

**Total = 1.5·4 + 1.5·2 + 4 + 2 + 4 + 3 = 22.0** (R1: 24.5; −2.5, mainly because @Voice was verified as a free or one-time incumbent).

## 11. Open questions

- Quality and offline availability of Google TTS voices for Hindi, Tamil, Bengali, Telugu and Marathi, and `onRangeStart` support per voice (needs device test; no source found).
- @Voice's Play reviews and UX weaknesses, and how it handles Hindi PDFs and OCR (Play reviews unreachable tonight).
- NaturalReader's Android package, installs and price (not found).
- Share of devices with SDK extension 13 (for PdfRendererPreV); share of Indian aspirant PDFs that are image-only or use legacy Hindi fonts.
- Whether Pocket's "Listen" users are a reachable segment (no evidence found).
- Tesseract quality and size for Tamil and Bengali OCR; IITM IndicTTS licence terms for commercial use.
- Play IP and metadata policy text for "audio export of user documents" and competitor names (not fetched).
