# A16: Shagun / Vyavahar / Moi gift register (L16), Round 2 alternate dossier

**Researched:** 2026-11-18, 05:43–06:00 IST.

**Sources used**
- **Google Play listing and search pages** were fetched with curl using a browser user-agent. This route works, unlike in Round 1. They gave install ranges, rating counts, last-updated dates, descriptions, IAP price ranges and top reviews.
- **appgoblin.info app pages.** Their MAU and revenue figures are appgoblin's own modelled estimates.
- **The iTunes search API**, India store.
- **The Google suggest endpoint**, with hl=en/hi/ta/gu/mr and gl=in.
- **Google News RSS**, used for headlines.
- **One WebSearch**, plus two DT Next articles fetched in full.
- **cloud.google.com/firestore/pricing.**
- **Round 1 notes** 02 (P6/I5), 12 and 13 (P1/I1).

**Caveats**
- Where a fact comes from a headline only (RSS), it is labelled "headline".
- Wedding-count figures are trade-body (CAIT) estimates reported by the media.
- Play's top-review block shows only 3–4 reviews, so review shares are not available.

---

## 1. Verdict snapshot
**KEEP as alternate, but pivot to "Moi/Shagun desk + family book, Tamil-first plus Hindi/Gujarati, with a multi-recorder event code".** Do not build the North-India-only "no-login shagun diary" from Round 1.

**Why**
- **The North-India feature gap Round 1 counted on is closed.** There are 5 Hindi-belt/Gujarati register apps on Play (all ≤50 installs) and 2 more on iOS only. One of them is "Chandlo: Shagun Gift Register" (Trinetra AI Labs, Oct 2026), which already ships no login, offline use, "Save & next" entry, reciprocity reminders, PDF/CSV in Gujarati/Hindi, and file backup.
- **The demand that proves itself is Tamil.** It shows in installs (Moitech 10K+, MOI SOFT 10K+, Suruthi Moinote 1K+), in search ("moi software free download", "marriage moi software", "மொய் டெக்") and in an existing paid on-site "moi typing" service industry. That service market is the likeliest place to find WTP, but its prices were not found.
- **Direct price evidence is thin.** Only Moi Biller shows its own IAP range (₹399–₹599). Every other DIY app is free.
- **Not a drop:** there is no policy blocker, and Tier B costs about $0 on Spark.

## 2. Demand evidence (≥3 independent kinds)

**A. The practice exists, at scale**
- **Tribune India** documents the North-Indian "shagun register": "entries of shagun in a register along with the amount gifted". This is from the search snippet only; the page returned 0 bytes again tonight ([Tribune](https://m.tribuneindia.com/article/register-your-gifts/697792), via Round 1 note 02).
- **Tamil moi-virunthu scale:**
  - A moi virundhu near Vadakadu (Pudukkottai district) collected **₹4.5 crore from about 9,000 guests**. IDBI bank officials ran help desks to count cash and check for counterfeit notes ([DT Next, 26 Jul 2019](https://www.dtnext.in/tamilnadu/2019/07/26/moi-virundhu-fetches-rs-45-crore-for-pudukai-host)).
  - A Peravurani MLA's moi virunthu collected **₹10 crore from about 15,000 guests**, with gifts of ₹1,000–₹5 lakh, **40 counters** (purpose not stated) and counting machines ([DT Next, 24 Aug 2022](https://www.dtnext.in/news/tamilnadu/mla-organises-moi-virunthu-collects-rs-10-crore)).
  - Moi virunthu is a crowd-funding feast, related to but not the same as the household wedding moi book. Cite it as evidence of culture and scale only.
  - Long-form coverage exists, headlines only: "'Moi virundhu': How Tamil Nadu's traditional crowd-funding feast evolved over the years" ([The Hindu, 25 Aug 2019, via Google News RSS](https://news.google.com/rss/search?q=moi+virunthu&hl=en-IN&gl=IN&ceid=IN:en)) and "Moi Virunthu: honour matters more than money" (New Indian Express, 22 Jul 2018, same RSS).
- **Wedding volume (CAIT estimates, headlines via Google News RSS)**
  - "India expects 48 lakh weddings in the next two months; may generate ₹6 lakh crore" (CNBC TV18, 3 Nov 2024).
  - "46 lakh weddings set to pump Rs 6.5 lakh crore into the Indian economy" (afaqs!, 21 Nov 2025).
  - "Upcoming wedding season likely to generate Rs 4.7 lakh cr business: CAIT" (ET Retail, 7 Nov 2026). No 2026 wedding count is in the headline.
  - "India To See 42 Lakh Weddings Till Mid-July" (Curly Tales, 13 Feb 2024).
  - "Delhi sees 40,000 weddings on Nov 23" (Business Standard, 23 Nov 2023).
  - All via [Google News RSS](https://news.google.com/rss/search?q=CAIT+wedding+season+46+lakh&hl=en-IN&gl=IN&ceid=IN:en).
  - Order of magnitude: **about 4–5 million weddings per peak season** (CAIT estimates). Single muhurat dates are very peaky.
- **Digital shagun is spreading** (headlines): "Kerala man goes viral for wearing Paytm QR code at daughter's wedding, invites guests to send digital 'shagun'" (Indian Express, 31 Oct 2025) and "From shagun to savings: how wedding registries are changing gifting" (Livemint, 11 Nov 2026), via [Google News RSS](https://news.google.com/rss/search?q=shagun+register+wedding&hl=en-IN&gl=IN&ceid=IN:en). This means a register must log UPI as well as envelopes.

**B. Search phrasing (Google suggest, gl=in, 2026-11-18)** ([endpoint](https://suggestqueries.google.com/complete/search?client=firefox&q=moi%20software&hl=en&gl=in))
- **Tamil shows the clearest software intent**
  - "moi software" completes to: "moi software free download", "moi software in madurai", "moi software download", "moi tech software", "moi collection software", "e moi software", "marriage moi software".
  - Tamil script "மொய்" completes to: "மொய் கவர்" (moi envelope), "மொய் பணம்", "மொய் விருந்து", "**மொய் டெக்**" (the Moitech brand).
- **Hindi/Hinglish shows the practice, not apps**
  - "shagun amount" completes to: "…5100", "…1100", "…11000", "…1001", "…7100", "…for marriage".
  - "shagun kitna" completes to: "shagun kitna dena chahiye". People want amount guidance, which is a reciprocity-lookup hook.
  - "shagun register" returns only itself plus a government scheme. "shagun diary" returns "shagun dairy". "shagun ka hisab", "lena dena register" and "shagun tracker" return **no suggestions**.
  - Hindi "न्योता" returns no register intent.
- **Gujarati and Marathi**
  - Gujarati "ચાંદલો" completes to "ચાંદલો કર્યો" ("did chandlo").
  - Marathi "आहेर" completes to "आहेर पाकीट कसे लिहावे" ("how to write the aaher envelope").
  - Neither shows app intent.
- **English:** "wedding gift tracker" completes to "…template google sheets", "…spreadsheet", "…template excel" and "…book". That is the diaspora/Western pattern, where people use spreadsheets.
- **"moi note" (gl=in)** completes to "moi note tamil" and "moi note app". "moi note app" completes to "moi app not working".
- **Pakistan (gl=pk):** "shadi salami" completes to "…envelope", "…card" and "shadi ki salami". This is the practice; no register/app intent.
- **Bangladesh (gl=bd, Bengali):** "বিয়ের উপহার" (wedding gift) completes to "…বই" (gift **book**), "…লেখার নিয়ম" (rules for writing the gift) and "…কার্ড লেখার নিয়ম". This is weak evidence of a book/record habit.
- **Nepal (gl=np):** "wedding gift record" completes to "wedding gift record book" and "wedding present record".
- **Diaspora:** "shagun tracker app" (gl=gb) and "shagun app" (gl=us) show no register intent.

**C. Revealed demand: installs and reviews (Google Play, fetched 2026-11-18)**
- **Moitech moi manager** (`com.moitecch.moimanager`): **10K+ installs, 3.2★ from 152 reviews**, updated 11 Oct 2026. Top reviews:
  - "paid moi cannot export pdf or excel" (3 Nov 2026).
  - "I'm not getting OTP here…" (2019, **34 helpful**).
  - ([Play](https://play.google.com/store/apps/details?id=com.moitecch.moimanager&hl=en_IN&gl=IN))
- **MOI SOFT** (`com.moisoft1.moisoft1`): **10K+, 4.5★ from 86 reviews**; appgoblin estimates 1.6K MAU. Its description, in Tamil, sells a service: moi typed by computer at your function, handwritten moi notes sorted by village, and invitation printing. Review: "Moi note print show only name and money i want show with place" (Aug 2026) ([Play](https://play.google.com/store/apps/details?id=com.moisoft1.moisoft1&hl=en_IN&gl=IN), [appgoblin](https://appgoblin.info/apps/com.moisoft1.moisoft1)).
- **Suruthi Moinote:** **1K+, 5.0★ from 80 reviews** (possibly solicited, since all are 5★ and generic). It uses OTP login and was last updated Sep 2025 ([Play](https://play.google.com/store/apps/details?id=com.suruthimoinote&hl=en_IN&gl=IN)). An earlier draft attributed ₹1,999–₹26,000 IAP prices to this app; they belong to similar finance apps shown on the same page, so they have been removed.
- **Hindi-belt and Gujarati apps all have ≤50 installs** (table in §3). Total Hindi-belt register installs are under about 200.

**D. Supply glut as a signal.** Round 1 noted 2026's wave of 0-rating shagun apps. Tonight's count is **17 register-type apps on Play and iOS** (see §3). Where a release date was seen (appgoblin/iTunes), most launched in 2025–26: Nyota iOS Mar 2026, Shagunly Jul 2026, Shagun Tracker Sep 2026, Chandlo Oct 2026, Moi Note Jul 2025, Kunpi Apr 2026. The exceptions are MOI SOFT (2023) and Moitech (reviews from 2019). Builders see the gap, but none has distribution yet ([iTunes search "shagun"](https://itunes.apple.com/search?term=shagun&country=in&entity=software&limit=12); Play search pages).

**Not reachable or not found**
- No Lemmy, HN or StackExchange threads were run; very low yield is expected for this cultural niche.
- Reddit and YouTube are blocked.

## 3. Competitors verified

**Reading the table**
- Installs are Play ranges as of 2026-11-18.
- "Login" is judged from the description text only, not the page chrome.
- Columns: App (developer) · Link · Installs · Rating · Price model · Account? · Updated · Biggest weakness.

**DIY register apps**

| App (dev) | Link | Installs | Rating | Price model | Account? | Updated | Biggest weakness |
|---|---|---|---|---|---|---|---|
| **Nyota – Digital Red Notebook** (TheNyota) | [Play](https://play.google.com/store/apps/details?id=app.thenyota.android&hl=en_IN&gl=IN) / [iOS 4★ (1 rating)](https://apps.apple.com/in/app/nyota-shagun-guest-manager/id6759826561) | 50+ | none | Free "for personal use — forever" ([site](https://nyota-web.pages.dev/)) | **Yes, phone-number login** | 16 Jun 2026 | Login plus guest-list sprawl; no traction; not updated for 5 months |
| **Chandlo: Shagun Gift Register** (Trinetra AI Labs Pvt Ltd, Dholka, Ahmedabad) | [Play](https://play.google.com/store/apps/details?id=com.trinetraailabs.chandlo&hl=en_IN&gl=IN) | 0+ | none (appgoblin: 0 ratings) | Free + ads | **No login**, offline, file backup | 11 Nov 2026 | Brand new. It already has our feature set: Save & next, typeahead, duplicate warning, cash/UPI/cheque, reminders ("They gave you ₹2,100…"), Gujarati/Hindi PDF |
| ShagunKhata (Asha Webtech) | [Play](https://play.google.com/store/apps/details?id=com.shagunkhata.ashawebtech&hl=en_IN&gl=IN) | 1+ | none | Free + Premium | **Google sign-in** (cloud) | 13 Oct 2026 | Account required |
| Shagun Book: Manage Nimantran (Kunpi Tech, Uttarakhand framing) | [Play](https://play.google.com/store/apps/details?id=com.kunpitech.shagunbook&hl=en_IN&gl=IN) | 10+ (appgoblin 38) | none | Free + ads (appgoblin: no IAP) | Cloud backup | 8 Apr 2026 | Abandoned since its April launch |
| Shagun Tracker (Ishan Negi) | [Play](https://play.google.com/store/apps/details?id=com.shaguntracker.app&hl=en_IN&gl=IN) / iOS 0 ratings | 10+ (appgoblin 20) | none | Free | No ("offline, private") | 26 Sep 2026 | Minimal |
| Shagunly (Piyush Grover), iOS only | [iTunes](https://itunes.apple.com/search?term=shagun&country=in&entity=software&limit=12) | n/a | 5★ (5) | Free | ? | 20 Oct 2026 | iOS only. Review: "Needed it for so long… Indians who almost monthly have an occasion" |
| Nodhpothi – Chandlo Book (Shilpesh Patel), iOS | [iTunes](https://itunes.apple.com/search?term=chandlo&country=in&entity=software&limit=12) | n/a | 5★ (1) | Free | ? | 4 Aug 2026 | Gujarati, iOS only |
| **Moi Note – மொய் நோட்டு** (Gunaseelan A.) | [Play](https://play.google.com/store/apps/details?id=com.dn.gift_tracker&hl=en_IN&gl=IN) | 100+ (appgoblin 242) | none | Free | **Account** (family-shared sync, offline at venue) | 15 Oct 2026 | Tamil. Feature-rich (gold in pavan, father's name + village, suggested return rounded to ₹501/₹1,001) but has no reach |
| Moi Gift Tracker (Jayapriya) | [Play](https://play.google.com/store/apps/details?id=com.jayapriya.moigifttracker&hl=en_IN&gl=IN) | 100+ | none | Ads; Premium removes them | **Google sign-in**, Drive | 3 Aug 2026 | Account |
| Moi Biller (Hemz Tech Studio) | [Play](https://play.google.com/store/apps/details?id=com.hemztechstudio.moibiller&hl=en_IN&gl=IN) | 10+ (24) | none | **IAP ₹399–₹599** (the app's own range) | **No registration** | 13 Nov 2026 | Tiny |
| MoiNoteBook App – Digital Note (Asaprogrammer) | [Play](https://play.google.com/store/apps/details?id=com.moibook.app&hl=en_IN&gl=IN) | 100+ | none | Free | Device storage, offline | 8 Oct 2026 | Tiny |
| Moi Note (EMSPVT) | [Play](https://play.google.com/store/apps/details?id=com.esoft.moinote&hl=en_IN&gl=IN) | 50+ | none | ? (own IAP not confirmed) | Cloud storage | 1 Sep 2026 | Thin description |
| Moi Note: Gift Tracker / "Moi Gift" (oodhwe) | [Play](https://play.google.com/store/apps/details?id=com.moigift.app&hl=en_IN&gl=IN) | 10+ | none | Free (prices on the page belong to the developer's other apps) | Offline, bilingual | 2 Nov 2026 | Tiny |
| Moi Note by Manavizha (Akmo Solutions) | [Play](https://play.google.com/store/apps/details?id=com.akmo.moi.manavizha&hl=en_IN&gl=IN) | 1+ | none | ? | ? ("simple, private Moi register") | 30 Oct 2026 | Brand new |
| Moi Note Entry (NM Infotech) | [Play](https://play.google.com/store/apps/details?id=com.nminfotech.moiapp&hl=en_IN&gl=IN) | 0+ | none | ? | ? | 11 Nov 2026 | Function management (MOI collection, expenses, payments, reports); brand new |

**Service-backed moi apps.** These are customer portals for paid on-site moi typing (a different class, and what Tier B competes with):

| App | Link | Installs | Rating | Model | Account? | Updated | Weakness |
|---|---|---|---|---|---|---|---|
| **Moitech** (Moitech.in; "functions run by a Moitech branch") | [Play](https://play.google.com/store/apps/details?id=com.moitecch.moimanager&hl=en_IN&gl=IN) | **10K+** | **3.2 (152)** | Service; no ads | **Truecaller / WhatsApp OTP** | 11 Oct 2026 | OTP failures; paid moi cannot be exported to PDF/Excel; tied to branch operators |
| **MOI SOFT** (Mahalakshmi M) | [Play](https://play.google.com/store/apps/details?id=com.moisoft1.moisoft1&hl=en_IN&gl=IN) | **10K+** | 4.5 (86) | Service (computer moi typing + printing) | Profile managed by admin by email | 9 Sep 2026 | The user cannot edit their own profile; prints lack place |
| Suruthi Moinote (Kirubakaran V); DIY or service is unclear | [Play](https://play.google.com/store/apps/details?id=com.suruthimoinote&hl=en_IN&gl=IN) | 1K+ | 5.0 (80) | Free (no own IAP confirmed) | **OTP** | 22 Sep 2025 | OTP issues ("Improve OTP send" in What's new); stale; generic description |

**False positives removed:** Moi Calendar (Finnish education app), Niota (options trading), Vyavahar Bhanu (book), Golden Gem "Gift Tracker" (present planner), and `com.app.chandlo` (a Gujarati wedding planner with 1.1K installs per appgoblin, not a register). Nyota on Android has no appgoblin page (404).

**Take-away**
- No app outside Tamil Nadu has more than 50 Play installs.
- The two 10K+ apps are service companions with login friction.
- A good free, no-login DIY app already exists for Gujarati/Hindi users (Chandlo, at 0 installs), so the gap is **distribution, not features**.

## 4. Feasibility

**Tier A (offline, no account)**
- **Storage:** Room/SQLite tables for Person (name, father/husband name, village/city, phone optional, relation tag), Event (type, date, host side), Entry (direction = received/given, cash/UPI/cheque/gold-grams/pavan/item, amount, recorder, timestamp).
- **Search:** FTS4/FTS5 over names, transliteration-tolerant (Latin ↔ Devanagari/Tamil/Gujarati).
- **Permissions:** none required.
  - Contacts import, if added, uses the system contact picker (`ACTION_PICK`) rather than `READ_CONTACTS`.
  - Export uses the Storage Access Framework (`ACTION_CREATE_DOCUMENT`) to write PDF/CSV, and the share sheet (`ACTION_SEND`) for WhatsApp.
  - PDF via `android.graphics.pdf.PdfDocument`, with an embedded Noto Sans Devanagari/Tamil/Gujarati font for Indic shaping.
  - Backup via an SAF file plus Android Auto Backup (≤25 MB).
- **Reminders:** "They gave ₹2,100 at your wedding" before an invited function uses WorkManager or AlarmManager (inexact alarms). No exact-alarm permission is needed.
- **Voice entry:** Android `SpeechRecognizer` / `RecognizerIntent`, Tamil/Hindi on-device where available.
- **Min SDK** 24–26, the same baseline as FeedBlock. The device-share figure is not sourced tonight; take it from Round 1 or the Android Studio distribution chart. Large-text "desk mode" keypad.
- **Fully offline;** works with the phone in flight mode at the venue.

**Tier B ("event code" multi-recorder sync, optional)**
- **Auth:** Firebase Anonymous Auth, no PII.
- **Joining:** the host creates `events/{eventId}` and gets a random 8–10-character code. A QR shows the code plus a join secret.
- **Recorders** (2–6 phones at the moi/shagun table) write `events/{id}/entries/{entryId}` with client-generated IDs, so offline writes are idempotent. Firestore offline persistence queues writes when the signal drops.
- **Host reads** live totals through a snapshot listener.
- **Security rules:** writes only if `request.auth.uid in get(/events/{id}).data.members`. Members are added by a callable-free flow: the joiner writes `joinRequests/{uid}` with the secret hash, and the rules compare it. After export the host deletes the event from the app (TTL needs Blaze). Data then lives on the host's phone only.
- **Spark free tier** ([Firestore pricing](https://cloud.google.com/firestore/pricing)): 50,000 reads/day, 20,000 writes/day, 20,000 deletes/day, 1 GiB stored, 10 GiB/month egress. Quotas reset at **midnight Pacific, about 13:30 IST**, so one Indian wedding evening falls within a single quota day.
- **Per-wedding math (my estimate)**
  - Inputs: 500 envelopes, 4 recorders plus 1 host viewer, listeners on all 5 devices.
  - Writes: about 500 entries plus about 20 meta writes, so **about 520 writes**.
  - Reads: each entry fans out to about 5 listeners (about 2,500), plus initial loads and reconnects (about 1,000), plus the rules `get()` on the event doc for each write (billed as a read, about 520). That makes **about 4,000 reads**.
  - Deletes: about 520.
- **Spark capacity:** reads cap first, at about **12 such weddings per day**. On a peak muhurat date, more than about 12 concurrent synced weddings means going to Blaze.
- **Blaze cost:** using the default-row rates on the pricing page ($0.03 per 100K reads, $0.09 per 100K writes, $0.01 per 100K deletes; regional rates vary), one wedding costs about $0.0012 + $0.00047 + $0.00005 ≈ **$0.0017**.
  - 1,000 synced weddings per day ≈ **$1.7/day**.
  - A whole season with 10,000 synced weddings ≈ **$17**.
  - Negligible. Set a budget alert and gate Tier B behind the paid unlock.
- **Server deletion:** on Spark, TTL deletes are not available (the pricing page lists TTL under "no free usage"). Deletion is therefore **host-triggered from the app** after export (a batch delete of about 520 docs, within the free 20K/day), plus a "delete my event" button. Automatic 30-day TTL only applies once the project is on Blaze, so do not promise it on Spark.
- **FCM is not needed**; listeners suffice while the app is open.

## 5. Play policy and legal risks
- **User Data / Data safety form.** Names, amounts and village are personal data of third parties (the guests). Tier A collects nothing; Tier B transmits event data to Firebase, so declare it and encrypt it in transit. Link: [Data safety](https://support.google.com/googleplay/android-developer/answer/10787469).
  - *Mitigation:* Tier A is default and on-device only; Tier B is opt-in, and the host deletes server data from the app after export.
- **Account deletion requirement.** This applies only if the app lets users create accounts ([Play account deletion](https://support.google.com/googleplay/android-developer/answer/13327111)).
  - *Mitigation:* anonymous auth, plus a "delete event from server" button and a web form.
- **Financial-features declaration** ([Play 13849271](https://support.google.com/googleplay/android-developer/answer/13849271)). A gift ledger is not lending, payments or investment. Answer "none" in the financial features declaration, and avoid words like "loan", "udhar" and "credit". The loan-app restrictions in Round 1 note 12 (contacts and photos permissions) would hurt if the app were miscategorised.
- **Repetitive content / spam** ([Play Policy Center](https://play.google/developer-content-policy/)). Separate "Moi", "Shagun" and "Chandlo" listings with the same app risk the "multiple apps with highly similar functionality" clause.
  - *Mitigation:* ship **one app** with localised store listings and titles per language, using Play custom store listings by country or language.
- **DPDP Act 2023 (India).** A household's personal or domestic use is exempt from DPDP. Tier B server storage makes the developer a processor or fiduciary for guest data. (General reading; the [DPDP Act text](https://www.meity.gov.in/data-protection-framework) was not fetched tonight.)
  - *Mitigation:* minimal fields and auto-delete.
- **Tax and cash (not verified tonight).** Wedding gifts are commonly reported as exempt from income tax, per the CAclubindia headline "Wedding Gifts Taxable in India? Parents Beware!" (27 May 2025, Google News RSS). Section 269ST limits cash receipts of ₹2 lakh or more from one person per event. The app should not give tax advice.
  - *Mitigation:* a "not tax advice" line, and optionally a "large cash" badge.
- **Ads.** AdMob banners on a desk-mode screen invite accidental taps. Keep ads off the entry screen (Play [Ads policy](https://support.google.com/googleplay/android-developer/answer/9857753), which covers disruptive and accidental-click ads).

## 6. Money

**Price anchors**
- **Moi Biller (₹399–₹599 per item)** is the only register app whose own IAP range could be confirmed. That is a listed price, not evidence of sales, and the app has 24 installs.
- Kunpi, MoiGift and Suruthi pages show higher ranges, but those belong to the similar or more-by apps listed on the same pages. They are not used.
- Nyota is free "forever" for personal use, and Chandlo is free with ads.
- Round 1 consumer anchors: ₹49–299 lifetime; India IAP about $0.03 per download (Round 1 note 12).

**A paid service market exists in Tamil Nadu.** Moitech runs "branches" that operate the moi desk at functions, and MOI SOFT sells computer moi typing, sorting by village and invitation printing. Per-function fees were **not found** (moitech.in returned only 1.5 KB of text). This is the biggest open WTP question.

**Recommended model**
- **Free core:** unlimited entries for one family book, search, reciprocity, and PDF export with a small watermark. No ads on the entry screen; a banner on the history screen only.
- **Per wedding, one-time: ₹149–₹199 "Wedding Pack".** Multi-recorder event code (Tier B), unwatermarked numbered PDF/Excel, village/route-sorted invitation list (MOI SOFT users ask for place on prints), and 30-day sync.
- **Lifetime family book: ₹299–₹499.** All events, multi-year archive, backup reminders.
- **Operator/"munshi" licence: ₹999–₹1,999 per year (hypothesis, no anchor found).** For moi-writing operators and wedding halls, covering unlimited events and branded prints. This is the Tamil B2B wedge, justified only by the existence of paid moi-typing services (Moitech branches, MOI SOFT). Validate it by phone (§8).
- **Diaspora** (USD 2.99–4.99 lifetime) via iOS later; out of scope for Android v1.

**Realistic expectation**
- **Seasonal spikes:** Nov–Dec and Jan–Mar, plus Apr–Jul muhurats. Tamil moi virunthu concentrates in Aadi (Jul–Aug); the DT Next events were in July 2019 and August 2022.
- **Volume:** comparable DIY apps sit at 0–242 installs (Moi Note dn, 242 per appgoblin). The 10K+ apps have offline branch or service distribution. A realistic year-1 target via ASO in Tamil, Hindi and Gujarati is **1–5K installs**. Anything above that needs the operator or wedding-hall channel, where each operator puts the app in front of hundreds of families per season.
- **Revenue at 1–2% payers × ₹199 on 1–5K installs:** about ₹2K–₹20K in year 1. Operator licences are the only route to meaningful revenue.
- This is a niche, low-₹ app, not a primary earner.

## 7. MVP build plan (solo; about 3.5–4.5 weeks)
- **Week 1 – Data and entry**
  - Room schema; desk-mode entry (large keypad, Save & next, typeahead, duplicate warning); cash/UPI/cheque/gold/item.
  - Event types localised: shaadi, sagai, namkaran, griha pravesh; Tamil kaathu kuthu, valaikaapu, manjal neerattu; Gujarati janoi, simant.
- **Week 2 – Reciprocity and search**
  - Person ledger (gave/received/balance) and "suggested return" with traditional rounding (₹501/₹1,001/₹1,100/₹2,100/₹5,100, matching suggest phrasing).
  - Transliteration search; reminders before an invited function.
- **Week 3 – Export and backup**
  - Numbered PDF (A–Z, by village/route) with Indic fonts; CSV/Excel; WhatsApp summary; SAF backup/restore; Play Billing (Wedding Pack + Lifetime).
- **Week 4 – Tier B event code**
  - Anonymous auth, QR join, rules, offline queue, live totals, server delete. Robolectric tests for ledger maths and rules emulator tests.
- **+0.5 week – Listings**
  - Localised listings with Tamil, Hindi and Gujarati screenshots ("மொய் நோட்டு", "शगुन रजिस्टर", "ચાંદલો નોંધ").
- **Reused from FeedBlock:** Play Billing flow, AdMob, the 78-language pipeline (the real moat here: Tamil, Gujarati, Marathi, Bengali, Nepali and Urdu terms for the custom), Robolectric setup and targetSdk 35 config.
- **Not reused:** the Accessibility, Usage access and overlay engines. **Fit is therefore lower than Round 1's 5.**

## 8. Weekend validation test
1. **Fake-door landing pages (Sat).** Two one-page sites (for example, static pages with a WhatsApp or Google-Form waitlist): Tamil "மொய் நோட்டு – offline Moi Note, 3 phones at one moi table" and Hindi "शगुन रजिस्टर – shagun diary, no login". Run ₹500 of Meta or Google search ads on each, geo-targeted to TN (Madurai, Pudukkottai, Thanjavur) vs UP/Bihar/Rajasthan, during the current Nov 2026 wedding season. **Metric:** click-to-waitlist rate per region. If Tamil beats Hindi by 2× or more, go Tamil-first. Play closed testing is not used for this, because custom listings, pre-registration and ads on a closed-testing app were not verified.
2. **Operator interviews (Sun):** call 5 moi-writing operators and wedding halls in Madurai and Pudukkottai. Find them through MOI SOFT's and Moitech's public contacts or local listings. Ask what a family pays per function, how many writers sit at a 500-guest moi table, and whether they would pay ₹999/yr for multi-phone sync and village-sorted prints. **Go signal:** at least 2 say yes at ₹999 or more.
3. **Family check:** WhatsApp poll in 3 family groups (North and Tamil): "Who keeps the shagun/moi notebook? Would you pay ₹149 for one wedding if 3 phones could record together?"
4. **Competitor watch:** recheck Chandlo (Trinetra) and Moi Note installs in 2 weeks. If either passes 1K, distribution is contested.

## 9. Key numbers
- **Market and incumbents:** about 4.6–4.8 million weddings per peak season (CAIT estimates, 2024–25 headlines). Tamil service-backed moi apps reach 10K+ installs (Moitech, 3.2★ from 152; MOI SOFT, 4.5★ from 86). Every Hindi or Gujarati register app has ≤50 installs, including a no-login clone of our concept (Chandlo, Oct 2026).
- **Willingness to pay:** the only confirmed price is Moi Biller's ₹399–₹599 IAP; all other DIY apps are free. No per-function service fee was found.
- **Tier B cost:** about 4,000 reads (including rules `get()` calls) and 520 writes per 500-guest synced wedding. Spark covers about 12 synced weddings per day; Blaze costs about $0.0017 per wedding.

## 10. Re-score (Total = 1.5·P + 1.5·G + R + W + B + F)

| Dim | R1 | R2 | Justification |
|---|---|---|---|
| Pain (P) | 3 | 3 | The social stakes are real (₹ crore-scale moi culture, a Tribune feature, Moitech's 152 reviews), but the paper book is "good enough" for most and use is seasonal. |
| Gap (G) | 3 | **3** | Searched and verified. The longlist rule gives 4 for "only tiny or stale apps", but I hold at 3 because feature-complete free clones exist (Chandlo has no login and is free; Nyota is free "forever"), even though all are tiny (≤242 installs). The apps with reach (Moitech, MOI SOFT) are service-tied and have OTP/login and export friction, so a partial gap remains in Tamil. |
| Reach (R) | 3 | 3 | The practice spans India, Pakistan, Bangladesh, Nepal and the diaspora. App intent is visible only in Tamil search; Hindi search shows amount questions, not register-app intent. |
| WTP (W) | 3 | 3 | Held at 3, with a downside risk to 2. Paid moi-typing services exist in Tamil Nadu (Moitech branches, MOI SOFT) and a gift ledger carries high social stakes, but the only confirmed app price is Moi Biller's ₹399–₹599 (24 installs). The DIY incumbents are free. |
| Build (B) | 5 | **4** | Pure CRUD, PDF, Billing plus a small Firestore layer; 3.5–4.5 weeks. |
| Fit (F) | 5 | **4** | Reuses the Billing, AdMob and localisation pipeline but none of FeedBlock's engines. The 78-language localisation is the main asset. |
| **Total** | **25.0** | **23.0** | 4.5 + 4.5 + 3 + 3 + 4 + 4 |

**Change:** −2.0. Round 1's row read P3 G3 R3 W3 B5 F5 = 25.0. The drop comes from Build 5→4 (Tier B, Indic PDF shaping, transliteration search) and Fit 5→4 (no FeedBlock engines reused). The idea stays an alternate. It is best pursued as a Tamil-first moi app plus a Hindi/Gujarati shagun app (one APK) with an operator licence, rather than a generic North-Indian no-login diary.

## 11. Open questions
- **Per-function prices** for Moitech and MOI SOFT moi-typing services, and how many writers they use per table. This decides whether the B2B operator licence is real.
- **Whether Trinetra's Chandlo and Moi Note (dn) gain traction.** Their descriptions closely mirror this concept. If either belongs to a related builder, the competitor picture changes.
- **Play review distribution** beyond the top 3–4 shown: the share of OTP and login complaints in Moitech's 152 reviews. Play's review API was not reachable.
- **North-India demand that Google suggest misses.** Families may not search for apps at all, so discovery would be by word of mouth or WhatsApp. Test this with the fake-door ads.
- **App supply in Pakistan, Bangladesh and Nepal** (Play search) was not checked. Suggest shows the practice ("shadi salami", "বিয়ের উপহার বই") but no app intent.
- **The 2026 CAIT wedding count.** Only the ₹4.7 lakh crore headline was seen; the article was not opened.
- **The Tribune article body** is still unreachable, so it is cited from its snippet only.
