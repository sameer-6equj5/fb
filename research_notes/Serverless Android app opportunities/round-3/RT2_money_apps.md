# RT2 – Round 3 red team: money apps (S07, T4, S10, T2)

Written 2026-11-18, 05:46–05:55 IST. Reviewer stance: sceptical product + Android + Play-policy review, then fix. Checks were direct fetches (curl) of the cited pages tonight. Tags: "(own knowledge)" = not re-verified tonight; "(inference)" = my reasoning. Score formula: Total = 1.5·P + 1.5·G + R + W + B + F (max 35).

## Summary

| Idea | Tier | Verdict | R2 score | R3 score | What changed |
|---|---|---|---|---|---|
| S07 Payment-notification engine ("Paid?" counter screen + money log) | A; staff relay B | KEEP-WITH-FIXES | 25.0 | **25.0** | Score unchanged, but the market order is reversed: India first, not Brazil/Peru/Nigeria first |
| T2 SME staff ledger | A; sync B | KEEP-WITH-FIXES | 25.0 | **24.0** | Build 5→4: salary edge cases, XLSX, importer, backup safety |
| T4 Loan-app shield | A | PIVOT to a module of Scam Shield + free web checker | 24.5 | **24.5** | Score unchanged; the shape changes: the installed-app audit is the policy-exposed part and moves out |
| S10 Split without caps | A; live groups B | KEEP-WITH-FIXES, low priority | 22.0 | **23.0** | Build 4→5 (Tier A core is plain CRUD + QR); still last of the four |

No idea has a proven hard blocker, so none is dropped.

---

## 1. S07 – Payment-notification engine

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **The "verify" differentiator is thin.** The real fraud is a fake screenshot on the *customer's* phone. Any announcer already defeats that, because it speaks only when the merchant's own bank app posts. Signing-cert pinning protects against a fake-notification app on the merchant's own phone, which is rare (inference). | Sell the *workflow*, not the crypto: type the expected amount, get a big green/amber screen that the customer can also see, plus a day book. Keep the package + cert check as a quiet safeguard and a listing bullet. |
| 2 | **A wrong verdict is costly.** Bank pushes arrive late or not at all (Doze, OEM battery killers, weak data). A red "NOT RECEIVED" on a real payment starts a fight with an honest customer. A false green loses money. | Never show red "not received". Show amber "Not seen yet – check your bank app" after a timeout. Green only on an exact amount match from an allow-listed package within the time window. Add a disclaimer like PayVoice's. |
| 3 | **The phone that gets the push is often not at the counter.** The owner holds the account; staff take the money. This is why hardware soundboxes exist. Tier A alone fails here. | The staff relay *is* the product for multi-staff shops. Two serverless routes: (a) same premises → Nearby Connections (Bluetooth/Wi-Fi, no cloud; own knowledge, needs a device test); (b) owner away → Firestore relay (Tier B). |
| 4 | **First-party tools.** PhonePe Business's own listing sells "PhonePe Smart Speaker… instant payment voice notifications in select regional languages" (a hardware speaker; own knowledge that it is rented). In-app voice alerts in Paytm/BharatPe/OPay/Moniepoint apps: **not verified** (OPay Business and Moniepoint Business listing copy does not mention voice; that is not proof of absence). | Multi-wallet in one place (a shop takes PhonePe + Paytm + GPay + bank), no rental, staff relay, and markets with no speaker hardware. Check each target wallet's built-in alerts before entering that country. |
| 5 | **India is saturated and the leader is free** (AlertPay 13.8M installs, ~50 clones). | Competition is not a blocker. AlertBox (5.1M) is an "app that went bad": its top reviews are autopay anger. Position "no autopay, pay once, no account, no SMS permission". India is also the only market the builder can test on real devices. |
| 6 | **The dossier's pivot leads with BR/PE/NG, where the builder has no phones, no bank accounts and no way to see real notification text.** Templates break silently when a bank rewords a push. | Flip the order: build and harden in India first, then add countries only after tester "notification dumps" arrive. Ship templates as data, a "to review" queue, and a one-tap "send this sample to the developer" (user-initiated, redacted). |
| 7 | **Android 15+ redacts notifications that contain an OTP** for untrusted listeners; the bypass permission is signature/role only. Yape's security code may trip it. | Match on amount + payer + time, never on a code. Test on Android 15/16 per country before listing. This is a shared point of failure for every product on the engine. |
| 8 | **Notification-listener policy is unwritten.** It is not on Play's declared-permission list, and ≥25 announcers are live, but Google could add it at any time. | Read only allow-listed packages, keep data on the device, prominent disclosure. Do not make the whole portfolio depend on it: keep manual entry working in every mode. |
| 9 | **Reading bank SMS through the Messages app's notification** may be seen as a way around the SMS policy. No policy text found either way (inference). | Use it only for the personal money log, never upload it, and label SMS-sourced items "unverified" on the counter screen. |
| 10 | **Tier B puts payment data in Google's cloud** (DPDP/LGPD, trust). | Sync the minimum: amount, time, wallet, payer's first name. Encrypt the payload with a shop key shared by QR at pairing, so Firestore holds ciphertext only (inference; cheap to build). |

### Play financial-features declaration
The form is mandatory for every app, and it has a "My app doesn't provide any financial features" option ✅. A read-only announcer moves no money, lends nothing and gives no advice, so "none" is the natural answer; "Other" is the cautious fallback if a reviewer objects (judgement, not settled by the text). The declaration is per app, and the personal money-log mode "relates to the management of money", so once that mode ships the answer tilts to "Other". Keep "loan", "credit" and wallet brand names out of the title. No licence uploads apply.

### Tier B cost (Firestore, Standard edition, no Functions)
- Unit prices verified: free 50K reads + 20K writes a day; then $0.03 per 100K reads, $0.09 per 100K writes (default table).
- Dossier math re-checks (200 writes + 600 reads per shop-day → ~83–100 shops on Spark; ~$0.011 per shop-month on Blaze).
- **But the Spark ceiling is optimistic.** A staff screen that re-attaches its listener re-reads the day's events. With 3 staff phones × 5 re-attaches × ~100 events, reads are ~2,100 per shop-day, so Spark holds **~25 shops** (EST), or ~80 with delta queries.
- A Spark hard stop mid-day silently kills staff screens, which is dangerous for a verifier. **Start the relay on Blaze with a budget alert.** Cost stays trivial: **~$0.01–0.03 per shop per month**, about $10–25 per 1,000 shops (EST), against a R$3.99 or ₹99 monthly price.

### Willingness to pay
Merchants do pay in this category, but the evidence is mixed: AlertBox's revenue comes from autopay that users resent, the Indian leader is free, and PIX VOZ (R$3.99/month) has 1K+ installs. A one-time price to merchants is untested. The weekend price test in the dossier (§8, step 4) settles it; add an India arm (₹149 lifetime vs free with staff relay at ₹49/month).

### Does the engine power several products?
Yes, as one Kotlin module (listener + allow-list + template table + dedup + golden-fixture tests):
1. Merchant counter screen + day book (this idea).
2. Personal no-SMS money log (a mode of the same app).
3. S09 gig take-home meter (earning notifications; never read platform screens).
4. S10 hook: "Split this ₹1,200?" from a payment notification.
5. Subscription-renewal detector; S02 Scam Shield signals.

Limits: ship **one app with modes or clearly different listings** (repetitive-content rule); and listener policy + Android 15 redaction is one shared failure point for all of them.

### Spot-checks
- ✅ AlertPay 13.8M installs, 1.7M MAU, +137K/week (AppGoblin page says exactly this; estimates).
- ✅ Declaration text: "Even developers with apps that do not offer any financial features must complete this form" (Play 13849271).
- ✅ SMS exception row "SMS-based money management – For example, apps that track and manage budget", conditional on "no alternative method"; "Text to voice" listed as invalid (Play 10208820).
- ✅ Android 15 "OTP Redaction… untrusted apps that implement a NotificationListenerService".
- ✅ Firestore $0.03 / $0.09 per 100K and free quotas. ⚠️ "Spark covers 80–100 shops" is a best case (see above).

### Verdict: KEEP-WITH-FIXES
India first (testable), honest pricing, staff relay as the paid feature, then NG/BR/PE by tester dumps.

### Score
Scored for the India-first plan: P4 G2 R5 W3 B4 F4 → 6 + 3 + 5 + 3 + 4 + 4 = **25.0** (unchanged). What changed is the order of markets. Scored for the dossier's Brazil/Peru/Nigeria-first plan it would be about 24.0 (G3, R4, B3: wider gap, smaller reach, parser upkeep on apps the builder cannot test).

### Card (draft)
**"Paid?" counter screen (Tier A; staff relay Tier B).** Shopkeepers are shown fake payment screenshots; AlertPay's 13.8M installs show they already want the phone to confirm payments. Leaders either bill by resented autopay (AlertBox) or only announce. Ours reads the merchant's own bank-app notifications on-device: type the amount, see green "received" or amber "not seen yet", plus a day book. Pay once, no account, no SMS permission. Paid extra: relay to staff phones (Firestore, about $0.02 per shop a month). Key risk: bank wording changes and Android 15 redaction; fix with data-driven templates and per-country device tests. Weekend test: notification-dump build to 15 merchants plus a listing A/B of "voice alert" vs "don't fall for fake screenshots".

---

## 2. T4 – Loan-app shield

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **Play will treat it as an "accessory loan or credit app (loan calculators, loan guides, etc.)"**, which bans QUERY_ALL_PACKAGES, READ_CONTACTS and media permissions ✅. Loan-keyword apps in IN/ID/NG/KE also face extra automated scrutiny (own knowledge). | Design already avoids the banned permissions. Avoid lender-style wording ("instant", "cair", "approved loan"), link to no lender, take no referral money. |
| 2 | **The installed-app audit is the exposed feature.** The dossier's plan (launcher-intent `<queries>` to see every app) is a way to get the full inventory without the permission. Play says the installed-app inventory is "personal and sensitive" however it is queried, tells developers to use "finite, targeted queries", and denies the security exception to anything loan-related ✅. A reviewer may see a loan-themed app listing all apps as the banned behaviour (inference). | **Split the product.** Loan-themed part needs no inventory: search/share-in lender check, evidence log, complaint templates, warn-contacts script. Put the device audit in **Scam Shield (S02)** under security framing (inference: Play's page names "antivirus apps" among permitted uses of broad app visibility, while loan-related use is excluded; not a guarantee of approval), or use targeted `<queries><package>` entries for known watch-list packages only. |
| 3 | **Overlay "before you grant" warning will not show over the system permission dialog** on current Android (own knowledge; dossier also doubts it). | Warn when the flagged app opens, or at install time by notification. Drop the Accessibility route. |
| 4 | **Lists have names, not package IDs; India's list (~1,600) sits behind a JavaScript report; Kenya's PDF link is 404.** Monthly hand upkeep for a no-revenue app. | Start with Nigeria (scrapeable ✅) and Indonesia (94 lenders). Say "not found on list dated X", never "illegal". Add India only if the report exports cleanly. |
| 5 | **Regulator names in the listing.** Play bans apps that "falsely claim affiliation with a government entity" ✅. | Plain "not affiliated with OJK/FCCPC/RBI", source link and list date on every result; no logos. |
| 6 | **No money.** Users are in debt distress; ads would be loan ads. | Treat as a free trust module that feeds Scam Shield, where the adult child is the buyer. Optional: paid "complaint pack" PDF is not advised; a tip jar is fine. |
| 7 | **A regulator or Sanchar Saathi (21.5M installs) could add a lender check.** | Speed and languages (Bahasa, Hausa, Yoruba, Swahili, Hindi) are the edge; the evidence log and complaint flow are things regulators do not build. |
| 8 | **Remote Config is no longer free without limit.** | Verified: 100K fetches a day free per project from 1 Sep 2026, then $0.06 per 10K. Lists change monthly, so bundle them in the APK and refresh by app update or a static JSON file. That makes this pure **Tier A**. If Remote Config is used: 24–72 h fetch interval → free to ~100–300K DAU; 500K DAU at daily fetch ≈ $72/month. The quota is per project, so do not share FeedBlock's project. |

### Play policy summary (requested focus)
- Financial-features declaration: answer "no financial features" or "Other"; never tick any loan feature, which would trigger licence uploads in IN/ID/NG/KE/PH/PK.
- No SMS, call-log or contacts permission anywhere: evidence comes in by share-sheet and Photo Picker; contacts are warned through the user's own WhatsApp.
- Contacts policy from 27 Jan 2027 (API 37+) does not bind this design ✅ and is a useful hook in the listing copy.

### Spot-checks
- ✅ Remote Config pricing: "Starting September 1st 2026… Up to 100,000 fetch requests per day at no cost… $0.06 per 10,000 requests"; Spark throttles on day 31 after first exceeding.
- ✅ Play 9876821: accessory loan apps "prohibited from accessing sensitive data"; the eight banned permissions include QUERY_ALL_PACKAGES and READ_CONTACTS.
- ✅ FCCPC page: five tables; my row count gives ~526 approved, ~35 conditional, ~112 watchlist, ~54 delisted, ~33 waivers.
- ✅ Contacts restriction "Effective January 27, 2027… Apps that target Android 17 or higher (API level 37+)".
- ⚠️ "Launcher-intent `<queries>` is the compliant less-broad method": the policy text points the other way for a loan-themed app (targeted queries are what Play asks for). Treat as unverified risk, not a safe path.
- ⚠️ Search demand: autocomplete proves the phrasing exists, not volume; `gl` barely changed results (dossier admits this). Reach stays 4 on the harm numbers (21,249 complaints; 300M+ installs of removed apps).

### Verdict: PIVOT-TO a module
1. "Loan apps" tab inside Scam Shield (audit under security framing).
2. A free static web checker (GitHub Pages) for the exact search phrases.
3. A standalone Android listing only for Indonesia/Nigeria, without the inventory audit, if the web checker shows traffic.

### Score
P5 G4 R4 W1 B3 F3 → 7.5 + 6 + 4 + 1 + 3 + 3 = **24.5** (unchanged). What changed is the shape: module + web checker, with the audit moved to Scam Shield. Strong niche pick for impact, weak for income.

### Card (draft)
**Loan-app shield (Tier A; niche, free).** Illegal lending apps shame borrowers to their contacts; Indonesia's regulator logged 21,249 complaints in 2025 and Google removed 93 such apps (300M+ installs) after one study. People search "cek pinjol legal" and "fccpc approved loan apps", yet Play returns only lenders. Ours: check a lender against the official list (bundled, dated), keep an evidence log by share-sheet, and produce a ready complaint in local languages; no contacts or SMS access. Key risk: Play's loan-app rules and the installed-app audit; fix by keeping the audit inside Scam Shield and never calling a lender "illegal". Money: none; it builds trust. Weekend test: a one-page web checker for Nigeria and Indonesia plus a $20 search-ad test.

---

## 3. S10 – Split without caps

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **An excellent free rival exists.** Tricount: 18.3M installs, 4.76★, listing says "No ads, no limits, no subscriptions", works offline ✅. Splitkaro also says no limits. | Not a hard blocker: gaps remain (no UPI or Pix settle-up, export removed, users doubt its balances). Lead with **settle-up**, not "no caps". |
| 2 | **Google Pay India may already split bills inside the UPI app.** Its listing copy does not mention it and a help-centre search page returned nothing readable; status **not verified**. It is the main India threat. | Works only inside one app and one group; ours is app-neutral (QR works with any UPI app) and tracks a whole trip. Verify GPay's feature before building. |
| 3 | **UPI deep links to a personal UPI ID get declined** ("declined due to security reasons", PhonePe and GPay) ✅. Scanned QR is reported to work, but the evidence is from 2021–24. | QR first, "copy UPI ID + amount" second. The 5-phone ₹1 test in the dossier is a go/no-go gate before any other work. |
| 4 | **One-phone local mode kills the viral loop**, and file/QR merge between phones is clumsy. | Add Tier B live groups by link with anonymous auth (no signup). Also put the app name on every shared summary and QR card. |
| 5 | **Lowest willingness to pay of the four.** Free rivals; India ~$0.03 IAP per download. Splitwise earns an estimated $50K+ a month, but from a 35.8M base. | Keep the core and export free; sell a ₹49–79 trip pass and ₹149–199 lifetime for extras (receipt photos, recurring flat bills, PDF). Expect small income. |
| 6 | **Low engine reuse** (no Accessibility/overlay). | Reuse Billing, AdMob, localisation, tests. Optional hook from the S07 engine: "Split this payment?" from a payment notification (later, opt-in). |
| 7 | **Sideways: Brazil.** No Pix settle-up in Tricount either. | A static Pix "copia e cola" code per debtor can be generated offline (own knowledge; not researched tonight). Same design, pt-BR listing, higher pay per user. |

### Play financial-features declaration
The app only draws a QR or opens the user's own UPI app; it moves no money. Answer "no financial features"; fallback "Other". Avoid NPCI/UPI logos until brand rules are read.

### Tier B cost (Firestore, Standard edition)
- Free quota and default prices verified ($0.03 reads / $0.09 writes per 100K). ⚠️ The dossier's Mumbai row ($0.035 / $0.104) appears in the page data, but I could not confirm the row label, so treat it as likely.
- Arithmetic re-checks: with delta queries ~100 reads per group-day → **Spark to ~500 active groups a day (~2,000 DAU)**; Blaze **~$0.2 a month at 10K MAU, ~$9 at 100K MAU** (EST). A naive listener design is ~9× worse (Spark breaks near 230 DAU), so delta sync is not optional.
- The Spark quota resets around midnight Pacific, so a stop would hit in the Indian afternoon. Move to Blaze with a budget alert before ~1,500 DAU.

### Spot-checks
- ✅ Tricount 18.3M installs, 943K MAU, description "No ads, no limits, no subscriptions". ⚠️ AppGoblin also flags "Ads: Yes" and "ad-supported"; the listing claim is the better source, but the conflict stands.
- ✅ Stack Overflow 79045905 exists (305 views, Oct 2024) and says both PhonePe and GPay "failed" with the decline message (read through the Stack Exchange API).
- ✅ Firestore listener billing rule ("disconnected for more than 30 minutes… as if you had issued a brand-new query").
- Not re-checked: Splitwise review counts, Settle Up prices.

### Verdict: KEEP-WITH-FIXES (low priority, quick build)
Reposition as "settle the trip by UPI QR, no signup, export free". Build only after the 5-phone QR test passes and GPay's split feature is checked. A good second or third app, not the lead.

### Score
P4 G2 R4 W2 B5 F3 → 6 + 3 + 4 + 2 + 5 + 3 = **23.0** (was 22.0). Changed: build 4→5 for the Tier A core. Tricount is counted once, in the gap score.

### Card (draft)
**Trip split with UPI QR (Tier A; live groups Tier B).** Splitwise caps free users at a few expenses a day; 34 of 71 low-star India reviews name the paywall. Tricount is free but has no UPI, removed export, and users doubt its balances. Ours: no signup, offline, clear "why you owe this", a per-person UPI QR to settle in any UPI app, free CSV export. Optional live groups on Firestore cost about $0.2 a month per 10K users. Key risk: UPI apps decline links to personal IDs, so QR comes first; test on five phones before building. Money is small: a ₹49–79 trip pass or ₹149 lifetime. Weekend test: listing with three screenshot angles plus the ₹1 QR test.

---

## 4. T2 – SME staff ledger ("StaffKhata Local")

### Objections and fixes

| # | Objection | Fix or angle |
|---|---|---|
| 1 | **"Offline, no login" is already free.** Daily Attendance App – Offline: 10K+, 4.7★, no ads, no IAP. A Khatabook-package app has 5M+ installs, free. | Win on what small apps lack: monthly-salary logic (26/30-day bases, advances carried forward), payslip PDF to WhatsApp, 9+ Indian languages, importer from PagarBook/SalaryBox exports, and second-phone sync. |
| 2 | **Local-only data loss is the mirror image of data hostage.** A lost phone means lost wage records and 1★ reviews. | Android Auto Backup (25 MB, free) plus a weekly reminder to export a backup file; show "last backup" on the home screen. Scheduled writes to cloud folders through the system file picker are not reliable (own knowledge), so do not promise silent Drive backup. |
| 3 | **Do SMEs really pay more?** List prices are 10–100× consumer (SalaryBox ₹1,350 + ₹27 per user a month ✅; PagarBook ₹15,000 quotes ✅). But that buys cloud, GPS/selfie attendance and sales support. By AppGoblin estimates SalaryBox earns $10K+ a month, less than consumer Splitwise at $50K+. **No local-first staff app has proven payers.** | Do not assume. The 10-owner interview and ₹699 ask in the dossier is the test. Price to the self-serve anchor: HajariBook ₹99 a month (25 workers), ₹299 (5 managers) ✅. |
| 4 | **The supervisor case needs a second phone**, so pure Tier A loses contractors and multi-site owners. | Tier B sync as the subscription (it is a running service, so a subscription is honest). Keep single-phone use free of any cloud. |
| 5 | **Subscription must use Play Billing** (service fee applies; rate not checked tonight), and SMEs expect human support. | Fine at this price. Offer WhatsApp support hours for subscribers; that alone is a differentiator against sales-team incumbents. |
| 6 | **Wording risk: "advance" or "loan" entries.** Play defines Earned Wage Access as a financial service. | The app only records advances the employer gave; it moves no money. Declare "no financial features", list under Business, say "advance given", never "salary advance service". |
| 7 | **Statutory register claims.** | Label reports "for reference", not statutory forms. |
| 8 | **Distribution: Play search is owned by PagarBook/SalaryBox.** | Target "pagarbook alternative free" (autocomplete exists), Hindi/regional keywords, and YouTube review comment threads. Sideways: HajariBook's price page lists Pakistan, Qatar, Saudi Arabia, UAE, Sri Lanka and South Africa currencies ✅, so Gulf and South Asia are real markets for the same app (Urdu/Bangla/Arabic via the localisation pipeline). |

### Tier B cost (Firestore, Standard edition)
- Verified: 50K reads + 20K writes a day free; $0.03 / $0.09 per 100K (the dossier used US-default prices; Mumbai is likely ~15% higher, which changes nothing).
- Arithmetic re-checks: ~25 writes + ~60 reads per shop-day → **Spark to ~800 daily-active synced shops**; Blaze **≤ $1.5 a month per 1,000 shops** (less in practice, since the daily free quota still applies). A ₹99 monthly price covers this several hundred times over.
- No phone-OTP sign-in on Spark, so pair by invite code with anonymous or Google sign-in.

### Spot-checks
- ✅ SalaryBox pricing: Starter "₹1,350/mo + ₹27/user/month, billed quarterly", Business "₹2,700/mo". ⚠️ Dossier omitted that Business also adds ₹67.5 per user a month.
- ✅ HajariBook: ₹99 / ₹299 / ₹699 / ₹999 a month; managers 5 / 10 / 20.
- ✅ PagarBook iOS India review, 2026-08-21: "forcing me to take a premium of ₹15,000… If I don't take it, my entire data will be lost". Latest page: 42 of 50 reviews are 1–3★.
- Not re-checked: Play install buckets, the offline app's "no IAP" status.

### Verdict: KEEP-WITH-FIXES
Best willingness-to-pay of the four, lowest policy risk (no special permissions). The gap is trust and migration, not features, so it stands or falls on the interview test.

### Score
P4 G2 R4 W3 B4 F4 → 6 + 3 + 4 + 3 + 4 + 4 = **24.0** (was 25.0). Changed: build 5→4 (salary edge cases, XLSX, importer and backup safety are real work).

### Card (draft)
**Staff attendance and pay register (Tier A; second-phone sync Tier B).** Small employers say their records are held hostage: "premium of ₹15,000… or my entire data will be lost" (PagarBook review, Aug 2026); 42 of its latest 50 iOS reviews are low-star. Incumbents are cloud tools sold by sales teams; free offline apps lack monthly-salary logic and languages. Ours: one-tap attendance, advances, payslip PDF to WhatsApp, Excel export free forever, no login, 9+ Indian languages. Paid: lifetime Pro ₹499–999; sync for a manager's phone ₹99 a month (Firestore, free to about 800 shops). Key risk: nobody has proven owners pay for a local app; test first. Weekend test: interview 10 shop owners and ask for ₹699.

---

## 5. Cross-idea notes

**Willingness to pay, ranked (evidence quality in brackets):** T2 staff ledger (self-serve SME prices exist; local-first payers unproven) > S07 merchants (subscriptions exist but resented; one-time price untested) > S10 consumers (free rivals) > T4 (none). "Merchants pay more than consumers" is true for list prices only; in every case the weekend test is what settles it.

**Policy risk, lowest to highest:** T2 (no special permissions) < S10 (UPI brand use, QR only) < S07 (notification access: unwritten policy, Android 15 redaction) < T4 (loan-app classification, app inventory).

**Firebase, one line each (Firestore Standard, verified unit prices):**
- S07 staff relay: Spark ~25–80 shops; go Blaze early; ~$10–25 a month per 1,000 shops.
- T2 sync: Spark ~800 shops; then ≤ $1.5 a month per 1,000 shops.
- S10 live groups: Spark ~2,000 DAU with delta sync; ~$0.2 a month at 10K MAU.
- T4: no Firebase needed; if Remote Config is used, 100K fetches a day free per project.
- All Tier B: no Functions means no push; screens update only while open. Use separate Firebase projects per app so quotas do not collide.

**Merges:**
- S07 merchant counter + personal money log = one app, two modes.
- T4 = a tab in Scam Shield (S02) plus a web checker; not a separate revenue app.
- S07 + T2 could later share a "shop day book" (payments in, wages out), but ship them separately first: different buyers and search terms.
- S10 can take the S07 engine as an optional "split this payment" hook.

**Sequencing (my view):** T2 first if the interviews pass (fastest, safest, best pay). S07 second, India-first, because the engine unlocks several later products. S10 as a quick filler. T4 as a module whenever Scam Shield is built.

**Code shared with FeedBlock:**
- All four: Play Billing, 78-language pipeline, Robolectric tests, Compose kit, no-signup brand.
- S07: special-access onboarding and OEM battery-kill guidance (closest to FeedBlock's engine).
- T4: app-listing UI; Usage-access + overlay only if the audit lives in Scam Shield.
- S10 and T2: no engine reuse; plain CRUD.

**Not verified tonight (carry into the report as open):** GPay India split feature; built-in voice alerts in Paytm/BharatPe/OPay/Moniepoint apps; whether Nearby Connections is reliable enough for the same-premises relay; Mumbai Firestore price row; whether Play accepts a launcher-intent app listing in a loan-themed app; Pix static-code generation rules.
