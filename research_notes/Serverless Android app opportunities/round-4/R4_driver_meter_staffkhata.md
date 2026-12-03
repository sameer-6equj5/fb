# Round 4: Driver Meter (S09) and StaffKhata (T2), finalist strengthening

Written 2026-11-18, 06:00–06:25 IST, from Round 2 dossiers S09 and T2, red teams RT3 (S09) and RT2 (T2), and fact-check FC1. No FC2 file exists in round-3.

**Source note.** WebSearch was exhausted for the session (200-call cap) on the first query, so no news or forum search was run tonight. Everything new below comes from:
- live Google Play search pages and detail pages (curl);
- Google Play's review endpoint (`batchexecute UsvDTd`, newest 150 reviews per app, `hl=en&gl=in`).

These are the first **Android** review samples for both ideas, which Round 2 could not get. Theme counts are my regex tallies (word-bounded), so treat them as approximate.

---

# Part A: Driver Meter (S09)

## A1. Evidence gaps closed

| Gap (from RT3 / FC1) | What I found tonight | Status |
|---|---|---|
| **Android complaints from India** (Round 2 had iOS only) | **Rapido Captain** (com.rapido.rider) on Play India: **83 of the latest 150 reviews are 1–3★**. The sample is narrow: 15–16 Nov 2026 only. Themes: **10 mention km/distance**, mostly low per-km pay and long pickups rather than mis-measured trips ("as low as 6.5/km for 20-200 Kms"; "only 260 rupees for a 30 km trip"; "hotel 1 km dur hota he… location 1 km alag", i.e. the hotel is 1 km away and the drop is 1 km somewhere else). **17 mention plan/recharge/fee** ("recharge plan in 1000 rupees… monthly EMI IS 25000"; "Only one plan is displayed"). | ✅ Closed. This supports RT3's reframe: **unpaid/dead km and per-km rate**, not trip-distance disputes. |
| Uber Driver on Android | The `gl=in` review sample came back **global** (£, $, Walmart), so it is not India evidence. Its themes are the same (per-km fare maths: "£10 for 17.7 km = 75 cents/km"). | ⚠️ Global only; not used as India evidence |
| **India Play competitors** ("none found" claim) | 4 new Play India searches: "ola uber driver daily earning expense calculator", "taxi driver kamai hisab", "cab driver income fuel expense app", "bike taxi captain earning tracker". They returned platform apps (Ola, Uber, Rapido, Porter, Namma Yatri-type driver apps), generic money managers and fuel loggers. Small trackers found: Taxi Driver Expenses App (sohneetraders) 1K+, last updated Jan 2026; FazDrive; Driver Money; Mileage Tracker: DriverAI 1K+ (US-style mileage); Fuel Tracker India: Bharometer 100+ (fuel only). | **None found in 8 searches** (4 in R2, 4 tonight). No India app compares driven km with paid km or tracks passes. |
| **Indonesian ojol trackers** | 4 Play Indonesia searches ("catatan keuangan ojol", "hitung pendapatan ojol gojek grab", "argo ojol km", "aplikasi driver ojol pengeluaran bensin"). **The 2026 clone wave continues** beyond R2's three apps: **TarikanKu: Driver Income Log** (id.rufi.tarikanku; 1+ installs; updated 9 Nov 2026), which closes a shift without logging each order and shows take-home after fuel/food/parking/instalments, **per hour and per km**, and which platform pays best; **Catatan Ojol: Driver Earnings** (com.pentarab.maple45; 0+; Oct 2026), with one-tap order buttons, shift start/end, net/hour and IAP; Hitung Kendaraan Harian 1K+. Adjacent: **DriveMap – Asisten Driver Ojol** 5K+ (community hotspot map, updated 17 Nov 2026); **Ojol Optimizer** 500+ (IAP), which claims to "lock GPS… prevents GPS jumping", a sign that drivers worry about GPS accuracy. | ✅ Closed. **The ledger is now commodity in Indonesia.** None of these shows a user-started GPS meter of driven km against paid km. Our gap is **GPS driven-vs-paid km + passes/cut + PDF + distribution**, not "a ledger". |
| India pass/commission prices for 2026 | Not found: WebSearch was exhausted. The only 2026 signal is one Rapido review ("recharge plan in 1000 rupees"). RT3's 2025 snippets stand (Ola ~₹67/day, June 2025). | ❌ Still unknown. Make pass prices user-editable presets, not hard-coded. |
| Play location-FGS approval for a driver's own meter | No new official text. RT3's reading stands: the closest use case is "vehicle activity tracking" / "ride tracking for ride share". | ❌ Still open. Settle it with a week-1 internal-test submission. |
| OEM killing the meter | Not device-tested. | ❌ Open. Needs a Redmi + Tecno shift test. |

## A2. Final card (≈140 words)

**Driver Meter (Tier A; India and Indonesia first).** Drivers can't see what a shift really pays. On Rapido Captain's Play page, 83 of the latest 150 reviews are low-star, and captains do per-km maths themselves ("₹260 for a 30 km trip", "6.5/km"). Indonesian drivers report effective platform cuts of 50%+ against a 20% cap. Existing apps fail in three ways:
- they read the offer screen, which brings ban and legal risk (GigU, DRIVH);
- they are manual ledgers, which are now commodity in Indonesia (TarikanKu, Catatan Ojol);
- or they don't exist at all for India (none found in 8 Play searches).

Ours: one tap starts a shift meter, and the app shows **"driven 100 km, paid for 62"**, net per km and per hour, "did I earn back today's pass?", and a monthly proof-of-income PDF. Offline, no account. **Risk:** Play's location review and phone makers killing the meter. **Fix:** declare it in week 1 and mark gaps honestly. **Weekend test:** interview 5 drivers and post a demo in driver groups.

## A3. MVP spec (v1)

1. **Shift meter:** one Start/Stop from the app, a widget or the notification. It runs a location foreground service, records driven km, online hours and gaps (marked, not hidden), and shows live km in the ongoing notification. **No background location.** There is no map view, and fixes come every 5–10 s with an accuracy filter.
2. **End-of-shift close (one screen):** paid km and payout per platform, typed or taken from an earnings screenshot. That gives **paid ÷ driven km**, net per km and net per hour.
3. **Costs:** fuel/CNG/charging entries, the day's pass, food and parking, with editable presets per platform (pass per day, commission %). Indonesia presets cover the 20% cap vs actual.
4. **Screenshot OCR** (ML Kit Latin + Devanagari, bundled): the user shares a screenshot and confirms the parsed amount. We never capture the screen and never use Accessibility.
5. **Monthly PDF:** proof of income ("bukti penghasilan") plus a dead-km appendix, shared via WhatsApp.
6. **Shareable card:** "paid 62 of 100 km today". This is the growth loop.
7. **"My papers" tab** (RT3 merge of S05): renewal dates for permit, insurance, PUC, fitness and badge, with local reminders.
8. **Permissions:** ACCESS_FINE/COARSE_LOCATION, FOREGROUND_SERVICE_LOCATION, POST_NOTIFICATIONS. No contacts, SMS, Accessibility or overlay. NotificationListener auto-log stays deferred to v2 because its policy is unwritten.
9. **Screens:** Home (Start shift + today's numbers), Close shift, History/charts, Costs and presets, Papers, PDF/export, Settings/Pro.
10. **Reused from FeedBlock:** the FGS/permission-onboarding and prominent-disclosure screens, Play Billing, AdMob (off-shift screens only), the 78-language pipeline, the Compose kit and Robolectric.
11. **Build time:** about **5 weeks solo**:
    - week 1: FGS + Play declaration on internal test;
    - weeks 2–3: ledger, presets, close screen;
    - week 4: OCR + PDF;
    - week 5: localisation, store listing, 12 testers × 14 days.
12. **Launch:** India in Hindi, English, Tamil, Telugu, Kannada, Marathi and Bengali, plus Indonesia in Bahasa Indonesia. Brazil (PT-BR) and Mexico come later; they are crowded with offer-readers.

## A4. Money

- **India:** free meter + ledger. **Pro one-time ₹149–199** (unlimited history, PDF, multi-platform presets, backup). Banner ads only off-shift.
- **Indonesia:** **Pro one-time Rp 39.000–59.000**. The anchor is Catat Duit Ojol Premium at Rp 59.000. One-time because QRIS, cash and virtual accounts can't pay subscriptions (RT3).
- **Brazil / Mexico (later):** R$14.90 / MX$79 one-time. The offer-readers there charge subscriptions.
- **12-month expectation (realistic):** the comparables are small:
  - Indonesian ledgers: ≤2.2K installs (Catat Duit Ojol), newer ones 0–1K;
  - Auto Rickshaw Fare Calculator: 727K installs, but <$10K/month and ~20K MAU (AppGoblin);
  - India captain trackers: none found.

  With driver-group distribution I'd expect **5K–30K installs** in year 1. At 1–2% Pro conversion and about $2 net per sale, plus small ads, that is **roughly $150–1,500 for the year**. It is a portfolio and channel app (with the papers module) unless the share card spreads in driver groups.

## A5. Key numbers

- Rapido Captain Play India: 83 of 150 latest reviews 1–3★ (15–16 Nov 2026). Platform reach: Rapido Captain 50.3M installs (AppGoblin, 2026, ✅ FC1).
- Uber Driver India iOS: about 24 of 150 recent reviews concern distance paid vs travelled (Round 1 note 15, 2026).
- Indonesia: drivers claim 50–53% effective cuts vs the 20% cap (Katadata, May 2025). Ojol trackers on Play are all ≤2.2K installs (Play/AppGoblin, Nov 2026).

## A6. Final score

P4 · G3 · R4 · W2 · B4 · F4 → 6 + 4.5 + 4 + 2 + 4 + 4 = **24.5 (unchanged vs R3)**. The Android evidence confirms the pain, but Indonesia's growing ledger wave keeps the gap at 3. The gap now rests on GPS driven-vs-paid km plus distribution.

---

# Part B: StaffKhata (T2)

## B1. Evidence gaps closed

| Gap (from RT2 / T2 §11) | What I found tonight | Status |
|---|---|---|
| **Android review shares for PagarBook and SalaryBox** (Round 2 was iOS-heavy) | **PagarBook Play India, latest 150 (29 Jun–15 Nov 2026): 78 are 1–3★.** Themes among the 78 low reviews:<ul><li>bugs, updates or crashes 23;</li><li>support 15;</li><li>**pay/price 6** ("Recent updates removed useful mobile features and now ask existing paid customers to pay extra… on the web"; "once they sold subscription they never received any call");</li><li>**data loss/export 5** ("after updating I lost all loan details"; "every loan balance was 0"; "use this app just as backup… note down details in excel");</li><li>staff-side 5;</li><li>38 unmatched or generic, including **salary-logic gaps** ("Sunday count nahi hota, over time count nahi hota, festival count nahi hota", i.e. Sundays, overtime and festivals aren't counted; "doesn't calculate or deduct employee leaves"; "weekly payment per piece ka record rkhna bahut hi mushkil", i.e. keeping weekly piece-rate pay records is very hard) and battery drain.</li></ul>**SalaryBox Play India, latest 150 (26 Sep–16 Nov 2026): only 16 are low.** About 6 of those concern pay/renewal ("after subscription they… restrict it to a few features"; "forcing much higher rates" for added seats; "on the renewal… pay double subscriptions and hides current data"). | ✅ Closed. **Correction:** on Android the PagarBook pain is mostly **reliability and update regressions**, with data loss second. The "data hostage" quotes are mainly iOS (R2) plus one or two SalaryBox Android reviews. SalaryBox's Android users are largely satisfied. |
| **Do shop owners accept "no cloud"?** | **Direct demand for "no cloud" is near zero.** Across six Play samples (PagarBook, SalaryBox, Attendance Register, HajariBook, FactoTime, Daily Attendance–Offline; up to 150 reviews each), mentions of offline/internet/cloud/privacy number **1** (devravik offline app: "very useful app, working offline without internet"). **Multi-user requests do appear:** PagarBook "provide Multi user login feature… in free category", "my manager's app isn't opening", and a request to block the same ID on multiple devices. Incumbents sell **offline-with-sync**, not no-cloud: PagarBook's listing says "Works when there is no internet… syncs… when the internet becomes available". Vyapar's listing (10M+, GST billing) has "Offline Mode… Auto-syncs when online". One Vyapar reviewer asks "Can this app be used without an internet connection?". **Indirect acceptance:** the devravik offline app has 10K+ installs and 4.7★ after ~20 months; iOS LaborRegister has 132 ratings in 3 months (R2); owners keep Excel/paper copies. | ✅ Answered, and **it changes positioning**: sell "**works offline, data never locked, free Excel export, pay once**", with sync as an option. Do not lead with "no cloud". Owners want reliability and ownership, not the absence of a server. |
| Pricing (real price points) | Confirmed in R2/RT2 (SalaryBox ₹1,350/mo + ₹27/user; HajariBook ₹99–999/mo; PagarBook ₹15K quotes). PagarBook's Play page now shows an IAP range of ₹11–₹4,650 per item, but **its attribution is unverified** (it could belong to similar-app blocks), so it is not used. | ⚠️ No new verified anchor |
| Local-first payers | Still none proven. The devravik offline app has no IAP or ads. | ❌ Open. The ₹699 interview ask settles it. |
| Who is "Attendance Register Staff App" (com.khatabook.*, 5M+)? | Its latest 150 Play reviews (30 Sep–16 Nov 2026) are 27 low. The 5★ reviews read templated ("Cooks and delivery staff at the cloud kitchen…", "small factory managers"). | ⚠️ Still suspicious; its ownership is unverified |

## B2. Final card (≈140 words)

**StaffKhata: attendance and pay register (Tier A; second-phone sync Tier B).** Small employers' staff apps break or lock them in. On PagarBook's Play page, 78 of the latest 150 reviews are low-star, citing:
- updates that wiped loan balances;
- Sundays, overtime and festivals not counted;
- paid features moved behind extra fees.

On iOS, users quote "premium of ₹15,000… or my entire data will be lost". Cloud incumbents are sold by sales teams with renewal hikes. The free offline apps (10K+ installs) do daily pay only, with no monthly-salary logic and few languages.

Ours: one-tap hajri, advances, 26/30-day salary rules, a payslip PDF to WhatsApp, **free Excel export forever**, works offline, no login, 9+ Indian languages. Paid: lifetime Pro at ₹699, plus manager-phone sync at ₹99/month. **Risk:** owners may not pay for a local app. **Fix:** test before building sync. **Weekend test:** visit 10 shops, ask for ₹699, and count how many have a supervisor marking attendance.

## B3. MVP spec (v1 Tier A; v2 Tier B)

1. **Staff list:** add staff via the system contact picker (no READ_CONTACTS), with wage type (monthly, daily, hourly, **piece/weekly**), joining and exit dates, and an optional photo.
2. **Daily grid:** one tap for P/A/½/OT/leave/week-off/festival holiday, bulk "all present", and editing of any past day.
3. **Salary engine:** 26/30/actual-day bases, paid Sundays and festivals, OT rate, leave deduction, advances (shown as "advance given") with carry-forward, and month close. Unit-tested against the PagarBook complaint cases.
4. **Outputs:** payslip PDF and month register shared to WhatsApp, plus **free CSV/XLSX export always**.
5. **Safety:** JSON/ZIP backup through the system file picker, Android Auto Backup, a "last backup N days ago" banner with a weekly reminder, and a BiometricPrompt app lock.
6. **Permissions:** POST_NOTIFICATIONS (daily "mark attendance" reminder via WorkManager). Nothing else sensitive.
7. **Screens:** Today grid, Staff, Staff detail/ledger, Month close, Reports/export, Backup, Settings/Pro.
8. **v1.1:** importer for PagarBook/SalaryBox Excel exports (needs sample files) and multi-site.
9. **v2 Tier B (+3 weeks):** Firestore sync with invite-code pairing and anonymous/Google auth (no OTP). The manager role can mark attendance but can't edit rates or closed months; conflicts resolve last-write-wins per day cell. Spark covers about 800 daily-active shops, then ≤$1.5/month per 1,000 shops (RT2).
10. **Reused from FeedBlock:** Play Billing (INAPP + SUBS), the 78-language pipeline, the Compose kit, Robolectric and the no-signup brand copy. No Accessibility or overlay reuse.
11. **Build time:** **5 weeks solo for v1** (RT2: salary edge cases, XLSX and backup safety are real work), plus 3 weeks for sync.
12. **Launch:** India in Hindi, English, Marathi, Gujarati, Bengali, Tamil, Telugu, Kannada, Punjabi and Urdu. Next: Pakistan and Bangladesh (Urdu/Bangla "hazri"), then Gulf SMEs (Arabic). HajariBook already lists PKR, QAR, SAR, AED, LKR and ZAR.

## B4. Money

- **India:** free up to 5 staff with full features and export. **Pro lifetime ₹699** (A/B test ₹499 vs ₹999). **Sync ₹99/month or ₹999/year** per shop. No ads on salary or payslip screens.
- **Pakistan / Bangladesh:** Pro at the Play local-tier equivalent of about $5; sync about $1/month. Payment habits were not verified tonight.
- **Gulf (later):** Pro about AED/SAR 19–29; sync about AED/SAR 9/month. This is an inference from HajariBook's currency list; there is no price evidence.
- **12-month expectation (realistic):** the closest comparable is the devravik offline app at 10K+ installs (~3.8K MAU) after ~20 months, with no monetisation. With Hindi/regional ASO, the "pagarbook alternative free" keyword and trade-group posts, I'd expect **5K–25K installs in year 1**. Assume 40–60% are owners rather than staff tracking themselves, and 2–4% of owners buying at ₹699 (≈₹594 after Play's fee). That gives **roughly ₹0.25–3.5 lakh ($300–4,200)** in the first year, plus a small sync base. It is the best per-user WTP among the finalists, but distribution against PagarBook/SalaryBox search dominance is the binding constraint.

## B5. Key numbers

- PagarBook Play India: 78 of 150 latest reviews 1–3★ (Jun–Nov 2026), and 10M+ installs. SalaryBox: 16 of 150 low, 5M+ installs (Play, Nov 2026).
- Self-serve price anchors: SalaryBox ₹1,350/mo + ₹27/user; HajariBook ₹99–999/mo + GST (vendor pricing pages, Nov 2026, ✅ RT2).
- Offline local-first comparable: Daily Attendance App – Offline, 10K+ installs, 4.7★, ~3.8K MAU (Play/AppGoblin, Nov 2026). Sync cost: Spark covers about 800 shops/day, then ≤$1.5/month per 1,000 shops (Firestore pricing, 2026).

## B6. Final score

P4 · G2 · R4 · W3 · B4 · F4 → 6 + 3 + 4 + 3 + 4 + 4 = **24.0 (unchanged vs R3)**. Android data confirms the pain, but shifts it from "hostage" to reliability, salary logic and lost data. The "no cloud" finding changes the pitch, not the score.

---

## Still unknown (both ideas)

- India 2026 driver pass prices (WebSearch exhausted); Play's verdict on a driver-side location FGS; OEM kill rates for a location FGS on Redmi/Tecno.
- Whether owners pay for a local-first staff app; the share of SMEs where a supervisor marks attendance (the Tier B demand); PagarBook/SalaryBox export formats for the importer.
- Who owns the com.khatabook.attendanceregister app.

## Sources used tonight

- Play reviews endpoint (newest 150, `hl=en&gl=in`) for com.rapido.rider, com.ubercab.driver, com.gyantech.pagarbook, in.product.salary, com.devravik.attendassist, com.khatabook.attendanceregister, com.fiveone.labour, com.factotime.attendance.app, in.android.vyapar. Raw files are in `a temporary folder (since deleted)`.
- Play listings:
  - [TarikanKu](https://play.google.com/store/apps/details?id=id.rufi.tarikanku)
  - [Catatan Ojol](https://play.google.com/store/apps/details?id=com.pentarab.maple45)
  - [DriveMap](https://play.google.com/store/apps/details?id=id.drivemap.app)
  - [Ojol Optimizer](https://play.google.com/store/apps/details?id=com.aistudio.ojoloptimizer.v4)
  - [Hitung Kendaraan Harian](https://play.google.com/store/apps/details?id=com.tanakacorp.hitungkendaraanharian)
  - [Taxi Driver Expenses App](https://play.google.com/store/apps/details?id=com.sohneetraders.taxidriverincomeandexpensesapp)
  - [Mileage Tracker: DriverAI](https://play.google.com/store/apps/details?id=com.driverai.mileagetripstracker)
  - [Bharometer](https://play.google.com/store/apps/details?id=com.positivafilms.bharometer)
  - [PagarBook](https://play.google.com/store/apps/details?id=com.gyantech.pagarbook)
  - [Vyapar](https://play.google.com/store/apps/details?id=in.android.vyapar)
  - [Rapido Captain](https://play.google.com/store/apps/details?id=com.rapido.rider)
- Play search pages (`/store/search?q=…&gl=in` and `&gl=id`), with the queries listed in A1.
- Carried from earlier rounds: R2 dossiers S09 and T2; RT3 §2; RT2 §4; FC1 S09 rows.
