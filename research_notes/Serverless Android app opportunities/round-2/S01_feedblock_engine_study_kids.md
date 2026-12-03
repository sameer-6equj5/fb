# S1 FeedBlock-engine family: ExamLock study mode (L01) + Kid Budget / Parent Lock (L38) + FeedBlock v2 roadmap (L00)

Round 2 deep dive, 2026-11-18 (data pulled 05:25-05:31 IST). Sources: AppGoblin pages (Android install/MAU estimates), iTunes Search + customer-review RSS (iOS, 150 most-recent reviews per app via pages 1-3), Google suggest endpoint, HN Algolia, Stack Exchange API, Play Console Help pages fetched directly, developer.android.com, Google For Families Help, Firestore pricing, dpdpa.com mirror of DPDP Act/Rules, and the FeedBlock source tree (/fsx/shamiul.sheikh/an). Google Play review text was not reachable (same as Round 1), so review evidence is iOS-only, and iOS-specific bypasses do not carry over to Android (flagged below).

**How to read the review counts:** "low" = 1-3 stars. Keyword counts are regex hits over low-star titles and bodies, not classified complaints. For example, "pin" also matches "opinion" and "delet" matches "I deleted it". Treat them as indicative only.

---

## 1. Verdict snapshot

**Keep, as two things, not one:**
- **(a) ExamLock** becomes a *mode inside FeedBlock* (a premium feature, not a new listing). FeedBlock already ships about 70% of it: Exam mode, Strict mode, and Monk mode with "Also allow". What is missing is a parent PIN, coaching-app presets and a weekly report a parent can read.
- **(b) Kid Budget** becomes a *separate listing, positioned only as parental control*. That is a pivot from "FeedBlock mode" to "distinct sibling app". Play's Accessibility policy allows blocking disable/uninstall only "through a parental control app". Any Tier B pairing that transmits child data triggers the isMonitoringTool / "exclusively designed and marketed for parents" rule, which a self-control app such as FeedBlock cannot meet.

No hard blocker found. The main risks are Play's review of Accessibility use for parental control, and DPDP child-data duties if anything goes to Firebase. The mitigation for both is to stay Tier A (no INTERNET on the child side) for v1.

---

## 2. Demand evidence (≥3 independent kinds)

### Takeaway
The demand is real and measurable for both halves:
- Parents search for Family Link alternatives and bypass fixes, and complain that limits do not hold.
- Indian students search for "app to lock apps while studying".
- The incumbents are huge, which proves reach but also shows competition.

There is still **no first-person Indian aspirant quote** about wanting a parent-locked study phone. That was the gap from Round 1 and it remains.

### Cited findings
**Kind 1: search demand (Google suggest, 2026-11-18)**
- India (en) completions for "study lock app": "study lock app download", "study app lock phone", "study time app lock", "study time phone lock app", "app to lock apps while studying", "app to lock apps while studying free", "is there an app to lock apps" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=study+lock+app&hl=en&gl=in)
- India completions for "app lock for study": "…free", "…study time", "app locker for studying", "app block for study", "best app lock for study", "phone lock app for studying", "best phone lock app for studying" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=app+lock+for+study&hl=en&gl=in)
- "exam mode app" (IN) returns only generic completions such as "test mode app". So "exam mode" is not the phrase people use; "study lock" and "lock apps while studying" are — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=exam+mode+app&hl=en&gl=in)
- US completions for "family link alternative": "family link alternatives for android", "…free", "…apps", "…reddit" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=family+link+alternative&hl=en&gl=us)
- Bypass queries: "how to bypass family link downtime android" (US) and "family link bypass downtime" (IN) — [suggest US](https://suggestqueries.google.com/complete/search?client=firefox&q=how+to+bypass+family+link&hl=en&gl=us), [suggest IN](https://suggestqueries.google.com/complete/search?client=firefox&q=family+link+bypass&hl=en&gl=in)
- Other India completions for "parental control app": "…for android free", "…mod apk", "…kya hai" (Hinglish). US completions for "screen time limit for kids app": "app to limit screen time for kids android", "…free" — [suggest IN](https://suggestqueries.google.com/complete/search?client=firefox&q=parental+control+app&hl=en&gl=in)
- Hindi query "padhai ke liye app lock" and Indonesian query "aplikasi blokir aplikasi belajar" returned **no completions**. Regional-language search demand is unproven.

**Kind 2: review complaints (iOS feeds, 150 most recent, regex counts)**
- **Qustodio Parental Control (parent app, US):** 131/150 low (2025-07 to 2026-11). Regex hits: 12 bypass, 45 price/subscription, 25 not-working.
  - "My kid bypassed it in 17 minutes" (1★, 2026-09-22).
  - "She's able to delete the app or somehow work around the restrictions. This is with the paid premium subscription" (2★, 2026-10-11).
  - [feed](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1501720596/sortby=mostrecent/json)
- **Google Family Link (US):** 106/150 low (2026-08 to 2026-11), 19 not-working hits.
  - "Even though both the tablet and the app on my phone say there's a 2 hour limit, my child is able to use the device all day" (1★, 2026-10-10).
  - "Kids google how to bypass the lock" (1★, 2026-10-23).
  - Many reviews are about the iOS parent app failing to open.
  - [feed](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1150085200/sortby=mostrecent/json)
- **Family Link (India):** 96/150 low, spanning 2022-06 to 2026-11 (an older window).
  - "Even with side loading blocked and enforced app limits children are able to use their Pixel phones too…" (2★, 2025-11-04). This is an Android-side complaint.
  - "Kids are able to bypass my down time setting from there phone" (1★, 2026-04-24).
  - [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1150085200/sortby=mostrecent/json)
- **YPT (India):** 81/150 low, 32 not-working and 10 allowed-apps hits. "ALLOWED APPS SECTION NOT WORKING… It works fine on android" (1★, 2026-09-10). So the YPT allow-list failure is iOS-specific and **not** an Android gap — [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1441909643/sortby=mostrecent/json)
- **AppBlock (US):** 74/150 low, 32 price hits. The bypasses quoted ("go to settings-Screen time… swipe it off") are iOS Screen Time mechanics and **do not transfer to Android** — [feed](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1515753232/sortby=mostrecent/json)
- **Regain: Study Timer (India, iOS-only listing):** 41/85 low, 13 price hits. "All my saved progress disappeared" after reinstall (1★, 2026-09-15) — [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=6756349667/sortby=mostrecent/json)
- **Stay Focused (iOS, small: 414 ratings):** IN 12/22 low, US 37/74 low. "Was Able to Delete… without having to enter the 64 character code" (1★, 2026-06-16, iOS) — [feed](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1658592224/sortby=mostrecent/json)
- **Kid-side ratings are not product-failure evidence.** They come from the restricted children: Family Link child app on Android 1.49★ (362K ratings), Qustodio kids app on Android 1.68★, Kids App Qustodio iOS 2.16★ (one kid writes "makes me feel like a prisoner"). Use the parent-side apps and the review text instead. The Family Link parent app is 4.52★ on 5.5M ratings — [AppGoblin parent](https://appgoblin.info/apps/com.google.android.apps.kids.familylink), [AppGoblin child](https://appgoblin.info/apps/com.google.android.apps.kids.familylinkhelper)

**Kind 3: forums and Q&A**
- HN "Parental controls aren't for parents": 451 pts / 456 comments (2026-01) — [HN 46464652](https://news.ycombinator.com/item?id=46464652). Android-specific asks in that thread:
  - "…you have to allow the Google app. And you have to allow it unrestricted time… the child is procrastinating by playing Pacman, Snake, that stupid Dino run game" (Family Link; the parent wants study-time limits for a child "below the age where we can trust they won't spend all day playing games when they need to study") — [comment 46465627](https://news.ycombinator.com/item?id=46465627)
  - "the Play Store cannot be limited… So the app limits are mostly useless, since you have to fully lock the phone" — [comment 46466337](https://news.ycombinator.com/item?id=46466337)
- HN "Ask HN: What is your policy regarding smartphones for your children?": 325 pts / 387 comments (2023-09) — [HN 37347657](https://news.ycombinator.com/item?id=37347657)
- HN "Parental controls? What parental controls?": 131 pts / 113 comments (2023-11) — [HN 38314224](https://news.ycombinator.com/item?id=38314224)
- android.SE Family Link threads (Round 1): about 103K combined views. Examples: 37,200 views on "forgotten password" ([250079](https://android.stackexchange.com/questions/250079)), 5,995 views on "Family Link always allow phone" ([242141](https://android.stackexchange.com/questions/242141)), 3,629 views on "Parental control impossible to uninstall on Samsung" ([249997](https://android.stackexchange.com/questions/249997)).
- Stack Exchange softwarerecs: "Android parental control with weekly time limits" (118 views, 1 answer, [90593](https://softwarerecs.stackexchange.com/questions/90593)); "Parental control: Allow a single app (restrict all other apps)" (57 views, 0 answers, [79160](https://softwarerecs.stackexchange.com/questions/79160)); Qustodio can't do "only x hours per day game-time" (308 views, 0 answers, [83381](https://softwarerecs.stackexchange.com/questions/83381)).
- Self-control side: ScrollGuard Show HN 690 pts / 305 comments (2025) — [HN 44923520](https://news.ycombinator.com/item?id=44923520). Lemmy "People want dumbphones" 437 pts / 444 comments — [lemmy](https://lemmy.world/post/15622770).

**Kind 4: incumbent scale (Android, AppGoblin estimates, crawled 2026-11)**
- Family Link parent app: 223.7M installs, 5.5M MAU, +623K/week — [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.kids.familylink)
- Stay Focused (INNOXAPPS, India): 6.3M installs, 187K MAU, "$10K+ monthly revenue est.", IAP 70% / ads 30%, +26K/week — [AppGoblin](https://appgoblin.info/apps/com.stayfocused)
- YPT: 7.8M installs, +57K/week — [AppGoblin](https://appgoblin.info/apps/com.pallo.passiontimerscoped)
- AppBlock: 11M installs, +52K/week — [AppGoblin](https://appgoblin.info/apps/cz.mobilesoft.appblock)
- These rates show tens of thousands of new installs a week in study/self-control blockers alone.

**Kind 5: audience (from Round 1, [01]/[07])**
- NEET about 22.8 lakh, JEE about 16 lakh, SSC CGL about 28 lakh applicants; UTBK 860,976 registrants in 2025 ([iNews](https://www.inews.id/news/nasional/utbk-snbt-2025-dimulai-hari-ini-860976-peserta-perebutkan-259564-kursi-ptn)). Figures as cited in 00_longlist L01 row.

### Inferences
- The **parent side has the stronger first-person pain**: bypass, limits not holding, price. It also has the higher willingness to pay (Qustodio sells at ₹2,270-4,050/yr).
- The **aspirant side has the clearer search phrasing** ("lock apps while studying") but the weaker pain evidence.
- ASO keyword for ExamLock: "study lock" or "lock apps while studying", not "exam mode".

### Gaps
- No Play review text (unreachable).
- No Indian first-person aspirant or parent quote asking for a parent-locked study phone.
- No Google Trends volumes.

---

## 3. Competitors verified

| App | Store link | Installs (Android) | Rating | Price model | Account needed? | Last update | Biggest weakness (evidence) |
|---|---|---|---|---|---|---|---|
| Google Family Link (parent) | [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.kids.familylink) | 223.7M; 5.5M MAU | 4.52 (parent app) | Free | **Yes**: the child needs a Google Account created/supervised via Family Link, and a parent device ([help](https://support.google.com/families/answer/7103340?hl=en)) | 2026-11-09 | "System apps can't have app limits"; Google app and Play Store can't be limited (HN 46465627/46466337); downtime locks the whole device except "Unlimited time apps" ([help](https://support.google.com/families/answer/7103340?hl=en)); limits not holding (US review 2026-10-10); no group budgets found (unverified) |
| Family Link child side | [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.kids.familylinkhelper) | 131.3M; 8.9M MAU | 1.49 (kid-rated) | Free | Yes | 2026-04-20 | Rated by restricted kids; not a product signal |
| Qustodio parent app | [AppGoblin](https://appgoblin.info/apps/com.qustodio.family.parental.control.app.screentime) | 10.4M; 446K MAU | 3.58 | Sub: ₹2,270/yr Basic, ₹4,050/yr Complete (India pricing page, 2026-11) ([Qustodio](https://www.qustodio.com/en/premium/)) | Yes (sign-up) | 2026-10-05 | Price (45/131 low iOS reviews hit price regex); kid bypasses; no per-group game budget ([SE 83381](https://softwarerecs.stackexchange.com/questions/83381)) |
| Qustodio kids app | [AppGoblin](https://appgoblin.info/apps/com.qustodio.qustodioapp) | 4M; 63K MAU | 1.68 (kid-rated) | (part of above) | Yes | 2026-10-28 | Kid-rated |
| Kids Place (kiosk launcher) | [AppGoblin](https://appgoblin.info/apps/com.kiddoware.kidsplace) | 7.5M; 476K MAU; $10K+/mo est. | 4.16 | Freemium (price not fetched) | unverified | 2026-11-06 | Not checked (no review text); launcher-based, so the kid can switch launcher unless locked (unverified) |
| FamiSafe | [AppGoblin](https://appgoblin.info/apps/com.wondershare.famisafe) | 9M; 118K MAU | 4.14 | Sub (price not fetched) | Yes (unverified) | 2026-11-06 | Not checked |
| Kidslox | [AppGoblin](https://appgoblin.info/apps/com.kidslox.app) | 3.4M; 96K MAU | 3.86 | Sub (not fetched) | Yes (unverified) | 2026-11-11 | Not checked |
| Stay Focused (INNOXAPPS, India) | [AppGoblin](https://appgoblin.info/apps/com.stayfocused) / [site](https://www.stayfocused.me/) | 6.3M; 187K MAU; $10K+/mo est. | 4.53 | Freemium + ads (IAP 70% / ad 30% est.); price **not found** | No account found (unverified) | 2026-11-07 | Self-control only: no parent PIN found on site (unverified). Has Reels/Shorts blocking, study profiles, Strict Mode, location blocking, Pomodoro with allowed apps. Site FAQ admits OEM battery killers stop it |
| AppBlock | [AppGoblin](https://appgoblin.info/apps/cz.mobilesoft.appblock) | 11M; 348K MAU | 4.67 | Freemium sub (price not found) | unverified | 2026-11-12 | Price complaints (iOS); Android weakness unverified |
| YPT (Yeolpumta) | [AppGoblin](https://appgoblin.info/apps/com.pallo.passiontimerscoped) | 7.8M; 172K MAU | 4.57 | Freemium | Yes (group features; unverified) | 2026-11-11 | Study timer plus groups, not a hard lock; timer bugs (32/81 low IN iOS). Allow-list bug is iOS-only |
| Forest | [AppGoblin](https://appgoblin.info/apps/cc.forestapp) | 49.8M; 835K MAU; $100K+/mo est. | 4.48 | Paid/IAP | No | 2026-11-13 | Gamified, not a hard block; UI redesign backlash ([01]) |
| ScrollGuard (L00 rival) | [AppGoblin](https://appgoblin.info/apps/com.luderapp.scrollguard) / [site](https://scrollguard.app/) | 209K; 18K MAU; <$10K/mo est. | 4.74 | Free core + Pro one-time lifetime | No | 2026-11-10 | Closed source, trust objection in HN thread; supports Instagram, YouTube, TikTok, Facebook, Reddit, LinkedIn, Snapchat |
| StayFree | [AppGoblin](https://appgoblin.info/apps/com.burockgames.timeclocker) | 20.5M; 557K MAU | 4.61 | Freemium | unverified | 2026-11-07 | Tracker more than locker (unverified) |
| YourHour (Mindefy, India) | [AppGoblin](https://appgoblin.info/apps/com.mindefy.phoneaddiction.mobilepe) | 4.5M; 45K MAU | 4.40 | Freemium | unverified | 2026-11-05 | Not checked |
| Lock Me Out | [AppGoblin](https://appgoblin.info/apps/com.teqtic.lockmeout) | 1M; 21K MAU | 4.53 | Freemium | No (unverified) | 2026-04-21 | Not checked |
| Digital Wellbeing (Google) | [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.wellbeing) | 11.1B (preinstalled) | 4.01 | Free | No | 2026-11-09 | Self-limits only; no parent lock, no feed-level blocking (from builder's FeedBlock premise; not re-verified) |

**Not found:**
- BoreMe has a Kota-targeted guide page ([boreme](https://boreme.pages.dev/kota-students-phone-distraction), updated 2026-05-24) but no Play package was located.
- Regain: an iOS-only listing was found (India, 496 ratings); no Android package was found.
- DigiPaws (open-source, F-Droid, named in the HN thread) has no AppGoblin page.
- iOS "StudyLock: Block Distractions" (0 ratings, 2026-11) shows new entrants are naming apps "study lock" ([iTunes](https://itunes.apple.com/search?term=study+lock&country=in&entity=software&limit=6)).

### What each incumbent lacks, for aspirants and parents (the brief's question)
- **Family Link:**
  - It needs a supervised child Google account and a parent device, which poorly fits shared or hand-me-down phones and older teens (inference).
  - System apps (Google app, Play Store) can't be limited, so time leaks through them (HN and help page).
  - It has per-app limits plus a device-wide daily limit, with no "games 1h total" group budget found (unverified; the help page shows only daily device limits and app limits).
  - Kids report bypasses on Pixel phones (IN review).
  - It has no feed-level blocking, e.g. "YouTube for lectures but no Shorts". That is FeedBlock's unique asset (inference from FeedBlock's design).
  - Note: since its supervision update, under-18s need parent approval to stop supervision ([help](https://support.google.com/families/answer/7106787?hl=en)). The "teen turns 13 and removes it" escape is gone.
- **Stay Focused:** self-control only, with no other-person PIN found. It has Reels/Shorts blocking and Strict Mode already, so FeedBlock competes on "search-only" feeds, no signup and a parent PIN.
- **Forest / YPT:** timers and gamification, not hard locks. Research cited in [01] (Down To Earth, Jan 2026) says gamified focus apps underperform simple friction.
- **Qustodio:** the price (₹2,270-4,050/yr in India) is roughly 10-20x the ₹99-299 lifetime anchor. It needs an account and is a cloud dashboard (DPDP fiduciary). It has no per-group game budget (SE 83381), and kids bypass it.

---

## 4. Feasibility

### Takeaway
ExamLock is a small increment on code that already exists. Kid Budget's "limits that actually hold" is achievable *within Play policy* only as a parental-control app using Accessibility plus Usage access plus overlay. True kiosk (lock task) needs device-owner provisioning, which ordinary parents cannot do. So v1 should promise "hard to bypass", not "impossible".

### What already exists in FeedBlock (checked in /fsx/shamiul.sheikh/an, 2026-11-18)
- **Exam mode:** exam name, date, study hours, days, block groups (social, short video, streaming, games), countdown, "YouTube stays open for lectures" (`res/values/strings*.xml` keys `exam_*`; `Schedule.kt`, `Guard.kt`).
- **Strict mode:** blocks can be added but not removed; 2-minute wait plus a typed phrase; "works inside FeedBlock only: Android's own Accessibility settings stay in your control" (`strict_*`).
- **Monk mode:** only calls and SMS, plus "Also allow" (e.g. Maps, payment, study app). "Settings, the home screen, the keyboard and emergency calls always work" (`zen_*`). This is already the whitelist engine ExamLock needs.
- **Engines:** AccessibilityService (feeds) and GuardService (Usage access + overlay, foreground service specialUse, polls the foreground app 2x/s).
- **Permissions:** INTERNET (AdMob), PACKAGE_USAGE_STATS, SYSTEM_ALERT_WINDOW, FOREGROUND_SERVICE(_SPECIAL_USE), RECEIVE_BOOT_COMPLETED, REQUEST_IGNORE_BATTERY_OPTIMIZATIONS.

### ExamLock deltas (inside FeedBlock)
1. **Parent PIN:** a second-person key, stored hashed (PBKDF2/Argon2) in app-private storage, gating FeedBlock's *own* settings, Strict-off and Exam edits. It must never block Android Settings or uninstall (policy below), consistent with the builder's existing decision.
   - Recovery: one-time recovery code shown at setup.
   - Optional offline one-time unlock: RFC 6238 TOTP with a secret shared via QR at setup, so the parent can use any authenticator app and no server is needed. Design idea; not tested.
2. **Coaching-app presets for "Also allow" during study hours.** Package names verified on AppGoblin, 2026-11-18:

   | App | Package | Installs | MAU |
   |---|---|---|---|
   | PW | `xyz.penpencil.physicswala` | 59.7M | 1.1M |
   | Unacademy | `com.unacademyapp` | 109.4M | 474K |
   | Testbook | `com.testbook.tbapp` | 54.7M | 599K |
   | Adda247 | `com.adda247.app` | 33.8M | 340K; $50K+/mo est. |
   | StudyIQ | `com.studyiq.android` | 15.5M | 233K |

   Sources: [PW](https://appgoblin.info/apps/xyz.penpencil.physicswala), [Unacademy](https://appgoblin.info/apps/com.unacademyapp), [Testbook](https://appgoblin.info/apps/com.testbook.tbapp), [Adda247](https://appgoblin.info/apps/com.adda247.app), [StudyIQ](https://appgoblin.info/apps/com.studyiq.android).

   Add UPI apps, the dialler and the calculator. PW alone adds about 208K installs/week, which shows the size of the "study app must stay open" constraint.
3. **Timetable sessions per weekday:** Schedule.kt exists, so this is an extension.
4. **Weekly report:**
   - Local, from UsageStatsManager: study-hours minutes, blocked attempts, top apps.
   - Rendered as a localised image and shared through the Android share sheet (e.g. to a parent on WhatsApp). User-initiated, so it meets Play's message-spam rule requiring the user to confirm content and recipient ([Play 9899034](https://support.google.com/googleplay/android-developer/answer/9899034?hl=en)). No server.

### Kid Budget (separate app) building blocks
- **App-group daily budgets** ("Games 1h total", "Social 30m"): `UsageStatsManager.queryEvents` to accumulate foreground time per group, enforced by the existing GuardService overlay (2x/s poll) and the Accessibility engine for in-app surfaces (Shorts and Reels inside otherwise-allowed YouTube).
- **Always-allowed apps:** dialler, SMS, torch, camera, maps, UPI. Family Link's "Unlimited time apps" exists, so the 2024 torch complaint may be stale ([help](https://support.google.com/families/answer/7103340?hl=en)). The differentiator is a sensible default allow-list plus a **searchable** block list (Round 1 complaint: "no way to search… 100s of blocked apps").
- **Anti-tamper:** the Accessibility service intercepts this app's App-info, uninstall and Accessibility-toggle screens and puts the parent PIN in front of them. Policy allows this only for a parental control app (section 5). Further options:
  - Device-admin uninstall protection: "To uninstall an existing device admin app, users need to first unregister the app as an administrator". The policy deprecation runs from Android 9: "some admin policies will be marked as deprecated when invoked by a device admin" ([developer.android.com device admin](https://developer.android.com/work/device-admin)). So device admin adds an extra unregister step, which the Accessibility PIN gate can cover. Which policies remain usable on API 35, and whether Play objects, is not verified.
  - **Lock task (true kiosk):** "Only apps that have been allowlisted by a device policy controller (DPC) can run when the system is in lock task mode"; available on Android 5.0+. **Screen pinning**, by contrast, lets "the person using the device… exit the mode whenever they want" ([developer.android.com lock task](https://developer.android.com/work/dpc/dedicated-devices/lock-task-mode)). Becoming a DPC/device owner needs provisioning (factory-reset QR or `adb dpm set-device-owner`), my understanding, not verified tonight. That suits an "advanced kiosk" option for a dedicated kid tablet, not mass use.
- **Offline:** everything is on-device. The parent unlocks in person with the PIN, or remotely by reading a TOTP code over a phone call. No account.
- **Device reach:** min SDK and Android version share were not fetched tonight (gap). FeedBlock already targets SDK 35. OEM background killers are the main reliability risk; Stay Focused's own FAQ lists app cleaners, battery saver and "Manufacturer-Imposed Restrictions" ([stayfocused.me](https://www.stayfocused.me/)).

### Tier B option: parent–child pairing (only if needed later)
- Design: Anonymous Auth on both phones, pairing by QR (child UID ↔ parent UID).
  - Firestore doc `families/{fid}/rules` (parent writes; the child listens with the offline cache).
  - `families/{fid}/daily/{date}` summary (child writes about 1 doc/day).
  - Unlock requests as small docs.
- No Cloud Functions on Spark, so no server-sent push. The child's listener is live only while its service runs, and the parent sees updates when the app is open (Round 1 [03] note: a device cannot send FCM to another without server credentials; unverified).
- Free quota (Spark): 50,000 reads/day, 20,000 writes/day, 20,000 deletes/day, 1 GiB ([Firestore pricing](https://cloud.google.com/firestore/pricing); [Firebase pricing via 11](https://firebase.google.com/pricing)).
- Math (my arithmetic): per family per day about 10 writes (summary + rule edits + unlocks) and about 30 reads gives about 2,000 families/day before the writes cap, and about 1,600 before the reads cap. So Spark breaks at roughly 1,500 daily-active families.
- Blaze above that: $0.03 per 100K reads and $0.09 per 100K writes (first price row on the pricing page; region not checked). 10,000 active families × 30 days ≈ 9M reads ($2.70) + 3M writes ($2.70) ≈ **$5-6/month** plus storage. Cost is trivial. The real cost of Tier B is policy and DPDP (section 5), not dollars.

---

## 5. Play policy and legal risks

| Risk | Official text (verbatim excerpts) | Mitigation |
|---|---|---|
| **Accessibility: blocking uninstall/disable** | The API cannot be used to "Change user settings without their permission or prevent the ability for users to disable or uninstall any app or service unless authorized by a parent or guardian through a parental control app or by authorized administrators through enterprise management software" ([Play permissions/APIs 9888170](https://support.google.com/googleplay/android-developer/answer/9888170?hl=en)) | **FeedBlock/ExamLock** keeps its rule: never block Settings or uninstall; the parent PIN gates only FeedBlock's own screens. **Kid Budget** may PIN-protect its uninstall/Accessibility screens *because* it is a parental control app. This is the strongest reason for a separate listing (my inference from the text) |
| Accessibility: disclosure | Non-accessibility-tool apps "must explicitly document usage on their Google Play listing, provide prominent in-app disclosures, and secure affirmative user consent"; "The use of the Accessibility API must be documented in the Google Play listing" (same page; also [10964491](https://support.google.com/googleplay/android-developer/answer/10964491?hl=en)) | Reuse FeedBlock's disclosure flow and declaration video. Kid Budget needs its own declaration, and the wording should say the parent sets it up on the child's phone |
| **Stalkerware / monitoring** | Play "prohibits apps from monitoring another individual by collecting and transmitting personal and sensitive user data, unless the app is exclusively designed and marketed for parents to monitor their children…"; required: `isMonitoringTool` meta-data (`child_monitoring`), "a persistent notification at all times when the app is running and a unique icon", disclosure in the store description ([Malware/Stalkerware 9888380](https://support.google.com/googleplay/android-developer/answer/9888380?hl=en); [isMonitoringTool 12955211](https://support.google.com/googleplay/android-developer/answer/12955211?hl=en)) | Tier A (nothing transmitted) is arguably outside "collecting and transmitting" (inference, not legal advice). Still, for Kid Budget: unique icon, persistent notification (already true for the FGS), and the flag if any data ever leaves the device. **A FeedBlock "kid mode" cannot meet "exclusively designed and marketed for parents"**, so this is another reason for a separate app |
| Repetitive content | "Creating multiple apps with highly similar functionality, content, and user experience. If these apps are each small in content volume, developers should consider creating a single app" ([Play 9899034](https://support.google.com/googleplay/android-developer/answer/9899034?hl=en)) | ExamLock goes inside FeedBlock (no clone). Kid Budget is functionally distinct: different user (parent), group budgets, anti-tamper, PIN/TOTP, kiosk. Keep a separate code path, UI and listing copy; never ship a "FeedBlock for Students" clone |
| Families policy / ads on the kid's phone | Families apps must use "only certified ad SDKs and prohibiting personalized advertising"; apps targeting children "must not transmit Android advertising identifier (AAID)…"; mixed-audience apps "must not transmit AAID… from children or users of unknown age" ([Families 9893335](https://support.google.com/googleplay/android-developer/answer/9893335?hl=en)) | Kid Budget: **no ad SDK, no INTERNET permission**, paid unlock only. Target audience in Console: adults (parents). FeedBlock keeps its single AdMob banner but should keep target audience 18+ or 13+ and not market Exam mode to under-13s (inference) |
| VPN | VpnService is allowed for "Parental control and enterprise management apps" that need a remote server ([9888170](https://support.google.com/googleplay/android-developer/answer/9888170?hl=en)) | Not needed; avoid (the builder already split VPN into a separate app) |
| Foreground service / Usage access / overlay | FGS specialUse declaration ([13392821](https://support.google.com/googleplay/android-developer/answer/13392821?hl=en)); Usage access has no dedicated Play page (Round 1) | Reuse FeedBlock's declarations and justification text |
| **DPDP (India)** | Rule 10: "A Data Fiduciary shall adopt appropriate technical and organisational measures to ensure that verifiable consent of the parent is obtained before the processing of any personal data of a child…" with verification through "reliable details of identity and age… or… a virtual token… issued by an authorised entity" (DigiLocker-type) ([dpdpa.com Rule 10 mirror](https://www.dpdpa.com/dpdparules/rule10.html), secondary; official Gazette PDF not readable here). Commencement for the main duties: **13 May 2027** (secondary: [search summary of G.S.R. 846(E), 13 Nov 2025](https://www.dpdpa.com/dpdparules/rule10.html)). The Act does not apply to "personal data processed by an individual for any personal or domestic purpose" (s.3(c)(i)) ([dpdpa.com s.3](https://www.dpdpa.com/dpdpa2023/chapter-1/section3.html)). Rule 12 / Fourth Schedule exempt some classes/purposes (schools, child-safety purposes) from s.9(1)/(3) ([Rule 12 mirror](https://www.dpdpa.com/dpdparules/rule12.html)) | **Tier A:** the parent configures the child's phone and data never reaches the developer. Inference (not legal advice): the developer processes nothing and the parent's use is personal/domestic, so Rule 10 is not triggered. **Tier B pairing:** the developer becomes a fiduciary processing child data, which needs verifiable parental consent (DigiLocker token) plus the s.9(3) bar on tracking/behavioural monitoring of children; the Fourth Schedule child-safety exemption may apply, but that needs a lawyer. **So keep v1 Tier A; DPDP is the main reason to defer pairing** |
| Play Protect / sideload | Builder's own finding: Play Protect blocks sideloaded Accessibility apps in India (memory note) | Play distribution only; use internal testing for validation |

---

## 6. Money

### Price anchors
- **Qustodio India:** ₹2,270/yr Basic (₹189/mo equivalent) and ₹4,050/yr Complete ([Qustodio](https://www.qustodio.com/en/premium/), fetched 2026-11-18).
- **Family Link:** free (sets the floor for "basic").
- **ScrollGuard:** free core plus a "one-time payment for lifetime access" Pro; amount not stated ([HN](https://news.ycombinator.com/item?id=44923520), [site](https://scrollguard.app/)).
- **Stay Focused:** est. $10K+/month from 187K MAU, 70% IAP / 30% ads (AppGoblin estimate, India-based developer) ([AppGoblin](https://appgoblin.info/apps/com.stayfocused)).
- **Forest:** est. $100K+/month (AppGoblin).
- **Round 1 anchors:**
  - India IAP about $0.03 per download.
  - Android payers "overwhelmingly choose lifetime" (one developer).
  - IN/SEA: 36% of subscriptions are weekly.
  - Lifetime ≈ 3-4× annual.
  - Price points ₹49-299 ([12]).
- **Not found:** Stay Focused and AppBlock price points.

### Model
- **ExamLock:** part of FeedBlock Premium, which already includes strict + exam mode with monthly, yearly and lifetime SKUs. Suggested pricing, an estimate to A/B: lifetime ₹199-299 and yearly ₹99-149 in India; about $4.99 lifetime and $1.99/yr in the US/EU, via Play's local pricing. The parent PIN goes in Premium because the parent is the payer.
- **Kid Budget:** no ads (Families/DPDP), so paid unlock only:
  - Free tier: 1 group budget plus PIN.
  - Lifetime ₹299-499 / $6.99-9.99, or yearly ₹149 / $2.99.
  - Pitch: "Qustodio-class limits for 1/10th the price, no account, nothing leaves the phone".
- **Realistic expectations (inference):** the parental-control category monetises better than self-control (Qustodio, Kids Place $10K+/mo est.). Indian conversion will be low; the US/EU/Gulf share of the 78-language listing drives revenue. Treat $500-2,000/month after 6-12 months as a plausible indie outcome, not a forecast. There is no data to calibrate it.

---

## 7. MVP build plan (solo, Kotlin/Compose)

**ExamLock in FeedBlock (v1.3): about 1.5-2 weeks**
1. Parent PIN: set, verify and recover; gates Strict-off, Exam edits, block removals and Monk-mode exit. 3 days, with Robolectric tests.
2. Study-session "Also allow" presets for coaching apps, plus a verified package list. 2 days.
3. Weekday timetable, extending Schedule.kt. 2 days.
4. Weekly report image plus share sheet, localised into 78 languages through the existing translation pipeline. 3 days.
5. ASO: a custom store listing or keywords "study lock", "lock apps while studying". 1 day.
- Reused: both engines, BlockScreen, Rules, Strict, Monk, Billing, translations.

**Kid Budget (new listing, Tier A): about 4-6 weeks**
1. Week 1: fork GuardService and Accessibility engine into a new package and UI (parent-first onboarding on the child's phone); app groups with daily budgets.
2. Week 2: always-allowed defaults (dialler, SMS, torch, camera, maps, UPI) and a searchable app list; bedtime/downtime that never blocks emergency calls.
3. Week 3: anti-tamper (PIN in front of its own App-info, uninstall and Accessibility screens) and an offline TOTP unlock code.
4. Week 4: Play declarations (Accessibility video, FGS, Families target audience = adults); no INTERNET or ads; Billing.
5. Weeks 5-6: OEM testing (Xiaomi, Samsung, Vivo, Oppo, Realme for India), translations, 12-tester × 14-day closed test (if the account is new; per-app vs per-account unresolved, [12]).
- Later (v2, optional Tier B): QR pairing via Firestore, only after a DPDP review.

**FeedBlock v2 roadmap from the ScrollGuard thread (L00)**

| Item | What the commenters asked for | Status in FeedBlock |
|---|---|---|
| (1) Scroll-N-minutes-then-cooldown | "you can only scroll for 5-10 minutes at a time with a cooling off period" instead of daily totals ([comment 44943719](https://news.ycombinator.com/item?id=44943719)) | Not present: grep finds only a 1-second HOME_COOLDOWN_MS in GuardService. Strongest unique ask; about 1 week |
| (2) Reels sent in DMs | Allow a Reel opened from a DM, block onward scroll. The ScrollGuard author: "able to whitelist Reels from the DM feed, and it will block the rest as soon as you start scrolling" ([HN](https://news.ycombinator.com/item?id=44923520)) | Already handled: Rules.kt has "A Reel opened from a DM thread" markers. Make it user-visible as an option ("allow Reels friends send me") and in the listing copy |
| (3) Following-only / "only content I searched for" | ([comment 44945700](https://news.ycombinator.com/item?id=44945700)) | Matches FeedBlock's "search-only" premise; add a "Following feed only" option for Instagram |
| (4) More apps | ScrollGuard covers Reddit and LinkedIn ([site](https://scrollguard.app/)) | FeedBlock's accessibility config lists neither (`res/xml/accessibility_config.xml`); X/Twitter also absent |
| (5) Trust/transparency page | "I just can't authorize an app to have full control on my phone if it's not open-source" | FeedBlock has INTERNET for AdMob, so "no network" is not true for the free version; the Kid Budget listing can claim it. Offer a "what we can see" page and a data-safety form |
| (6) Low-frame-rate or greyscale feeds | "reduce framerate… to 1 fps unless a touch is detected" ([comment 44946567](https://news.ycombinator.com/item?id=44946567)) | Experimental; an overlay dim or greyscale is feasible, a frame-rate cut probably is not without root (unverified) |
| (7) NewPipe-style keyword/channel blacklist | 68 👍 ([NewPipe #1815](https://github.com/TeamNewPipe/NewPipe/issues/1815)) | Fits YouTube search-result filtering |

---

## 8. Weekend validation test

1. **Fake door in FeedBlock** (tester build or the current release): add "Parent PIN (new)" and "Kid's phone? Try Kid Budget" cards. Count taps with a local counter that the user exports manually, or an opt-in Remote Config / Firebase event if telemetry is enabled. Target: ≥5% of premium-screen visitors tap Parent PIN.
2. **Landing page plus waitlist for Kid Budget:** headline "Limits your kid can't swipe away. No account. Nothing leaves the phone. ₹299 once." Post it, manually, by the user, in two Indian parent Facebook/WhatsApp groups and one r/Parenting-style forum. Target: ≥50 sign-ups from about 1,000 views.
3. **Ten parent interviews** (parents of children aged 10-17, India):
   - Own phone vs shared phone?
   - Family Link tried? Why stopped?
   - Would you pay ₹299 once?
   - Record the exact words.
4. **Five aspirant interviews** (SSC/NEET Telegram groups): would you give your parent the PIN? This tests the core premise, which has no first-person evidence yet.
5. **ASO check on a real phone:** Play search "study lock", "app lock for study", "family link alternative". List the top 10 with installs (Play was unreachable from here).
6. **OEM smoke test:** run Kid Budget's anti-tamper prototype on one Xiaomi and one Samsung phone for 48 h. Can a 14-year-old disable it in 10 minutes (force-stop, safe mode, a second user, Accessibility toggle via the volume-key shortcut)?

---

## 9. Key numbers

- **Family Link:** 223.7M installs (parent app), yet Qustodio parent iOS US has 131/150 recent reviews low ("bypassed it in 17 minutes"); Qustodio India costs ₹2,270-4,050/yr.
- **Study blockers:** Stay Focused 6.3M installs / $10K+/mo est. (Indian developer), YPT +57K installs/week. Google suggest India gives "app to lock apps while studying (free)".
- **Build:** ExamLock ≈ 2 weeks inside FeedBlock (Exam, Strict and Monk modes exist); Kid Budget ≈ 4-6 weeks as a separate listing.
- **Firestore pairing, if ever built:** ≈ 1,500 daily families on Spark; ≈ $5-6/month per 10K families on Blaze.

---

## 10. Re-score (1-5)

Round 1 (00_longlist) values are P / G / R / W / B / F.

**ExamLock (L01), as a FeedBlock mode** (Round 1: 4 / 3 / 5 / 3 / 5 / 5 = 28.5)

| Score | Value | Change | Justification |
|---|---|---|---|
| Pain | 3 | −1 | Strong search phrasing, but still no first-person aspirant quote; YPT's allow-list failure is iOS-only |
| Gap (alternatives) | 2 | −1 | Stay Focused (6.3M) already has strict mode, study profiles and Reels blocking, and FeedBlock itself has 70% of the feature; the remaining gap is the parent PIN, coaching presets and the regional report |
| Reach | 5 | = | Lakhs of aspirants; huge study-blocker install velocity |
| WTP | 3 | = | Rides FeedBlock Premium; the parent is the payer |
| Build speed | 5 | = | About 2 weeks |
| Fit | 5 | = | Same codebase |
| **Total** | **24.5** | −4.0 | |

Read it as a cheap, high-fit feature, not a standalone opportunity.

**Kid Budget / Parent Lock (L38), as a separate Tier A listing** (Round 1: 4 / 3 / 4 / 3 / 3 / 5 = 25.5)

| Score | Value | Change | Justification |
|---|---|---|---|
| Pain | 4 | = | Parent-side bypass, "limits don't work" and price complaints, plus HN Android-specific gaps (system apps unlimited) |
| Gap (alternatives) | 3 | = | Large incumbents exist (Family Link free, Qustodio, Kids Place, FamiSafe), but none offers no-account, on-device, group budgets, feed-level blocking and a low lifetime price. Not 4, because Kids Place, FamiSafe and Kidslox were not review-checked |
| Reach | 4 | = | Global plus India; 78 languages |
| WTP | 4 | +1 | Parents already pay ₹2,270+/yr for Qustodio; Kids Place est. $10K+/mo |
| Build speed | 3 | = | 4-6 weeks plus OEM anti-tamper testing |
| Fit | 5 | = | Same engines |
| **Total** | **26.5** | +1.0 | |

**FeedBlock v2 (L00):** keep 28.0. The cooldown, DM-Reels, Reddit/LinkedIn and following-only asks are confirmed, and ScrollGuard (209K installs) shows the rival is still small.

---

## 11. Open questions

1. Is a separate parental-control listing that reuses FeedBlock's engine still judged "highly similar" under 9899034? No official guidance found. Mitigation: distinct UX, user and feature set.
2. Does Play accept Accessibility-based uninstall protection from a *new, small* parental-control developer, and what must the declaration video show? (Policy text allows it; reviewer practice unknown.)
3. Device admin still forces an "unregister first" step before uninstall, but some policies have been deprecated since Android 9 (section 4). Not verified: which remain usable on API 35, and whether Play objects to a parental app requesting it.
4. Does a Tier A app with no data transmission need `isMonitoringTool`? Inference says no; confirm with Play support before launch.
5. DPDP: the official Gazette text of Rule 10 and its commencement date (read here only through secondary mirrors), and whether the Fourth Schedule's child-safety purpose covers Tier B pairing.
6. What share of Indian 12-17-year-olds use a shared or parent's phone vs their own? (ASER data not fetched.) This decides whether "Kid profile on a shared phone" matters.
7. Coaching-app package names are verified (section 4). Still open: Byju's, Vedantu, state-PSC apps, and Indonesian UTBK apps (Ruangguru, Zenius) for the ID preset.
8. Android version share and min SDK for the target phones; OEM killer behaviour on Xiaomi, Vivo and Oppo.
9. Stay Focused / AppBlock prices and Android review text (Play reviews unreachable). Does Stay Focused already offer a "someone else holds the password" feature?
10. Does FeedBlock's free version, with AdMob and INTERNET, conflict with marketing Exam mode to under-18 aspirants (Families "mixed audience")? Check the target-audience setting.
