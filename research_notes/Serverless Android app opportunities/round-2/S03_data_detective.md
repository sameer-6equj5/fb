# S3 Data Detective (L06): "why did my data finish?" (Tier A, monitor-only)

Round 2 deep dive. Researcher run 05:24 to ~05:45 IST, 2026-11-18. Sources are WebFetch on official docs, appgoblin, Uptodown, Google suggest, Play help pages and news. Only one WebSearch was used (it returned links and snippets only). Labels used below: [OFFICIAL] means an official doc was opened; [TRACKER] means appgoblin estimates; [SNIPPET] means search-result text only, page not opened; [INFERENCE] means my reasoning, not a source.

---

## 1. Verdict snapshot

**Keep, but change the positioning** from "data usage monitor" to **"Bundle Coach for prepaid users": a local-language, low-end-phone tool that explains where the bundle went.**

- Why keep: the pain is real and daily. Nigeria's regulator and press confirm it, and autocomplete shows it in Nigeria, Kenya and India (Hindi/English). The core API works with Usage access only, which the builder already ships in FeedBlock.
- What changed: Round 1 said "no tool ties usage to the bundle". **That is wrong.** About 30 Play apps already do per-app data tracking with limits. Two big ones are free with no ads: My Data Manager has 17.4M installs and GlassWire has 3.7M. Comparable apps with about 3M installs earn an estimated <$10K a month. So the gap score and the willingness-to-pay score both go down.
- Why this is not a drop: no hard blocker was found. The remaining gap is positioning, not technology:
  - African-language UI (Hausa, Yoruba, Igbo, Swahili, Amharic, Arabic);
  - support for several bundles at once with their own expiry dates (daily, weekly, night or social bundles);
  - "why it went" explanations built on the regulator's own list of causes;
  - a small footprint for Go-class phones.

---

## 2. Demand evidence (at least 3 independent kinds)

| Kind | Evidence | Number | Source (year) |
|---|---|---|---|
| Search autocomplete, Nigeria | Query "why is my data finishing". The top 10 suggestions include carrier-specific ones: "…so fast on mtn", "…on glo", "…on airtel", "…on my phone" | 10 of 10 suggestions are about the pain; 3 name Nigerian carriers | [Google suggest gl=ng](https://suggestqueries.google.com/complete/search?client=firefox&q=why%20is%20my%20data%20finishing&hl=en&gl=ng) (fetched 2026-11-18) |
| Search autocomplete, Kenya | "my data is finishing fast", "…what should i do", "my mtn data is finishing fast" | 10 suggestions, at least 5 about the pain | [Google suggest gl=ke](https://suggestqueries.google.com/complete/search?client=firefox&q=my%20data%20is%20finishing&hl=en&gl=ke) (2026) |
| Search autocomplete, India | English: "which app is consuming my data" gives 10 suggestions, including "which app is using all my data" and "which app consumes data the most in nigeria". Hinglish: "data jaldi khatam" gives 10 suggestions ("…kyu hota hai", "…hone se kaise roke") | 10 + 10 | [suggest gl=in EN](https://suggestqueries.google.com/complete/search?client=firefox&q=which%20app%20is%20consuming%20my%20data&hl=en&gl=in); [suggest gl=in HI](https://suggestqueries.google.com/complete/search?client=firefox&q=data%20jaldi%20khatam&hl=hi&gl=in) (2026) |
| Regulator statement | Nigeria's NCC published 7 causes of fast data depletion: background activity, self-triggered updates, location tracking, in-app ads, roaming, malware, heavy use. It did so "amid rising complaints from consumers about the swift exhaustion of their data bundles" | 7 causes | [Legit.ng, 18 Jun 2024](https://www.legit.ng/business-economy/technology/1597822-ncc-explains-nigerians-reasons-quick-depletion-data) |
| Press, price shock | Weekly 15GB plan went from about N2,000 to N6,000. Users say plans "used to last the full month" and they are now "out of data after just two weeks" | 3x price rise | [Pulse.ng, 5 May 2026](https://www.pulse.ng/story/why-data-is-expensive-in-nigeria-and-why-it-finishes-fast-2026050512205354893); [Legit.ng, 26 Jun 2026](https://www.legit.ng/business-economy/technology/1716360-the-hidden-reasons-internet-data-finishes-faster-nigerians-complain/) (both via Round 1 note 05) |
| Complaints volume | FCCPC (Nigeria's consumer protection body) reports 9,000+ complaints resolved | 9,000+ | Round 1 [05_africa.md](../round-1/05_africa.md) §1. The exact source URL is not given in that note; re-verify. |
| Hidden background traffic (new in Round 2) | Transsion (Tecno/Infinix/itel) system software sends telemetry over "whatever connection the phone has, which is often the owner's prepaid mobile data". One Infinix owner counted about 25 connections every half hour (2023). The software cannot be disabled. | About 25 connections per 30 min; Transsion holds about 48% of Africa's smartphone market and about 50.7% of Nigeria's | [TechCentral, 24 Jul 2026](https://techcentral.co.za/africas-most-popular-phones-have-a-tracking-problem/284100/); share from Round 1: [Gizmochina 2026](https://www.gizmochina.com/2026/02/25/transsion-captures-48-as-africa-smartphone-market-grows-13-in-2025/), [Intelpoint Feb 2025](https://intelpoint.co/?p=7013) |
| Category install base (revealed demand) | Top data-usage monitors on Play: 17.4M + 3.7M + 3.1M + 2.8M + 1.4M + 1.2M + 1.0M installs (see §3) | About 30M installs across the top 7 | [appgoblin search "data usage"](https://appgoblin.info/search/data%20usage) (2026) |

Not reachable: Reddit, Nairaland, Play review text, X, YouTube (blocked, per round2_common). Stack Exchange API: "unable to fetch". HN: no relevant story; the one hit was unrelated (id 22017002). Without review text I cannot count 1–3★ complaints.

---

## 3. Competitors verified

All figures come from appgoblin pages [TRACKER] fetched 2026-11-18. Revenue and MAU are appgoblin estimates.

**Account needed?** Not checked; appgoblin does not show it.

**Weakness from reviews:** appgoblin showed no review text for any of these apps, so I can't infer complaints from reviews. The "weakness" column below comes from the **listing only**.

| App | Store link | Installs | Rating | Price model | Last update | Weakness (from listing, not reviews) |
|---|---|---|---|---|---|---|
| My Data Manager (ST Advanced; description says "by Sensor Tower") | [Play](https://play.google.com/store/apps/details?id=com.mobidia.android.mdm) · [appgoblin](https://appgoblin.info/apps/com.mobidia.android.mdm) | 17.4M | 4.48★ (307K) | Free, no IAP, no ads | 4 Oct 2026 | Strongest incumbent. The developer is a market-intelligence firm, so privacy is a possible angle [INFERENCE; no source on its data practices]. African-language support and multi-bundle support are unverified. |
| GlassWire Data Usage Monitor (Domotz Inc) | [Play](https://play.google.com/store/apps/details?id=com.glasswire.android) · [appgoblin](https://appgoblin.info/apps/com.glasswire.android) | 3.7M | 4.3★ (31K) | Free, no IAP, no ads | 3 Sep 2026 | Free and polished. Its focus is network security; prepaid-bundle and expiry features are unverified. |
| Data Usage Manager & Monitor (FlavrApps) | [Play](https://play.google.com/store/apps/details?id=com.roysolberg.android.datacounter) · [appgoblin](https://appgoblin.info/apps/com.roysolberg.android.datacounter) | 3.1M | 4.16★ (24K) | Free + Pro IAP (100% of revenue), no ads; about 8.4K MAU, <$10K/mo | 22 Sep 2026 | **Already has "custom plans with monthly, weekly, or daily limits, including prepaid cycles"**. Uses the Accessibility API for Smart Warnings, which is a heavy permission for a data app. |
| Data Usage Monitor (Lufesu, Japan) | [Play](https://play.google.com/store/apps/details?id=com.andcreate.app.trafficmonitor) · [appgoblin](https://appgoblin.info/apps/com.andcreate.app.trafficmonitor) | 2.8M | 3.93★ (32K) | Free + ads (59%) + IAP (41%); about 7.6K MAU, <$10K/mo | 7 Nov 2026 | Carrier presets are US/Japan (Verizon, AT&T, T-Mobile, Docomo, SoftBank). Its own FAQ says "Widget not updating?" with a battery-saver workaround. |
| Data Usage – Data Manager (NorthRiver, Vietnam) | [Play](https://play.google.com/store/apps/details?id=com.agooday.datausage) · [appgoblin](https://appgoblin.info/apps/com.agooday.datausage) | 1.4M | 4.19★ (16K) | Free + ads (52%) + IAP (48%); about 8.1K MAU, <$10K/mo | 12 Oct 2026 | A generic limit warning only. |
| Today's Usage – Data Monitor (AppsOfIndia) | [Play](https://play.google.com/store/apps/details?id=in.todaysusage) · [appgoblin](https://appgoblin.info/apps/in.todaysusage) | 1.2M | 4.00★ (3.5K) | Free, no IAP, no ads; about 43K MAU | 17 Jul 2026 | India-focused, daily view. Has no bundle or expiry tracking (description mentions only warning alarms). |
| Check Internet Data Usage (Systweak) | [appgoblin search](https://appgoblin.info/search/data%20usage) | 1M | 4.3K ratings | Not checked | Not checked | Not checked |
| Data Usage Monitor: Data Alert (Multivariate AI, IN) | same | 545K | 5.9K ratings | Not checked | Not checked | Not checked |
| About 20 more small clones (Data Usage Alert Ryn 273K, Dataspeed 106K, Treconite 118K, many under 50K) | same | under 300K each | | | | Long tail; shows the category is saturated |

**OEM and carrier overlap:**
- **Transsion Phone Master** (`com.transsion.phonemaster`, developer TRANSSION MOBILE, v6.5.0.00011, updated 18 Oct 2026, 820,772 Uptodown downloads) — [Uptodown](https://phone-master.en.uptodown.com/android) (2026).
  - Its listing describes only junk cleaning, background-process killing, bulk uninstall and antivirus. **No data-usage feature is listed.**
  - The appgoblin record for the same package conflicts (developer "MusiX Studio1", last update Dec 2023, "removed") — [appgoblin](https://appgoblin.info/apps/com.transsion.phonemaster). I treat it as a bad record.
  - A 2017 article says HiOS (Tecno's software layer) had built-in data limits and a speed meter — [SNIPPET: androidkenya.com 2017](https://androidkenya.com/2017/05/take-control-data/). This is old and unverified on current HiOS/XOS.
  - Tecno's "EllaClaw" AI agent reportedly adds a **"Smart Data Guardian"** that compares mobile data use with the user's normal habits, aimed at emerging markets. Source: [SNIPPET: ProPakistani, 24 Jun 2026](https://propakistani.pk/2026/06/24/tecnos-new-ai-agent-can-save-battery-and-reduce-mobile-data-use/) (page returned 403). **This is OEM competition arriving on about half of Nigerian phones; it is unclear which models get it.**
- **Safaricom** has had a "data transparency tool" since 2020 — [SNIPPET: Techweez Dec 2020](https://techweez.com/2020/12/21/safaricom-data-transparency-tool/) (403; contents not verified).
- **Google Datally** (Google's own data saver app): the appgoblin page and the Wikipedia page both returned 404. Status is unverified; I believe it was discontinued, but I have no source.

**Gap left** [INFERENCE]: none of the verified listings mention:
- support for several concurrent prepaid bundles, each with its own validity (MTN/Airtel/Safaricom sell daily, weekly, night and social bundles);
- African-language UI;
- an explanation layer that maps the top apps onto the NCC's 7 causes;
- a "hidden/system traffic" residual (see §4).

Each of these needs a 10-minute hands-on check of My Data Manager and GlassWire in Round 3.

---

## 4. Feasibility (Tier A, no backend)

**Core API: `NetworkStatsManager` (API 23+)** [OFFICIAL] [doc](https://developer.android.com/reference/android/app/usage/NetworkStatsManager)

- **Permission.** "Calling querySummaryForDevice or accessing stats for apps other than the calling app requires the permission PACKAGE_USAGE_STATS … the user of the device can grant permission through the Settings application." This is the same Usage-access flow as FeedBlock.
- **Per-app mobile bytes: yes.**
  - `querySummary(TYPE_MOBILE, null, start, end)` gives one bucket per uid. It is "not aggregated over state, uid…", so it gives a **foreground vs background split per app**. That split is what powers "background hog" flags.
  - `queryDetailsForUid` gives a time series for one app.
  - `querySummaryForDevice` gives the device-wide total.
- **subscriberId limits (dual-SIM matters).**
  - "Starting with API level 29, the subscriberId is guarded by additional restrictions. Calling apps that do not meet the new requirements … can provide a null value when querying for the mobile network type to receive usage for **all mobile networks**" — [doc](https://developer.android.com/reference/android/app/usage/NetworkStatsManager).
  - `getSubscriberId()` on API 29+ needs READ_PRIVILEGED_PHONE_STATE (preloaded apps only), carrier privileges, device owner, or the default SMS role. Otherwise "a SecurityException is thrown" for apps targeting 29+ — [TelephonyManager doc](https://developer.android.com/reference/android/telephony/TelephonyManager#getSubscriberId()).
  - **Result: there is no per-SIM split.** Usage on SIM1 and SIM2 is combined. In Africa many people run two SIMs and hold a bundle on each [INFERENCE about prevalence; unsourced].
  - Mitigation: the user marks which SIM holds the bundle. The app warns that the total includes both SIMs and suggests "set the data SIM in Settings". Also listen for data-SIM switches, which needs `SubscriptionManager`, unverified.
- **Granularity.** "Bucket length is in the order of hours, this method cannot be used to measure data usage on a fine grained time scale." Calls "may take several seconds", so they must run off the main thread. This is fine for daily and bundle views, but alerts lag by up to about 2 hours [INFERENCE from "order of hours"].
- **Alerts.**
  - `registerUsageCallback(TYPE_MOBILE, null, thresholdBytes, cb)` exists (API 24), but "callbacks will continue to be called as long as the process is live".
  - So the plan is to pair it with periodic WorkManager polling for the 50/80/100% alerts.
- **System and tethering traffic visibility: ambiguous.**
  - The doc says "tethering usage, usage by removed users and apps, and usage by the system is also included in the results for callers with one of these higher levels of access". "Higher levels" means profile, device owner or carrier-privileged; it is unclear whether Usage access counts.
  - **Idea** [INFERENCE]: show `device total − sum(visible apps)` as a "System and hidden" row. That row is exactly where Transsion telemetry, OS updates and hotspot use would show up. **Needs testing on a real device.**
- **Accuracy.** These are device counters, not the operator's meter. Never claim "your carrier overcharged you" [INFERENCE].
- **Mapping uid to app name.**
  - Package visibility filters `getPackageInfo` and `getInstalledApplications` on target 30+.
  - QUERY_ALL_PACKAGES is permitted only for "device search, antivirus apps, file managers, and browsers"; data-usage apps are not listed — [Play policy](https://support.google.com/googleplay/android-developer/answer/10158779); [package visibility](https://developer.android.com/training/package-visibility).
  - Mitigation [INFERENCE]: declare `<queries>` with a MAIN/LAUNCHER intent so all launchable apps resolve. Label any uids that don't resolve as "System / other".
- **Settings deep links.**
  - `Settings.ACTION_IGNORE_BACKGROUND_DATA_RESTRICTIONS_SETTINGS` with `package:<pkg>` "displays data usage settings" for that app.
  - Data Saver (API 24+) "blocks background data usage" on metered networks and is "especially useful … for a small prepaid data pack" — [Data Saver doc](https://developer.android.com/develop/connectivity/network-ops/data-saver).
  - So the one-tap "restrict this hog" flow goes to the system settings page; there is no VPN.
- **Bundle balance via USSD (v2 idea).**
  - `TelephonyManager.sendUssdRequest(…)` (API 26) needs `CALL_PHONE`. The doc itself says carriers define USSD codes "to request information such as the user's current data balance" — [doc](https://developer.android.com/reference/android/telephony/TelephonyManager#sendUssdRequest).
  - This could reconcile device counters with the carrier's balance (e.g. MTN *323#).
  - Play policy on CALL_PHONE for this use is unverified; OEM/carrier USSD response formats vary.
- **Offline.** Fully on-device. The network is used only for AdMob, if ads are included.
- **Device share.**
  - minSdk 26 covers Go devices (API 27+) and USSD.
  - StatCounter Nigeria, Oct 2026: Android 15 21.6%, 14 15.7%, 16 15.1%, 13 12.1%, 12 11.1%, 11 9.0%, so roughly 85% on Android 11+ — [StatCounter](https://gs.statcounter.com/android-version-market-share/mobile-tablet/nigeria). The version-to-percentage matching was done by label order and is unconfirmed.
- **Low-end targets (Q5)** [OFFICIAL] [Build for Billions: device capacity](https://developer.android.com/docs/quality-guidelines/build-for-billions/device-capacity):
  - Go edition = "≤1GB RAM";
  - on-device app size "smaller than 40MB";
  - "PSS … should not exceed 90MB";
  - startup "under 5 seconds";
  - SYSTEM_ALERT_WINDOW "might be disabled on Android Go devices".
  - The [Android Go page](https://developer.android.com/guide/topics/androidgo) gives minimum RAM of 512MB (Android 8.1–10), 1GB (11–12) and 2GB (Android 13 Go); this conflicts with "≤1GB" on the other page.
  - Africa: 81% of 2025 shipments were priced under $200 — Round 1 [Telecomlead](https://telecomlead.com/smart-phone/africa-smartphone-market-grows-13-in-2025-to-84-4-mn-omdia-forecasts-23-decline-in-2026-124751).
  - **Design rules:** no overlay dependence; Compose plus R8; target APK under 8–10MB [INFERENCE target, not an official number]; one daily WorkManager job plus a threshold job.

---

## 5. Play policy and legal risks

| Risk | Official link | Mitigation |
|---|---|---|
| Usage access (PACKAGE_USAGE_STATS): no dedicated Play policy page was found (Round 1 [12] gap). The installed-app list is "personal and sensitive user data". | [package visibility](https://developer.android.com/training/package-visibility); [User Data policy](https://support.google.com/googleplay/android-developer/answer/10144311) | Show a prominent in-app disclosure before sending the user to Settings. Data Safety form: "no data collected/shared" (except the AdMob SDK). All processing stays on the device. |
| QUERY_ALL_PACKAGES is not permitted for this category | [10158779](https://support.google.com/googleplay/android-developer/answer/10158779) | Use `<queries>` with a launcher intent and don't declare QAP. |
| VPN-based blocking: VpnService must be the core function, needs a declaration plus videos, and must not manipulate ads | [12564964](https://support.google.com/googleplay/android-developer/answer/12564964) (opened in Round 1) | Stay **monitor-only**; "restrict" means a deep link to system settings. |
| Accessibility API (FlavrApps uses it) | ACC declaration (Round 1 [12]) | Not needed; avoid it. This doubles as a selling point: "no Accessibility needed". |
| CALL_PHONE for the USSD balance check | Unverified | Make it v2, opt-in, with a fallback where the user pastes or types their balance. |
| Repetitive content vs FeedBlock | Round 1 [12] 9899034 | The function is distinct; use a separate listing and design. |
| Claims/defamation (accusing a carrier or an OEM of "stealing data") | [INFERENCE] | Neutral wording: "System & hidden traffic". Add an "estimates from your phone; your carrier's meter may differ" disclaimer. Don't name Transsion in-app. |
| Irony: ads use data. The NCC lists in-app ads as a cause of depletion. | [Legit.ng/NCC 2024](https://www.legit.ng/business-economy/technology/1597822-ncc-explains-nigerians-reasons-quick-depletion-data) | Use only a small banner; show the app's own data use transparently in the list; make ad removal the core of Pro. Whether AdMob allows a "load ads only on Wi-Fi" option is unverified. |

---

## 6. Money

**Play payment methods (Q4)**, from [Play help 2651410](https://support.google.com/googleplay/answer/2651410) with country parameter, fetched 2026-11-18:

| Country | Methods shown | Note |
|---|---|---|
| **Nigeria** | Visa, Mastercard, JCB, **Verve** | No carrier billing or wallets shown; the page text may be truncated |
| **Kenya** | Visa, Mastercard, JCB, **Airtel Money** carrier wallet | **M-Pesa is not shown**, which conflicts with Round 1's [ITWeb 2018](https://itweb.africa/article/google-play-integrates-m-pesa-as-new-mode-of-payment/4r1lyMRbgD8Mpmda) (M-Pesa launched on Play in 2018). The fetch may be truncated; verify on a Kenyan account. |
| **Egypt** | Amex, Mastercard, Visa, plus **carrier billing: Vodafone, e&** | No Fawry or wallet shown |
| **Ethiopia** | Not on the list, so only cards (Amex, Discover, Mastercard, Visa) | |
| **India** | Cards (RuPay one-time only), **UPI** (including Autopay for subscriptions), Play balance | Netbanking discontinued |

**Price anchors:**
- Play's local price ranges table did not render (support page 10532353 only links to play.google.com/supported-locations) — **gap**.
- Competitors are free or freemium. My Data Manager and GlassWire are fully free with no ads.
- Revenue proxies: three comparable apps with 1.4M–3.1M installs are each estimated at **<$10K a month, with about 8K MAU** — [TRACKER] FlavrApps, Lufesu, NorthRiver. Those apps have a global (US/JP-heavy) audience.

**Model** [INFERENCE]:
- Free with a single small banner.
- **One-time Pro** at the lowest local price tier (e.g. about the price of a 1GB bundle: Nigeria 1GB ≈ N430–534, ≈ $0.31–0.39 — Round 1 [05]: [TechCabal](https://techcabal.com/?p=177005), [Pulse](https://www.pulse.ng/story/why-data-is-expensive-in-nigeria-and-why-it-finishes-fast-2026050512205354893)).
- Pro unlocks no ads, multiple bundles, widget themes, CSV export and, later, the USSD balance sync.
- A pitch line in local terms: "Pro costs less than the data one auto-update eats".
- No subscription: card-only Nigeria plus free incumbents make subscriptions unrealistic.

**Realistic expectation** [INFERENCE]:
- This is a **reach play, not a revenue play**. At 100K installs the income is low hundreds of USD a month, if African eCPMs follow India's (about $0.10 banner eCPM; vendor data, Round 1 [12]).
- No Africa eCPM figure was found.
- Strategic value: a localised top-of-funnel and cross-promotion for FeedBlock and an ExamLock-style app in NG/KE/IN.

---

## 7. MVP build plan (solo, Kotlin/Compose)

**v1 (about 3 weeks):**
1. **Onboarding and permissions (2 days).** Usage-access onboarding and disclosure, reused from FeedBlock.
2. **Bundles (4 days).** "My bundles": size, start, validity (1/7/30 days or custom), several at once, which SIM. Carrier name presets for MTN, Airtel, Glo, 9mobile, Safaricom, Telkom, Ethio telecom, Vodafone EG, Jio and Airtel IN. These are labels only; there is no carrier API.
3. **Dashboard (4 days).**
   - Used vs bundle, burn rate per hour, and "runs out in ~X h at this rate".
   - Top apps since the bundle started, split into foreground and background (`querySummary` STATE_*).
   - A "System & hidden" residual row.
4. **"Why" cards (2 days).** Rules map top uids to the NCC's 7 causes: Play Store / Play services traffic means auto-updates; heavy background use means sync; ads.
   - Each card has a deep link: per-app background-data settings, Data Saver, Play auto-update instructions (text only; there is no verified deep link).
5. **Alerts (2 days).** 50/80/100% alerts and expiry reminders ("bundle expires tomorrow, 1.2GB unused"), using WorkManager plus `registerUsageCallback`.
6. **Widget (1–2 days).** Glance widget showing remaining data and expiry.
7. **Localisation (1 day with the existing pipeline).** Hausa, Yoruba, Igbo, Nigerian Pidgin (check the pipeline supports it), Swahili, Amharic, Arabic, French, Hindi, Bengali, Urdu, Indonesian, Filipino, Portuguese and Spanish.
8. **Performance (2 days).** Low-end pass on a Go-class device: APK size, PSS under 90MB, cold start under 5s. Robolectric tests for bucket maths and bundle rollover.

**v1.1–v2:** USSD balance sync (opt-in); a "hotspot used X" view, if visible; a weekly local-language summary card to share on WhatsApp (growth loop).

**Reused from FeedBlock:** Usage-access onboarding, Play Billing, AdMob, the 78-language pipeline, Robolectric setup, settings deep-link helpers.

---

## 8. Weekend validation test

1. **Saturday morning: accuracy spike (4h).**
   - Build a throwaway app that lists `querySummary(TYPE_MOBILE)` per uid plus `querySummaryForDevice` since midnight.
   - Run it on one Tecno/Infinix/itel phone and one Pixel/Samsung, comparing against Settings › Data usage.
   - Check: (a) whether system uid, tethering or removed-app rows appear with Usage access only; (b) dual-SIM behaviour; (c) how big the "hidden" residual is.
   - If the residual is large on Transsion phones, that is the hook.
2. **Saturday afternoon: incumbent check (1h).** Install My Data Manager and GlassWire. Record:
   - whether they support several concurrent bundles with expiry;
   - whether they offer Hausa, Swahili or Amharic;
   - whether they need an account;
   - APK size and RAM use.

   If either already does all of this well, pivot to adding a "data" tab inside an existing app rather than a new listing.
3. **Sunday: demand smoke test.**
   - Post a screenshot ("this is what ate my 2GB last night") with a sign-up link to closed testing.
   - Venues: Nigerian tech Twitter/X, the Nairaland Tech board and Kenyan Facebook groups.
   - Optionally run a $20 Google Ads test in NG on "why is my data finishing so fast" / "which app is using my data" pointing to a 1-page landing page.
   - Pass bar: CTR ≥ 3%, ≥ 50 tester sign-ups or ≥ 10% landing-page conversion [INFERENCE thresholds].
   - Note: a new personal Play account needs 12 testers for 14 days (Round 1 [12]). Use the existing FeedBlock account.

---

## 9. Key numbers

- Demand: NG autocomplete includes carrier-specific "why is my data finishing so fast on mtn/glo/airtel"; NG 15GB weekly bundle went N2,000 → N6,000 (2026); the NCC lists 7 causes (2024).
- Supply: about 30 Play data-usage apps. My Data Manager has 17.4M installs (free, no ads); FlavrApps and Lufesu have about 3M installs each but under $10K a month (est.).
- Fit: works with Usage access only. Per-app foreground and background data are available, with no per-SIM split. Go targets: under 40MB, PSS under 90MB, start under 5s.

---

## 10. Re-score

Scores use the same formula as the long list: Total = 1.5P + 1.5G + R + W + B + F.

| Dim | R1 | R2 | Why |
|---|---|---|---|
| Pain (P) | 4 | 4 | Daily and regulator-acknowledged, in 3 countries' autocomplete. Still no first-person review text. |
| Alternatives gap (G) | 3 | **2** | About 30 competitors, two big free ad-free ones, FlavrApps already does prepaid cycles, and the Tecno OEM "Smart Data Guardian" is coming. The remaining gap is localisation, multiple bundles and explanations (unverified). |
| Reach (R) | 5 | 5 | Every prepaid Android market; Africa, India and SEA autocomplete confirmed. |
| WTP (W) | 2 | **1** | Free incumbents. Comparable apps make under $10K a month at about 3M installs. Nigeria Play billing is card/Verve only. |
| Build speed (B) | 4 | 4 | About 3 weeks; standard APIs. Dual-SIM and system-uid quirks add test time. |
| Fit (F) | 5 | 5 | Usage access, Billing, AdMob and the 78-language pipeline are all reused. |
| **Total** | **26.5** | **24.0** | −2.5: the competitor check falsified the "no bundle-linked tool" claim, and the money looks weak. |

---

## 11. Open questions

1. With Usage access only, does `querySummary` / `querySummaryForDevice` include system uid, tethering and removed-app traffic? This decides the "System & hidden" hook. Needs a device test.
2. Do My Data Manager and GlassWire support multiple concurrent prepaid bundles with expiry, and do they offer African languages? This is the decisive gap check.
3. Which Tecno/Infinix models and HiOS/XOS versions ship "Smart Data Guardian", and what does it show? (Only a snippet so far.)
4. Is M-Pesa still a Play payment method in Kenya in 2026? The help page shows Airtel Money only.
5. Play policy for CALL_PHONE plus automated USSD balance queries; how USSD responses vary across MTN, Airtel and Safaricom.
6. Local Play minimum price tiers for NGN, KES and EGP (the table didn't render); African AdMob eCPM (no data).
7. FCCPC 9,000+ complaints: the original source URL is missing in Round 1 notes.
8. Status of Google Datally (404 on both appgoblin and Wikipedia).
