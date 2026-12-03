# S12 Parent Care Loop (L14): dossier (Round 2)

Tier B. The elderly parent's phone writes a daily "I'm OK" and medicine-taken events to Firestore. The adult child's phone (India / NRI / US) alerts if something is missed. No own server.
Research window: 2026-11-18, 05:25–05:45 IST. Two WebSearch calls were used; both worked. Everything else was fetched directly. Labels used below: **[verified]** = read on the cited page tonight; **[snippet]** = search-result summary only; **[est]** = my arithmetic or estimate; **[knowledge]** = from prior knowledge, not re-fetched tonight.

**Answers to the §3 questions:**

| Q | Short answer | Detail |
|---|---|---|
| Q1 Watchdog reliability | WorkManager has a 15-min floor. Doze defers jobs. On Android 13+ the app drops to the Restricted bucket (1 job a day, no network) after 8 days without interaction. Xiaomi, Samsung, OnePlus and Huawei are rated worst at killing background apps. Fix: the "safety app" battery exemption is explicitly acceptable, active widgets are exempt from Restricted, and phones charging overnight are unrestricted. Expect about 1–2h alert latency (to validate). | §4c |
| Q2 FCM device-to-device | Not possible without a service-account OAuth key, which must never ship in an APK. On Spark the options are a caregiver-side poll plus a foreground-only listener. On Blaze, a scheduled Function sends FCM. | §4a, §4b, §4d |
| Q3 Spark math | About 860 (typical) to 1,700 (lean) families per free tier; reads bind. Blaze costs about $0.9–1.6 per 1,000 families a month (nam5 prices), about $14/month at 10K families. | §4e |
| Q4 DPDP May 2027 | Notice and consent from the parent, in their language. Security safeguards plus 1-year logs. Breach report to the Board within 72h. Erasure. Guardian consent for disabled persons. Penalty up to ₹250 crore. | §5 |
| Q5 Competitors | Haal Chaal now links an Android build (`com.familypulse.app`) that AppGoblin hasn't indexed. JEEVAN (MoSJE, 22 May 2026) is schemes, SOS, care homes and grievances, with no reported medicine or family check-in. Medisafe Medfriend alerts a friend on a missed dose (tier unknown; premium $2.99–9.99/mo). Snug Android has about 32K installs. | §3 |

---

## 1. Verdict snapshot

**KEEP, with a pivot.** Position it as "medicine + I'm OK for parents": Android-first, Indian languages, no account.

**Launch on Spark, as the brief prefers.** Alerts come from a caregiver-phone watchdog that has the battery-optimisation exemption and a home-screen widget, and alerts are labelled "best effort".

**Upgrade to Blaze plus one scheduled Cloud Function** at about 800–1,700 families, or as soon as there are paying users. It is still no own server, and costs about $1–1.5 per 1,000 families a month.

Why:
- Demand is no longer hypothetical. The Chinese "Are You Dead?" check-in app topped China's paid chart in Jan 2026 and set off a wave of clones.
- The plain "I'm OK" check-in is now crowded: Snug is free with SMS alerts and has about 32K Android installs. The open gap is the **combined dose-confirmation + check-in loop for parents, in Indian languages, on Android, with no account**.
- No hard blocker was found. The real risk is reliability on Xiaomi and Samsung phones, and it is manageable: a "safety app" is an explicitly acceptable use of the battery-optimisation exemption.

## 2. Demand evidence (5 independent kinds)

| Kind | Evidence | Number | Source / year |
|---|---|---|---|
| Viral consumer app | "Are You Dead?" (Sileme, sold abroad as Demumu). Users tap daily; after 2 missed check-ins, contacts get an email. It reached **#1 on Apple's paid chart in China**, then added a subscription of about 8 yuan (about $1). Context given: 17.8% of sampled Chinese households were one-person (2023); 150–200M people projected to live alone by 2030. | #1 paid, China | [Sixth Tone, 2026-01-13](https://www.sixthtone.com/news/1018076/China’s%20Viral%20New%20App%20Is%20a%20Safety%20Tool%20Called%20‘Are%20You%20Dead) [verified] |
| Tech-press / HN echo | 8 HN stories on the app, 12 Jan–19 Feb 2026, each 2–6 points (low points, but repeated). Slashdot also ran it ("53" in its listing). | 8 stories | [HN 46610625](https://news.ycombinator.com/item?id=46610625), [HN 46617985](https://news.ycombinator.com/item?id=46617985), [HN 47075242](https://news.ycombinator.com/item?id=47075242) [verified via Algolia]; [Slashdot](https://tech.slashdot.org/story/26/01/12/2318223/) [snippet] |
| Search demand (Google suggest, gl=in) | "daily check in app for" → "…for seniors", "…for people who live alone", "…for seniors uk". "are you dead app" → "…android", "…download apk", "…us", "…reddit". "app for elderly parents" → "app for tracking elderly parents", "best tracking app for elderly parents", "apps for caring for elderly parents". | 3 query families | [suggest: daily check in](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=daily%20check%20in%20app%20for), [suggest: are you dead](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=are%20you%20dead%20app), [suggest: elderly parents](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=app%20for%20elderly%20parents) [verified 2026-11-18] |
| Supply flood (developers chasing demand) | iOS US search for "daily check in alone": 14 results, 11 readable. Most launched or updated in 2026. Snug has 2,277 ratings (4.87); the rest have 0–112. iOS India search for "elderly parents check in" shows 10+ apps (StillHere, Parents are OK, QuietCheck, My Shravan, Family Pulse…), nearly all with 0–14 ratings. Android clones: the best ("Are You Dead? \| Lonely App") reached **~11K installs** in 10 months. | 20+ apps in 2026 | [iTunes US](https://itunes.apple.com/search?term=daily+check+in+alone&country=us&entity=software&limit=15), [iTunes IN](https://itunes.apple.com/search?term=elderly+parents+check+in&country=in&entity=software&limit=12), [AppGoblin](https://appgoblin.info/apps/com.dmitryslepov.areyoudead) [verified] |
| Community pain (from Round 1) | HN "How to manage phones and PCs for elderly parents?" had 278 points / 370 comments, including a DIY battery-level pinger. A 2026 HN "daily AI check-in call service for elderly parents" got pushback: "Why not just call your parents every day yourself?" | 278 pts / 370 c | [HN 40127400](https://news.ycombinator.com/item?id=40127400) (2024); [HN 47765799](https://news.ycombinator.com/item?id=47765799) (2026) [verified] |
| Population / incumbents (Round 1) | US: about 63M caregivers (AARP 2025, via summary). India 60+: about 164–173M (2026 estimates). Medisafe Android: 6.4M+ installs, but only about 50K MAU (estimate). | stats | [AARP](https://www.aarp.org/caregivingintheus2025), [ThePrint/NSO](https://theprint.in/india/indias-elderly-population-to-rise-41-over-next-decade-to-touch-194-mn-in-2031-govt-report/710476/), [AppGoblin Medisafe](https://appgoblin.info/apps/com.medisafe.android.client) |

Counter-signal: apart from Snug, the clones get almost no traction (most Android clones have <500 installs). Check-in alone is a commodity, so differentiation and distribution matter more than the core feature.

## 3. Competitors verified

| App | Store link | Installs / ratings | Rating | Price model | Account? | Last update | Biggest weakness |
|---|---|---|---|---|---|---|---|
| Snug Safety: Daily Check-In | [Play `snugsafety.com.snugsafety`](https://appgoblin.info/apps/snugsafety.com.snugsafety), [iOS](https://apps.apple.com/us/app/id1122758716), [site](https://www.snugsafe.com/) | **Android ~32K installs, 392 ratings, ~1.2K MAU (estimate)**; iOS US 2,277 ratings | 3.99 Android / 4.87 iOS | Free forever: 1 daily check-in, SMS alerts to contacts with last location. Dispatch: $12.50/mo or $149.99/yr (human dispatcher, up to 3 check-ins a day) | Yes; the loved one must "verify their phone number" (review: "Got a new phone and can't just log into my account") | Android 2026-10-08 | Self check-in only, no medicine, US-centric. The Android rating is notably weaker. Reviews: reminder "hard to notice", "free plan seems pretty basic", "unreliable" (3★/2★, 2026). 45/50 recent iOS reviews are 5★ ([reviews RSS](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1122758716/sortby=mostrecent/json)) |
| Demumu / "Are You Dead?" (Sileme) | [iOS](https://apps.apple.com/us/app/demumu-are-you-dead/id6745099872); Android version by "POPZ" per [SourceForge](https://sourceforge.net/app/demumu-are-you-dead/android/) | Not available; #1 paid in China in Jan 2026 | n/a | Paid at first, then about 8 yuan subscription ([Sixth Tone](https://www.sixthtone.com/news/1018076/China’s%20Viral%20New%20App%20Is%20a%20Safety%20Tool%20Called%20‘Are%20You%20Dead)) | Contacts added | Android 2026-01-26 | Email-only alert after 2 missed days. The morbid name is controversial. Not built for parents (elder version is only "planned") |
| Are You Dead? \| Lonely App (Only Nice Apps) | [AppGoblin](https://appgoblin.info/apps/com.dmitryslepov.areyoudead) | ~11K installs, 74 ratings, ~756 MAU estimate | 3.33 | Free, no ads, no IAP | ? | 2026-08-25 | "Mixed" rating. Alert only after 48h. No family-side app. AppGoblin flags it as "no longer live" (also flagged: the PT Gaya Hidup paid clone `ghb.app.silema` and "I'm OK – Safe Living Alone") |
| Other Android clones (Am I Dead?, Are You Dead by Naquadah, Apps Aces, "I'm OK – Safe Living Alone") | [amidead](https://appgoblin.info/apps/com.amidead.app), [iamok](https://appgoblin.info/apps/com.live.iamok), [appaces](https://appgoblin.info/apps/com.appaces.track.areyou.dead.app), [areyoudeadcheck](https://appgoblin.info/apps/com.areyoudeadcheck.app) | 389 / 463 / 258 / 99 installs, 0 ratings | — | Free (ads or none) | Mostly email contact | Jan–Nov 2026 | Tiny. Email/SMS alerts only. None has medicine features |
| Google Personal Safety (Safety Check) | [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.safetyhub) | 270K ratings (AppGoblin install count broken) | 4.06 | Free | Google account | 2026-11-10 | One-off timer ("I'm going for a walk"), not a recurring daily check. No medicine. No family dashboard |
| Haal Chaal (BridgeWell / Vishal Yadav) | [App Store IN](https://apps.apple.com/in/app/id6758404795); [haalchaal.me](https://haalchaal.me/) has a "Download on Play Store" link. [haalchaal.me/android](https://haalchaal.me/android) points to Play package `com.familypulse.app` [verified, raw HTML] | iOS 1 rating. **Android: not indexed by AppGoblin (404), so likely very new or tiny** | 5.0 iOS | Free (no pricing on site) | QR linking "without passwords"; Google Sign-In (iOS v1.0.1) | iOS 9 Mar 2026 | **Round 1's "iPhone-only" is now outdated: an Android build exists.** Closest feature set (I'm OK, SOS, women's safety, medicine reminders, QR family linking, offline-first, daily wellness history). Collects precise location. No traction visible |
| Medisafe (Medfriend) | [AppGoblin](https://appgoblin.info/apps/com.medisafe.android.client) | 6.4M+ installs, 250K ratings, ~50K MAU estimate | 3.81 Android | Freemium. US iOS IAPs: Monthly Premium $2.99–9.99; yearly $27.99–39.99 ([App Store](https://apps.apple.com/us/app/id573916946)). Round-1 reviews say >2 medicines is paywalled | Yes | 2026-09-15 | Medfriend sends a push to permitted caregivers on a missed dose ([AppGoblin](https://appgoblin.info/apps/com.medisafe.android.client)); a US review confirms the friend "gets alerted after awhile". But there is no "I'm OK" heartbeat, and the paywall plus forced account draw complaints ([Round 1: 02, 09, 15]). Whether Medfriend itself is free is unverified: neither the [medfriend page](https://app.medisafe.com/medfriend/) nor the listing says |
| Well-Check: Family Safety | [lookup](https://itunes.apple.com/lookup?id=6764582880&country=in) | iOS, 14 ratings | 5.0 | $5.99/mo (2 users), $7.99/mo (5) after a 3-day trial | ? | 2026-11-16 | iOS-only. GPS-heavy. Subscription only |
| My Shravan (GoodPals, India) | [lookup](https://itunes.apple.com/lookup?id=6780468917&country=in) | iOS, 0 ratings | — | Service, INR pricing (amount not shown) | Family account | 2026-08-24 | A human/AI care-manager service with WhatsApp updates. iOS-listed. Not a simple app |
| QuietCheck | [lookup](https://itunes.apple.com/lookup?id=6794965424&country=in) | iOS, 0 ratings | — | Free | Invite code | 2026-08-04 | Passive "no news is good news" home-screen widget, 6/12/24h threshold. iOS-only. Good UX idea to copy |
| Near Ones / Pillo (Round 1 price signals) | [Round 1: 13 P10, 02] | — | — | ₹499/mo AI companion check-ins; Pillo ₹199/mo | — | — | Expensive subscriptions |
| JEEVAN (Joint Elderly Empowerment & Virtual Assistance Network), Ministry of Social Justice & Empowerment | Launched 22 May 2026 by Dr Virendra Kumar ([NewsOnAir](https://newsonair.gov.in/union-minister-dr-virendra-kumar-launches-jeevan-mobile-application-for-senior-citizens/)) [verified]. Store listing not found: an iTunes India "jeevan" search shows only JeevanPramaan and matrimony apps ([search](https://itunes.apple.com/search?term=jeevan&country=in&entity=software&limit=10)) | unknown | — | Free (govt) | unknown | — | Features: scheme and welfare info, emergency help, elder-care home details, accessibility ([NewsOnAir](https://newsonair.gov.in/union-minister-dr-virendra-kumar-launches-jeevan-mobile-application-for-senior-citizens/)); plus an SOS panic button, grievance reporting, and district caregiver listings via the SHATAYU dashboard ([Outlook Money](https://www.outlookmoney.com/retirement/jeevan-and-shatayu-apps-launched-for-geriatric-care-how-elderly-can-benefit), [Devdiscourse](https://www.devdiscourse.com/article/headlines/3918067-minister-virendra-kumar-launches-jeevan-app-shatayu-dashboard-for-senior-citizens)) [snippet]. **No medicine reminders or family check-in loop reported.** It is a complement (SOS, schemes), not a competitor. Opportunity: link to JEEVAN or the national Elderline helpline (14567 [knowledge]) from the SOS screen |

**Gap read:**
- No Android app with traction offers all four of: parent-side medicine confirmation + daily OK + a caregiver dashboard/widget + Indian languages without an account.
- Haal Chaal has that feature set and now links an Android build, but shows no visible traction.
- Snug (about 32K Android installs, 3.99★) is the free incumbent for the plain check-in. Medisafe (6.4M) covers missed-dose alerts behind an account and paywall.
- All of these Android incumbents are modest, but they cover the core pieces separately, so G = 2. Sensitivity: G = 3 if Snug's 3.99★ Android reviews show reliability gaps (Play reviews were unreachable). That would give a total of 24.5.

## 4. Feasibility

### 4a. Can a device send FCM to another device without server credentials? No.
- The FCM HTTP v1 send API needs `Authorization: Bearer <OAuth2 token>`. The token is minted from a service-account private key with scope `https://www.googleapis.com/auth/firebase.messaging`. Service accounts are for "your app server or trusted environment", and keys "should be [handled] with extreme care due to the risk of exposing your credentials" ([auth-server](https://firebase.google.com/docs/cloud-messaging/auth-server), [send v1](https://firebase.google.com/docs/cloud-messaging/send/v1-api)) [verified].
- Shipping that key in an APK would hand every user admin-level send rights, and likely broader project access through the service account [est]. Not acceptable.
- The legacy "server key" API was shut down in 2024 [knowledge; the shutdown date was not on the pages fetched].
- FCM itself is free on both Spark and Blaze ([Firebase pricing](https://firebase.google.com/pricing)) [verified].
- **Conclusion:** device-to-device push needs Cloud Functions. Cloud Functions is "Not applicable" on Spark and only available on Blaze (2M invocations/month free) ([Firebase pricing](https://firebase.google.com/pricing)) [verified].

### 4b. Spark-only alternatives (no Functions)
1. **Firestore snapshot listener on the caregiver phone.** It is instant, but only while the app process is alive (foreground). Do not run a foreground service just to stay alive: Android docs say "Don't start a foreground service just to prevent the system from determining that your app is idle" ([Doze/Standby](https://developer.android.com/training/monitoring-device-state/doze-standby)) [verified]. Use it only for the live dashboard.
2. **Caregiver-side WorkManager watchdog.** A periodic job reads the family's status doc and raises a local notification if `lastOk` or a dose is overdue. **Key design truth:** the dead-man's switch *must* run off the parent's device, because a phone that is dead, lost or switched off cannot report its own silence.
3. **Parent-side escalation.** The parent phone uses `setAlarmClock()`, which fires normally in Doze ([Doze](https://developer.android.com/training/monitoring-device-state/doze-standby)) [verified], to show an "Are you OK? / Took medicine?" prompt. It can retry before the deadline. It cannot silently SMS the family: `SEND_SMS` is a restricted permission ([Play sensitive permissions](https://support.google.com/googleplay/android-developer/answer/16558241)) [verified that SMS is listed]. Use a WhatsApp/SMS share intent as a one-tap manual path.

### 4c. Watchdog reliability (caregiver phone) [all verified on developer.android.com]
- **15-minute floor:** "The minimum repeat interval that can be defined is 15 minutes", and timing depends on constraints and system optimisations ([define work](https://developer.android.com/develop/background-work/background-tasks/persistent/getting-started/define-work)).
- **Doze:** network is suspended, and JobScheduler/WorkManager tasks don't run outside maintenance windows. Windows "less frequently" over time. While-idle alarms are limited to once per 9 min per app, or 7/hour ([Doze](https://developer.android.com/training/monitoring-device-state/doze-standby), [power details](https://developer.android.com/topic/performance/power/power-details)).
- **Standby buckets (the real killer):**

  | Bucket | Jobs | Network |
  |---|---|---|
  | Working set | 10 min per 4h | — |
  | Frequent | 10 min per 12h | — |
  | Rare | 10 min per 24h | **disabled** |
  | Restricted | once per day for 10 min | disabled |

  On **Android 13+ an app enters Restricted after 8 days without user interaction** ([App Standby](https://developer.android.com/topic/performance/appstandby), [power details](https://developer.android.com/topic/performance/power/power-details)). A caregiver who stops opening the app during calm weeks loses the watchdog exactly when it matters.
- **Charging:** no job limits (except Restricted), and no network or FCM restrictions ([power details](https://developer.android.com/topic/performance/power/power-details)). Most caregiver phones charge overnight, which helps NRI caregivers whose night is the parent's morning [est].
- **Mitigations available:**
  - (i) Doze-exempt apps are also exempt from App Standby bucket restrictions. "Safety app: apps that keep their users and their families safe" is listed as an **acceptable** use of `ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`. Play otherwise prohibits it "unless the core function of the app is adversely affected" ([Doze/Standby](https://developer.android.com/training/monitoring-device-state/doze-standby)) [verified].
  - (ii) **Apps with active widgets** and apps the user sets to "unrestricted" are exempt from the Restricted bucket ([App Standby](https://developer.android.com/topic/performance/appstandby)) [verified]. So ship a home-screen status widget in the style of QuietCheck.
  - (iii) A daily digest notification the caregiver taps moves the app to the Active bucket.
- **OEM killers:** dontkillmyapp scores Huawei, Xiaomi, OnePlus and Samsung 5/5 (worst); Oppo 4; Vivo and realme 3; Pixel/AOSP 0 ([dontkillmyapp](https://dontkillmyapp.com/)) [verified, undated]. India's top brands are in the bad half, so onboarding must walk users through OEM "autostart / no restrictions" settings, the same playbook as FeedBlock's Accessibility survival.
- **Realistic service level:** with the exemption plus a widget, expect alerts within about 1–2h of a missed window [est, to validate in the weekend test]. Without them, alerts may be delayed by many hours or never fire. Show "watchdog last ran at hh:mm" in the UI and alert locally if the watchdog itself is stale.

### 4d. Design. Launch on Spark (brief-compliant); upgrade to Blaze with one scheduled Function
**Spark data model (1 write per event, 1 read per check):**
- `families/{id}` holds `members[]` (UIDs), the medicine schedule and check-in window. It rarely changes, so caregivers read it from the offline cache (`Source.CACHE`, no billed read).
- One `families/{id}/days/{yyyymmdd}` doc per day collects every event as a field or array update: OK tap, each dose, passive `lastActive`. It also carries a copy of `members[]`. Each event is **1 write**.
- Each watchdog check is **1 `get` of today's day doc**, which is **1 read**. A missing doc is still billed 1 read, the per-query minimum ([pricing docs](https://firebase.google.com/docs/firestore/pricing)) [verified].
- The watchdog compares the day doc against the cached schedule locally.

**Security rules:**
- Check `request.auth.uid in resource.data.members` on the doc itself.
- Rules that call `get()`/`exists()` on other docs incur billed reads, because rule evaluation is billed ([Firestore pricing docs](https://firebase.google.com/docs/firestore/pricing)) [verified]. That is why `members[]` is copied into each day doc.

**Blaze upgrade (scheduled Function, still no own server):**
- The parent app also writes `nextDueAt` on the family doc, so each event becomes **2 writes**: day doc + family doc in one batch, which still counts as 2.
- A scheduled function runs every 15 min and queries `families where nextDueAt < now && !alerted`. It reads only overdue docs (minimum 1 read per query) and sends an FCM `RemoteNotification` to caregiver tokens. Those are delivered in Doze ([Doze](https://developer.android.com/training/monitoring-device-state/doze-standby)) [verified].
- Caregivers stop polling.
- **Cost of the function:** 2,880 invocations/month, inside the 2M free. Cloud Scheduler is $0.10/job/month after 3 free jobs per billing account [knowledge; the pricing page fetch returned no content].
- **Fallback:** the caregiver-side WorkManager check stays at a low frequency (e.g. every 6h) as a backup.
- **Identity:** anonymous Auth plus QR pairing (Auth free to 50K MAU, [pricing](https://firebase.google.com/pricing)). Add a recovery code or optional Google link, because Snug's #1 complaint was the new-phone login.
- **Offline:** Firestore offline persistence queues the parent's taps and syncs later. The parent's confirmations still show locally.
- **Passive heartbeat (optional):** a periodic worker reads the last screen-interaction time through `UsageStatsManager` (Usage access, reused from FeedBlock) and writes `lastActive` at most every 6h. No tap is needed, which covers parents who forget to press the button.
- **Medicine reminders:** use `setAlarmClock()`. Exact-alarm permission policy (`SCHEDULE_EXACT_ALARM` vs `USE_EXACT_ALARM`, the latter limited to alarm/calendar apps) was not re-fetched [knowledge].
- **minSdk:** 26 suggested (Firebase SDK floor not verified tonight).

### 4e. Spark → Blaze math [prices verified, usage modelled]
**Prices** ([firebase.google.com/pricing](https://firebase.google.com/pricing), [quotas](https://firebase.google.com/docs/firestore/quotas), [billing example](https://firebase.google.com/docs/firestore/billing-example)):
- Free per day: 50K reads, 20K writes, 20K deletes. Free total: 1 GiB storage, 10 GiB/month egress.
- Free quota resets "around midnight Pacific time", which is about 12:30–13:30 IST.
- Blaze rates are the **nam5 (North America multi-region) rates used in Firebase's own [billing example](https://firebase.google.com/docs/firestore/billing-example)**: $0.06 per 100K reads, $0.18 per 100K writes, $0.02 per 100K deletes, $0.18/GB storage.
- **asia-south1 (Mumbai) rates may differ and were not retrievable**: the cloud pricing page returned truncated content.

Accounting follows the 4d model: Spark is 1 write per event and 1 read per check; the Blaze Function variant is 2 writes per event.

| Scenario (per family per day) | Writes | Reads | Families on Spark (binding quota) | Blaze gross $ per 1,000 families / month (nam5) |
|---|---|---|---|---|
| Lean: 1 caregiver, hourly check (24) + 5 foreground reads; OK + 5 doses | 6 | 29 | **~1,700** (reads) | $0.88 |
| Typical: 2 caregivers hourly (48) + 10 foreground reads; OK + 5 doses + 4 passive pings | 10 | 58 | **~860** (reads) | $1.62 |
| Paranoid: 2 caregivers every 15 min (192) + 10 | 10 | 202 | **~250** (reads) | $4.21 |
| Blaze + scheduled Function: 10 events × 2 + 1 alert flag; ~12 foreground/overdue reads | 21 | ~12 | **n/a (Functions need Blaze)** | **~$1.4** |

- **Typical (Spark-style polling) at scale on Blaze:** about $14/month at 10K families and about $160/month at 100K families, after free tier [est].
- **Function variant at scale:** writes dominate, about $1.1 per 1,000 families. It is cheaper than polling once there are 2+ caregivers checking hourly, and far more reliable [est].
- **Storage:** about 2 KB per day-doc with 90-day TTL is about 180 KB per family, so 1 GiB holds about 5,800 families. TTL deletes are about 1 per family per day, well under 20K/day [est].
- **Egress:** under 1 MB per family per month, so not binding [est].

**When to move to Blaze:** at about 800 families (typical) to 1,700 (lean), since reads bind first. Or earlier, once anyone pays, because of the safety caveat below.

**Safety caveat:** the quotas page says the free tier resets "around midnight Pacific time", which is about 12:30–13:30 IST, but does not say what happens when it is exhausted. My inference: reads/writes fail until reset, so a quota overrun could blind the watchdog for the rest of an Indian morning [est, unverified]. Mitigation: monitor the Usage tab, cap passive pings, and switch to Blaze with budget alerts well before 70% of quota.

## 5. Play policy & legal risks

| Risk | Official link | Mitigation |
|---|---|---|
| Health apps declaration is mandatory for all apps (since 31 Aug 2024). Relevant categories: "Medication and Treatment Management" and "Healthcare Services and Management… assisting with care of the elderly" | [Play: Health apps declaration](https://support.google.com/googleplay/android-developer/answer/14738291) [verified] | Declare both. Not a regulated medical device: no diagnosis or fall-detection claims. Add a "Not an emergency service" disclaimer (as QuietCheck does) |
| Battery-optimisation exemption request | [Doze/Standby, acceptable use table](https://developer.android.com/training/monitoring-device-state/doze-standby) [verified] | Core safety function, which fits "Safety app = Acceptable". Explain it in onboarding and the listing |
| SMS / call-log restricted permissions | [Play sensitive permissions](https://support.google.com/googleplay/android-developer/answer/16558241) [verified] | Don't request them. Use share intents (WhatsApp/SMS) |
| Health Connect / body sensors (if steps are used as a heartbeat) | same page [verified] | Skip in v1. If added later: declaration, no ads use of the data |
| Exact alarms, full-screen intent (Android 14+) | Play/Android pages not re-fetched [knowledge] | Use `setAlarmClock()`, plus a high-importance notification channel. Verify policy before v1 |
| Background location (Haal Chaal and Snug collect location) | [Play sensitive permissions](https://support.google.com/googleplay/android-developer/answer/16558241) | No location in v1. Smaller DPDP surface and simpler Data safety form |
| **India DPDP Act + Rules 2025.** Rules notified 13/14 Nov 2025; consent managers from 13 Nov 2026; **substantive duties from 13 May 2027** | [DLA Piper India](https://www.dlapiperdataprotection.com/index.html?t=law&c=IN), [Wikipedia DPDP Act](https://en.wikipedia.org/wiki/Digital_Personal_Data_Protection_Act,_2023) [verified] | Duties that apply to this app (no small-business exemption found; health data is not a separate class under DPDP): see the list below this table |
| US: FTC Health Breach Notification Rule for consumer health apps | not fetched [knowledge] | Same breach runbook. No ad SDKs reading health events |

**DPDP duties and how to meet them:**
1. **Consent and notice:** notice and consent must come from **the parent (the data principal), not the child who installs it**. The notice must list the data and purpose, rights, how to complain to the Board, and a contact. It must be available in English or one of the 22 Eighth-Schedule languages. Show the consent screen on the parent's phone, in their language.
2. **Security safeguards:** encryption/masking, access controls, logs and monitoring, backups, and processor contracts. **Keep logs for 1 year.** Security failure carries the highest penalty: **₹250 crore**. Firestore encryption at rest, Security Rules and Google's DPA cover much of this. Logs on Blaze need Cloud Logging retention [est].
3. **Breach:** notify the Board "without delay", then a detailed report within 72h; notify each affected person.
4. **Erasure:** delete data on withdrawal or once the purpose is served. Provide a one-tap "delete family" option that removes all docs.
5. **Guardian consent:** guardian consent for persons with disabilities is relevant to dementia parents.
6. **Cross-border:** transfers allowed unless the destination is blacklisted. Choose asia-south1 for Indian families anyway.

## 6. Money

**Price anchors:**

| Region | Product | Price | Source |
|---|---|---|---|
| US | Snug Dispatch | $12.50/mo or $149.99/yr | [snugsafe.com](https://www.snugsafe.com/) |
| US | Snug base | free | [snugsafe.com](https://www.snugsafe.com/) |
| US | Well-Check | $5.99–7.99/mo | [lookup](https://itunes.apple.com/lookup?id=6764582880&country=in) |
| China | Demumu | about 8 yuan subscription | [Sixth Tone](https://www.sixthtone.com/news/1018076/China’s%20Viral%20New%20App%20Is%20a%20Safety%20Tool%20Called%20‘Are%20You%20Dead) |
| India | Near Ones | ₹499/mo | Round 1 [13] |
| India | Pillo | ₹199/mo | Round 1 [02] |
| — | Most Android clones | free | above |

**Recommended model:**
- **Free:** 1 parent, 2 caregivers, daily OK, **unlimited medicines** (attacks Medisafe's 2-med paywall).
- **"Family Pro":** about ₹149/mo or ₹999/yr, or **lifetime ₹1,499 / $24.99**. Covers multiple parents, the passive heartbeat, an escalation chain (sibling 2 if sibling 1 doesn't acknowledge), custom windows, a weekly PDF for the doctor, and voice reminders in Hindi and other languages.
- **Lifetime is safe:** marginal cloud cost is about $0.0016 per family per month, roughly $0.20 over 10 years [est].
- **No ads on the parent device** (elderly users plus safety context). An ad-free paid upgrade is fine on the caregiver side.

**Realistic expectation:** organic Play discovery is weak. Snug (check-ins counted "since 2016" per its site) has only about 32K Android installs and about 1.2K MAU (estimate). The best clone has about 11K installs and about 756 MAU in 10 months, and is now flagged not live. Revenue depends on NRI/WhatsApp-group word of mouth and on the US "caregiver" angle. A plausible first year is low thousands of families, with 3–5% paying, i.e. tens to low hundreds of dollars a month [est]. It is a credibility/brand product, not a jackpot.

## 7. MVP build plan (solo, about 5–6 weeks)

One APK with two modes: Parent and Caregiver. This avoids Play's repetitive-content issue.

1. **Week 1:**
   - Firebase project in asia-south1, anonymous Auth.
   - QR pairing (CameraX/ML Kit or a ZXing-style scanner) with a recovery code.
   - Data model and Security Rules, plus Firebase emulator tests.
2. **Week 2, Parent mode:**
   - One giant "I'm OK" button and a medicine list (free-text Indian brand names).
   - `setAlarmClock` reminders, a repeat-until-confirmed full-screen prompt, and the med name in the notification (a Medisafe complaint).
   - Offline persistence.
3. **Week 3, Caregiver mode:**
   - Status dashboard (live listener) and home-screen widget.
   - WorkManager hourly watchdog and battery-exemption onboarding with OEM guides (Xiaomi, Samsung, Vivo, Oppo, realme).
   - High-importance alert channel and a "watchdog last ran" indicator.
4. **Week 4:**
   - Blaze scheduled Function plus FCM alerts, built behind a flag and switched on at the upgrade threshold or for paying users; budget alerts.
   - Passive heartbeat via Usage access (FeedBlock code).
   - Play Billing (FeedBlock code).
5. **Week 5:**
   - Localisation (Hindi + 10 Indian languages + top 20 others via the 78-language pipeline). Large-type UI for the parent side.
   - Data safety form, Health declaration, DPDP notice/consent flow, delete-family option.
6. **Week 6:** field test on 4 OEMs, Robolectric/instrumented tests for the alarm and watchdog paths, store listing.

**Reused from FeedBlock:** Usage access engine, overlay/full-screen prompt UX, Play Billing, localisation pipeline, Robolectric setup, OEM battery-killer onboarding know-how.

**New work:** Firebase, QR pairing, Cloud Function (small TypeScript), widget.

## 8. Weekend validation test

1. **Saturday: reliability spike (decides the Spark vs Blaze question with data).**
   - Build a two-screen throwaway app. The caregiver side runs a 1h `PeriodicWorkRequest` that logs each run's timestamp to Firestore.
   - Install it on at least 3 phones: a Redmi/Xiaomi, a Samsung, and a Pixel or emulator. Run each with and without the battery exemption, plus a widget, and force Doze (`adb shell dumpsys deviceidle force-idle`) and `am set-inactive`.
   - Measure the maximum gap between runs over 36–48h.
   - Pass: with the exemption, max gap ≤2h on all OEMs. If it fails, the Blaze Function becomes mandatory (it is cheap anyway).
2. **Sunday: demand and price.**
   - One-page landing in English and Hindi: "Know Maa took her BP tablet. No account, works on any Android."
   - Waitlist form with a price choice: Free / ₹149 a month / ₹999 a year / ₹1,499 lifetime.
   - Post in 5 NRI/expat Facebook or WhatsApp groups and 1–2 caregiver forums.
   - Pass: ≥50 sign-ups from ≤1,000 visits, and ≥20% picking a paid option.
3. **Sunday evening:** re-run Google suggest in hi/ta/bn/te (gl=in) for "dawai yaad", "maa papa ki dawai", "buzurg check in". If any Play review feed becomes reachable, collect Snug and Medisafe Android 1–3★ complaints about missed alerts.

## 9. Key numbers

- **Spark capacity:** about 860 families (typical, hourly polling by 2 caregivers) to about 1,700 (lean). Reads are the binding quota.
- **Blaze cost (nam5 prices):** about $0.9–1.6 per 1,000 families a month, or about $1.4 with a scheduled Function and no polling. About $14/month at 10K families. FCM and Auth (to 50K MAU) are free.
- **Market signals:** "Are You Dead?" hit #1 paid in China (Jan 2026). Snug is free with SMS alerts: about 32K Android installs (3.99★) and 2,277 iOS ratings. The best Android clone has about 11K installs. Medisafe has 6.4M installs but only about 50K MAU.

## 10. Re-score (Total = 1.5·P + 1.5·G + R + W + B + F)

| Dim | Round 1 | Round 2 | Why |
|---|---|---|---|
| Pain (P) | 4 | 4 | The viral app plus 20+ clones confirm the anxiety. Still little first-person Android evidence |
| Lack of alternatives (G) | 3 | **2** | Search done. Snug is a free incumbent for the check-in on Android (32K installs, 3.99★); Medisafe covers missed-dose alerts; Haal Chaal links an Android build. The gap is narrow: the combined loop + Indian languages + no account. G=3 is possible if Snug's Android reviews show reliability gaps |
| Reach (R) | 3 | **4** | Global (living alone + caregivers, IN/NRI/US/CN). Google suggest shows "seniors" and "people who live alone" variants |
| Willingness to pay (W) | 4 | **3** | Paid tiers exist ($5.99–12.50/mo, ₹199–499/mo), but the free core is commoditised |
| Build speed (B) | 3 | 3 | Two-sided app, Function, OEM reliability testing. About 5–6 weeks |
| Fit (F) | 3 | **4** | Reuses Usage access, full-screen prompts, Billing, localisation and OEM-killer know-how |
| **Total** | **23.5** | **23.0** (−0.5) | Lower G is mostly offset by higher reach and fit |

## 11. Open questions

1. **Snug Android 1–3★ review themes** (3.99★ on Play vs 4.87★ on iOS: why?). Play reviews are blocked.
2. **JEEVAN app:** store listing, installs and languages. Features are known only from news summaries; no medicine or family loop reported.
3. **Medisafe Medfriend:** free or premium? Neither the landing page nor the listing says.
4. **Haal Chaal Android** (`com.familypulse.app`): installs, rating, release date. Not indexed by AppGoblin.
5. **Firestore asia-south1** per-unit prices (the cloud pricing page was truncated). Cloud Scheduler price was not re-verified.
6. **Real Doze maintenance-window spacing and watchdog latency** on Indian OEMs. Only the weekend spike can answer this.
7. **Policy pages** for exact alarms and full-screen intents (Android 14+) need a direct check before v1.
8. **Tier B fit:** resolved against the brief ("prefer Spark at launch; estimate when Blaze is needed"). The plan launches on Spark and gives the Blaze threshold and cost. Open: whether the coordinator wants Blaze from day 1 for safety reasons, at about $1–2/month at early scale.
9. **US FTC Health Breach Notification Rule** applicability: not checked tonight.
