# T1 — Migrant evidence ledger + Gulf document vault (L13 + L04)

Round 2 deep dive, 2026-11-18 (IST). WebSearch was working tonight, so most facts come from search plus a direct fetch. Facts drawn only from a search summary are marked **(snippet)**. App Store figures came from the iTunes Search API, fetched live tonight. Play install counts could only be read for Absher: appgoblin search sits behind a paywall and AppBrain is behind Cloudflare.

---

## 1. Verdict snapshot

**Ledger half (L13): KEEP, and pivot so the export *feeds the new government upload portals*.** Nepal (DoFE, Jul 2026) and Bangladesh (BMET, Jul 2026) both launched online complaint portals that ask for uploaded evidence. An IPA pilot project page (Nepal, 2025–27) says only 23% of defrauded households file, and blames "documentation". I found no app that logs payments and promises. The real risk is distribution, not the build: the closest NGO app (Just Good Work, which in 2023 stored receipt photos) had ~9,000 downloads despite UK and US grants.

**Vault half (L04-Gulf): DOWNGRADE as a standalone; fold it in as a module.** **Muddah: Iqama & Doc Expiry** (iOS Jul 2026; Android 8.0+ per the developer's site, but the SA App Store page doesn't mention Android and I couldn't find a Play listing) already ships an offline vault with Umm al-Qura + Gregorian dates, iqama/Emirates ID presets, staged reminders, photos, a lock and a one-time Pro. That kills the Round 1 claim of "no Gulf-specific app". The gap left is **migrant-home languages** (Nepali, Bangla, Tagalog, Sinhala, Malayalam, Indonesian; Muddah has EN/AR/JA/HI/UR only) and **worker-centric framing**: the contract, OEC and broker side, against Muddah's household/sponsor side.

**Combined product: "Migrant Pocket File".** It is one offline app: a ledger of broker payments and promises, a document vault with Hijri-aware expiry, and a PDF bundle shaped for DoFE, BMET or DMW. Distribution would run through NGOs.

---

## 2. Demand evidence (independent kinds)

| # | Kind | Evidence | Source (year) |
|---|---|---|---|
| D1 | Official survey: fees are widespread | Nepal NSO/ILO first national recruitment-cost survey: "nearly two-thirds incurred recruitment-related costs"; average 3.3 months' earnings to recover (women ~4.5); "Workers recruited through unregistered brokers experienced the highest recruitment costs" | [ILO, 13 Jul 2026](https://www.ilo.org/resource/news/new-national-survey-reveals-high-recruitment-costs-continue-burden-nepali) (fetched) |
| D2 | Research: low filing rates, with documentation as the barrier | "8 percent of migrant households have experienced fraud from a recruiter"; "only 23 percent of defrauded households have filed formal complaints"; low filing is attributed to "a complex case system that requires legal knowledge and documentation". IPA RCT runs 2025–27 with ~1,130 people; implementer People Forum for Human Rights; research partner CESLAM | [IPA project page](https://poverty-action.org/increasing-legal-access-migrant-victims-fraud-evidence-nepal) (fetched; results due 2027) |
| D3 | Regulator statement | Nepal DoFE director: more victims are cheated by individual brokers than by licensed firms; cash payments, fake identities and temporary numbers; "many victims lack evidence" | [Republica via CESLAM, May 2026](https://ceslam.org/?p=31378) (Round 1, fetched) |
| D4 | Government complaint volumes (the evidence funnel) | Nepal: **608 new foreign-employment cases registered online in one month (Shrawan 2083 ≈ Jul–Aug 2026)** via ujuri.dofe.gov.np; DoFE "resolved 76%" and recovered over Rs 80M (headline) — **(snippet; ekantipur returned 403)** [ekantipur, 21 Aug 2026](https://ekantipur.com/business/2026/08/21/en/department-of-foreign-employment-resolves-76-percent-of-complaints-in-shrawan-recovers-over-rs-80-million-in-compensation-20-15.html). Bangladesh: BMET "settled 500 complaints manually" and secured Tk 100M in compensation in 2025; a separate TBS headline cites a record 2,054 complaints resolved (snippet) | [Prothom Alo, 30 Jul 2026](https://en.prothomalo.com/amp/story/bangladesh/tf29nqrz54) (fetched) |
| D5 | Search demand phrasing (Google suggest, gl=sa) | "iqama expiry" → 10 suggestions: *check, check huroob, check without login, check without absher, date check, check 2026, check absher, check mol*. "iqama renewal fine" → *late iqama renewal fine, renewal delay fine, late fee*. "ofw contract verification" → *online, requirements, saudi arabia, dubai, abu dhabi, qatar*. "dofe complaint" → *dofe complaint nepal, complaint dofe gov np*. "manpower fraud complaint" → **0** suggestions. Users mostly search to **check** a status, not to set a **reminder** | [suggest endpoint](https://suggestqueries.google.com/complete/search?client=firefox&q=iqama%20expiry&hl=en&gl=sa) (fetched 2026-11-18) |
| D6 | Reviews of the incumbent government migrant app | OWWA Mobile App (PH, iOS): **1.62★ from 86 ratings**. Latest 46 reviews: **41 one-star, 1 two-star, 2 four-star, 2 five-star**. Complaints: "wrong PIN / no reset" (~15 reviews), "always under maintenance", "Hard to upload documents … EOC at passport laging nalabas error", "Internet Connection Error". Shows that a login-first, online-only government app fails OFWs | [iTunes RSS](https://itunes.apple.com/ph/rss/customerreviews/page=1/id=6752315497/sortby=mostrecent/json) (fetched 2026-11-18) |
| D7 | NGO practitioner voice | Our Journey (Malaysia) director: missing payslips and documents make it hard to challenge employers — "When I request such documents, it is because [we want] evidence" | [The Edge Malaysia, Mar 2023](https://theedgemalaysia.com/node/659516) (fetched; older) |
| D8 | Paper-heavy, fine-backed deadlines (vault side) | Iqama late renewal: SAR 500, then SAR 1,000, then a fine plus possible deportation; dates are Hijri | [Wego](https://blog.wego.com/iqama-fine/), [Gulf News](https://gulfnews.com/world/gulf/saudi/saudi-arabia-up-to-sr1000-fine-for-delaying-id-renewal-these-are-the-conditions-for-renewal-1.103900733) (Round 1, secondary) |

Counter-evidence:
- A KAUST page says MOI e-services registration enables "SMS notification of approaching expiration dates of: National ID/Iqama, Passport, Exit/Re-entry Visa…" ([KAUST Lens, undated and looks old](https://thelens.kaust.edu.sa/amp/?p=6337), snippet). If MOI still sends these SMS, the Saudi reminder pain is partly solved for registered users.
- Big employers reportedly run HR alarms on iqama expiry (snippet, [connectresources](https://connectresources.ae/guides/iqama-status-check-ksa/)).

---

## 3. The four T1 questions, answered

### Q1. NGO distribution partners
**Takeaway:** Distribution partners exist in every corridor, but the Round 1 data on the named ones is mostly 2016–2024. The best current lead in Nepal is **People Forum for Human Rights + CESLAM**, which run the 2025–27 paralegal RCT that targets case filing.

- **Nepal**
  - **Pourakhi**, founded 2003 by women returnees. It has collected >1,700 case studies, runs a shelter (since 2009), a paralegal department and a 24h information booth at Tribhuvan airport, and is a partner of UN Women and Helvetas. [GAATW](https://gaatw.org/asia/nepal/1030-pourakhi-nepal), [Helvetas](https://www.helvetasusa.org/en/who-we-are/follow-us/multimedia-stories/nepal-hoping-for-a-better-life) (snippets, 2016–19; current status unverified).
  - **Migrant Resource Centres (MRCs)** under SaMi (Swiss SDC + Helvetas + MoLESS). MRCs operate in **38 of 77 districts** and served 108,803 people (25.3% women) ([swissinfo](https://www.swissinfo.ch/eng/swiss-help-for-nepalese-migrant-workers-is-at-a-crossroads/48905804), [Helvetas blog](https://www.helvetas.org/en/nepal/who-we-are/follow-us/blog/Migrant%20Resource%20Centers-%20Restoring%20Hope%2C%20Preventing%20Fraud), snippets). One 2023 case study says ">60 MRCs/sub-MRCs set up by local governments". SaMi paralegal support reached **2,179 people in 2020–21** ([SDC case study](https://www.eda.admin.ch/content/dam/countries/countries-content/nepal/en/case-studies_2022/771_LalKoli_CaseStudy_MRC_06.01.21.pdf), snippet). MRCs were **handed over to government** and sit outside passport offices ([Biometric Update, Oct 2023](https://www.biometricupdate.com/202310/nepals-takeover-of-migrant-resource-centres-highlights-digital-transformation-challenge), snippet). A partnership would now mean local government, not an NGO.
  - **People Forum for Human Rights** (implementer) and **CESLAM** (research) run the paralegal case-filing pilot ([IPA](https://poverty-action.org/increasing-legal-access-migrant-victims-fraud-evidence-nepal), fetched). **Pravasi Nepali Coordination Committee** provides paralegal and rescue services (snippet, same search).
  - **The Asia Foundation / Shuvayatra**: the "largest and most widely used online platform for Nepali migrant workers" since 2017. Its content also runs in a partner news app with ">800,000 daily users" ([TAF](https://asiafoundation.org/?p=54319), snippet, undated). This is a content and co-distribution channel.
- **Bangladesh:** BMET's new online complaint module sits inside the Overseas Employment Platform. **RMMRU** (Prof. Tasneem Siddiqui) is quoted backing it ([Prothom Alo, Jul 2026](https://en.prothomalo.com/amp/story/bangladesh/tf29nqrz54)). OKUP, BRAC Migration and WARBE are known from memory only, **unverified tonight**.
- **Philippines / Hong Kong:** Migrante International campaigns on illegal-recruitment victims ([media release](https://migranteinternational.org/illegal-recruitment-scam-victims-troop-to-dmw-nbi-to-seek-justice/), snippet). HK groups (Mission for Migrant Workers, HELP for Domestic Workers, PathFinders) are from memory, **unverified**.
- **Multi-corridor:** Our Journey + 50 EIGHT (Just Good Work), funded by UK government and US DoL grants ([Edge](https://theedgemalaysia.com/node/659516)). JGW now covers **Nepal, Bangladesh, India and others → Qatar, UAE, Saudi and Malaysia** in 17 languages incl. Nepali and Bengali ([App Store description](https://apps.apple.com/app/id1526200732), fetched 2026-11-18). This is the strongest *content/integration* partner: JGW tells workers what fees are legal, and this app records what they actually paid.

### Q2. DMW / DoFE / BMET complaint formats
**Takeaway:** All three now take online complaints with **attachments**. None publishes a machine-readable schema I could fetch. The app should export (a) a chronological statement, (b) a payment table and (c) numbered attachments, the shape a sworn complaint-affidavit or upload form wants. It must not claim any legal format.

- **Nepal DoFE:** an online complaint portal ("Ujuri", launched by Minister Ramji Yadav, July 2026). "Complaints can be registered by uploading the necessary evidence". The complainant gets a registration number by SMS and email and can track status online. The portal is linked to Nepal Police by API ([Ratopati, 21 Jul 2026](https://english.ratopati.com/story/71178/online-complaint-system-launched-for-victims-of-foreign-employment-ending-the-obligation-to-travel-to-kathmandu); fetched, **AI-translated and single-source; no URL or field list given**). The portal URL ujuri.dofe.gov.np comes from an ekantipur snippet only. A law-firm guide lists the evidence to attach: "receipts, contracts, chat screenshots, passport copies" plus a Nepali complaint letter and citizenship document ([nepallegalfirm, 2025](https://nepallegalfirm.pages.dev/articles/foreign-employment-fraud-complaint-dofe-nepal-2025), snippet; describes the older in-person process). History: a 2014 government report found complaints handled "without following standard operation procedures" ([CESLAM 2014](https://ceslam.org/news/no-standard-procedures-for-handling-complaints-of-migrant-workers-govt-report), fetched).
- **Bangladesh BMET:** a 2026 online module lets migrants and families "upload supporting documents", track progress and get notifications. Common allegation: "fraud by recruiters who collect money without sending workers abroad" ([Prothom Alo, 30 Jul 2026](https://en.prothomalo.com/amp/story/bangladesh/tf29nqrz54), fetched; no URL or field list).
- **Philippines DMW:** the complaint is a sworn **Complaint-Affidavit** covering the who, what, when, where and how, and must be specific about promises and money. Accepted proof of payment includes official receipts, bank slips, GCash/e-wallet records, remittance receipts and **handwritten acknowledgments**. One source cites the Supreme Court holding that receipts are not indispensable if testimony is credible. Filing is free; agencies can be verified via the DMW app or hotline 1348. **Sources conflict** on the portal (complaints.dmw.gov.ph vs an "e-Case" portal from 2024 vs an Adjudication Office window), on the form number (AO-01 vs DMW-AB Form 1) and on the venue (DMW Adjudication vs DOJ/prosecutor for unlicensed recruiters). All of this is law-firm commentary ([respicio.ph](https://www.respicio.ph/commentaries/steps-to-file-a-complaint-for-illegal-recruitment-with-the-dmw-or-poea), [lawyer-philippines.com](https://www.lawyer-philippines.com/articles/poea-vs-dmw-where-to-file-complaints-on-overseas-recruitment-agencies), snippets). **No official DMW page was retrieved.**

### Q3. Saudi OFW online contract verification status
**Takeaway:** Online verification (OECVS, run by DataFlow) was **announced for MWO Jeddah-covered workers from 10 May 2026**, with in-person MWO and new VFS centres staying available. **Go-live in Saudi is unconfirmed** by any primary source I could fetch.

- Wego guide (last updated 6 May 2026): the system is "rolling out to Saudi Arabia in 2026", "expected to begin through MWO Jeddah-covered workers from 10 May 2026", and "in-person process … expected to remain available". Fees are SAR 40 for verification plus SAR 94 for OWWA if expired, **cash**. The household-worker document list is the POEA standard contract with a Chamber of Commerce stamp, passport (≥6 months), iqama, employer ID, exit/re-entry visa and ticket. Skilled workers need a Qiwa or company contract. "Without a verified contract, DMW will not release your OEC" ([Wego](https://blog.wego.com/saudi-arabia-contract-verification/), fetched; commercial blog).
- Snippets: "OFWs under MWO Jeddah to get online contract verification access starting May 10" ([Global Filipino Magazine](https://theglobalfilipinomagazine.com/?p=67300), 403 on fetch). **VFS Global centres in Riyadh, Dammam and Jeddah** (with DBP Data Center): book and pay online at [services.vfsglobal.com/sau/en/ofw](https://services.vfsglobal.com/sau/en/ofw/), then submit documents **in person** (walk-ins accepted), open Sun–Thu 9–17. The OEC and verified contract arrive by email. Expected volume is **~34,500 applicants/year**. The press release never mentions OECVS or a fully online option ([Zawya press release, 2026, undated](https://www.zawya.com/en/press-release/companies-news/filipinos-in-ksa-gain-easier-access-to-contract-verification-with-new-vfs-global-centres-in-three-cities-v0j6vyny), fetched). **Sources conflict:** VFS (online booking plus in-person submission) is confirmed, while fully online OECVS for Saudi is announced (Wego, GFM headline, an unnamed snippet) but unconfirmed by a primary source as of Nov 2026. The Dubai pilot launched with a cap of 200 OFWs/day ([GFM](https://theglobalfilipinomagazine.com/?p=44618), snippet headline). An **unnamed article in a search summary** said a 9 Jan 2026 agreement took OECVS global, put Saudi Arabia in the first wave, had Hong Kong go live on 30 Apr 2026, and described an online DataFlow route for Saudi workers. That is unverified. The DataFlow portal [dmw.dataflowgroup.com](https://dmw.dataflowgroup.com) (fetched) is live, has email/OTP sign-up and "Apply online for Services", but lists **no countries or MWOs**.
- **Musaned** (the Saudi side, for domestic workers) is a separate check done with the employer ID and the worker's date of birth ([respicio](https://www.respicio.ph/commentaries/how-to-check-and-verify-the-status-of-musaned-contracts-for-ofws), snippet).
- **Product implication:** a static "Contract verification pack" checklist per corridor (docs, fees, cash, Chamber stamp) is cheap, high-value content. It must link out, never submit.

### Q4. Any existing app?
**Takeaway:** **No app found that ledgers broker payments and promises** for South/Southeast Asian migrants. The adjacent spaces are crowded: information apps (government and NGO), one indie OFW remittance logbook, and on the vault side a direct Gulf competitor (Muddah). The closest research artefact is a hackathon prototype (UpahKit) that explicitly declines to treat a log as "verified proof" ([Devpost](https://devpost.com/software/upahkit), snippet).

---

## 4. Competitors verified

Ratings are **App Store** figures from the iTunes Search API (2026-11-18), not Play installs. "Weakness" is drawn from reviews where they exist; otherwise it is **inferred from the description**.

| App | Store link | Installs / ratings | Rating | Price model | Account? | Last update | Biggest weakness |
|---|---|---|---|---|---|---|---|
| **Muddah: Iqama & Doc Expiry** (YANGLI CHEN / freetokyolabs) | [iOS id6790558814](https://apps.apple.com/app/id6790558814); Android "8.0+" per [site](https://freetokyolabs.com/muddah/) (Play listing not found) | iOS 0 ratings; Play installs unknown | – | Free (5 docs, 2 family members, 2 reminder stages) + one-time **Muddah Pro SAR 39.99** (multi-page scan, OCR expiry, checklists, JSON export) ([App Store SA](https://apps.apple.com/sa/app/id6790558814), fetched) | No | 2026-10-22 (first release 2026-07-14) | Inferred: languages are EN/AR/JA/HI/UR only, with no Nepali, Bangla, Tagalog or Malayalam; household/sponsor framing; no broker ledger and no complaint export |
| Document Expiry (SPARC Solutions, UAE) | [iOS id1643313779](https://apps.apple.com/app/id1643313779) | 21 ratings (AE), 6 (SA) | 4.71 | Free | iCloud sync | 2026-09-10 | Inferred: generic, no Hijri |
| Document Expiry Reminder (MO NOUR) | [iOS id6756968613](https://apps.apple.com/app/id6756968613) | 10 | 5.0 | Free | ? | 2026-07-07 | Inferred: generic |
| Absher (MOI, official) | [Play sa.gov.moi](https://appgoblin.info/apps/sa.gov.moi) | Play **331K ratings** (appgoblin); iOS 121,845 | iOS 4.75 | Free | Yes (Nafath) | 2026-11-07 | Official status lookup; I found no documented proactive reminder in Absher ([search, 2026](https://www.middleeastbriefing.com/news/how-to-check-iqama-validity-in-saudi-arabia/)). Saudi only; no home-country documents |
| HaMi – Happy Migration (K-HaMi / NITC Nepal, KOICA-funded) | [iOS id6746324346](https://apps.apple.com/app/id6746324346) | iOS 0 ratings; Play **1K–10K** per AppBrain (snippet) | – | Free | ? | 2026-11-05 | Inferred: information, skills and Q&A; no ledger or vault |
| Baideshik Rojgar (Sajha Sabal Media, NP) | [iOS id1565707258](https://apps.apple.com/app/id1565707258) | iOS 2,930 | 4.46 | Free, ads? | No (guest) | 2026-10-10 | Inferred: jobs, DoFE notices and radio; no personal record. **Shows demand: about 3K iOS ratings from a Nepali migrant audience** |
| Shuvayatra (The Asia Foundation) | Play only (package not resolved) | unknown | – | Free | ? | ? | Inferred: information and courses |
| JGW: Just Good Work (50 EIGHT / Our Journey) | [iOS id1526200732](https://apps.apple.com/app/id1526200732) | ~9,000 downloads, ~5,000 users (2023, [Edge](https://theedgemalaysia.com/node/659516)); iOS 0 ratings | – | Free, grant-funded | No (age + sector only) | 2026-10-11 | In 2023 it had receipt and job-offer photo storage plus voice reporting *to the NGO* (Edge). The 2026 store description lists only information (offline, 17 languages incl. Nepali and Bengali; corridors to Qatar, UAE, Saudi) and no document storage. Weakness inferred: no personal payment/promise ledger or export; low reach despite grants |
| OFW PadaLog (indie) | [iOS id6751030093](https://apps.apple.com/app/id6751030093) | 3 | 5.0 | Free | No, offline | 2026-06-13 | Remittance log only; shows the "offline, no login, OFW" positioning already appeals to indie devs |
| Golden Dreams (Issara Institute; Myanmar/Cambodia/Thai) | Play (package not resolved) | "71,000+ job seekers, migrant workers and survivors" ([MIT Solve](https://solve.mit.edu/solutions/91793), snippet, NGO-reported) | – | Free, donor-funded | ? | 2.0 in 2021; 2026 status unverified | Yelp-style ratings of recruiters and employers, forums, job marketplace, anonymous reporting ([US DoL ILAB](https://www.dol.gov/agencies/ilab/comply-chain/steps-to-a-social-compliance-system/step-5-monitor-compliance/technology-based-feedback-mechanisms), snippet). Inferred: collective reviews, not a *personal* evidence record; SEA corridors only |
| Ami Probashi (Bangladesh, private + Ministry) | Play (package not resolved) | "55 lakh" users and 4.9M BMET registrations (TBS, snippets) | – | Free | Yes | **Reported offline since 19 Apr** when its agreement lapsed, stranding >2,100 applicants ([Daily Star](https://images.thedailystar.net/news/bangladesh/news/migrants-stranded-ami-probashi-app-goes-offline-3883371), snippet, year not shown) | Clearance/registration service, not a personal record; shows the risk of relying on government-contract apps |
| Shramsansar (Nepal MoFA) | not resolved | unknown | – | Free | ? | Launched Jun 2025 alongside HaMi ([search summary](https://english.headlinenepal.com/details/43288)) | Unknown features |
| Analogues in other corridors: VERI Mi (NZ, records hours and pay), WorkerSG (SG, salary checker, certificate reminders, scam alerts) | [iTunes search](https://itunes.apple.com/search?term=migrant%20worker&country=np&entity=software&limit=15) | 0 ratings each | – | Free | ? | 2026 | Shows that indie "worker records" apps are appearing in 2026 but not yet for South Asia → Gulf |
| OWWA Mobile App (PH govt) | [iOS id6752315497](https://apps.apple.com/app/id6752315497) | 86 | **1.62** | Free | Yes | 2026-09-15 | PIN and login failures, document upload errors, downtime (41 of 46 recent reviews are 1★) |
| Web: hijri-calendars.com iqama reminder / expiry calculator | [web](https://hijri-calendars.com/iqama-renewal-reminder.php?lang=en) | – | – | Free | No | – | A web tool, not a notifying app |

Coverage caveat: the ledger search covered the **web and the App Store only**; **Google Play itself could not be searched** (appgoblin paywalled, AppBrain behind Cloudflare). Searches that found nothing: "app for migrant workers to log recruitment fees" (WebSearch, no such app); iTunes `migrant worker` (np), `OFW` (ph), `iqama` (sa), `probashi` (bd: 0 results) and `Shuvayatra` (np: 0 iOS results). dmw.gov.ph returned a loading error, so no official DMW complaint page was obtained. **Gap rule:** a competitor search was run and found nothing for the ledger, so L13 gap = 4. For the Gulf vault a direct competitor was found, so L04 gap drops.

---

## 5. Feasibility (Tier A, fully offline, no backend)

- **Storage:** Room (SQLCipher or Jetpack Security encrypted DB) plus app-private files for attachments. Re-encrypt attachments with a Keystore-backed key. Biometric/PIN lock via `BiometricPrompt`.
- **Attachments:** the Android Photo Picker (`PickVisualMedia`) needs **no storage permission** ([developer.android.com](https://developer.android.com/training/data-storage/shared/photopicker), not re-fetched tonight). Camera capture via `TakePicture` contract, which needs no CAMERA permission when using the intent. Documents via SAF `OpenDocument` for PDFs and WhatsApp exports. Share-target intent filter to "Save to ledger" from WhatsApp or the gallery (key UX: brokers send promises on WhatsApp).
- **Voice notes:** `MediaRecorder` + `RECORD_AUDIO` runtime permission, used only while the user records. Alternatively, accept shared audio files with no permission at all.
- **Hijri:** `android.icu.util.IslamicCalendar` with `CalculationType.ISLAMIC_UMALQURA`, **API 24+** ([developer.android.com](https://developer.android.com/reference/android/icu/util/IslamicCalendar.CalculationType), fetched). minSdk 24 covers practically all active devices; Round 1 did not verify exact device share.
- **Reminders:** WorkManager daily check plus `AlarmManager.setWindow` (inexact). No exact-alarm permission is needed for 90/30/7-day nudges. Add OEM battery-whitelisting onboarding (Xiaomi/Oppo/Vivo), the same problem FeedBlock's overlay engine faces.
- **OCR of expiry dates:** ML Kit on-device text recognition (bundled model, offline). Latin script at v1; Arabic MRZ/iqama numbers are mostly Latin digits.
- **Export:** `PdfDocument` (framework) to build a bundle: cover statement → chronological timeline (date, amount, currency, payee, method, witness) → promised vs actual terms table → numbered attachments with SHA-256 hash and capture timestamp → appendix. Share via `ACTION_SEND` to WhatsApp or email, or save via SAF so the user can upload it to the DoFE, BMET or DMW portal.
- **Phone loss or confiscation (a must for v1):** a passport-holding employer or broker may take the phone. v1 needs (a) an encrypted backup file (`.zip` + passphrase) via SAF to Drive or USB, and (b) "send copy to trusted family member" (PDF over WhatsApp). With no backend, this is the substitute for cloud sync.
- **Timestamps are self-asserted.** Do not claim legal admissibility. Hash plus device time only shows that the record was made *before export*. Copy UpahKit's caveat ([Devpost](https://devpost.com/software/upahkit)).
- **Network:** a strong trust claim is "this app has no internet permission". That conflicts with AdMob. Recommendation: **no INTERNET permission in the ledger app**; monetise via Play Billing one-time unlock. **Unverified:** whether the Play Billing and ML Kit libraries merge `INTERNET` into the manifest. Check the merged manifest before making any "no internet" claim; fall back to "no data leaves your device" if they do.

---

## 6. Play policy & legal risks

| Risk | Official link | Mitigation |
|---|---|---|
| Implying government affiliation (DoFE, DMW, MOI logos, "official") | [Deceptive Behavior policy](https://support.google.com/googleplay/android-developer/answer/9888077): no "falsely claim affiliation with a government entity"; "Don't impersonate … government entities" (fetched) | No government logos or names in the title or icon. Add a disclaimer like Muddah's ("not affiliated with any government, not legal advice"). Link out to official portals only |
| Sensitive personal data (passport/ID photos) | [User Data policy](https://support.google.com/googleplay/android-developer/answer/10144311) (fetched): accessible privacy policy required; prominent in-app disclosure plus affirmative consent where use could surprise users | Local-only storage, no collection; Data safety form says "no data collected"; privacy policy URL still required |
| Microphone permission | Runtime permission, prominent rationale | Request only on tap-to-record; offer an audio-import alternative |
| Claims of legal evidence value | Consumer-protection and misrepresentation exposure | Use the wording "personal record to help you prepare a complaint"; no "court-proof" claim |
| Safety: an abuser or broker sees the app | n/a | PIN lock, neutral icon/name option ("Notes"), hide names on lock-screen notifications (Muddah does this) |
| New-account 12-tester / 14-day closed test | [Play 14151465](https://support.google.com/googleplay/android-developer/answer/14151465) (Round 1 note 12) | Recruit testers via NGO and returnee groups. This doubles as validation |

---

## 7. Money

- **WTP is low and the users are poor.** Nepali migrants pay at least NPR 100,000 (~USD 750) to go abroad ([Kantipur 2025](https://ekantipur.com/news/2025/10/29/en/nepali-workers-being-held-hostage-and-subjected-to-online-fraud-15-04.html), snippet; ITUC/GEFONT 2022 average >NPR 100,000, snippet). Fraud victims are exactly the people who can't pay.
- **Comparable price anchors:** every app in the segment is free (HaMi, JGW, Shuvayatra, Baideshik Rojgar, OWWA, Absher). Muddah: free plus a one-time **Pro at SAR 39.99 (~USD 10.7)** ([App Store SA](https://apps.apple.com/sa/app/id6790558814)). This is the only paid anchor in the segment, and it sits in Gulf-earner territory: 5 releases in about 14 weeks (Jul–Oct 2026), yet 0 SA ratings. Round 1 found Android payers prefer lifetime: ₹99–₹299 hypothesis ([note 12](../round-1/12_market_pricing_policy.md)).
- **Model:**
  - (a) A free core. The ledger and PDF export are **never paywalled**; paywalling the victim's evidence would look and be predatory.
  - (b) One-time "Family / Pro" unlock at ~₹149 / NPR 250 / BDT 200 / PHP 99 in home markets and **SAR 14.99–19.99 in the Gulf**, undercutting Muddah's SAR 39.99 (*estimates*): unlimited family members, OCR, multi-page scan, extra reminder stages, encrypted backup. Price for **Gulf earners** (SAR/AED), not the home country.
  - (c) The **realistic money is NGO, grant or white-label** (ILO, IOM, SDC, KOICA and UK/US DoL fund apps like JGW and HaMi), or a sponsored-content deal with an NGO.
- **Realistic expectations:** this is portfolio and impact work. Organic downloads are likely low thousands per year without an NGO channel (inference from HaMi at 1K–10K and JGW at 9K despite funding). Revenue is likely under USD 100/month from Pro unless a grant or white-label deal lands.

---

## 8. MVP build plan (solo dev, about 4–5 weeks)

| Week | Features | FeedBlock reuse |
|---|---|---|
| 1 | Room schema: Person, Document (type, number, issue/expiry, calendar = Hijri/Gregorian), Payment (amount, currency, date, payee name/phone, method, receipt Y/N, witness), Promise (salary, job, employer, country, hours, fees, "promised by", date), Attachment (photo, PDF, audio, with hash). Encrypted DB plus PIN/biometric lock | Compose/Kotlin stack (the PIN/biometric lock is new) |
| 2 | Attachments via photo picker, camera, SAF and WhatsApp share-target; voice notes; Hijri date picker (ICU Umm al-Qura); reminder engine (WorkManager) at 90/30/7/1 days plus "renewal done" rollover | Overlay/OEM know-how only (the reminder engine is new; WorkManager) |
| 3 | PDF bundle export (timeline, promise-vs-actual table, attachment index with hashes); encrypted backup/restore; "send to family" | New code |
| 4 | Static content: red flags, fee caps per corridor (link out), Saudi OFW contract-verification checklist, DoFE/BMET/DMW "how to file" with official links. Localisation into NE, BN, TL, HI, UR, ML, SI, ID, AR (pipeline exists). Robolectric tests, closed test | **78-language pipeline, Robolectric, Play Billing** (as in the builder brief) |

v1.1: ML Kit OCR of expiry dates; "ID share watermark" (stamp "for X only, date" on an ID photo and strip EXIF; responds to HK ID-lending, Round 1 note 07); wage/payslip vs promise tracker (contract substitution).

---

## 9. Weekend validation test

1. **NGO outreach (day 1):** email or WhatsApp 6 orgs with a one-page mock-up of the PDF bundle and a 30-second screen video: People Forum for Human Rights, CESLAM, Pourakhi, Pravasi Nepali Coordination Committee, RMMRU, Our Journey/50 EIGHT. Ask: "Would your paralegals ask clients to use this before filing? What fields does DoFE/BMET actually reject complaints for?" **Pass:** ≥2 substantive replies, or 1 willing to share it with clients.
2. **Diaspora-group post:** post one Nepali/Bangla/Tagalog mock-up image in 3 Facebook groups (Nepalis in Saudi/Qatar/Malaysia, OFW KSA) with a "join the tester list" Google Form. **Pass:** ≥40 sign-ups in 48h. The same list then fills the 12-tester closed test.
3. **Muddah check:** try to find Muddah on Play (the developer's site claims Android 8.0+). Note its languages and Play installs (iOS Pro is SAR 39.99) and whether it handles broker or worker use. If it adds Nepali/Bangla, the vault half has no remaining gap.
4. **Portal check:** open ujuri.dofe.gov.np and the BMET complaint module (via the Overseas Employment Platform) and record the upload limits (file types, size, count). This defines the export format.

---

## 10. Key numbers

- Nepal: ~2/3 of migrants pay recruitment costs (ILO/NSO 2026); 8% of households defrauded, **only 23% of those file**, with documentation the stated barrier (IPA). DoFE received **608 online cases in one month** after the July 2026 portal launch (snippet).
- Bangladesh: BMET resolved 500 complaints manually and recovered Tk 100M in 2025; an online upload module launched July 2026.
- Competition: no payment ledger app found (web plus App Store; Play unsearchable). Muddah already does the offline Hijri iqama vault (0 iOS ratings, Android installs unknown). JGW reached ~9K downloads with grants. The OWWA government app scores 1.62★.

---

## 11. Re-score (1–5) vs Round 1

Longlist formula: **Total = 1.5·P + 1.5·G + R + W + B + F**. Round 1 values are taken from the longlist rows: L13 P5 G3 R3 W3 B2 F4 = 24.0; L04 P5 G3 R5 W2 B4 F3 = 26.0.

| Criterion | L13 Ledger R1 → R2 | L04, Gulf-vault part only, R1 → R2 | Justification |
|---|---|---|---|
| P Pain | 5 → **5** | 5 → **4** | Ledger: lost money plus "lack evidence" is confirmed by the regulator (DoFE) and by research (IPA: only 23% file). Gulf vault: fines are real, but Absher, Tawakkalna and possibly MOI SMS already cover checking and some alerting |
| G Alternatives gap | 3 → **4** | 3 → **2** | Ledger: searched, nothing found (gap rule → 4); JGW stored receipt photos in 2023 but has no ledger or export. Vault: a direct, recent, offline Hijri competitor exists (Muddah); the gap left is languages only |
| R Reach | 3 → **3** | 5 → **3** | Millions of migrants, but reachable via NGO and diaspora groups only; HaMi 1K–10K and JGW ~9K show organic reach is hard. Round 1's R5 for L04 came from Indian vehicle owners, not Gulf migrants |
| W WTP | 3 → **2** | 2 → **3** | Ledger users are fraud victims and every app in the segment is free. Gulf earners may pay a one-time SAR/AED Pro, and Muddah's one-time Pro shows the model exists |
| B Build speed | 2 → **3** | 4 → **4** | All-local: Room, PdfDocument, ICU Umm al-Qura (API 24) and the photo picker are standard, but there are many screens (ledger, vault, PDF bundle, backup, 9+ languages). About 4–5 weeks, and the reminder, lock and export pieces are new code (not in the FeedBlock brief). So 3, not 4 |
| F Fit | 4 → **4** | 3 → **4** | 78-language pipeline (Nepali, Bangla, Tagalog are the differentiator), Play Billing, Robolectric; the Accessibility/overlay engine is not used, so not a 5 |

- **L13 (ledger-led "Migrant Pocket File"): 7.5 + 6 + 3 + 2 + 3 + 4 = 25.5**, up from 24.0. Driven by G (searched web and App Store, still empty; Play unsearchable) and the new DoFE/BMET upload portals.
- **L04, Gulf-vault part as a standalone: 6 + 3 + 3 + 3 + 4 + 4 = 23.0**, down from 26.0 because of Muddah. Treat it as a module inside L13, not its own listing.
- The Indian vehicle glovebox part of L04 (S5) is outside T1 and keeps its own score.

---

## 12. Open questions

- Muddah's Play package and installs (the Pro price is known: SAR 39.99); does it plan Nepali, Bangla or Tagalog?
- Exact fields and attachment limits of ujuri.dofe.gov.np and the BMET complaint module; does either accept a single PDF bundle?
- Does the MOI expiry SMS still exist (the KAUST page is old)? Does Absher push notifications before expiry?
- Has Saudi OECVS actually gone live (MWO Jeddah or Riyadh)? Do household service workers qualify?
- Are Pourakhi and the MRCs active in 2026, and who funds them after the SDC handover?
- Shuvayatra and Golden Dreams current Play installs (package names not resolved). Golden Dreams' 71K users (NGO-reported) is the best reach benchmark for a donor-backed migrant app.
- Does a broker-payment record app create safety risk, e.g. a broker coercing the worker to delete it? Needs NGO input.
