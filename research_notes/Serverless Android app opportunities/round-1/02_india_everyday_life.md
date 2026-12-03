# India everyday life (non-student): pain points and serverless Android app ideas

Researcher: Round 1, slice 02. Written ~05:05 IST 2026-11-18. Method note up front because it shapes every number below:
- Reddit (WebFetch refuses reddit.com; Reddit mirrors are off-limits), Quora, YouTube comments, Google Trends and Google Play review text were NOT reachable. The shared WebSearch budget (200 calls) ran out mid-run.
- The richest reachable source was **Apple App Store India review feeds** (`itunes.apple.com/in/rss/customerreviews/...`, 50 newest reviews per app, fetched 2026-11-18) plus App Store listing pages and AppGoblin Play stats. So the "own words" evidence is India App Store users (iPhone-skewed, urban), not Play users. Android is 94.84% of India mobile (StatCounter), so this is a proxy only. ASSUMPTION (unverified): the same developers' pricing/paywall/ads behaviour is similar on Play. Caution: it is not always identical (a Truecaller iOS reviewer writes "In android we use it free"; one Daily Spend reviewer asks when an Android version will arrive), so Truecaller and Daily Spend are weak evidence for Android. Medisafe has Android-side support: AppGoblin says users outside the US get a 14-day trial before a subscription is required.
- Samples are "newest 50 reviews", not full histories. Counts like "23 of 50" are for that sample only.

---

## 1. Pain points found

### P1. "Apps that went bad": basic features moved behind a subscription, and users feel their own data is held hostage
The strongest cross-app pattern in the data. Same story in five unrelated apps.
- **Splitwise (India iOS, 50 newest reviews 2026-06-30 to 2026-11-15): 23 of 50 are 1-3 star; about 10 of those are free-tier limit / "pay for basics" / upsell complaints.** Quotes: "now you can’t add more than 4-5 Tx per day if you are free user" (2026-07-30); "Asking to pay for basic features is not going to make your business grow" (2026-07-27); "Moving to Gpay Split, dont want to use split wise due to its fee" (2026-06-30); "they deduct my 999 Rs through PhonePe autopay on 22 July" (billing complaint, 2026-07-22). — [Splitwise India reviews feed](https://itunes.apple.com/in/rss/customerreviews/id=458023433/sortby=mostrecent/json); the change itself dates from Dec 2023: free users capped (reports of 3-5 expenses/day) plus a 10-second cooldown; Pro Rs 149/month or Rs 999/year in India — [ITVoice, 30 Dec 2023](https://www.itvoice.in/splitwise-has-introduced-restrictions-on-the-number-of-free-expenses-users-can-add). Splitwise iOS India listing shows Pro tiers Rs 49-Rs 1,399 — [App Store listing](https://apps.apple.com/in/app/splitwise/id458023433).
- **Splitwise page 2 of the feed (50 more reviews, 2026-02-22 to 2026-06-22): 16 one-star, 3 two-star, 3 three-star (22 low-star); 14 of 50 mention paywall/limit/pro/subscription/ads.** Quotes: "Can’t add more than 4 expenses a day." (1 star); "forcing me to upgrade and no option to skip" (1 star); "Now all it wants is money and premium subscription" (2 star). Combined with page 1: 45 of the latest 100 India iOS reviews (Feb-Nov 2026) are 1-3 star and roughly 24 mention the paywall/limit — [page 2 feed](https://itunes.apple.com/in/rss/customerreviews/page=2/id=458023433/sortby=mostrecent/json) (counts are the fetch tool's tally; approximate).
- **OkCredit (ledger app for shops):** "force me to pay 99/month to access my data" (2026-09-21 per feed) and a second page of OkCredit reviews (2026-09-17 to 2026-10-07: 45 of 50 five-star, 3 low-star: "Nice but many ads", "Joint acoount not working") also has "Mera 10000 dub gya es app me" (Hinglish: lost Rs 10,000 in the app; 2026-09-28, a 5-star text) — [page 2 feed](https://itunes.apple.com/in/rss/customerreviews/page=2/id=1488748286/sortby=mostrecent/json). Also "it lost all my transaction data." (2026-10-07, after an update). — [OkCredit App Store page](https://apps.apple.com/in/app/okcredit-udhar-bahi-khata/id1488748286), [reviews feed](https://itunes.apple.com/in/rss/customerreviews/id=1488748286/sortby=mostrecent/json). Overall OkCredit is rated 4.85 (4,902 ratings) and only 4 of the latest 50 are 1-3 star (8%), so complaints are real but not dominant.
- **Medisafe (pill reminder), India iOS: 9 of 50 low-star; the 4 paywall/billing ones are all Nov 2024-Dec 2025.** Titles/quotes: "Mandatory subscription?" (2025-12-28), "Paywall" (2025-11-02: basic pill tracking now costs money), a long-time user "Sadly removing the app" (2025-12-18), and yearly premium that never activated with no refund (2024-12-01). Earlier reviews praise the free version, so this is a recent shift. — [Medisafe reviews feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=573916946/sortby=mostrecent/json). Android: 6.4M+ installs, 3.81 star, 250K ratings, revenue est. 58% ads / 42% IAP (AppGoblin estimate) — [AppGoblin](https://appgoblin.info/apps/com.medisafe.android.client).
- **Truecaller, India iOS: 30 of 50 are 1-3 star; subscription/premium complaints in 8, paywall in 6.** Titles: "Subscription app pretending to be a free app" (2026-11-09), "Need premium for everything now" (2026-11-13), "After purchasing 1 year subscription still showing ads" (2026-10-29), "Zero privacy" (2026-10-26). — [Truecaller reviews feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=448142450/sortby=mostrecent/json). No explicit "forced login" complaint found.
- **Daily Spend (expense tracker), India iOS: 11 of 50 low-star; 6 about ads, 4 about free-tier caps.** "Very bad for free users" (cap 60 transactions/month, 2024-11-24), "Lot of adds" (an ad on each saved transaction, 2024-10-19), "Despite paid version , advertisement is eating our time" (2024-11-16). — [Daily Spend reviews feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1494517202/sortby=mostrecent/json).
- Intensity: high and recurring for people already using the apps daily (they have data inside, so switching hurts). Frequency: daily/weekly use. This is a positioning pain ("pay once, your data stays yours, free export"), not a single-feature pain.

### P2. Udhar/khata ledger for shopkeepers: the free incumbent is huge but monetised by ads/loans; trust and data-loss fear are the gaps
- Khatabook Android: 101M+ installs, 4.51 star, 592K ratings, updated 2026-11-06, no IAP, revenue est. 100% ads — [AppGoblin](https://appgoblin.info/apps/com.vaibhavkalpe.android.khatabook). Khatabook iOS India: 4.72 star, 126,056 ratings; newest 50 reviews contain 0 one/two-star, 1 three-star ("G"); minor: "Number of time ask for star review", "to delete a customer one has to go deep in menus", a reviewer praising it for giving loans — [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1488204139/sortby=mostrecent/json), [search listing](https://itunes.apple.com/search?term=udhar+khata+bahi&country=in&entity=software&limit=15). So Khatabook users are mostly satisfied: a plain "better ledger" app is hard to differentiate.
- Smaller ledger apps show **login/OTP and data-loss failure**: PhoneKhata (2.2 star, 39 ratings): "Can’t login, unable to access previous data." (11 Sep 2023), "says it's unable to send otp"; 2025-01-07 OTP still failing — [PhoneKhata page](https://apps.apple.com/in/app/phonekhata/id1504538279). Ok Khata: "did not receive OTP last 2 days" (3 star, 2026-06-14), "Dont use this app ." claiming data erased after going offline (1 star, 2026-10-12), "Lost all data after using delete" (2026-01-10) — [Ok Khata feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1475938213/sortby=mostrecent/json). Ok Khata sells Pro Rs 99/mo, Rs 799/yr, Pro Max Rs 299/mo, Rs 2,999/yr and WhatsApp credit packs Rs 99-399 — [App Store](https://apps.apple.com/in/app/ok-khata-udhar-bahi-khata/id1475938213).
- Who: ~13 million kirana/neighbourhood stores (InvestIndia, undated; the "3% tech-enabled in 2018" figure is from the same page) — [InvestIndia](https://www.investindia.gov.in/team-india-blogs/modernization-kirana-stores-india). Share still on paper: unknown (only vendor claims, e.g. [OkCredit blog](https://okcredit.in/blog/reasons-why-digital-accounting-is-getting-popular)).
- Vendor claims of paper-notebook pain (lost notebooks, calculation mistakes, no reminders) are from vendor blogs with no data, e.g. [dev.to post](https://dev.to/yourmdsarfaraj/why-every-small-shop-needs-an-udhar-khata-app-in-2026-4b1f) (links to its own app; unverified). That same page mentions a post titled "Why Small Shopkeepers Still Prefer Notebooks Over Apps": worth finding.
- Intensity: moderate for the app-using segment; the underlying pain (credit given, money not returned) is real but the app market is saturated by free, VC-funded players.

### P3. Splitting expenses with UPI: paywalled Splitwise, no UPI-native free alternative with trust
- See P1 numbers. App Store India search "split expenses upi" returns ten rivals, nearly all new with 0-17 ratings (e.g. Fave UPI by Pine Labs 4.08 / 13 ratings, Ruply 4.76 / 17, Hisaab: Split Bills & UPI 4.78 / 9) — none has broken out — [iTunes search](https://itunes.apple.com/search?term=split+expenses+upi&country=in&entity=software&limit=12). Rivals claim: Split Circle (offline, UPI settle, no account for group members), SplitEasy, Tricount, Splitkaro, Settle Up — all from rivals' own marketing pages and a news roundup; none verified by me. [Search roundup of rival claims](https://tabb-landing.pages.dev/blog/splitwise-alternative) is vendor content, low trust. GPay/PhonePe have a built-in split option (per [Coupl guide](https://coupl.money/blog/best-apps-couples-manage-money-india); availability varies by bank app): one reviewer already says they are "Moving to Gpay Split".
- Splitwise Android: 35.8M installs, 4.26 star, 195K ratings, no ads, revenue 100% IAP (AppGoblin est.) — [AppGoblin](https://appgoblin.info/apps/com.Splitwise.SplitwiseMobile).

### P4. UPI everywhere -> expense chaos; Android-only SMS parsing is the workaround, with trust and breakage problems
- UPI processed about 20.7 billion transactions worth Rs 27.28 lakh crore in Oct 2025; peak day 754M (Oct 18) — [Entrackr](https://entrackr.com/news/upi-hits-all-time-high-of-207-bn-transactions-in-october-10612233), [Business Today](https://www.businesstoday.in/personal-finance/banking/story/upi-hits-record-754-mn-transactions-in-a-single-day-monthly-volume-surges-to-207-bn-in-october-500469-2025-11-01).
- Pains listed by a vendor article (MoonProduct, sells a competing app, no sources for its numbers; and its Oct 2025 UPI figure of 16.6B conflicts with Entrackr's 20.7B, so treat the article as low-trust): merchant names show as UPI handles, P2P transfers mixed with spending, failed-then-refunded payments double counted, "SMS format changes break parsing" — [MoonProduct](https://moonproduct.pages.dev/insights/upi-expense-tracker-india-2026).
- Finny (vendor of a manual tracker, so biased): SMS trackers "request permission to read your entire SMS inbox, which can contain OTPs, personal messages"; "Parsing accuracy also varies by bank and message format"; UPI history is fragmented across apps; iPhone cannot read SMS so this is Android-only; Axio (ex-Walnut, Amazon acquired it in 2025 per Finny) is the best known SMS tracker — [Finny](https://getfinny.app/blog/best-expense-tracker-apps-india-2026).
- Axio Android: 15.4M+ installs, 4.01 star, 267K ratings, no ads, no IAP (AppGoblin) — [AppGoblin](https://appgoblin.info/apps/com.daamitt.walnut.app). Money Manager Android: 23.2M installs, 4.72 star, 469K ratings, revenue est. 60% ads (9 ad SDKs) / 40% IAP — [AppGoblin](https://appgoblin.info/apps/com.realbyteapps.moneymanagerfree); Money Manager India iOS newest 50 have 0 low-star reviews and one asks for automatic logging of payments from a payment app (2026-11-09) — [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=560481810/sortby=mostrecent/json).
- Platform rule: Google Play SMS/Call Log policy lists "SMS-based money management (such as budget tracking)" as an exception category that can use SMS read/receive after Play review and a Permissions Declaration Form; budgeting apps may not share non-financial SMS — [Play policy](https://support.google.com/googleplay/android-developer/answer/10208820). So this is possible but needs approval; the 2026 policy text also says account verification via call log ends 27 Jan 2027 (irrelevant to budgeting).
- Intensity: medium; crowded category.

### P5. Household monthly accounts (doodhwala, newspaper, maid, vegetables): small but real, existing apps broken on sign-up
- Milk Calendar (Greenitco, iOS India): 2.9 star, 71 ratings, description covers milk, newspapers, groceries, maid payments, advances — [App Store](https://apps.apple.com/in/app/milk-calendar/id1301388442). In its newest 31 reviews (2017-2025): 27 are 1-3 star; **16 are sign-up/OTP failures** (keyboard covers verify button / OTP never arrives), 14 of those cite version 2.0.7; others ask for half-litre quantities ("Add feature for half litre milk", 2021-09-16, "It don’t accept floating numbers"), monthly bill report to send to the milk vendor ("we need to send the monthly report to milk vendor", 2025-08-07), 2 about lost history ("whole month records gone", 2018) — [reviews feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1301388442/sortby=mostrecent/json). The app forces phone-OTP sign-up for what is a notebook.
- Android: Milk Diary & Daily Grocery 293K+ installs, 4.58 star, 7.3K ratings, updated 2026-04-09, revenue est. 56% IAP / 44% ads — [AppGoblin](https://appgoblin.info/apps/com.ProDataDoctor.MilkDiary). Milk Diary: Doodh Khata Hisab (supplier-side) ~26K installs, 0 ratings yet — [AppGoblin](https://appgoblin.info/apps/com.milkkhata.diary). So demand exists (hundreds of thousands of installs) with one modest incumbent.
- Supply glut signal: an App Store India search for "maid attendance salary" returns ten apps, nearly all with 0-5 ratings (new 2026 apps), top one ApnaStaff with 50 ratings — [iTunes search](https://itunes.apple.com/search?term=maid+attendance+salary&country=in&entity=software&limit=10). Many people are building this; nobody has broken out.
- Intensity: low-medium per household, very frequent (daily, monthly settlement dispute).

### P6. Shagun / vyavahar (wedding gift) register: real tradition, thin digital supply, seasonal
- Families keep a paper "shagun/vyavahar/nehta" book and consult it later to decide reciprocal amounts (Tribune feature on the "shagun register"; page text did not load for me, so only the search-result summary supports it) — [Tribune](https://m.tribuneindia.com/article/register-your-gifts/697792). Paper-book pains (legibility, loss, search, manual totals, no cross-event history) are from the vendor Nyota's own blog, no external data — [Nyota](https://nyota-web.pages.dev/blog/what-is-a-vyavahar-book/).
- Apps exist, all tiny: App Store India search shows Nyota (4 star, 1 rating), Shagunly (5 star, 5 ratings), Shagun Tracker / Shagun: Gift Tracker (0 ratings) — [iTunes search](https://itunes.apple.com/search?term=shagun+wedding+gift+list&country=in&entity=software&limit=10). Nyota is free on Android and iOS (vendor claim).
- Intensity: low frequency, but emotionally high and has a concrete monetisation moment (weddings, Oct-Feb season is an assumption, not sourced).

### P7. Elderly parents: phones are confusing and they are the scam target; medicine reminders for them lack family loop and medicine names
- HelpAge India 2025: elderly Digital Inclusion Index 50.71 / 100; about 66% find digital tools confusing, 51% fear making mistakes (via Outlook Money) — [Outlook Money](https://www.outlookmoney.com/retirement/senior-living/cybercrime-against-seniors-in-india-why-seniors-need-digital-safety-training-now). Cybercrimes against seniors up 86% 2020-2022 (HelpAge's Kunal Kishore, same article).
- Scam types: digital arrest, KYC/OTP, WhatsApp family-emergency impersonation, fake apps; 60+ population projected 193M by 2031; 45% of seniors say they struggle to spot scams (secondary figures, security vendor Quick Heal) — [Quick Heal, 7 Aug 2025](https://www.quickheal.co.in/knowledge-centre/guarding-our-elders-a-comprehensive-report-on-the-elder-fraud-epidemic-in-india/). A search summary also cited Rajya Sabha figures of 103,488 senior fraud complaints in 2025 (Rs 4,005.12 crore; 4.3% of complaints but ~18% of money lost); I could not open the primary source, so treat as unverified.
- Medicine reminders: Medisafe review "No medicine name on notification bar." (2024-06-14, wants names visible, hard for users with dementia). Another reviewer likes free-text names that suit Indian brand names (2022-03-19) — [Medisafe feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=573916946/sortby=mostrecent/json). A WhatsApp-reminder vendor says apps are hard for 60+ to install/sign into and budget phones lack storage (vendor claims, no sources; its "nearly 60% of Indian patients don't take medications as prescribed" is unsourced) — [TextMyPill](https://textmypill.pages.dev/blog/medication-reminders-india-whatsapp). Pillo (WhatsApp, Hindi) charges Rs 199/month for up to 5 patients per a search summary of its site — a price signal for "family reminder", vendor claim — [Pillo](https://textmypill.pages.dev/).
- Hinglish demand: App Store search "dawai reminder" returns only 0-rating apps (several by developers outside India) — [iTunes search](https://itunes.apple.com/search?term=dawai+reminder&country=in&entity=software&limit=10): a naming/keyword gap, not demand proof.
- Intensity: high for the adult-child caregiver (NRI/metro child with parents in another city); willingness to pay unproven.

### P8. Gig/delivery workers: net-income and fuel tracking; no dedicated India app found
- 7.7M gig/platform workers 2020-21 (NITI Aayog); 12M in FY25 (Economic Survey 2025-26); 23.5M projected 2029-30; about 40% earn below Rs 15,000/month (press attribution to the Survey, not in the PIB release) — [Xflow summary of NITI/Economic Survey](https://www.xflowpay.com/blog/gig-economy-india-statistics) (secondary blog, verify against PIB before citing).
- Fuel is the largest operating cost for delivery partners and a notebook/spreadsheet is the usual method (Shadowfax blog; "Create a simple log in a notebook or a spreadsheet" from a 2025 guide) — [Shadowfax](https://shadowfax.in/blogs/shadowfax-courier-earnings-guide).
- Supply: App Store India search for gig/delivery earnings tracker returns only generic or US apps, all with 0-5 ratings — [iTunes search](https://itunes.apple.com/search?term=delivery+earnings+tracker+gig&country=in&entity=software&limit=10). DhanRakh (gig finance, Android "coming soon") exists as a waitlist — [DhanRakh](https://dhanrakh.pages.dev/blog/gig-worker-finance-app-swiggy-ola-india) (page did not load for me; from search summary).
- No first-person worker quotes found (Reddit/YouTube unreachable). Intensity: unknown; this is a hypothesis-grade pain.

### P9. Women's safety apps: many exist, the pain is reliability, not absence
- Delhi Himmat panic-button app: only 45 of 3,416 complaints were genuine (people tested the button; [Vice](https://www.vice.com/en/article/can-panic-buttons-on-mobile-phones-really-keep-indias-women-safe/), old, via search summary); Jharkhand Shakti app "doesn't work"; an early Bengaluru police app alerted control room on opening; a 2016 review found no Play safety app worked after screen lock or offline (old) — [BOOM Live](https://www.boomlive.in/decode/inside-the-app-that-sends-police-live-video-the-moment-someone-says-help-30260), [Gaon Connection](https://www.gaonconnection.com/english/jharkhand-police-women-safety-police-crime-ncrb-shakti-mobile-app-ranchi-nirbhaya-51287/articleshow/124936731.html) (figures via search summary; pages not opened).
- Apps on App Store India: Shakthi (AP Police) 2.91 star, 104 ratings; others are new with 0-5 ratings — [iTunes search](https://itunes.apple.com/search?term=women+safety+sos&country=in&entity=software&limit=10).
- Play policy: the same policy page lists emergency SMS alerts among exceptions that may be granted (Declaration Form, Play review), so this is not a hard blocker; intents-only is safer. Weak willingness to pay and liability risk; the open gap is reliability (works with screen locked/offline) — [Play policy](https://support.google.com/googleplay/android-developer/answer/10208820).

### P10. Documents/scanning: saturated
- Scanner apps are mature: Adobe Scan 1,099,519 ratings (iOS India), Lufick Document Scanner 138,799, 4.7+ stars; CamScanner Android 582.9M installs worldwide, 4.63 star, 5.1M ratings — [iTunes search](https://itunes.apple.com/search?term=document+scanner+pdf&country=in&entity=software&limit=10), [AppGoblin](https://appgoblin.info/apps/com.intsig.camscanner). The CamScanner watermark complaint recurs on blogs (vendor SEO pages) — [AlternativeTo](https://alternativeto.net/software/camscanner/). I did not verify India availability/ban status. Verdict: low gap.

### P11. Tax season / capital gains: pain probable, evidence thin
- App Store India search for "capital gains tax india calculator" returns no credible India-specific app (all 0-1 ratings) — [iTunes search](https://itunes.apple.com/search?term=capital+gains+tax+india+calculator&country=in&entity=software&limit=10). Money Manager review: used a year, "helped with income tax filing" (2026-11-03). I could not search for ITR/AIS complaints (search budget gone).

### P12. Regulation creating needs: DPDP Rules 2025
- Rules notified 13/14 Nov 2025 (sources differ by one day); notice/consent, security safeguards, 72-hour breach report, children's data (verifiable parental consent) apply 18 months after publication (13 May 2027 per Legal500); no risk threshold on breach notification — [Legal500/Mondaq](https://www.legal500.com/intelligence/india/privacy/a-closer-look-at-the-dpdp-rules-2025), [StoryBoard18](https://www.storyboard18.com/amp/digital/breaking-govt-notifies-final-dpdp-rules-sets-staggered-rollout-with-key-obligations-for-data-fiduciaries-84201.htm). Penalty "up to Rs 250 crore" appeared only as a teaser on that page. No small-entity exemption was found in what I read.
- Implication (inference): on-device apps that never collect user data sidestep most DPDP obligations and can use "your data never leaves your phone" as a trust selling point; apps with Firebase Auth/Firestore become "data fiduciaries" from May 2027 and must handle consent notices, breach reporting and deletion. This is a real cost for Tier B ideas, flag for the report.

---

## 2. Candidate app ideas

Scores 1-5 each: Pain / Reach / Willingness to pay (WTP) / Build speed / Fit with our builder. Initial, based on thin evidence; Round 2 should validate.

**I1. "Mera Khata": no-login, local-first udhar/khata (Tier A)**
- Solution: ledger for shops and households, data only on the phone, encrypted local DB, export to Excel/PDF, backup to the user's own Google Drive file via Storage Access Framework, WhatsApp/SMS reminder via share intents (no API), 20+ Indian languages, one-time paid unlock. Selling line: "no OTP, no account, no 99/month to see your data."
- Why existing fail: Khatabook (101M+) monetises through ads (AppGoblin est.) and loans (one iOS reviewer praises getting loans; login method not verified by me); OkCredit paywall complaint above; PhoneKhata/Ok Khata OTP and data-loss complaints; direct precedents of 'offline' ledgers already exist: Kadai Book claims "100% offline" mode with staff PINs (vendor listing, unverified) — [Kadai Book](https://play.google.com/store/apps/details?id=com.kadaibook.app); KhataBook Offline on iOS India (4.81 star, 54 ratings) — [iTunes search](https://itunes.apple.com/search?term=hisab+kitab&country=in&entity=software&limit=12); LitikAI (offline-first, Google Drive backup; vendor claim) — [LitikAI](https://litikai-1po.pages.dev/blog/how-to-manage-kirana-shop-digitally). So 'offline' alone is not a gap; trust/price/export/language must carry it.
- APIs: Room + SQLCipher, SAF/Drive backup, share intents, Compose; feasibility high. Play: avoid READ_CONTACTS beyond a picker; no SMS permission.
- Regions: India, Pakistan, Bangladesh, Nepal, Africa (udhar-equivalent). 78-language pipeline is a real edge.
- Scores: Pain 3, Reach 5, WTP 3, Build 4, Fit 5. Risk: ultra saturated, backup-loss reputational risk (must make backup visible).

**I2. Split + UPI, free and offline (Tier A; Tier B variant for live shared groups)**
- Solution: split on one phone, share a settlement summary and UPI deep-link/QR per person; no daily caps. Tier B only if groups should sync via Firestore.
- Why existing fail: Splitwise caps and Rs 149/mo or Rs 999/yr (P1); rivals are new and unproven.
- APIs: UPI intent (`upi://pay`), share sheet, Compose; Firestore (Spark) for optional groups.
- Spark estimate for B: not computed; Firestore free tier has daily read/write quotas; I did not verify numbers this round.
- Scores: Pain 4, Reach 4, WTP 3, Build 4, Fit 4.

**I3. "Dawai": pill reminder for parents, Hindi/regional, no subscription (Tier A basic, Tier B for family alerts via FCM)**
- Solution: large-type, medicine-name-in-notification, refill countdown, one-time purchase; family "missed dose" alert via FCM/Firestore (B) or via pre-filled WhatsApp/SMS intent (A).
- Why existing fail: Medisafe paywalled basics 2024-25 (4 iOS reviews, P1); the "no medicine name in notification" complaint rests on a single 2024 iOS review (P7), so treat as a hint only. Medisafe Android 6.4M+ installs shows demand.
- APIs: AlarmManager exact alarms (needs the right Play-approved permission for alarm apps; to verify), foreground/full-screen notifications, boot receiver. OEM battery-killer behaviour on Xiaomi/Oppo/Vivo is a known problem (my background knowledge, not sourced here); Round 2 must verify.
- Play risk: medical/health claims; keep as reminder, not advice.
- Scores: Pain 4, Reach 4, WTP 3, Build 3, Fit 4.

**I4. "Doodh-Hisab": household monthly-accounts calendar (Tier A)**
- Solution: tap-to-mark delivered (home-screen widget), half-litre quantities, price changes mid-month, vendor bill as shareable image/PDF, covers milk, newspaper, maid, vegetable, tiffin. No OTP.
- Why existing fail: Milk Calendar's OTP sign-up broken (16 of 27 low-star reviews), no fractional quantities; Milk Diary has ads/IAP (P5).
- APIs: Glance/AppWidget, Room, PDF via `PdfDocument`, share intents. Very fast to build.
- Scores: Pain 3, Reach 4, WTP 2, Build 5, Fit 5.

**I5. Shagun/Vyavahar book (Tier A)**
- Solution: Munshi mode for fast entry at the event, name search, reciprocity history ("what we gave them last time"), export. Offline.
- Why existing fail: only tiny new apps (<=5 ratings); none proven.
- Scores: Pain 2, Reach 3, WTP 3, Build 5, Fit 4. Niche but sharp in wedding season.

**I6. Gig-rider net-income + fuel ledger (Tier A)**
- Solution: per-shift earnings entry (voice or screenshot-OCR with ML Kit), fuel and maintenance, daily net, weekly goal; Hindi and regional.
- Evidence: 12M gig workers (secondary stat) but no worker quotes; no India-focused app found (App Store only).
- Scores: Pain 3, Reach 3, WTP 2, Build 4, Fit 4. Needs Round 2 evidence (Play listing search, Telegram/WhatsApp worker groups, YouTube comments).

**I7. UPI-notification expense log without SMS permission (Tier A)**
- Solution: NotificationListenerService reads payment-app notifications (GPay/PhonePe/Paytm) rather than SMS, on-device parsing, merchant cleanup, P2P vs spend toggle, monthly summary. Avoids the SMS Permissions Declaration review; but Notification access has its own user-trust and Play data-safety scrutiny (unverified, Round 2).
- Why existing fail: SMS parsers break on format change; broad SMS access distrust (P4); Axio shifts toward loans per Finny (vendor claim).
- Scores: Pain 3, Reach 5, WTP 3, Build 3, Fit 4. Heavily contested.

**I8. Parent-phone "safe mode" companion (Tier A/B)**
- Solution: simplified launcher/home plus scam-prevention nudges (e.g. warning before opening links, "ask family" button, safe-word reminder).
- Evidence strong on pain (P7); weak on feasible, policy-safe design; Accessibility and call-screening APIs are tightly policed by Play (Accessibility policy not checked this round).
- Scores: Pain 4, Reach 4, WTP 3, Build 2, Fit 3.

**I9. Bills/EMI/subscription due-date tracker with UPI autopay awareness (Tier A)**
- Evidence thin: iOS search shows ten tiny apps (0-17 ratings) — [iTunes search](https://itunes.apple.com/search?term=bill+reminder+emi+subscription+tracker&country=in&entity=software&limit=10). Scores: Pain 2, Reach 4, WTP 2, Build 5, Fit 4.

**I10. "Capital gains / ITR helper" offline calculator (Tier A)**
- Pain probable and seasonal; liability and accuracy risk (tax rules change every Budget). Scores: Pain 3, Reach 3, WTP 4, Build 2, Fit 2. Needs Round 2.

**Low priority (not hard drops):** generic document scanner (saturated, free built-ins), generic women-safety SOS (keep, but weak WTP, liability, free government apps; policy is a hurdle not a blocker), Truecaller alternative (requires a server-side number database, not serverless).

---

## 3. Surprising leads

0. **Price signals seen:** a Splitwise reviewer asks for a per-trip plan lasting 7-10 days (2025-04-14); Servana (maid tracker) listed at Rs 49 upfront on App Store India; Loopcut expense tracker Rs 299 one-time Pro; Ok Khata Pro Rs 99/mo or Rs 799/yr. Money Manager reviews also request gold/silver/jewellery tracking and spouse sharing across two devices (a Tier B signal) — [Splitwise App Store](https://apps.apple.com/in/app/splitwise/id458023433), [Money Manager feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=560481810/sortby=mostrecent/json), [iTunes search](https://itunes.apple.com/search?term=bill+reminder+emi+subscription+tracker&country=in&entity=software&limit=10).

1. **Cross-category "data-hostage" paywall wave (Splitwise, OkCredit, Medisafe, Truecaller, Daily Spend, 2023-2026).** One brand promise ("pay once, export anytime, no account") could be reused across multiple Indian utility categories. Round 2: search Play reviews for the same complaints, test "lifetime" price points (Rs 99-299).
2. **2026 supply glut:** App Store India categories like maid tracker, shagun, EMI, gig tracker are filled with brand-new apps with 0-5 ratings (likely AI-assisted solo builds). Differentiation must come from distribution, localisation (78 languages), trust and Play ASO, not features. Suggests also that tiny-category ideas get copied within months.
3. **Tallykhata (Bangladesh) Google Play feedback summary** (Kimola report mentions rising frustration over ads, login errors, backup after updates; the page I tried returned HTTP 410) — pass to the Bangladesh/South Asia researcher. Source summary: [Kimola Khatabook/Tallykhata reports](https://kimola.com/reports/unveil-app-feedback-a-comprehensive-report-google-play-en-gb-156786) (not opened successfully).
4. **DPDP May 2027 deadline** as a sales angle: "no data collected" on-device apps vs Firebase apps that become data fiduciaries. Verify with a lawyer-grade source before using as a claim.
5. **Parent's-city caregiver loop:** adult child + parent medicine reminders with family alert (Pillo Rs 199/month signals WTP). Chase: WhatsApp-intent vs FCM, and Hindi voice reminders.
6. **Khatabook iOS reviewer praising loans** ("jarurat pr loan mil jata hy") shows the incumbent's business model is lending; apps that stay neutral may attract privacy-minded shopkeepers. Unverified hypothesis.
7. **Pakistan/Bangladesh/Nepal/Africa transfer:** udhar/khata and household milk-diary patterns are regional; same app with localisation.

---

## 4. Stats collected

| Stat | Value | Source | Year |
|---|---|---|---|
| UPI monthly transactions | ~20.7 billion, Rs 27.28 lakh crore; peak day 754M (Oct 18) | [Entrackr](https://entrackr.com/news/upi-hits-all-time-high-of-207-bn-transactions-in-october-10612233) | Oct 2025 |
| Android share of mobile OS, India | 94.84% (iOS 5.1%) | [StatCounter](https://gs.statcounter.com/os-market-share/mobile/india) | Oct 2026 |
| Kirana / neighbourhood stores | ~13 million (no year on page; ~2021) | [InvestIndia](https://www.investindia.gov.in/team-india-blogs/modernization-kirana-stores-india) | undated |
| Kiranas tech-enabled | 3% | same | 2018 |
| Gig/platform workforce | 7.7M (2020-21); 12M (FY25); 23.5M projected 2029-30 | [Xflow summarising NITI/Economic Survey](https://www.xflowpay.com/blog/gig-economy-india-statistics) (secondary) | 2022-2026 |
| Gig workers earning < Rs 15,000/mo | ~40% (press attribution to Economic Survey; not in PIB release) | same | FY25 |
| Elderly digital inclusion index | 50.71/100; ~66% find digital tools confusing; 51% fear mistakes | [Outlook Money / HelpAge](https://www.outlookmoney.com/retirement/senior-living/cybercrime-against-seniors-in-india-why-seniors-need-digital-safety-training-now) | 2025 |
| 60+ population | 193 million projected by 2031 | [Quick Heal](https://www.quickheal.co.in/knowledge-centre/guarding-our-elders-a-comprehensive-report-on-the-elder-fraud-epidemic-in-india/) (secondary) | 2025 |
| Senior fraud complaints 2025 | 103,488; Rs 4,005.12 crore; ~18% of money lost (UNVERIFIED, search summary only) | not opened | 2025 |
| Khatabook Android | 101M+ installs, 4.51 star, 592K ratings, ads 100% of est. revenue | [AppGoblin](https://appgoblin.info/apps/com.vaibhavkalpe.android.khatabook) | Nov 2026 |
| Khatabook iOS India | 4.72 star, 126,056 ratings | [iTunes search](https://itunes.apple.com/search?term=udhar+khata+bahi&country=in&entity=software&limit=15) | Nov 2026 |
| OkCredit iOS India | 4.85 star, 4,902 ratings; 4/50 recent reviews 1-3 star | [feed](https://itunes.apple.com/in/rss/customerreviews/id=1488748286/sortby=mostrecent/json) | Nov 2026 |
| Ok Khata pricing | Pro Rs 99/mo, Rs 799/yr; Pro Max Rs 299/mo, Rs 2,999/yr | [App Store](https://apps.apple.com/in/app/ok-khata-udhar-bahi-khata/id1475938213) | 2026 |
| Splitwise Android | 35.8M installs, 4.26 star, 195K ratings, IAP only | [AppGoblin](https://appgoblin.info/apps/com.Splitwise.SplitwiseMobile) | Nov 2026 |
| Splitwise India pricing | Pro Rs 149/mo, Rs 999/yr (Dec 2023); iOS tiers Rs 49-Rs 1,399 | [ITVoice](https://www.itvoice.in/splitwise-has-introduced-restrictions-on-the-number-of-free-expenses-users-can-add), [App Store](https://apps.apple.com/in/app/splitwise/id458023433) | 2023-2026 |
| Splitwise India iOS recent reviews | page 1: 23/50 low-star, ~10 limits/paywall; page 2 (Feb-Jun 2026): 22/50 low-star, 14/50 mention paywall/ads | [feed](https://itunes.apple.com/in/rss/customerreviews/id=458023433/sortby=mostrecent/json) | 2026 |
| Axio (ex-Walnut) Android | 15.4M+ installs, 4.01 star, 267K ratings, no ads/IAP | [AppGoblin](https://appgoblin.info/apps/com.daamitt.walnut.app) | Jul 2026 |
| Money Manager Android | 23.2M installs, 4.72 star, 469K ratings, 40% IAP / 60% ads | [AppGoblin](https://appgoblin.info/apps/com.realbyteapps.moneymanagerfree) | Nov 2026 |
| Medisafe Android | 6.4M+ installs, 3.81 star, 250K ratings, 42% IAP / 58% ads | [AppGoblin](https://appgoblin.info/apps/com.medisafe.android.client) | Sep 2026 |
| Medisafe India iOS recent reviews | 9/50 low-star; 4 on paywall/billing (Nov 2024-Dec 2025) | [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=573916946/sortby=mostrecent/json) | 2024-2025 |
| Truecaller India iOS recent reviews | 30/50 low-star; 8 subscription, 6 paywall | [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=448142450/sortby=mostrecent/json) | Oct-Nov 2026 |
| Daily Spend India iOS recent reviews | 11/50 low-star; 6 ads, 4 caps/paywall | [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1494517202/sortby=mostrecent/json) | 2024-2026 |
| Milk Diary & Daily Grocery Android | 293K+ installs, 4.58 star, 7.3K ratings | [AppGoblin](https://appgoblin.info/apps/com.ProDataDoctor.MilkDiary) | Apr 2026 |
| Milk Calendar iOS India | 2.9 star, 71 ratings; 16 of 27 low-star reviews = sign-up/OTP failure | [App Store](https://apps.apple.com/in/app/milk-calendar/id1301388442), [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1301388442/sortby=mostrecent/json) | 2017-2025 |
| CamScanner Android | 582.9M installs, 4.63 star, 5.1M ratings (global) | [AppGoblin](https://appgoblin.info/apps/com.intsig.camscanner) | Nov 2026 |
| Adobe Scan iOS India | 4.77 star, 1,099,519 ratings | [iTunes search](https://itunes.apple.com/search?term=document+scanner+pdf&country=in&entity=software&limit=10) | 2026 |
| DPDP Rules timeline | notified 13/14 Nov 2025; main duties ~13 May 2027; breach report 72h; parental consent for children | [Legal500](https://www.legal500.com/intelligence/india/privacy/a-closer-look-at-the-dpdp-rules-2025) | 2025-2027 |
| Play SMS policy | "SMS-based money management (budget tracking)" allowed as exception via Declaration Form | [Play policy](https://support.google.com/googleplay/android-developer/answer/10208820) | 2026 |

Source quality notes: AppGoblin figures are third-party estimates (revenue split especially). App Store reviews are the newest 50 per app on 2026-11-18 and are not full histories; rating text sometimes conflicts with star count (several 5-star reviews describe bugs).

---

## 5. Sources searched and gaps

Reached and used: Apple App Store India review RSS feeds and listings (OkCredit, Ok Khata, PhoneKhata, Splitwise, Medisafe, Truecaller, Daily Spend, Money Manager, Milk Calendar, Khatabook), iTunes search listings for Hindi/Hinglish keywords (hisab kitab, udhar khata, dawai reminder, mandi bhav, shagun, maid, gig earnings, EMI, scanner, women safety, capital gains), AppGoblin Play stats, Entrackr, ITVoice, Outlook Money, Quick Heal, Legal500, Google Play SMS policy page, InvestIndia, Xflow, StatCounter, vendor blogs (clearly flagged).

Not reached / gaps:
- **Reddit** (r/india, r/IndiaInvestments, r/personalfinanceindia, r/bangalore): WebFetch blocked; mirror attempt failed; no first-person Reddit quotes obtained. One r/IndiaInvestments thread (Dec 2023, "how do you track your finances", a GnuCash-plus-phone-app-for-cash setup) surfaced in search but could not be opened — [thread mirror link from search](https://lr.ggtyler.dev/r/IndiaInvestments/comments/18bgshh/hey_rindiainvestments_how_do_you_track_you).
- **Quora, YouTube comments, Twitter/X, LinkedIn:** not reached.
- **Google Trends / Play autocomplete for Hindi/Hinglish queries ("hisab kitab app", "udhar khata app", "dawai yaad dilane wala app"):** not reachable; no demand numbers. Only proxy: App Store keyword search results (many 0-rating results for "dawai reminder", ten ledger apps for "hisab kitab").
- **Google Play listing pages and Play review text:** pages return navigation only to WebFetch. All Play numbers are AppGoblin estimates; Play-specific low-star counts are unknown.
- **Shared WebSearch budget exhausted** after ~25 searches; unanswered: ITR/AIS pain, farmers' app complaints with data, kirana paper-khata share, children's-data DPDP implications for small apps, households' grocery/budget habits (homemaker personas), elderly launcher/Quora threads, gig-worker first-person quotes, DigiLocker gaps, regional-language input pain, festival-season needs.
- DigiLocker stats (digilocker.gov.in and PIB returned 403), NPCI UPI stats page (no data on page), India smartphone user counts, data costs: not collected.
- Firebase Spark limits for the Tier B variants: not researched in this slice (assumed covered by the platform researcher).
- Dates: the OkCredit "21 Sept" review resolved to 2026-09-21 via the feed; some App Store listing-page reviews show no year, so recency is uncertain there. AppGoblin keyword pages (e.g. /apps/<package>/keywords) not tried; possible Play-side Hinglish keyword signal for Round 2.
