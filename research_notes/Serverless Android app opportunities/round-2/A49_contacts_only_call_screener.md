# A49 — Contacts-only ring / own-blocklist call screener (alternate L49)

Researcher notes, 18 Nov 2026, 05:43–06:15 IST. Sources were fetched tonight with curl/WebFetch: Stack Exchange API, Google suggest, AppGoblin, Google Play details/search HTML (gl=in/us), developer.android.com, Google support pages, Outlook Business (TRAI), plus 1 WebSearch. Android install figures come from AppGoblin estimates or the Play download band. Play reviews are the ones embedded in each details page (about 20 per app), not a random sample.

## 1. Verdict snapshot

**PIVOT: merge into S02 Scam Shield as its call module. Do not build it as a standalone app.**

- **The market is already built out.** The demand is real and proven by installs, but the exact spec already ships on Play:
  - free, no ads: KnownCalls, 199K installs (Play 100K+ band), 4.44★
  - ads: Easy Call Blocker, 642K installs (Play 500K+ band), 4.55★, no contacts permission
  - Calls Blacklist: 43.1M installs, 4.64★, contacts-only + whitelist + prefix rules + schedules
  - since Jul 2026, Aptora **"Contacts Only – Ring Blocker"** matches L49 almost word for word: no Contacts permission, no internet, repeat-caller bypass, one-time price.
- **India adds a legal wrinkle.** TRAI (10 Jul 2026) says 140-series calls may not be "tagged or filtered" except via the DND registry, and 1600-series calls may not be tagged, blocked or filtered at all. The "140xxx prefix rule" selling point is therefore risky, and a contacts-only filter must whitelist 1600.
- **Not dropped, because there is no hard blocker.** The code is about one week of work and fits S02's "family-configured parent phone" (allow-list ringing plus money-app friction), where no competitor combines both.

## 2. Demand evidence (≥3 independent kinds)

| Kind | Evidence | Number | Source / year |
|---|---|---|---|
| Q&A, unanswered | "How can I auto-send all calls (not in my contact list)… to Voice Mail without ringing?" Body: "Spam blockers do not block the new numbers people create… An unknown number is the bane of my existence" | 5,362 views, **0 answers**, score 2 | [android.SE 253436](https://android.stackexchange.com/questions/253436) (Oct 2023) |
| Q&A, same need | "How can I send incoming calls from unknown numbers directly to voicemail?" | 15,988 views, 1 answer | [android.SE 133071](https://android.stackexchange.com/questions/133071) (Dec 2015) |
| Q&A, the "call twice" bypass | "Block unknown callers at work, but let them through if they try again" | 6,338 views, 2 answers, score 16 | [android.SE 24492](https://android.stackexchange.com/questions/24492) (2012) |
| Q&A, prefix + whitelist | "Block all calls from area code unless in Contacts" | 20,528 views; [213014](https://android.stackexchange.com/questions/213014) "Block calls by area code but whitelist contacts" 724 views, 0 answers | [android.SE 172174](https://android.stackexchange.com/questions/172174) (2017), 2019 |
| Search phrasing (IN, en) | "only contacts can call" → "…me android", "…me samsung", "only saved contacts can call me", "android only contacts can call" | 10 suggestions | [suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=only%20contacts%20can%20call&hl=en&gl=in) (Nov 2026) |
| Search phrasing (IN) | "block calls not in contacts" → android / samsung / iphone 15/16; "block all unknown calls" → android / samsung / whatsapp; "silence unknown callers android" → samsung / motorola / oppo / xiaomi / redmi / **"not working"** / **"app"** | 10 each | [suggest 1](https://suggestqueries.google.com/complete/search?client=firefox&q=block%20calls%20not%20in%20contacts&hl=en&gl=in), [suggest 2](https://suggestqueries.google.com/complete/search?client=firefox&q=silence%20unknown%20callers%20android&hl=en&gl=in) |
| Search phrasing (India-specific) | "how to stop spam calls" → **in jio / airtel / vi / bsnl**, "permanently", "on android for free"; "140 series calls" → "how to block 140 series calls", "getting calls from 140" | 10 + 5 | [suggest 3](https://suggestqueries.google.com/complete/search?client=firefox&q=how%20to%20stop%20spam%20calls&hl=en&gl=in), [suggest 4](https://suggestqueries.google.com/complete/search?client=firefox&q=140%20series%20calls&hl=en&gl=in) (Nov 2026). "block calls from edtech" returns 0 suggestions |
| Revealed demand (installs) | Pure "contacts-only" apps have real installs. Calls Blacklist +24K installs/week | Easy Call Blocker 500K+ (641,593); KnownCalls 100K+ (199,165); Calls Blacklist 43.1M | Play pages, AppGoblin (Nov 2026) |
| Review pain (users switching) | KnownCalls: "I was getting 40+ time wasting calls a day"; "AT&T's ActiveArmor app barely blocks any calls"; "I believe that this app should be directly integrated into android." Easy Call Blocker: "ringing every 7 to 10 mins… installed this and immediately quieted everything" | ~20 embedded reviews each, mostly US | [Play KnownCalls](https://play.google.com/store/apps/details?id=com.felenasoft.callblocker), [Play Easy Call Blocker](https://play.google.com/store/apps/details?id=com.lifesoftwarelab.android.incomingcallcontrol) |
| India volume (party to the dispute) | Truecaller CEO: >5.1 crore (51M) calls from 140/1600 series go unanswered daily; Truecaller users block ~4 lakh 140-series and 1.25 lakh 1600-series calls/day; 7.4 crore manual blocks in 8 months; 5.25 lakh users flag them as spam daily | company figures, not verified | [Outlook Business, 11 Jul 2026](https://www.outlookbusiness.com/news/truecaller-ceo-says-525-lakh-people-flag-calls-from-1600-140-series-as-spam-everyday) |
| India edtech sales calls (Round 1) | Unacademy India iOS: 43/50 recent reviews 1–3★, 6 about sales calls ("will call you relentlessly… 3-4 calls every day"; "They will always call from different numbers hence cant even block them"); similar reviews at Adda247, StudyIQ, Testbook | Round 1 note 01 P1 | [Unacademy RSS](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1342565069/sortby=mostrecent/json) (Nov 2026) |

**Read:** the "rotating numbers defeat blacklists" pain is real (SE 253436, the Unacademy reviews, KnownCalls' own pitch), and a whitelist is the correct answer. That answer is already sold.

## 3. Competitors verified

AppGoblin / Play searches were run for "only contacts calls", "whitelist call blocker" and "silence unknown callers" (gl=in). **Many** direct competitors were found. Per-app permission lists (READ_CALL_LOG/READ_CONTACTS/INTERNET) were not pulled tonight; descriptions + Play data-safety labels used instead.

| App | Store link | Installs | Rating | Price model | Account? / permissions & data (Play data safety) | Last update | Biggest weakness / note |
|---|---|---|---|---|---|---|---|
| **Calls Blacklist – Call Blocker** (Enchan Li, KR) | [Play](https://play.google.com/store/apps/details?id=com.vladlee.easyblacklist) | 43.1M (Play 10M+) | 4.6★ (860,508; 37,113 1★) | Free + ads (AdMob) + IAP ₹59–₹299/item; ~$10K+/mo est. | **No** ("No account is required"). Data safety: "No data shared"; collects crash/diagnostics, app interactions, device IDs (analytics), optional email/user IDs ([Play data safety](https://play.google.com/store/apps/datasafety?id=com.vladlee.easyblacklist)) | 2026-11-14 | Already has: block not-in-contacts, whitelist, **prefix rules**, profiles (work/sleep), schedules, reject/ignore/mute, import/export, backup. Lacks: repeat-caller bypass (not in its description); has ads |
| **KnownCalls** (Felenasoft) | [Play](https://play.google.com/store/apps/details?id=com.felenasoft.callblocker) | 199K (100K+) | 4.44★ (2K) | Free, no ads, no IAP (AppGoblin: "In-App Purchases: No") | No; "No internet". **Data safety: "No data shared", "No data collected"** ([Play data safety](https://play.google.com/store/apps/datasafety?id=com.felenasoft.callblocker)) | 2026-10-28 | No tech support; reviews: "all the sudden keeps turning off", "it would be better if there was a way to manually add numbers to the whitelist, without receiving a call from the number first", "It would be a perfect app if the calls could be blocked from leaving voicemail" |
| **Easy Call Blocker** (Life Software Lab, KR) | [Play](https://play.google.com/store/apps/details?id=com.lifesoftwarelab.android.incomingcallcontrol) | 642K (500K+) | 4.55★ (3.9K) | Free + ads; AppGoblin says no IAP | No; "**No Contacts Access**". Data safety: shares approx. location, app interactions, device IDs for advertising/analytics ([Play data safety](https://play.google.com/store/apps/datasafety?id=com.lifesoftwarelab.android.incomingcallcontrol)) | 2026-10-27 | Single switch; reviews: "won't allow me to hang up or control the calls", wants WhatsApp support |
| **Contacts Only – Ring Blocker** (Aptora, US) | [Play](https://play.google.com/store/apps/details?id=com.aptora.contactsonly) | 116 (100+) | none yet | **Paid one-time** (price not captured) | No; no internet; "can't even read your contact list" | 2026-07-28 | **Exact L49 clone**, including "a repeat caller within a specified number of minutes rings through". Reviews: "Most of what this app does can already be achieved with the built-in Do Not Disturb option in Samsung's Phone app"; "still getting calls" |
| **CallBlocker Pro** (MortalApps, IN) | [Play](https://play.google.com/store/apps/details?id=com.callblockerpro.app) | 268 (100+) | n/a | IAP ₹199/item (own listing; other bands on the page belong to similar-app cards) | No; "No data collection" (description) | 2026-08-19 | Contacts + whitelist only, silent reject. Indian dev, tiny traction, so the India-pricing anchor is weak |
| **Silence unknown callers** (BaltiApps, IN, open source) | [AppGoblin](https://appgoblin.info/apps/baltiapps.callblock) | 7.3K | 4.51★ (45) | Free | No | 2026-09-23 | OSS reference implementation ([GitHub](https://github.com/BaltiApps/Silence-unknown-callers)) |
| **Call Blocker** (Backtracking Tech, IN) | [AppGoblin](https://appgoblin.info/apps/com.backtrackingtech.callblocker) | 104K | 4.11★ | Free | No | **2021-11-23 (stale)** | "Block all calls except Whitelist numbers" |
| Call Blocker – Caller ID (Applika, CH) | [AppGoblin](https://appgoblin.info/apps/com.cuiet.blockCalls) | 3.1M | 4.42★ | Ads + IAP | No | 2026-08-28 | Full dialer + caller ID |
| Truecaller | [Play](https://play.google.com/store/apps/details?id=com.truecaller) | 1.9B | 4.45★ (29.9M) | Ads 35% + IAP 65%; $1M+/mo est. | Phone-number sign-up (recall). Data safety declares collection of name, phone number, user IDs, **contacts (optional)**, SMS (optional), voice recordings (optional), installed apps, location; shares device IDs incl. for advertising ([Play data safety](https://play.google.com/store/apps/datasafety?id=com.truecaller)) | 2026-11-06 | Crowd database (uploads); India iOS 95/150 low reviews (ads 23–26, limits 29) [R1 note 15]; now restrained by TRAI on 140/1600 |
| Hiya | [AppGoblin](https://appgoblin.info/apps/com.webascender.callerid) | 18.1M | 3.89★ | IAP only, no ads | Likely (cloud) | 2026-11-05 | Cloud "global phone intelligence"; Call Screener / AI voice only in US/CA |
| Should I Answer? | [AppGoblin](https://appgoblin.info/apps/org.mistergroup.shouldianswer) | 2.3M | 4.06★ | Free + IAP | No; offline DB | 2026-07-30 | Crowd-rated DB, users report numbers; own allow/block lists too |
| Whoscall (Gogolook) | [AppGoblin](https://appgoblin.info/apps/gogolook.callgogolook2) | 75.5M | 4.25★ | Ads + IAP | Community | 2026-11-09 | Crowd DB, Asia-focused |
| Phone by Google | [AppGoblin](https://appgoblin.info/apps/com.google.android.dialer) | 6B | 4.5★ | Free | n/a | 2026-11-11 | See OS options below |
| NoMoRobo | — | not found on AppGoblin under `com.nomorobo.nomorobo` | — | US sub (recall, unverified) | — | — | US-only robocall DB; not relevant to India |
| "Calls Blacklist PRO", Yet Another Call Blocker, Samsung dialer | — | AppGoblin returned no data for the guessed package ids | — | — | — | — | not verified |

**Native OS options and why users still install apps:**

- **Android Modes / DND** (Settings > Modes > People): "Block or allow calls" plus "Allow repeat callers", which lets a call through if "the same person calls twice in **15 minutes**" — [Android Help](https://support.google.com/android/answer/9069335). Whether stock Modes offer a "contacts only" call filter is not stated on that page (the page only says "Block or allow calls"); from recall, AOSP/Pixel DND offers "Calls: from contacts / starred contacts", unverified tonight. If so, contacts-only + repeat bypass exists natively. But it is a *mode*: it also filters notifications, alarms and media per the mode settings, and settings "vary by phone". Aptora's reviewer says Samsung DND already covers it.
  - Inference: users don't find this. The suggest phrasings ("…not working", "…app") and the 642K-install single-switch app show it.
- **Pixel Call Screen:** automatic screening for "spam, possibly faked numbers, and first-time callers" runs only on Pixel in AU/CA/IE/UK/US. **India gets manual screening only, and only on Pixel 10/11 series.** No "block everyone not in contacts" option is documented — [Phone app Help](https://support.google.com/phoneapp/answer/9118387).
- **Samsung:** samsung.com/in support URL tried, 404; not verified tonight. One Play review (Aptora) says Samsung Phone + DND achieves it. Suggest shows "block calls not in contacts samsung" as a frequent query (unverified whether a native toggle exists).
- **iOS has a native "Silence Unknown Callers"** (recall; suggest lists iphone variants). Inference: Android users look for the iPhone feature, and KnownCalls reviewers say "should be directly integrated into android".

## 4. Feasibility

- **API:** `CallScreeningService` with role `RoleManager.ROLE_CALL_SCREENING` (role request API 29+). Manifest service needs `android.permission.BIND_SCREENING_SERVICE` — [CallScreeningService](https://developer.android.com/reference/android/telecom/CallScreeningService).
- **No READ_CONTACTS needed:**
  - "only calls which are not in the user's contacts are passed for screening, unless the CallScreeningService has been granted READ_CONTACTS". The OS does the contact allow-list. Easy Call Blocker and Aptora market exactly this.
  - Consequence: a **starred-only** mode (ring only favourites) is impossible without READ_CONTACTS. Delegate it to Android Modes, as Aptora does ("want only Favorites to ring? DND handles that").
- **No READ_CALL_LOG needed:**
  - **Recent outgoing:** "Telecom will bind… when there are new incoming and **outgoing** calls". The app sees outgoing calls to non-contacts via `getCallDirection()` and can store those numbers locally (e.g. 30 days) as a temporary allow-list.
  - **Repeat-caller bypass:** every unknown inbound call reaches the service, so it can keep its own timestamps and allow the 2nd call within N minutes.
  - **Own blocked-call log:** kept in a local DB.
- **Constraints:**
  - Must answer within **5 s**, so all lookups stay in local Room/memory.
  - Only `tel:` calls are screened. Restricted/unknown-presentation (hidden) numbers are *not* passed (same doc, per S02 notes), so the OS/dialer setting is needed for those.
  - **WhatsApp/VoIP calls are not screenable** (no API). Many Indian edtech/sales calls are cellular, but scam "digital arrest" calls are often WhatsApp (S02 notes; unverified).
  - `Call.Details` exposes only the handle, direction, verification status and times, so there is no caller name.
- **Responses:** disallow, reject, silence, skip call log, skip notification ([CallResponse.Builder](https://developer.android.com/reference/android/telecom/CallScreeningService.CallResponse.Builder)). Rejected calls may go to carrier voicemail (Calls Blacklist: "Blocked callers may still reach voicemail, which is handled by your carrier"). Indian voicemail usage is likely low (inference).
- **Single role holder:** only one app is bound. A user with Truecaller, Calls Blacklist or a dialer-integrated blocker must switch. This is the main adoption friction in India, where Truecaller has 1.9B installs worldwide.
- **minSdk 29** ≈ 96.6% of devices (apilevels.com via S02). Offline: 100%, no INTERNET permission needed.
- **Permissions:** role only, plus POST_NOTIFICATIONS. Optional FGS is not needed, because the service is bound on demand.

## 5. Play policy & legal risks

| Risk | Official / primary link | Mitigation |
|---|---|---|
| SMS/Call Log groups restricted to default handlers + exceptions (incl. "Caller ID, spam detection, and/or spam blocking") | [Play 10208820](https://support.google.com/googleplay/android-developer/answer/10208820) | Request **no** READ_CALL_LOG / READ_CONTACTS; the role alone needs no declaration (no page found requiring one; confirm in Console) |
| Contacts permission tightening (third-party report: 27 Jan 2027) | R1 note 07 (not verified tonight) | Not affected; no Contacts permission |
| **TRAI 10 Jul 2026: "Any tagging or filtering of calls from 140 series numbers is not allowed except for blocking on the DND registry"; "any tagging, blocking or filtering of the calls originating from 1600 series numbers is not permitted"** | [Outlook Business / PTI, 10 Jul 2026](https://www.outlookbusiness.com/news/phone-calls-from-1600-number-series-cannot-be-blocked-dnd-app-can-block-calls-from-140-series-trai); TRAI PR 11/2025 PDF unreachable (ECONNREFUSED) | **Don't ship a "block 140" preset or label 140 as spam.** For 140, deep-link to the TRAI DND app / 1909. **Always allow 1600-series** by default (bank/govt service calls; missing them is also user harm). Wording: "rings only your contacts", never "spam blocker". Legal force on apps (vs telcos) is unclear, so treat it as a reputational/regulatory risk, not a confirmed ban |
| Emergency/legit calls blocked (school, hospital, courier OTP calls) | Aptora's own disclaimer | Repeat-caller bypass, "recent outgoing" allow-list, temporary "expecting a call" 2-hour open window, digest notification of silenced calls |
| Repetitive content if shipped beside S02/FeedBlock | [Play 9899034](https://support.google.com/googleplay/android-developer/answer/9899034) | Another reason to merge into S02 rather than ship a sibling |
| Stalkerware (if a child configures a parent's phone) | [Play 9888380](https://support.google.com/googleplay/android-developer/answer/9888380) | On-device only, nothing transmitted, visible notification (same as S02) |

## 6. Money

- **Price anchors (India, Play IAP bands):**
  - Calls Blacklist ₹59–₹299 per item (plus ads; ~$10K+/mo est. on 43M installs)
  - CallBlocker Pro ₹199/item (268 installs, so the anchor is unproven)
  - KnownCalls and Easy Call Blocker: free, no IAP per AppGoblin (Easy Call Blocker monetises with ads)
  - Caution: Play details pages also embed price bands of "similar apps" cards; only the band in each app's own block was kept
  - Aptora paid upfront (price not captured)
- **Global:** Hiya is IAP-only at <$10K/mo est. (AppGoblin). Truecaller earns $1M+/mo (ads + Premium).
- **Realistic expectation:** for a standalone, near zero. KnownCalls gives the core free with no ads, and Calls Blacklist gives a superset free with ads. Aptora's paid clone has 116 installs in 4 months. That is the strongest negative data point, though their store listing quality was not evaluated.
- **Inside S02:** contacts-only ringing becomes a free headline feature ("unknown callers don't ring") that pulls installs. The paid "Family Pro" one-time (₹199–₹299 IN anchor per S02) monetises the money-app friction.

## 7. MVP build plan (as S02 call module, solo dev)

- **Week 1 (≈5 days):**
  - role request + `CallScreeningService`
  - modes: Silence / Reject / Off
  - repeat-caller bypass (N calls in M minutes, default 2 in 3 min)
  - recent-outgoing allow-list (local, 30 days)
  - manual allow/block numbers and prefixes, with a default **1600 always-allow** rule and **no** 140 preset
  - "expecting a call" timer
  - local silenced-call digest notification + log
  - Robolectric tests for rule evaluation (pure Kotlin)
- **+2 days:**
  - setup wizard for role conflict ("Truecaller currently screens your calls; switch?")
  - deep links to the TRAI DND app / 1909 and to Android Modes for starred-only
  - 50-language strings
- **Reused from FeedBlock:** onboarding/permission flows, Compose settings, Play Billing, localisation pipeline, Robolectric harness, ASO. Not reused: the Accessibility/overlay engine (not needed here).

## 8. Weekend validation test

1. **Saturday AM, device truth (2 h):**
   - Build the throwaway module.
   - On a Jio and an Airtel SIM, test: (a) does Reject send the caller to "busy" or voicemail; (b) do outgoing calls to non-contacts reach `onScreenCall` (so recent-outgoing works); (c) what the role prompt shows when Truecaller holds the role; (d) Samsung One UI and Xiaomi HyperOS behaviour (OEM dialers).
2. **Saturday PM, native-alternative check (1 h):** on Samsung, Pixel and Xiaomi, can stock DND/Modes do "contacts + repeat callers" without silencing WhatsApp notifications? If yes on all three, the feature's value is mainly *discoverability*, which strengthens "feature inside S02", not standalone.
3. **Sunday, demand A/B inside S02's landing page:** two headlines, "Unknown callers don't ring on Papa's phone" vs "Bank apps pause during calls". ₹100 Meta/Google ads each, IN; measure the click → "notify me" rate. If the call headline wins by >1.5×, lead S02's listing with it.
4. **Optional:** ask 10 aspirants (edtech pain) whether "only contacts ring" is acceptable given OTP/delivery calls. Count the yes votes.

## 9. Key numbers

- Spec-identical apps exist: KnownCalls 199K (free, no ads), Easy Call Blocker 642K, Calls Blacklist 43.1M (+24K/wk). The paid clone Aptora Contacts Only has 116 installs since Jul 2026.
- SE demand: 5,362 views / 0 answers, plus 15,988 and 20,528-view siblings. India: 51M 140/1600-series calls unanswered per day (Truecaller claim). TRAI bars apps from filtering 140 (except via DND) and from blocking 1600.
- API: role only, no Contacts/Call-log permission, 5 s response, minSdk 29 ≈ 96.6%. WhatsApp calls are not screenable.

## 10. Re-score (1–5; Total = 1.5·P + 1.5·G + R + W + B + F)

Round 1 (L49): P4 G3 R5 W2 B3 F4 = **24.5**.

| Criterion | R1 | Now | Justification |
|---|---|---|---|
| Pain (P) | 4 | 4 | Daily spam/sales calls; rotating numbers defeat blacklists (SE 253436 "bane of my existence", Unacademy "different numbers hence cant even block", KnownCalls reviews "40+ calls a day") |
| Gap (G) | 3 | **1** | Searched: ≥6 direct whitelist apps incl. an exact clone (Aptora: no contacts perm, no internet, repeat-caller bypass, one-time price) + free/no-ads KnownCalls + Android Modes "repeat callers within 15 min" (contacts-only Modes filter = recall, unverified) |
| Reach (R) | 5 | 4 | Global + India, but India's heavy Truecaller base must give up the single screening role; WhatsApp calls out of reach |
| WTP (W) | 2 | **1** | Free no-ads equivalent; paid clone 116 installs in 4 months; IN anchors ₹59–₹299 IAP |
| Build (B) | 3 | **5** | ~1 week; role only, no restricted permissions, no server (verified in docs) |
| Fit (F) | 4 | 4 | Offline/no-signup brand fits; doesn't reuse FeedBlock's engine but trivial |
| **Total** | 24.5 | **21.5** | −3.0: G −3.0 (weighted), R −1, W −1, partly offset by B +2 |

As an **S02 module** it adds pain/reach to S02's headline at ~1 week cost; it does not change S02's G (2), because S02's gap is the money-app-friction + family-configured combination.

## 11. Open questions

- Does TRAI's 140/1600 direction legally bind Android apps (it targeted caller-ID apps like Truecaller), and does it cover a user's *own* contacts-only rule that incidentally rejects 140 calls? Primary TRAI text was not fetched (cms.trai.gov.in refused the connection).
- What is the Indian carrier behaviour on Reject (busy tone vs voicemail vs "switched off" message)? Do OEM dialers (Xiaomi, Samsung, Vivo) honour third-party screening reliably? Users report "keeps turning off", possibly OEM battery killers.
- Does Samsung One UI have a native "block calls not in contacts" toggle? Not fetched.
- Aptora's price and why it has failed to get traction (listing or price?).
- India spam-call survey data independent of Truecaller (LocalCircles etc.) was not found tonight.
- Share of Indian sales/scam calls over WhatsApp vs cellular, which caps the value of any CallScreeningService product.

### Merge decision (S02 vs standalone)
**Merge.** S02 already plans a CallScreeningService allow-list (S02 MVP week 3). Both compete for the single call-screening role on the same phone, so two apps from one developer would conflict and risk Play's repetitive-content policy. The standalone has no gap to sell.

S02's unique combination is allow-list ringing + money-app friction during any call + child-configured + offline. The A49 work becomes S02's "Calls" tab with the repeat-caller bypass, recent-outgoing allow-list, 1600 always-allow, and DND-registry deep link.

A separate student "edtech sales-call shield" isn't worth building. Contacts-only already solves it, and anything more (vendor lists) needs crowd data plus TRAI-sensitive tagging.
