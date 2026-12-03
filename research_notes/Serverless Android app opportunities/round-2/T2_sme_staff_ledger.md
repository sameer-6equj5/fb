# T2 / L22 "StaffKhata Local": SME staff attendance + advances + salary register (Tier A, optional Tier B owner+manager sync)

Researched 2026-11-18, 05:24–05:45 IST. Sources reached tonight: Google Play search + detail pages (curl'd HTML, parsed; Play was reachable this round), Apple App Store India search/lookup/review RSS, AppGoblin (5 app pages; one 429 and several 404s on guessed package names), vendor pricing pages (SalaryBox, HajariBook, PagarBook), Google suggest (gl=in), developer.android.com, cloud.google.com/firestore/pricing, firebase.google.com/pricing, Play Payments policy. Review counts are my regex tallies over the latest ≤150 iOS India reviews (approximate). Play detail pages show only ~3 reviews each, so most review-share stats are iOS-side.

---

## 1. Verdict snapshot

**KEEP, with a positioning pivot:** "Hajri + pagar register for owners who mark attendance themselves; pay once; Excel/PDF export free forever; optional paid sync for a second phone (manager)". The category on Android is large (PagarBook 10M+, SalaryBox 5M+, "Attendance Register" 5M+, FactoTime 1M+ installs). The paid incumbents' data hostage and renewal price hikes are documented in reviews. But **"offline, no login" alone is no longer a gap.** Several small Android/iOS apps already claim it (e.g. "Daily Attendance App - Offline", 10K+ installs, 4.7★). So the wedge has to be trust/brand + migration import from PagarBook/SalaryBox + regional languages + an owner+manager sync tier.

**On WTP:** SMEs pay roughly 10–100× consumer prices (SalaryBox ₹1,350–₹2,700/mo, est. $10K+/mo Play IAP; HajariBook self-serve ₹99–₹999/mo). That money buys cloud HRMS and multi-user features. For a local-first ledger, plan ₹499–₹999 lifetime plus a **₹99–₹199/mo owner+manager sync tier** (Tier B, Spark-free up to ~800 active shops), not ₹15,000.

---

## 2. Demand evidence (4 independent kinds)

**(a) Install volume of the category on Google Play India (Play detail pages, fetched 2026-11-18)**
- PagarBook (com.gyantech.pagarbook): **10M+**, 4.4★ / 92K reviews, updated Nov 16 2026. [Play](https://play.google.com/store/apps/details?id=com.gyantech.pagarbook)
- SalaryBox (in.product.salary): **5M+**, 4.3★ / 11.7K, updated Oct 31 2026. [Play](https://play.google.com/store/apps/details?id=in.product.salary)
- "Attendance Register Staff App" (com.khatabook.attendanceregister, developer shown as "utility labs"): **5M+**, 4.3★ / 21.6K. [Play](https://play.google.com/store/apps/details?id=com.khatabook.attendanceregister)
- FactoTime: **1M+**, 4.8★ / 5.26K. [Play](https://play.google.com/store/apps/details?id=com.factotime.attendance.app)
- SuperManage: **500K+**, 4.4★ / 9.5K. [Play](https://play.google.com/store/apps/details?id=com.appigizer.Attendance)
- HajariBook: **100K+**, 4.4★ / 4.28K. [Play](https://play.google.com/store/apps/details?id=com.fiveone.labour)
- AppGoblin estimates for scale (2026): PagarBook ~216K MAU, first released Jun 2020. [AppGoblin](https://appgoblin.info/apps/com.gyantech.pagarbook) HajariBook ~36K MAU, revenue <$10K/month, ads 100%. [AppGoblin](https://appgoblin.info/apps/com.fiveone.labour)
- Vendor claim (unverified): PagarBook says "1M+ registered SMEs", 650+ districts, 10+ languages. [pagarbook.com](https://pagarbook.com)

**(b) Review complaint shares: data hostage, price hikes, data loss (iOS India RSS, latest 150, Nov 2026)**
- PagarBook iOS 3.1★ / 460 ratings. **93/150 latest reviews are 1–3★.** In the last 12 months, **30 of 36** were low. Regex themes among the low reviews: bugs 25, pay/premium 20, data/lost 10.
  - "forcing me to take a premium of ₹15,000… If I don't take it, my entire data will be lost" (1★, 2026-08-21)
  - "They don't allow you to download your data if subscription is over" (1★, 2025-09-01)
  - "randomly block your account then say either you purchase the subscription or loose your data" (1★, 2025-07-29)
  - "sold it at discount of 73k and now they are asking 83k for yearly subscription… Better to buy eSSL" (1★, 2026-02-04)
  - "WITH UPDATION THEY MADE DISASTER WITH OUR COMPLETE SALARY RECORD OF 2 years" (1★, 2025-02-12)
  - Source: [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1547809321/sortby=mostrecent/json), [App Store](https://apps.apple.com/in/app/id1547809321)
- PagarBook on Android (Play page, visible reviews):
  - "use this app just as backup. always try to note down details in excel and store it in safe drive. utmost request not to rely on this app" (2026-09-03)
  - "loan section… in the evening… every loan balance was 0 zero" (1★, 2026-09-06)
  - Source: [Play](https://play.google.com/store/apps/details?id=com.gyantech.pagarbook)
- SalaryBox iOS 3.66★ / 391 ratings. **27/150 low** overall but 12/98 in the last 12 months. Pay-related complaints were 9 of the 27.
  - "purchased… 3800/- rs including gst but now… renewed… asking to pay around 18000/-" (1★, 2025-09-17)
  - "increase their price upto 500% every year… once you are bound u will be blackmailed" (1★, 2026-02-05)
  - "subscription which will cost ₹1700 and there is no other way" (3★, 2026-01-04)
  - "my data and my important records are totally erased" (1★, 2025-05-29)
  - Source: [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1561227180/sortby=mostrecent/json)
- FactoTime on Android (Play page, 2026-10-12): "As soon as I cancelled my subscription, I was immediately cut off from accessing my historical paid data. They expected me to manually download years of monthly reports… within just 24 hours." [Play](https://play.google.com/store/apps/details?id=com.factotime.attendance.app)
- HajariBook iOS 4.62★ / 817 ratings, only 7/40 low. Its users are comparatively happy, and it is cheap (₹99–₹999/mo). [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1661537437/sortby=mostrecent/json)

**(c) Search phrasing (Google suggest, gl=in, 2026-11-18)**
- These autocompletes exist: "pagarbook alternative", **"pagarbook alternative free"**, "pagarbook pricing", "salarybox alternative".
- So do "staff attendance app free / free download / mod apk", "labour attendance app free download / mod apk", "hajri app kaun sa hai", "हाजिरी ऐप डाउनलोड", "salary register format in excel / as per factory act", "labour hajri card pdf / register / book", and "khatabook staff attendance".
- The "mod apk" and "free" variants show paywall-avoidance. The "excel/pdf register" variants show that Excel and paper are the incumbent alternatives.
- "staff attendance app offline", "hajri app offline" and "attendance app without login" return **no suggestions**. Users don't search for "offline" as such, so the offline property must be sold inside the listing, not via the keyword.
- Source: suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=… (queries listed above)

**(d) New-entrant velocity: a 2026 wave of indie offline/no-login staff apps**
- LaborRegister (iOS, released 2026-08-18): "100% Offline", "No Login Needed", JSON backup to iCloud/Drive. It reached **132 ratings, 4.6★ in ~3 months**, has no IAP and contains ads. One review asks to "add date of joined of labour, shift & Date of exit". [App Store](https://apps.apple.com/in/app/id6801300957), [support page](https://apps2029.github.io/support_laborregister.html)
- ApnaStaff (household maid/cook register, "no login", offline): 50 ratings, 4.7★, launched 2026-04. [lookup](https://itunes.apple.com/lookup?id=6761162442&country=in)
- iOS "staff attendance salary" search also shows StaffBee, Grihini, Haazri, Staff Book, MaidCircle and Staff Attendance & Payroll, all released 2025–26 with 0–4 ratings. [iTunes search](https://itunes.apple.com/search?term=staff+attendance+salary&country=in&entity=software&limit=10)
- Inference: indie devs see the same gap. Velocity like LaborRegister's shows that local-only is acceptable to a real slice of owners, but the space is getting crowded fast.

**Other SME "data hostage" tools (surprising leads)**
- myBillBook (GST billing) iOS 4.54★ / 3,273. **104/150 latest are low**, 36 of them pay-related.
  - "Download your data before expiry of subscription!! They are not giving my business data once I refused for renewal" (1★, 2024-02-22)
  - "subscription का price ₹800 से बढ़ाकर ₹4000+GST कर दिया" ("raised the subscription price from ₹800 to ₹4000+GST"; 1★, 2025-09-15)
  - "They discontinued offline Desktop app… The primary reason we opted this s/w is for offline billing" (1★, 2024-11-19)
  - "purchased a 5-year subscription" (2026-03-10)
  - Source: [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1612498254/sortby=mostrecent/json)
- Vyapar iOS 3.59★ / 1,241: 29/150 low, 13 pay-related ("Misleading Subscription Plans and Hidden Charges", 2026-11-03). [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=6478382307/sortby=mostrecent/json)
- OkCredit: "force me to pay 99/month to access my data" (2026-09-21) (Round 1 [02]). [feed](https://itunes.apple.com/in/rss/customerreviews/id=1488748286/sortby=mostrecent/json)

**Is local-only acceptable to shop owners? Partly: yes for the owner-marks-it-himself segment, no for multi-supervisor contractors.**
- *For:*
  - LaborRegister got 132 ratings, 4.6★ in ~3 months despite being offline/no-login, English-only and iOS-only. [App Store](https://apps.apple.com/in/app/id6801300957)
  - The Android offline app has 10K+ installs, 4.7★/109, and ~3.8K MAU (AppGoblin est.). [Play](https://play.google.com/store/apps/details?id=com.devravik.attendassist), [AppGoblin](https://appgoblin.info/apps/com.devravik.attendassist)
  - PagarBook users already keep a local Excel copy ("use this app just as backup… note down details in excel"). [Play](https://play.google.com/store/apps/details?id=com.gyantech.pagarbook)
  - Paper/Excel registers remain the fallback ("salary register format in excel", "labour hajri book/register" suggestions).
  - LaborRegister's own reviews contain no "sync"/"second phone" requests (13 reviews, so a small sample). [feed](https://itunes.apple.com/in/rss/customerreviews/page=1/id=6801300957/sortby=mostrecent/json)
- *Against:*
  - Every scaled incumbent is cloud + multi-user. HajariBook sells tiers by **manager count** (Growth: 5 managers; Power: 10; Business: 20) and markets "owner and supervisor roles… supervisors can mark attendance for their assigned sites only". [pricing](https://hajaribook.com/pricing), [Play](https://play.google.com/store/apps/details?id=com.fiveone.labour)
  - PagarBook/SalaryBox sell staff self-attendance (selfie/GPS/face), which is inherently cloud. [salarybox.in/pricing](https://salarybox.in/pricing)
- *Caveat on the offline app's installs:* at least one review is from an employee tracking his own attendance ("I M Not a Owner But I Can Teck Care Of My Attendance"). So its installs are not all owners, and its "household workers" positioning blurs SME vs consumer. [Play](https://play.google.com/store/apps/details?id=com.devravik.attendassist)
- *Inference:* ship local-only for single-location shops with ≤25 staff where the owner marks attendance, and households. Make owner+manager sync (Tier B) the first paid upgrade for contractors and multi-site owners. The absence of sync requests in LaborRegister's reviews is weak evidence (n=13), so field interviews must measure the supervisor share (see §8).

---

## 3. Competitors verified (Android unless noted)

| App | Store link | Installs | Rating | Price model | Account needed? | Last update | Biggest weakness (reviews) |
|---|---|---|---|---|---|---|---|
| PagarBook | [Play](https://play.google.com/store/apps/details?id=com.gyantech.pagarbook) | 10M+ (AppGoblin ~216K MAU) | 4.4★/92K (iOS 3.1★/460) | Free to start; premium sold by sales team (₹15,000 quote; 73k→83k/yr for a larger account); iD hardware ₹18,000+GST one-time ([site](https://pagarbook.com)); AppGoblin: IAP No | Yes ("Registration"; OTP method not verified) | Nov 16 2026 | Data held hostage on non-renewal, data loss after updates, sales pressure |
| SalaryBox | [Play](https://play.google.com/store/apps/details?id=in.product.salary) | 5M+ (AppGoblin ~414K MAU, first release 2020-01-04) | 4.3★/11.7K (iOS 3.66★/391) | Starter ₹1,350/mo (quarterly; list ₹1,500) + ₹27/user; Business ₹2,700/mo; 33% off annual; no free plan, 7-day trial ([pricing](https://salarybox.in/pricing)); Play IAP ₹100–200; AppGoblin est. revenue **$10K+/month, 100% IAP** ([AppGoblin](https://appgoblin.info/apps/in.product.salary)) | Yes (contact number to register, per iOS review) | Oct 31 2026 | Renewal hikes 400–500% (₹3,800→₹18,000), features cut after payment |
| Attendance Register Staff App | [Play](https://play.google.com/store/apps/details?id=com.khatabook.attendanceregister) | 5M+ (AppGoblin ~5.2M, ~375K MAU; first crawled 2025-11-28) | 4.3★/21.6K | Free; AppGoblin: no IAP, no ads ([AppGoblin](https://appgoblin.info/apps/com.khatabook.attendanceregister)): monetisation unclear | Not verified | Nov 11 2026 | Package is com.khatabook.* but the developer shows as "utility labs". The visible reviews read templated ("welding workshop", "dairy collection center"); treat with suspicion |
| FactoTime | [Play](https://play.google.com/store/apps/details?id=com.factotime.attendance.app) | 1M+ | 4.8★/5.26K | Subscription; IAP ₹350–₹8,500 per item | Yes ("Sign up your business") | Nov 12 2026 | History cut off on cancel, "24 hours" to download |
| SuperManage | [Play](https://play.google.com/store/apps/details?id=com.appigizer.Attendance) | 500K+ | 4.4★/9.5K | Not parsed | Not verified | Nov 16 2026 | Old reviews: payouts/advances missing (2019) |
| HajariBook | [Play](https://play.google.com/store/apps/details?id=com.fiveone.labour) | 100K+ (vendor: 450K+ incl. iOS) | 4.4★/4.28K (iOS 4.62★/817) | Free with ads; ₹99/mo (25 workers) · ₹299 (50 workers, 5 managers) · ₹699 · ₹999 + 18% GST ([pricing](https://hajaribook.com/pricing)) | Yes; owner + supervisor roles; cloud backup | Nov 10 2026 | Few complaints; ads in free tier; "compatibility across all mobile phones" |
| Daily Attendance App - Offline | [Play](https://play.google.com/store/apps/details?id=com.devravik.attendassist) | 10K+ (AppGoblin ~32K, ~3.8K MAU; first release 2025-03-31) | 4.7★/109 | Free: no ads, no IAP (Play page + [AppGoblin](https://appgoblin.info/apps/com.devravik.attendassist)); "No subscriptions" | **No** ("No account… 100% Offline… CSV export, backup") | Nov 10 2026 | Small; daily-pay focus ("add monthly payment like salary"); single device |
| My Attendance and Salary | [Play](https://play.google.com/store/apps/details?id=com.atul.myattendanceandsalary) | 10K+ | 3.9★/80 | Ads | Not verified | Aug 16 2026 | "ads… appear every time I want to mark attendance"; asks for PF/ESI |
| Staff attendance manager (PransuInc) | [Play](https://play.google.com/store/apps/details?id=com.pransuinc.staffattendancemanager) | 1K+ | 4.7★/8 | Ads + IAP ₹95–₹950 | Not verified | Nov 15 2026 | Asks for scheduled vs actual in/out time and late counts |
| Smart Attendance and Salary | [Play](https://play.google.com/store/apps/details?id=com.smartattendance.salary) | 500+ | 4.8★/23 | Ads | Not verified | Oct 1 2026 | Tiny |
| LaborRegister (iOS only) | [App Store](https://apps.apple.com/in/app/id6801300957) | n/a (132 ratings in ~3 months) | 4.6★ | Free, ads | No | Oct 22 2026 | No Android version found; English only |

Other Play listings seen in search (not opened): Synatso (3.8★), AttendancePay (4.3★), Staff Register: Hazri & Salary, Self Attendance & Salary Slip, QR Staff (4.1★), Staff Book (Auspo), SmartAttendance (VK Digital), Staff GPS Attendance Salary (3.5★), Self Attendance (4.4★). [Play search](https://play.google.com/store/search?q=staff%20attendance%20salary&c=apps&gl=in&hl=en). So Android has ≥15 apps, and the local-first ones are all small (≤10K+ installs among those checked).

Caveat: IAP ranges are the first "per item" range on each Play page. I kept them only where the "In-app purchases" label sat next to the app title (FactoTime, SalaryBox, PransuInc). The others may belong to "similar apps" blocks, so I dropped them.

---

## 4. Feasibility (Tier A core; Tier B optional)

**Tier A (all on-device)**
- Storage: Room/SQLite tables for staff, attendance-day, OT minutes, advance/payment, salary-rule and month-close.
  - Salary rules: monthly/daily/hourly pay, 26/30/actual-day month bases, half-day, double shift, paid leave, weekly off.
  - The data is tiny: 25 staff × 365 days ≈ 9K rows a year, well under 1 MB.
- Backup:
  - **Android Auto Backup**: free, up to **25 MB per app user**, end-to-end encrypted on Android 9+ with the device lock. It runs roughly nightly when the device is idle on Wi-Fi with backup enabled. Only the latest backup is kept, and restore happens at reinstall. [developer.android.com](https://developer.android.com/identity/data/autobackup)
  - Plus a user-visible JSON/ZIP backup via the SAF `ACTION_CREATE_DOCUMENT` to Drive/Downloads/WhatsApp (LaborRegister does the same).
  - Auto Backup is not user-readable, and "only the most recent backup is stored", so explicit export is needed for the "your data, always" promise.
- Exports:
  - Payslip PDF via `android.graphics.pdf.PdfDocument`, shared to WhatsApp with `ACTION_SEND`.
  - Monthly muster/attendance + salary register as CSV/XLSX. A hand-written minimal XLSX writer or a light library keeps the APK small.
- Staff import: the contact picker (`ACTION_PICK` on ContactsContract) needs **no READ_CONTACTS permission**.
- Migration (differentiator): parse the PagarBook/SalaryBox Excel report exports. PagarBook advertises downloadable "attendance register, salary register, wage register" ([pagarbook.com](https://pagarbook.com)). The exact formats are unverified, so this needs sample files.
- Security: BiometricPrompt app lock (salary data is sensitive; a staff member may borrow the owner's phone).
- Reminders: WorkManager daily "mark attendance" notification. POST_NOTIFICATIONS runtime permission is needed on Android 13+.
- No special permissions: no accessibility, location, SMS or contacts. minSdk 24 (Android 7) is plausible with Compose.
  - Global Android version share, Oct 2026: A16 25.4%, A14 15.3%, A15 14.7%, A13 11.8%, A11 10.5%, A12 9.6%. That is ~43.6% on ≤13, with the remaining older versions small. (Round 1 [11], via [Android Authority](https://androidauthority.com/android-distribution-numbers-october-2026-3729798); India-specific share not found; budget phones skew older.)
  - Note the round-1 finding that Spark has no phone-OTP auth and no Cloud Storage (Blaze-only since 3 Feb 2026), consistent with the anonymous/Google auth design below ([00_longlist §1.10](00_longlist.md)).
- Offline behaviour: 100% offline. Internet is needed only for Play Billing purchase/verification and optional sync.

**Tier B: owner + manager sync (Firestore on Spark, no Cloud Functions)**
- Auth:
  - Firebase Anonymous Auth on each phone, optionally linked to Google Sign-In. No phone OTP (it keeps the "no signup" feel and avoids SMS costs).
  - Spark includes Auth. SAML/OIDC is the only Auth item shown with a 50 MAU no-cost limit. [firebase.google.com/pricing](https://firebase.google.com/pricing)
- Data model:
  - `shops/{shopId}` holds `members{uid: role}`.
  - `shops/{shopId}/staff/{staffId}`.
  - `shops/{shopId}/months/{yyyymm_staffId}` holds a map of day → status/OT plus an array of advances, so one doc is updated per mark.
  - Pairing: the owner writes `invites/{6-digit code}` with `{shopId, role, expiresAt}`. The manager's app reads it and adds itself to `members`. Security rules check `get(invite)` and expiry.
  - Rules restrict the manager role, e.g. no editing of salary rates or past closed months.
- Offline: the Firestore Android SDK has offline persistence on by default, so marks queue locally and sync later. This suits weak site networks.
- Push: FCM *sending* needs a server or Cloud Functions, which are not on Spark. So use snapshot listeners while the app is open, and WorkManager periodic sync plus a local notification ("3 new marks by Raju"). No FCM needed.
- **Spark limits (verified):** 1 GiB stored, 50K reads/day, 20K writes/day, 20K deletes/day, 10 GiB egress/month; one free database per project. [Firestore pricing](https://cloud.google.com/firestore/pricing), [Firebase pricing](https://firebase.google.com/pricing)
- **Blaze prices (on-demand column for the default region shown on the pricing page; not confirmed to be asia-south1):** $0.03/100K reads, $0.09/100K writes, $0.01/100K deletes, storage $0.000205479/GiB-hour (≈$0.15/GiB-month). [Firestore pricing](https://cloud.google.com/firestore/pricing)
- **Math (my estimate):**
  - A 15-staff shop with 2 phones makes ~15 attendance writes + ~5 advance/edit writes ≈ **~25 writes/day**.
  - Listener reads by the other phone plus cold starts come to **~60 reads/day**.
  - The Spark ceiling is therefore 20K/25 ≈ **800 daily-active synced shops** (reads cap at 50K/60 ≈ 830).
  - Beyond that, per 1,000 synced shops per month: 750K writes ≈ $0.68 + 1.8M reads ≈ $0.54 + storage pennies, so **≈ $1.2–1.5/month per 1,000 shops**.
  - Conclusion: sync is a cheap add-on and any sync price (₹49/mo or ₹499/yr) covers it 100×. Blaze also needs a billing account; set budget alerts.

---

## 5. Play policy & legal risks

- **Play Billing required for the unlock/sync subscription.** "Business productivity software, and financial management software" are listed as cloud services needing Play billing, and users can't be steered to outside payment unless enrolled in the alternative/external programmes (Sections 8/9). PagarBook/SalaryBox selling via sales teams is their risk, not a model to copy. Mitigation: one-time "Pro" INAPP + optional "Sync" SUBS via Play Billing (reuses FeedBlock's code). [Payments policy](https://support.google.com/googleplay/android-developer/answer/9858738)
- **Data safety form / third-party personal data.** Staff names, phones and wages are personal and financial data of third parties. Play's Data safety help (verified tonight) says: "'Collect' means transmitting data from your app off a user's device." It also says data "only processed locally on the user's device and not sent off device… does not need to be disclosed as collected." So Tier A can declare no collection; user-initiated SAF export or WhatsApp share is not app transmission (my reading; check the page's user-initiated-transfer clauses). For Tier B, declare the Firestore storage, encryption in transit, and a deletion path. Mitigation: a "Delete shop & all cloud data" button. [Data safety help](https://support.google.com/googleplay/android-developer/answer/10787469)
- **Financial features declaration and the "loan/advance" wording.** Play's Financial Services page says "Any app that contains any financial features must complete the Financial features declaration form within Play Console." It defines personal loans as "lending money from one individual, organization, or entity to an individual consumer". Earned Wage Access apps (wage advances repaid via payroll deduction) must be in the Finance category and are "prohibited from accessing sensitive data, such as photos and contacts". The app only *records* employer-given advances and moves no money; whether record-keeping counts as a "financial feature" is not stated on the page. Mitigation:
  - Complete the declaration honestly (no lending, no EWA).
  - Use the Business category.
  - Say "advance (udhaar) given" rather than "loan" or "salary advance service".
  - Keep the contacts picker intent-based (no READ_CONTACTS).
  - [Financial Services policy](https://support.google.com/googleplay/android-developer/answer/9876821)
- **DPDP Act 2023.** The business owner is the data fiduciary for employee data. A local-only app means the developer processes none of it, which is a selling point. Whether the employment "legitimate use" exemption and the DPDP Rules timelines apply was not verified tonight. Mitigation: no analytics on staff fields; local encryption; consent text template for staff photos.
- **Statutory registers.** "Salary register as per factory act" queries show compliance demand. The app must say its reports are *not* statutory forms unless validated against the Code on Wages/state formats (not verified tonight). Mitigation: label "muster roll / wage summary (format for reference)".
- **Ads with financial data:** if AdMob is used, no ads on payslip/salary screens, to avoid accidental clicks and trust damage. One competitor gets "ads… appear every time I want to mark attendance" complaints. [Play](https://play.google.com/store/apps/details?id=com.atul.myattendanceandsalary)

---

## 6. Money

**Price anchors (India, 2025–26)**
- SalaryBox: ₹1,350–₹2,700/mo (~₹16K–₹32K/yr before the annual discount); first-year ₹3,800, then a ₹18,000 renewal quote. [pricing](https://salarybox.in/pricing), [reviews](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1561227180/sortby=mostrecent/json)
- PagarBook: ₹15,000 "premium" quote; ₹73K→₹83K/yr for a larger account; ₹18,000 + GST one-time hardware. [reviews](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1547809321/sortby=mostrecent/json), [site](https://pagarbook.com)
- HajariBook: ₹99–₹999/mo + 18% GST, priced by worker count and number of managers. [pricing](https://hajaribook.com/pricing)
- FactoTime: IAP ₹350–₹8,500 per item. [Play](https://play.google.com/store/apps/details?id=com.factotime.attendance.app)
- PransuInc (indie): IAP ₹95–₹950. [Play](https://play.google.com/store/apps/details?id=com.pransuinc.staffattendancemanager)
- myBillBook: ₹800 → ₹4,000+GST; 5-year plans exist. [reviews](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1612498254/sortby=mostrecent/json)
- OkCredit: ₹99/mo. (Round 1 [02])
- Consumer anchors from Round 1: ₹49–₹199.

**Answer: do SMEs pay far more than consumers?** Yes, roughly 10–100× consumer price points. Most of that is for cloud HRMS (selfie/GPS/face attendance, staff self-service, payroll compliance), often sales-assisted (PagarBook "sales" quotes; SalaryBox "account manager" reviews).
- Self-serve SME payments exist too. SalaryBox is estimated at **$10K+/month, 100% IAP** on Play ([AppGoblin](https://appgoblin.info/apps/in.product.salary)), and HajariBook sells self-serve tiers at ₹99–₹999/mo + GST priced by workers and managers ([pricing](https://hajaribook.com/pricing)). AppGoblin shows HajariBook <$10K/month and "ads 100%", but that estimate likely misses plans sold off-Play, so it is not evidence of low WTP.
- The **local-first** indie apps show no proven payers yet: the offline Android app has no IAP or ads; LaborRegister is free with ads. Their WTP is unknown rather than proven low.

**Recommended model (estimate)**
- Free: up to 5 staff, full attendance/salary, PDF payslips, **free CSV/Excel export always**.
- **Pro lifetime ₹499–₹999** (unlimited staff, multiple shops/sites, XLSX muster roll, migration import, app lock).
- **Sync ₹99–₹199/month or ₹999/yr** per shop (Tier B, owner + up to 3–5 managers). The anchor is HajariBook's self-serve ₹99 (25 workers) / ₹299 (5 managers) monthly tiers, which are the closest comparable. Sync is a running cost, so a subscription is defensible, and it stays honest if export remains free.
- No ads, or ads only on the free tier outside salary screens.
- Regions: India first; the same pattern fits Pakistan/Bangladesh (Urdu/Bangla "hazri"), and the Gulf (LaborRegister supports AED/SAR) is a lead.

**Realistic expectations (inference):** the category is large but crowded with free apps, and Play search ranking is dominated by PagarBook/SalaryBox. A solo dev might reach 10K–100K installs over a year with ASO in Hindi/regional languages (devravik's offline app is at 10K+). Lifetime conversion of 1–3% at ₹699 gives roughly ₹0.7–₹21 lakh over a year. This is an estimate with no direct data.

---

## 7. MVP build plan (solo dev, Kotlin/Compose)

**v1 (Tier A), ~4–5 weeks**
1. Staff CRUD, with contact picker and photo optional (1 wk).
2. Daily grid: one-tap P/A/½/OT/leave, bulk "all present", edit any past day (1 wk).
3. Salary engine: monthly/daily/hourly, month basis 26/30/actual, OT rate, advances/deductions, carry-forward, month close. Unit-tested with Robolectric/JUnit (1 wk).
4. PDF payslip + WhatsApp share; CSV/XLSX export; JSON backup/restore via SAF; Auto Backup rules (0.5–1 wk).
5. Play Billing lifetime unlock, localisation (Hindi, Marathi, Gujarati, Bengali, Tamil, Telugu, Kannada, Punjabi, Urdu first), BiometricPrompt lock (0.5 wk; reuses FeedBlock).

**v1.1:** PagarBook/SalaryBox Excel import (needs sample files); cashbook; multi-site.

**v2 (Tier B), +3 weeks:** Firestore sync, invite-code pairing, roles, conflict rules (last-write-wins per day cell), subscription.

**Reused from FeedBlock:** Play Billing module, 78-language localisation pipeline (a clear edge: incumbents claim "10+ languages", LaborRegister is English only), Robolectric test setup, Compose UI kit, privacy/no-signup brand copy, AdMob if desired. AccessibilityService/overlay are not reused.

---

## 8. Weekend validation test

1. **Saturday AM, field interviews.** Visit 10 businesses with 3–30 staff (kirana, tailoring, garage, restaurant, small clinic, construction contractor). Ask:
   - How do you record hajri/advance today: paper, Excel or app?
   - Does a manager mark it, or you?
   - Have you lost data or been asked to pay to see it?
   - Would you pay ₹699 once?
   - Count the share where the owner marks attendance himself (the local-only fit) vs a supervisor on another phone (the Tier B need).
2. **Saturday PM, a smoke-test Play listing.** Publish a pre-registration or closed-test listing in Hindi + English: "Hajri aur Pagar register: no login, data kabhi lock nahi, Excel free" ("Attendance and pay register: no login, your data is never locked, Excel export free"). Use the screenshots from mockups.
3. **Sunday, push traffic.** Post in 3–5 WhatsApp/Facebook groups for contractors and shop owners (local trade associations), and in the comment threads of YouTube videos that review PagarBook. Track pre-registrations and replies. Success bar (my heuristic): ≥50 pre-registrations or ≥3 of 10 owners saying they'd pay once.
4. Ask 2–3 current PagarBook/SalaryBox users for their exported Excel files, to scope the migration importer.

---

## 9. Key numbers

- Category on Play India: PagarBook **10M+**, SalaryBox **5M+**, Attendance Register **5M+**, FactoTime **1M+**. The local-first indie apps are tiny (offline app **10K+**, 4.7★; iOS LaborRegister **132 ratings in 3 months**).
- PagarBook iOS **93/150** low (30/36 in the last 12 months). SME prices run **₹1,350–₹2,700/mo** (SalaryBox) and **₹15K–₹83K/yr** quotes (PagarBook), vs ₹99–₹999/mo at the cheap end (HajariBook).
- Tier B sync fits Spark up to **~800 daily-active shops**, then costs about **$1.2–1.5/month per 1,000 shops**.

---

## 10. Re-score (1–5; longlist formula Total = 1.5·P + 1.5·G + R + W + B + F, max 35)

| Criterion | R1 (L22 row) | R2 | Δ | Why |
|---|---|---|---|---|
| P: Pain | 4 | 4 | 0 | Data hostage, 400–500% renewal hikes and data loss are real and recent (PagarBook iOS 30/36 low in the last 12 months; FactoTime "cut off… 24 hours"). But the incumbents' Play ratings are 4.3–4.4★, so the pain is concentrated in paying/renewing customers. |
| G: Gap | 3 | 2 | −1 | Searched: ≥15 Play apps. Offline/no-login apps already exist (devravik, 10K+, 4.7★; plus a 2026 iOS wave). The gap is trust + regional languages + migration import + owner+manager sync, not "offline". |
| R: Reach | 3 | 4 | +1 | Play: PagarBook 10M+, SalaryBox 5M+, Attendance Register 5M+, FactoTime 1M+ (AppGoblin MAU 216K–414K each); plus households with maids. |
| W: WTP | 3 | 3 | 0 | SMEs pay ₹1.2K–₹2.7K/mo (SalaryBox, $10K+/mo est. IAP) and ₹99–₹999/mo self-serve (HajariBook). Payers for local-first apps are unproven. |
| B: Build | 4 | 5 | +1 | CRUD + salary math + PDF/CSV; no sensitive permissions; v1 in 4–5 weeks. |
| F: Fit | 4 | 4 | 0 | Reuses Play Billing, the 78-language pipeline (an edge over English-only indies), Robolectric and the no-signup brand; no Accessibility/overlay reuse. |
| **Total** | **24.5** | **25.0** | **+0.5** | Evidence strength M-W → **S** (Play installs + iOS review shares + suggest phrasing + entrant velocity + vendor price pages). |

## 11. Open questions

- Android review shares for PagarBook/SalaryBox. Play detail pages expose only ~3 reviews, so the iOS samples may over-represent unhappy paying customers. Play shows 4.3–4.4★ overall.
- Who is behind "Attendance Register Staff App"? It uses the com.khatabook.* package name with developer "utility labs", has 5M+ installs and ~375K MAU (est.), no IAP and no ads. Are its reviews organic? It may be a Khatabook-group funnel; unverified.
- Real conversion of local-first staff apps. devravik has no IAP or ads (it doesn't monetise, so there is no signal). PransuInc's AppGoblin page was not fetched. The "Attendance Register" app's monetisation is unknown: 5M+ installs with no IAP or ads per AppGoblin.
- The share of SMEs where a second person (supervisor) marks attendance, i.e. the Tier B demand. HajariBook prices tiers by manager count (5/10/20 managers), which suggests it matters for contractors.
- PagarBook/SalaryBox export formats, for the migration importer.
- Statutory wage-register formats under the labour codes; DPDP Rules applicability to employer-held staff data.
- Not opened: Vyapar's pricing page (returned metadata only) and Tally's buy page (HTTP 403); these would anchor India's "pay-once" SME culture.
- Lead: GST billing (myBillBook/Vyapar) has a bigger WTP and the same hostage complaints. But e-invoice/e-way bill need government/GSP APIs (not serverless); a local billing book for small non-e-invoice traders may fit Tier A (thresholds not verified).
