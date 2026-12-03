# RT3: Red team, regional + documents ideas (S03, S09, T1, S05)

Round 3, written 2026-11-18 (IST). Reviewer stance: sceptical product + Android + Play-policy review, then the fix.

**How to read the labels.** ✅ = I opened the source tonight and it says that. ⚠️ = weaker than the dossier states. ❌ = wrong. "From memory" = my own recall, not checked tonight; treat as a lead. Play listing data below was fetched tonight straight from play.google.com (search pages and listing pages), which three of the four Round 2 dossiers could not reach (S09 could). Install counts and first-release dates for the small apps are AppGoblin figures, also fetched tonight.

Score formula (same as the long list): Total = 1.5×Pain + 1.5×Gap + Reach + WTP + Build + Fit.

## Summary

| Idea | Verdict | R2 score | R3 score | What changed |
|---|---|---|---|---|
| T1 Migrant Pocket File (ledger-led) | KEEP-WITH-FIXES (niche pick) | 25.5 | **25.5** | Unchanged in total. Muddah is on Play with a "0+" install badge, so the vault half has no pull by itself; a 39K-review Nepali migrant app shows the audience is reachable on Android |
| S09 Driver Meter (India + Indonesia) | KEEP-WITH-FIXES | 24.5 / 26.0 | **24.5** | I use 24.5, not the 26.0 pivot score: generic GPS mileage trackers already measure own km. Reframed from "per-trip km proof" to "shift meter: paid km vs driven km" |
| S03 Data Detective | KEEP-WITH-FIXES (as a FeedBlock funnel or tab) | 24.0 | **24.0** | Unchanged. Privacy angle against the biggest incumbent is now verified; the "hidden traffic" hook is downgraded |
| S05 Document glovebox | PIVOT-TO a shared "papers" module (inside S09 and T1) | 24.5 | **23.5** | Reach 4 → 3: five offline expiry apps found on Play; the two that are 5–7 months old have 337 and 139 installs |

**Play payment reach, checked tonight** ([Play help 2651410](https://support.google.com/googleplay/answer/2651410), per-country versions):

| Country | Methods the page lists | Consequence |
|---|---|---|
| Nigeria | Visa, Mastercard, JCB, Verve. No carrier billing, no mobile money | Few can buy; S03's direct revenue is close to nil (see S03 row 2) |
| Kenya | Cards + Airtel Money. M-Pesa is not on the page | Same |
| Indonesia | Cards; carrier billing (Telkomsel, Indosat, XL/AXIS, Tri, Smartfren); DANA, GoPay, OVO, ShopeePay, Doku; cash at Alfamart/Indomaret; virtual-account transfer; QRIS. **Cash, virtual account and QRIS can't pay for subscriptions** | Best payment reach of the four ideas. A one-time unlock suits it better than S09's weekly-subscription suggestion |
| Saudi Arabia | Amex, Mastercard, Visa; **carrier billing: STC, Mobily, Zain, Virgin**; Play balance | A worker in the Gulf with a prepaid SIM can pay. This is who pays for T1 and S05 |
| Nepal, Bangladesh | Paid apps **are available** in both ([paid app availability](https://support.google.com/googleplay/answer/143779), ✅). Payment methods: neither has its own entry on the methods page (both country codes returned the US version) | "Cards only" is an inference from that page's "other countries" fallback (Amex, Discover, Mastercard, Visa). No wallet or carrier billing confirmed |
| Ethiopia | **Not on the paid-app availability list** | No purchases at all: an Amharic build of S03 can only earn from ads |

---

## 1. T1: Migrant Pocket File (broker-payment ledger + Gulf document vault)

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **Wrong moment.** The ledger only helps if payments are logged before the fraud is known. A hopeful pre-departure worker won't install an "evidence against my broker" app. | Sell it as **"my foreign-job file"**: a checklist and organiser (passport, medical, contract, payments, tickets). Evidence is the by-product. Install trigger: counselling at a Migrant Resource Centre or a paralegal visit, not Play search. |
| 2 | **Distribution.** NGO apps with grants stalled (JGW ~9K downloads). Play search demand for the ledger is zero ("manpower fraud complaint": 0 suggestions). | The audience is on Android and reachable through one private channel: **Baideshik Rojgar** (Sajha Sabal Media) shows **4.5★ from 39.2K reviews** on Play Nepal (fetched tonight; the dossier only had the iOS figure of 2.9K). Ask for cross-promotion or a paid placement there, alongside the NGO route. The DoFE/BMET portals (July 2026) are the timing hook. |
| 3 | **Self-asserted records are weak evidence.** | Capture originals, not typed notes: receipt photos, WhatsApp screenshots and audio shared into the app, each with a hash and timestamp. Add nudges that change behaviour ("ask for a receipt", "pay by bank or wallet, not cash"). Never say "court-proof". |
| 4 | **Phone taken by the employer or broker.** | Must be v1: one-tap "send a copy to family" (PDF over WhatsApp) and an encrypted backup file. PIN lock and a neutral name option. |
| 5 | **Users can't pay.** Paid apps are available in Nepal and Bangladesh, but only cards are indicated (table above), and fraud victims are the poorest users. | Ledger and export stay free forever. Charge the **Gulf side**: vault Pro priced in SAR/AED, where carrier billing is verified. Treat grants or NGO white-labelling as upside, not the plan. |
| 6 | **Vault half shows no pull yet.** Muddah is on Play (`com.chen.muddah`, badge "0+", SAR 40.99 Pro, first released 25 Oct 2026). A second app, Muddaty (`com.muddaty.app`, released 5 Oct 2026), offers the same offline Hijri + Gregorian reminders in English/Arabic: 18 installs, SAR 29.99. Both are under two months old, so this is weak evidence; the Round 2 search finding (people search to *check* iqama status, not to be reminded) is the stronger one. | Don't ship the vault as its own listing. Keep it as a module of the ledger app. The remaining gap is migrant-home languages: Muddah lists English, Arabic, Hindi, Urdu and Japanese only (verified on Play). |
| 7 | **"No internet permission" claim.** Developers report that Play Billing Library v6+ adds the INTERNET permission to the merged manifest ([r/androiddev thread, Jul 2024](https://lr.eu.psf.lt/r/androiddev/comments/1e4ctxd/psa_play_billing_library_v6_silently_adds_the/ldf1exo/?context=3), search snippet; no official doc found). | Check the merged manifest first. Safe claim either way: "no account, no ads, no analytics, nothing leaves your phone". |
| 8 | **Low-end phones.** A PDF with 30 photos can run out of memory on a 2GB phone. ML Kit's document scanner needs 1.7GB of RAM and returns UNSUPPORTED below it ([ML Kit](https://developers.google.com/ml-kit/vision/doc-scanner/android), ✅). | Downscale on import, write the PDF one page at a time, and fall back to the plain camera intent. |
| 9 | **Unknown portal upload limits.** | Export two shapes: one PDF, and a folder of numbered JPEGs with an index page. |
| 10 | **Play policy:** government-affiliation and "legal evidence" claims. | No government names or logos in title or icon; link out only; "personal record to help you prepare a complaint". |

### Verdict: KEEP-WITH-FIXES, as a niche pick

No hard blocker. It is the sharpest pain of the four and the only one where a search (web, App Store, and now Play Nepal) found no direct competitor. It is impact and portfolio work, not income.

### Spot-checks

- ✅ **IPA figures.** The page says "eight percent of migrant households have experienced fraud from a recruiter", "only 23 percent of defrauded households have filed formal complaints", "largely due to a complex case system that requires legal knowledge and documentation". Sample 750 + 380 = 1,130 ✅. Minor: the page gives both 128 and 75 villages. ([IPA](https://poverty-action.org/increasing-legal-access-migrant-victims-fraud-evidence-nepal))
- ❌ **"Muddah: Play listing not found."** It is on Play: [com.chen.muddah](https://play.google.com/store/apps/details?id=com.chen.muddah), developer Freetokyo Labs, badge "0+", SAR 40.99. Languages (EN/AR/HI/UR/JA) ✅.
- ⚠️ **"Muddah kills the gap" (G = 2 for the vault).** A competitor with a 0+ badge does not close a gap under the long-list rule. It is also only 3.5 weeks old on Android (released 25 Oct 2026), so its 0+ badge says little yet. Any effect belongs under Reach, not Gap.
- ✅ **"No app ledgers broker payments" (within search limits).** Play Nepal search for "migrant worker recruitment fee payment record" returned HR tools, OWWA and Nagarik, nothing like it. Shramsansar is on Play as `np.gov.shramsansar` (4.0★), which resolves a dossier gap.

### Final score: 25.5 (unchanged)

P5, G4, R3, W2, B3, F4 → 7.5 + 6 + 3 + 2 + 3 + 4 = **25.5**. Nothing moved in total: the vault's competition is real but tiny, and the reachable-audience evidence is better than Round 2 had.

### Card (116 words)

**Migrant Pocket File (Tier A; Nepal, Bangladesh, Philippines → Gulf).** Recruiters take cash and leave no trail. In Nepal 8% of migrant households were defrauded and only 23% of those filed, largely because cases need documentation (IPA). Nepal and Bangladesh opened online complaint portals in July 2026 that ask for uploaded evidence. No app found logs payments and promises; government apps are login-first and online-only. Solution: an offline "foreign-job file": payments, promises, receipt photos, WhatsApp screenshots, Hijri-aware document expiry, one PDF bundle for the portal, copy-to-family backup. Free core; Gulf-side Pro. Key risk: distribution. Fix: one migrant-media or NGO partner before building. Weekend test: send the mock PDF to six NGOs; pass at two substantive replies.

---

## 2. S09: Driver Meter (gig take-home + trip meter, India and Indonesia)

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **Play location review.** A location foreground service needs a Play Console declaration, a video, and "All foreground service types are subject to review" (✅). No Play example names a driver's own meter. | The closest listed use case is "User-initiated location sharing… vehicle activity tracking". Start only from a visible button, the widget or the notification; stop at shift end; never request background location. Submit the declaration on an internal-test build in week 1, before writing the ledger. |
| 2 | **OEM battery killers.** [dontkillmyapp.com](https://dontkillmyapp.com/) ranks Xiaomi #2 ("In default settings, background processing simply does not work right"), Oppo #8, Vivo #11, realme #12 and Tecno #15 among makers that "prefer battery life over proper functionality of your apps" (✅ fetched; the site is community-run and says nothing specific about location services). These are the phones drivers use. A meter that silently dies mid-shift destroys the "proof". | Detect gaps (time jump between fixes) and mark them on the record instead of hiding them. Show per-brand "keep alive" steps at first run. Keep an always-visible notification with live km so the driver notices a stall. |
| 3 | **The "platform km vs my km" premise is thin.** Direct evidence is ~24 of 150 India iOS reviews, and most describe **unpaid pickup distance**, not a mis-measured trip. Cheap-phone GPS adds a few percent of error, so a small difference is noise, not proof. | Reframe the headline number: **"driven 100 km, paid for 62"**. Dead km (pickup, return empty, waiting) is what platforms don't show and what decides net pay per km. Keep the dispute PDF, but for pickup-distance and long-wait cases. |
| 4 | **Per-trip tapping won't happen** while juggling two driver apps. | Meter the **shift**, not the trip: one Start, one Stop. Paid km and payout come from one end-of-day screenshot (OCR) or one typed line. |
| 5 | **RAM and heat.** Two driver apps plus maps on a 3–4GB phone. | No map view, 5–10 s fixes, no background work beyond the one service. The platform app already keeps GPS on, so the extra battery cost should be small (inference; measure it). |
| 6 | **Own-km trackers exist.** Play India search shows TripLog, Driversnote, Canopas "Mileage Tracker" and others. "Margin: Gig Driver Profit" is visible in the India store, but it reads US platforms' offer screens and has 50+ installs. | The gap is not the GPS. It is local language, the paid-vs-driven comparison, platform fee presets and the PDF. Score the gap on that (3, not 4). |
| 7 | **India's fee model moved** from commission to driver passes: Rapido (autos, early 2024), Uber (autos, Feb 2025), Ola (pan-India, June 2025, about ₹67 a day) per search snippets of [YourStory](https://yourstory.com/2025/06/ola-rolls-0-commission-rides-pan-india-rapido-uber) and [Inc42](https://inc42.com/buzz/exclusive-uber-follows-rapido-rolls-out-zero-commission-model-for-auto-drivers) (snippets only, 2025; the YourStory page returned 403). So the dossier's India commission presets are partly out of date. | Add "did I earn back today's pass?" as a first-screen number. It needs no commission maths. |
| 8 | **Will they pay?** | Indonesia has the best payment reach of any market here (table above): e-wallets, carrier billing, cash at minimarkets. Use a **one-time unlock** there; QRIS, cash and virtual accounts can't pay subscriptions. India: UPI one-time. Anchors: Catat Duit Ojol Premium Rp 59.000 (4.8★ on Play Indonesia). |
| 9 | **Distribution.** No search demand for a tracker in Indonesia. | Driver unions, Telegram/WhatsApp/Facebook driver groups and driver vloggers. The shareable "paid 62 of 100 km" card is the growth loop. A proof-of-income PDF gives a second reason to install. |
| 10 | **Platform retaliation and trademarks.** | The app never touches a platform app. No platform names or logos in title or icon; "independent, not affiliated". |

### Verdict: KEEP-WITH-FIXES

No hard blocker: Android allows the service and Play lists a matching use case. The open risk is the Play review outcome, which one internal-test submission settles.

### Spot-checks

- ✅ **Play foreground-service page.** Location use cases read "User-initiated location sharing: For example, Find My Friend feature, vehicle activity tracking" and "Navigation: For example, continuing driving navigation in maps, ride tracking for ride share". A video link is required for each type. ([13392821](https://support.google.com/googleplay/android-developer/answer/13392821))
- ✅ **Widget and notification starts.** The while-in-use exemption list includes "The service starts by interacting with app widgets" and "…with a notification". A Quick Settings tile is not on it. ([Android doc](https://developer.android.com/develop/background-work/services/fgs/restrictions-bg-start))
- ⚠️ **"Location use for drivers is not listed as approved."** The phrase "for users (not drivers)" sits in a list of features where foreground access is enough. It does not rule on driver apps either way. The two requirements the dossier quotes ("continuation of an in-app, user-initiated action", "terminated immediately") are ✅. ([9799150](https://support.google.com/googleplay/android-developer/answer/9799150))
- ✅ **India has no dedicated captain tracker.** My Play India search ("rapido captain earnings tracker km meter") returned platform apps and regional ride-hailing driver apps only.
- ✅ **Auto Rickshaw Fare Calculator**: 727K installs, 4.39★. Added context: ~20K monthly users and under $10K a month (AppGoblin estimates), so a solo GPS-meter app in India can reach scale but earns little.

### Final score: 24.5

P4, G3, R4, W2, B4, F4 → 6 + 4.5 + 4 + 2 + 4 + 4 = **24.5**. I drop the dossier's 26.0 pivot score because the India/Indonesia gap is local language and the comparison, not the meter.

### Card (119 words)

**Driver Meter (Tier A; India, Indonesia; later Brazil, Mexico).** Drivers can't see what a day really pays. Indonesian drivers report 50%+ effective cuts against a 20% cap; 24 of 150 recent Uber Driver India iOS reviews complain about distance paid versus driven. Existing tools read the offer screen (ban and legal risk) or are manual ledgers; India has none. Solution: one tap starts a shift meter; the app shows "driven 100 km, paid for 62", net per km and per hour, and a monthly proof-of-income PDF. Offline, no account, one-time unlock. Key risk: Play's location review and phone makers killing the meter. Fix: declare early; show gaps honestly. Weekend test: interview five drivers; post a demo in driver groups.

---

## 3. S03: Data Detective ("why did my data finish?")

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **Saturated, and the leaders are free without ads.** Play Nigeria search returns My Data Manager (10M+ badge, 4.2★, 307K reviews), FlavrApps (4.8★, already has prepaid cycles), Data Monitor (open source, 100K+, last updated Jan 2024) and a dozen clones. | Three angles survive. **Privacy:** My Data Manager's own listing says it is "built by Sensor Tower" and "With your consent, we collect information about your app and web activity to create market research" (✅, fetched). **Language:** My Data Manager's listing names no African language; the others were not checked (unverified). **Explanation:** the listings I read describe usage numbers and alerts, not causes. |
| 2 | **Nobody pays.** Nigeria is card and Verve only; Ethiopia has no paid apps at all; comparable apps earn under $10K a month at ~3M installs. | Accept that direct revenue is about nil (and row 3 cuts ad income further). The value is FeedBlock installs. Run it as **FeedBlock's acquisition funnel**: "TikTok used 61% of your bundle. Block the feed, keep the app." Feed blocking saves data, which is a stronger reason to install FeedBlock in Africa than focus is. Either a "Data" tab inside FeedBlock or a small separate app that hands off to it. **Dependency:** this only works where FeedBlock itself works, and overlay may be disabled on Go-class phones (row 7). |
| 3 | **Ads eat data** (the regulator lists in-app ads as a cause). | Request ads only on unmetered networks (the app decides when to load; `isActiveNetworkMetered`). Show "this app used 0 MB of your bundle" on the dashboard. |
| 4 | **The numbers won't match the operator's.** No per-SIM split; hour-sized buckets; zero-rated and social bundles are counted differently by the operator. | Say "your phone's count" everywhere. Model a bundle as size + validity + optional app filter (social bundle) + optional hours (night bundle); that is doable from per-app, per-period queries. Never claim overcharging. |
| 5 | **The "System & hidden" hook may not exist.** The doc grants system and tethering usage to device-owner and carrier-privileged callers, not clearly to Usage-access apps. | Don't put it in the pitch until a 4-hour device test shows a residual. |
| 6 | **Tecno's built-in "Smart Data Guardian"** may arrive on half of Nigerian phones (snippet only). | Out of our control. It favours the FeedBlock-funnel framing, where the data view is a feature rather than the product. |
| 7 | **Go-class phones.** Overlay is often off on Android Go (official). Whether Usage access is available on every Go build is untested. | This idea needs no overlay. Test Usage access on one Go phone in the weekend spike; the answer also matters for FeedBlock in Africa. |

### Verdict: KEEP-WITH-FIXES (as a FeedBlock funnel or tab, not a standalone earner)

The DROP test ("an excellent free app leaves no gap") fails on evidence: the largest free incumbent funds itself by collecting app and web activity, and no listing I read explains causes. African-language coverage of the rivals is unverified.

### Spot-checks

- ✅ **Nigeria autocomplete.** Returned "…so fast on mtn", "…on glo", "…on airtel" among 10 pain suggestions. One of the ten is about iPhone. ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=why%20is%20my%20data%20finishing&hl=en&gl=ng))
- ✅ **My Data Manager: 17.4M installs, free, no ads, no IAP** (AppGoblin; Play badge 10M+). Rating differs by source: 4.48 on AppGoblin, 4.2 on Play Nigeria. The dossier's privacy point was labelled inference; it is now verified from the [Play listing](https://play.google.com/store/apps/details?id=com.mobidia.android.mdm).
- ⚠️ **"System & hidden" residual row.** The [doc](https://developer.android.com/reference/android/app/usage/NetworkStatsManager) puts "tethering usage, usage by removed users and apps, and usage by the system" right after the sentence about device-owner and carrier-privileged apps. The dossier flagged it as ambiguous; I'd treat it as probably unavailable until tested.
- ✅ **Payment methods.** Nigeria: cards + Verve. Kenya: cards + Airtel Money, no M-Pesa on the page.

### Final score: 24.0 (unchanged)

P4, G2, R5, W1, B4, F5 → 6 + 3 + 5 + 1 + 4 + 5 = **24.0**. The verified privacy angle and the downgraded "hidden traffic" hook cancel out. As a FeedBlock tab the build cost falls to about a week.

### Card (117 words)

**Data Detective (Tier A; Nigeria, Kenya, India; prepaid users).** Bundles vanish and nobody says why. "Why is my data finishing so fast on MTN / Glo / Airtel" autocompletes in Nigeria, and the regulator published seven causes after rising complaints. Monitors exist, but the biggest one collects app and web activity for market research, and none seen explains causes (local-language rivals unverified). Solution: Usage access only; enter your bundle and expiry; see which apps ate it, with one-tap fixes. No VPN, no account. Key risk: no one pays, and free rivals. Fix: ship it as FeedBlock's "save data by blocking feeds" funnel. Weekend test: a 4-hour accuracy spike on a Tecno, plus a $20 Nigeria search-ad test.

---

## 4. S05: Document glovebox (renewals + backup copies)

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **The copy has no legal standing.** The SOP names only DigiLocker and mParivahan (✅). | Already handled by the dossier's pivot: sell renewals, not roadside proof. |
| 2 | **The product gap is nearly closed.** Play India search tonight found three offline, no-login expiry apps (wording from each listing): **Vehicle Doc Reminder: PUC, RC** (`com.docureminder`; "Works fully offline, no login needed"; encrypted, PIN lock; aimed at truck and taxi owners; IAP from ₹499; released 27 Oct 2026; 83 installs). **Expiry Guard** (`com.ackbiz.expiryguard`; "No account, no sign-up, no cloud storage"; camera auto-fill, ZIP backup; 4.9★ from 9 reviews; released Jun 2026; 337 installs). **Document & Vehicle Expiry** (`com.ilyas.ilyasapps.documentexpiry`; "no account, no sign-up, no cloud sync"; country presets; has ads; released Apr 2026; 139 installs). Add Muddah and Muddaty for the Gulf (both weeks old). | The unsolved problem is **reach**, not features. The two apps old enough to judge (5 and 7 months) sit at 337 and 139 installs, in line with Round 2's older ones (29, 271, 976). Give the feature a channel instead of a sixth listing (rows 3–4). |
| 3 | **Search results are owned by vehicle-number lookup apps** (CarInfo 89.2M, VahanGo, Vehicleinfo by CARS24, MyMotor, GaadiInfo) that already offer free PUC and insurance reminders. | Don't compete on Play search. Put the feature where a distribution channel already exists. |
| 4 | **Who has the most papers and gets stopped most?** Commercial drivers: permit, fitness, road tax, insurance, PUC, badge. | **Merge into S09** as a "My papers" tab in Driver Meter, sharing the driver-group channel. The same module becomes the vault in T1. |
| 5 | **Reminders die on aggressive phones.** | Add "put it in my calendar" (calendar insert intent, no permission): the calendar app delivers the alert and survives a phone change. Also show overdue items on every app open and in the widget. |
| 6 | **Low-end phones.** ML Kit's scanner needs 1.7GB RAM (✅). | Plain camera capture fallback. |
| 7 | **Lost backup password = lost documents**, and support load. | Say so at export; offer an unencrypted "share copies to myself" option. |
| 8 | **Government look-alike risk on Play.** | Neutral name and icon, no emblem, no "RTO/Parivahan" in the title, non-affiliation line. |

### Verdict: PIVOT-TO a shared "papers and renewals" module

Build it once as a module, ship it inside Driver Meter (S09) and the Migrant Pocket File (T1), and put up a standalone listing only if the weekend ad test passes. Not a DROP: nothing blocks it and each piece is cheap. As a standalone bet it is the weakest of the four: every offline document-expiry app with a few months on Play that either round found is under 1,000 installs (29, 139, 271, 337, 976).

### Spot-checks

- ✅ **MoRTH SOP wording.** "The citizens can produce the documents or other information either through the Digilocker app or the mParivahan app" (cl. 4.1(i)); "deemed to be legally recognised at par with the original documents"; "Internet connectivity is not required for scanning the QR code"; no mention of photocopies, screenshots or third-party apps for citizens. ([taxguru reproduction](https://taxguru.in/?p=694889); the primary PDF is still unchecked.)
- ✅ **CarInfo.** 89.2M installs, 6.9M monthly users, 100% ads, $200K+ a month (AppGoblin estimates); listing says "Check Pollution Expiry date & set Reminders"; no document storage, offline mode or DigiLocker mentioned.
- ⚠️ **"The offline + family + India-vehicle + Hijri combination is open" and "Muddah on Android not verified".** Muddah is on Play. Three India-facing offline expiry apps exist (row 2). The full four-way combination is still not in one app, but each two- or three-way mix now is.
- ✅ **ML Kit document scanner: API 21+, 1.7GB RAM.** Added detail: below that it returns UNSUPPORTED, so a fallback is required.

### Final score: 23.5 (was 24.5)

P4, G3, R3, W2, B5, F3 → 6 + 4.5 + 3 + 2 + 5 + 3 = **23.5**. Reach 4 → 3 on measured pull (five comparable apps, all under 1,000 installs after months). Gap stays 3: the new rivals are tiny, which under the long-list rule doesn't lower it.

### Card (115 words)

**Papers & Renewals (Tier A module; India drivers and families, Gulf migrants).** A lapsed PUC, insurance or iqama means a fine, and official apps fail at the wrong moment: mParivahan sits at 2.2★ on iOS, mostly over login. But third-party copies have no legal standing, CarInfo (89M installs) gives free reminders, and offline expiry apps on Play stay under 1,000 installs. So don't ship another. Solution: one offline module (expiry dates, encrypted backup copies, Hijri dates, calendar-backed reminders, "open DigiLocker" button) inside Driver Meter and the Migrant Pocket File. Key risk: no pull by itself. Fix: ride those apps' channels. Weekend test: a ₹2,000 search-ad test on "does DigiLocker work offline" before any standalone listing.

---

## 5. Cross-idea notes

**Merges**
- **S05 + S09:** "My papers" tab in Driver Meter. Commercial drivers have the most renewals and the most police stops, and the driver-group channel is shared.
- **S05 + T1:** T1's Gulf vault and S05's Gulf module are the same code. Ship them as **one** module in one listing. Two near-identical listings also invite Play's repetitive-content rule.
- **S03 + FeedBlock:** a "Data" tab or a hand-off app. "Block the feed to save your bundle" is a new FeedBlock pitch for Africa and for prepaid India.

**Sequencing**
1. S03 accuracy spike (4 hours). It also answers whether Usage access works on a Go-class Tecno, which FeedBlock needs to know before any Africa push.
2. S09 internal-test build with only the location service, to get Play's review answer in week 1.
3. Papers module, built once.
4. T1 only after one distribution partner replies.

**Shared code with FeedBlock**
- S03: highest. Usage-access onboarding, billing, ads, localisation; nothing new but the stats queries.
- S09: foreground-service experience, billing, ads, localisation. New: location service, OCR, PDF.
- T1 and S05: billing and localisation only. New: encryption, lock, reminders, PDF, backup. T1's edge is the language pipeline (Nepali, Bangla, Tagalog), which the Gulf vault rivals lack.

**A pattern worth carrying to the final report.** Five offline document-expiry apps (three India-facing, two Gulf) were first released between April and October 2026, and none has passed 400 installs. Small, well-specified utility apps now appear quickly, so "no such app on Play" is a weaker gap signal than it was, and a named distribution channel matters more than a feature list.

**Not verified tonight (carry as open)**
- Whether Play Billing adds the INTERNET permission to the merged manifest (community reports say yes from v6; check your own build). This affects every "no internet permission" claim in the shortlist, not only T1.
- Whether Usage access is offered on all Android Go builds.
- How often phone makers actually kill a location foreground service mid-shift (dontkillmyapp covers background work in general; needs a device test on a Redmi and a Tecno).
- Payment methods in Nepal and Bangladesh (paid apps are available; methods beyond cards unconfirmed).
- Current (2026) driver pass prices in India; tonight's evidence is 2025 snippets.
- Listing price ranges are the first price shown on each Play page; later ranges on a page can belong to other apps.
