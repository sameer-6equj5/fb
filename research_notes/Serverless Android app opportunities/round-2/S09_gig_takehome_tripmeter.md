# S9 — Gig take-home & trip meter (L08): Round 2 dossier

Written 2026-11-18, 05:31–06:10 IST. Sources: live Google Play search and detail pages (fetched with curl, Nov 2026), AppGoblin app pages, iTunes review RSS (ID/BR), Google suggest, Play Console help, developer.android.com, ML Kit docs, Brazilian legal press. One WebSearch was used, for the GigU case. Install numbers are AppGoblin estimates; the Play page's install badge is quoted beside them where it was seen. **No Google Play review text was captured**, so the "weakness" column comes from listing text and feature gaps, not from reviews.

---

## 1. Verdict snapshot

**PIVOT to "Driver Meter" for India and Indonesia first (bike, auto and car drivers and delivery riders):** an offline own-GPS trip meter, a "platform km vs my km" log, and a monthly dispute / proof-of-income PDF. Brazil and Mexico should be a later localisation, not the launch market.

- **Why:** the pain is real in all four countries, but the hot Brazil/Mexico apps all read the offer screen. That covers GigU (2.8M installs), Ruta Rentable (317K in two months) and DRIVH (243K). Manual ledgers like ours stall at 30–5K installs, including Lucro do Motor, which already ships almost the whole L08 feature list (500+ installs).
- **The gaps:**
  - India has no dedicated captain/rider tracker on Play.
  - Indonesia has only three tiny ojol ledgers.
  - None of the trackers found combines a GPS trip meter with a dispute export. (Taxi meters are a separate, rider-billing category.)
- **No hard blocker.** A trip meter that the user starts is allowed under Play's foreground-service rules (subject to review). Reading screens is legal-risky but is not the plan.

## 2. Demand evidence (≥3 kinds, 4 regions)

| Kind | Evidence | Region | Year |
|---|---|---|---|
| App-store complaints: distance | Uber Driver iOS India: 114 of 150 recent reviews are 1–3★. About 24 mention km/distance mismatch ("300 metre but I have to travel 1.5–2 km") and about 38 mention fare/commission. [Round-1 note 15](https://apps.apple.com/in/app/id1131342792). **This is the only place where "actual km vs shown km" is directly evidenced.** | IN | 2026 |
| App-store complaints: pay and commission | Uber Driver iOS **Brazil**: 137 of 150 recent reviews are 1–3★ (09 Oct–15 Nov 2026). 53 mention fees/earnings/subscription ("Péssimo depois de começar a cobrar passe"; "Taxas abusivas"; a 12 km trip paid R$12 then cut to R$4.60). 19 mention km/GPS/route, mostly per-km pay rates and route-bar bugs, **not distance disputes**. 11 mention being blocked. [RSS](https://itunes.apple.com/br/rss/customerreviews/page=1/id=1131342792/sortby=mostrecent/json) | BR | 2026 |
| | 99 Motorista iOS BR: 143 of 150 are 1–3★ (27 Oct–15 Nov 2026). 40 mention fees/"taxa zero" ("cobram taxa pra iniciar... recebe a mesma coisa"); 12 mention km/GPS ("menos que 1 real o km"; "gps em tempo real rouba muito da bateria"). [RSS](https://itunes.apple.com/br/rss/customerreviews/page=1/id=1243302859/sortby=mostrecent/json) | BR | 2026 |
| | Grab Driver iOS **Indonesia** (4.29★, 12,590 ratings): 64 of 150 are 1–3★ (28 Jul–15 Nov 2026). 10 mention fare/cut/income ("potongan untuk aplikator yg di kurangi! Bukan driver!"; "macet tapi argonya tetep 12 rb... 1 jam perjalanan"). 7 mention km/GPS ("jemput 4 km... jadi 8 km bayaran cuman 12 rb"). [RSS](https://itunes.apple.com/id/rss/customerreviews/page=1/id=1257641454/sortby=mostrecent/json) | ID | 2026 |
| Revealed demand (installs) | Offer-screen readers grew fast: GigU 2.8M installs, 51K ratings, 4.84★, released Aug 2024. Ruta Rentable 317K installs, released 12 Sep 2026. DRIVH 243K since Mar 2025 (table §3). Drivers install calculators at scale. | BR, MX, US | 2024–26 |
| Search autocomplete | **IN:** "rapido captain earnings per km price", "…per day", "…per hour", "…per km price bike"; "uber driver earnings per day / per month / statement"; "ola driver commission per ride / rate"; "zomato delivery boy salary per km / per order". **BR:** "app financeiro para motorista de aplicativo", "calculadora de ganhos motorista uber". **ID:** "potongan aplikasi ojol berapa persen". **Negative:** "aplikasi catatan keuangan ojol" and "aplikasi hitung pendapatan ojol" return **no suggestions**, and MX "app para calcular ganancias uber" returns only itself. So Indonesians search about the cut, not for a tracker app. [suggest endpoint](https://suggestqueries.google.com/complete/search?client=firefox&q=rapido%20captain%20earning&hl=en&gl=in) | IN, ID, BR, MX | Nov 2026 |
| News and protests | ID: drivers claim 50–53% effective cuts vs the 20% regulator cap; protests on 20 May 2025 [Katadata](https://katadata.co.id/amp/digital/startup/683049ecc760c/penjelasan-driver-ojol-soal-potongan-aplikator-tembus-50-karena-aceng-dan-slot/). BR: a court suspended Uber's subscription programme on 13 Nov 2026 (MPT says the cost could exceed R$1,000/month) [AmdJus](https://amdjus.com.br/justica-suspende-programa-de-assinatura-da-uber-para-motoristas-no-brasil/) (Round 1). MX: hidden courier costs, fuel about 200 MXN/day [Expansion, Jan 2026](https://expansion.mx/tecnologia/2026/01/23/ser-repartidor-rappi-uber-eats-didi-tiene-precios-ocultos) (Round 1). | ID, BR, MX | 2025–26 |
| Audience size (platform-app installs, AppGoblin) | Uber Driver 233.1M, 9.6M MAU [AG](https://appgoblin.info/apps/com.ubercab.driver). Grab Driver 63.6M, 1.5M MAU [AG](https://appgoblin.info/apps/com.grabtaxi.driver2). Rapido Captain 50.3M, 2.7M MAU [AG](https://appgoblin.info/apps/com.rapido.rider). Swiggy Delivery Partner 38M, 1.5M MAU [AG](https://appgoblin.info/apps/in.swiggy.deliveryapp). Ola Driver 27.8M, 2.3M MAU [AG](https://appgoblin.info/apps/com.olacabs.oladriver). Zomato Delivery 21.2M, 1M MAU [AG](https://appgoblin.info/apps/com.zomato.delivery). Gojek Driver 14.3M, 433K MAU, 3.45★ [AG](https://appgoblin.info/apps/com.gojek.partner). Context: India has 12M gig workers (FY25, secondary source, Round-1 note 02); Brazil has 1.7M app workers (IBGE, indirect, Round-1 note 06). | IN, ID, global | 2026 |

## 3. Competitors verified (Play, Nov 2026)

Installs are AppGoblin estimates with the Play badge in brackets where seen. "IAP range" is the first in-app-purchase range found in the Play page data for that app's country store. It can include several products, and its attribution to the app is **likely but not fully verified**: other apps' ranges appear later on the same page. It is not a confirmed subscription price.

| App | Store link | Installs | Rating | Price model (IAP range) | Account? | Last update | Biggest weakness (from listing) |
|---|---|---|---|---|---|---|---|
| **GigU** (BR origin; StopClub rename unverified) | [co.gigu.app](https://play.google.com/store/apps/details?id=co.gigu.app) | 2.8M (1M+), 217K MAU | 4.84 (51K) | Free + IAP, R$12.90–114.99 (BR); "FREE in US/CA until 4 Jan 2027" | Not verified | 16 Oct 2026 | Uses **Accessibility** to detect offers ([listing](https://play.google.com/store/apps/details?id=co.gigu.app)); in legal fights with Uber; offer grading only, no own GPS meter |
| **Ruta Rentable** (MX/LatAm) | [com.wsb.dalehelperdriver](https://play.google.com/store/apps/details?id=com.wsb.dalehelperdriver) | 317K (100K+) in about 2 months, 30K MAU | n/a | Monthly/annual subscription; MX$129–789 | No mention | 12–13 Nov 2026 | Uses **MediaProjection screen capture** to read offers; subscription only; no ledger depth |
| **DRIVH** (BR) | [com.drivh](https://play.google.com/store/apps/details?id=com.drivh) | 243K (100K+), 11K MAU | n/a | IAP, R$5.23–299.99 | Not verified | 11–17 Nov 2026 | Accessibility "traffic light"; Uber-category framing (UberX etc.) |
| **Drivvo** (generic car costs) | [br.com.ctncardoso.ctncar](https://play.google.com/store/apps/details?id=br.com.ctncardoso.ctncar) | 5.3M, 50K MAU | 4.71 (116K) | Ads 57% / IAP 43% | No | 9 Nov 2026 | Vehicle-cost focus, not platform earnings or commission |
| **rebU** (BR) | [com.uberdomarlon.rebu](https://play.google.com/store/apps/details?id=com.uberdomarlon.rebu) | 1.7M (1M+), 32K MAU | 4.34 (51K) | IAP, R$0.99–497 | Has family groups (likely account) | 15 Apr 2026 (7 months stale) | Safety/region tool; mileage for IRS |
| **Lucro do Motor / Rideshare Driver Profit Log** (BR) | [br.com.mibersistemas.lucro_do_motor](https://play.google.com/store/apps/details?id=br.com.mibersistemas.lucro_do_motor) | 500+ (Play) | n/a | Ads + rewarded video; Premium R$9.99–59.99 | **No sign-up, offline** | 13 Nov 2026 | **Closest clone of L08**: net/hr and /km, NotificationListener auto-log, voice log, proof-of-income PDF, offer calculator. Tiny reach; **no own-GPS meter / km-vs-platform** |
| Mantis / Financial Control for Drivers (BR) | [com.itsmachine.mantis](https://play.google.com/store/apps/details?id=com.itsmachine.mantis) | 47K (10K+) | n/a | Ads + IAP | n/a | 29 Aug 2026 | Plain manual ledger |
| Boa – Calculadora (BR) | [com.corridaboa](https://play.google.com/store/apps/details?id=com.corridaboa) | 15K (10K+) | n/a | IAP | n/a | 29 Oct 2026 | "Doesn't need GPS or internet"; reads offers automatically (mechanism not checked) |
| Ganhos e Gastos (BR) | [br.com.ganhosegastos](https://play.google.com/store/apps/details?id=br.com.ganhosegastos) | 39K | n/a | Free | n/a | 12 Oct 2026 | Generic |
| Motorista Esperto (BR) | [com.lml.motoristaesperto](https://play.google.com/store/apps/details?id=com.lml.motoristaesperto) | 4.1K | n/a | IAP | n/a | 5 Nov 2026 | Screen-reading offer light |
| Ganancias Pro para Conductores (MX) | [com.gananciaspro.app](https://play.google.com/store/apps/details?id=com.gananciaspro.app) | 4.4K | n/a | IAP, MX$34–399 | n/a | 25 Oct 2026 | Small |
| Viaje Rentable (MX) | [com.viajerentable.app](https://play.google.com/store/apps/details?id=com.viajerentable.app) | 4.7K | n/a | Ads + IAP | n/a | 7 Nov 2026 | Small |
| **Catat Duit – Ojol** (ID) | [com.ginicaranyastudio.catatduitojol](https://play.google.com/store/apps/details?id=com.ginicaranyastudio.catatduitojol) | 2.2K (1K+), 425 MAU | n/a | Ads + IAP; Premium Rp 59.000 | No, offline | 19 Oct 2026 | Manual ledger only (orders, fuel, service, installments, bonus target); no GPS/km vs platform; no commission-% model |
| Ojol Profit (ID) | [com.madilasdev.ojolprofit.appdew](https://play.google.com/store/apps/details?id=com.madilasdev.ojolprofit.appdew) | 100+ (Play) | n/a | Ads | No login | 20 May 2026 | Manual ledger; profit/hr, cost/km |
| Ojol Finance (ID) | [com.rafdeveloper.ojolfinance](https://play.google.com/store/apps/details?id=com.rafdeveloper.ojolfinance) | 100+ (Play) | n/a | n/a | n/a | 30 Jul 2026 | Bare ledger |
| **India**: no dedicated captain/rider tracker found | Play searches: "driver earnings tracker uber ola rapido", "taxi driver expense fuel earnings", "delivery boy earnings tracker swiggy zomato", "rapido captain earnings calculator km" | Results are platform apps plus generic taxi ledgers: FazDrive 637, Taxi Driver Expenses App 4.7K, Driver Money 130, TaxiLog 30 installs | | | | | **Search found nothing India-specific** |
| Taxi meters (adjacent, rider-billing) | [Taximeter – Meter App](https://play.google.com/store/apps/details?id=osacky.ridemeter) 1.6M, 4.67; [Taximeter 55](https://play.google.com/store/apps/details?id=com.blocoware.taximeter) 74K; [Super Taxi Meter](https://play.google.com/store/apps/details?id=tech.acmea.supertaximeter) 4K; **[Auto Rickshaw Fare Calculator](https://play.google.com/store/apps/details?id=com.kk.autorickshawfarecalculator) 727K, 4.39 (IN, GPS city-tariff, solo dev)** | | | | | 2021–26 | Charge customers by tariff; none compares own km with platform km or tracks commission |
| US mileage (reference) | Everlance 2.4M; Stride 1.4M | | | | | | US tax mileage; not localised |

Indonesian queries surfaced games with huge reach (Ojol The Game 39M, Ojol Life 5.8M installs; [AG](https://appgoblin.info/apps/codexplore.ojol)). Those are noise for our purpose, but they show how big "ojol" is as a cultural term.

**Round-1 correction:** [07] said "no Indonesian ojol tracker found". Three exist, but all are tiny (≤2.2K installs, launched 2026).

## 4. Feasibility

- **Core (Tier A, no server):** Room ledger (trips, fuel, maintenance, platform payouts). Commission model per platform/programme (ID slot/aceng/Hemat; BR passe/taxa zero; flat %). Net/hr and net/km. Glance widget plus notification-action "Start/Stop trip". PDF via `PdfDocument`. CSV export.
- **GPS trip meter:**
  - Foreground service `foregroundServiceType="location"` plus `FOREGROUND_SERVICE_LOCATION`, with runtime `ACCESS_FINE_LOCATION`, which must be granted and have location services on.
  - On Android 14+, a location FGS **cannot be created while the app is in the background** unless the app holds `ACCESS_BACKGROUND_LOCATION`. It can be started from a visible activity, and Android lists **widget interaction and notification interaction as while-in-use exemptions**. [FGS types](https://developer.android.com/develop/background-work/services/fgs/service-types), [BG-start restrictions](https://developer.android.com/develop/background-work/services/fgs/restrictions-bg-start)
  - So: a Start button in the app, a widget, or an ongoing-notification action means **no background-location permission**.
  - A Quick Settings tile is **not** in the listed while-in-use exemptions, so the tile should open the activity.
  - Android 12+ background-FGS-start limits apply, but the same user-action exemptions cover them.
- **Distance:** sum Fused Location fixes with an accuracy filter (drop fixes worse than about 30 m). Expect the GPS to be already powered by the platform app. That is an inference: a 99 reviewer already complains "gps em tempo real rouba muito da bateria", so battery is a real perception risk. Offer a balanced 5–10 s interval.
- **OCR of earnings screenshots** (user shares a screenshot or picks it from the gallery; we never capture the screen):
  - ML Kit Text Recognition v2 supports **Latin, Devanagari, Chinese, Japanese, Korean**.
  - Size: about 260 KB per script unbundled (Play services download) or about 4 MB bundled.
  - minSdk 23. Output is blocks → lines → elements with bounding boxes. [ML Kit](https://developers.google.com/ml-kit/vision/text-recognition/v2/android)
  - Indonesian, Portuguese, Spanish and English UIs are Latin script, so they are covered; Hindi is covered by Devanagari.
  - **Tamil/Telugu/Bengali/Kannada scripts are not supported**, so OCR works only if the driver app UI is in English or Hindi.
  - Parsing is a regex plus label-anchor problem per platform layout (Rp/₹/R$/MX$ amounts, "km", "Pendapatan", "Ganhos"). Layouts change, so make it user-correctable.
  - Bundle the Latin model (+4 MB) so OCR works offline on first run.
- **Optional auto-log:** NotificationListener can parse payout notifications, as Lucro do Motor already does on Play. Policy status of NLS: no official text found (Round-1 [16]). Make it opt-in and phase 2.
- **Min SDK / devices:** minSdk 24–26 is fine. Device share for each SDK level was not re-verified tonight.
- **Offline:** 100%. Internet only for ads, billing and optional Drive backup.

## 5. Play policy & legal risks

| Risk | Official source | Mitigation |
|---|---|---|
| Location FGS declaration: on targetSdk 34+, declare the FGS type in Play Console with a description, the user impact if interrupted, and a **video showing the user starting it**. Location use cases listed: "user-initiated location sharing… vehicle activity tracking" and "Navigation… tracking rides for ride-share". "FGS access is subject to review." | [Play FGS requirements (13392821)](https://support.google.com/googleplay/android-developer/answer/13392821) | Pick "user-initiated / vehicle activity tracking". Start/stop is always manual. Stop the FGS at trip end. Record a 30 s video. |
| Background location: an FGS must be "initiated as a continuation of an in-app, user-initiated action" and "terminated immediately" when done. Location use for drivers is not listed as approved ("Delivery/service tracking… for users (**not drivers**)"). Passive start/stop detection counts as background. | [Play location policy (9799150)](https://support.google.com/googleplay/android-developer/answer/9799150) | **Do not request `ACCESS_BACKGROUND_LOCATION`.** No auto drive-detection in v1. Show a prominent disclosure before the permission. Never use location for ads; the disclosure must mention ads if ads are present. **Corrects the longlist's LOC flag: background-location declaration not needed; FGS declaration needed.** |
| Accessibility (if ever tempted to read offers like GigU/DRIVH): a non-tool app needs an in-app disclosure, affirmative consent, a declaration and a video. "Autonomously initiate, plan, and execute actions" is prohibited; static rule-based "if X then Y" is allowed. | [Play Accessibility (10964491)](https://support.google.com/googleplay/android-developer/answer/10964491) | Out of scope by design: we never read platform screens. Use this as a marketing line ("no screen reading, no ban risk"). |
| Platform retaliation and IP. **Uber v. StopClub (TJSP 2207360-65.2023.8.26.0000):** an injunction was granted on 4 Aug 2023 (fines of up to R$500K/day were cited), then **revoked on 22 Aug 2023**. The panel found no evidence of IP/copyright violation or unfair competition, and called blocking the tools "manifesto abuso de direito autoral pela Uber". No final merits ruling found. **CADE:** the superintendency closed StopClub's antitrust complaint in late 2025 (insufficient evidence), then reopened it on appeal in Jan 2026; "não há decisão final". StopClub alleges Uber penalised drivers using such tools (allegation only). | [Tecnoblog, 23 Aug 2023](https://tecnoblog.net/noticias/entenda-a-disputa-entre-uber-e-stopclub-nos-tribunais/); [Migalhas, Apr 2024](https://www.migalhas.com.br/quentes/404804/tj-sp-valida-stopclub-app-que-calcula-ganhos-em-corridas-da-uber); [Outras Palavras, Sep 2023](https://outraspalavras.net/desigualdades-mundo/a-empresa-carioca-que-a-uber-quer-matar/) (530K active users); [Estado de Minas, 29 Jan 2026](https://www.em.com.br/economia/2026/01/7343744-cade-desarquiva-caso-e-retoma-analise-de-processo-contra-uber.html) | The case was about **auto-decline and offer reading**, not a driver's own ledger or GPS. Our design touches no platform app. Make no auto-accept/decline. Add an "independent, not affiliated" disclaimer. **The GigU = StopClub link is not stated in any fetched article** (Round-1 search summaries only), so mark it unverified. |
| Trademarks (Uber/Gojek/Rapido names and logos in the listing) | Play metadata/impersonation policy (not re-fetched) | Use text mentions only ("works alongside ride apps"); no logos in icon or screenshots. |
| Financial-features declaration | Not checked tonight | A ledger is not a loan or financial product. Answer "no financial features". |

## 6. Money

- **Price anchors seen (IAP ranges, Play country stores, Nov 2026):**
  - ID: Catat Duit Ojol Premium **Rp 59.000**.
  - BR: Lucro do Motor **R$9.99–59.99**; GigU **R$12.90–114.99**; DRIVH R$5.23–299.99.
  - MX: Ruta Rentable **MX$129–789** (monthly/annual sub); Ganancias Pro MX$34–399.
  - India: no tracker priced in INR was found; the generic Round-1 anchor is ₹49–299 ([12]).
- **Revenue reality:** AppGoblin puts almost all trackers at "$<10K/month", except GigU and Ojol games at "$10K+". GigU is 100% IAP, Drivvo 57% ads. Offer-graders monetise with subscriptions because they deliver value per trip. Ledgers do not.
- **Model for us:**
  - Free core ledger plus a GPS meter with a trip cap.
  - Banner ads off-trip only (never during driving).
  - One-time "Pro" unlock: unlimited trips, PDF dispute/proof-of-income export, multi-platform commission models, backup. Price around ₹149–199 / Rp 39–59K / R$14.90 / MX$79, with a weekly sub option for IN/ID (36% of IN/SEA plans are weekly per [12]).
- **Expectation (estimate, method: comparables):** if it reaches 50–300K installs in IN/ID in year 1, low hundreds to low thousands of USD per month. It is a portfolio app, not a big earner.

## 7. MVP build plan (solo, about 4–5 weeks)

**v1:**
1. Shift and trip log in 2 taps (widget plus notification actions).
2. GPS trip meter with an FGS, per-trip km, minutes and waiting time, and a "platform said X km" field, giving a running **Δkm %**.
3. Fuel/charging log and cost/km (user enters the fuel price; **current fuel prices are unknown** tonight because the globalpetrolprices fetch failed).
4. Commission/programme presets: ID 20% cap vs actual; IN Rapido/Uber subscription-style fees; BR passe.
5. Net/hr, net/km and a daily/weekly target.
6. Share-a-screenshot → ML Kit OCR → prefilled payout (user confirms).
7. Monthly PDF: trips, GPS km vs platform km, net income ("bukti penghasilan" / proof of income, dispute appendix).
8. 78-language pipeline, with Bahasa Indonesia, Hindi, Tamil, Telugu, Marathi, Bengali, PT-BR and ES-MX first.

**Reused from FeedBlock:** Compose UI kit, Play Billing, AdMob, localisation pipeline, Robolectric setup, permission-onboarding/disclosure screens, FGS experience.

**New work:** location FGS, distance filter, OCR parser, PDF.

**Weeks:** 1.5 ledger and presets; 1 GPS meter and FGS policy video; 1 OCR and PDF; 0.5–1 localisation, store listing and testing (12 testers × 14 days if this is a new account, per [12]).

## 8. Weekend validation test

1. Publish a Play listing (closed/open test) "Driver Meter: km asli vs km aplikasi" in ID and "Rapido/Uber captain km & kamai meter" in IN, with screenshots of the Δkm PDF. Track store-listing conversion via Play Console experiments.
2. Post a 60-second demo in 3–5 Indonesian ojol Facebook groups and on TikTok (not reachable tonight) and in Indian captain Telegram/WhatsApp groups. Ask: "Would you pay Rp 39K / ₹149 once for a km-proof PDF?" Count replies and DMs.
3. Interview 5 local bike-taxi/auto drivers: do they ever dispute km? What do they use today: a notebook, Excel, nothing?
4. **Pass bar (suggested):** ≥25% listing conversion, ≥30 waitlist sign-ups, or ≥3 of 5 drivers saying they've lost money on km.

## 9. Key numbers

- Screen-reader calculators: GigU 2.8M, Ruta Rentable 317K in about 2 months, DRIVH 243K. No-screen ledgers: Catat Duit Ojol 2.2K, Lucro do Motor 500+. India dedicated: none found.
- Platform reach: Uber Driver 233M, Grab Driver 64M, Rapido Captain 50M, Swiggy DP 38M, Gojek Driver 14M installs.
- iOS low-star share: Uber Driver BR 91%, 99 BR 95%, Grab Driver ID 43%; Uber Driver IN has 24 of 150 recent reviews on km mismatch.

## 10. Re-score (1–5)

| Factor | R1 | R2 | Why |
|---|---|---|---|
| Pain (P) | 4 | 4 | Commission and pay pain confirmed in BR/ID reviews and protests; km mismatch evidenced only in India so far |
| Alternatives gap (G) | 3 | 3 | BR/MX crowded (20+ apps, GigU 2.8M; Lucro do Motor has our features). IN gap real (none found); ID only tiny ledgers. G=4 for IN/ID only |
| Reach (R) | 5 | 4 | Huge driver base, but no-screen ledgers show weak pull (≤47K installs except Drivvo) |
| WTP (W) | 2 | 2 | Price anchors exist (Rp 59K, R$9.99+, MX$129+), but most trackers earn <$10K/month; IN/ID drivers are low-income |
| Build speed (B) | 4 | 4 | 4–5 weeks; the FGS declaration is routine |
| Fit (F) | 4 | 4 | Billing, ads, localisation and FGS reuse; no Accessibility needed |
| **Total (1.5P + 1.5G + R + W + B + F)** | **25.5** | **24.5** | −1.0, all from reach: no-screen ledgers show weak pull. Scored as the IN/ID pivot with G = 4 → **26.0** (+0.5 vs R1) |

## 11. Open questions

- Do Indian/Indonesian drivers actually dispute km, or only fares? The India evidence is iOS-only (an affluent skew); no Play review text was captured.
- Does Play approve a **driver-side** "location" FGS under "vehicle activity tracking"? No official example names drivers. Validate with an internal-test submission.
- Platform reaction: do Gojek/Grab/Rapido terms forbid running a second GPS app? Not checked; unlikely, since it's the driver's own phone.
- Which earnings screens do drivers screenshot (Gojek "Pendapatan", Rapido "Earnings")? Collect 20 sample screenshots to train the regex parser.
- NotificationListener policy for auto-logging payouts: unverified (Lucro do Motor does it on Play).
- The fuel prices for each country and the Indonesian ojol driver count were not collected.
- The GigU/StopClub identity, and any TJSP merits ruling or CADE decision after Jan 2026, are unknown.
