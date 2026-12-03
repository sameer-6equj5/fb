# RT4: Round 3 red team — reminders & family (S04 NagAlarm, S12 Parent Care Loop, S06 Claim Kit, S11 Vrat & Roza)

Written 18 Nov 2026, 05:46–05:55 IST. Reviewer stance: skeptical product + Android + Play-policy reviewer; find the weakness and the fix, don't veto.

**Marking:** ✅ = I fetched the page tonight and it says this. ⚠️ = weaker than the dossier states. ❌ = wrong or missing. **[knowledge]** = from my memory, not fetched tonight; treat as unverified. **[est]** = my arithmetic.
**Unreachable tonight:** api.stackexchange.com and android.stackexchange.com (so the S04 thread view counts were not re-checked), Play pages, Reddit.

## Summary

| Idea | Tier | Verdict | R2 score | R3 score | What changed |
|---|---|---|---|---|---|
| S06 Claim Kit (after a parent's death, India + NRI) | A | KEEP-WITH-FIXES | 26.25 | **25.75** | Build speed 3.5 → 3: content must be checked against primary texts and kept current |
| S04 NagAlarm | A | KEEP-WITH-FIXES | 25.5 | **24.75** | Gap 3 → 2.5: two large reminder-alarm apps (7.2M, 3.2M installs) the dossier missed |
| S12 Parent Care Loop | B | KEEP-WITH-FIXES (build as NagAlarm's "family mode", not standalone first) | 23.0 | **22.5** | Fit 4 → 3.5: Play's stalkerware rule removes the passive heartbeat that reused FeedBlock's Usage-access code |
| S11 Vrat & Roza companion | A | PIVOT confirmed (niche). Generic fasting-timer half: DROP | 22.0 | **20.75** | Gap 3 → 2.5 (Drik Panchang already gives any-location dates + reminders); build 4 → 3.5 (per-vrat date rules) |

No hard blocker found for any of the four. The three biggest findings the dossiers missed:
1. **S12:** Play's stalkerware policy forbids tracking another adult "even with their permission". The self-reported check-in is fine; the passive Usage-stats heartbeat is not.
2. **S04:** only `USE_EXACT_ALARM` exempts an app from the Restricted standby bucket (which allows one alarm a day). The `SCHEDULE_EXACT_ALARM` fallback is not equivalent, so Play approval of `USE_EXACT_ALARM` is load-bearing.
3. **S11:** 3 of the 24 Ekadashis in 2026 (New Delhi) fall on different days for Smartas and Vaishnavas. One date table per city is not enough; it needs one per city and tradition.

---

## 1. S04 NagAlarm (Tier A)

### 1.1 Objections and fixes

| # | Objection | Evidence | Fix / angle |
|---|---|---|---|
| 1 | **The gap is narrower than "closest rival 312K".** Mass reminder-with-alarm apps exist. | To Do Reminder with Alarm: 7.2M installs, 4.65★ (142K ratings), ads + IAP, updated 14 Nov 2026 ✅ ([AppGoblin](https://appgoblin.info/apps/com.ToDoReminder.gen)). BZ Reminder: 3.2M, 4.67★ (95K), ads + IAP ✅ ([AppGoblin](https://appgoblin.info/apps/com.bzzzapp)). Neither listing promises "rings until dismissed" or calendar-event alarms. | Don't compete as "a reminder app". Own two narrow promises those listings don't make: (a) **calendar events → real alarms**, (b) **keeps ringing until you tap Done**. No ads at all on any alarm path; pay once. |
| 2 | **Phone makers already ship part of it.** | Samsung "repeat notification alerts" (dossier). Samsung Calendar also has a "Strong" alert style that behaves like an alarm **[knowledge]**. | Works across every calendar and brand, adds own nag reminders and escalation. Lead ASO with non-Samsung phrasing and with bills/EMI/medicine templates that built-ins lack. Check Samsung's feature on a device in the weekend test. |
| 3 | **`USE_EXACT_ALARM` approval is load-bearing, not a nice-to-have.** | Restricted bucket: "Your app can invoke one alarm per day"; apps granted `USE_EXACT_ALARM` are exempt from that bucket; an app enters it after 8 days without interaction on Android 13+ ✅ ([App Standby](https://developer.android.com/topic/performance/appstandby)). The user-granted `SCHEDULE_EXACT_ALARM` is not on the exemption list. | Make the app unmistakably an alarm app: "Alarm" in the title, alarm-clock screenshots, alarm list as home screen. Play's rule allows "an alarm or timer app" and "a calendar app that shows event notifications" ✅ ([Play 13986130](https://support.google.com/googleplay/android-developer/answer/13986130)). Belt and braces: ship a home-screen widget ("next alarm"), since "apps with active widgets" are also exempt ✅ (same App Standby page). |
| 4 | **Swipe is not interaction.** The dossier treats a swipe as "snooze". | "If the user swipes away the notification without tapping on it, the system doesn't consider that action to be an interaction" ✅ (App Standby page). | Snooze and Done must be tap actions on the notification or the full-screen alarm. Taps move the app to the Active bucket; that is the app's own life support. |
| 5 | **OEM battery killers: no developer fix on Samsung.** | "After 3 days any unused app will not be able to start from background (e.g. alarms will not work anymore)"; "No known solution on dev end" ✅ ([dontkillmyapp/samsung](https://dontkillmyapp.com/samsung)). Samsung's One UI 6 promise covers foreground services and is unconfirmed there. Xiaomi autostart: dossier. | Be honest in the product: onboarding per brand, a "test alarm in 2 minutes with the screen locked" step, and a fired-vs-scheduled log that tells the user "1 alarm was late: fix this setting". Daily use (taps) keeps the app out of Samsung's "unused" list for most users. Weekend test decides whether Xiaomi needs an extra week. |
| 6 | **Silent mode / Do Not Disturb.** `FLAG_INSISTENT` repeats sound on the notification stream, which silent mode mutes **[knowledge]**. | Not on the pages fetched. | Play the alarm sound with alarm-usage audio attributes so it follows the alarm volume **[knowledge]**; test on device. Offer "respect silent mode" as a per-reminder choice. |
| 7 | **Full-screen intent is not automatic.** | Auto-granted only for "setting an alarm" or "receiving phone or video calls"; others must ask the user; Play Console declaration since 31 May 2024, default grant narrowed 22 Jan 2025 ✅ ([Play 13392821](https://support.google.com/googleplay/android-developer/answer/13392821)). | Declare as an alarm app. If refused, ask the user and "gracefully degrade" to a heads-up notification with Done/Snooze. "Don't use this permission for disruptive ads" ✅: never an ad on the ring screen. |
| 8 | **People won't pay much.** | AppGoblin puts rivals in the "<$10K/month" bucket (dossier). | Accept it: this is a low-support, durable product and, more importantly, **the alarm engine every other idea in this file needs** (medicine alarms, parana/sehri alarms, claim deadlines). Its value is partly as shared code. |
| 9 | **"ADHD" wording invites health-claim scrutiny.** | Health declaration applies to all apps (dossier, [Play 14738291](https://support.google.com/googleplay/android-developer/answer/14738291)). | Use "ADHD-friendly" only as a secondary keyword; no treatment or adherence claims. Declare medication reminders. |

### 1.2 Spot-checks

| Claim in dossier | Result |
|---|---|
| `USE_EXACT_ALARM` allowed for alarm/timer and calendar apps (Play 13986130) | ✅ exact wording confirmed. Extra: the page also says "Complete Play Console declaration to indicate app functionality" for exact alarms, which answers the dossier's open question (a declaration exists). |
| `setAlarmClock()` fires normally in Doze; allow-while-idle alarms max once per 9 minutes | ✅ both on the Doze page. |
| Full-screen intent auto-grant limited to alarm/calling apps; 31 May 2024 and 22 Jan 2025 dates | ✅ (Play 13392821). |
| "Closest Android rival ~312K installs" | ⚠️ true for calendar-to-alarm apps, but two general reminder-alarm apps have 7.2M and 3.2M installs. |
| A posted notification "partly defends against Samsung's 3-day sleep" | ⚠️ unsupported. Source says "No known solution on dev end". |
| Stack Exchange view counts (~8,700) | Not re-checked: both SE hosts unreachable tonight. |

### 1.3 Verdict: KEEP-WITH-FIXES

Fixes: alarm-first identity (to secure `USE_EXACT_ALARM` and the full-screen grant), tap-only Done/Snooze, widget, alarm-stream audio, honest reliability log, zero ads on alarm paths.

### 1.4 Final score

P4, G2.5, R4, W3, B4, F4 → 1.5×4 + 1.5×2.5 + 4 + 3 + 4 + 4 = **24.75** (was 25.5). Gap down 0.5 for the two multi-million reminder-alarm apps; nothing else moved.

### 1.5 Card (≤120 words)

**NagAlarm: calendar events and reminders that ring until you tap Done (Tier A).** Pain: people miss bills, medicines and appointments because calendar notifications are silent and vanish; five Stack Exchange asks since 2021 have no accepted answer. Who: busy and ADHD-prone adults worldwide; EMI/bill payers and elders in India. Existing apps: big reminder apps (7.2M, 3.2M installs) are ad-funded and don't promise ring-until-done; the closest calendar-alarm app has ~312K installs and ads. Solution: reads the phone's calendars offline, real alarm-clock alarms, tap-only Done, pay once. Key risk: Samsung/Xiaomi battery killers; fix with alarm-app status (exempt from the harshest limits), a widget, and a missed-alarm log. Weekend test: 12-hour screen-off alarm test on three brands plus three headline ads.

---

## 2. S12 Parent Care Loop (Tier B)

**Does it truly need no server?** No server of our own is needed. But a push from one phone to another needs a Cloud Function, and Functions exist only on Blaze. On Spark alone the alert is a local check on the caregiver's phone: workable, best-effort.

### 2.1 Objections and fixes

| # | Objection | Evidence | Fix / angle |
|---|---|---|---|
| 1 | **Play's stalkerware policy (the dossier's biggest miss).** Monitoring apps are acceptable only for parents monitoring children or enterprise management. | Monitoring apps "cannot be used to track anyone else (a spouse, for example) even with their knowledge and permission, regardless if persistent notification is displayed"; the Don't list includes "Track other adults, including spouses, even with their permission" ✅ ([Play 9888380](https://support.google.com/googleplay/android-developer/answer/9888380), overview text; the full policy governs). | **Cut the passive Usage-stats heartbeat** (the dossier put it in the paid tier) and cut location. Keep only what the parent sends by a deliberate tap: "I'm OK" and "medicine taken". Self-reported check-in apps are live on Play (Snug: 32K installs ✅). Never use "track" or "monitor your parents" in the listing, even though Google suggest shows "app for tracking elderly parents". Open point: whether Play treats self-reported check-ins as monitoring is not stated on the page; Snug's presence is the only precedent I have. |
| 2 | **Push between devices is impossible without credentials.** | FCM v1 send needs an OAuth token from a service account, used "from your app server or trusted environment" ✅ ([auth-server](https://firebase.google.com/docs/cloud-messaging/auth-server)). Cloud Functions: "Not applicable" on Spark; FCM itself no-cost ✅ ([pricing](https://firebase.google.com/pricing)). The page doesn't literally say "never in an APK"; that is sound inference. | Two-stage plan stays: Spark at launch with a local watchdog, then Blaze + one scheduled Function. 2,880 runs a month sits inside the 2M free invocations ✅. |
| 3 | **Polling watchdog is the weak design.** Hourly WorkManager polling fails silently in Doze and standby, and reads bind Spark at ~860 families. | Doze: WorkManager tasks don't run outside maintenance windows ✅. Restricted bucket after 8 days without interaction: jobs once a day, one alarm a day, even when charging ✅. | **Invert it: fail loud, not silent.** The caregiver's phone already knows the schedule. Set a local alarm for each deadline + grace (`setAndAllowWhileIdle`, fires in Doze ✅). When it fires, read today's doc once. Confirmed → stay quiet. Missed **or unreachable** → alert: "Couldn't confirm Maa's 9 am check-in. Call her." A failure now shows as a false alarm, never as silence. |
| 4 | **Standby and battery killers on the caregiver's phone.** | Doze-exempt apps "can use the network and hold partial wake locks during Doze" and are exempt from standby-bucket limits; "Safety app. Apps that keep their users and their families safe" = exemption "Acceptable" ✅ ([Doze page](https://developer.android.com/training/monitoring-device-state/doze-standby)). "Apps with active widgets" are exempt from Restricted ✅. Samsung: "No known solution on dev end" ✅. | Request the battery exemption (allowed for this category), ship the status widget, and send a daily summary the caregiver taps (a tap, not a swipe, counts as interaction ✅). Show "last checked at hh:mm". On Blaze, FCM `RemoteNotification` messages are delivered in Doze ✅ and remove most of this risk. |
| 5 | **Spark quota is a safety risk.** If the free quota runs out, checks fail until the daily reset. | Firestore Spark: 50K reads, 20K writes, 20K deletes a day ✅. Behaviour on exhaustion: not stated on the pages fetched. | With fix 3, a failed read produces a visible "couldn't confirm" alert instead of silence. New ceiling **[est]**: 6 writes per family a day (OK + 5 doses, no passive pings) → ~3,300 families by writes; 2 caregivers × (4 deadline reads + 5 foreground reads) = 18 reads → ~2,700 families by reads. So **~2,500–3,000 families on Spark**, against the dossier's 860–1,700. Move to Blaze at the first paying user anyway. |
| 6 | **Check-in alone is a commodity, and clones don't last.** | Snug is free; best clone ~11K installs; AppGoblin flags three check-in clones as "no longer live" (dossier; cause unknown). | Lead with **medicine confirmation for a parent, in Indian languages, no account**, with check-in as the second feature. Distribution through NagAlarm's "medicine" template: the child already uses NagAlarm, then adds "let me see when Maa taps Done". |
| 7 | **DPDP duties from 13 May 2027** (dossier). Health-adjacent data of the parent in Firestore. | Dossier §5, not re-checked. | Store the minimum: timestamps and a label the family types. No location, no usage data (also required by fix 1). Consent screen on the parent's phone in their language; one-tap delete. |
| 8 | **Liability if an alert is missed.** | No source fetched; needs a lawyer. | "Not an emergency service" on first run and in the listing; alerts described as best-effort; SOS screen links to the phone dialler. |

### 2.2 Spot-checks

| Claim in dossier | Result |
|---|---|
| Functions not on Spark; FCM free; Firestore 50K/20K/20K daily | ✅ |
| "Safety app" is an acceptable battery-exemption use; active widgets exempt from Restricted; 8-day rule | ✅ all three |
| Snug Android ~32K installs, 3.99★, 392 ratings | ✅ |
| Policy table is complete | ❌ omits the stalkerware policy, which bans the passive heartbeat as designed. |
| "Service-account key must never ship in an APK" cited to the auth-server page | ⚠️ the page says "app server or trusted environment" and "extreme care"; the "never" is inference (correct, in my view). |

### 2.3 Verdict: KEEP-WITH-FIXES

Build it second, as **NagAlarm's family mode** (same alarm engine on the parent's phone; Firestore only for the "taken / OK" events). Fixes: tap-only data, no passive monitoring, fail-loud deadline alarms, Blaze Function once anyone pays.

### 2.4 Final score

P4, G2, R4, W3, B3, F3.5 → 1.5×4 + 1.5×2 + 4 + 3 + 3 + 3.5 = **22.5** (was 23.0). Fit down 0.5: the passive heartbeat that reused FeedBlock's Usage-access code is out on policy grounds. Still the cleanest pure Tier B design in the list.

### 2.5 Card (≤120 words)

**Parent Care Loop: "Maa took her tablet" and a daily "I'm OK" (Tier B).** Pain: adult children far away can't tell if a parent took medicines or is fine; a Chinese check-in app hit #1 paid in January 2026. Who: NRIs and metro children of elderly parents. Existing apps: Snug (free, ~32K Android installs) has check-in only; Medisafe needs an account and paywalls. Solution: parent taps Done on a ringing alarm; the event goes to Firestore; the child's phone alerts if a deadline passes or can't be confirmed. Spark covers ~2,500–3,000 families; Blaze then costs ~$1–1.5 per 1,000. Key risk: Play bans tracking adults, so only deliberate taps are shared. Weekend test: two-phone deadline-alarm reliability spike on Xiaomi and Samsung.

---

## 3. S06 Claim Kit (Tier A)

### 3.1 Objections and fixes

| # | Objection | Evidence | Fix / angle |
|---|---|---|---|
| 1 | **Accuracy and liability: who answers if a step is wrong?** A wrong step can cost a grieving family weeks. | Nothing fetched tonight settles liability; **this needs an Indian lawyer before launch.** The dossier's rules all come from secondary sources and it lists two EPFO conflicts (portal vs UMANG; composite vs separate forms). | (a) Every step shows its official source link and a "checked on" date. (b) Pay a lawyer or CA once to review v1 content and name them (cost unknown). (c) Sell tools, not the law: checklist content is free; the paid unlock is templates, tracking, export. (d) First-run and listing text: "Information, not legal advice". (e) "Report an error" link on every step. (f) Never draft wills, never say who inherits. |
| 2 | **Succession law varies by religion and state; nominee ≠ owner.** | **[knowledge]**, not fetched: under Indian law a nominee often receives money as a trustee for the legal heirs, and rules differ by asset type and personal law. Verify with the lawyer. | Scope the app to the **paperwork** ("what to submit to the bank, in what order") and state plainly that it does not decide who is entitled. Add a "when you need a lawyer" card: no nominee above the threshold, disputes, property. |
| 3 | **Rules go stale fast.** | RBI Directions issued 26 Sep 2025, in force by 31 Mar 2026: 15 calendar days, Bank Rate + 4% for delay, ₹5,000/day for lockers, ₹15 lakh / ₹5 lakh simplified route ✅ ([IndiaLaw](https://www.indialaw.in/blog/banking-and-finance/rbi-issues-directions-on-settlement-of-deceased-claims/), secondary). SEBI: ₹10 lakh physical / ₹30 lakh demat, 21 days, probate no longer mandatory, reported 24 Jul 2026 ✅ ([Outlook Business](https://www.outlookbusiness.com/news/sebi-simplifies-transmission-of-securities-introduces-fast-track-route-for-low-value-claims), secondary). Two regulators changed the rules within 12 months. | See objection 4 for the update mechanism. Also: a content-age banner ("checked 142 days ago; update the app") and a quarterly re-check routine against five regulator sites. |
| 4 | **Update mechanism: app releases or Remote Config?** | Remote Config: 100,000 fetches a day free on Spark from 1 Sep 2026, then throttling after a 30-day grace; Blaze $0.06 per 10K above that ✅ ([pricing](https://firebase.google.com/docs/remote-config/pricing)). At one fetch a day per active user this app would need 100K daily users to hit the limit **[est]**; cost is not the issue. | **Recommendation: stay Tier A. Ship content in the APK and update through Play releases.** The real trade-off is trust, not money: Remote Config adds INTERNET and a Google SDK to an app that holds a family's account list, and "no account, nothing leaves the phone" is the pitch. Cost of this choice: a wrong step can't be hot-fixed until users update. Mitigate with the age banner and a prompt to update. If a serious content error ever ships, reconsider a version-number-only Remote Config flag (Tier B-lite). |
| 5 | **"Prepare" vault half is crowded** (9 India apps, dossier). | Dossier §3, not re-checked. | Already fixed by the pivot: lead with after-death claims; keep "prepare" as a small second mode. Don't add cloud or a dead-man switch. |
| 6 | **People search for the process, not an app** (dossier D4), and it is used once per family. | Dossier's own negative finding. | Distribution = content: a free Hindi/English web checklist that ranks for "pita ki mrityu ke baad…" and links to the app. Once-per-family fits a one-time price. Word of mouth runs through NRI groups, CAs and bank-branch conversations. |
| 7 | **Scam adjacency and government-information rules.** | Play requires unaffiliated apps with government information to show sources and a non-affiliation statement (dossier, [Play 9514050](https://support.google.com/googleplay/android-developer/answer/9514050)). | Sources screen, no emblems, no regulator names in the title, never "recover your money" wording, a built-in warning that no one should pay a fee to settle a claim. |
| 8 | **Time-box deadlines are the product's sharpest feature, and they need alarms.** | RBI 15-day clock ✅ above. | "Bank received documents on 3 March → remind me on day 16 and show the compensation rule to quote." Reuse NagAlarm's engine (inexact reminders are enough here; no exact-alarm permission needed). |

### 3.2 Spot-checks

| Claim in dossier | Result |
|---|---|
| RBI Directions 2025: 15 days, compensation, ₹15 lakh / ₹5 lakh thresholds, 31 Mar 2026 deadline | ✅ on the IndiaLaw page (secondary; the RBI text itself is still unopened). |
| SEBI July 2026: ₹10 lakh / ₹30 lakh, 21 days, probate | ✅ on Outlook Business (secondary). |
| "Remote Config would make it Tier B; not needed" | ✅ and cost is negligible; see objection 4 for the real trade-off. |
| Competitor installs (Soult 11K, FamEase 7.9K, Life Vault 18) | Not re-checked. |

### 3.3 Verdict: KEEP-WITH-FIXES

The strongest of my four. Conditions before launch: primary-text check of every step, one professional review, paperwork-only scope, dated sources, Tier A updates with an age banner.

### 3.4 Final score

P5, G3.5, R3.5, W3, B3, F3.5 → 1.5×5 + 1.5×3.5 + 3.5 + 3 + 3 + 3.5 = **25.75** (was 26.25). Build speed down 0.5: content verification, a professional review and quarterly re-checks are real, recurring work.

### 3.5 Card (≤120 words)

**Claim Kit: what to do after a parent dies, step by step (Tier A, India + NRIs).** Pain: families face 15–30 institutions and need 10–15 death-certificate copies; ₹1.84 lakh crore sits unclaimed (government, 2025). Who: adult children and NRIs handling a parent's bank, EPF, insurance and demat claims. Existing apps: nine India "legacy vault" apps, mostly cloud; none is a self-serve claims tracker. Solution: offline, no-account checklist per institution with the 2025–26 rules (banks must settle in 15 days), letter templates in Indian languages, deadline reminders, encrypted document scans; pay once. Key risk: a wrong or stale step; fix with dated official sources, one lawyer review, paperwork-only scope. Weekend test: free Hindi/English web checklist plus two letter templates; count downloads.

---

## 4. S11 Vrat & Roza companion (Tier A)

### 4.1 Objections and fixes

| # | Objection | Evidence | Fix / angle |
|---|---|---|---|
| 1 | **Generic fasting timer: an excellent free app leaves no gap.** | Easy Fast: ~1.1M installs, 4.8★ (~30K), "No ads or account", "Core features (Free forever)", edit history; no religious fasting ✅ ([AppGoblin](https://appgoblin.info/apps/com.easyfastapp.app)). | **DROP the generic timer as a product.** Keep a plain timer only as a small feature inside the vrat app. |
| 2 | **"Correct dates" is not the gap either.** | Drik Panchang: 4.7M installs, 4.63★ (215K); "Panchang can be generated for any location and city across the globe"; "The option to set reminder for your favourite festivals and fasting days"; fasting days "including Ekadashi, Sankashti, Pradosham, Purnima" ✅ ([AppGoblin](https://appgoblin.info/apps/com.drikp.core)). It carries ads and an account-based cloud sync. | The gap that remains is the **personal vrat diary**: which fasts I keep, kept/missed log, counted vows, make-up (qaza) count, with no ads in a devotional app. Position as a diary, not as a better calendar. |
| 3 | **Ekadashi date correctness is harder than the dossier assumes.** | Drik's own 2026 list for New Delhi: 24 Ekadashis, and on **3 of them** (11 Jul, 24 Aug, 21 Nov) a separate Vaishnava/Gauna day is listed. "Smartha with family should observe fasting on first day only"; "Vaishnava fasting day might be one day after"; "In Panchang day starts and ends with sunrise"; page is per city ✅ ([Drik Panchang](https://www.drikpanchang.com/vrats/ekadashidates.html)). The Wikipedia page the dossier cites does not state a sunrise or tradition rule ⚠️. Other vrats use other reference times (moonrise for Karva Chauth and Sankashti, evening for Pradosh) **[knowledge]**. | (a) Tradition choice at onboarding (Smarta / Vaishnava-ISKCON) and a city picker. (b) Compute, don't copy: sun and moon positions from astronomy-engine, which is MIT-licensed, has a Kotlin/JVM build, and is "accurate to within ±1 arcminute" with rise/set for Sun and Moon ✅ ([GitHub](https://github.com/cosinekitty/astronomy)). That error is about 2 minutes of tithi time **[est: 1′ ÷ ~12.2° per day]**. (c) Flag any date decided within a few minutes of the boundary as "borderline: check with your temple". (d) A manual ±1 day override per fast. (e) Test suite: the app's 2027 dates vs published calendars for 8 cities; ship only when they match. |
| 4 | **Cut the date risk out of v1 entirely.** | My suggestion; no demand evidence. | **Start with fasts that need no astronomy:** weekday vows (16 Mondays, Friday or Tuesday vrats) with a counter ("9 of 16") and Ramadan/qaza counts. Add Ekadashi and other tithi fasts in v1.1 once the test suite passes. This also sharpens the pitch: a counter is something a calendar app doesn't do. Validate in the weekend test. |
| 5 | **Sehri/iftar times and Ramadan start also vary.** | Android's IslamicCalendar docs warn dates can differ from sighting (dossier). Fajr-angle methods differ by country **[knowledge]**. | Calculation-method setting defaulting by country, a ±1–2 day Ramadan shift, a safety margin before Fajr. Check the licence of any prayer-time library before use (not verified tonight). |
| 6 | **Alarms: this is not an alarm app.** | `USE_EXACT_ALARM` only for alarm/timer and calendar apps ✅ ([Play 13986130](https://support.google.com/googleplay/android-developer/answer/13986130)). | Ask for the user-granted exact-alarm permission only for sehri and fast-breaking alarms; fall back to inexact. Or hand those alarms to NagAlarm. |
| 7 | **Low willingness to pay; devotional users resent paywalls** (dossier). | Dossier §6. | Free diary with no ads; a one-time "supporter" unlock (extra traditions, family members, backup file). Treat as a brand and localisation showcase, not an income line. Diaspora (US/UK/Gulf) may pay more; untested. |
| 8 | **New indie entrants on iOS** (Niyam, Sawm, Thabit; dossier). | Not re-checked. | None has traction; speed and 78 languages are the edge. One app with tradition packs, never one app per religion (repetitive-content risk). |

### 4.2 Spot-checks

| Claim in dossier | Result |
|---|---|
| Easy Fast: 1.1M, 4.8★, "No ads or account", "Free forever" | ✅ |
| Drik Panchang 4.7M, ads + IAP | ✅. But "a calendar, with no personal fast log" was inferred; the listing does show any-location dates and fasting-day reminders ⚠️, so the gap is narrower than "wrong dates". |
| Wikipedia: Ekadashi = 11th tithi, ~24 a year, tradition differences | ✅ for those words; ⚠️ it does not support the dossier's "compute tithi at local sunrise" rule. Drik's page supplies the sunrise-day and two-tradition rules. |
| Swiss Ephemeris licence concern | Not checked; replaced by astronomy-engine (MIT ✅). |

### 4.3 Verdict: PIVOT confirmed → "Vrat & Roza diary" as a niche pick; generic fasting timer DROPPED

Lowest of my four. Keep it in the niche section or as an alternate; don't put it in the main top 10 ahead of the others here.

### 4.4 Final score

P3, G2.5, R3, W2, B3.5, F4 → 1.5×3 + 1.5×2.5 + 3 + 2 + 3.5 + 4 = **20.75** (was 22.0). Gap down 0.5 (Drik Panchang covers dates and reminders worldwide); build speed down 0.5 (two traditions, per-city, per-vrat rules).

### 4.5 Card (≤120 words)

**Vrat & Roza diary: a personal log of religious fasts (Tier A, niche).** Pain: reviews of Ekadashi apps complain of wrong dates and paywall drift; Muslim Pro users complain of ads. Who: Hindu vrat-keepers and Muslims tracking Ramadan and missed fasts. Existing apps: Drik Panchang (4.7M installs) gives dates and reminders but is a calendar with ads; Easy Fast already owns the free generic timer. Solution: offline diary of fasts kept and missed, counted vows ("9 of 16 Mondays"), make-up counts, no ads. Key risk: wrong Ekadashi dates (3 of 24 differ by tradition in 2026); fix by launching with weekday vows and Ramadan first, then tested date tables. Weekend test: two landing pages plus community posts.

---

## 5. Cross-idea notes

**One alarm engine, four products.** NagAlarm's engine (alarm-clock alarms, tap-only Done/Snooze, boot/time-zone rescheduling, brand-specific battery onboarding, missed-alarm log) is needed by all four:
- S12: medicine alarm and "I'm OK" prompt on the parent's phone; deadline alarms on the caregiver's phone.
- S06: "day 16: the bank is late" follow-ups.
- S11: sehri and fast-breaking alarms.

**Suggested sequence.**
1. **NagAlarm** first (3–4 weeks). It proves reliability on Samsung/Xiaomi, which every other idea depends on.
2. **Claim Kit** in parallel or next. It shares almost no risky code; the long pole is content and a lawyer's review, which can run while NagAlarm is built.
3. **Parent Care Loop** as NagAlarm's family mode (adds Firebase; ~2–3 more weeks **[est]**). Don't launch it standalone into the clone pile.
4. **Vrat & Roza diary** only if the weekend test passes; otherwise leave it as a "packs" idea inside NagAlarm (vrat reminder templates).

**Merges.**
- S12 into S04 as a paid "family" add-on. One listing, one alarm-app identity, so the exact-alarm and full-screen grants cover the parent-side medicine alarm too.
- S06's "prepare" mode overlaps S05 Document Glovebox (encrypted on-device vault, scans, export). Share the vault module; keep separate listings because the search intent differs.
- S11's generic timer: dropped; nothing to merge.

**Shared with FeedBlock.** Play Billing and AdMob code, the 78-language pipeline, Robolectric setup, special-permission onboarding screens, and the know-how for surviving brand battery killers. Not shared: the Accessibility/overlay engine (none of these four uses it), and after the stalkerware finding, not Usage access either.

**Policy items to settle before any build.**
- Exact-alarm and full-screen-intent declarations in Play Console (both exist ✅).
- Health apps declaration for medicine reminders (S04, S12) and fasting (S11).
- Stalkerware wording for S12: read the full policy and the isMonitoringTool help article (not opened tonight).
- Remote Config pricing changed on 1 Sep 2026 ✅: 100K fetches a day free. Irrelevant in cost terms for these four, but existing Spark projects move to standard billing on 1 Dec 2026 ✅, which matters to FeedBlock if it uses Remote Config.

**Not verified tonight (carry forward).** Stack Exchange view counts; Samsung Calendar's alarm-style alerts; alarm-stream audio behaviour in silent mode; network access at alarm time without the battery exemption; Indian liability and nominee-vs-heir law; RBI/SEBI/EPFO primary texts; prayer-time library licence; Play's reading of self-reported check-ins under the monitoring policy.
