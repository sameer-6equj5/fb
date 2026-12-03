# Serverless Android app opportunities: evidence file

Companion to [the report](<Serverless Android app opportunities.md>). Every row comes from the saved notes in [research_notes](<../research_notes/Serverless Android app opportunities/>). No new research was done for this file.

**How to read the numbers.**
- Installs, MAU and revenue are **AppGoblin estimates** unless a Play badge is quoted.
- Review counts are the newest N reviews of a store feed, classified with regex.
- "Modelled" Firebase figures use verified unit prices with usage assumptions taken from the dossiers; nobody audited the assumptions.
- "Not found" means not found in our searches.

---

## 1. Market context per region

| Region | Stat | Value | Source (year) |
|---|---|---|---|
| **India** | Android share of mobile OS | 94.84% (iOS 5.1%) | [StatCounter](https://gs.statcounter.com/os-market-share/mobile/india) (Oct 2026) |
| India | App downloads | 25.5B (2025); 24.6B (2024) | [Business Standard / Sensor Tower](https://www.business-standard.com/technology/tech-news/india-s-app-downloads-2025-genai-microdrama-sensor-tower-state-of-mobile-2026-126012200623_1.html) (secondary) |
| India | IAP revenue (both stores) | $520M (2021) → >$1B (2025); $1.25B projected for 2026 | [TechCrunch](https://techcrunch.com/2026/04/22/indias-app-market-is-booming-but-global-platforms-are-capturing-most-of-the-gains/) (2026) |
| India | IAP per download | ~$0.03, vs >$0.20 in SE Asia and LatAm | same |
| India | UPI volume | ~20.7B transactions, ₹27.28 lakh crore in one month | [Entrackr](https://entrackr.com/news/upi-hits-all-time-high-of-207-bn-transactions-in-october-10612233) (Oct 2025) |
| India | Kirana stores | ~13M (page undated, ~2021) | [InvestIndia](https://www.investindia.gov.in/team-india-blogs/modernization-kirana-stores-india) |
| India | Gig/platform workers | 12M (FY25); 23.5M projected for 2029–30 | [Xflow summary of NITI/Economic Survey](https://www.xflowpay.com/blog/gig-economy-india-statistics) (secondary) |
| India | Elderly digital confusion | ~66% find digital tools confusing; 51% fear mistakes | [Outlook Money / HelpAge](https://www.outlookmoney.com/retirement/senior-living/cybercrime-against-seniors-in-india-why-seniors-need-digital-safety-training-now) (2025) |
| India | Registered deaths | ~86.5 lakh (2022), down from 102.2 lakh (2021) | [Millennium Post on CRS 2022](https://www.millenniumpost.in/big-stories/865-lakh-deaths-in-2022-15-dip-over-covid-hit-2021-crs-data-614011) (2025) |
| India | Exam audiences | NEET UG 2025 22.8 lakh registered; JEE Main 2026 16.0 lakh; SSC CGL 2025 28.2 lakh | [Wikipedia NEET](https://en.wikipedia.org/wiki/National_Eligibility_cum_Entrance_Test_(Undergraduate)), [Wikipedia JEE](https://en.wikipedia.org/wiki/Joint_Entrance_Examination_%E2%80%93_Main), [Careerpower](https://www.careerpower.in/blog/28-lakhs-candidates-applied-for-ssc-cgl-2025-exam) |
| India | Internet shutdowns | 65 in 2025 (world: 313 in 52 countries) | [Access Now](https://www.accessnow.org/press-release/one-region-half-the-worlds-shutdowns-internet-shutdowns-in-the-asia-pacific-in-2025/) (2025) |
| India | Typical phone RAM, data cost per GB | not found in the notes | — |
| **USA** | Caregivers | 63M (up nearly 50% since 2015) | [AARP](https://www.aarp.org/caregivingintheus2025) via summary (2025) |
| USA | Revenue per install by day 60, subscription apps | Google Play $0.35 vs App Store $0.66 (North America) | [RevenueCat SoSA 2025](https://www.revenuecat.com/state-of-subscription-apps-2025) (vendor) |
| USA | Android share | not collected in the notes | — |
| **Europe** | Android share | 63.67% (iOS 36.32%) | [StatCounter](https://gs.statcounter.com/os-market-share/mobile/europe) (Oct 2026) |
| Europe | Ukrainians under EU temporary protection | 4.37M: DE 1,300,070; PL 858,545; CZ 391,720 | [Eurostat](https://ec.europa.eu/eurostat/statistics-explained/index.php?title=Temporary_protection_for_persons_fleeing_Ukraine_-_monthly_statistics) (end Sep 2026) |
| Europe | Price anchors | €1.99 one-time Pro (Pendeltage, iOS); Buienalarm €2.39/yr | [iphone-ticker](https://www.iphone-ticker.de/pendeltage-buero-und-homeoffice-tage-fuer-die-steuer-erfassen-288102/), [AndroidWorld](https://androidworld.nl/nieuws/buienalarm-plaatst-betaalmuur-voor-advertentievrije-ervaring/) |
| **Africa** | Android share | Africa 83.18% (May 2026); Nigeria 84.16% (2025) | [StatCounter](https://gs.statcounter.com/os-market-share/mobile-tablet/africa/2025) (summary), [Intelpoint](https://intelpoint.co/?p=7013) |
| Africa | Phones | 84.4M smartphones shipped in 2025; 81% under $200; Transsion ~48% (Nigeria 50.7%) | [Telecomlead](https://telecomlead.com/smart-phone/africa-smartphone-market-grows-13-in-2025-to-84-4-mn-omdia-forecasts-23-decline-in-2026-124751), [Gizmochina](https://www.gizmochina.com/2026/02/25/transsion-captures-48-as-africa-smartphone-market-grows-13-in-2025/) |
| Africa | Handset cost | Entry phone = 87% of monthly income for the poorest 20% in SSA | [GSMA SOMIC 2025](https://www.gsma.com/somic/wp-content/uploads/2025/11/The-State-of-Mobile-Internet-Connectivity-2025-Affordability-of-Internet-Enabled-Handsets-and-Data.pdf) via press |
| Africa | Data cost | Nigeria 15GB weekly plan ₦2,000 → ₦6,000; Nigeria 1GB ~$0.31–0.39 (methods conflict); Ethiopia 1GB basket ~$0.47; SA prepaid 1GB R79 | [Pulse.ng](https://www.pulse.ng/story/why-data-is-expensive-in-nigeria-and-why-it-finishes-fast-2026050512205354893), [TechCabal](https://techcabal.com/?p=177005), [RAMP](https://researchictafrica.net/2025/03/31/ramp-index-insights-quarter-1-2025/), [Scrolla](https://scrolla.africa/sa-pays-more-for-data-than-27-other-african-countries-new-report-finds/) |
| Africa | Mobile money | >1.1B registered accounts in SSA; 280M+ active over 30 days | [GSMA](https://www.gsma.com/newsroom/press-release/mobile-money-accounted-for-2-trillion-in-transactions-in-2025-doubling-since-2021-as-active-accounts-continue-to-grow/) (2024–25) |
| Africa | Phone RAM split | not found | — |
| **Latin America** | Android share | BR 73.76%, MX 74.1%, CO 73.68%, AR 85.77%, PE 82.66% | [StatCounter BR](https://gs.statcounter.com/os-market-share/mobile/brazil) and country pages (Oct 2026) |
| LatAm | WhatsApp | on 99% of Brazilian smartphones | [Mobile Time / Opinion Box](https://www.mobiletime.com.br/noticias/30/04/2025/instagram-tiktok/) (2025) |
| LatAm | Pix scams | 28M cases in 2025 (advocacy estimate); 53% of victims over 50 | [Portal Contabeis](https://www.contabeis.com.br/noticias/74404/golpes-via-pix-28-milhoes-de-casos-em-2025-e-como-combate-los/) |
| LatAm | Betting | 25.2M online bettors (2025); ~700K self-exclusions by Jun 2026; R$62.5bn household losses (2025) | [Exame](https://exame.com/tecnologia/examelab/autoexclusao-de-bets-como-bloquear-apps-de-apostas-no-celular-e-na-conta-bancaria/), [Agência Brasil](https://agenciabrasil.ebc.com.br/economia/noticia/2026-08/familias-brasileiras-perderam-r-625-bilhoes-para-bets-em-2025) |
| LatAm | Price anchors | BuzzKill R$12.99 one-time; PIX VOZ R$3.99/mo or R$39/yr | [Hardware.com.br](https://www.hardware.com.br/artigos/buzzkill-gerenciador-notificacoes-android/amp/), [Play](https://play.google.com/store/apps/details?id=br.com.pixvoz.app&hl=pt_BR&gl=BR) |
| **SE Asia / ME / South Asia** | Internet users | ID 212M (74.6%); PH 97.5M; VN 79.8M; PK 116M (45.7%); BD 77.7M; NP 16.5M | [DataReportal](https://datareportal.com/reports/digital-2025-indonesia) country reports (Jan 2025) |
| SEA/ME/SA | Android share per country | not found | — |
| SEA/ME/SA | Remittances (2024) | PH ~$40bn; PK ~$34.9bn; BD ~$27bn; NP ~$14.2bn; Saudi outflow SAR 144bn | [Mappr](https://www.mappr.co/remittances-by-country/) (secondary), [Gulf News](https://gulfnews.com/business/banking/more-saudi-residents-prefer-digital-apps-to-remit-money-home-visa-study-shows-1.500264657) |
| SEA/ME/SA | Ojol commission | 20% cap vs drivers' claims of 50–53% | [Katadata](https://katadata.co.id/amp/digital/startup/683049ecc760c/penjelasan-driver-ojol-soal-potongan-aplikator-tembus-50-karena-aceng-dan-slot/) (2025) |
| SEA/ME/SA | Illegal lending (Indonesia) | 2,263 entities stopped; 21,249 complaints (2025) | [Bisnis](https://finansial.bisnis.com/read/20260112/563/1943665/ojk-hentikan-2263-pinjaman-online-pinjol-ilegal-pada-2025) (snippet) |
| SEA/ME/SA | Iqama late fine | SAR 500, then SAR 1,000 | [Wego](https://blog.wego.com/iqama-fine/) (secondary) |

## 2. Play payment reach (who can actually pay)

| Country | Methods on Google's per-country page | Consequence | Source |
|---|---|---|---|
| India | UPI (incl. UPI AutoPay for subs, since 2022), cards | One-time UPI purchases work | [GSMArena](https://m.gsmarena.com/google_play_in_india_gets_upi_autopay_option_for_subscriptionbased_payments-news-56538.php) |
| Nigeria | Visa, Mastercard, JCB, Verve; no carrier billing, no mobile money | Few buyers; ads or funnel only | [Play help 2651410](https://support.google.com/googleplay/answer/2651410) (RT3) |
| Kenya | Cards + Airtel Money; M-Pesa not on the page | Same | same |
| Indonesia | Cards; carrier billing (5 operators); DANA, GoPay, OVO, ShopeePay; cash at Alfamart/Indomaret; QRIS. **Cash, VA and QRIS can't pay subscriptions** | Best reach; price one-time | same |
| Saudi Arabia | Cards; carrier billing STC/Mobily/Zain/Virgin (RT3). The carrier-billing table doesn't list Saudi (R4), so the two sources conflict; re-check on a device | Gulf workers can likely pay | same; [carrier table](https://support.google.com/googleplay/answer/6394130?hl=en) |
| Philippines | Carrier billing DITO, Smart, Sun ✅ | OFWs can pay | [carrier table](https://support.google.com/googleplay/answer/6394130?hl=en) |
| Nepal, Bangladesh | Paid apps available; no wallet or carrier billing confirmed | Plan on cards only | [paid-app list](https://support.google.com/googleplay/answer/143779) |
| Ethiopia | Not on the paid-app list | No purchases at all | same |

## 3. Willingness to pay, price points, ad economics

| Stat | Value | Source |
|---|---|---|
| India price points that appear in the notes | ₹49–299 consumer one-time; ₹699 SME lifetime (proposed, untested) | Round 1 note 12; R4 |
| Android payer behaviour | Few pay; those who do "overwhelmingly choose lifetime" (one developer's account) | [Value Study write-up](https://news.lavx.hu/article/the-android-monetization-puzzle-an-indie-developer-s-four-year-journey-with-value-study) (secondary) |
| Download-to-paid by day 35 | median freemium 2.18%; hard paywall 12.11% | [RevenueCat SoSA 2025](https://www.revenuecat.com/state-of-subscription-apps-2025) (vendor) |
| IN/SEA subscriptions | 36% are weekly plans; day-14 RPI $0.06–0.09 | same |
| Apps reaching $1K/month | 17.2% | [TechCrunch (RevenueCat)](https://techcrunch.com/2024/03/12/most-subscription-mobile-apps-dont-make-money-new-report-shows/) (2024) |
| Banner eCPM | US ~$0.30–1.50; India ~$0.05–0.20 (forum-reported; low quality) | Round 1 note 12 §4d |
| Play service fee | 15% on subscriptions and on the first $1M of other revenue | [Play 112622](https://support.google.com/googleplay/android-developer/answer/112622) |
| Pay-to-support conversion | KeePassDX Pro / free installs ≈ 1.1% | [AppGoblin](https://appgoblin.info/apps/com.kunzisoft.keepass.pro) (T5) |
| Anti-subscription voice | Lemmy "The Subscription Economy Sucks" 459 pts; HN "€35/yr… too hefty" for a serverless calendar-alarm app | [Lemmy](https://lemmy.dbzer0.com/post/44933653), [HN 45409519](https://news.ycombinator.com/item?id=45409519) |
| "Privacy" is not searched for | No Google suggestion contains "permission", "privacy" or "no account"; 0 of 21 OffChess reviews mention privacy, 4 praise the one-time price | T5 dossier; [OffChess reviews](https://itunes.apple.com/us/rss/customerreviews/page=1/id=6744736661/sortby=mostrecent/json) |

## 4. Competitors and prices per idea

| Idea | Competitor | Installs / rating | Price | Weakness | Source |
|---|---|---|---|---|---|
| Claim Kit | Soult | 11K+ | ₹2,000–6,000/yr + GST | cloud vault, not claims | [AppGoblin](https://appgoblin.info/apps/in.soult.asispl), [pricing](https://soultdigital.com/pricing) |
| | FamEase | 7.9K+ | concierge, price on request | human service | [AppGoblin](https://appgoblin.info/apps/com.famease.main) |
| | Life Vault (offline) | 18+ | one-time Pro | generic, no claim steps | [AppGoblin](https://appgoblin.info/apps/com.lunexalabs.lifevault) |
| | Yellow (wills) | 36K+ | ₹2,499–5,999 will | wills, not claims | [pricing](https://www.getyellow.in/pricing) |
| Parent Shield | Siren | 166K (AppGoblin); Play 4.5★/944 reviews, has IAP | free + IAP | warns, no hard friction | [AppGoblin](https://appgoblin.info/apps/com.joinsiren.app), [Play](https://play.google.com/store/apps/details?id=com.joinsiren.app&hl=en_IN) |
| | KnownCalls / Calls Blacklist / Easy Call Blocker | ~200K / 43.1M / ~630K | free | no money-app layer | [AppGoblin](https://appgoblin.info/apps/com.felenasoft.callblocker) |
| | Aptora Contacts Only | 100+ | ₹340 paid upfront, "No internet access" | exact clone, no pull | [Play](https://play.google.com/store/apps/details?id=com.aptora.contactsonly&hl=en_IN&gl=in) |
| | Google in-call protection | built in, pilots IN/BR/UK/US | free | participating apps + screen share + non-contact only; 30 s pause | [Google blog](https://blog.google/security/android-expands-pilot-in-call-scam-protection-financial-apps/) |
| Kid Budget | Family Link | 223.7M; 5.5M MAU | free | needs a supervised account; no Shorts filter | [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.kids.familylink) |
| | Qustodio | 10.4M | ₹2,270–4,050/yr | price, bypasses | [Qustodio](https://www.qustodio.com/en/premium/) |
| | Stay Focused | 6.3M; $10K+/mo est. | freemium | self-control only | [AppGoblin](https://appgoblin.info/apps/com.stayfocused) |
| "Paid?" | AlertPay (Khatabook) | 13.8M; 1.7M MAU | free | announcer, uses SMS data | [AppGoblin](https://appgoblin.info/apps/com.khatabook.alertpay) |
| | AlertBox | 5.1M; 830K MAU | ₹1 trial → ₹369–399/mo autopay (user-reported) | billing anger | [Play](https://play.google.com/store/apps/details?id=com.alertbox.app&hl=en_IN&gl=IN) |
| | PIX VOZ (BR) | 1K+ | R$3.99/mo, R$39/yr | tiny | [Play](https://play.google.com/store/apps/details?id=br.com.pixvoz.app&hl=pt_BR&gl=BR) |
| | Verifica Yape (PE) | 10+ | — | the staff-relay idea already exists, with no traction | [Play](https://play.google.com/store/apps/details?id=com.verifica.yape&hl=es_419&gl=PE) |
| NagAlarm | To Do Reminder with Alarm / BZ Reminder | 7.2M / 3.2M | ads + IAP | no "rings until done" promise | [AppGoblin](https://appgoblin.info/apps/com.ToDoReminder.gen), [AppGoblin](https://appgoblin.info/apps/com.bzzzapp) |
| | Calendar Alarm Clock Reminder | ~312K, 4.21★ | ads + IAP, <$10K/mo | ads | [AppGoblin](https://appgoblin.info/apps/com.app_by_LZ.calendar_alarm_clock) |
| | Due (iOS only) | 2,848 US ratings | $7.99 | no Android | [App Store](https://apps.apple.com/us/app/id390017969) |
| Care Loop mode | Snug | ~32K Android, 3.99★ | free; dispatch $12.50/mo | check-in only | [AppGoblin](https://appgoblin.info/apps/snugsafety.com.snugsafety) |
| Driver Meter | Rapido Captain (platform) | 50.3M | — | 83/150 recent Play reviews low | [AppGoblin](https://appgoblin.info/apps/com.rapido.rider) |
| | GigU (offer reader) | 2.8M | — | legal and ban risk | [AppGoblin](https://appgoblin.info/apps/co.gigu.app) |
| | Indonesian ledgers (TarikanKu, Catatan Ojol) | 0–2.2K | Rp 59.000 anchor | ledger only, no GPS comparison | [TarikanKu](https://play.google.com/store/apps/details?id=id.rufi.tarikanku) |
| | Auto Rickshaw Fare Calculator | 727K, ~20K MAU | <$10K/mo | shows the earnings ceiling | RT3 (AppGoblin) |
| StaffKhata | PagarBook | 10M+ (AppGoblin 12.1M) | ₹15,000 quotes (user-reported) | reliability, lost data | [Play](https://play.google.com/store/apps/details?id=com.gyantech.pagarbook) |
| | SalaryBox | 5M+; $10K+/mo est. | ₹1,350/mo + ₹27/user | renewal hikes | [AppGoblin](https://appgoblin.info/apps/in.product.salary) |
| | HajariBook | — | ₹99–999/mo + GST | subscription | RT2 (vendor page) |
| | Offline attendance app (devravik) | Play 10K+ (4.7★, R4); AppGoblin ~32K (4.54★, FC1) | free | daily pay only | [AppGoblin](https://appgoblin.info/apps/com.devravik.attendassist) |
| Data Detective | My Data Manager | 17.4M | free, no ads | "built by Sensor Tower"; collects app/web activity | [Play](https://play.google.com/store/apps/details?id=com.mobidia.android.mdm) |
| | GlassWire / FlavrApps | 3.7M / 3.1M | free / Pro IAP | FlavrApps already has prepaid cycles | [AppGoblin](https://appgoblin.info/apps/com.roysolberg.android.datacounter) |
| Bet blocker | BetBlocker | 359K, 3.42★, +11K/week | free | VPN, overblocks | [AppGoblin](https://appgoblin.info/apps/mobile.betblocker) |
| | Gamban | 974K, 4.12★ | £24.99/yr | VPN | [AppGoblin](https://appgoblin.info/apps/com.gamban.beanstalkhps.gambanapp) |
| Trip split | Splitwise | 35.8M; ~$50K+/mo est. | ₹149/mo, ₹999/yr | daily cap | [AppGoblin](https://appgoblin.info/apps/com.Splitwise.SplitwiseMobile) |
| | Tricount | 18.3M, 4.76★ | free, "no ads, no limits" | no UPI; export removed | [AppGoblin](https://appgoblin.info/apps/com.tribab.tricount.android) |
| | Settle Up | 3.2M | group pass ₹599/week | scam ads | [App Store IN](https://apps.apple.com/in/app/settle-up-group-expenses/id737534985) |
| Migrant file (niche) | Ami Probashi / Baideshik Rojgar | 1M+ / 1M+ (39.2K reviews) | free / ads | jobs and info only, no ledger | [Ami Probashi](https://play.google.com/store/apps/details?id=com.thane.amiprobashi), [Baideshik Rojgar](https://play.google.com/store/apps/details?id=com.sajhajobs.project) |
| | Muddah (iqama vault) | 0+ | SAR 40.99 Pro | vault only | [Play](https://play.google.com/store/apps/details?id=com.chen.muddah) |
| Moi Note (niche) | Moitech / MOI SOFT | 10K+ each | service-backed | OTP login; export complaint | [Play](https://play.google.com/store/apps/details?id=com.moitecch.moimanager&hl=en_IN&gl=IN) |
| Revise (niche) | Reviser / Missnote | 10K+ (17K est.) / 1.7K | IAP | paywalled frequency settings / no pull | [AppGoblin](https://appgoblin.info/apps/com.por7al.reviser), [AppGoblin](https://appgoblin.info/apps/com.mooncode.missnote) |

## 5. Firebase limits and Tier B cost maths

**Verified unit facts** ([Firebase pricing](https://firebase.google.com/pricing), [Firestore pricing](https://cloud.google.com/firestore/pricing)):

| Item | Spark (free) | Blaze |
|---|---|---|
| Firestore | 50K reads, 20K writes, 20K deletes a day; 1 GiB; resets around midnight Pacific (afternoon in India) | then $0.03 per 100K reads, $0.09 per 100K writes (default row); Mumbai ~$0.035 / $0.104 |
| Cloud Functions | not available | 2M invocations a month free |
| Phone (SMS OTP) auth | not available | billed per SMS |
| Cloud Storage | Blaze-only since 3 Feb 2026 | free tier kept |
| Remote Config | 100K fetches a day per project (since 1 Sep 2026) | $0.06 per 10K above that; existing Spark projects billed from 1 Dec 2026 |
| FCM | free, but sending to another device needs server credentials (so on Spark, no device-to-device push) | free |

**Per-idea maths (modelled; inputs from the dossiers, not audited):**

| Idea (Tier B part) | Usage assumption | Spark ceiling | Blaze cost | Source |
|---|---|---|---|---|
| "Paid?" staff relay | 200 payments/day, 3 staff phones, listener re-attaches | ~25 shops (naive) to ~80 (delta queries) | ~$0.01–0.03 per shop/month (~$10–25 per 1,000 shops). Start on Blaze: a Spark stop mid-day silently kills staff screens | [RT2](<../research_notes/Serverless Android app opportunities/round-3/RT2_money_apps.md>) |
| StaffKhata sync | ~25 writes + ~60 reads per shop-day | ~800 synced shops a day | ≤$1.5/month per 1,000 shops | RT2, R4 |
| Trip split live groups | ~100 reads per group-day with delta sync | ~500 groups a day (~2,000 DAU); naive design breaks near 230 DAU | ~$0.2/month at 10K MAU; ~$9 at 100K MAU | RT2, S10 |
| NagAlarm family mode (Care Loop) | 6 writes per family a day; 2 caregivers × 9 reads | ~2,500–3,000 families | ~$1–1.5 per 1,000 families/month; one scheduled Function sits inside the 2M free invocations | [RT4](<../research_notes/Serverless Android app opportunities/round-3/RT4_reminders_family.md>) |
| Kid Budget pairing (deferred) | ~10 writes + ~30 reads per family a day | ~1,500 families a day | ~$5–6/month per 10K families | S01 |
| Moi Note event sync (deferred) | ~4,000 reads + 520 writes per 500-guest wedding | ~12 synced weddings a day | ~$0.0017 per wedding | A16 / FC2 ✅ arithmetic |
| Loan-app list via Remote Config (optional) | 1 fetch per user every 24–72 h | free to ~100–300K DAU | ~$72/month at 500K DAU daily | RT2 |

**Rules of thumb:**
- Use one Firebase project per app, so quotas don't collide.
- Design delta queries from day one.
- Move to Blaze with a budget alert before ~75% of Spark.
- Without Functions, screens update only while they are open.

## 6. Play policy rules that shape the list

| Rule | What it says | Affects | Source |
|---|---|---|---|
| Target API | New apps and updates must target API 36 from 31 Aug 2026 (extension to 1 Nov 2026, now past) | FeedBlock (on 35) and every new app | [Play 11926878](https://support.google.com/googleplay/android-developer/answer/11926878) |
| Closed testing | New personal accounts: ≥12 testers opted in for ≥14 days; the page doesn't say whether this is per app, so plan per app | Every new listing | [Play 14151465](https://support.google.com/googleplay/android-developer/answer/14151465) |
| Accessibility | Declared, disclosed, rule-based use is allowed. Blocking disable/uninstall is allowed only "through a parental control app" or enterprise software | Kid Budget yes; Study Lock and the bet blocker no | [Play 9888170](https://support.google.com/googleplay/android-developer/answer/9888170?hl=en), [10964491](https://support.google.com/googleplay/android-developer/answer/10964491?hl=en) |
| Stalkerware | Monitoring "cannot be used to track anyone else (a spouse, for example) even with their knowledge and permission"; needs `IsMonitoringTool` | Care Loop: deliberate taps only; Parent Shield stays Tier A | [Play 9888380](https://support.google.com/googleplay/android-developer/answer/9888380) |
| Exact alarms | USE_EXACT_ALARM only for "an alarm or timer app" or "a calendar app that shows event notifications" | NagAlarm (others hand off or ask the user) | [Play 13986130](https://support.google.com/googleplay/android-developer/answer/13986130) |
| Full-screen intent | Auto-granted only for alarms or calls | NagAlarm | [Play 13392821](https://support.google.com/googleplay/android-developer/answer/13392821) |
| Foreground service | Each type declared with a video; location examples include "vehicle activity tracking", "ride tracking for ride share" | Driver Meter | [Play 13392821](https://support.google.com/googleplay/android-developer/answer/13392821) |
| SMS / Call log | Default handler only, apart from a temporary exception for "SMS-based money management" when "there's currently no alternative method" | Money apps use notifications, not SMS | [Play 10208820](https://support.google.com/googleplay/android-developer/answer/10208820) |
| Notification listener | Not on Play's declared-permission list; ≥25 announcer apps are live; no policy text either way | "Paid?" | [Play 9888170](https://support.google.com/googleplay/android-developer/answer/9888170?hl=en) (absence) |
| Android 15 OTP redaction | Untrusted listeners can't read notifications "where an OTP has been detected" | "Paid?" | [Android 15 changes](https://developer.android.com/about/versions/15/behavior-changes-all) |
| Loan apps | "Accessory" loan apps (calculators, guides) may not use READ_CONTACTS, QUERY_ALL_PACKAGES or media permissions | Loan-app shield | [Play 9876821](https://support.google.com/googleplay/android-developer/answer/9876821) |
| Financial features declaration | Every app must file it, including "no financial features" | All money apps | [Play 13849271](https://support.google.com/googleplay/android-developer/answer/13849271) |
| Government info | Unaffiliated apps must show sources and say they don't represent a government | Claim Kit, Migrant file, papers | [Play 9514050](https://support.google.com/googleplay/android-developer/answer/9514050?hl=en) |
| Repetitive content | No "multiple apps with highly similar functionality" | One listing per distinct user and job | [Play 9899034](https://support.google.com/googleplay/android-developer/answer/9899034?hl=en) |
| Health declaration | Required of all apps; medication reminders count | NagAlarm, Care Loop | [Play 14738291](https://support.google.com/googleplay/android-developer/answer/14738291) |
| Contacts policy | Mandatory for apps targeting API 37+ from 27 Jan 2027 | None planned asks for Contacts | [Play 16935362](https://support.google.com/googleplay/android-developer/answer/16935362) |
| Data safety | ML Kit SDKs collect device, app and performance data for diagnostics, so "no data collected" is off the table for ML Kit apps | Claim Kit scans, Driver Meter OCR, LetterLens | [ML Kit disclosure](https://developers.google.com/ml-kit/android-data-disclosure) |
| INTERNET permission | Play Billing's POM pulls `transport-backend-cct`, whose manifest declares INTERNET; AdMob and ML Kit add it too | Brand promise drops "no internet permission" | [billing POM](https://dl.google.com/android/maven2/com/android/billingclient/billing/9.1.0/billing-9.1.0.pom); [COORD note](<../research_notes/Serverless Android app opportunities/round-3/COORD_verification_notes.md>) |
| DPDP (India) | Main duties, including children's data, from 13 May 2027 | Keep Tier A by default | [AZB & Partners](https://www.azbpartners.com/bank/update-indias-digital-personal-data-protection-framework-comes-into-effect/) |
| ML Kit document scanner | Needs 1.7 GB RAM; returns UNSUPPORTED below it | Low-end phones need a camera fallback | [ML Kit](https://developers.google.com/ml-kit/vision/doc-scanner/android) |

## 7. Review samples behind the cards

| App (store, storefront) | Low-star share | Theme count | Window | Source |
|---|---|---|---|---|
| Rapido Captain (Play, IN) | 83/150 | 10 km/distance, 17 plan/recharge (regex) | 15–16 Nov 2026 | R4 |
| PagarBook (Play, IN) | 78/150 | 23 bugs, 15 support, 6 price, 5 data loss | Jun–Nov 2026 | R4 |
| SalaryBox (Play, IN) | 16/150 | ~6 renewal | Sep–Nov 2026 | R4 |
| PagarBook (iOS, IN) | 67 of the latest 100 (42 of the newest 50) | "₹15,000 premium" quote | Aug 2024–Nov 2026 | [feed](https://itunes.apple.com/in/rss/customerreviews/id=1547809321/sortby=mostrecent/json) |
| Splitwise (iOS, IN) | 71/150 | about 30 paywall (keyword hits) | Nov 2025–Nov 2026 | [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=458023433/sortby=mostrecent/json) |
| Qustodio (iOS, US) | 131/150 | 12 bypass, 45 price | Jul 2025–Nov 2026 | [feed](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1501720596/sortby=mostrecent/json) |
| Uber Driver (iOS, IN) | 114/150 | ~24 distance paid vs driven | 2026 | Round 1 note 15 |
| Zero fasting (iOS, US) | 127/150 | about 60–67 subscription (keyword hits) | Apr–Nov 2026 | [feed](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1168348542/sortby=mostrecent/json) |

## 8. Corrections applied from the fact-checks

- **FC1 #3 is overridden** by the [coordinator note](<../research_notes/Serverless Android app opportunities/round-3/COORD_verification_notes.md>): Play Billing does add INTERNET.
- **Betting.** Brazil's ban is written as provisional (MP 1.394, pending Congress). Gamban in India is written as "reportedly unblocked after the July 2026 Delhi HC direction; date unconfirmed".
- **Migrant file.** The barrier is "legal knowledge and documentation", not documentation alone.
- **DPDP.** The date is cited to AZB & Partners.
- **Banks.** "Some banks' security checks may flag" replaces "banks reject Accessibility". The Brazil pilot partners are dropped.
- **Offline attendance rival.** Both figures are shown (Play 10K+; AppGoblin ~32K).
- **"Are You Dead?".** The subscription was planned, not added.
- **Exam forms.** IBPS has 4 images with pixel+KB windows, plus a certificate and a live photo. The NEET bulletin gives two ranges for the same upload (10–200 KB and 50–300 KB).
- **Smaller fixes.**
  - Splitwise: "about 30 of 71".
  - Microsoft Lens: retired Jan–Mar 2026.
  - TRAI 140/1600 rule: cited as reported by PTI.
  - KnownCalls ~200K installs; Easy Call Blocker ~630K.
  - ML Kit translation: "50+ languages".
  - Closed testing: planned per app.
