# RT1: red team of the FeedBlock-engine family (S01, S02, S08)

Round 3, 2026-11-18, written 05:46–05:55 IST. Reviewer stance: skeptical product + Android + Play-policy.
Checks run tonight: direct fetches of Play Console Help (9888170, 10964491, 9888380, 11926878), developer.android.com (CallScreeningService, background starts), Google blog, gov.br, AppGoblin, Play listing HTML (Siren, Stay Focused, BetBlocker), Qustodio pricing, and a read of the FeedBlock source tree (`/fsx/shamiul.sheikh/an/app`).
Items marked *recall* are from my own Android knowledge and were not fetched tonight.

Score formula: total = 1.5×Pain + 1.5×Gap + Reach + WTP + Build + Fit. All totals below are recomputed from the formula.

## 0. Summary

| Idea | Verdict | R2 score | R3 score | Shape |
|---|---|---|---|---|
| S01a Study Lock ("ExamLock") | KEEP-WITH-FIXES | 24.5 (mis-added; inputs give 25.5) | **25.5** | Premium feature inside FeedBlock, "trusted-person PIN" |
| S01b Kid Budget | KEEP-WITH-FIXES (narrow the promise) | 26.5 | **25.5** | Separate listing, parental control, Tier A, no ads |
| S02 Scam Shield + L49 screener | KEEP-WITH-FIXES, MERGE with L49 | 26.5 (L49: 24.5) | **25.5** | Separate APK with no Accessibility service; free call screener + paid family money-app friction |
| S08 Betting blocker | KEEP-WITH-FIXES, sequence last | 26.5 | **23.5** | Validate as a block group in FeedBlock; separate no-ads listing only if it passes |

No hard blocker found, so no DROP.

**Three findings that affect all of them:**
1. **FeedBlock targets API 35 (`app/build.gradle.kts`), and Play has required API 36 for new apps and updates since 31 Aug 2026** (extension ended 1 Nov 2026) — [Play 11926878](https://support.google.com/googleplay/android-developer/answer/11926878?hl=en). No FeedBlock update or sibling app can be submitted until the bump. S02 cited this from apilevels.com; S01 and S08 still say "target 35".
2. **Blocking uninstall or disable through Accessibility is allowed only for parental-control and enterprise apps** (verbatim text confirmed, [Play 9888170](https://support.google.com/googleplay/android-developer/answer/9888170?hl=en)). So only Kid Budget may do it. Study Lock, Scam Shield and the betting blocker can only be tamper-evident, not tamper-proof.
3. **The "no INTERNET permission" claim is unverified for any app that uses Play Billing.** FeedBlock ships `billing-ktx:7.1.1`; no manifest-merger report exists in the build folder to show which library adds INTERNET. *Recall:* the billing library pulls in Google's data-transport library, which declares INTERNET. Test with a billing-only build before promising it. Fallback wording: "no ads, no analytics, no account, nothing leaves the phone"; or sell Kid Budget as a paid-upfront app with no billing library.

---

## 1. S01a: Study Lock ("ExamLock") inside FeedBlock

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **The parent PIN doesn't hold.** FeedBlock's own string says strict mode "works inside FeedBlock only: Android's own Accessibility settings stay in your control" (`strings_premium.xml`). A student switches the service off or uninstalls in 10 seconds. Policy forbids blocking that in a non-parental app. | Sell **tamper-evident**, not tamper-proof. The weekly report shows "protection was off 3h 10m on Tuesday" from a heartbeat log. The PIN is a commitment device the student opts into. |
| 2 | **Parent-controls-child inside an app with AdMob** invites Families-policy and monitoring questions. | Call it a **"trusted person PIN"** (friend, sibling, parent, mentor). Keep target audience adult. Never market to under-13s. Parent-enforced control goes to Kid Budget. |
| 3 | **Saturated.** Stay Focused (6.3M installs, Indian developer) has strict mode, study timer, schedules, Shorts/Reels blocking, and its Play copy now addresses parents directly. | Don't compete as a product. It is a 2-week feature that lifts FeedBlock Premium conversion. Unique parts: search-only feeds ("YouTube for lectures, no Shorts"), coaching-app presets, shareable weekly report in regional languages. |
| 4 | **No first-person evidence** that an aspirant would hand a PIN to someone else. | 5 aspirant interviews plus a fake-door card before building the PIN. Ship presets and the report first; they need no such proof. |
| 5 | **ASO:** "exam mode" is not what people type. | Rename the feature "Study Lock"; keywords "study lock", "lock apps while studying" (dossier §2). |
| 6 | "FeedBlock already ships about 70% of it." | Confirmed in code: 43 `exam_`/`strict_`/`zen_` string keys, `Schedule.kt`, `Zen.kt`, `GuardService.kt`. But there is **no PIN or hashing code yet**, and the guard sends the user Home rather than showing a PIN screen. The PIN gate is new UI, about 3 days as estimated. |

### Spot-checks
- ✅ Stay Focused 6.3M installs, 187K MAU, $10K+/mo est., IAP 70% / ads 30% ([AppGoblin](https://appgoblin.info/apps/com.stayfocused)).
- ⚠️ "Stay Focused: self-control only, no parent PIN found." Its Play listing now has a "Parents" pitch (phone-free dinners, Reels/Shorts blocking). No PIN or password wording appears in the fetched listing text, so the claim is still unverified either way ([Play](https://play.google.com/store/apps/details?id=com.stayfocused&hl=en_IN)).
- ❌ Dossier total 24.5 is mis-added. Its own inputs (3/2/5/3/5/5) give 25.5.
- ✅ Exam, Strict and Monk modes exist in the FeedBlock tree.

### Verdict: KEEP-WITH-FIXES (as a FeedBlock feature, never a listing)

### Final score
P3, G2, R5, W3, B5, F5 = **25.5**. Inputs unchanged; only the arithmetic is corrected. It is a cheap feature, not a top-10 standalone idea. Report it under "FeedBlock roadmap".

### Card (draft)
**Study Lock (FeedBlock feature, Tier A).** Indian aspirants search for "app to lock apps while studying"; study blockers add tens of thousands of installs a week (Stay Focused 6.3M). Timers and gamified apps don't hard-block, and none keeps YouTube lectures open while removing Shorts. FeedBlock already has Exam, Strict and Monk modes; add coaching-app presets (PW, Unacademy, Testbook), a weekday timetable, a trusted-person PIN and a shareable weekly report. Risk: the PIN can be dodged by switching Accessibility off, and Play forbids blocking that. Fix: the report shows "protection off" time. Weekend test: fake-door "Trusted-person PIN" card in FeedBlock, plus 5 aspirant interviews. About 2 weeks.

---

## 2. S01b: Kid Budget (separate parental-control listing)

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **"Limits that actually hold" cannot be delivered by a Play app without device-owner rights.** *Recall, to confirm in the OEM test:* safe mode disables third-party services and lets the kid uninstall; guest or second user profile has no service; force-stop from recents on some OEMs; OEM battery killers; factory reset. Family Link is enforced at account/system level and still gets "bypassed" reviews. A solo app will be bypassed more easily, and the 1★ reviews will say so. | **Change the promise.** (a) Target ages 6–12, where bypass skill is low. (b) "Hard to bypass and tells you when it was": heartbeat gap shown to the parent on next PIN entry. (c) PIN-gate own App-info, uninstall and Accessibility screens (allowed for parental control). (d) Optional "advanced kiosk" via device-owner setup for a dedicated tablet, as a later niche extra. |
| 2 | **Family Link is free, preinstalled-adjacent, 223.7M installs.** | Position as a **Family Link companion, not a replacement**: the two things Family Link lacks are feed-level blocking (YouTube without Shorts, Instagram without Reels) and group budgets ("all games 1h"). Lead the listing with "YouTube without Shorts for your child". This is FeedBlock's unique asset and no parental suite has it (dossier inference; check Qustodio/FamiSafe feature pages before claiming). |
| 3 | **No remote control.** Parents expect to change limits from their own phone. Tier A needs the child's phone in hand. | Offline TOTP unlock code read over a call (dossier idea) covers "10 more minutes". State "no account, set it on the child's phone" as the feature. Defer Firestore pairing: it triggers the monitoring rule and DPDP child-data duties. |
| 4 | **Repetitive-content risk** against FeedBlock (same engines). | Different user, onboarding, feature set and UI; no ads; different listing copy. Don't reuse screenshots or description text. |
| 5 | **Play review of a small new parental-control app using Accessibility to block uninstall.** Text allows it; reviewer practice unknown. | Declare as parental control in the Accessibility form, show the parent-consent flow and PIN gate in the video, persistent notification, visible icon. Tier A sends nothing, so the monitoring-tool flag should not apply (the policy targets apps that "collect… and transmit"). Ask Play support before launch. |
| 6 | **No ads means paid-only revenue**, and India conversion is low. | Price by region: ₹299 lifetime IN; $7–10 US/EU/Gulf. Revenue will come from outside India. Free tier: one budget plus Shorts block, to earn reviews. |
| 7 | **Kid-rated reviews will be 1★** (Family Link child app is 1.49★). | Single app installed on the kid's phone will collect these. Add a parent-side "rate us" prompt after PIN entry only. Accept a low rating floor; or ship a tiny parent "companion/guide" later. |
| 8 | Device Administrator as extra uninstall friction: Play's stance unverified. | Skip in v1. The Accessibility PIN gate is the policy-clean route for parental control. |

### Spot-checks
- ✅ Accessibility uninstall exception: "…unless authorized by a parent or guardian through a parental control app or by authorized administrators through enterprise management software" ([Play 9888170](https://support.google.com/googleplay/android-developer/answer/9888170?hl=en)). The same wording was not found on 10964491, so cite 9888170.
- ✅ Monitoring rule: "exclusively designed and marketed for parents to monitor their children"; "cannot be used to track anyone else (a spouse, for example) even with their knowledge and permission"; requires the IsMonitoringTool flag, persistent notification and unique icon ([Play 9888380](https://support.google.com/googleplay/android-developer/answer/9888380?hl=en)).
- ✅ Qustodio India ₹2,270/yr Basic, ₹4,050/yr Complete ([Qustodio](https://www.qustodio.com/en/premium/)).
- ✅ Family Link: "System apps can't have app limits placed on them"; "Unlimited time apps" exist ([help](https://support.google.com/families/answer/7103340?hl=en)).
- ⚠️ "No INTERNET permission" with Play Billing: unverified (see §0).

### Verdict: KEEP-WITH-FIXES
Keep as a separate Tier A listing, but pivot the pitch from "limits that hold" to "the Shorts/Reels filter and game budget Family Link doesn't have; no account". Build after Study Lock.

### Final score
P4, G3, R4, W4, B3, F4 = 6 + 4.5 + 15 = **25.5** (was 26.5). Fit drops 5→4: anti-tamper, parental-control review and a no-ads model are not things the builder has shipped. Gap stays 3 only because of feed-level blocking; on "limits that hold" alone it would be 2.

### Card (draft)
**Kid Budget (Tier A, separate listing).** Parents say limits don't hold ("My kid bypassed it in 17 minutes", Qustodio review) and Family Link can't limit system apps or block Shorts inside YouTube. Qustodio costs ₹2,270–4,050 a year and needs an account. Solution: on the child's phone, with no account, set group budgets ("games 1h"), block Shorts/Reels inside allowed apps, always allow dialler and maps; parent PIN and an offline unlock code. Play permits PIN-protecting uninstall only for parental-control apps, hence a separate, ad-free listing. Risk: safe mode and guest-user bypass. Fix: target ages 6–12, show "protection was off" to the parent. Weekend test: can a 14-year-old disable a prototype in 10 minutes on Xiaomi and Samsung?

---

## 3. S02: Scam Shield for parents (merge with L49 contacts-only screener)

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **Platform risk: Google is building this.** Verified trigger today is narrow (participating app + screen sharing + non-contact call, 30 s pause), but Google can widen it in any release. | Build what the OS won't: family-set PIN, night window, every money app, VoIP calls, calls from non-contacts not ringing. Keep the build small (4–5 weeks) so being overtaken costs little. |
| 2 | **Siren is stronger than the dossier says.** Play shows 4.5★ on 944 reviews, 1L+ downloads, **in-app purchases**, and "Siren Family… Guardian Alerts" for "parents, partner, friends". | Don't fight on detection or alerts. Position as **the offline, no-account, no-SMS-permission friction layer**. Siren needs an account/cloud (unverified) and reads calls/messages. |
| 3 | **Android already rings contacts only**: Do Not Disturb → calls from contacts (*recall*, standard on Android). | DND also mutes other sounds and is easily toggled by accident. The screener adds: reject or silence only calls, a missed-unknown digest with one-tap callback, "second call within 3 minutes rings", child-PIN on settings. Still, treat the screener as the **free hook**, not the paid value. |
| 4 | **Elders need some unknown calls** (courier, clinic, gas delivery, bank). Silencing all will get the app removed. | Default to "silence + digest", not reject. Repeat-caller rule. Numbers the parent has dialled ring back: the service is also given outgoing calls to non-contacts (doc: "For outgoing calls, no post-dial digits are passed"), so it can keep its own memory without READ_CALL_LOG (test on device). |
| 5 | **Only one app holds the call-screening role; Truecaller often has it in India** (inference in dossier). | App works in two independent halves. If the parent keeps Truecaller, run "money-app pause only". This is also why S02 and L49 must be **one app**: two listings would fight for the same role on the same phone. |
| 6 | **Bank apps may refuse to run** beside an app with overlay/Usage access. Hard evidence exists only for Accessibility. | Already the dossier's kill test (15 apps). Design is right: no Accessibility service, own full-screen activity rather than an overlay. If several banks object to the overlay permission, fall back to a full-screen-intent notification plus sound. |
| 7 | **A coached victim uninstalls it mid-scam.** Uninstall can't be blocked (not parental control; adult user). | Friction is still the product: every extra step breaks the scammer's script. Add a loud "Protection off: call Rahul" notification when a permission disappears. Be honest in copy: "adds a pause", never "prevents". |
| 8 | **Who pays?** Purchase happens on the parent's Play account; no ads allowed on this phone. | Sell during the setup visit: child pays by UPI or card in the Play sheet on the parent's phone (*recall*: Play India accepts UPI). One-time ₹199–299. Expect low revenue per install; value is reach, reviews and brand trust for the family of apps. |
| 9 | **Tier B "alert the child" was called "likely blocked" by the stalkerware rule.** Over-called. Siren ships adult-to-adult Guardian Alerts on Play today. But Play's own "Don't" list says "Track other adults, including spouses, even with their permission". | Keep v1 Tier A. A later Tier B has precedent and could send only safety events ("protection switched off"), not activity. Needs FCM or a Firestore listener; Spark has no Cloud Functions, so the child's app must hold a listener. Not needed for launch. |
| 10 | Adult-on-adult control optics (child locks parent's bank apps). | Parent consent screen in the parent's language, persistent notification, parent can always see what is locked and who holds the PIN. Offer "pause only, no PIN" as default; PIN lock is opt-in. |

### Spot-checks
- ✅ "only calls which are not in the user's contacts are passed for screening, unless the CallScreeningService has been granted… READ_CONTACTS"; restricted/unknown/payphone presentations are not passed; 5-second response ([CallScreeningService](https://developer.android.com/reference/android/telecom/CallScreeningService)).
- ✅ Google trigger: "When you launch a participating financial app while screen sharing and on a phone call with a number that is not saved in your contacts… The warning includes a 30-second pause" ([Google blog](https://blog.google/security/android-expands-pilot-in-call-scam-protection-financial-apps/)).
- ✅ Background activity start exception: "The app has the SYSTEM_ALERT_WINDOW permission granted by the user" ([background starts](https://developer.android.com/guide/components/activities/background-starts)).
- ⚠️ Siren "free, no IAP, no rating": the Play page shows in-app purchases, 4.5★, 944 reviews ([Play](https://play.google.com/store/apps/details?id=com.joinsiren.app&hl=en_IN)). Competitor is stronger; gap stays 2.
- ✅ Target API 36 required since 31 Aug 2026 ([Play 11926878](https://support.google.com/googleplay/android-developer/answer/11926878?hl=en)).

### Verdict: KEEP-WITH-FIXES, MERGE with L49
One separate APK, working name "Ring Guard / Parent Shield":
- **Free:** contacts ring, others silenced with a digest (this is L49; it also serves the edtech-sales-call and general spam audience, so installs don't depend on the two-person setup).
- **Family Pro (one-time):** money-app pause during any call including VoIP, night lock, child PIN, "call my son first" button, voice note from the child, screen-share banner (API 35+).
- It **cannot be a FeedBlock mode**: its premise is that no Accessibility service is installed, because bank apps react to one.

### Final score
P5, G2, R4, W3, B4, F4 = 7.5 + 3 + 15 = **25.5** (was 26.5). Fit 5→4: the call-screening role, call-state detection and a bank-compatibility matrix are new ground; only the Usage-access engine, billing and localisation carry over. The L49 merge fixes distribution but doesn't change the scores. Pain is the highest in this family; the score is capped by free rivals and platform risk.

### Card (draft)
**Parent Shield + contacts-only ringing (Tier A).** Hyderabad: 403 senior victims, Rs 102 crore lost in 19 months. Google's in-call warning covers only participating apps during screen sharing; Siren warns but needs the cloud. Nobody adds hard friction. Solution: a no-account app the adult child sets up once. Unknown callers don't ring (Android filters contacts itself, so no contacts or call-log permission). Opening any bank or UPI app during any call, or at night, shows a pause with "call my son first" and an optional PIN. No Accessibility service, because bank apps reject those. Risk: bank apps objecting to the overlay permission. Weekend test: throwaway APK against 15 Indian and Brazilian money apps on one phone; pass if 12 work.

---

## 4. S08: Betting-urge blocker

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **The "lock period" can't be enforced.** The dossier lists "strict and uninstall protection" as reused from FeedBlock. ❌ FeedBlock has no Device Admin code and its strict mode is in-app only. Play's Accessibility rule forbids blocking uninstall for a self-exclusion app. A gambler in an urge uninstalls in seconds. | Rivals use **Device Administrator** for this (confirmed in Gamban's and BetBlocker's Play text), so there is precedent, but it is new code, adds only one extra step, and Play's stance on new apps using it is unverified. Position honestly: "speed bump + urge delay + trusted-person PIN + streak that records tampering". Don't mirror the government's "irreversible" wording. |
| 2 | **Build reuse is overstated.** FeedBlock has no browser or URL-bar code; its service is limited by `packageNames` to feed apps. Betting needs 6+ browsers, Telegram, and on-screen keyword scans, each needing upkeep. | Scope v1: betting **app packages** (works today through the Usage-access guard) plus URL matching in Chrome and Samsung Internet only. Telegram keyword scan is opt-in and later. |
| 3 | **Reading browsers and Telegram is exactly the "monitors browser and other apps" optic** reportedly behind MeitY's 3-year Gamban block (dossier had *search summary* only). | Brazil first, India second. Narrow the service to named browser and betting packages; publish a plain "what we read" page; no ads, no analytics. |
| 4 | **Free charity incumbent** BetBlocker (359K installs, free). Gamban 974K, 4.12★. | BetBlocker is 3.42★ and both rivals run a VPN, which breaks connectivity and conflicts with the user's own VPN. Angle: **no-VPN, local lists (bets chinesas, tigrinho, satta/aviator), pt-BR and Hindi UI, urge tools**. The gap is real only if the list sample test shows incumbents miss local sites (dossier test 3). Run it first. |
| 5 | **Willingness to pay is weak.** Leaders earn under $10K/month (AppGoblin est.) at about 1M installs; users are often in debt; ads are ruled out; Brazil's paying evidence is iOS. | One-time R$19.90 / ₹149. Plan for hundreds of dollars a month. Consider the **family member** as payer ("trusted person" sets it up), which is where Kenya's proposed rules and Brazilian family pain point. |
| 6 | **List curation is an unending job** (mirror domains change weekly), and updates ship only through app updates if the app is offline. | Keyword and pattern rules over exact domains ("bet", "aposta", "tigrinho", "satta", "matka", "aviator" in host or title), with a user "report missed site" that adds a local rule. |
| 7 | **Brazil's legal status is in flux** (Sept 2026 provisional measure; sources conflict on scope). | Product works either way; if the ban stands, device-level blocking is the only self-exclusion left, which strengthens the case. |
| 8 | **Separate listing or FeedBlock mode?** The dossier says both. | Decide once: **validate inside FeedBlock** (a "Betting apps" block group plus a fake-door card; 2 days; zero new permissions). **Ship standalone only if it passes**, because the real product needs no ads (FeedBlock has AdMob), a wider Accessibility scope that should not be added to FeedBlock's declared narrow one, and its own pt-BR listing and keywords. The standalone differs enough (urge tools, counter, lock, lists) for the repetitive-content rule. |

### Spot-checks
- ✅ Brazil platform covers only operators authorised by SPA-MF, which have "até 72 horas" to block; live 10 Dec 2025 ([gov.br](https://www.gov.br/fazenda/pt-br/assuntos/noticias/2025/dezembro/plataforma-centralizada-de-autoexclusao-entra-no-ar-para-permitir-bloqueio-de-acesso-a-todos-os-sites-de-apostas)).
- ✅ BetBlocker 359K installs, 4.8K ratings, 3.42★, 47K MAU, +11K installs/week ([AppGoblin](https://appgoblin.info/apps/mobile.betblocker)). Note +11K/week for a free charity app: demand exists, and so does the free rival.
- ✅ Gamban 974K installs, 51K MAU, under $10K/month est., £24.99/yr or £2.49/mo ([AppGoblin](https://appgoblin.info/apps/com.gamban.beanstalkhps.gambanapp)).
- ❌ "Reused from FeedBlock: strict and uninstall protection": no such uninstall protection exists in the code.
- ⚠️ URL-bar reading "based on FeedBlock's existing view-reading": the technique carries over, the code doesn't.
- Not re-checked: Gamban's India unblock, MP 1.394, Exame's 700K figure (all were headline or single-source in the dossier; keep them out of the card's headline claim).

### Verdict: KEEP-WITH-FIXES, sequence last in this family
Brazil-first. Two-step: block group in FeedBlock as the test, standalone no-ads app only on a pass. If the list test shows BetBlocker already catches most local sites, fold it into FeedBlock as a free block group and stop.

### Final score
P4, G3, R4, W2, B3, F4 = 6 + 4.5 + 13 = **23.5** (was 26.5). WTP 3→2 (no Android paying evidence, leaders under $10K/month, no ads). Build 4→3 and Fit 5→4 (browser reading, Device Admin and list curation are new; the uninstall-protection reuse claim was wrong).

### Card (draft)
**Bet blocker without a VPN (Tier A, Brazil first).** Brazil had 25.2M online bettors in 2025; the government's self-exclusion covers only licensed operators, and people search for how to block "bets chinesas" on the phone. BetBlocker is free but 3.42★, and it and Gamban run a VPN that breaks connections. Solution: block betting apps and sites on-device through Accessibility, with local lists, a 10-minute urge delay, a money-saved counter and a trusted-person PIN, in Portuguese and Hindi; no ads. Risk: Play forbids blocking uninstall for self-exclusion apps, so the lock is a speed bump; say so. Weekend test: 50 Brazilian illegal-bet domains against BetBlocker and Gamban; proceed only if they miss 30% or more.

---

## 5. Cross-idea notes

### One app with modes, or separate listings?

| Product | Where it lives | Deciding constraint |
|---|---|---|
| Study Lock | Inside FeedBlock (premium) | 70% already built; a clone listing would breach the repetitive-content rule |
| Betting block group (test) | Inside FeedBlock | App-package blocking needs no new permission; cheap demand test |
| Kid Budget | Separate listing | Needs the parental-control exemption to PIN-gate uninstall; needs no ads (Families); "exclusively for parents" framing can't coexist with a self-control app |
| Parent Shield + L49 screener | One separate APK | Must have **no Accessibility service** (bank apps); one call-screening role per phone, so the two can't be two apps |
| Betting blocker (full) | Separate, only if validated | No ads; wider Accessibility scope; pt-BR listing |

So: **FeedBlock plus at most three siblings**, each with a different user (self, parent of a child, child of a parent, gambler or their family). That difference in user is also the defence against the repetitive-content rule.

### What actually carries over from FeedBlock (checked in the tree)
- **Usage-access guard** (`GuardService.kt`, 250 lines, polls `queryEvents`, foreground service, boot receiver): reused by all four. It currently sends the user Home; Kid Budget and Parent Shield need a new PIN/pause activity instead.
- **Accessibility feed engine** (`BlockerService.kt`, `FeedMatcher.kt`, `Rules.kt`): reused by Study Lock and Kid Budget as is. The betting blocker needs new browser rules. Parent Shield must not include it.
- **Schedules, Monk allow-list, Billing, 79 `values-*` locale folders, Robolectric tests:** reused everywhere.
- **Not present, must be written:** PIN storage and gate, heartbeat/tamper log, group time budgets, CallScreeningService, call-state detection, URL-bar matching, Device Admin.
- **Worth extracting first:** a small shared module (guard loop, PIN gate, heartbeat log, schedule). Study Lock pays for it; the siblings inherit it.

### Sequencing
1. **Now:** bump FeedBlock to target API 36 (blocks everything else).
2. **Study Lock in FeedBlock** (2 weeks): builds the PIN gate and heartbeat log that Kid Budget and Parent Shield reuse. Add the betting block group and fake doors for Kid Budget in the same release.
3. **Parent Shield + screener** (4–5 weeks) *if* the 15-app bank test passes. Highest pain in the family, cleanest policy position (no Accessibility, no sensitive permission groups), and the free screener gives it its own install funnel.
4. **Kid Budget** (4–6 weeks) after the 14-year-old bypass test. Highest WTP, but the riskiest review and the most 1★ exposure.
5. **Betting blocker standalone** only on a passed list test and fake door.

### Shared risks to watch
- **Accessibility policy tightening.** Three of four products depend on non-tool Accessibility use. The current text still allows declared, disclosed, rule-based use ([Play 10964491](https://support.google.com/googleplay/android-developer/answer/10964491?hl=en)). *Recall, unverified tonight:* newer Android versions restrict non-tool Accessibility services for users who switch on Advanced Protection. Parent Shield is the hedge: it uses none.
- **OEM background killers** hit every product; the heartbeat log doubles as the diagnostic.
- **Tamper honesty.** Only Kid Budget may block uninstall. Every other listing should say "adds friction", or the reviews will say it for them.

### Gaps left open
- Play review text for Android rivals (unreachable again).
- Whether Play Billing forces the INTERNET permission (build test, 10 minutes).
- Play's current stance on Device Administrator for new consumer apps (page not found tonight).
- Safe-mode, guest-user and force-stop behaviour per OEM (device test).
- Siren's account requirement and permissions.
