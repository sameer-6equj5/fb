# Fix FeedBlock first, then build Parent Shield

**Research date:** 18 Nov 2026. **Scope:** Android apps a solo developer can ship with **no server** (Tier A: app only) or **Firebase only** (Tier B). India first, then the USA, Europe, Africa, Latin America and SE Asia / Middle East / South Asia.
**Stats, competitor tables, prices, Firebase cost maths and policy rules:** see the [evidence file](<Serverless Android app opportunities — evidence.md>). **Raw notes:** [research_notes](<../research_notes/Serverless Android app opportunities/>).

---

## The answer

**Day 1 is not a new app.** Play has required target API 36 for new apps and updates since 31 Aug 2026, and FeedBlock is on 35. Bump it and ship Study Lock inside FeedBlock (about 2.5 weeks). See [Do this first for FeedBlock](#do-this-first-for-feedblock).

**Recommended first new app: Parent Shield (#2 below, Tier A).**
1. It has the **highest pain in the whole list**. Scammers talk elderly parents into opening bank apps during a call, and Hyderabad alone saw 403 senior victims lose ₹102 crore in 19 months ([Telangana Today](https://telanganatoday.com/hyderabad-cybercrime-senior-citizens-lose-rs-102-crore-in-19-months)).
2. **It uses no Accessibility service**, so the portfolio stops hanging on one policy. Its free "only contacts ring" half brings its own installs.
3. It **reuses FeedBlock's Usage-access guard and the PIN gate** that Study Lock builds. Google is shipping a narrower version, so being early matters. **Gate:** it must run cleanly beside 15 bank/UPI apps (weekend test).

Claim Kit has the top score, but its long pole is content and a lawyer's review, not code. Start that content in the background. If the bank test fails, NagAlarm moves up to slot 2. (Build order: [RT6 §5](<../research_notes/Serverless Android app opportunities/round-3/RT6_europe_calls_portfolio.md>).)

### Top 10 (mass market)

Score = 1.5×Pain + 1.5×Gap + Reach + WTP + Build speed + Fit, out of 35. It is the latest score per idea (Round 4 → Round 3 red team → Round 2).

| # | Idea | Tier | Regions | Score | Build (solo) | Money model |
|---|---|---|---|---|---|---|
| 1 | [Claim Kit: after a parent dies](#1-claim-kit-after-a-parent-dies) | A | IN, NRI (US, Gulf, UK) | 25.75 | 3–4 wk, plus content check and lawyer review | Free checklist; ₹299–499 once |
| 2 | [Parent Shield + "only contacts ring"](#2-parent-shield--only-contacts-ring) | A | IN, LATAM (BR) | 25.5 | 4–5 wk | Free call screener; Family Pro ₹199–299 once |
| 3 | [Kid Budget](#3-kid-budget) | A | IN, US, EU, ME | 25.5 | 4–6 wk | ₹299 lifetime / $7–10 abroad; no ads |
| 4 | ["Paid?" counter screen](#4-paid-counter-screen) | A (+B staff relay) | IN → LATAM (BR, PE), AF (NG) | 25.0 | 4–5 wk (+2–3 wk relay) | ₹149–299 once; relay ₹49/mo |
| 5 | [NagAlarm (+ family mode)](#5-nagalarm--family-mode) | A (+B family) | Global: US, EU, IN | 24.75 | 3–4 wk (+2–3 wk family) | Free + Pro ₹149–199 / $3.99–4.99 once |
| 6 | [Driver Meter](#6-driver-meter) | A | IN, SEA (ID) | 24.5 | ~5 wk | Pro ₹149–199 / Rp 39–59K once |
| 7 | [StaffKhata](#7-staffkhata) | A (+B sync) | IN → ME/SA (PK, BD, Gulf) | 24.0 | 5 wk (+3 wk sync) | Free ≤5 staff; ₹699 lifetime; sync ₹99/mo |
| 8 | [Data Detective](#8-data-detective) | A | AF (NG, KE), IN | 24.0 | ~1 wk as a FeedBlock tab | Ads on Wi-Fi only; mainly a FeedBlock funnel |
| 9 | [Bet blocker without a VPN](#9-bet-blocker-without-a-vpn) | A | LATAM (BR), IN | 23.5 | 2 days as a FeedBlock block group; 4–5 wk standalone | R$19.90 / ₹149 once; no ads |
| 10 | [Trip split with UPI QR](#10-trip-split-with-upi-qr) | A (+B live groups) | IN → LATAM (BR, Pix) | 23.0 | ~3 wk (+2 wk groups) | ₹49–79 trip pass or ₹149–199 lifetime |

**Placement rules.**
- Modules are folded into their host app. The contacts-only screener and the loan-app tab go into Parent Shield; "papers and renewals" goes into Driver Meter; Parent Care Loop becomes NagAlarm's Tier B family mode.
- Study Lock (25.5) is a FeedBlock feature, not a listing.
- Ties: at 25.5, Parent Shield ranks above Kid Budget on pain (5 vs 4). At 24.0, StaffKhata ranks above Data Detective on WTP (3 vs 1). At 23.0, Split is #10 because Moi Note is a niche pick.
- Two niche picks score as high as the top 10: Migrant Pocket File (25.5) and the Loan-app shield (24.5). They sit below because they are small-audience, impact-first plays.
- Some long-list ideas show totals above #9–#10 (e.g. Doodh-Hisab 25.0, Grid Watch 24.5), but those are pre-research scores. Every idea that got a dossier fell 1–3 points once its competitors were searched, so they are not comparable.

**Tier B answer.** No top-10 app needs Firebase to launch; Firebase is the paid add-on.
- Cleanest pure Tier B design: NagAlarm's family mode (Spark to about 2,500–3,000 families).
- Best paid B add-on: StaffKhata sync (Spark to about 800 shops).
- "Paid?" staff relay: start on Blaze, because a Spark stop mid-day breaks staff screens.

**Best pick per region.**

| Region | Best picks |
|---|---|
| India | Parent Shield, Claim Kit, StaffKhata |
| USA | NagAlarm, Kid Budget (better payers there) |
| Europe | LetterLens (niche), NagAlarm, Kid Budget |
| Africa | Data Detective (as a FeedBlock funnel), Loan-app shield; "Paid?" for Nigeria later |
| Latin America | Bet blocker (BR), Parent Shield (BR); "Paid?" for BR/PE later |
| SE Asia / Middle East / South Asia | Driver Meter (ID), Migrant Pocket File (NP/BD/PH → Gulf), Loan-app shield (ID) |

**Honest gap:** no US- or Europe-specific idea made the top 10. Those markets matter as buyers of global apps (NagAlarm, Kid Budget), India earns about $0.03 of in-app spend per download against more than $0.20 in SE Asia and LatAm, and subscription apps on Google Play earn about $0.35 per install by day 60 in North America ([evidence §3](<Serverless Android app opportunities — evidence.md>)).

**Brand promise for every app:** "Works offline · No account · Pay once · Free export". "No internet permission" is not compatible with Play Billing as shipped: Billing adds INTERNET through its `transport-backend-cct` dependency (checked in the real library files). AdMob and ML Kit add it too. So "no internet permission" is only an optional variant, and it is untested.

### Small but sharp: niche picks

- **Migrant Pocket File (Tier A; Nepal, Bangladesh, Philippines → Gulf; score 25.5).** Nearly two-thirds of Nepali migrants pay recruitment costs, which average 3.3 months' earnings ([NSO/ILO, Jul 2026](https://www.ilo.org/resource/news/new-national-survey-reveals-high-recruitment-costs-continue-burden-nepali)). Only 23% of defrauded households file a complaint, because a case "requires legal knowledge and documentation" ([IPA](https://poverty-action.org/increasing-legal-access-migrant-victims-fraud-evidence-nepal)).
  - **What it is:** an offline "foreign-job file" of payments, promises, receipts and WhatsApp screenshots, with Hijri-aware document expiry. It produces one PDF plus a Nepali or Bangla statement that family at home file on the +977-only DoFE portal.
  - **Gap:** migrant apps reach 1M+ installs on Android, but none keeps a ledger.
  - **Money:** free at home; Gulf Pro about SAR 25.
  - **Gate:** sign one NGO or migrant-media partner first. Send a mock PDF to six NGOs; it passes at two real replies.
- **Loan-app shield (Tier A, free; Indonesia, Nigeria, Kenya, India; score 24.5).** Indonesia logged 21,249 illegal-lender complaints in 2025 ([Bisnis](https://finansial.bisnis.com/read/20260112/563/1943665/ojk-hentikan-2263-pinjaman-online-pinjol-ilegal-pada-2025), search snippet). Google removed 93 predatory loan apps (300M+ installs) after one study ([arXiv 2601.12634](https://arxiv.org/abs/2601.12634v1)).
  - **Demand:** people search "cek pinjol ojk" and "fccpc approved loan apps 2026", yet Play search returns only lenders.
  - **What it is:** check a lender against a bundled, dated official list ("not on list dated X", never "illegal"), plus an evidence log and complaint text.
  - **Shape:** ship it as a tab in Parent Shield plus a free static web checker. It earns no money; it builds trust.
- **Moi Note / Shagun book (Tier A; Tamil Nadu first; score 23.0).** Families record every cash gift at a function and return it years later.
  - **Gap:** the Tamil leader, Moitech (10K+ installs, 3.2★), needs an OTP login and drew an export complaint on 3 Nov 2026 ([Play](https://play.google.com/store/apps/details?id=com.moitecch.moimanager&hl=en_IN&gl=IN)).
  - **What it is:** a no-login offline moi book with fast desk entry, a "what did they give us?" lookup and place-sorted PDF/Excel. ₹149–199 per wedding.
  - **Sell through:** moi writers and wedding halls.
  - **Test:** call 5 operators in Madurai and Pudukkottai; pass if 2 would pay.
- **LetterLens (Tier A; Germany, then EU; score 22.5).** 4.37M Ukrainians hold EU temporary protection ([Eurostat](https://ec.europa.eu/eurostat/statistics-explained/index.php?title=Temporary_protection_for_persons_fleeing_Ukraine_-_monthly_statistics)), and Google suggests "jobcenter bescheid verstehen" and "widerspruchsfrist berechnen".
  - **What it is:** scan and translate on the phone, then show the deadline with the rule used (§41 VwVfG) and set a reminder. €4.99 once.
  - **Privacy claim:** "your letter never leaves the phone". Because ML Kit collects diagnostics, the app can't say "no data collected".
  - **Needs:** a German-reading reviewer and a counselling-office partner.
  - **Test:** deadline recall ≥80% on 20 real letters.
- **Revise: revision planner + mistake bank (Tier A; India; score 22.5).** Coaching blogs tell JEE/NEET aspirants to keep a mistake notebook.
  - **Gap:** a dozen apps exist, all under 2K installs. The one with traction, Reviser (10K+), charges to change revision frequency ([Play](https://play.google.com/store/apps/details?id=com.por7al.reviser&hl=en&gl=in)).
  - **What it is:** 1-3-7-21 revisions, a "due today" widget and a Hindi UI. FeedBlock's block screen offers "revise 5 now" instead of Reels.
  - **Money:** ads first; ₹49–99 to remove them. A Hindi "Listen" mode can live inside it later.

---

## One card per top-10 idea

### 1. Claim Kit: after a parent dies
**Tier A · IN + NRIs · 25.75**
- **Pain:** families chase 15–30 institutions with 10–15 death-certificate copies and don't know the new rules.
- **Evidence:** ₹1.84 lakh crore lies unclaimed ([Business Today, Oct 2025](https://www.businesstoday.in/personal-finance/banking/story/finance-minister-launches-rs-1-84-lakh-crore-unclaimed-assets-campaign-496827-2025-10-04)). RBI now makes banks settle death claims within 15 days ([RBI Directions 2025](https://www.rbi.org.in/Scripts/NotificationUser.aspx?Id=12901&Mode=0)). Google suggests "pita ki mrityu ke baad bank se paise kaise nikale" ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=pita%20ki%20mrityu%20ke%20baad)).
- **Who:** adult children and NRIs. India registers about 86.5 lakh deaths a year.
- **Why apps fail:** nine Indian "legacy vault" apps are cloud vaults for the living (Soult costs ₹2,000–6,000/yr). FamEase sells a human concierge. The only offline vault has 18 installs. None is a self-serve claims tracker.
- **Solution:** an offline checklist per institution (bank, EPF, LIC, demat, Aadhaar) with dated rules, letter templates in Indian languages, deadline reminders and encrypted scans.
- **Risk → fix:** a wrong or stale step. Show the official source and a "checked on" date on every step, get one lawyer review, and cover paperwork only ("not legal advice").
- **Weekend test:** a free Hindi/English web checklist with two letter templates. It passes at ≥50 sign-ups in 7 days.

### 2. Parent Shield + "only contacts ring"
**Tier A · IN, BR · 25.5**
- **Pain:** callers coach parents into opening bank or UPI apps mid-call.
- **Evidence:** Hyderabad: 403 senior victims, ₹102 crore lost in 19 months ([Telangana Today](https://telanganatoday.com/hyderabad-cybercrime-senior-citizens-lose-rs-102-crore-in-19-months)). An Android Q&A asking to send all non-contacts to voicemail has 5,362 views and no answer ([android.SE 253436](https://android.stackexchange.com/questions/253436)).
- **Who:** the adult child, who sets it up on a parent's phone.
- **Why apps fail:** Google's warning fires only for participating apps during screen sharing ([Google](https://blog.google/security/android-expands-pilot-in-call-scam-protection-financial-apps/)). Siren warns but adds no hard friction. Contacts-only blockers (KnownCalls, about 200K installs) ignore money apps.
- **Solution:**
  - **Free:** unknown callers are silenced and listed, and ring on a second try. 1600-series numbers always ring.
  - **Paid:** a pause or child-set PIN on every money app during any call and at night.
  - No Accessibility service, no contacts or call-log permission.
- **Risk → fix:**
  - Some banks' security checks may flag the setup. Test 15 apps before writing it.
  - Truecaller may hold the call-screening role. The paid half works without it.
- **Weekend test:** a throwaway APK beside 15 Indian and Brazilian money apps (pass at 12), plus the Jio/Airtel call-reject test.

### 3. Kid Budget
**Tier A · IN, US, EU, Gulf · 25.5**
- **Pain:** parents' limits don't hold.
- **Evidence:** 131 of Qustodio's 150 latest US iOS reviews are 1–3★, e.g. "My kid bypassed it in 17 minutes" ([feed](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1501720596/sortby=mostrecent/json)). Family Link can't limit system apps ([help](https://support.google.com/families/answer/7103340?hl=en)).
- **Who:** parents of children aged 6–12. Revenue is expected to come mostly from US, EU and Gulf buyers (inference).
- **Why apps fail:** Family Link (223.7M installs) needs a supervised Google account and has no Shorts filter or "games 1h" budget. Qustodio costs ₹2,270–4,050 a year and needs an account.
- **Solution:** set up on the child's phone with no account:
  - group budgets;
  - YouTube without Shorts (FeedBlock's engine);
  - dialler and maps always allowed;
  - a parent PIN and an offline unlock code.
  
  This must be a separate listing: Play allows PIN-gating uninstall only in parental-control apps ([Play 9888170](https://support.google.com/googleplay/android-developer/answer/9888170?hl=en)).
- **Risk → fix:** safe-mode and guest-user bypasses. Target ages 6–12, show "protection was off" to the parent, and pitch it as a Family Link companion.
- **Weekend test:** can a 14-year-old disable a prototype in 10 minutes on Xiaomi and Samsung? Add a fake-door card in FeedBlock; it passes at ≥5% taps.

### 4. "Paid?" counter screen
**Tier A, staff relay Tier B · IN first, then BR/PE/NG · 25.0**
- **Pain:** shopkeepers are shown fake payment screenshots.
- **Evidence:** AlertPay, a free "phone as soundbox" app, has 13.8M installs and 1.7M MAU (AppGoblin est.) ([AppGoblin](https://appgoblin.info/apps/com.khatabook.alertpay)). One reviewer: "when a customer showed me their payment screen, I would still search for the update on my own phone" ([Play](https://play.google.com/store/apps/details?id=com.khatabook.alertpay&hl=en_IN&gl=IN)).
- **Who:** kirana and small merchants.
- **Why apps fail:** the leaders only announce payments. AlertBox (5.1M installs) angers users with a ₹1 trial that turns into ₹369–399 a month of autopay ([Play](https://play.google.com/store/apps/details?id=com.alertbox.app&hl=en_IN&gl=IN)).
- **Solution:** read allow-listed bank/wallet notifications on the phone. Type the amount; see green "received" or amber "not seen yet" (never red). Day book. No SMS permission.
- **Tier B staff relay:** Spark covers about 25–80 shops; start on Blaze, at about $0.01–0.03 per shop a month (modelled).
- **Risk → fix:** the notification-listener policy is unwritten, and Android 15 redacts OTP notifications. Match on amount, payer and time, ship bank templates as data, and keep manual entry working.
- **Weekend test:** a notification-dump build for 15 merchants, plus a listing A/B test.

### 5. NagAlarm (+ family mode)
**Tier A, family mode Tier B · Global · 24.75**
- **Pain:** calendar and bill reminders are silent and vanish.
- **Evidence:** five Stack Exchange threads, about 8,700 views, no accepted answer ([android.SE 249845](https://android.stackexchange.com/questions/249845)). A €35/yr iOS rival was rejected loudly on HN: "Why is an application that requires absolutely no servers… priced with a monthly cost?" ([HN 45409519](https://news.ycombinator.com/item?id=45409519)).
- **Who:** busy and ADHD-prone adults; EMI payers and elders in India.
- **Why apps fail:** the big reminder apps (7.2M and 3.2M installs) are ad-funded and don't promise "rings until done".
- **Solution:** turns phone-calendar events and your own nags into real alarms that ring until you tap Done, with templates for bills, EMI and medicine, and a widget.
- **Family mode (Tier B):** the parent taps "taken" or "I'm OK"; the child's phone alerts on a miss. Spark: ~2,500–3,000 families; then ~$1–1.5 per 1,000 a month (modelled). Only taps are shared: Play bans tracking adults.
- **Risk → fix:** Samsung and Xiaomi battery killers. Use an alarm-app identity to qualify for USE_EXACT_ALARM ([Play 13986130](https://support.google.com/googleplay/android-developer/answer/13986130)), plus a widget and a missed-alarm log.
- **Weekend test:** a 12-hour screen-off test on 3 brands, plus 3 headline ads.

### 6. Driver Meter
**Tier A · IN, ID · 24.5**
- **Pain:** drivers can't see what a shift really pays.
- **Evidence:** 83 of the latest 150 Rapido Captain Play reviews are 1–3★, and captains do the per-km maths themselves ("₹260 for a 30 km trip") ([Play](https://play.google.com/store/apps/details?id=com.rapido.rider)). Indonesian drivers claim 50–53% cuts against a 20% cap ([Katadata](https://katadata.co.id/amp/digital/startup/683049ecc760c/penjelasan-driver-ojol-soal-potongan-aplikator-tembus-50-karena-aceng-dan-slot/)).
- **Who:** bike-taxi, auto and cab drivers.
- **Why apps fail:** offer-screen readers carry ban and legal risk (GigU). Indonesian ledgers are now commodity. No India tracker turned up in 8 Play searches.
- **Solution:** a one-tap shift meter (foreground location, no background location) that shows "driven 100 km, paid for 62", net per km and per hour, and "did I earn back today's pass?". Plus a proof-of-income PDF and a "My papers" renewals tab.
- **Risk → fix:** Play's location review and phone makers killing the meter. Submit the declaration in week 1, and mark gaps in the record instead of hiding them.
- **Money:** realistic year-1 income is about $150–1,500.
- **Weekend test:** interview 5 drivers and post a demo in driver groups.

### 7. StaffKhata
**Tier A, sync Tier B · IN → PK/BD/Gulf · 24.0**
- **Pain:** small employers' staff apps break, lose data or move features behind fees.
- **Evidence:** 78 of the latest 150 PagarBook Play reviews are 1–3★: lost loan balances, "Sunday count nahi hota" (Sundays aren't counted) ([Play](https://play.google.com/store/apps/details?id=com.gyantech.pagarbook)). On iOS: "premium of ₹15,000… or my entire data will be lost" ([feed](https://itunes.apple.com/in/rss/customerreviews/id=1547809321/sortby=mostrecent/json)).
- **Who:** small shops, workshops and contractors.
- **Why apps fail:** the cloud incumbents are sold by sales teams (SalaryBox costs ₹1,350 a month plus ₹27 per user). The free offline apps (Play badge 10K+; AppGoblin estimate about 32K) handle daily pay only.
- **Solution:** one-tap attendance, advances, 26/30-day salary rules, a payslip PDF to WhatsApp, free Excel export forever and 9+ Indian languages.
- **Tier B sync:** Spark covers about 800 shops a day; after that, ≤$1.5 a month per 1,000 shops (modelled).
- **Risk → fix:** no local-first staff app has proven payers, and owners don't ask for "no cloud". Sell "works offline, your data never locked".
- **Weekend test:** visit 10 shops and ask for ₹699.

### 8. Data Detective
**Tier A · NG, KE, IN · 24.0**
- **Pain:** prepaid bundles vanish and nobody says why.
- **Evidence:** Google autocompletes "why is my data finishing so fast on mtn / glo / airtel" in Nigeria ([suggest](https://suggestqueries.google.com/complete/search?client=firefox&q=why%20is%20my%20data%20finishing&hl=en&gl=ng)). The regulator listed 7 causes "amid rising complaints" ([Legit.ng](https://www.legit.ng/business-economy/technology/1597822-ncc-explains-nigerians-reasons-quick-depletion-data)).
- **Who:** prepaid users.
- **Why apps fail:** the biggest monitor (My Data Manager, 17.4M installs) says it is "built by Sensor Tower" and collects app and web activity for market research ([Play](https://play.google.com/store/apps/details?id=com.mobidia.android.mdm)). None of the listings read explains causes.
- **Solution:** Usage access only. Enter the bundle and its expiry, then see which apps ate it, with one-tap fixes and "block the feed, keep the app". It ships as a FeedBlock "Data" tab.
- **Risk → fix:** nobody pays. Nigeria's Play accepts only cards and Verve, and Ethiopia has no paid apps. Treat it as a FeedBlock acquisition funnel, and load ads only on unmetered networks.
- **Weekend test:** a 4-hour accuracy spike on a Tecno, plus a $20 Nigeria search-ad test.

### 9. Bet blocker without a VPN
**Tier A · BR first, IN · 23.5**
- **Pain:** people quitting betting can't block illegal sites on their phone.
- **Evidence:** Brazil had 25.2M online bettors and about 700K self-exclusions by June 2026 ([Exame](https://exame.com/tecnologia/examelab/autoexclusao-de-bets-como-bloquear-apps-de-apostas-no-celular-e-na-conta-bancaria/)). The government tool covers only licensed operators ([gov.br](https://www.gov.br/fazenda/pt-br/assuntos/noticias/2025/dezembro/plataforma-centralizada-de-autoexclusao-entra-no-ar-para-permitir-bloqueio-de-acesso-a-todos-os-sites-de-apostas)). People search "como bloquear bets chinesas".
- **Who:** bettors and their families.
- **Why apps fail:** BetBlocker is free but rated 3.42★ ([AppGoblin](https://appgoblin.info/apps/mobile.betblocker)). Gamban costs £24.99 a year. Both use a VPN that breaks connections.
- **Solution:** block betting apps and sites on the phone with no VPN, using local keyword lists ("tigrinho", "satta", "aviator"), a 10-minute urge delay, a money-saved counter and a trusted-person PIN.
- **Risk → fix:**
  - Play forbids blocking uninstall in self-exclusion apps, so call it a speed bump.
  - Brazil's ban is provisional (MP 1.394, pending Congress).
  - India blocked Gamban for about 3 years. It was reportedly unblocked after a July 2026 Delhi HC direction (date unconfirmed).
- **Weekend test:** run 50 illegal Brazilian domains against BetBlocker and Gamban. Go ahead only if they miss ≥30%.

### 10. Trip split with UPI QR
**Tier A, live groups Tier B · IN → BR · 23.0**
- **Pain:** Splitwise caps free users at a few expenses a day.
- **Evidence:** 71 of its 150 latest India iOS reviews are 1–3★, and about 30 of those name the paywall ([feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=458023433/sortby=mostrecent/json)). Google suggests "splitwise free daily limit".
- **Who:** trip groups and flatmates.
- **Why apps fail:** Tricount (18.3M installs) is free but has no UPI, removed export, and users doubt its balances.
- **Solution:** no signup, works offline, a "why you owe this" breakdown, a per-person UPI QR that works in any UPI app, and free CSV export.
- **Tier B live groups:** Spark covers about 2,000 DAU with delta sync; after that, about $0.2 a month per 10K MAU (modelled).
- **Risk → fix:** UPI apps decline payment links to personal IDs ([SO 79045905](https://stackoverflow.com/questions/79045905/how-can-i-deep-link-to-upi-payment-apps-and-pay-without-being-a-merchant)). Lead with QR, test it on 5 phones, and check Google Pay's own split feature (unverified).
- **Weekend test:** a listing with 3 screenshot angles, plus a ₹1 QR test on 5 UPI apps.

---

## Do this first for FeedBlock

1. **Bump targetSdk 35 → 36** and fix Android 16 behaviour. Play has required API 36 for new apps and updates since 31 Aug 2026, and the extension ended 1 Nov 2026 ([Play 11926878](https://support.google.com/googleplay/android-developer/answer/11926878)). Nothing else can ship until this is done.
2. **Print the merged-manifest report.** Play Billing brings in INTERNET, so drop any "no internet permission" claim. A 30-minute "strip INTERNET, then buy and restore offline" test is optional.
3. **Put the four-part promise on the listing** and the first-run screen: "Works offline · No account · Pay once · Free export".
4. **Ship Study Lock as a premium mode (about 2 weeks).**
   - Features: a trusted-person PIN, coaching-app presets (PW, Unacademy, Testbook), a weekday timetable, and a weekly report showing "protection was off" time.
   - Policy: Play forbids blocking uninstall in a self-control app, so it is tamper-evident, not tamper-proof.
   - Keywords: "study lock", "lock apps while studying".
5. **Add cheap demand tests to the same release:** a "betting apps" block group, plus fake-door cards for Kid Budget and a Data tab.
6. **Recruit a standing pool of about 20 testers.** Plan on 12 testers × 14 days per new listing; whether that rule applies per app is still unresolved.
7. **If FeedBlock uses Remote Config,** note that existing Spark projects move to standard billing on 1 Dec 2026.
8. **AdMob rule:** if banner income is below a few premium sales a month, remove the banner.
9. **Next roadmap items** (from the ScrollGuard thread): scroll for N minutes then cool down, following-only feeds, Reddit/LinkedIn support.

## Build order: 90-day plan (18 Nov 2026 → mid-Feb 2027)

| Days | Work | Gate / output |
|---|---|---|
| 1–3 | FeedBlock to API 36; merged-manifest check; tester pool | FeedBlock submittable |
| 4–18 | Shared core (guard loop, PIN gate, tamper log); Study Lock; betting group; fake doors | FeedBlock release; store-listing experiment running |
| Weekend in 4–18 | Parent Shield kill tests: 15 bank/UPI apps, Jio/Airtel reject, Truecaller role | Go, or swap NagAlarm into slot 2 |
| 12–14 | Upload a thin Parent Shield build to closed testing | 14-day tester clock runs during the build |
| 19–50 | Parent Shield: screener, money-app pause, PIN, 10 languages first. In the background: Claim Kit content and lawyer brief; 5–10 StaffKhata shop interviews | Parent Shield live about day 48–55 |
| 40–42 | Thin NagAlarm build to closed testing; Samsung/Xiaomi reliability spike | Second tester clock running |
| 51–78 | NagAlarm: alarm engine, calendar import, battery onboarding, missed-alarm log | NagAlarm live about day 78–85 |
| 79–90 | Read the numbers; one-week "Paid?" listener spike; pick app 4 | Decision memo |

**App 4 at day 90 (thresholds are starting points, not benchmarks):**
- Kid Budget, if its fake door hits ≥5% taps and the bypass test passes.
- StaffKhata, if ≥3 of 10 shops would pay.
- Claim Kit, if its content is reviewed and complete.
- "Paid?", if the spike parses the top 5 UPI apps on Android 15.

Expect hundreds to low thousands of installs per new app and tens to low hundreds of dollars a month (estimate). The point of the 90 days is proven engines and answered demand tests.

## How this was researched / limits

- **Method:** four rounds on 18 Nov 2026: a wide scan of 15 slices, 22 deep dossiers, red teams, two fact-checks, then a partial Round 4. The fact-checks re-opened 119 claims and called none load-bearing wrong. Still, the coordinator reversed one of their verdicts (Play Billing adds INTERNET), and the red teams corrected several dossier claims (e.g. a competitor reported "not on Play" was on Play). No new research went into this write-up.
- **Blocked sources:** Reddit, Google Play pages (mostly), X, YouTube comments, LinkedIn and Google Trends. Web-search quota ran out mid-run.
- **What the user voice rests on:** mostly Apple App Store reviews (India and US storefronts), Hacker News, Lemmy and Stack Exchange. Android review samples exist only for Rapido, PagarBook and SalaryBox, and those theme counts are regex tallies.
- **Estimates:** installs, MAU and revenue are AppGoblin estimates. Autocomplete shows that a phrase exists, not its volume. Firebase capacity figures are modelled from verified prices.
- **"None found" means** none found in our searches, not proven absence.
- **Round 4 was cut short** by a usage limit and covered only Driver Meter, StaffKhata and the Migrant Pocket File.
- **Run the weekend validation test before building any of these ideas.**

---

## Appendix

### Dropped or pivoted (one line each)
- **Generic fasting timer: DROP.** Easy Fast (1.1M installs, free, no ads, no account) leaves no gap. The Vrat & Roza diary (20.75) stays as a niche alternate: log fasts kept and missed, counted vows; launch with weekday vows and Ramadan.
- **Contacts-only call screener as its own app: MERGED into Parent Shield.** Free rivals exist (KnownCalls ~200K, Calls Blacklist 43.1M) and only one app can hold the call-screening role on a phone.
- **Loan-app installed-app audit: MOVED into Parent Shield.** Play's loan-app rules make it risky in a loan-themed app.
- **Document glovebox as its own app: PIVOT to a "papers" module** in Driver Meter and the Migrant file. Five new offline expiry apps all sit under 1K installs, and CarInfo (89M) gives free reminders.
- **Parent Care Loop as its own app: PIVOT to NagAlarm's family mode.** Check-in alone is a commodity (Snug), and Play's stalkerware rule bans the passive heartbeat.
- **Exam-form scanner kit: PIVOT to "Form Packet",** a 2-week funnel app (20.5). Play has 29 exam resizers. IBPS needs 4 images with exact pixel and KB windows, plus a certificate and a live photo. The generic local-scanner half is dropped (FairScan and OSS Document Scanner are free).
- **Offline read-aloud: PIVOT to a Listen mode inside Revise** (18.5). @Voice (10M+) and AudioPDF (100K+, Hindi PDFs) already cover it.
- **ExamLock / Study Lock: not a listing.** A clone would breach Play's repetitive-content rule; it lives inside FeedBlock.
- **No-SMS money log: a mode of the "Paid?" app,** not a separate listing.
- **"No internet" trust brand (20.5): a brand layer,** not an app.
- **No-login khata/fiado ledger: do not build.** Khatabook (101M installs) has only 4% low-star reviews.

### Long list (names only; scores and evidence in [00_longlist.md](<../research_notes/Serverless Android app opportunities/round-2/00_longlist.md>))
FeedBlock v2 features · ExamLock · Scam Shield for parents · Data Detective · NagAlarm · Document glovebox · Nominee File / Claim Kit · "Paid?" verifier · Betting-urge blocker · Gig take-home meter · No-SMS money log · Split without caps · Fasting & vrat tracker · Mistake Bank · Kid Budget · Shagun/Moi register · Doodh-Hisab household accounts · Clean NCERT reader · Exam-form scan kit · Grid Watch power logger · Kit Anti-Roubo (BR theft prep) · StaffKhata · LetterLens · Offline read-aloud · Medicine reminder · Contacts-only ring · Migrant broker ledger · Exam revision planner · POS/mobile-money agent day-book · Savings-group ledger (ajo/chama/stokvel) · Baby log with India vaccine schedule · Parent Care Loop · WorkDays DACH commute log · WhatsApp group digest · Loan-app shield · One-time habit tracker · Kid audio player · Paper Mock (OMR) · MeterLog · Khata/fiado ledger · Subscription sentinel / EU cancel kit · Schengen 90/180 · Clean Adhan · Study-PDF inbox · No-account weather · OEM bloat switch-off wizard · Cuotas-vs-contado calculator · Private period tracker · Study Rooms (Tier B) · Offline voice notes.

Dossiers: [round-2](<../research_notes/Serverless Android app opportunities/round-2/>) · Red teams and fact-checks: [round-3](<../research_notes/Serverless Android app opportunities/round-3/>) · Finalists: [round-4](<../research_notes/Serverless Android app opportunities/round-4/>).
