# SE Asia, Middle East, South Asia (ex-India): unmet needs solvable on-device / Firebase-only

Scope: Indonesia, Philippines, Vietnam, Thailand, Malaysia; Saudi, UAE, Egypt, Turkey; Pakistan, Bangladesh, Sri Lanka, Nepal. Researcher: round 1, saved 04:5x IST 2026-11-18.

**Honest coverage note.** The shared WebSearch budget ran out after ~20 searches. Reddit (reddit.com, old.reddit.com) is blocked to our tools, so NO direct r/indonesia, r/Philippines, r/pakistan etc. thread evidence was collected. Google Play pages returned only the page title (JS-truncated), so NO verified Play install counts or ratings. X/Twitter, YouTube, Quora were not reachable. Evidence below is mostly news, regulator data, one Trustpilot page, one App Store page, DataReportal and Android docs. Thin-evidence items are labelled. Not covered at all: Thailand, Vietnam, Turkey, Egypt, UAE, Sri Lanka (search ran out before I got to them).

---

## 1. Pain points found

### P1. Illegal online-loan (pinjol) harassment via the borrower's contacts (Indonesia; same pattern reported in India)
- Who: Indonesian low-income borrowers (laborers, laid-off workers, housewives, students) AND their "emergency contacts" (kondar), who get threatened though not liable.
- Evidence:
  - OJK/Satgas PASTI stopped 2,263 illegal lending entities in 2025 and received 21,249 complaints that year — [Bisnis, Jan 2026](https://finansial.bisnis.com/read/20260112/563/1943665/ojk-hentikan-2263-pinjaman-online-pinjol-ilegal-pada-2025) (figures via search-result summary; page itself returned 403 to my fetch).
  - 7,096 complaints in H1 2025 alone — [InvestorTrust](https://investortrust.id/financial/74576/ojk-waspadai-pinjol-ilegal-lintas-negara-7096-aduan-masuk-selama-semester-i-2025) (search snippet only).
  - OJK asked Komdigi to block 2,422 debt-collector numbers (snippet) and 1,692 numbers in Jan 2025 — [Bisnis](https://finansial.bisnis.com/read/20250109/563/1830320/teror-debt-collector-pinjol-ilegal-ojk-ajukan-blokir-1692-nomor-kontak).
  - Illegal lenders ask for contacts/social media access at sign-up, threaten or expose personal data to pressure contacts; protection advice is "block numbers, report to OJK 157" — [MetroTV](https://www.metrotvnews.com/play/b7WCgJrz-waspada-kontak-darurat-jadi-sasaran-teror-pinjol-ilegal-begini-cara-melindunginya) (fetched, read).
  - Debt collectors push victims to pay via dangerous APK files — [InfobankNews](https://infobanknews.com/terjebak-pinjol-llegal-debt-collector-teror-bayar-tagihan-pakai-apk-berbahaya/) (snippet title only).
  - Victims hit: laborers, homemakers, students; money largely from abroad — [InvestorTrust](https://investortrust.id/financial/5497/dana-banyak-dari-luar-negeri-pinjol-ilegal-jerat-buruh-ibu-rumah-tangga-dan-pelajar) (snippet).
- Intensity: high (legal/regulatory scale, thousands of complaints/yr); frequency: ongoing. Raw victim quotes from Reddit/X: NOT collected.

### P2. Migrant workers cannot prove what was paid/promised (Nepal, Bangladesh, Philippines → Gulf, Malaysia, HK)
- Who: aspiring/current migrant workers, esp. those using individual brokers.
- Evidence:
  - Nepal DoFE director: more victims are cheated by individual brokers than licensed firms; cash payments, little paperwork, fake identities, temporary phone numbers; many victims lack evidence so cannot file — [Republica via CESLAM, 4 May 2026](https://ceslam.org/?p=31378) (fetched). Complaint registration "largely manual".
  - Contract substitution on arrival and agent rent-seeking; quotas sold up to RM10,000/worker; Bangladeshi workers paid 450,000-500,000 taka; workers charged RM100 for "free" lodging; wages cut for "demerits" — [Nepali Times, Nov 2023](https://nepalitimes.com/the-malaysia-nepal-migrant-scam-nexus) (fetched; older than 2024).
  - Nepali workers legally in Gulf/Malaysia lose "crores" to online easy-income scams; Foreign Employment Board has no fraud curriculum — [Kantipur, Oct 2025](https://ekantipur.com/news/2025/10/29/en/nepali-workers-being-held-hostage-and-subjected-to-online-fraud-15-04.html) (snippet via search; fetch 403).
  - Migrants typically pay at least NPR 100,000 to go abroad — same Kantipur search snippet.
- Intensity: very high per person (a year of wages), low frequency per person (once per job cycle).

### P3. Document safety and document-run-around for Gulf/HK migrants
- Who: OFWs (Philippines), also Nepalis/Bangladeshis/Pakistanis in Gulf.
- Evidence:
  - Saudi contract verification for OFWs needs a booked MWO appointment, originals + photocopies, passport (6 months validity), iqama, exit/re-entry visa, ticket, Chamber of Commerce stamp, cash fees up to SAR 134; "Without a verified contract, DMW will not release your OEC"; online rollout expected from 10 May 2026 — [Wego guide, May 2026](https://blog.wego.com/saudi-arabia-contract-verification/) (commercial blog; verify against DMW).
  - DMW (Aug 2025) reminded agencies/employers not to hold OFW passports, incl. as loan collateral; Hong Kong OFWs pawn passports to loan sharks — [Sunwebhk, 15 Aug 2025](https://www.sunwebhk.com/2025/08/dmw-reminds-agencies-and-employers-not.html) (fetched).
  - Three new HK domestic workers handed HKID numbers to a stranger offering loans; 14 FDWs arrested after lending IDs, $200-$500 paid per ID, "millions of dollars" laundered via accounts in helpers' names — [Sunwebhk, 18 Aug 2025](https://www.sunwebhk.com/2025/08/ofws-share-fears-after-sharing-hkid.html) (fetched).
  - Iqama late-renewal fines: SAR 500 first offence, SAR 1,000 second, third = fine + possible deportation; iqama dates follow the Hijri calendar, so Gregorian planning goes wrong — [Wego iqama fines](https://blog.wego.com/iqama-fine/), [Gulf News](https://gulfnews.com/world/gulf/saudi/saudi-arabia-up-to-sr1000-fine-for-delaying-id-renewal-these-are-the-conditions-for-renewal-1.103900733) (search snippets; secondary).
  - Not confirmed: that Absher sends automatic expiry alerts (I found no official source); existing tool is a web page [hijri-calendars.com Iqama reminder](https://hijri-calendars.com/iqama-renewal-reminder.php?lang=en) — enter date, shows Hijri+Gregorian and fine estimates; page does not say whether it stores data or sends reminders (fetched).
- Intensity: medium-high; document-expiry fines are concrete and recurring (every 1-2 yrs per document).

### P4. Prayer/Ramadan apps: ads in front of core function, subscription friction, location-data trust problem
- Who: Muslim users across Indonesia, Malaysia, Pakistan, Bangladesh, Turkey, Arab world.
- Evidence:
  - 2020 Motherboard report that Muslim Pro location data reached X-Mode and defence contractors; Muslim Pro denied selling personal data to the military, confirmed sharing anonymised data with X-Mode, then cut all data partners — [Al Jazeera, Nov 2020](https://www.aljazeera.com/amp/news/2020/11/17/report-us-military-buying-location-data-on-popular-muslim-apps), [Middle East Eye](https://acquiaprod.middleeasteye.net/node/191716) (search summary; older than 2024, context only).
  - Trustpilot (pl domain page, fetched): 1.7/5 from only 26 reviews (84% one-star), unclaimed profile; complaints: ads "whenever you want to check the prayer time" (Aug 2026), prayers notifications sometimes missing (Aug 2026), Pro users still seeing ads (2024), cancellation/refund hard (Dec 2025), no support — [Trustpilot](https://pl.trustpilot.com/review/www.muslimpro.com). CONFLICT: a different search summary quotes "2.2/5 across thousands of reviews"; I could not reproduce that. Small, self-selected sample either way.
  - iOS App Store listing (fetched 18 Nov 2026): 4.7/5 from 237k ratings; premium $12.99/mo or $34.99/yr (UK prices up to GBP 49.99/yr listed); declared data used to track across apps incl. location and identifiers; version 17.11.1 — [App Store](https://apps.apple.com/gb/app/id388389451). Shows the incumbent is still highly rated overall; the pain is concentrated in free-tier users and ad content.
  - A Dhaka Tribune (2026) listicle of "5 ad-free prayer and Qibla tools" exists, i.e. demand for ad-free alternatives is mainstream — [Dhaka Tribune](https://www.dhakatribune.com/amp/feature/tech/420193/muslim-pro-alternatives-5-ad-free-prayer-and) (title/snippet only; fetch 403). Competitors named in search results (vendor/blog claims, not verified): Pillars, Athan, Al-Adhan, 1Pro Muslim, FivePrayer.
- Intensity: medium; the category is crowded and Muslim Pro is liked by many. Gap = reliable notifications, no ads on core screens, no tracking, local calc methods/language.

### P5. Ojol (motorbike ride-hail) drivers cannot see or prove their real net per trip (Indonesia; platform-pay pattern likely in PH/VN/TH/PK/BD but unverified here)
- Who: Gojek/Grab/Maxim/inDrive motorcycle drivers and food-delivery riders.
- Evidence:
  - Drivers protested 20 May 2025 that program cuts (aceng, slot, Grab Hemat) reach ~50%; a customer paid Rp 20,000, driver got Rp 5,000; passenger paid Rp 15,000, driver ~Rp 7,000 (53.3% cut); platforms say commission stays within the 20% regulator cap; drivers and Grab compute the percentage on different bases — [Katadata, 23 May 2025](https://katadata.co.id/amp/digital/startup/683049ecc760c/penjelasan-driver-ojol-soal-potongan-aplikator-tembus-50-karena-aceng-dan-slot/) (fetched).
  - Drivers complain app fees hit 30% and passengers are sparse — [Bisnis, Jan 2025](https://teknologi.bisnis.com/read/20250106/266/1829243/driver-gojek-grab-curhat-biaya-aplikasi-tembus-30-penumpang-sepi) (snippet).
  - Drivers complain about pickup distance and double-order features; ask platforms for driver-friendlier features — [Bisnis Apr 2026](https://teknologi.bisnis.com/read/20260409/84/1965300/mitra-ojol-minta-gojek-grab-cs-bikin-fitur-yang-lebih-ramah-bagi-driver), [Bisnis Jul 2025](https://teknologi.bisnis.com/read/20250709/266/1891893/picu-konflik-pengguna-dan-driver-garda-minta-double-order-shopeefood-grab-cs-dihapus) (snippets).
  - Fake orders (order fiktif) are a recurring risk; 2018 survey of 516 drivers: 42% said fake orders most common on Gojek — [CNN Indonesia 2018](https://www.cnnindonesia.com/teknologi/20180609102142-185-304782/gojek-klaim-tangkal-90-persen-order-fiktif) (old; 2025 cases exist: [Jakarta Post, Jul 2025](https://www.thejakartapost.com/indonesia/2025/07/29/two-media-companies-in-riau-islands-fall-victim-to-fictitious-ojol-orders), headline only).
  - Competition check: a search for an Indonesian-language ojol income+fuel logging app found none clearly dedicated to it; general finance apps (Money Lover etc.), RideEarn, Move+ (Brazil/Pix-oriented) and Hanro (iOS) appear — Play ratings/installs NOT verified.
- Intensity: high (income dispute is the top driver grievance of 2025), but evidence is news-level; no driver-forum quotes collected.

### P6. Load-shedding and backup-power planning (Pakistan, Bangladesh)
- Evidence:
  - Pakistan April 2026: net-metered solar prevents daytime cuts but night cuts reach 6-7 hours as demand nears 20,000 MW — [Profit/Pakistan Today, 17 Apr 2026](https://profit.pakistantoday.com.pk/2026/04/17/solar-net-metering-averts-daytime-outages-as-8000mw-capacity-offsets-power-shortfall) (search summary; sources conflict on whether 8,000 MW is installed vs injected capacity).
  - Evening loadshedding disrupts internet; Ufone flagged service disruption — [ProPakistani, Apr 2026](https://propakistani.pk/2026/04/17/internet-disruptions-worsen-in-pakistan-as-evening-loadshedding-returns/amp/) (fetch 403; snippet), [Profit](https://profit.pakistantoday.com.pk/2026/04/16/ufone-flags-service-disruptions-as-power-cuts-intensify/).
  - Bangladesh: gas crisis raised load-shedding mostly outside Dhaka; peak shedding over 3,000 MW daily for ~a week (Prothom Alo, undated in snippet). A resident could not study for a recruitment exam because of cuts — [Daily Star, June 2023](https://www.thedailystar.net/news/bangladesh/news/frequent-power-cuts-pile-misery-city-residents-3335491) (fetched; older).
  - The official Roshan Pakistan app was judged bare-bones and K-Electric-incompatible in 2017 — [ProPakistani 2017](https://propakistani.pk/2017/12/15/wapda-launches-simple-app-electricity-consumers-review/) (old).
  - Bangladesh has a 16999 call centre and a Power Division complaint app — [Daily Star](https://images.thedailystar.net/node/3402201) (snippet).
  - No authoritative crowd-sourced outage tracker found (I did not find one; absence not proven).
- Intensity: high but cyclical; trend: solar adoption is reducing daytime pain, night pain remains. Evidence of "app" demand specifically is weak.

### P7. Remittance costs and records (Saudi→home, PH/PK/BD/NP)
- Evidence: Visa 2025 survey: 59% of Saudi senders use digital apps, 93% send at least once a year, 29% say high fees stop them sending, 33% say receiving-end costs are a problem; remittances from Saudi SAR 144bn in 2024 — [Gulf News, 11 Sep 2025](https://gulfnews.com/business/banking/more-saudi-residents-prefer-digital-apps-to-remit-money-home-visa-study-shows-1.500264657) (fetched). CONFLICT: a search summary said 38% cited fees; the fetched page says 29%; I use 29%.
- I found NO complaint evidence about missing record-keeping specifically (a "ledger" app need is an inference, not found).
- Intensity: medium; the fee pain is real but solved by choosing providers, not by a standalone app.

### P8. Exam culture (Indonesia UTBK; Bangladesh/Pakistan recruitment tests)
- Evidence: UTBK-SNBT 2025: 860,976 registrants for ~259,564-284,380 seats (sources differ), 829,790 sat, ~253,421 passed (29.43%) — [iNews](https://www.inews.id/news/nasional/utbk-snbt-2025-dimulai-hari-ini-860976-peserta-perebutkan-259564-kursi-ptn), [Detik](https://www.detik.com/edu/seleksi-masuk-pt/d-7934536/selamat-253-421-peserta-lolos-utbk-snbt-2025) (snippets). A Metro TV headline says 285,380 passed; likely an error.
- No evidence collected about study-distraction or offline-practice app pain. Lead only.

---

## 2. Candidate app ideas (scores 1-5: pain / reach / pay / build speed / fit-with-builder)

### I1. "Ojol Real Take-Home" (working title) — Tier A
- Solution: driver logs each trip in 2 taps (or a home-screen widget / Quick Settings tile): fare shown to customer vs what the app paid, fuel, km. App shows real commission % per program (reg/slot/hemat), net per hour, net after fuel + service cost, weekly target, evidence export (PDF/CSV) for collective bargaining or taxes. Optional share-sheet import of screenshot; on-device OCR (ML Kit text recognition) of the earnings screen to fill fields.
- Why existing apps fail: generic expense trackers (Money Lover etc.) do not model platform commission programs; global driver trackers (RideEarn, Move+, Hanro iOS) are not Indonesia-specific; no Indonesian ojol-specific tracker found in my searches (Play ratings not verified). Link: [Katadata on the 50% dispute](https://katadata.co.id/amp/digital/startup/683049ecc760c/penjelasan-driver-ojol-soal-potongan-aplikator-tembus-50-karena-aceng-dan-slot/).
- APIs: Room, ML Kit OCR, AppWidget/Glance, TileService, MediaStore share. Do NOT read other apps' screens with AccessibilityService (Play policy risk, and drivers' platforms may ban); manual/OCR-of-user-screenshot only. NotificationListener to read "income received" notifications is possible but needs policy-risk check.
- Regions: Indonesia first; extend to Philippines (Grab/Angkas), Vietnam (Grab/Be/Xanh SM bike), Thailand (Grab/LINE MAN), Pakistan (inDrive/Careem bike), Bangladesh (Pathao/Uber bike) — these extensions are UNVERIFIED here. Localisation pipeline helps a lot (Bahasa, Tagalog, Vietnamese, Thai, Urdu, Bangla).
- Scores: pain 4, reach 4 (millions of ojol; exact driver count not collected), pay 2 (low-income users; ads + small one-time unlock), build 4, fit 4.

### I2. "Pinjol Shield" — Tier A (bundled list) or A+Remote Config (Tier B-lite, free)
- Solution: (a) "Is this lender legal?" lookup — user types or shares a lender/app name, app matches against a bundled OJK-registered list (updated via Remote Config / app updates); (b) scan installed apps for sideloaded apps requesting READ_CONTACTS/READ_SMS/READ_CALL_LOG and flag them; (c) one-tap script messages in Bahasa to warn emergency contacts ("I list you as kondar...") and to tell collectors "I will report you to OJK 157"; (d) harassment evidence diary (log calls/screenshots with timestamps, export report for OJK/WhatsApp 157); (e) guided revoke-permissions + uninstall steps.
- Why existing apps fail: advice is scattered across news ([MetroTV](https://www.metrotvnews.com/play/b7WCgJrz-waspada-kontak-darurat-jadi-sasaran-teror-pinjol-ilegal-begini-cara-melindunginya)) and OJK sites; I did not find a dedicated Android helper (not exhaustively checked).
- APIs/policy risks: listing installed apps needs QUERY_ALL_PACKAGES, which Play restricts (security/antivirus-type exceptions exist; verify in current policy); alternative is the `<queries>` element for a known package list. Call-blocking requires CallScreeningService (default dialer-role) and is a heavier build. Contacts: Android 17 Contact Picker and the Play contacts-permission policy (effective 27 Jan 2027, per [Capawesome](https://capawesome.io/blog/capacitor-google-play-contacts-policy-2027/) — third-party report, verify on Google's page) mean our app must use the picker, which is fine here. Official docs: [Contact Picker](https://developer.android.com/about/versions/17/features/contact-picker).
- Regions: Indonesia; India has a similar loan-app problem (other researchers). Philippines/Bangladesh equivalent not verified.
- Scores: pain 5, reach 3, pay 2, build 3, fit 3.

### I3. "Broker Ledger": migrant-recruitment payment and promise recorder — Tier A
- Solution: workers log every payment to an agent/broker (amount, date, who, purpose), attach receipt/chat screenshots and voice-note summaries, record promised salary/job/contract terms at the time of promise, and later compare with the actual contract and payslips; one-tap export of a timestamped PDF bundle (Nepal DoFE complaint, Bangladesh BMET, PH DMW/POEA). Include a pre-departure checklist and red flags (e.g. unverified quota, fees above legal caps) as static content.
- Why existing apps fail: government complaint systems are largely manual and DoFE says victims often lack evidence ([CESLAM/Republica 2026](https://ceslam.org/?p=31378)); I found no migrant-focused evidence-ledger app (not exhaustively checked; government/NGO apps exist but unverified).
- APIs: Room + SQLCipher, CameraX/photo picker, PDF export (PdfDocument), Android Backup/Block Store, biometric lock. Optional Tier B: Firebase Storage backup (Spark 5 GB) — but zero-server local backup to user's Drive via Storage Access Framework is enough.
- Regions: Nepal, Bangladesh, Philippines, Sri Lanka, Pakistan; destinations Gulf/Malaysia/HK. Localisation edge: Nepali, Bangla, Tagalog, Sinhala, Urdu.
- Scores: pain 5, reach 4 (Nepal remittance ~26% of GDP per search summary; Philippines remittances $38.3bn), pay 2 (low income; maybe NGO/institution sponsorship), build 4, fit 3.

### I4. "Gulf Docs Vault + Expiry Alerts" — Tier A
- Solution: encrypted offline vault for passport, iqama/Emirates ID/residence, visa, OEC, contract, medical, bank details; Hijri-aware expiry reminders with escalation (90/30/7 days) and fine calculator (SAR 500/1,000); contract-verification checklist for Saudi OFWs; "ID share watermark" (stamp "For X only, date" on an ID photo and strip EXIF before sending to agents/lenders); offline OCR of document dates (ML Kit).
- Why existing fall short: web tools only (e.g. [hijri-calendars Iqama reminder](https://hijri-calendars.com/iqama-renewal-reminder.php?lang=en)); not confirmed that Absher auto-alerts; document-safety pain from [HKID lending case](https://www.sunwebhk.com/2025/08/ofws-share-fears-after-sharing-hkid.html) and [passport pawning](https://www.sunwebhk.com/2025/08/dmw-reminds-agencies-and-employers-not.html). Generic vault/watermark apps exist in large number (saturation risk, not checked).
- APIs: Room+SQLCipher, BiometricPrompt, AlarmManager exact alarms (USE_EXACT_ALARM only for alarm/calendar-type apps; verify policy) or WorkManager, java.time / ICU Islamic (Umm al-Qura) calendar, ML Kit OCR, FLAG_SECURE.
- Regions: Saudi, UAE, Qatar, Kuwait; migrant home countries for language. Edge: 78-language pipeline (Tagalog, Nepali, Bangla, Urdu, Hindi, Sinhala, Malayalam).
- Scores: pain 3, reach 4 (Gulf expat population large; figure not collected), pay 3 (Gulf wages allow SAR 10-20 one-off), build 4, fit 4.

### I5. "Clean Adhan": ad-free, tracker-free prayer + Ramadan companion with reliable alarms — Tier A
- Solution: no network permission at all (location only on-device, or manual city list), offline calculation (Kemenag Indonesia, Karachi, Umm al-Qura, Diyanet Turkey, Bangladesh Islamic Foundation methods), Hijri adjustment, widgets, lockscreen/Wear tiles, OEM battery-kill-proof alarm engine (exact alarms + foreground fallback + onboarding for Xiaomi/Oppo/Vivo/Samsung), Ramadan fasting tracker and Quran-reading goal tracker; monetise via one-time unlock or tiny premium, with optional non-personalised ads on non-core screens only.
- Why existing apps fail: Trustpilot complaints about ads before prayer times, missed notifications, hard cancellation ([Trustpilot](https://pl.trustpilot.com/review/www.muslimpro.com), small sample); incumbent declared tracking data on iOS ([App Store](https://apps.apple.com/gb/app/id388389451)); 2020 data controversy ([Al Jazeera](https://www.aljazeera.com/amp/news/2020/11/17/report-us-military-buying-location-data-on-popular-muslim-apps)). BUT category is crowded with ad-free alternatives (Pillars, Athan, Al-Adhan, etc.; not verified) and Muslim Pro holds 4.7/5 on iOS — differentiation must be notification reliability + localisation, not just "no ads".
- Regions: Indonesia, Malaysia, Pakistan, Bangladesh, Turkey, Saudi, Egypt. Strong localisation fit.
- Scores: pain 3, reach 5, pay 3 (Muslim Pro price anchors $35/yr; local WTP much lower; evidence not collected), build 3 (alarm reliability is hard), fit 4.

### I6. "Power Cut Companion" (PK/BD) — Tier A, or Tier B for crowd outage map
- Solution: user-entered outage log (one tap "light gone/back"), computes average hours and nightly pattern, UPS/battery runtime calculator (VA, battery Ah, load), reminder to charge devices/power banks before expected window, low-data mode. Tier B extension: crowd-sourced "light gone in my area" on Firestore with geohash cells (Spark: 50k reads/day, 20k writes/day could be exceeded by ~5-10k active users reporting; Blaze cost depends on volume, unestimated here).
- Evidence limits: strong news evidence of the problem, weak evidence of demand for an app; free web calculators exist ([MaxPower backup-time formula page](https://maxpower.com.pk/news/tag/backup-time-formula/), snippet).
- Scores: pain 3, reach 4, pay 1, build 5, fit 3. Likely a "small and cheap" idea, or a feature of I1-I5 rather than standalone.

### I7. "UTBK/Exam Focus Mode" (Indonesia; Bangladesh/Pakistan variants) — Tier A
- Solution: reuse FeedBlock engine: exam-countdown, strict app/feed blocking during study blocks, offline timed-test practice with user-imported question sets, Bahasa UI. Evidence of the distraction pain is NOT in my data; only the audience size (860,976 UTBK registrants 2025 — [iNews](https://www.inews.id/news/nasional/utbk-snbt-2025-dimulai-hari-ini-860976-peserta-perebutkan-259564-kursi-ptn)). Mostly a localisation/market extension of FeedBlock, not a new idea.
- Scores: pain 3, reach 4, pay 3, build 5, fit 5.

### I8. "Sideloaded-APK Guard" (Indonesia, wider SEA) — Tier A
- Solution: on-device checker for the "pay your debt via this APK" and fake-app lure pattern: user shares an APK/link, app flags unknown installers, shows requested permissions in plain Bahasa before install (reads APK with PackageManager.getPackageArchiveInfo), warns on READ_CONTACTS+READ_SMS+accessibility combos. Overlaps I2; can be one product.
- Evidence: [InfobankNews](https://infobanknews.com/terjebak-pinjol-llegal-debt-collector-teror-bayar-tagihan-pakai-apk-berbahaya/) (title/snippet only), plus the OJK "new modus" ([Katadata](https://katadata.co.id/amp/digital/fintech/686cb2bb9f166/ojk-soroti-modus-baru-pinjol-ilegal-tiba-tiba-transfer-dana-ke-rekening), snippet) of unsolicited transfers. Competes with Play Protect, antivirus apps; differentiation = plain-language local-language explanation.
- Scores: pain 3, reach 3, pay 2, build 4, fit 4.

### I9. "Family Remittance Ledger" (PH/NP/BD/PK recipients and senders) — Tier A / Tier B for family sync
- Solution: track what was sent, to whom, rate, fees, what it was for (school fees, loan, house), shared with family via exportable QR/CSV or Firebase-synced family group. Evidence of explicit need is weak (see P7); keep as a feature of I3/I4 rather than a standalone.
- Scores: pain 2, reach 4, pay 2, build 4, fit 3.

---

## 3. Surprising leads (for Round 2)
1. **Android 17 Contact Picker + Google Play contacts policy (effective 27 Jan 2027, pre-review from 27 Oct 2026, per Capawesome, unverified against Google)**: a second-order effect that may squeeze legitimate apps that scraped contacts, but illegal pinjol apps are mostly sideloaded APKs and ignore Play policy — so a consumer-protection app has a durable role. Verify at https://support.google.com/googleplay/android-developer/answer/16926792 (URL from Capawesome article, not opened).
2. **ID-lending / account-renting syndicates targeting new migrant domestic workers in Hong Kong (14 arrested, $200-$500 per ID)** — an "ID share watermark + redaction + purpose log" tool is tiny to build, and the pain also appears for KTP/ID selfie fraud in pinjol (not verified here). Chase on Indonesian KTP misuse stats.
3. **Nepal DoFE says victims lack evidence for broker fraud** — the evidence ledger (I3) is a direct response; check partnerships with NGOs (Pourakhi, MRC, Pravasi Nepali Coordination Committee: names from memory, unverified) for distribution.
4. **Saudi OFW contract verification moving online (rollout expected from 10 May 2026 per Wego)** — new document checklists/appointment tracking are being created now; check MWO Jeddah/Riyadh actual launch.
5. **Ojol "slot/aceng/Hemat" programs create opaque commission** — chase driver communities (Facebook groups, TikTok, Telegram, Garda Indonesia union) for what drivers already use (Excel, notebook) and whether any are paying for a tracker.
6. **Muslim Pro Trustpilot count mismatch (26 vs "thousands")**: pull real Play 1-3 star review counts for Muslim Pro, Athan, Pillars with a tool that can open Play pages.
7. **Pakistan night loadshedding + solar/net metering boom**: second-order need is battery/inverter sizing and bill/net-metering tracking — potential niche app (solar-owner net-metering unit tracker for Pakistan); no evidence collected yet.
8. **Not yet researched (assigned angles, zero data):** Turkey (inflation, prayer, earthquake apps), Egypt, UAE, Vietnam, Thailand, Philippines-specific (GCash scams, OFW language), Sri Lanka (fuel/power), Nepal (Bikram Sambat calendar/Nepal Patro), cheap-phone constraints, Tagalog/Urdu/Bangla language tools. Round 2 should cover these.

---

## 4. Stats collected

| Stat | Value | Source | Year |
|---|---|---|---|
| Illegal lending entities stopped by OJK/Satgas PASTI | 2,263 | [Bisnis](https://finansial.bisnis.com/read/20260112/563/1943665/ojk-hentikan-2263-pinjaman-online-pinjol-ilegal-pada-2025) (snippet) | 2025 |
| Illegal-lender complaints received | 21,249 (2025); 7,096 (H1 2025) | [Bisnis](https://finansial.bisnis.com/read/20260112/563/1943665/ojk-hentikan-2263-pinjaman-online-pinjol-ilegal-pada-2025), [InvestorTrust](https://investortrust.id/financial/74576/ojk-waspadai-pinjol-ilegal-lintas-negara-7096-aduan-masuk-selama-semester-i-2025) (snippets) | 2025 |
| Debt-collector numbers OJK asked to block | 1,692 (Jan 2025); 2,422 (later 2025, snippet) | [Bisnis](https://finansial.bisnis.com/read/20250109/563/1830320/teror-debt-collector-pinjol-ilegal-ojk-ajukan-blokir-1692-nomor-kontak) | 2025 |
| Indonesia population / internet users / mobile connections | 285m / 212m (74.6%) / 356m (125%) | [DataReportal](https://datareportal.com/reports/digital-2025-indonesia) | Jan 2025 |
| Philippines population / internet users / mobile connections | 116m / 97.5m (83.8%) / 142m (122%) | [DataReportal](https://datareportal.com/reports/digital-2025-philippines) | Jan 2025 |
| Vietnam population / internet users / mobile connections | 101m / 79.8m (78.8%) / 127m (126%) | [DataReportal](https://datareportal.com/reports/digital-2025-vietnam) | Jan 2025 |
| Pakistan population / internet users / mobile connections | 253m / 116m (45.7%) / 190m (75.2%) | [DataReportal](https://datareportal.com/reports/digital-2025-pakistan) | Jan 2025 |
| Bangladesh population / internet users / mobile connections | 175m / 77.7m (44.5%) / 185m (106%) | [DataReportal](https://datareportal.com/reports/digital-2025-bangladesh) | Jan 2025 |
| Nepal population / internet users / mobile connections | 29.6m / 16.5m (55.8%) / 39.0m (132%) | [DataReportal](https://datareportal.com/reports/digital-2025-nepal) | Jan 2025 |
| Android share per country | NOT FOUND (DataReportal pages fetched have no OS split); only a secondary source said Android ~three-quarters of smartphones globally | search-result summary | n/a |
| Remittances 2024 (World Bank figures relayed by media) | Philippines ~$40.3bn (central bank OFW cash remittance series $38.34bn); Pakistan ~$34.9bn; Bangladesh ~$27.1-27.6bn; Nepal ~$14.2bn | [Mappr summary](https://www.mappr.co/remittances-by-country/), [FintechNews PH](https://fintechnews.ph/65862/remittance/philippines-ofw-remittances-hit-record-usd-38-34-billion/) — secondary, numbers differ by source | 2024 |
| Saudi remittance outflow | SAR 144bn | [Gulf News/Visa](https://gulfnews.com/business/banking/more-saudi-residents-prefer-digital-apps-to-remit-money-home-visa-study-shows-1.500264657) | 2024 |
| Saudi remittance senders using apps / sending at least yearly | 59% / 93% | same | 2025 |
| Saudi senders saying high fees stop them sending / receiving-end costs a problem | 29% / 33% | same | 2025 |
| Iqama late-renewal fine | SAR 500, then SAR 1,000, third = fine + possible deportation | [Wego](https://blog.wego.com/iqama-fine/), [Gulf News](https://gulfnews.com/world/gulf/saudi/saudi-arabia-up-to-sr1000-fine-for-delaying-id-renewal-these-are-the-conditions-for-renewal-1.103900733) (secondary) | 2025-26 |
| Saudi OFW contract verification fees | SAR 40 verification + SAR 94 OWWA if needed (max SAR 134) | [Wego](https://blog.wego.com/saudi-arabia-contract-verification/) | 2026 |
| Nepal migrants' typical cost to go abroad | at least NPR 100,000 | [Kantipur](https://ekantipur.com/news/2025/10/29/en/nepali-workers-being-held-hostage-and-subjected-to-online-fraud-15-04.html) (snippet) | 2025 |
| Malaysia quota price / total worker cost | up to RM10,000 / ~RM23,000 (author's calculation from article) | [Nepali Times](https://nepalitimes.com/the-malaysia-nepal-migrant-scam-nexus) | 2023 |
| HK ID-lending syndicate | 14 FDWs arrested; $200-$500 per ID | [Sunwebhk](https://www.sunwebhk.com/2025/08/ofws-share-fears-after-sharing-hkid.html) | 2025 |
| Ojol commission cap and disputed real cut | Regulator cap 15% + 5% = 20% (KP 1001/2022); drivers claim up to 50-53% under aceng/slot | [Katadata](https://katadata.co.id/amp/digital/startup/683049ecc760c/penjelasan-driver-ojol-soal-potongan-aplikator-tembus-50-karena-aceng-dan-slot/) | 2025 |
| Grab Hemat daily fee | Rp 0 (0 orders) to Rp 20,000 (10+ orders) | same | 2025 |
| UTBK-SNBT 2025 | 860,976 registrants; 829,790 sat; 253,421 passed (29.43%) | [iNews](https://www.inews.id/news/nasional/utbk-snbt-2025-dimulai-hari-ini-860976-peserta-perebutkan-259564-kursi-ptn), [Detik](https://www.detik.com/edu/seleksi-masuk-pt/d-7934536/selamat-253-421-peserta-lolos-utbk-snbt-2025) (snippets) | 2025 |
| Muslim Pro iOS rating / ratings count | 4.7 / 237k | [App Store](https://apps.apple.com/gb/app/id388389451) | Nov 2026 |
| Muslim Pro premium price | $12.99/month or $34.99/year (US description) | same | Nov 2026 |
| Muslim Pro Trustpilot | 1.7/5, 26 reviews, 84% one-star (conflicts with another summary saying 2.2/5 "thousands") | [Trustpilot pl](https://pl.trustpilot.com/review/www.muslimpro.com) | 2026 |
| Pakistan load management | night cuts 6-7 h; solar net metering ~8,000 MW (conflicting definitions) | [Profit](https://profit.pakistantoday.com.pk/2026/04/17/solar-net-metering-averts-daytime-outages-as-8000mw-capacity-offsets-power-shortfall) (snippet) | Apr 2026 |
| Play contacts policy | READ_CONTACTS limited when targeting Android 17+, effective 27 Jan 2027 (pre-checks 27 Oct 2026) | [Capawesome](https://capawesome.io/blog/capacitor-google-play-contacts-policy-2027/) (third party, not verified on Google's page) | 2026 |
| Android 17 Contact Picker | API 37+, ACTION_PICK_CONTACTS, session URI gives temporary read to selected fields only | [Android Developers](https://developer.android.com/about/versions/17/features/contact-picker) | 2026 |

---

## 5. Sources searched and gaps

Reached and used: Indonesian news (Bisnis, Katadata, MetroTV, InvestorTrust), Philippine/HK migrant news (Sunwebhk, Wego), Nepal news (CESLAM/Republica, Nepali Times, Kantipur via snippet), Gulf News, DataReportal (ID, PH, VN, PK, BD, NP), Trustpilot (Muslim Pro), App Store (Muslim Pro), Android developer docs, Capawesome.

Unreachable or empty:
- Reddit (all domains blocked): no r/indonesia, r/Philippines, r/OFW, r/pakistan, r/bangladesh, r/srilanka, r/saudiarabia, r/dubai threads; therefore NO upvote/comment counts.
- Google Play listing pages returned only titles (JS-truncated) for Muslim Pro, Drivekeep, Athan; Play search autocomplete endpoint returned 404. No installs/ratings/last-updated for any Play competitor. AppBrain 403.
- Dhaka Tribune, Bisnis.com articles, ProPakistani, Kantipur, Wego-derived pages: several returned 403/429; those claims use search-snippet text and are labelled.
- Web search budget exhausted (shared, 200/session) mid-research: never searched X/Twitter, YouTube comments, Quora, DuckDuckGo; no queries on Thailand, Vietnam, Turkey, Egypt, UAE, Sri Lanka, Nepal calendar, language-learning tools (Tagalog/Urdu/Bangla), cheap-phone/low-RAM pain, GCash-style scams.
- Some search-result summaries disagreed with fetched pages (Trustpilot score, Saudi fee %), noted above; I preferred fetched primary pages.
- Unverified claims flagged: Android share per country; Absher auto-alerts; competitor ad-free prayer apps' ratings; QUERY_ALL_PACKAGES and USE_EXACT_ALARM policy fit; Firebase Spark thresholds for I6 (quoted from memory; verify against Firebase pricing page).
