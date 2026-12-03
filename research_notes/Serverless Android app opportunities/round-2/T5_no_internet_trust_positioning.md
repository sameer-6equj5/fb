# T5: Offline-resilience + "no account, no INTERNET permission, pay once, free export" as a portfolio strategy

Round 2 follow-the-thread dossier. Collected 2026-11-18, 05:24–05:40 IST. Methods: HN Algolia API (stories, comments, item trees), Lemmy API (lemmy.world, lemmy.ml), AppGoblin app pages (Play installs, ratings, MAU estimates), iTunes review RSS (OffChess, 6 storefronts), Google suggest endpoint (en-IN, en-US), Google Maven AAR manifests (Play Billing 9.1.0, Google Mobile Ads 25.5.0), official pages (Play Data safety help, developer.android.com verification pages and FAQ, Play Billing integrate guide and BillingClient reference, AdMob Play data disclosure, F-Droid Anti-Features and Inclusion Policy, F-Droid news), Access Now KeepItOn pages, Rest of World, piefed (CoMaps thread). I used one WebSearch, on whether Play restored its permissions list. AppGoblin installs and MAU are estimates.

Adaptation: "Competitors" is replaced by **"Apps that use this positioning, and how they did"**. "Feasibility" covers the manifest and SDK facts that decide whether the claim can be true.

---

## 1. Verdict snapshot

**KEEP as a portfolio-wide brand layer, with a reframe. It is not a growth engine on its own.**
- What users reward in reviews and searches is **"works offline" + "pay once"**. "No INTERNET permission" is a niche trust signal. It earns HN/F-Droid/GrapheneOS attention: Gander 211 pts, DoNotNotify 347 pts, OffChess 369 pts. That attention converts to few installs: DoNotNotify ~7K, OffChess ~18K. The proven large result is a trust **brand**, Simple Mobile Tools: Simple Gallery Pro, a paid app, ~2.2M installs and 160K ratings. That brand was later sold and monetised with ads, then forked as Fossify.
- **Hard constraint:** AdMob injects `INTERNET`, `ACCESS_NETWORK_STATE` and `AD_ID`, and must be declared as sharing IP address, interactions, diagnostics and device IDs. **A "no internet" app cannot carry AdMob.** Play Billing adds only `com.android.vending.BILLING`, so pay-once IAP with no INTERNET permission in the app is technically possible.

---

## 2. Demand evidence (≥3 independent kinds)

| Kind | Evidence (quantified) | Source | Year |
|---|---|---|---|
| HN launch attention | Gander "file viewer that asks for no permissions" **211 pts / 79 c**; DoNotNotify (no internet, on-device) **347 / 168**; OffChess (offline, no account, one-time) **369 / 169**; Bramble local-first password manager **153 / 50**; AstroHelm ("Works Offline", plate solving on device) **100 / 31**; SugarTrack ("offline… no account, no cloud") **56 / 26**, with the comment "There should be more simple, no login, apps like this" | [Gander](https://news.ycombinator.com/item?id=49119425), [DoNotNotify](https://news.ycombinator.com/item?id=46499646), [OffChess](https://news.ycombinator.com/item?id=44498296), [Bramble](https://news.ycombinator.com/item?id=48766242), [AstroHelm](https://news.ycombinator.com/item?id=49954015), [SugarTrack](https://news.ycombinator.com/item?id=49314884) | 2025–26 |
| HN counter-signal (crowding) | Many 2026 Show HNs with the same pitch got almost nothing: RME scanner "no INTERNET permission" **1 pt**; Mooneva offline period tracker "no servers and no accounts" **3**; Finplan.me offline expense tracker "no accounts or cloud" **2**; Focus Streak **2**; Pebbles **1**; Üben **2**. The pitch alone no longer gets attention on HN; the product has to be interesting too. | HN Algolia queries "no internet permission", "offline no account android" ([RME](https://news.ycombinator.com/item?id=50056452), [Mooneva](https://news.ycombinator.com/item?id=49277194), [Finplan](https://news.ycombinator.com/item?id=48553231)) | 2025–26 |
| Trust brand built and lost | "Simple Mobile Tools suite to be acquired by Israeli adware company" **185 / 82**; "Fossify – Open-source fork of Simple Mobile Tools" **225 / 47**; "Fossify – A suite of open-source, ad-free apps" **441 / 130** | [HN 38505229](https://news.ycombinator.com/item?id=38505229), [HN 39002643](https://news.ycombinator.com/item?id=39002643), [HN 44296564](https://news.ycombinator.com/item?id=44296564) | 2023–25 |
| Subscription and lock-in anger (Lemmy) | "The Subscription Economy Sucks" **459 / 66**; "My detailed de-google journey" **424 / 98**; "Apps that shouldn't be Subscriptions" 306 / 183 (Round 1, [14]); blastQR "send files completely offline over QR codes" **495 / 143** (Nov 2026) | [lemmy.dbzer0 44933653](https://lemmy.dbzer0.com/post/44933653), [lemmy.ml 36574783](https://lemmy.ml/post/36574783), [blastQR](https://lemmy.dbzer0.com/post/78381055) | 2025–26 |
| Review text (user voice) | OffChess iOS, 21 unique reviews across us/gb/in/ca/au/de, avg 4.71★, 1 review at 1–3★. **5/21 mention offline** ("Works great offline", "Massive offline collection"). **4 praise price or one-time** ("Alternative to chess.com subscription… it's just a one time payment"; "happy to pay $4… completely offline. No ads even in the free version"). **0/21 mention privacy, tracking or account.** | [iTunes RSS id6744736661](https://itunes.apple.com/us/rss/customerreviews/page=1/id=6744736661/sortby=mostrecent/json) | 2025–26 |
| Search phrasing (Google suggest) | "app without internet" → music, radio, messaging, GPS, song, translator (IN and US identical). "apps that work without internet" → "…without wifi for kids", games, messaging, communication, music. "no ads app" → "no ads app lock" (top in IN). **No suggestion contains "permission", "privacy" or "no account".** | `suggestqueries.google.com/complete/search?client=firefox&q=app%20without%20internet&hl=en&gl=in` (and gl=us) | Nov 2026 |
| Internet shutdowns (scale) | **313 shutdowns in 52 countries in 2025**, "the highest number since 2016". Asia-Pacific 195 in 11 countries: **Myanmar ≥95, India 65, Pakistan 20**. Myanmar: shutdowns "severely undermined rescue" after the March 2025 quake. 2024: 296 in 54 countries (Gigazine, quoted in HN). | [Access Now KeepItOn](https://www.accessnow.org/keepiton/), [Access Now APAC 2025](https://www.accessnow.org/press-release/one-region-half-the-worlds-shutdowns-internet-shutdowns-in-the-asia-pacific-in-2025/), [HN Schneier 327/173](https://news.ycombinator.com/item?id=46316050) | 2024–26 |
| Shutdown-driven installs | Bitchat (Bluetooth mesh) peaked at **430,000 DAU in India on 26 Jul 2026** (Sensor Tower). India was **74% of global downloads, 20–26 Jul**. India ordered GitHub to block 3 Bitchat repos on 23 Jul 2026. Play: **com.bitchat.droid ~4.1M installs, 4.29★, ~324K MAU**, released Aug 2025. | [Rest of World](https://restofworld.org/2026/india-github-geoblock-jack-dorsey-bitchat/), [AppGoblin](https://appgoblin.info/apps/com.bitchat.droid) | 2025–26 |
| HN shutdown threads | "Ask HN: Iran's 120h internet shutdown… How to stay resilient?" **116 / 100**. Top suggestions are mesh/comms (Meshtastic, Bitchat, Briar, dnstt, Starlink, USB couriers), not ordinary utilities. Also "Internet shutdowns at record high in Africa" **289 / 259**; "A technical look at Iran's internet shutdowns" **255 / 123**. | [HN 46604828](https://news.ycombinator.com/item?id=46604828), [HN 43325628](https://news.ycombinator.com/item?id=43325628), [HN 44551652](https://news.ycombinator.com/item?id=44551652) | 2025–26 |
| Offline-in-emergency story | Lemmy/piefed: "CoMaps: the offline app that guided rescuers without a signal in the Venezuela response" **412 pts / 45 c** (Round 1 [14]). HOT article dated **26 Aug 2026**: a CoMaps co-founder entered the quake zone with "no coverage". An El Salvador rescue team (firefighters, Civil Protection) then used it for logistics. HOT volunteers mapped "thousands of buildings", and emergency map updates reach devices in ~35 h. No count of users. A Lemmy commenter (23 pts) says people are making an effort to spread awareness of CoMaps; another (24 pts) reports unreliable address search. | [piefed thread](https://piefed.zip/c/technology@lemmy.world/p/1768352/comaps-the-offline-app-that-guided-rescuers-without-a-signal-in-the-venezuela-response), [HOT OSM](https://hotosm.org/en/news/comaps-the-offline-app-that-guided-rescuers-without-a-signal-in-the-venezuela-response/) | 2026 |

**Reading:** "Works without internet" is a mass search intent tied to specific categories: music, maps/GPS, translation, messaging, games, kids. "No INTERNET permission" is a trust feature for a technical minority. Shutdown demand is real and large (India 65 shutdowns in 2025), but it flows to **communication and maps** apps (Bitchat, Briar, CoMaps, Kiwix), not to general utilities.

---

## 3. Apps that use this positioning, and how they did (verified)

All Play numbers are AppGoblin estimates, crawled Nov 2026.

| App | Store link | Installs | Rating (count) | Price model | Account? | Last update | Positioning → result / weakness |
|---|---|---|---|---|---|---|---|
| Simple Gallery Pro (Simple Mobile Tools) | [AppGoblin](https://appgoblin.info/apps/com.simplemobiletools.gallery.pro) | **2.2M** | 4.48 (160K) | **Paid** upfront, no ads | No | 2023-10-09 (frozen after sale) | Built a trust brand (no ads, open source, minimal permissions) into millions of **paid** installs. Sold to ZipoApps in 2023 (HN 185 pts, "adware company"). The free Simple Gallery (32M installs) now shows **Ads: Yes, IAP: Yes** ([AppGoblin](https://appgoblin.info/apps/com.simplemobiletools.gallery)). |
| Simple Calendar Pro | [AppGoblin](https://appgoblin.info/apps/com.simplemobiletools.calendar.pro) | 516K | 4.46 (23K) | Paid | No | 2023-10-03 | Same brand; abandoned after the sale. |
| Fossify Gallery (community fork) | [AppGoblin](https://appgoblin.info/apps/org.fossify.gallery) | **993K** | 4.46 (8.9K) | Free, no ads, no IAP | No | 2026-11-07 | Grew from a 2024 fork to ~1M installs on the "ad-free, private" promise alone. GitHub 3,929 stars, more than SMT Gallery's 4,031 within ~2.5 years. Calendar fork: 147K installs ([AppGoblin](https://appgoblin.info/apps/org.fossify.calendar)). |
| OffChess | [AppGoblin](https://appgoblin.info/apps/com.offchess) | **18K** | 4.75 (210) | Free + one-time IAP (~$4 per review) | No | 2026-08-31 | HN 369 pts → modest installs, excellent rating. Reviews praise offline and one-time payment. Weakness: Play Billing excludes de-Googled users ([HN](https://news.ycombinator.com/item?id=44498296)). |
| DoNotNotify | [AppGoblin](https://appgoblin.info/apps/com.donotnotify.donotnotify) | **7K** | n/a (0 counted) | Free | No | 2026-11-06 | HN 347 pts → ~7K installs, ~800 MAU. Closed source; HN objection: "I don't want to allow a third party app with closed source to read all my notifications". Shows the ceiling of attention-only launches. |
| KeePassDX free / Pro | [free](https://appgoblin.info/apps/com.kunzisoft.keepass.free), [pro](https://appgoblin.info/apps/com.kunzisoft.keepass.pro) | 691K / **7.3K** | 4.43 (5.1K) / 4.56 (264) | Free + **paid "Pro" as support** | No | 2026-10 / 2026-01 | Rough conversion of a voluntary paid twin: 7.3K / 691K ≈ **1.1%**. Pay-to-support is small but non-zero. |
| Organic Maps | [AppGoblin](https://appgoblin.info/apps/app.organicmaps) | **7.7M** | 4.55 (24K) | Free, donations | No | 2026-09-29 | Offline maps is the strongest "works offline" category; ~666K MAU. |
| CoMaps (Organic Maps fork) | [AppGoblin](https://appgoblin.info/apps/app.comaps.google) | 217K | 4.38 (1.7K) | Free | No | 2026-10-06 | Rescue story is good PR. Note the separate Play package `app.comaps.google` (dual-store pattern). GitHub 629 stars. |
| Kiwix (offline Wikipedia) | [AppGoblin](https://appgoblin.info/apps/org.kiwix.kiwixmobile) | 4.4M | 4.4 (40K) | Free | No | 2026-05-15 | Offline reference; HN "offline survival assistant – local LLM and Kiwix" 29 pts ([HN](https://news.ycombinator.com/item?id=50380273)). |
| Bitchat | [AppGoblin](https://appgoblin.info/apps/com.bitchat.droid) | **4.1M** | 4.29 (4.7K) | Free | No (no phone number) | 2026-10-28 | Shutdown-driven growth in ~15 months. Government blocking risk (India). |
| Briar | [AppGoblin](https://appgoblin.info/apps/org.briarproject.briar.android) | 4.4M | 3.68 (4.7K) | Free | No | 2026-10-30 | Recommended in the Iran thread; "not realtime". |
| Bridgefy | [AppGoblin](https://appgoblin.info/apps/me.bridgefy.main) | 7.6M | **2.86** (8.7K) | Free + ads + IAP | — | 2026-08-26 | Offline mesh **with ads**: high installs, poor rating. Avoid that combination. |
| Loop Habit Tracker | [AppGoblin](https://appgoblin.info/apps/org.isoron.uhabits) | 8M | 4.79 (64K) | Free, no ads | No | 2025-09-14 | Mass reach for a FOSS no-account utility. |
| Aegis / Catima / Binary Eye / Markor / Material Files | [Aegis](https://appgoblin.info/apps/com.beemdevelopment.aegis), [Catima](https://appgoblin.info/apps/me.hackerchick.catima), [Binary Eye](https://appgoblin.info/apps/de.markusfisch.android.binaryeye), [Markor](https://appgoblin.info/apps/net.gsantner.markor), [Files](https://appgoblin.info/apps/me.zhanghai.android.files) | 1M / 296K / 181K / 246K / 3.5M | 4.67 / 4.63 / **4.82** / **4.83** / 4.25 | Free, no ads | No | 2025–26 | FOSS no-ads utilities rate 4.6–4.8★, above typical ad-funded peers (rating comparison is inference, not measured). |
| Hamilton (Health Connect dashboard) | HN only | unknown | — | £3.59 one-time | No | 2026-09 | "the app has no internet permission. It can't delete your Health Connect data and it can't transmit data" ([HN](https://news.ycombinator.com/item?id=49848948)). No traction data. |
| Tasks.org | [AppGoblin](https://appgoblin.info/apps/org.tasks) | 660K | 4.64 (14K) | Free + IAP (optional sync) | Optional | 2026-10-14 | Hybrid: local-first core, paid optional sync. |

**What the results say (inference):**
1. Ratings: every no-ads, no-account app above sits at **4.4–4.8★**; the only offline app with ads (Bridgefy) is at 2.86★. That fits the "trust → reviews" hypothesis, but these are mostly FOSS apps with many confounders.
2. Installs come from **category demand** (gallery, maps, habits, mesh during shutdowns), not from the privacy claim. HN attention without a broad category leaves you around 7K–18K installs.
3. The **largest money precedent** is a branded suite (Simple Mobile Tools) selling paid "Pro" versions. Its exit also shows the risk: users treat a sale to an ad company as betrayal, and a fork takes the brand's audience.

---

## 4. Feasibility: can the claim be true and verifiable?

**What each SDK injects into the merged manifest** (Google Maven, checked 2026-11-18):
- `com.android.billingclient:billing:9.1.0` → only `com.android.vending.BILLING` plus `<queries>`. **No INTERNET.** Network calls happen inside the Play Store app. (Billing AAR manifest from [dl.google.com/android/maven2](https://dl.google.com/android/maven2/com/android/billingclient/billing/9.1.0/billing-9.1.0.aar))
- `com.google.android.gms:play-services-ads:25.5.0` → depends on `play-services-ads-api:25.5.0`, which declares **INTERNET, ACCESS_NETWORK_STATE, AD_ID, ACCESS_ADSERVICES_AD_ID / ATTRIBUTION / TOPICS**. Firebase/Analytics measurement (`play-services-measurement-sdk-api:24.0.0`) also adds INTERNET + AD_ID. (Maven AARs, same host.)
- AdMob's own Data safety guidance: the Mobile Ads SDK **collects and shares IP address, user product interactions, diagnostics, and device/ad IDs** "for advertising, analytics, and fraud prevention" ([AdMob Play data disclosure](https://developers.google.com/admob/android/privacy/play-data-disclosure)). An AdMob app can therefore never show "No data shared".

**Play Billing without a server or INTERNET permission:**
- Officially supported for client-only apps: "If your app is client-only, use `BillingClient.acknowledgePurchase()`". "Your apps can store the purchase token locally, though we strongly recommend passing the token to your secure backend". Unacknowledged purchases are refunded after **3 days** ([Play Billing integrate](https://developer.android.com/google/play/billing/integrate)).
- `queryProductDetailsAsync` "Performs a network query", so showing the price needs connectivity (via Play). `queryPurchasesAsync` docs say nothing about offline or cache behaviour ([BillingClient ref](https://developer.android.com/reference/com/android/billingclient/api/BillingClient)). **Network is needed at purchase time.** For offline use afterwards, cache the entitlement locally (DataStore/EncryptedSharedPreferences) and re-check opportunistically. That design is my inference, not a documented guarantee.
- Without a server you accept fraud risk (no server-side token check). That is acceptable at ₹49–299 price points (inference).

**How honest is "no INTERNET permission"?** (Gander author's analysis, Oct 2026 [arjun.maniyani.com](https://arjun.maniyani.com/gander/phone-home.html))
- Kernel-enforced: Android 10+ uses an eBPF filter on socket creation; older versions use the AID_INET group. WebView and shelling out to `ping`/`curl` are blocked too.
- Remaining routes: intents to the browser or mail (loud, visible); a cooperating app's ContentProvider; **Android Auto Backup** ("real, silent, on by default"; Gander's recents went to Google Drive until v1.10); device-to-device transfer unless `android:dataExtractionRules` is set. DNS is unresolved.
- **Implementation rule for the brand:** set `allowBackup="false"` **and** `dataExtractionRules` that exclude everything, or explicitly offer user-initiated export only. Otherwise "nothing leaves the device" is false.
- Stock Android has no user toggle for INTERNET. GrapheneOS and LineageOS expose one, and GrapheneOS asks at install ([HN comments](https://news.ycombinator.com/item?id=49121419), [HN](https://news.ycombinator.com/item?id=49126740)).

**Is "no network" verifiable on Play?**
- **Data safety: no, it is self-declared.** "Google's review process is not designed to verify the accuracy and completeness of your data safety declarations". "Collect" means "transmitting data from your app off a user's device"; data processed only on device needs no disclosure. Inaccurate forms can lead to blocked updates or removal ([Play Help 10787469](https://support.google.com/googleplay/android-developer/answer/10787469)). So "No data collected · No data shared" is available to any honest Tier A app, but users have to trust the developer.
- **Permissions list: yes, auto-generated from the manifest.** Google removed it in July 2022 when Data safety launched, then restored it after backlash. Commentators valued it because it is automatically generated ([TechCrunch 2022](https://techcrunch.com/2022/07/21/google-app-permissions-play-store), [9to5Google](https://9to5google.com/2022/08/31/google-play-permissions-list/)).
- **Gap:** I could not confirm whether the current Play UI lists the normal INTERNET permission ("full network access") in "App permissions".
- Practical verification path for users: the Play permissions list, Settings → App info → Permissions ("all permissions" on some OEMs), a public manifest/source, and third-party scanners such as Exodus Privacy. Exodus is named from general knowledge and was not fetched.

**Min SDK / devices:** nothing special. The positioning is a manifest decision. Developer verification enforcement covers certified devices on Android 8+ (API 26) ([FAQ](https://developer.android.com/developer-verification/guides/faq)).

---

## 5. Play policy & legal risks (and F-Droid + Play dual listing)

| Risk | Official text | Mitigation |
|---|---|---|
| Data safety mismatch (e.g. you add Crashlytics or AdMob later and forget) | SDK data "counts toward your declarations"; non-compliance → "blocked updates or removal" ([10787469](https://support.google.com/googleplay/android-developer/answer/10787469)) | CI check that fails the build if the merged manifest contains `android.permission.INTERNET` in a "no-net" flavour. Re-review the form on every SDK change. |
| Privacy policy still required even with no internet | "Apps that collect no data still need the form and a privacy policy link" ([10787469](https://support.google.com/googleplay/android-developer/answer/10787469)); HN dev anecdote: forced to add a privacy policy "even for a fully offline game that doesn't even have the internet permission" ([HN](https://news.ycombinator.com/item?id=49918637)) | One brand-wide privacy policy page, with a short per-app section. |
| Developer verification (sideload/F-Droid) | Enforcement from **30 Sep 2026** for installs from participating stores in **Brazil, Indonesia, Singapore, Thailand**; **global in 2027**. Play "automatically registers 99% of apps". Play App Signing apps are claimed automatically. $25 ADC fee for outside-Play-only developers. Limited distribution: 20 devices, no ID ([developer-verification](https://developer.android.com/developer-verification), [FAQ](https://developer.android.com/developer-verification/guides/faq)) | The builder already has a Play account, so register everything from Play Console, including outside-Play builds. |
| F-Droid re-signing | F-Droid usually signs with its own key. Register that key's SHA-256 too. For an existing app with ≥50 installs, add `assets/adi-registration.properties` from the console, publish, then upload the store-signed APK ([open-source registration](https://developer.android.com/developer-verification/guides/open-source-app-registration)). F-Droid (18 Sep 2026) added a "new third path": it serves the **upstream developer-signed package directly**, "no need to extract signatures", reproducibility is still checked, and F-Droid bumps its own build's versionCode. Only 4 packages used it at launch (Catima, Conversations, Shattered Pixel Dungeon, Taler Wallet). The post does not mention verification ([TWIF](https://f-droid.org/en/2026/09/18/twif.html)). | Prefer reproducible, developer-signed builds on F-Droid (one key = one registration). Otherwise use a separate applicationId per store, as CoMaps does with `app.comaps.google`. |
| Unregistered F-Droid builds | Users need the **advanced flow**: developer mode, "not being coached" check, restart, **24 h wait**, then biometric confirmation. Updates to unregistered apps fail if the flow is disabled ([FAQ](https://developer.android.com/developer-verification/guides/faq)) | Always register. Never make users go through the advanced flow. |
| Sanctioned countries | Verification checks "won't run on certified Android devices physically located in comprehensively sanctioned countries" ([FAQ](https://developer.android.com/developer-verification/guides/faq)), so Iran users can sideload. Play itself is not available there (general knowledge). | APK on the website or F-Droid serves Iran-type audiences. Low revenue. |
| F-Droid inclusion | Must be FLOSS. "Proprietary tracking or advertising libraries and analytics tools such as Google Play Services and Firebase… strictly forbidden"; a FLOSS build flavour is required ([Inclusion Policy](https://f-droid.org/en/docs/Inclusion_Policy/)). Proprietary ad SDK apps "will not be found in the repo at all"; Tracking anti-feature apps are hidden by default ([Anti-Features](https://f-droid.org/en/docs/Anti-Features/)). The policy is silent on Play Billing; as a non-free library it likely needs a flavour (inference). | `play` flavour (Billing) + `fdroid` flavour (unlocked, donate link). This requires **open-sourcing** the app, which brings a clone/fork risk. Decide per app. Do it only for apps where the FOSS audience is the market. |
| Government blocking of "anti-shutdown" tools | India ordered GitHub to block Bitchat repos within 3 hours (23 Jul 2026). A Moneycontrol URL suggests Google was also ordered to remove Bitchat/Briar/Bridgefy (unconfirmed) ([Rest of World](https://restofworld.org/2026/india-github-geoblock-jack-dorsey-bitchat/)) | Market "works offline / no signal needed" for everyday use (travel, villages, metro, exams). **Do not** market apps as "shutdown circumvention" in India. Stay out of mesh messaging. |
| "No ads" claim with AdMob present | AdMob SDK declares INTERNET + AD_ID and shares data (above) | The brand promise and AdMob are mutually exclusive per app. |
| Metadata claims | "No internet permission" in listing text must be literally true for every distributed version (Data safety covers "all versions currently distributed") ([10787469](https://support.google.com/googleplay/android-developer/answer/10787469)) | Keep the claim in a separate, verifiable line. Keep a public manifest. |

**Answer to "dual listing under the 2026/2027 rules":** it is workable and cheap for this builder. It runs through Play Console, with no extra fee because the Play account exists. The real costs are open-sourcing (F-Droid requirement), maintaining two flavours, and registering F-Droid's signing key or shipping developer-signed reproducible builds. F-Droid is a small, low-paying audience: its own IndiaFOSS report says many student visitors "hadn't heard of F-Droid" ([F-Droid news](https://f-droid.org/en/news/), excerpt). Treat it as a trust/PR channel, not a revenue channel.

---

## 6. Money

- **AdMob is out** for any app carrying the promise (manifest + Data safety facts above). Also, ad SDKs get the "Ads" anti-feature or exclusion on F-Droid.
- **Model that fits:** free core + **one-time unlock via Play Billing** (no INTERNET permission in the app; network only at purchase via the Play Store app; cache the entitlement locally). Optional "supporter" tier. Avoid subscriptions: users say "Any app that doesn't require any backend to function… I won't subscribe" (Lemmy, Round 1 [14]).
- **Price anchors seen:** OffChess ~$4 one-time (review); Hamilton **£3.59** ("about the same as a latte") ([HN](https://news.ycombinator.com/item?id=49848948)); Round 1 anchors ₹49–299 IN, EUR 1.99, R$12.99, USD 2.99 lifetime ([12] via 00_longlist theme 9).
- **Conversion expectations (thin data):** voluntary paid twin ≈ **1.1%** (KeePassDX Pro vs free). Simple Gallery Pro 2.2M vs Simple Gallery free 32M ≈ 7% (different eras and feature splits, so a weak comparison). Round 1: India ~$0.03 IAP per download.
- **Expected outcome (inference):** the positioning raises rating and review quality and reduces 1★ "too many ads" reviews. It does not create installs. Revenue scales with category demand × conversion of ~1–5%.
- **Portfolio tension:** FeedBlock ships AdMob, so FeedBlock cannot carry the "no internet" badge. Options: (a) keep FeedBlock as is and launch the brand only on new Tier A apps; (b) move FeedBlock to paid-unlock-only with no ads. (b) gives up banner revenue, which Round 1 says is ~1/5–1/10 of US eCPM in India, so the loss may be small. The builder should check FeedBlock's actual AdMob revenue before choosing.

### Portfolio brand idea
- **A developer name with four promises, shown identically on every listing and in a first-run screen:** ① Works offline ② No account ③ Pay once (or free) ④ Your data exports free (CSV/JSON/PDF), always. Add a fifth badge, "No internet permission", only on apps where it is literally true.
- **Name directions** (no trademark check done; verify before use): "Offline Works", "Pocketwise", "Quiet Tools", "Ghar Apps" (India-flavoured).
- **Trust mechanics** (inference): a public promise page listing each app's merged-manifest permissions, with a "how to check yourself" guide like Gander's checklist. Add a written **"if we ever sell or stop, we open-source"** pledge; it answers the Simple Mobile Tools betrayal directly.
- **Cross-promotion:** a static "More from us" screen with Play links (opening a Play link is a user-tap intent, so no INTERNET is needed).
- **Localisation in 78 languages is the moat** (Round 1 theme 9). The FOSS incumbents (Fossify, Catima) are free, so compete on locale, UX and India pricing, not on "free".

---

## 7. MVP build plan (the brand layer, not an app)

| Item | Effort (solo) | Reuse from FeedBlock |
|---|---|---|
| Shared "promise kit" module: first-run promise screen, export (CSV/JSON/PDF via SAF `ACTION_CREATE_DOCUMENT`), local entitlement cache, Play Billing one-time unlock | 1 week | Play Billing code, Compose UI, 78-language pipeline |
| Build flavours `play` / `fdroid` (+ optional `noads` for FeedBlock) and a Gradle check that fails if INTERNET is merged into no-net flavours; `allowBackup=false` + `dataExtractionRules` | 2–3 days | Gradle setup, Robolectric tests |
| Brand page (static site with GitHub Pages or similar; outside the app) + privacy policy + per-app manifest table | 2 days | existing privacy policy |
| Registration: Play Console developer verification for any outside-Play builds | 1 day | existing Play account |
| First app under the brand: pick a Tier A idea whose category has offline search intent (e.g. glovebox L04, Schengen L41, read-aloud L24, translator/OCR L23) | per idea dossier | — |

Total brand layer ≈ **2 weeks** once, then ~1–2 days per additional app.

---

## 8. Weekend validation test

1. **Play Console store listing experiment** on an existing or new Tier A listing. Variant A: feature-led screenshots and description. Variant B: the same plus a "Works offline · No account · Pay once · Free export" first screenshot and description line. Play lets you test icon, feature graphic, screenshots and "descriptions" (short description not explicitly confirmed). It allows up to 5 localized experiments at once (e.g. en-IN, hi, pt-BR, id, es), measured on unique install clicks, with no minimum duration and a 6-month maximum ([Play Help 6227309](https://support.google.com/googleplay/android-developer/answer/6227309)). One weekend gives a start, not significance. FeedBlock can't use B honestly unless an ads-free flavour exists.
2. **Review mining:** pull 100+ iTunes reviews for 3 ad-funded category leaders and 3 offline/no-ads rivals in the target category, using the method in §2. Count "ads", "subscription", "offline", "privacy". If "ads/subscription" complaints are over 15% of 1–3★ reviews for leaders, the promise has a concrete wedge.
3. **Suggest sweep** in 5 languages (hi, pt-BR, id, es, ar): `"<category> offline"` and `"<category> without internet"`, to confirm offline intent per category.
4. **Soft launch on HN/Lemmy (r/degoogle-equivalents) with one app,** leading with the product, not the permission. Benchmarks: ≥50 pts is good; most "no internet" Show HNs got 1–3 pts in 2026.

---

## 9. Key numbers

- Trust brand at scale: Simple Gallery Pro **2.2M paid installs, 160K ratings**; Fossify Gallery fork **993K** in ~2.5 years. HN attention alone: DoNotNotify **347 pts → ~7K installs**; OffChess **369 pts → ~18K installs, 4.75★**.
- Offline is the mass intent: Organic Maps **7.7M**, Kiwix **4.4M**, Bitchat **4.1M** (shutdown-driven; **430K DAU** India peak, 26 Jul 2026). Shutdowns: **313 in 2025** (India 65).
- AdMob 25.5.0 injects **INTERNET + AD_ID** and shares 4 data types. Play Billing 9.1.0 adds **only BILLING**. Data safety is **not verified** by Google; the permissions list is auto-generated.

---

## 10. Re-score (as a cross-cutting strategy, not an app)

| Criterion | Score | Why |
|---|---|---|
| Pain | 3 | Ads/subscription/lock-in anger is real (Lemmy 459/306 pts; OffChess reviews), but it is a secondary pain behind the app's core job. |
| Reach | 3 | "Works offline" is mass (suggest data, 4–8M-install offline apps). "No INTERNET permission" is niche (HN/FOSS). |
| WTP | 3 | One-time ~$4/£3.59 accepted; paid-twin conversion ≈1%; India low. |
| Build speed | 5 | A manifest/flavour decision plus a shared module (~2 weeks once). |
| Fit | 3 | Billing and localisation reuse are strong. Conflicts with FeedBlock's AdMob and Accessibility-heavy apps, where the trust objection is strongest (DoNotNotify comment). |
| Alternatives gap | 2 | Crowded on HN in 2026. FOSS suites (Fossify) are free. The gap is localisation and India pricing, not the claim. |

Round 1 had no numeric score (theme 6 only). Change vs Round 1: **downgraded from "selling point" to "hygiene + rating lift"**. Upgraded on feasibility: no-INTERNET with paid IAP is technically clean.

---

## 11. Open questions

- Does the current Play Store "App permissions" UI show INTERNET ("have full network access")? Not checked; it decides how visible the claim is to ordinary users.
- Does `queryPurchasesAsync` return cached purchases offline? Undocumented; test on device in airplane mode.
- Is there causal evidence that privacy labels change downloads? My arXiv API query returned nothing usable; none found.
- What does FeedBlock actually earn from AdMob? Needed to decide on its ads-free flavour.
- India's 65 shutdowns: which states and durations, and are exam shutdowns included? The Access Now release gives no breakdown. This decides whether "works during shutdowns" is a real India marketing line (Rajasthan/J&K/Manipur are known from general knowledge, not verified here).
- F-Droid's developer-signed path is new (4 apps at launch) and has a known "suggested version" UI quirk. Confirm it is open to new apps before relying on it.
- CoMaps/HOT: no user or rescuer counts published. The story is qualitative.
- Trademark availability of the brand names.
