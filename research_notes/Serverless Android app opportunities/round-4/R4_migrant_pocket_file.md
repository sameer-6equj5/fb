# R4: Migrant Pocket File (T1), final pass

Round 4, written 2026-11-18 (IST). Inputs: Round 2 dossier `round-2/T1_migrant_ledger_gulf_docs.md`, red team `round-3/RT3_regional_docs.md` §1, fact-check `round-3/FC1_factcheck_S_dossiers.md` (correction 4 applied: the IPA barrier is "legal knowledge **and** documentation", not documentation alone).

Method tonight: two WebSearch calls ran before the shared session budget ran out (200 calls). Everything after that came from direct fetches of the official portals and from Google Play listing and catalog pages, read with curl. ✅ = primary source fetched tonight; (snippet) = search summary only.

---

## 1. Evidence gaps: closed or still open

### 1a. Government complaint portals (primary sources)

| Portal | What I verified tonight | Status |
|---|---|---|
| **Nepal DoFE "Ujuri"**: [ujuri.dofe.gov.np](https://ujuri.dofe.gov.np) | ✅ Live. The title is "उजुरी तथा मुद्दा व्यवस्थापन प्रणाली" (Complaint and Case Management System), run by the Department of Foreign Employment. **You need an account to file.** [Sign-up](https://ujuri.dofe.gov.np/register) asks for full name, an optional email, a **phone number with a fixed "नेपाल +977" prefix** (7–15 digits) and a password (8+ characters, with an upper-case letter, a digit and a symbol). No OTP or citizenship number shows on the form. **The interface is Nepali only; there is no language switch.** The complaint form and its attachment rules sit behind the login, so I could not see them | Portal existence ✅ (was single-source in Round 2). Field list and upload limits **still unknown** |
| **Bangladesh BMET complaint module** (inside the Overseas Employment Platform) | Search: built by BMET with RMMRU and Systech Digital; workers and families can "submit complaints, attach documents, and receive notifications"; about 100 staff were trained ([Prothom Alo, Jul 2026](https://en.prothomalo.com/bangladesh/tf29nqrz54)). ✅ [ILO, 17 Dec 2025](https://www.ilo.org/resource/article/registration-return-strengthening-overseas-employment-governance-bangladesh) lists the OEP subdomains (employee., training., raims., employer., admin.oep.gov.bd). It says the Aspirant Migrant Portal lets migrants "submit complaints if job conditions differ from what was promised". [employee.oep.gov.bd](https://employee.oep.gov.bd) loads, but it is a JavaScript app shell, so no fields could be read | The module exists ✅. **Its exact URL and fields are still unknown** |
| **Philippines DMW** | dmw.gov.ph returned 404 at "www" and a "Page Loading Error" at the root, so no official complaint page was retrieved. The Complaint-Affidavit details still rest on law-firm commentary (Round 2) | **Still open.** Treat the PH export as a generic "statement + payment table + attachments" |

**What this means for the product.** The DoFE portal is Nepali-only, needs a +977 phone number and requires an account. A worker in the Gulf on a Saudi SIM will most likely need **family in Nepal to file**; this is my inference from the fixed prefix. That makes the "send my file to family" export the **core filing route**, not just a backup feature. The app should also hold **Nepali-language statement text** that can be pasted straight into the portal's complaint box.

### 1b. Google Play competitors (the "none found" claims)

Read tonight from Play listing pages ✅ (install badges, review counts and update dates):

| App (package) | Installs | Reviews | Updated | What it does | Ledger / complaint export? |
|---|---|---|---|---|---|
| **Ami Probashi** (`com.thane.amiprobashi`, Ami Probashi Ltd, BD) | **1M+** | 13.7K | 3 Aug 2026 | BMET registration, agency matching, CV, tele-doctor, insurance; Bangla and English. No ads or IAP flag | **No.** No "complain", "অভিযোগ" or "receipt" string anywhere on the listing. Recent reviews: "Can't Connect to the Server", "automatically exits app", yet "very important for who's are living in abroad" |
| **Baideshik Rojgar** (`com.sajhajobs.project`, Sajha Sabal Media, NP) | **1M+** | 39.2K (4.5★) | 9 Oct 2026 | Overseas jobs, DoFE notices, orientation. **Contains ads.** Says it is "not affiliated with … Government of Nepal" | **No** |
| **JGW: Just Good Work** (`com.justgood.work`) | **50K+** | – | 10 Oct 2026 | Information on fair recruitment, 17 languages | **No.** Note: this is **up from about 9K downloads in 2023**, which corrects the "NGO apps stall" framing in Round 2/3 |
| Shramsansar (`np.gov.shramsansar`, GoN) | 50K+ | – | 5 Nov 2026 | Jobs, training | No |
| Kumusta Kabayan (`com.Kumusta.Kabayan`, PH) | 50K+ | – | 3 Oct 2025 | OFW welfare monitoring and support | Not checked in depth; name and description suggest welfare check-ins, not a ledger |
| Probashi Seba (`com.probashiseba`) | 10K+ | – | Jun 2024 | Travel, visa, ticket services | No |
| Muddah (`com.chen.muddah`) | **0+** | – | 26 Oct 2026 | Offline Hijri/Gregorian iqama vault | No (vault only) |
| "Bmet" (`com.bmet.customerapp`) | 1K+ | – | – | **Not BMET**: it is "BOOK MY ETAXI", a taxi app in North-East India | – |

Play catalog searches tonight: "migrant worker Nepal" (NP), "probashi BMET" (BD), "recruitment fee receipt migrant", "OFW expense tracker" and "DMW OFW" (PH). They returned job apps, government service apps, generic receipt makers and budget trackers. **None of them logs broker payments and promises, or exports a complaint bundle.** The "no direct competitor" claim holds within these search limits.

**New and important:** migrant apps clearly reach scale on Android: **two private apps passed 1M+**, one in Nepal and one in Bangladesh. Both are information or transaction apps, and both are channels a partner could use.

### 1c. Play payment reach

- ✅ Google's [direct carrier billing table](https://support.google.com/googleplay/answer/6394130?hl=en) lists the **Philippines (DITO, Smart, Sun)**. It does **not** list Nepal, Bangladesh, Saudi Arabia, UAE or Qatar.
- **These two sources conflict for Saudi Arabia.** RT3 read STC, Mobily, Zain and Virgin carrier billing on Saudi's per-country payment-methods page ([2651410](https://support.google.com/googleplay/answer/2651410)). The country-specific methods page is more direct, so I keep Saudi carrier billing as "likely, re-check on a device".
- Nepal and Bangladesh: paid apps are available (RT3 ✅). I found no Google source for bKash or eSewa as Play payment methods. Search found only third-party aggregator deals (Fortumo with Grameenphone and Robi), which do not prove those carriers bill for Play. **Plan on cards only**, which means effectively no paying users at home.

### 1d. NGO distribution routes (no new primary checks; search budget ran out)

Best leads, carried over from Round 2 and ranked:
1. **People Forum for Human Rights + CESLAM**, who run the IPA paralegal case-filing RCT in Nepal (2025–27). The export would be a ready-made intake tool for their paralegals.
2. **RMMRU**, co-builder of the BMET complaint module.
3. **Sajha Sabal Media** (Baideshik Rojgar, 1M+, ad-funded): cross-promotion or paid placement.
4. **Our Journey / 50 EIGHT (JGW, 50K+)**: a content link ("what fees are legal" in JGW, "what I paid" in our app).
5. Pourakhi, Nepal's Migrant Resource Centres (now run by local government), Migrante. These are unverified for 2026.

### 1e. Money model

There is no evidence of a ready-made grant for a one-person app. Plausible routes are a **partner-branded build** (an NGO pays for an APK with its own hotline and logo) or **project-budget line items** in donor programmes such as SDC/Helvetas SaMi, the ILO FAIR programme and the IPA RCT partners. All of these are from memory and **unverified tonight**. Treat them as upside only.

### Still unknown after Round 4
- The DoFE complaint form fields, file-type and file-size limits (behind the login).
- The BMET complaint module's URL and fields, and any official DMW complaint page.
- Which payment methods Play offers in Nepal and Bangladesh.
- Whether the Play Billing library adds the INTERNET permission (check the merged manifest).
- Whether any NGO will actually distribute the app. This is the real gate and only the weekend test answers it.

---

## 2. Final card (≈145 words)

**Migrant Pocket File (Tier A; Nepal and Bangladesh to the Gulf, Philippines later).** Recruiters take cash and leave no trail. Two-thirds of Nepali migrants pay recruitment costs, averaging 3.3 months' earnings (NSO/ILO 2026). Of households defrauded by a recruiter, only 23% file a complaint, because a case "requires legal knowledge and documentation" (IPA). Nepal's DoFE and Bangladesh's BMET opened online complaint portals in July 2026 that take uploaded evidence. Migrant apps reach 1M+ installs on Android (Ami Probashi, Baideshik Rojgar), but they only handle jobs and information. None logs payments and promises, and none builds a complaint file.

**Solution:** an offline "foreign-job file" holding payments, promises, receipt photos and WhatsApp screenshots, with Hijri-aware document expiry. It produces one PDF plus a Nepali or Bangla statement, sent to family, who file it on the +977-only DoFE portal.

**Key risk:** distribution. **Fix:** sign one paralegal NGO or migrant-media partner before building.

**Weekend test:** send a mock PDF to six NGOs. It passes at two substantive replies.

---

## 3. MVP spec (solo dev)

1. **Two-tab "foreign-job file".** *Journey* is a checklist covering passport, medical, orientation, labour permit/BMET card, contract, ticket and insurance. *Money & promises* is a ledger with date, amount, currency, payee (name, phone, agency or "individual"), method (cash, bank, wallet), witness, and the promise attached to the payment (job, salary, country).
2. **Evidence capture.** Camera intent or photo picker, plus "Share to Pocket File" so WhatsApp screenshots, voice notes and PDFs can be shared straight in. Each item stores a SHA-256 hash and a capture time. A banner nudges: "Ask for a receipt. Pay by bank or wallet, not cash."
3. **Complaint bundle export.** One PDF (cover statement, timeline, promised-vs-actual table, numbered attachments with hashes), plus a ZIP of numbered JPEGs with an index, since portal limits are unknown. The PDF is written one page at a time with images downscaled, so it runs on 2GB phones.
4. **Statement text.** A template-filled complaint paragraph in **Nepali / Bangla / Tagalog** with a copy button, for pasting into the DoFE, BMET or DMW form. It is labelled "draft for your complaint, not legal advice". The app links to the official portal and never submits anything itself.
5. **Send to family.** One tap shares the PDF over WhatsApp. Encrypted backup file (AES, with a passphrase). Also an "unencrypted copy to myself" option, with a warning.
6. **Papers module (shared with S05).** Expiry dates for passport, iqama/Emirates ID/QID, visa, contract end and insurance, in Gregorian plus Umm al-Qura Hijri (ICU, API 24+). Reminders fire 90, 30 and 7 days ahead. An "add to my calendar" insert intent covers phones that kill background apps.
7. **Static help pages.** "How to file" for DoFE, BMET and DMW, red flags, and the Saudi OFW contract-verification checklist. Official links only, with no government logos and a no-affiliation line, to comply with Play's impersonation policy.
8. **Privacy.** PIN or biometric lock, a neutral app name and icon option ("My Notes"), no account and no analytics. Permissions: POST_NOTIFICATIONS and RECEIVE_BOOT_COMPLETED only. No camera or storage permission: the app uses intents, the photo picker and SAF.
9. **Screens (about 10):** onboarding/language, Journey, Ledger list, Ledger entry, Evidence viewer, Papers list, Papers entry, Export preview, Help, Settings/Lock/Backup.
10. **Reused from FeedBlock:** no-signup architecture, Play Billing wrapper, the localisation pipeline (NE, BN, TL, HI, UR, plus AR/EN), Robolectric test setup, store-listing localisation. **New code:** Room ledger, PDF writer, hashing, encrypted backup, reminders, Hijri formatting.
11. **Build time:** about **5–6 weeks** for one developer. RT3 estimated 4–5; I added a week for the share-target, ZIP and statement templates.
12. **Launch:** Nepal (Nepali, English) first, then Bangladesh (Bangla) and the Philippines (Tagalog). Store listings are also localised in Arabic for Gulf-based discovery. Use a closed test with a partner NGO's paralegals before production.

---

## 4. Money

| Region | Price / model | Note |
|---|---|---|
| Nepal, Bangladesh (home side) | **Free forever** for the ledger, export and help pages. No ads | Fraud victims are the poorest users. Play payments there are effectively card-only (unconfirmed) |
| Gulf (Saudi, UAE, Qatar, Kuwait) | **One-time Pro, about SAR 25 / AED 25** (unlimited papers, family profiles, multi-page PDF) | Below Muddah's SAR 40.99. Kuwait carrier billing is confirmed in Google's table; Saudi is per RT3, with a source conflict |
| Philippines / OFWs | **One-time Pro, about PHP 149** | Smart, Sun and DITO carrier billing confirmed ✅ |
| NGOs / donors | **Partner build** (their logo, hotline and help text) at about USD 1–3K one-off, or a line item in a programme budget | Unverified. Upside only |

**Realistic 12 months:** with one partner channel, about **3K–15K installs**. A 1–2% Pro conversion among Gulf and PH users gives **roughly USD 300–1,500 in store revenue**, plus maybe one partner build. Without a partner, installs stay in the hundreds: Play search demand for "manpower fraud complaint" is zero, and every new offline expiry app found sits under 1K installs.

**This is an impact and niche pick, not an income bet.** Keep building costs low by reusing FeedBlock and the S05 papers module.

---

## 5. Key numbers

- In Nepal, nearly two-thirds of migrants incurred recruitment costs, averaging 3.3 months' earnings (women about 4.5) ([NSO/ILO survey, Jul 2026](https://www.ilo.org/resource/news/new-national-survey-reveals-high-recruitment-costs-continue-burden-nepali)).
- 8% of Nepali migrant households have been defrauded by a recruiter, and only 23% of those filed, because cases need "legal knowledge and documentation" ([IPA project page, 2025–27](https://poverty-action.org/increasing-legal-access-migrant-victims-fraud-evidence-nepal)).
- Migrant apps reach scale on Android: Ami Probashi has 1M+ installs (13.7K reviews) and Baideshik Rojgar 1M+ (39.2K reviews). Neither has a ledger or complaint export (Google Play listings, fetched 18 Nov 2026).

---

## 6. Final score

| Pain | Gap | Reach | WTP | Build | Fit | Total |
|---|---|---|---|---|---|---|
| 5 | 4 | 3 | 2 | 3 | 4 | **1.5×5 + 1.5×4 + 3 + 2 + 3 + 4 = 25.5** |

**Unchanged from Round 3 (25.5).** The Play checks tonight confirm the gap: 1M+ migrant apps exist but none keeps a ledger. They also show that the audience is reachable on Android, and JGW is at 50K+, not 9K. But the DoFE portal is Nepali-only and requires an account, home-side payments are card-only, and NGO uptake is still untested. That keeps Reach at 3 and WTP at 2.

**Sequencing (unchanged):** build only after one distribution partner replies to the weekend test.
