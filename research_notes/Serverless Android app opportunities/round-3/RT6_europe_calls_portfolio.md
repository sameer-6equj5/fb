# RT6: Red team (A23 LetterLens, A49 call screener, T5 trust brand) + portfolio strategy

Written 2026-11-18, 05:55–06:2x IST. Reviewer stance: sceptical product + Android + Play-policy review, then fix. Checks tonight were direct fetches (curl) of Google Maven AAR/POM files, developers.google.com, support.google.com, the Play listing and dejure.org. Tags: *(recall)* = from memory, not re-checked tonight; *(inference)* = my reasoning; *(est.)* = my estimate. The advisor/second-reviewer tool was rate-limited, so this file had no independent review.

Score formula: Total = 1.5×Pain + 1.5×Gap + Reach + WTP + Build + Fit.

## 0. Summary

| Idea | Tier | Verdict | R2 score | R3 score | What changed |
|---|---|---|---|---|---|
| A23 LetterLens | A | KEEP-WITH-FIXES, as an alternate; build only after a passed weekend test | 24.5 | **22.5** | Build 4→3, Fit 5→4. "No data collected" and "no INTERNET permission" are both unavailable to an ML Kit app |
| A49 Contacts-only screener | A | PIVOT-TO the free call module of Parent Shield (S02). Merge confirmed | 21.5 | **21.5** | Unchanged. Aptora price now known (₹340 upfront, 100+ downloads) |
| T5 Trust positioning | brand layer | KEEP-WITH-FIXES, as hygiene, with two badge levels | 21.5 (dossier inputs; no total given) | **20.5** | Build 5→4: Play Billing does bring INTERNET into the merged manifest, through a dependency |

**The finding that matters most for the whole report: T5's "Play Billing adds only BILLING" is wrong at the merged-manifest level, and FC1's correction 3 must be reversed.** Details in §3. Every "no INTERNET permission + one-time unlock" claim in the shortlist depends on a device test that nobody has run yet.

---

## 1. A23 LetterLens (offline deadline and amount finder for official letters, Germany first)

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **Free chat assistants already do the whole job.** A photo plus "explain this letter in Ukrainian and tell me the deadline" works in Gemini and ChatGPT, in any language, with the plain-language explanation that LetterLens v1 cannot give *(recall; not tested tonight)*. Google Translate covers offline camera translation (dossier, verified there). | Don't compete on explanation. Sell what a chat model is bad at: **a deterministic deadline calculation with the rule shown** ("letter date + 4 days + 1 month, §41 VwVfG"), a reminder that rings, and an archive. Pitch: "never guesses, shows the line it read". |
| 2 | **A wrong deadline is worse than no deadline.** Relative deadlines, the 4-day delivery fiction and different rules per law (tax, social) make a confident wrong date likely. | Show the source sentence highlighted in the German original. Ask for the envelope date. Show the earliest plausible date, labelled "estimate". Reminder fires 7 days before, not on the day. No "you should object" text (legal-services law; dossier's mitigation is right). |
| 3 | **The privacy pitch is weaker than the dossier says.** ML Kit SDKs collect device information, app information, performance metrics and API configuration for Google's diagnostics (verified, see spot-checks). ML Kit translation and entity extraction both declare INTERNET. | The honest claim is **"your letter never leaves the phone"**, not "no data collected" and not "no internet permission". Data safety must declare the ML Kit collection. That is still far better than the iOS apps that upload the document. |
| 4 | **Thirty entrants, no traction.** Roughly 30 German App Store apps in 2026, none above 11 ratings (dossier). Store search does not sell this. | Agree with the dossier: distribution is counselling offices, integration courses and Telegram groups, plus search pages for "Widerspruchsfrist berechnen". Without one named partner, don't build. |
| 5 | **Builder fit is overstated.** The builder is in India, has no German letters, no German reviewer, and must publish an EU trader address. The rule layer is German administrative law. | Fit 5→4, Build 4→3. The 40-letter test corpus and a German-reading reviewer are preconditions, not week-2 tasks. |
| 6 | **Core audience pays little** (dossier's own WTP 2). | Free scan + translate + glossary; €4.99 one-time for archive, reminders and PDF export. Realistic buyers are expats and adult children of elderly parents. No ads (also avoids the EU consent-banner work). |
| 7 | **Entity extraction is beta** with no deprecation policy (dossier, verified there). | Treat it as a helper. The regex rule layer must work without it; golden tests on the corpus. |

**Other angle worth one weekend test:** the same engine pointed at India ("notice reader": tax notices, electricity bills and bank letters in English, shown in Hindi or a regional language with the due date and amount pulled out). The builder can collect the corpus and reach users. Not researched tonight; ML Kit entity extraction does not list Hindi *(recall)*, so it would run on English-language letters only.

### Spot-checks
- ✅ "This API focuses on precision over recognition" ([entity extraction](https://developers.google.com/ml-kit/language/entity-extraction)).
- ✅ "While suitable for casual translations…" and "When you translate between non-English languages, English is used as an intermediate translation, which can affect quality" ([ML Kit translation](https://developers.google.com/ml-kit/language/translation)).
- ✅ §41(2) VwVfG: "gilt am vierten Tag nach der Aufgabe zur Post als bekannt gegeben" ([dejure.org](https://dejure.org/gesetze/VwVfG/41.html)).
- ❌ "A truly on-device LetterLens can declare **no data collected**." Google's own page says: "ML Kit Android SDKs collect device information, app information, performance metrics, and other data for diagnostics and usage analytics" ([ML Kit data disclosure](https://developers.google.com/ml-kit/android-data-disclosure)). The letter text is not in that list, but the Data safety form cannot say "no data collected".
- ⚠️ "INTERNET is needed only for the one-time model download… through Play services." The `translate-17.0.3` and `entity-extraction-16.0.0-beta6` AAR manifests each declare INTERNET and ACCESS_NETWORK_STATE, and both depend on Google's `transport-backend-cct` telemetry library (Google Maven, read tonight). The app itself holds the permission.

### Verdict: KEEP-WITH-FIXES (alternate; not in the first three builds)
No hard blocker. Build only if the weekend test passes: deadline recall ≥80% on 20 real letters, and at least one counselling office says it would recommend it.

### Final score: 22.5 (was 24.5)
P4, G3, R3, W2, B3, F4 → 6 + 4.5 + 3 + 2 + 3 + 4 = **22.5**. Build and Fit each drop one point: the German rule layer needs a corpus and a reviewer the builder doesn't have, and the privacy claim is narrower than stated.

### Card (108 words)
**LetterLens (Tier A, alternate).** Migrants and elderly people in Germany miss deadlines in official letters; 4.37M Ukrainians hold EU protection, and Google suggests "jobcenter bescheid verstehen" and "widerspruchsfrist berechnen". Google Translate translates but extracts nothing; about 30 iOS "Briefe verstehen" apps upload the letter and have at most 11 ratings. LetterLens scans, translates on-device, and shows deadline, amount, IBAN and reference with the source line, then sets a reminder. Pay once, €4.99. Key risk: a wrong deadline, and no distribution. Fix: show the rule and the original, and launch only with a counselling-office partner. Weekend test: 20 real letters, deadline recall ≥80%, 100 sign-ups from Ukrainian groups.

---

## 2. A49 Contacts-only call screener (judge the merge into S02)

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **No gap as a standalone.** KnownCalls is free with no ads (199K installs); Calls Blacklist is a superset (43.1M); Aptora is the exact spec, paid upfront at ₹340, with 100+ downloads four months after launch (price and downloads verified tonight). | Don't sell it. Give it away as the free half of Parent Shield, where it brings installs and the paid half is something none of these apps has. |
| 2 | **Android already has it** in Do Not Disturb / Modes, including "Allow repeat callers" (verified: same person twice in 15 minutes). | The value is findability and the digest: silenced callers listed with one-tap callback, child-held PIN on settings, "expecting a call" timer. |
| 3 | **Only one app can hold the screening role**; in India Truecaller often has it (dossier inference). | Parent Shield must work in two halves. If the parent keeps Truecaller, the money-app pause still runs. |
| 4 | **TRAI direction on 140 and 1600 series** (dossier; primary text not fetched by anyone). | Keep the dossier's rule: no "block 140" preset, 1600 always rings, wording "rings only your contacts", never "spam blocker". |
| 5 | **WhatsApp calls are not screened**, and many scam calls are on WhatsApp. | Say so in the listing. The paid money-app pause covers VoIP calls because it reads audio mode, not the call screen *(inference from RT1's design; device test)*. |
| 6 | **Merge risk: a muddled listing.** "Scam shield for parents" and "only contacts ring" are different search intents; one listing may rank for neither. | One app, two store listings: the main listing leads with the parent-scam story; a custom store listing leads with "unknown callers don't ring" for ad and search traffic *(recall: Play supports custom store listings)*. Run the dossier's two-headline ad test to pick the lead. |

### Is the merge right? Yes, for four reasons
1. **One role per phone.** Two apps from the same builder would fight for the call-screening role on the same device.
2. **Repetitive-content rule.** A screener sibling next to Parent Shield has the same function and the same user.
3. **The standalone has nothing to charge for.** The merged app has: the pause on money apps is the paid part.
4. **The screener gives the paid half a signal** *(inference; test on device)*: the service is called for non-contact calls only, so "a non-contact call started in the last N minutes" is known without the Contacts or Phone-state permissions. That is the same trigger Google uses for its own in-call warning.

One condition: the free screener must be complete and usable by someone who never sets up the family part (RT1 says the same). Otherwise the merge buries a working install funnel.

A separate student "edtech sales-call shield" stays dropped as a product (it is the same switch), but it is a good second audience for the custom listing.

### Spot-checks
- ✅ Aptora listing: "100+ Downloads", "Updated on 28 Jul 2026", "repeat caller within a specified number of minutes rings through", "No internet access - nothing ever leaves your phone" ([Play](https://play.google.com/store/apps/details?id=com.aptora.contactsonly&hl=en_IN&gl=in)). New: price **₹340.00**, paid upfront (dossier had "price not captured").
- ✅ "To let a call through if the same person calls twice in 15 minutes, turn on Allow repeat callers" ([Android Help](https://support.google.com/android/answer/9069335?hl=en)).
- ✅ Contacts are not passed to the screening service unless READ_CONTACTS is granted; 5-second response. Not re-opened by me; RT1 verified the same sentence tonight.
- ❓ TRAI wording on 140/1600: secondary source only, in both the dossier and here.

### Verdict: PIVOT-TO module of S02 Parent Shield (merge confirmed)

### Final score: 21.5 standalone (unchanged)
P4, G1, R4, W1, B5, F4 → 6 + 1.5 + 4 + 1 + 5 + 4 = **21.5**. As a module it adds about one week to Parent Shield (RT1: 25.5) and supplies its install funnel; it does not change that score.

### Card (99 words)
**Contacts-only ring (Tier A, module of Parent Shield).** Rotating sales and scam numbers defeat blocklists: an Android Q&A asking for exactly this has 5,362 views and no answer; KnownCalls reviewers report "40+ calls a day". But the fix is already free (KnownCalls 199K installs, Calls Blacklist 43.1M), and the paid clone Aptora has 100+ downloads at ₹340. So it ships as Parent Shield's free half: unknown callers are silenced, listed in a digest, and ring on the second try; 1600-series always rings. Key risk: Truecaller holds the role; the paid half works without it. Weekend test: Jio and Airtel reject behaviour, and a two-headline ad test.

---

## 3. T5 "Works offline, no account, pay once, free export" brand layer

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **The load-bearing technical claim is wrong.** `billing-9.1.0.aar` itself declares only BILLING, but its POM depends on `transport-backend-cct:3.1.8`, whose manifest declares INTERNET and ACCESS_NETWORK_STATE. Gradle merges those in. An app with Play Billing has the INTERNET permission unless the builder removes it. | Three routes, in order of safety. **(a) Paid-upfront listing with no billing library**: Aptora does this and says "No internet access" on Play. **(b) Remove the permission in the app manifest** (`tools:node="remove"`) and test that purchase, acknowledgement and restore still work, since billing talks to the Play Store app and only Google's telemetry needs the socket *(inference; unsupported by Google; a 30-minute device test)*. **(c) Drop the badge** and say "no ads, no analytics, no account". |
| 2 | **The same dependency sits in every ML Kit library** (document scanner, translation, entity extraction, `mlkit:common`; POMs read tonight), and ML Kit collects diagnostics. | OCR apps (LetterLens, papers module, driver receipts) can never carry the "no internet permission" badge. Their claim is "your documents stay on the phone". |
| 3 | **Users don't search for it.** No suggest phrase contains "permission", "privacy" or "no account"; 0 of 21 OffChess reviews mention privacy (dossier). | Lead every listing with the job. The promise is the second screenshot and the first-run screen. What reviews reward is "offline" and "one-time payment". |
| 4 | **FeedBlock has AdMob**, so the brand's first app breaks the strictest version of the promise. | Split the promise into two levels (below). The four-part promise is true with a banner; only the fifth badge is not. |
| 5 | **Free open-source suites own the purist audience** (Fossify ~1M installs, free). | Don't chase that audience or F-Droid now. The edge is languages, India pricing and niche jobs those suites don't do. |
| 6 | **Pay-once has no recurring income**, and a trust brand is punished hard if it later adds ads or is sold (Simple Mobile Tools). | Accept it: income grows by adding apps, not by re-billing. Never add ads to an app sold as ad-free. Publish the "if we stop, we open-source" pledge only if the builder means it. |
| 7 | "Nothing leaves the phone" is false if Android Auto Backup is on (dossier, from the Gander author). | Keep the dossier's rule: `allowBackup="false"` plus `dataExtractionRules`, and offer user-started export. But note the trade-off: users who change phones lose data, so the export/import path must be obvious. |

### Recommended shape: two badge levels
- **Level 1, every app (the brand):** Works offline · No account · Pay once, no subscription · Your data exports free. True for FeedBlock today.
- **Level 2, only where literally true:** "No internet permission". Requires no ads, no ML Kit, no Firebase, and either no billing library or a passed strip test. A build check must fail if INTERNET appears in the merged manifest of a Level 2 app.

### Spot-checks
- ❌ "Play Billing adds only `com.android.vending.BILLING`… pay-once IAP with no INTERNET permission in the app is technically possible" as shipped. The top-level AAR claim is literally true; the conclusion is not. [`billing-9.1.0.pom`](https://dl.google.com/android/maven2/com/android/billingclient/billing/9.1.0/billing-9.1.0.pom) lists `transport-backend-cct 3.1.8`, and [that AAR's manifest](https://dl.google.com/android/maven2/com/google/android/datatransport/transport-backend-cct/3.1.8/transport-backend-cct-3.1.8.aar) contains `android.permission.INTERNET`. RT1's and RT3's recall was right; FC1's ✅ checked only the top-level file.
- ✅ Aptora shows the no-internet claim on a live paid-upfront Play listing (above), so route (a) exists in practice.
- ✅ AdMob injects INTERNET and AD_ID: not re-opened by me; FC1 read the manifest tonight.
- Not checked by me: Simple Gallery Pro and HN numbers (FC1 marks them ✅).

### Verdict: KEEP-WITH-FIXES (hygiene and rating lift, not a growth engine)

### Final score: 20.5
P3, G2, R3, W3, B4, F3 → 4.5 + 3 + 3 + 3 + 4 + 3 = **20.5**. The dossier's inputs give 21.5; Build drops 5→4 because the strongest badge needs a manifest strip and a device test, or a second pricing model.

### Card (104 words)
**"Works offline · No account · Pay once · Free export" (brand layer).** Subscription and data-lock anger is real (Lemmy "The Subscription Economy Sucks" 459 points; OffChess reviews praise one-time payment), but nobody searches for privacy claims; installs come from the category. Use the four promises on every listing as a trust and rating layer. Keep "No internet permission" as a second badge for apps where it is literally true: AdMob, ML Kit and, through a dependency, Play Billing all add the permission. Fix: paid-upfront builds or a tested manifest strip. Key risk: one false claim. Weekend test: billing with INTERNET removed, in airplane-mode restore; a store-listing experiment with the promise screenshot.

---

## 4. Cross-idea notes (Part A)

- **Merges.** A49 → Parent Shield (S02) free tab. T4's installed-app audit → Parent Shield later (RT2). LetterLens' deadline reminder should hand off to NagAlarm (S04) if that exists, not duplicate an alarm engine.
- **Shared with FeedBlock.** A49: onboarding, billing, localisation, tests; no engine reuse. A23: localisation pipeline (glossary in 78 languages is the real asset), billing, tests; no engine reuse. T5: the "promise kit" (export, entitlement cache, first-run screen) is a shared module for everything.
- **Sequencing.** A49 ships with Parent Shield (build slot 2 below). A23 waits for its weekend test and a partner. T5 Level 1 goes on FeedBlock's listing now; Level 2 waits for the strip test.

---

## 5. Part B: portfolio strategy

### 5.0 Constraints that set the order

| Constraint | Effect |
|---|---|
| Target API 36 required for new apps and updates since 31 Aug 2026; FeedBlock targets 35 (RT1, verified there) | Nothing ships until FeedBlock is bumped. Day 1 task. |
| New personal Play accounts: 12 testers opted in for 14 days before production. Whether it is per app is unresolved in Round 1; *(recall)* production access is applied for app by app | Assume **every new listing costs 14 days plus review**. Features inside FeedBlock cost none. Start each new app's closed test with a thin build while the real one is being written, and keep one standing pool of about 20 testers. |
| Accessibility policy: declared, disclosed, rule-based use is allowed; uninstall-blocking only for parental control (RT1, verified there) | Don't let more than half the portfolio depend on Accessibility. The second app should use none. |
| Repetitive-content rule | One listing per distinct user and job. Same user, different mode → inside the app. Never one listing per language or country. |
| One developer account | A strike on one app endangers all. Conservative declarations everywhere; no borderline permission in a new app until the earlier one is through review. |
| Pay-once pricing, India ~$0.03 IAP per download (Round 1) | Revenue comes from the number of shipped apps and from non-India markets, so the 78-language pipeline should be used on every app from day one. |

Assumption: FeedBlock is already in production on Play. If it is still in closed testing, its own 14-day gate comes first and everything below slides by that much.

### 5.1 What to build first, second, third

**First: FeedBlock update — target API 36 + Study Lock as a premium mode (about 2.5 weeks).**
- Time to revenue: shortest in the list. No new listing, no tester gate, existing premium flow.
- Risk: lowest. Same permissions already approved; RT1 says about 70% is built.
- Reuse: it *is* FeedBlock. It also forces the extraction of the shared core (guard loop, PIN gate, tamper log, schedules) that the next apps need.
- Add in the same release, as cheap demand tests: the betting block group (S08), a "Data" tab or fake door (S03), and a fake door for Kid Budget.

**Second: Parent Shield = S02 + A49 screener (4–5 weeks; new listing).**
- Highest pain in the engine family (RT1: 25.5). Free screener gives it its own installs.
- Policy hedge: no Accessibility service and no restricted permission group, so the portfolio no longer hangs on one policy.
- Speed matters: Google is building a narrower version of the same thing (RT1), so being early is the advantage.
- Reuse: Usage-access guard, PIN gate, billing, localisation.
- Gate before writing it: the 15-bank-app compatibility test and the Jio/Airtel reject test (one weekend). If banks refuse to run beside it, swap slots 2 and 3.
- Revenue per install will be low (₹199–299 once, bought during a family visit). Its job is reach, reviews and the brand.

**Third: NagAlarm, S04 (3–4 weeks; new listing).**
- Third engine with a different permission surface (exact alarms; Play allows USE_EXACT_ALARM for alarm and calendar apps, per the S04 dossier).
- Global category with proven installs (RT4 found rivals at 7.2M and 3.2M), so the language pipeline pays off and buyers outside India exist.
- Its engine is what Claim Kit, the papers/renewals module, Parent Care Loop, vrat reminders and LetterLens deadlines all need (RT4).
- Reuse: foreground service, boot receiver and battery-killer onboarding experience from FeedBlock; billing; localisation.

**Why not the others in the first three**
- Kid Budget (25.5): best WTP in the engine family, but the riskiest review (parental control, anti-tamper, no ads) and the most 1★ exposure. Fourth, after the fake door and the bypass test.
- S06 Claim Kit (25.75, top score): the long pole is content and a lawyer's review, not code. Start the content in the background from week 4; ship as fourth or fifth.
- S07 payment-notification engine (25.0): notification-listener policy is unwritten and Android 15 redacts some content (RT2). Do a one-week spike after day 80.
- T2 staff ledger (24.0): safest policy and the best list-price WTP, but shop distribution is offline work. Run RT2's shop interviews during the 90 days; if they pass, it replaces NagAlarm as third.
- LetterLens (22.5), T1 (25.5), S09 (24.5): each needs a partner or channel the builder doesn't have yet. Validate, don't build.

### 5.2 Shared engines (one codebase, several apps)

Structure: one monorepo, Gradle modules per engine, one app module per listing.

| Engine (module) | Apps it serves | How to stay clear of the repetitive-content rule |
|---|---|---|
| **Usage-access guard + Accessibility feed matcher** (exists in FeedBlock) | FeedBlock (self-control); Study Lock and betting group as modes inside it; Kid Budget (separate listing: parent of a child, parental-control exemption); Data Detective as a tab; Parent Shield uses the guard only, without Accessibility | Self-control variants stay inside FeedBlock. Separate listings only where the user and the permission set differ. |
| **Call screening** (new, ~1 week) | Parent Shield only | Single role per phone, so one app. |
| **Notification listener + template parser** (new) | S07 merchant counter and personal money log as two modes of one app; S09 Driver Meter (separate: drivers, adds location); S10 "split this payment" hook; subscription detector as a feature | One listener app with modes, plus S09 at most. Shared failure point: listener policy and Android 15 redaction. |
| **ML Kit scanner + OCR + entity extraction** (new) | LetterLens; papers/renewals module inside S09 and T1 (RT3); Claim Kit document checklist; A12 mistake bank; A24 read-aloud | Use it as a feature inside apps with different jobs, not as several scanner apps. These apps carry INTERNET and ML Kit's diagnostics disclosure, so no Level 2 badge. |
| **Exact-alarm engine** (new, built for NagAlarm) | NagAlarm; Parent Care Loop as its family mode; Claim Kit follow-ups; papers renewals; vrat packs; LetterLens deadlines | Only NagAlarm's core function is alarms, so only it should use USE_EXACT_ALARM. The others should use the user-granted exact-alarm permission with a fallback, or hand the reminder to NagAlarm or the calendar by intent *(inference from the policy as quoted in S04; check the text before relying on it)*. The hand-off is also free cross-promotion. |
| **Common kit** (partly exists) | Everything: billing and entitlement cache, promise screen, CSV/JSON/PDF export, PIN gate, tamper log, battery-killer onboarding, 78-language pipeline, Robolectric tests | Shared code is invisible to Play; shared screens and store text are not. Each app gets its own UI, icon, screenshots and description. |

### 5.3 One brand or several; the promise versus AdMob

**One developer brand, separately named apps.**
- The Play developer name is shared anyway, and a second account to separate brands is not an option (related accounts are terminated together *(recall)*).
- App names describe the job for search ("FeedBlock", "Parent Shield", "NagAlarm"); the developer name carries the promise. A "More from us" screen with Play links costs nothing.
- Don't spend on a brand site beyond one promise page and a privacy policy with a per-app permission table.

**The promise and ads: a simple rule.**
- Level 1 (four promises) on every app. A banner in a free tier doesn't break any of the four, provided the listing says "free with a small banner; pay once to remove it" and never says "no data shared".
- **No ads, ever, on:** apps installed on a parent's or child's phone (Parent Shield, Kid Budget, Care Loop), apps showing money or documents (S07, T2, Claim Kit, LetterLens, papers), and the betting blocker. These are also the apps where an ad SDK creates policy or trust problems (Families rules, bank apps, EU consent).
- **Ads allowed:** FeedBlock's free tier and Data Detective, where the audience won't pay (RT3: no payment methods in several target countries).
- Level 2 ("no internet permission") only after the strip test, and first on Parent Shield or NagAlarm, where it is cheap to make true (no ML Kit, no Firebase).
- FeedBlock decision: look at its real AdMob income. If banner income is under roughly what a few extra premium sales a month would bring *(est.: at Indian banner rates, below a few thousand daily users this is tens of dollars a month)*, remove the banner, take the Level 1 "no ads" line and test Level 2. If ads earn more than premium, keep them and leave FeedBlock at Level 1.

### 5.4 A realistic 90-day plan (18 Nov 2026 → mid-Feb 2027)

| Days | Work | Output / gate |
|---|---|---|
| 1–3 | FeedBlock: target API 36 and Android 16 behaviour fixes. Print the merged-manifest report. **Billing strip test** (remove INTERNET, buy, acknowledge, restore in airplane mode). Recruit a standing pool of ~20 testers. | FeedBlock submittable again. Known answer on the Level 2 badge. |
| 4–18 | Extract shared core. Study Lock (trusted-person PIN, tamper log). Betting block group. Fake doors: Kid Budget, Data tab. Level 1 promise on listing and first-run. | FeedBlock release with Study Lock. Store-listing experiment running. |
| Weekend in days 4–18 | Parent Shield kill tests: 15 bank/UPI apps beside Usage access + overlay; Jio/Airtel reject behaviour; role prompt with Truecaller present. | Go / swap decision for slot 2. |
| 12–14 | Upload a screener-only Parent Shield build to closed testing. | 14-day clock runs during the build. |
| 19–50 | Parent Shield: screener (week 1), money-app pause and PIN (weeks 2–4), listings in 10 priority languages first, rest by pipeline. Apply for production about day 42. Background: brief a lawyer and start Claim Kit content. Run T2 shop interviews (5–10 shops). | Parent Shield live about day 48–55. |
| 40–42 | Upload a thin NagAlarm build to closed testing. Samsung/Xiaomi reliability spike. | Second 14-day clock running. |
| 51–78 | NagAlarm build: alarm engine, calendar import, battery onboarding per brand, missed-alarm log, pay-once unlock. | NagAlarm live about day 78–85. |
| 79–90 | Read the numbers. One-week spike on the payment-notification listener (S07). LetterLens 20-letter test if a German-reading helper is found. Pick app 4. | Decision memo for days 91–180. |

**Decision rules at day 90 for app 4**
- Kid Budget fake door ≥5% tap rate and the bypass test passes → Kid Budget.
- T2 interviews: ≥3 of 10 shops would pay a one-time price → T2.
- Claim Kit content reviewed and complete → Claim Kit (cheap to ship once content exists).
- S07 spike parses the top 5 UPI apps reliably on Android 15 → S07.
- Betting block group used by ≥3% of FeedBlock users → plan the standalone.
(All thresholds are my starting points, not benchmarks.)

**What 90 days realistically buys:** one FeedBlock release and two new listings, each with one or two weeks of slack already consumed by the tester gate and review. Expect install counts in the hundreds to low thousands per new app without paid promotion and income in the tens to low hundreds of dollars a month *(est.; no data behind it beyond Round 1's India IAP figure and the small-app install counts in the dossiers)*. The point of the 90 days is three engines proven on real devices and four demand tests answered, not income.

**Dates to keep in view:** EU trader address 1 Feb 2027 (matters only once an EU paid app exists); Contacts policy 27 Jan 2027 for API 37+ (no planned app asks for Contacts); DPDP main duties mid-May 2027 (keep everything Tier A until then).

### 5.5 Open items this strategy depends on
- Billing with INTERNET removed: untested. Until tested, no listing should say "no internet permission" unless it is paid upfront with no billing library.
- Whether the 12-tester gate is per app: Round 1 found no statement either way.
- FeedBlock's production status and its real AdMob income: not in the notes.
- Bank-app behaviour beside Parent Shield: the single biggest unknown in the order above.
- Exact-alarm policy wording for non-alarm apps: quoted from S04, not opened by me.
