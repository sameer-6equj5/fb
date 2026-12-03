# RT5: red team of the India student / family utilities (A19, A12, A24, A16)

Round 3, 2026-11-18, 05:57–06:20 IST. Reviewer stance: skeptical product + Android + Play-policy reviewer whose job is to find the fix, not to veto.

**How the checks were done.** Dossier URLs and a few new Play pages were fetched tonight with curl (Play `gl=in`, AppGoblin, Google suggest, ML Kit docs, the IBPS PDF, Microsoft Support, hyperionics.com, DT Next). Marks: ✅ verified on the page, ⚠️ weaker than stated, ❌ wrong. "From memory" means not checked tonight.

**Limits of the checks.**
- Play pages were parsed with regex. Only the title, install badge, review count, "Updated on" date and description text are trusted. Ratings and "₹ per item" price ranges on small apps often belong to "similar apps" cards, so none are quoted here.
- No Play review text was read for the exam-resizer or PDF-audio apps.
- Nothing was tested on a device. Every OCR, TTS and portal-acceptance claim still needs the bench tests listed below.

## 0. Summary

| Idea | Tier | Verdict | R2 score | Final | What changed |
|---|---|---|---|---|---|
| A16 Moi / Shagun register | A (B later) | KEEP-WITH-FIXES: Tamil-first, Tier A first, lead with "what did they give us?" lookup | 23.0 | **23.0** | Score held. The Tamil incumbent is now a DIY family book, not only a service portal, so the wedge narrows to no-login, offline and multi-writer. |
| A12 Mistake Bank | A | KEEP-WITH-FIXES: ship as a "revision planner + mistake bank" in Hindi, wired to FeedBlock's block screen | 22.5 | **22.5** | Score held. The entry point moves from "mistake notebook" (11 tiny apps) to topic revision, where the one app with pull (Reviser, 10K+) has named weaknesses. |
| A19 Exam-form kit | A | PIVOT-TO a two-week "form packet" app used as a funnel; drop the generic local-scanner half | 20.5 | **20.5** | Score held, but competition is denser than the dossier found: Play search returns 29 exam-specific resizers, one at 10K+ that already works offline with presets, PDF and a scanner. |
| A24 Hindi study listener | A | PIVOT-TO a "Listen" mode inside the A12 revision app; standalone only if a half-day test shows incumbents fail on Hindi scans | 22.0 | **18.5** | −3.5. Two Android apps already read Hindi PDFs aloud offline; MP3 export and OCR are not differentiators; the pain evidence was US/UK subscription reviews, not Hindi students. |

**The four questions the brief asked.**
1. **One app or separate?** Neither one nor four. Build **one shared capture core** (pick or shoot → crop → OCR or compress → store → export) and ship **three listings**: Form Packet (search-driven, single purpose), Revision (mistake bank + listen mode), and Moi/Shagun (different audience and season). Details in §5.
2. **OCR limits.** ML Kit Text Recognition v2 covers Latin, Chinese, Devanagari, Japanese and Korean only. **There is no Tamil, Bengali, Telugu or Gujarati image OCR**, no documented handwriting support and no maths. Details in §5.
3. **Ads or one-time?** Students: ads-first, with a rewarded-ad unlock and a ₹49–99 one-time "remove ads". Families (A16): no ads at the desk, ₹149–199 per wedding. No subscriptions anywhere. Details in §5.
4. **Ship and validate speed.** A19: 2 weeks, validated by Play search rank within a month. A16: 3 weeks for Tier A, and the wedding season is the validation window. A12: 4 weeks, validated by day-7 retention. A24: a half-day device test decides whether it is built at all.

---

## 1. A19: Exam-form photo / signature kit + local scanner

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **Saturated, and worse than the dossier says.** Play search "exam photo signature resizer" (gl=in) returns 29 exam-specific apps. The top one, "Photo Resizer & Signature 20KB" (10K+ installs, 306 reviews, updated 18 Nov 2026), says it is offline and has exact-KB compression, signature clean-up, custom presets, a document scanner, PDF compress to an exact size, a "not a government app" disclaimer and a page of official sources. One result is even named "Exam Photo & Signature Kit" (10+ installs). | Do not compete on "resize to 20 KB". Compete on the **whole packet for one named form**: photo, signature, left thumb, handwritten declaration (800×400), certificate PDF, each validated and saved in one folder with a checklist. The top app's description has no mention of "thumb" or "declaration" (listing-level check only). |
| 2 | **Free web tools are the default.** ExamMint claims 20 lakh+ users, 121 presets, zero uploads and offline use after load. | An app wins only where the browser is weak: camera capture of thumb and declaration with edge detection, saving a named packet, working with no data at the cyber café, and a Hindi/regional UI. Say so in the listing. |
| 3 | **Nobody pays.** The 43.3M-install leader is in the "$10K+/mo" bucket; exam-specific apps are ads-only. | Treat it as a **funnel, not a business**: a free, light app that earns a little from ads and cross-promotes FeedBlock's exam mode and the Revision app. Its job is cheap aspirant installs. |
| 4 | **Stale presets cause rejected forms and 1★ reviews.** Tier A has no Remote Config. | Ship few presets, each with the notice date and link. Make "enter the numbers from your notice" the main path, with a validator that shows pass or fail per file. Never say "guaranteed". |
| 5 | **Live-photo capture is replacing uploads.** IBPS already requires a live webcam or phone photo in addition to the upload. If SSC and others replace the upload, the photo use case shrinks (unverified). | Signature, thumb, declaration and certificate PDFs remain. Build the packet around those and say plainly that live capture happens on the portal. |
| 6 | **Government-affiliation policy risk** from exam names in the title or icon. | Generic title, no logos, a disclaimer in the listing and app. The 10K+ incumbent does exactly this and is live. |
| 7 | **KB floor and PDF size are untested.** Padding a file up to a 20 KB minimum, and whether `PdfDocument` re-encodes JPEGs, are open. | Day-1 engine test on 30 real images against a live portal step. If padding is rejected, raise quality or dimensions instead. |
| 8 | **ML Kit Document Scanner needs 1.7 GB RAM** and a Play services download. | Fall back to Photo Picker import on smaller phones. |
| 9 | **The "Lens refugee" half has no gap.** FairScan and OSS Document Scanner are free, ad-free and local. | **Drop the generic scanner positioning.** Keep scanning only as a step inside the packet. |

### Verdict
**PIVOT-TO "Form Packet": a two-week funnel app.** No hard blocker, so not a drop. The standalone business case is weak; the acquisition case is fair because the search phrasing is real and recurring.

### Spot-checks
- ✅ **IBPS specs and the gating sentence.** The notice PDF text reads: photo 200×230 px, 20–50 kb; signature 140×60 px, 10–20 kb; thumb 240×240 px at 200 DPI, 20–50 KB; declaration 800×400 px, 50–100 KB; "until photographs and signature are as per the specifications provided, the system will not allow the candidate to move forward"; live photograph "through webcam or mobile phone" ([IBPS PDF](https://www.ibps.in/wp-content/uploads/Detailed-Notification_CRP-PO-XVI_Final_V1_30.06.2026.pdf)).
- ✅ **ML Kit Document Scanner needs 1.7 GB RAM**, and models and UI are downloaded by Play services ([doc](https://developers.google.com/ml-kit/vision/doc-scanner/android)).
- ✅ **ExamMint** shows "20 Lakh+ Aspirants Served · 121 Exam Presets · 0 Bytes Server Uploads" and offline use after load ([about](https://exammint-resizer.pages.dev/about)). Self-reported.
- ✅ **Leader economics.** Photo & Picture Resizer: 43.3M installs, "$10K+ monthly revenue est.", 65% IAP ([AppGoblin](https://appgoblin.info/apps/com.simplemobilephotoresizer)).
- ✅ **Microsoft Lens** retirement dates and "OneDrive does not support saving scans locally" ([Microsoft](https://support.microsoft.com/en-gb/topic/retirement-of-microsoft-lens-fc965de7-499d-4d38-aeae-f6e48271652d)).
- ⚠️ **"Exam-specific Android apps are tiny (94–16K)" and the 7-app table undercount the field.** Play search shows 29, including [com.photoresizer.reduceinkb.examform](https://play.google.com/store/apps/details?id=com.photoresizer.reduceinkb.examform&hl=en&gl=in) (10K+, 306 reviews), [com.photosignature.resizer.foronlineform](https://play.google.com/store/apps/details?id=com.photosignature.resizer.foronlineform&hl=en&gl=in) (5K+, 72 reviews) and [com.ynoxa.sizeready](https://play.google.com/store/apps/details?id=com.ynoxa.sizeready&hl=en&gl=in) (1K+, 69 reviews). Most of the rest are at 10–100 installs ([search](https://play.google.com/store/search?q=exam%20photo%20signature%20resizer&c=apps&hl=en&gl=in)).

### Final score
P3 · G2 · R5 · W1 · B4 · F3 → 4.5 + 3 + 5 + 1 + 4 + 3 = **20.5** (R2: 20.5). Unchanged: the competition evidence got worse, but the packet gap survived a listing-level check, so G stays at 2 instead of falling to 1.

### Card (≤120 words)
**Form Packet (Tier A, India).** Exam portals block the form until every upload fits exact pixel and KB windows; IBPS 2026 needs six items, including a thumb print and a handwritten declaration. Tens of lakhs apply each year. Resizers are everywhere (29 on Play, free web tools with 121 presets), but they do one file at a time. Solution: pick a form, shoot each item, get a validated, named packet, fully on the phone, in Hindi and regional languages. Free with ads; it is a funnel to FeedBlock's exam mode, not a business. Key risk: stale presets, fixed with dated presets and "type the numbers from your notice". Weekend test: 30 real images through the engine and a live portal step; screenshot Play's top 10 for four head terms.

---

## 2. A12: Mistake Bank

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **Eleven or so dedicated apps and none has pull.** Missnote has 1.7K installs in 6 months; the exact-spec JEE/NEET clone is first in Play search for "mistake notebook" with 50+ installs. This is a demand problem, not a feature gap. | Change the entry point. The one adjacent app with pull is **Reviser** (topic-level spaced revision, Indian developer, 10K+ on Play, 161 reviews). Lead with "revision planner: 1-3-7-21" and make the mistake bank the deeper layer. |
| 2 | **People want the method, not an app.** Searches are "how to make a mistake notebook"; the rival is a ₹30 notebook. | Give the paper habit something paper cannot do: a daily "5 due today" widget and notification, and search across months. Offer a printable PDF so it complements the notebook. |
| 3 | **Capture may be blocked.** Test apps may set FLAG_SECURE, so screenshots come out black (unverified for Testbook, Adda247, PW). | Camera capture of printed mocks, books and a second screen is the main path anyway. Check three apps on a device before building the share-sheet path. |
| 4 | **OCR is weak exactly where JEE/NEET needs it** (maths, chemistry, diagrams, handwriting). | Image is the card; OCR is only a search index. Never show OCR text as the question. |
| 5 | **Students will not pay.** Reviser's own reviewer says "I am ready to see ads for that cuz i am student". | Ads-first: rewarded ad unlocks extras for a day; ₹49–99 one-time removes ads. Keep revision frequency settings free, since Reviser charges for them and is criticised for it. |
| 6 | **No distribution edge over ten clones.** | Two edges the clones lack: **(a) FeedBlock's block screen.** When a feed is blocked, show "5 mistakes due: revise now" with a deep link. **(b) Hindi and regional UI** from the 78-language pipeline. No clone found is in Hindi. |
| 7 | **Minors.** JEE/NEET users are often under 18. | Declare 13+, not child-directed; family-safe ad settings; no accounts, no sharing. |
| 8 | **SSC/banking in Hindi has no search demand.** | Keep it as a weekend hypothesis only. ASO entry stays JEE/NEET and "revision". |

### Verdict
**KEEP-WITH-FIXES**, still an alternate. Do not ship "mistake notebook #12". Ship a Hindi-capable revision planner with a mistake bank, whose distribution comes from FeedBlock.

### Spot-checks
- ✅ **Missnote**: 1.7K installs, 191 MAU, +371 over 4 weeks, "$<10K" bucket, 100% IAP ([AppGoblin](https://appgoblin.info/apps/com.mooncode.missnote)).
- ✅ **The exact-spec clone.** Listing text: "silly mistake, concept gap, calculation error or time pressure", "Get it right three times in a row and it's mastered"; 50+ installs; updated 12 Nov 2026. Its title is now "Mistake Notebook: JEE & NEET" ([Play](https://play.google.com/store/apps/details?id=com.wallex.yanlisdefterim&hl=en&gl=in)). It is the first result for "mistake notebook" ([search](https://play.google.com/store/search?q=mistake%20notebook&c=apps&hl=en&gl=in)).
- ✅ **Reviser quote** ("ready to see ads… cuz i am student") is on its Play page; badge 10K+, 161 reviews ([Play](https://play.google.com/store/apps/details?id=com.por7al.reviser&hl=en&gl=in)).
- ✅ **ML Kit v2 scripts**: "Support for Chinese, Devanagari, Japanese and Korean scripts is only available in Text Recognition v2"; Hindi is listed as Deva ([languages](https://developers.google.com/ml-kit/vision/text-recognition/v2/languages)).
- ⚠️ **G = 4 follows the long-list rule** (only tiny apps), but it overstates the opening: the real alternatives are paper and in-app bookmarks, which the rule does not count.

### Final score
P3 · G4 · R3 · W2 · B4 · F3 → 4.5 + 6 + 3 + 2 + 4 + 3 = **22.5** (R2: 22.5). Unchanged; the fix changes the positioning and distribution, not the numbers. Fit would rise to 4 if the FeedBlock block-screen link is built.

### Card (≤120 words)
**Revise: planner + mistake bank (Tier A, India).** Coaching blogs tell every JEE/NEET aspirant to keep a mistake notebook, and "mistake notebook for neet/jee" autocompletes on Google. A dozen notebook apps exist, all under 2K installs; the one with traction (Reviser, 10K+) is topic-level, cannot edit entries and charges to change revision frequency. Solution: snap or share a missed question, tag the error type, and get 1-3-7-21 revisions with a "due today" widget, in Hindi and English, fully offline. FeedBlock's block screen offers "revise 5 now" instead of Reels. Ads-first, ₹49–99 to remove. Key risk: thin standalone demand, fixed by FeedBlock distribution. Weekend test: 30-screenshot OCR bench, FLAG_SECURE check, 200 waitlist sign-ups from aspirant Telegram groups.

---

## 3. A24: Offline read-aloud → Hindi-first study listener

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **The Hindi pivot is already served on Android.** AudioPDF (100K+ installs, 3.05K reviews, updated 15 Nov 2026) lists Hindi PDF import, system-TTS voices, region highlighting and offline use. @Voice (10M+) lists PDF text extraction, "OCR-aware reading", word and sentence highlighting, MP3/OGG/WAV recording, no account and a one-time Premium. | Do not build "Hindi PDF → audio". Narrow to what neither listing claims: **a photo of a printed Hindi page → audio**, and Hindi PDFs whose legacy fonts extract as gibberish (render the page, then OCR it). Google's own camera read-aloud has no Indian language. |
| 2 | **The pain evidence does not match the pivot.** The 82/100 low reviews are US/UK iOS users angry at Speechify's price. The Hindi evidence is three suggest phrases. | Score pain for the pivot at 3, not 4. Get first-person evidence in the weekend test before building. |
| 3 | **System Hindi voices may be poor or online-only**, and `onRangeStart` highlighting may not work for them. Nothing was tested. | Half-day kill test on three cheap phones before any code. |
| 4 | **Tamil is out.** ML Kit has no Tamil image OCR and Piper has no Tamil voice, although "pdf to audio converter tamil" autocompletes. | Hindi and Marathi only for OCR. Tamil would work for text PDFs only. |
| 5 | **Handwritten notes will not OCR.** "Photo of my notes" is the natural student ask. | Promise printed pages only. Let users fix OCR text before listening. |
| 6 | **Five to six weeks for an app with W = 2** is the worst effort-to-return of the four. | Build it as a **"Listen" mode inside the Revision app** (A12): the capture, crop, OCR and library code already exist there, so the extra work is the TTS player and foreground service, about 1.5–2 weeks. |
| 7 | **Foreground-service declaration and a video** are needed for background playback. | Standard `mediaPlayback` type, started only on a user tap. Low risk. |
| 8 | **Copyright of imported coaching PDFs.** | Personal use, local only, no sharing. Same stance as the incumbents. |

### Verdict
**PIVOT-TO a "Listen" mode inside the Revision app.** Build it standalone only if the half-day test shows that @Voice and AudioPDF both fail on scanned or legacy-font Hindi pages while ML Kit Devanagari OCR plus the Google Hindi voice succeed. Not a drop: no blocker, and the camera-OCR gap for Hindi is real at the documentation level.

### Spot-checks
- ✅ **@Voice price**: "Permanent license from Hyperionics $20 USD. One purchase." ([hyperionics.com](https://www.hyperionics.com/atVoice/)). 13.9M installs, 279K MAU, "$10K+", 100% ads ([AppGoblin](https://appgoblin.info/apps/com.hyperionics.avar)).
- ✅ **Select to Speak camera OCR languages**: the list ends "…Swedish, Tagalog, and Turkish"; Hindi does not appear ([Google Help](https://support.google.com/accessibility/android/answer/7349565?hl=en)).
- ✅ **Suggest phrases**: "pdf to audio" completes to "…converter hindi", "…converter tamil" and "…converter indian voice" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=pdf%20to%20audio)).
- ❌ **"I found no Android app positioned for Hindi or Indic study notes."** [AudioPDF](https://play.google.com/store/apps/details?id=com.readpdf&hl=en&gl=in) names Hindi twice in its listing and has 100K+ installs. Its price model is unverified (no ads or IAP label was seen in the scrape).
- ⚠️ **MP3 export, OCR and one-time pricing as Pro differentiators.** [@Voice's listing](https://play.google.com/store/apps/details?id=com.hyperionics.avar&hl=en&gl=in) already has all three ("Record… as MP3, OGG, or WAV", "OCR-aware reading", "No subscription… one-time Premium purchase"). Whether its OCR reads Devanagari is unknown.
- New: Play search "pdf to audio hindi" also returns Narrator (50K+), PDF Voice (10K+), PDF to MP3 (10K+) and Aloud AI (5K+) ([search](https://play.google.com/store/search?q=pdf%20to%20audio%20hindi&c=apps&hl=en&gl=in)). Their Hindi handling was not checked.

### Final score
P3 · G2 · R3 · W2 · B3 · F3 → 4.5 + 3 + 3 + 2 + 3 + 3 = **18.5** (R2: 22.0). Down 3.5: pain 4→3 (evidence is from a different audience), reach 4→3 (Hindi niche with incumbents present), build 4→3 (5–6 weeks is not a "4"). As a module in the Revision app the cost is small and it needs no separate score.

### Card (≤120 words)
**Listen mode: Hindi page → audio (Tier A, India; a feature, not an app).** Aspirants search "pdf ko audio me kaise sune" and "pdf to audio converter hindi". Generic readers exist (@Voice 10M+, AudioPDF 100K+ with Hindi PDFs), but Google's camera read-aloud supports no Indian language, and scanned or legacy-font Hindi PDFs are the likely failure point. Solution: inside the Revision app, photograph a printed Hindi page or import a PDF, OCR it on-device (ML Kit Devanagari) and play it with the system Hindi voice in the background. Key risk: offline Hindi voice quality, fixed by testing first and guiding users to install voice data. Weekend test: three cheap phones in airplane mode, ten real Hindi PDFs, against @Voice and AudioPDF.

---

## 4. A16: Shagun register → Tamil "moi" first

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **The Tamil incumbent is no longer just a service portal.** Moitech's listing (10K+, 152 reviews, updated 11 Oct 2026) now describes a rebuilt, Tamil-first family moi book: received and given ledgers, per-person history, search by voice, PDF download, QR receipts and an AI assistant. | Attack what it still requires: **login** (Truecaller or WhatsApp OTP; an old review with 34 "helpful" votes is about OTP failure), its tie to functions "run by a Moitech branch", and the export complaint from 3 Nov 2026. Position: "no login, works with no signal at the hall, your book stays on your phone, export everything". |
| 2 | **Seven or more Tamil DIY apps and a feature-complete Hindi/Gujarati one (Chandlo) already exist**, all tiny. The gap is distribution. | Distribution needs a channel, not ASO alone: moi writers, wedding halls and invitation printers in Madurai, Pudukkottai and Thanjavur. A printed QR on the moi table is the install path. |
| 3 | **Typing at the desk is slower than a pen.** A 500-guest table cannot wait for Tamil typing. | Two modes. **Desk mode:** number-first entry, name typeahead from past events, voice entry. **After-event mode:** photograph each notebook page, attach it to the event and type later at home. Lead the listing with the lookup, "what did they give us?", which is the moment the book is opened all year. |
| 4 | **No Tamil OCR.** ML Kit cannot read a Tamil notebook page from a photo, and handwriting is undocumented anyway. | Do not promise import of old notebooks. Store page photos beside typed entries. |
| 5 | **A non-Tamil developer will get the terms wrong** (thaimaman moi, seer, pavan). Machine localisation is not enough here. | Pay a native reviewer for the Tamil strings and listing, and have five Tamil families test before launch. |
| 6 | **Tier B adds rule complexity and third-party personal data** for a feature most families may not need. | Ship **Tier A first**. Add the event-code sync only if operator interviews ask for it. Cost is not the issue (about $0.0017 per wedding on Blaze); complexity and DPDP exposure are. |
| 7 | **Willingness to pay is unproven.** Every DIY app is free; no per-function service fee was found. | Free family book. ₹149–199 per wedding for clean, numbered, place-sorted PDF and Excel. Operator licence only after five phone interviews. No ads on the entry screen. |
| 8 | **Phone lost means the family's book is lost** in Tier A. | Backup-file reminder after each event; one-tap share of the backup to the user's own WhatsApp or Drive. |
| 9 | **Repetitive-content risk** if Moi, Shagun and Chandlo ship as three apps. | One app, localised listings per language. |

### Verdict
**KEEP-WITH-FIXES**: Tamil-first, Tier A first, lookup-led, sold through moi-table operators. Strongest of the four on score, and the only one where people already pay a human to do the job.

### Spot-checks
- ✅ **Moitech**: 10K+ installs, 152 reviews, updated 11 Oct 2026, and the review "paid moi cannot export pdf or excel" dated 3 November 2026 ([Play](https://play.google.com/store/apps/details?id=com.moitecch.moimanager&hl=en_IN&gl=IN)).
- ⚠️ **"The two 10K+ apps are service companions."** Moitech's current description is mostly a DIY family book ("Record the moi you gave at others' functions", "Download the moi list as a PDF", "Ask… in Tamil, typed or spoken"), with branch-run functions as one section. The gap is login and lock-in, not absence of a DIY product.
- ✅ **Chandlo**: 0+ installs, updated 11 Nov 2026, "No login needed; your gift book opens even without internet", file backup. Title is now "Chandlo: Shagun & Gift Tracker" ([Play](https://play.google.com/store/apps/details?id=com.trinetraailabs.chandlo&hl=en_IN&gl=IN)). Its ads status was not confirmed.
- ✅ **DT Next**: "Moi Virundhu fetches Rs 4.5 crore for Pudukai host… Around 9,000 guests… IDBI assists in counting and checking for counterfeit notes" ([DT Next](https://www.dtnext.in/tamilnadu/2019/07/26/moi-virundhu-fetches-rs-45-crore-for-pudukai-host)). Dated 2019, older than the brief's preferred window.
- ✅ **Suggest**: "moi software" completes to "…free download", "…in madurai", "moi collection software", "marriage moi software", and also "moi billing software" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=moi%20software)). Play search "moi note" returns seven moi apps at the top ([search](https://play.google.com/store/search?q=moi%20note&c=apps&hl=en&gl=in)).

### Final score
P3 · G3 · R3 · W3 · B4 · F4 → 4.5 + 4.5 + 3 + 3 + 4 + 4 = **23.0** (R2: 23.0). Unchanged. W stays at 3 only because a paid moi-typing trade exists; if the operator calls find nobody willing to pay, it falls to 2 and the total to 22.0.

### Card (≤120 words)
**Moi Note / Shagun book (Tier A; Tier B sync later; Tamil Nadu first).** Families record every cash gift at a function and must return it, with interest in honour, years later. Tamil search shows software intent ("moi software free download", "marriage moi software"), and Moitech has 10K+ installs at 3.2★, with login by OTP and export complaints. Solution: a no-login, offline moi book with number-first desk entry, "what did they give us?" lookup, and place-sorted PDF and Excel; Hindi and Gujarati listings in the same app. ₹149–199 per wedding. Key risk: distribution, fixed by selling through moi writers and wedding halls. Weekend test: call five operators in Madurai and Pudukkottai; run ₹500 of Tamil versus Hindi fake-door ads.

---

## 5. Cross-idea notes

### One "aspirant toolkit" app, or separate apps?

**Recommendation: one shared code core, three listings.**

| Listing | Contains | Why it stands alone |
|---|---|---|
| **Form Packet** | A19 | People search a single job ("signature resize 10 to 20 kb"). A single-purpose title and small download win that query; a toolkit title cannot hold these keywords. Use is a few times a year, so it is an acquisition door, not a home. |
| **Revise** | A12 + A24 "Listen" mode (+ L36 Paper Mock later) | Both start from captured study material and need the same capture, crop, OCR and library code. Daily use gives the retention that Form Packet lacks. One ₹49–99 unlock covers both. |
| **Moi / Shagun** | A16 | Different user (the family's record-keeper, often an elder), different season, different language lead. Bundling it with exam tools would confuse both listings. |

**Why not one toolkit app.**
- **Search:** Play titles are short, and each of these tools is found by a different head term. A combined listing ranks for none.
- **Size and trust:** bundled OCR models (about 4 MB per script per architecture) plus a media service make a "20 KB photo" app feel heavy.
- **Ratings risk:** one rejected form puts 1★ reviews on the revision tool too.

**Why not four apps.**
- Each listing needs its own yearly target-API update, Data safety form and store assets. RT1 notes that Play has required API 36 for new apps and updates since 31 Aug 2026 ([RT1](RT1_engine_family.md)), so every new listing starts there.
- A24 has no standalone case after the checks above.

**Cross-promotion.** Each app carries one "more for aspirants" card linking the others and FeedBlock. RT1 moved "ExamLock" to a premium mode inside FeedBlock, so the funnel is Form Packet → FeedBlock exam mode → Revise.

### OCR limits (ML Kit, checked tonight)

| Need | Status | Consequence |
|---|---|---|
| Printed Hindi, Marathi, Nepali | ✅ Devanagari recogniser in Text Recognition v2 | Fine for A12 search index and A24 Listen. Accuracy on exam screenshots is unmeasured: run the 30-image bench first. |
| Mixed Hindi + English lines | Whether the Devanagari model also reads Latin is not stated on the pages read | Run both recognisers and merge; test it. |
| **Tamil, Bengali, Telugu, Gujarati from a photo** | ❌ Not on the v2 languages page (zero matches for each name) | No Tamil notebook import for A16; no Tamil photo-to-audio for A24. |
| Tamil in Digital Ink Recognition | Listed (`ta`), but that API reads finger or stylus strokes on screen, not photos | Not a substitute for OCR. Could allow handwriting-style entry in A16 at most. |
| Handwriting in photos | Not documented | Printed text only, in every listing. |
| Maths, chemistry, diagrams | Not documented | Image is the card in A12. |
| Document Scanner | Needs 1.7 GB RAM and a Play services download | Photo Picker fallback. |
| Tesseract for Tamil | Possible in principle; quality, speed and size unverified (from memory) | Not for v1. |

### Ads or one-time money for Indian students

**Evidence.**
- India IAP is about $0.03 per download and banner eCPM about 1/5–1/10 of the US (Round 1 note 12, carried through the dossiers).
- A student reviewer of Reviser asks to watch ads instead of paying (✅ on the Play page).
- @Voice earns 100% from ads at 13.9M installs; the exam resizers found tonight nearly all carry the "Contains ads" label.
- Every app in these four categories sits in AppGoblin's lowest or second-lowest revenue bucket.

**Recommendation.**
- **Students (A19, A12, A24):** ads-first. One banner on list screens, never during revision, playback or capture. A rewarded ad unlocks a paid extra for a day. ₹49–99 one-time removes ads and unlocks everything. No subscription: the category's worst reviews are about subscriptions.
- **Families (A16):** no ads at the desk; pay per wedding (₹149–199), because the buyer is an adult spending lakhs on the event.
- **Trust wording:** AdMob needs the INTERNET permission, so none of the student apps can claim "no internet permission". Claim "your photos and notes never leave the phone" instead. Whether Play Billing works in an app that declares no INTERNET permission is still open.
- **Expectation:** none of these four is a primary earner. Treat them as a portfolio that feeds FeedBlock and shares code.

### Ship and validate speed

| Order | Idea | Build | Fastest honest validation | Kill or go signal |
|---|---|---|---|---|
| 1 | A19 Form Packet | About 2 weeks with scope cut to the packet (no standalone scanner) | Search-driven: installs arrive or not within about 4 weeks of listing | Go if it reaches the first page for any one head term or 1K installs in a month |
| 2 | A16 Moi (Tier A) | About 3 weeks | Five operator calls and two fake-door ads this weekend; the Nov–Dec wedding season is the live window | Go if 2 of 5 operators would pay, or Tamil click-to-waitlist beats Hindi 2× |
| 3 | A12 Revise | About 4 weeks | Closed test with FeedBlock users; day-7 retention | Go if at least 20% of testers review cards in week 2 [threshold is my suggestion] |
| 4 | A24 Listen mode | 1.5–2 weeks on top of Revise | Half-day device test before any code | Kill if offline Hindi voices are unusable or incumbents already handle scanned Hindi pages well |

If only one of the four is built, the choice depends on the goal: **A19** for the cheapest aspirant installs for FeedBlock, **A16** for the best standalone score and the only visible paying trade.

### Shared code with FeedBlock
- **All four:** Play Billing, AdMob with consent, the 78-language pipeline, Compose kit, Robolectric tests. None uses the Accessibility, Usage-access or overlay engine.
- **Only A12 touches the engine,** through the proposed block-screen link ("5 mistakes due").
- **New shared core for A19, A12, A24:** Photo Picker and ML Kit scanner intake, crop, ML Kit OCR, exact-KB JPEG and PDF writer, Room + FTS library, share-sheet target. RT6 makes the same point: use scanner and OCR as a feature inside apps with different jobs, not as several scanner apps ([RT6](RT6_europe_calls_portfolio.md)).

### Still unverified after this pass
- Any device behaviour: Hindi offline voices, `onRangeStart`, ML Kit accuracy on Hindi screenshots, FLAG_SECURE on test apps, portal acceptance of padded files.
- Review text and price models of the exam resizers and PDF-audio apps found tonight.
- Whether SSC and other portals have moved to live-only photo capture.
- Moi-typing service fees and whether operators would pay for software.
- Play Billing without the INTERNET permission.
