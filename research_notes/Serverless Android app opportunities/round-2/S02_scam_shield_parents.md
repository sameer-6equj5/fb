# S2 Scam Shield for parents (L02): Round 2 dossier

Researcher notes, 18 Nov 2026, written 05:25-05:45 IST. Sources fetched tonight via curl/WebFetch (HN Algolia items API, AppGoblin app pages, Google Play search/details HTML, developer.android.com, Google blog, Google suggest) plus 3 WebSearch calls. Android install figures are AppGoblin estimates. Play review snippets are the 3 reviews embedded in each Play details page (not a sample).

---

## 1. Verdict snapshot

**KEEP, with a pivot: from "warn about scams" to "hard family friction, no account, no Accessibility".** Google now ships the *warning* layer itself: a 30-second in-call warning when a participating money app is opened during screen sharing with a non-contact. As of Dec 2025 it is piloted in India only with Navi, Paytm and Google Pay, in Brazil with Itaú and Google Wallet, and in the UK and US; no 2026 partner list was found. Siren (India, 166K installs, free) already offers free "family guardian alerts" with live-call OTP/screen-share warnings. The gap left is what neither does: **calls from non-contacts don't ring, a child-set PIN or longer pause on *every* money app during *any* call (VoIP/WhatsApp included) and at night, all offline with no sign-up, in regional languages.** One new hard risk: some banking apps refuse to run while a third-party Accessibility service is on. So the app must be built on Usage access, its own full-screen activity, CallScreeningService and AudioManager, with no Accessibility service. Play's stalkerware rule bans adult-to-adult monitoring that transmits data, which makes Tier A (nothing leaves the phone) the safe shape. It also makes the cloud "alert the child" feature risky.

---

## 2. Demand evidence (≥3 independent kinds)

### Takeaway
The pain is severe and documented in police, regulator and press data in India and Brazil. Search phrasing shows adult children looking for a fix ("how to protect elderly parents from phone scams"). Forum evidence is older and leans US/Apple. Nobody has measured willingness to pay for an Android "parent mode" directly.

### Cited Findings
- **Official/press loss data, India.** Hyderabad: 403 cyber-fraud cases with victims aged 60+, Rs 102.02 crore lost, Jan 2025 to Jul 2026. Digital arrest accounts for 69 cases / Rs 31.93 crore and OTP fraud for 115 cases — [Telangana Today](https://telanganatoday.com/hyderabad-cybercrime-senior-citizens-lose-rs-102-crore-in-19-months) (Round 1 note 13). RBI: digital fraud was more than half of reported bank fraud in 2024 (13,516 cases, ~₹5.2bn). MHA: ~₹70bn lost to online scams in Jan-May 2025 — [TechCrunch, 20 Nov 2025](https://techcrunch.com/2025/11/20/google-steps-up-ai-scam-protection-in-india-but-gaps-remain). HelpAge 2025: ~66% of Indian elders find digital tools confusing, 51% fear making mistakes — [Outlook Money](https://www.outlookmoney.com/retirement/senior-living/cybercrime-against-seniors-in-india-why-seniors-need-digital-safety-training-now) (Round 1 note 02).
- **Official/press loss data, Brazil.** ADDP estimates 28M Pix-related scam cases in 2025, with 53% of victims over 50 (advocacy estimate) — [Portal Contabeis, Dec 2025](https://www.contabeis.com.br/noticias/74404/golpes-via-pix-28-milhoes-de-casos-em-2025-e-como-combate-los/) (Round 1 note 06).
- **Regulator flags the exact attack vector.** India's I4C has flagged AnyDesk, TeamViewer and QuickSupport as screen-sharing apps misused by scammers — [India TV, 21 Dec 2025](https://www.indiatvnews.com/technology/news/delete-these-3-dangerous-screen-sharing-apps-from-your-phone-now-government-alert-2025-12-21-1022715) (search-result summary; page not opened).
- **Platform owner treats it as a top problem.** Google and Itaú tested a screen-share alert in Brazil — [Olhar Digital, 14 Nov 2025](https://olhardigital.com.br/2025/11/14/seguranca/google-e-itau-testam-alerta-contra-golpe-da-tela-compartilhada-no-android/). The India pilot runs with Navi, Paytm and Google Pay — [TechCrunch](https://techcrunch.com/2025/11/20/google-steps-up-ai-scam-protection-in-india-but-gaps-remain). The US pilot began Dec 2025 — [Google blog, 3 Dec 2025](https://blog.google/security/android-expands-pilot-in-call-scam-protection-financial-apps/).
- **Search phrasing (Google suggest, 18 Nov 2026; shows rank only, not volume).**
  - en-IN "how to protect elderly parents from…" completes to "…scams", "…phone scams", "…financial scams".
  - en-IN "digital arrest" completes to "digital arrest scam", "…kya hota hai", "…meaning in hindi".
  - en-IN "scam protection app" completes to "…for android", "…free".
  - Hinglish "online fraud se kaise bache" completes to "…in hindi".
  - en-US "app to protect elderly" completes to "apps to protect elderly parents", "app to protect seniors from scams".
  - pt-BR "golpe idoso" completes to "golpe banco idoso", "idoso golpe pix", "golpe digital idosos". pt-BR "aplicativo para idosos" completes to "…android", "…para monitorar idosos", "…sos para idosos".
  - Source: [suggestqueries endpoint](https://suggestqueries.google.com/complete/search?client=firefox&q=how%20to%20protect%20elderly%20parents%20from&hl=en&gl=in). Note: "app to protect parents from…" returned no completions in IN, so the app-seeking phrasing is weaker than the problem-seeking phrasing.
- **Forum: HN "How to manage phones and PCs for elderly parents?" (Apr 2024, 278 pts, 370 comments)** — [HN 40127400](https://news.ycombinator.com/item?id=40127400). Mined via the [Algolia items API](https://hn.algolia.com/api/v1/items/40127400); full list in §11/Q4. Counts by keyword: 116 comments mention Apple/iPhone/iPad, 63 Android, 39 UI changes or updates confusing elders, 32 remote control or screen share, 24 lock-down/restrict/MDM, 19 scam/fraud, 8 bank, 5 launcher, 2 spam/unknown calls.
- **Forum: HN "How do you protect your parents from tech scammers?" (Jan 2020, 155 pts, 180 comments; older than 2024)** — [HN 21934736](https://news.ycombinator.com/item?id=21934736). 34 comments mention bank/limits/alerts/POA. 19 say "education". 7 mention call blocking or allow-lists. Quotes:
  - "I have my parents phone set up so only whitelisted numbers can phone in" (21935542).
  - "Is there a cellphone equivalent? Or an easy-to-manage whitelist?" (21938038).
  - A paid product: "For $15 a month they give seniors a 'personal secretary' who screens calls from unknown numbers" (PhoneScreen, 21935390).
- **Paid products bought by adult children (US).**
  - Carefull: $29.99/month, covers 2 people (e.g. you and a parent), monitors accounts, view-only alerts for trusted contacts — [getcarefull.com](https://www.getcarefull.com/).
  - Charlie (bank for seniors): "doesn't allow transactions while they are asleep… lets me be a co-pilot" (HN 40127400, comment 40131157).
  - EverSafe on iOS: 3 ratings — [iTunes search](https://itunes.apple.com/search?term=eversafe&country=us&entity=software&limit=5).
- **Play reviews of senior launchers ask for the "lock" features.**
  - BIG Launcher 5★: "WHAT IS MISSING… Locking volume…" (92-year-old mother).
  - Senior Safety Phone 4★: "PLEASE MAKE YOUR APP'S SETTINGS ICON PASSWORD PROTECTED!"
  - Senior Launcher (eldo) 5★: "with the operating system preventing the main 'pull down' settings being accessed, I will not be able to prevent my elder-folk from making inadvertent changes."
  - Source: Play details pages, embedded reviews ([BIG](https://play.google.com/store/apps/details?id=name.kunes.android.launcher.demo), [Senior Safety](https://play.google.com/store/apps/details?id=com.senior_safety_phone), [eldo](https://play.google.com/store/apps/details?id=com.eldo.launcher)).

### Inferences
- The pain is real and intense in India and Brazil (loss data plus platform and regulator action). The *buyer* is the adult child; US anchors show children pay $15-30/month for services. No India/Brazil WTP data exists.
- The HN audience mostly answers "buy them an iPhone" (116/370 mentions). That signal is US/EU, high-income and Apple-skewed, so it does not prove Android demand in India. India's own signal is the 21.5M-install government reporting app (Sanchar Saathi, §3) and the Siren/Quick Heal installs.

### Gaps
- No search-volume numbers (Trends unreachable). No Play review counts for scam-guard apps beyond the 3 embedded reviews. No Reddit/YouTube data.
- No primary source fetched for "digital arrest is mostly run over WhatsApp/Skype video calls". This is widely reported, but I did not verify it tonight.

---

## 3. Competitors verified

Installs, ratings and update dates come from AppGoblin pages fetched 18 Nov 2026 (`appgoblin.info/apps/<package>`). Packages were found via Play search pages for "scam protection for parents", "senior launcher", "elderly parents phone scam" and "anti fraud screen sharing alert" (en_IN), and "golpe idosos proteção" (pt_BR).

| App | Store link | Installs | Rating | Price model | Account needed? | Last update | Biggest weakness / gap vs S2 |
|---|---|---|---|---|---|---|---|
| **Android OS in-call protection** (Google; not an app) | [Google blog](https://blog.google/security/android-expands-pilot-in-call-scam-protection-financial-apps/) | All Android 11+ devices in pilot countries | n/a | Free, built in | No | Pilots: UK (May 2025, most major UK banks), BR and IN (Nov 2025), US (Dec 2025). Status as of Dec 2025; no 2026 update found except Itaú spoof-blocking (May 2026, below) | Fires only when **(a)** a *participating* app (IN: Navi, Paytm, Google Pay; BR: Itaú, Google Wallet) is opened **(b)** while screen sharing **(c)** on a call with a non-contact. Gives a 30 s pause, then the user can continue. No family control, no night window, no PIN. VoIP/WhatsApp coverage not stated |
| **Android 16 in-call blocks** | [Google blog May 2025](https://blog.google/security/whats-new-in-android-security-privacy-2025/) | Android 16 devices (~41.6% cumulative share ≥API 36, [apilevels.com](https://apilevels.com)) | n/a | Built in | No | 2025 | Blocks sideloading and Accessibility grants during calls; Play Protect can't be disabled during calls (Android 6+). Does not stop the victim from opening the bank app and paying |
| **Pixel Scam Detection (India)** | [TechCrunch](https://techcrunch.com/2025/11/20/google-steps-up-ai-scam-protection-in-india-but-gaps-remain) | Pixel 9+ only (Pixel <1% India share, 2024) | n/a | Built in | No | Nov 2025 | Off by default; Hindi/English only; unknown numbers only |
| **Siren: Scam & Fraud Protection** (Inedge Technologies, IN) | [Play](https://play.google.com/store/apps/details?id=com.joinsiren.app) | 166K (+5.6K/week) | Not on AppGoblin; 3 embedded Play reviews all 5★ | Free, "In-App Purchases: No, Ads: No" per AppGoblin | Unknown (web scan asks for a +91 phone number, [joinsiren.com](https://joinsiren.com)) | 2026-10-14 | **Closest competitor.** Family of 3 with "Guardian Alerts"; caller ID; "during calls checks… OTP arrivals, call forwarding, screen sharing and risky permission changes"; SMS/link checks. Gap: warns and alerts, but no hard friction (PIN/pause on bank apps), no allow-list ringing, cloud-dependent (caller ID, family). Likely heavy permissions (SMS, call) — unverified |
| **AntiFraud.AI by Quick Heal** (IN) | [Play](https://play.google.com/store/apps/details?id=com.quickheal.antifraud) | 848K | 4.00★ (2K) | Free + IAP (subscription; exact ₹ not isolable from page) | Unknown | 2026-08-31 | Antivirus-style suite (link scan, dark web, "secure payments"). 1★ reviews: "very poor customer support", "they scan mobile without permission… how can i trust this app" |
| **Trend Micro ScamCheck** | [Play](https://play.google.com/store/apps/details?id=com.trendmicro.fraudbuster) | 927K | 4.39★ (8.4K) | 30-day trial, then Individual/Family subscription | Yes (plans) — inferred | 2026-11-06 | Call blocking only in US/CA/JP/IT/TW; SMS filter needs default-SMS role; AI scan, deepfake video check. Not India-specific |
| **Scamless: AI Scam Detector** (Protexo) | [Play](https://play.google.com/store/apps/details?id=ai.protexo) | 21K | 4.37★ (220) | Free + IAP | Unknown | 2026-11-11 | Detector (reactive), not parent friction |
| **Truecaller** | [Play](https://play.google.com/store/apps/details?id=com.truecaller) | 1.9B | 4.45★ (29.9M) | Ads + IAP (~$1M+/mo est.) | Unknown tonight (recall: phone-number sign-up) | 2026-11-06 | Spam DB catches *known* spam; digital-arrest callers use fresh numbers (inference). Likely holds the call-screening role on many Indian phones, so it conflicts with S2's allow-list (§4) |
| **Should I Answer?** | [Play](https://play.google.com/store/apps/details?id=org.mistergroup.shouldianswer) | 2.3M | 4.06★ (96K) | Free + IAP | No (claims offline DB) | 2026-07-30 | Rating-database call blocker; no money-app friction |
| **Sanchar Saathi** (DoT, govt) | [Play](https://play.google.com/store/apps/details?id=com.dot.app.sancharsaathi) | 21.5M (+126K/week) | 193K ratings | Free | Unknown (not checked) | n/a | Fraud-reporting/telecom-safety app per its developer (DoT); feature list not fetched tonight; reporting rather than prevention (recall, unverified). Large install base shows Indians install anti-fraud apps |
| **BIG Launcher for Seniors** | [Play](https://play.google.com/store/apps/details?id=name.kunes.android.launcher.demo) | 2.1M | 4.23★ (8.1K) | Free demo + paid | No | 2026-10-24 | Simplicity, not scams; reviewers ask for volume lock |
| **BIG Phone for Seniors** | [Play](https://play.google.com/store/apps/details?id=name.kunes.android.launcher.bigphone) | 677K | 3.85★ | Free + IAP | No | 2026-10-26 | Dialer only |
| **Senior Launcher - Simple Phone** (eldo, IN dev) | [Play](https://play.google.com/store/apps/details?id=com.eldo.launcher) | 97K | 4.17★ (980) | Free trial, then "one time purchase" | No ("No ads and no accounts") | 2026-11-06 | Locks home screen to favourite apps/contacts, SOS. No scam/call layer. Uses Accessibility only for lock-screen action |
| **Senior Safety Phone** (Deskshare) | [Play](https://play.google.com/store/apps/details?id=com.senior_safety_phone) | 151K | 3.61★ | Ads + IAP | No | 2026-01-20 | "Settings not password protected" (review); volume lock exists |
| **Senior Home – Easy Launcher** | [Play](https://play.google.com/store/apps/details?id=com.seniorlauncher.app) | 29K | 4.44★ | Free + IAP | n/a | 2026-10-22 | Launcher only |
| **ONYPhone Senior Launcher** | [Play](https://play.google.com/store/apps/details?id=com.silveractivities.onyphone) | 38K | 3.38★ | Free + IAP | n/a | 2026-02-07 | Launcher only |
| **Bleta – Simple Smartphone** | [Play](https://play.google.com/store/apps/details?id=io.bleta.simplelauncher) | 176K | 3.94★ | Free | n/a | 2026-10-30 | Launcher only |
| Tiny scam apps (ScamSecurity 838, ScamDrill 354, FraudGuard 70, OneGuard 35 installs) | AppGoblin | <1K each | none | IAP | n/a | 2026 | Wave of new 0-rating entrants in 2026 (same glut pattern as theme 9) |
| **AppLock** (DoMobile/PIPS) | [Play](https://play.google.com/store/apps/details?id=com.domobile.applockwatcher) | 335.8M | 4.28★ | Ads + IAP | No | 2026-10-30 | Already covers "PIN-hide money apps" generically, but has no call/time context and is ad-heavy |
| Carefull (US, service) | [site](https://www.getcarefull.com/) | iOS "Carefull Companion" 3 ratings | — | $29.99/mo | Yes (bank linking) | 2026-11-06 (iOS) | US-only, cloud, bank-linking. Price anchor only |

### Takeaway
A search *did* find competitors. Siren (free, family, live-call warnings, India) and Google's OS pilot cover the "warn" job. Senior launchers cover "simplify". **None found combines call allow-list + child-set money-app lock tied to call state + no account/offline.** Brazil: the pt_BR search surfaced no scam-friction app for elders, only launchers, app lockers and Pix announcer apps.

### Gaps
- Siren's account requirement, permissions and paid tier were not verifiable (Play page JS; site silent).
- Quick Heal's exact price could not be isolated: the Play HTML mixes IAP ranges of recommended apps.
- Brazilian banks' own "modo rua"/night-limit features were not checked tonight.

---

## 4. Feasibility (Tier A, no server)

### Takeaway
Every core feature has an official API that works without Call-log, SMS, Contacts or Accessibility permissions. The two technical risks are: banks' anti-tamper SDKs reacting to our permissions, and the single-holder call-screening role (Truecaller conflict).

### Cited Findings
- **Allow-list calls without READ_CALL_LOG / READ_CONTACTS.**
  - CallScreeningService (API 24+, role via `RoleManager.ROLE_CALL_SCREENING`, API 29+): "only calls which are not in the user's contacts are passed for screening, unless the CallScreeningService has been granted READ_CONTACTS". So **with no Contacts permission the OS itself does the allow-list**: saved contacts ring normally and only unknown numbers reach us.
  - The service gets only direction, verification status, timestamps and the handle (number). It must answer within 5 s. Restricted, unknown and payphone numbers are *not* passed to it.
  - Source: [CallScreeningService reference](https://developer.android.com/reference/android/telecom/CallScreeningService).
  - Responses: `setDisallowCall`, `setRejectCall`, `setSilenceCall`, `setSkipCallLog`, `setSkipNotification`. "Silence unknowns" is therefore one line — [CallResponse.Builder](https://developer.android.com/reference/android/telecom/CallScreeningService.CallResponse.Builder).
- **"Hidden-number calls" are not screenable.** Calls with restricted or unknown presentation skip the screening service (same page). The user must rely on the OS/dialer setting for those (inference).
- **Detect an active call, including VoIP, with no permission.** `AudioManager.getMode()` returns `MODE_IN_CALL` or `MODE_IN_COMMUNICATION` ("an audio/video chat or VoIP call is established"). `addOnModeChangedListener` (API 31) pushes changes — [AudioManager](https://developer.android.com/reference/android/media/AudioManager). No permission is listed for getMode. TelephonyCallback with READ_PHONE_STATE is an optional cross-check for carrier calls.
- **Detect screen sharing of our own screen.** Android 15 `WindowManager.addScreenRecordingCallback` fires when the app's own activities are visible in a screen recording. It requires `DETECT_SCREEN_RECORDING` — [WindowManager](https://developer.android.com/reference/android/view/WindowManager), [Android 15 features](https://developer.android.com/about/versions/15/features). So the interstitial can say "your screen is being shared right now" on API 35+.
- **Overlay vs banks' anti-overlay defences.**
  - Apps can call `Window.setHideOverlayWindows(true)` (API 31, permission HIDE_OVERLAY_WINDOWS) to hide non-system overlays above their window — [Window](https://developer.android.com/reference/android/view/Window).
  - Android 12+ blocks touches passing through non-trusted SAW overlays of opacity ≥0.8 — [Tapjacking guidance](https://developer.android.com/privacy-and-security/risks/tapjacking).
  - Android 14's `accessibilityDataSensitive` hides sensitive views from non-tool Accessibility services. On Android 16 it also blocks injected gestures (same page).
  - **Design consequence:** don't *draw over* the bank app. When the bank app comes to the foreground during a call, launch our own full-screen Activity, which pushes the bank app to the back. FeedBlock already does this with Usage access + SAW. Our interstitial is our own window, so the bank's hide-overlay flag does not apply (inference from the API description).
- **Bank anti-tamper SDKs react to Accessibility (hard evidence) and review overlays (softer).**
  - "Some banking applications block access when Accessibility permissions are enabled for other apps" — [Salestrail KB](https://www.salestrail.io/knowledge-base/why-cant-i-access-my-banking-or-payment-app-because-of-salestrail-recorder-apk).
  - UAE's FAB temporarily blocks mobile banking on "a security risk"; tells users to turn off Accessibility for unknown entries and to *review* overlay/SMS/screen-recording permissions — [FAB](https://www.bankfab.com/en-ae/personal/help-and-support/fraud-and-security/android-unsafe-apps).
  - India: an IndusInd Indie update showed "Untrusted screen reader detected" to TalkBack users, suspected OneSpan App Shield (user forum report) — [Technofino](https://technofino.in/community/threads/indusind-indie-app-update-locks-out-blind-users-a-serious-accessibility-crisis.40899/latest) (search summary).
  - Indian malware (GhostBat, 60 banking/UPI apps; Drinik, 18 banks) abuses Accessibility, which is why banks watch for it — [Cyble](https://blog.cyble.com/2022/10/27/drinik-malware-returns-with-advanced-capabilities-targeting-indian-taxpayers/), [BleepingComputer](https://www.bleepingcomputer.com/news/security/drinik-android-malware-now-targets-users-of-18-indian-banks/amp/) (search summaries).
- **Starting our activity from the background still works with SAW (as of the current docs).** The BAL exceptions list includes "The app has the `SYSTEM_ALERT_WINDOW` permission granted by the user", with no visible-window condition — [Background activity starts](https://developer.android.com/guide/components/activities/background-starts).
  - Android 15 narrowed SAW only for **foreground-service** starts. Apps targeting 35+ "need to have the SYSTEM_ALERT_WINDOW permission and also have a visible overlay window" to start an FGS from the background — [Android 15 behavior changes](https://developer.android.com/about/versions/15/behavior-changes-15).
  - Design: start the monitoring FGS from the foreground during setup and keep it sticky. Don't rely on background FGS restarts.
  - PendingIntent launches need explicit BAL opt-ins on targets 34/35+ (same BAL page).
  - Android 17 / target 37 adds opt-in in-task hijack rules for the *target* app. Banks may adopt them, but our separate-task activity is not "in-task" (inference).
- **Covering other apps with a PIN screen already works at scale:** AppLock (PIPS/DoMobile) has 335.8M installs ([AppGoblin](https://appgoblin.info/apps/com.domobile.applockwatcher)). Its description (as captured) does not name banking/UPI apps, so this proves the mechanism, not bank compatibility. It also means a plain "PIN-lock money apps" feature is commoditised; S2's value is the *call/night context* and the allow-list.
- **Android 16 blocks granting Accessibility during calls** — [Google blog](https://blog.google/security/whats-new-in-android-security-privacy-2025/). Irrelevant if we don't use it. If we did, setup would have to happen off-call.
- **Device share (cumulative, global, [apilevels.com](https://apilevels.com), Nov 2026):** ≥API 29 (Android 10) 96.6%; ≥API 30 93.5%; ≥API 31 87.4%; ≥API 35 57.9%. India-specific split not found.
- **Play target:** new apps and updates must target API 36 since 31 Aug 2026 ([apilevels.com](https://apilevels.com)). The builder's FeedBlock is at 35 and will need a bump.

### Inferences (design)
- **minSdk 29**: needed for the ROLE_CALL_SCREENING request; covers ~96.6% of devices. Use the mode listener on 31+ and poll on 29-30.
- **Permissions:** PACKAGE_USAGE_STATS (Usage access), SYSTEM_ALERT_WINDOW (lets our activity start from the background; FGS started from the foreground at setup), FOREGROUND_SERVICE (specialUse type; type choice unverified), call-screening role, POST_NOTIFICATIONS, DETECT_SCREEN_RECORDING (35+), optional READ_PHONE_STATE. **No** Accessibility, SMS, Call log, Contacts or INTERNET (the last is optional: no-network is a marketing point, theme 6).
- **Offline:** 100% offline. Rules live on the device. The child configures on the parent's phone, protected by a child PIN. No remote changes (that would be Tier B, see §11).
- **Role conflict:** only one app holds ROLE_CALL_SCREENING. If the parent uses Truecaller for caller ID, S2 must either take the role (losing Truecaller's spam labels) or run "money-app friction only" mode. Truecaller holding that role is an inference; verify on a device.
- **Unknown callers on WhatsApp** cannot be screened (no API). The fallback is friction on money apps whenever `MODE_IN_COMMUNICATION` is active.

### Gaps
- No device test yet of whether YONO, PhonePe, BHIM, HDFC, ICICI, Nubank, Itaú etc. refuse to run with a *Usage-access/SAW* app installed. This is the kill test (§8).
- Whether WhatsApp sets `MODE_IN_COMMUNICATION` on all OEMs is expected from the API doc but untested.

---

## 5. Play policy & legal risks

| Risk | Official link | Mitigation |
|---|---|---|
| Accessibility API restricted; declaration + video; "isAccessibilityTool" only for disability apps; autonomous agentic use banned | [Play: Use of AccessibilityService API](https://support.google.com/googleplay/android-developer/answer/10964491) | **Don't use Accessibility at all.** This also avoids bank RASP blocks and Android 16's in-call grant block |
| Call screening role: Play restricts SMS/Call-log groups to default handlers plus listed exceptions. One listed exception is "Caller ID, spam detection, and/or spam blocking" (READ_CALL_LOG, PROCESS_OUTGOING_CALLS) | [Play: Use of SMS or Call Log permission groups](https://support.google.com/googleplay/android-developer/answer/10208820) | Don't request READ_CALL_LOG or READ_CONTACTS; the OS contact filter (§4) does the allow-list. If a call-log feature is ever needed, the spam-blocking exception exists (declaration form). No page found tonight on a declaration for the ROLE_CALL_SCREENING role itself; check in Console |
| Usage access: no Play declaration page found (Round 1 [12]); Data safety must disclose | [Play Data safety](https://support.google.com/googleplay/android-developer/answer/10787469) | Declare "no data collected/shared"; show a prominent in-app explanation (FeedBlock precedent) |
| **Stalkerware**: Play "prohibits apps from monitoring another individual by collecting and transmitting personal and sensitive user data, unless the app is exclusively designed and marketed for parents to monitor their children or enterprise…". Monitoring apps "cannot be used to track anyone else (a spouse, for example) even with their knowledge and permission" | [Play: Malware → Stalkerware](https://support.google.com/googleplay/android-developer/answer/9888380) | **Strong reason to stay Tier A.** Nothing is transmitted, so the app is not "collecting and transmitting… for monitoring". A Tier B "alert the child when the parent opens the bank app during a call" feature would plausibly fall under this ban (adult→adult). Keep everything on-device. Show a visible persistent notification and a parent consent screen; never hide the icon |
| Impersonation / misleading claims (bank, police, govt logos; "blocks all scams") | [Play: Deceptive Behavior](https://support.google.com/googleplay/android-developer/answer/9888077), [Misrepresentation](https://support.google.com/googleplay/android-developer/answer/9888689) (Impersonation page linked from the same menu; not fetched) | No bank or police logos. Say "adds a pause", not "guarantees". Don't imply links to DoT/Sanchar Saathi or RBI |
| Repetitive content vs FeedBlock | [Play spam/repetitive content](https://support.google.com/googleplay/android-developer/answer/9899034) | Distinct listing, purpose and features (calls + money apps), not a FeedBlock re-skin |
| New target API 36 | [apilevels.com](https://apilevels.com) | Bump targetSdk; test the Android 16 background-activity and overlay behaviour |
| India DPDP: on-device only, so no data fiduciary role (Round 1 inference, not legal advice) | Round 1 [02][12] | Keep it serverless; no analytics SDK in v1 |

---

## 6. Money

### Cited Findings
- US anchors: Carefull $29.99/mo for 2 people ([getcarefull.com](https://www.getcarefull.com/)); PhoneScreen $15/mo (2020, HN 21934736); Trend Micro ScamCheck Individual/Family subscription after a 30-day trial ([Play](https://play.google.com/store/apps/details?id=com.trendmicro.fraudbuster)).
- India: Siren is free with no IAP per AppGoblin. Quick Heal AntiFraud.AI is free + IAP subscription (848K installs). eldo Senior Launcher is free trial + "one time purchase" ([Play](https://play.google.com/store/apps/details?id=com.eldo.launcher)). Round 1 India anchors ₹49-299, lifetime-skewed (theme 9, [12]).
- Brazil anchor R$12.99 (Round 1 [06]).

### Inferences (estimates, labelled)
- **Model:** free core (silence unknown callers + pause on money apps during any call) to win installs and reviews against the free Siren. **"Family Pro" one-time**:
  - Child PIN-lock on money apps
  - Night window (e.g. 21:00-07:00)
  - 2-minute "call your son first" pause with a one-tap call to the child
  - Settings lock
  - Recorded voice message from the child in their language
  - Screen-share detection banner
  - Price: ₹199-299 IN / R$19.90 BR / $9.99 US (estimate from anchors above).
- **No AdMob on the parent's phone.** Ads are themselves a scam vector and would undercut trust (HN 40133949: "make sure ad blockers are installed"). This breaks with FeedBlock's ad model; revenue comes from the child's one-time purchase only.
- **Who pays, mechanically:** with no account and no server, the IAP happens on the *parent's* phone, normally through the parent's Play account and country pricing. So NRI children do **not** automatically pay US prices. The child pays by entering their own payment method during setup, or by Play gift card. Play Billing has no "pay from another device" without a backend (inference; verify Play family-payment options).
- Realistic expectation (estimate): free incumbents and the OS pilot cap conversion. Upside is the "set up during a visit" moment, when the child is holding the parent's phone.

### Gaps
- No India/Brazil WTP data for parent-protection apps. Siren's revenue model is unknown.

---

## 7. MVP build plan (solo, Kotlin/Compose)

| Week | Deliverable | FeedBlock reuse |
|---|---|---|
| 1 | Setup wizard run by the child: role request (call screening), Usage access, SAW, notifications; child PIN; parent consent screen; 50-language strings | Onboarding/permission flows, localisation pipeline, Play Billing |
| 2 | Money-app detector: curated package list (IN: YONO, PhonePe, GPay, Paytm, BHIM, Navi, top bank apps; BR: Nubank, Itaú, BB, Caixa, Bradesco, Inter, Mercado Pago) + "add any app". Usage-event foreground detection triggers our full-screen interstitial when (call active via AudioManager) OR (night window) | Usage-access + overlay/activity engine, schedule logic |
| 3 | CallScreeningService: contacts ring; unknowns silenced or rejected with a "missed unknown call" digest. Optional full-screen "Do not share OTP; police never arrest on video call" card when an unknown call is allowed through | New code, small |
| 4 | Pause UX: 30/60/120 s countdown, "Call [child] now" button, PIN override, Android 15 screen-recording banner; Robolectric tests; Play listing | Robolectric harness, ASO pipeline |
| 5 (buffer) | OEM battery-killer handling (Xiaomi/Realme/Samsung), device-farm test with 15 money apps | FeedBlock OEM workarounds |

**Estimate: 4-5 weeks to v1** (Round 1 B3 was conservative: no Accessibility service and a smaller surface than FeedBlock).

---

## 8. Weekend validation test

1. **Kill test, Saturday (half a day).** Build a throwaway APK with Usage access + SAW + call-screening role. Install the 10 IN + 5 BR money apps on one cheap Android 14/15 phone. Record for each: does it launch, log in and pay ₹1 / R$0.01 with our app installed and permissions granted? Does it show "overlay/unsafe app" warnings? **Pass:** ≥12/15 work. If several block SAW, pivot to a notification + sound-only cue ("You are on a call. Close this app.") and test again.
2. **Android 16 / target-36 test.** Run steps 1-3 on an Android 16 phone with a targetSdk 36 build, not only Android 14/15. Background-launch and FGS rules (§4) changed at 35.
3. **Role test.** On a phone with Truecaller holding the screening role, check what the role request does and how it is shown to the user. Decide the default mode.
4. **Demand test, Sunday.**
   - Publish a landing page (static, free host) with headline "Your parents' phone: unknown callers don't ring, bank apps pause during calls. No sign-up." Add a ₹199 / $9.99 "notify me" form (Google Form).
   - Post in 3 places: r/india or r/IndianStreetBets-style family threads (Reddit posting likely works even though reading was blocked for research), a large Indian WhatsApp/Telegram parents' or NRI group, and Brazilian Facebook groups for "filhos de idosos".
   - Target: ≥100 sign-ups, or ≥5% click-to-signup, in 48 h.
5. **Closed-testing Play listing** (if the account needs the 12-tester/14-day rule, start it this weekend). Use the testers as first reviewers.

---

## 9. Key numbers
- Hyderabad: 403 senior victims / Rs 102 crore in 19 months. BR: 28M Pix scam cases, 53% of victims 50+. Google's India in-call pilot covers only 3 apps (Navi, Paytm, Google Pay); Pixel AI detection <1% of Indian phones.
- Closest competitor Siren: 166K installs, free. Senior launchers top out at 2.1M (BIG Launcher). Carefull charges $29.99/mo in the US.
- minSdk 29 covers ~96.6% of devices. No Accessibility, SMS, Call-log or Contacts permission needed.

---

## 10. Re-score (1-5), Total = 1.5·P + 1.5·G + R + W + B + F

| Dim | R1 | R2 | Justification |
|---|---|---|---|
| Pain (P) | 5 | 5 | Life-savings losses in police/RBI/MHA data in IN; 28M cases in BR; Google and banks treat it as priority |
| Alternatives gap (G) | 3 | **2** | Searched: Siren (free, family alerts, live-call warnings) + Google OS pilot cover "warn". Remaining gap is narrower: hard friction, allow-list ringing, offline/no account, regional languages, VoIP calls, non-participating banks. Moved G from 3 to 2, i.e. −1.5 on the weighted total. Not to 1, because the friction gap is real and unclaimed |
| Reach (R) | 4 | 4 | 60+ population 163-173M IN (Round 1 [13]) plus BR; but a two-person setup (child must configure) |
| WTP (W) | 3 | 3 | US children pay $15-30/mo for services; India incumbents are free; one-time ₹199-299 untested |
| Build speed (B) | 3 | **4** | 4-5 weeks; no Accessibility declaration; all APIs documented; risk sits in device testing, not code |
| Fit (F) | 5 | 5 | Usage access + full-screen activity engine, Play Billing, localisation, Robolectric all reused |
| **Total** | 27.0 | **26.5** | −0.5: competitor discovery (G −1 point = −1.5 weighted) partly offset by easier build (B +1) |

---

## 11. Answers to the Round 2 questions (§3) and open questions

**Q1. Do Indian/Brazilian banking & UPI apps block or detect overlays?**
- **Partly yes; it depends on the app.**
- The OS gives banks `setHideOverlayWindows` (API 31+) and blocks opaque overlay touches by default on Android 12+ ([Window](https://developer.android.com/reference/android/view/Window), [Tapjacking](https://developer.android.com/privacy-and-security/risks/tapjacking)).
- Bank anti-tamper SDKs (e.g. OneSpan App Shield, per an Indian user report) react to *Accessibility* services. Overlays are "reviewed" (FAB), and blocking is not documented.
- Existence proof: app lockers already cover arbitrary apps with a PIN screen at scale (AppLock, 335.8M installs). Bank compatibility is not proven by this.
- **Design answer:** don't overlay the bank app. Cover it with our own activity and avoid Accessibility. Per-app behaviour in IN/BR is **unverified**; that is the weekend kill test.

**Q2. Does Android 15/16 already ship call-time anti-scam protection?**
- **Yes, partially (status as of Dec 2025; no 2026 partner/trigger update found):**
  - **Trigger conflict:** Google's own posts say the warning needs a participating app opened *while screen sharing and on a call* with a non-contact ([Dec 2025](https://blog.google/security/android-expands-pilot-in-call-scam-protection-financial-apps/)). India TV ([8 Dec 2025](https://www.indiatvnews.com/technology/news/googles-new-android-safety-feature-warns-users-when-opening-banking-apps-during-unknown-calls-2025-12-08-1020795)) first says opening a supported app during an unknown call is enough, then quotes Google's screen-sharing wording. I follow the primary source. If the trigger is really "call OR screen share", the "scammer dictates verbally" gap closes for participating apps only.
  - Android 16 blocks sideloading and Accessibility grants during calls; Play Protect can't be disabled during calls on Android 6+.
  - On Android 11+, a 30 s warning appears when a *participating* money app is opened while screen sharing with a non-contact: UK; BR with Itaú/Google Wallet; IN with Navi/Paytm/Google Pay; US from Dec 2025.
  - Pixel 9+ AI call scam detection in India (Hindi/English, off by default).
- **Not covered:** non-participating apps (most Indian banks; PhonePe and BHIM are not named in any source, which is an inference from the partner lists), no screen-sharing (scammer dictates the steps verbally), VoIP calls (not stated), night-time, family-set PIN/locks, unknown callers ringing at all.
- Sources: [Google blog Dec 2025](https://blog.google/security/android-expands-pilot-in-call-scam-protection-financial-apps/), [May 2025](https://blog.google/security/whats-new-in-android-security-privacy-2025/), [TechCrunch](https://techcrunch.com/2025/11/20/google-steps-up-ai-scam-protection-in-india-but-gaps-remain), [Olhar Digital](https://olhardigital.com.br/2025/11/14/seguranca/google-e-itau-testam-alerta-contra-golpe-da-tela-compartilhada-no-android/).
- Brazil, newest item found: from 12 May 2026, Android 11+ automatically blocks calls spoofing Itaú's inbound-only numbers for users with an Itaú app. Blocked calls don't ring and appear only in call history. The article does not cover app-open warnings — [Forbes Brasil, 13 May 2026](https://forbes.com.br/forbes-money/2026/05/itau-e-google-se-unem-para-barrar-golpe-do-falso-gerente-antes-do-alo/).
- Brazil extras (search summaries only): Itaú's central numbers are integrated so spoofed "Itaú" calls get blocked on Android 11+ ([Tecnoblog](https://tecnoblog.net/noticias/itau-e-google-fecham-parceria-contra-chamadas-falsas-no-android/)), and there are "verified financial calls" with BB/Itaú ([letsmoney](https://letsmoney.com.br/noticias/android-chamadas-verificadas-bb-itau/)).

**Q3. Can an allow-list CallScreeningService work without READ_CALL_LOG / READ_CONTACTS?**
- **Yes.** Without READ_CONTACTS the OS sends only non-contact calls to the service ([CallScreeningService](https://developer.android.com/reference/android/telecom/CallScreeningService)). "Allow contacts, silence or reject the rest" therefore needs only the role.
- Limits: one role holder (Truecaller conflict); no withheld numbers; no WhatsApp/VoIP calls; 5 s response deadline.

**Q4. What does HN 40127400 say families lack?** Mined 370 comments:
- **(a) Simplicity that survives app updates.** 39 comments on UI/updates confusing elders, e.g. "every month… apps like WhatsApp keep messing with the UI" (40128821) and "'My xyz application has gone'… dragged to another screen" (40137901). Feature: lock the home layout.
- **(b) Remote help.** 32 mentions of remote control or screen share (AnyDesk, TeamViewer, RustDesk). But remote tools are themselves the scam vector: "followed 'Apple Support's' instructions to download a new RD app and give them full control" (40134331).
- **(c) Lock-down.** 24 mentions (MDM, standard accounts, kiosk).
- **(d) Financial guardrails.** "Avoiding scammers likely requires restricting access to their finances… power of attorney" (40133565). Charlie bank's "no transactions while they are asleep" (40131157).
- **(e) Network-level filtering** (Pi-hole/NextDNS, 40129761, 40134033).
- **(f) Play friction for builders.** A developer's one-button "send photo" app was refused because "SMS apps on the Play Store have to implement ALL SMS functionality" (40127950).
- Calls/unknown callers come up in only 2 comments. The 2020 thread (21934736) has the call allow-list ask.
- **Implication:** the night-time money lock (Charlie analogue) and the home-layout lock are validated asks. Remote help is out of scope for Tier A.

**Q5. Competitors incl. senior launchers; any priced product bought by adult children?**
- See §3. Launchers: BIG Launcher 2.1M, Bleta 176K, Senior Safety Phone 151K, eldo 97K. Scam apps: Trend Micro 927K, Quick Heal 848K, Siren 166K.
- Priced and bought by children: Carefull $29.99/mo (US), PhoneScreen $15/mo (2020), BIG Launcher paid licence, eldo one-time purchase.
- No Brazilian scam-friction app for elders found.

**Open questions**
1. Per-app behaviour of the 15 IN/BR money apps with SAW + Usage access granted (kill test).
2. Siren's sign-up requirement, permissions, paid tier and real rating. Is it adding hard friction?
3. Does Play require any declaration for ROLE_CALL_SCREENING apps? Exact stalkerware policy wording for a parent-installed app.
4. Do WhatsApp/Meet calls set `MODE_IN_COMMUNICATION` reliably on Xiaomi, Samsung, Realme and Vivo?
5. Will Google extend the in-call warning to all money apps or non-screen-share calls? That would shrink the gap further. Watch the Android 17 notes.
6. Tier B option: remote rule changes and "parent tried to open the bank app during a call" alerts to the child via FCM. This is the feature Siren offers free. It needs Firestore/FCM and DPDP review, and is **likely blocked by Play's stalkerware rule** (adult monitoring; see §5). How Siren frames it to pass review is unknown. Not costed tonight.
7. **Tamper risk:** without Accessibility or device admin, a coached parent can uninstall the app or revoke Usage access/role mid-scam. Mitigation ideas:
   - When the role or Usage access disappears, show a loud persistent notification ("Protection off: call Rahul").
   - On next open, detect that permissions are missing and ask for the child PIN.
   - Usage access can show a "Settings opened during a call" interstitial (Settings package in the foreground), but cannot see which Settings page without Accessibility.
   - Device-owner mode is out of scope.
   - Untested.
8. **How does the child actually pay** (parent's Play account vs child's card vs gift card)? Affects price region and conversion.
9. Brazil: regulator-mandated night-time Pix limits and bank "modo rua" features overlap the "night window" pitch. bcb.gov.br/estabilidadefinanceira/pix returned only a JS shell tonight.
