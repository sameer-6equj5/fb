# S10 Split without caps (L10): Round 2 dossier

Tier A (local groups, UPI settle-up, free export) with a Tier B variant (live shared groups on Firestore). Researched 2026-11-18, 05:24 to 06:10 IST. Sources: AppGoblin, Google autocomplete, HN Algolia, Lemmy, GitHub API, Stack Exchange API, the Apple App Store, cloud.google.com, firebase.google.com, developer.android.com, Play Console Help and Indian news. The web-search quota was used up apart from one search. Every claim below carries a link. Estimates are labelled **EST** and the method is shown.

---

## 1. Verdict snapshot

**Pivot. "No caps" on its own is no longer a gap. Build a UPI-native, no-account, offline trip splitter whose hook is per-person UPI QR settle-up, and treat it as a quick-build second pick rather than a lead idea.**

- The paywall pain is real and current. Splitwise caps free users at a few expenses a day; Google suggests "splitwise free daily limit" and "splitwise limit per day reddit"; HN and Lemmy threads continue into 2026.
- But the big free rival already exists. **Tricount (18.3M Android installs) is "100% free with no ads or limits"**, and **Splitkaro (397K installs) changed its Play listing to "Free forever, no expense limits"**. The gap that is left is narrower: no account at all, works offline on one phone, and settles in INR through UPI QR. In India, no rival with that combination has broken out (the App Store search for UPI splitters returns apps with 0 to 17 ratings). Tricount has exploitable weak spots of its own:
  - Users distrust its balances (8 of 25 low-star GB reviews; 9 of 11 low-star US reviews).
  - It removed export ("Bring back the export"; IN 2026: "can't export the data").
  - Indian users asked it for PhonePe/GPay support back in 2019.
- **No hard blocker was found.** The one real technical risk is UPI: deep-link payments from a third-party app to a *personal* UPI ID are often declined, so the design leads with a QR code instead. Tier B is cheap (well under $1 per month per 10K MAU when reads are optimised), but it is not needed for v1.

---

## 2. Demand evidence (5 independent kinds)

### Takeaway
Demand to leave Splitwise is strong and spans regions: storefront reviews (IN and US), search autocomplete, developer forums (HN), Fediverse forums (Lemmy), and open-source traction (Spliit). Much of it, though, is already being absorbed by free rivals such as Tricount and Splitkaro.

### Cited Findings
- **Storefront reviews, India (Round 1).** In the India App Store, 71 of Splitwise's 150 most recent reviews (2025-11 to 2026-11) are 1–3★, and 34 of those mention the subscription, premium or price. Quotes: "now you can't add more than 4-5 Tx per day if you are free user" (1★, 2026-07); "4 settlements a day is rubbish" (1★, 2026-01). — [Splitwise App Store IN](https://apps.apple.com/in/app/id458023433), via round-1/15
- A second India sample (Feb–Nov 2026): 45 of 100 reviews are low-star and about 24 mention the paywall. One quote: "Moving to Gpay Split, dont want to use split wise due to its fee" (2026-06-30). — [IN reviews feed](https://itunes.apple.com/in/rss/customerreviews/id=458023433/sortby=mostrecent/json), via round-1/02
- **US storefront:** 80 of 150 reviews are low-star, with 23 subscription mentions (2026). — round-1/09, [iTunes API](https://apps.apple.com/us/app/id458023433)
- **Search autocomplete (Google, fetched 2026-11-18):**
  - "splitwise free" returns "splitwise free alternative", "splitwise free limit", "splitwise free **daily limit**", "splitwise free vs pro" and "splitwise free alternative ios".
  - "splitwise limit" returns "splitwise limit **per day**", "splitwise limited entries", "splitwise limit reset", "splitwise limit per day reddit" and "splitwise limited transactions".
  - "splitwise alternative" (gl=in) returns "...free india", "...india", "...open source" and "...free app".
  - Sources: [suggest: splitwise free](https://suggestqueries.google.com/complete/search?client=firefox&q=splitwise+free&hl=en&gl=in), [splitwise limit](https://suggestqueries.google.com/complete/search?client=firefox&q=splitwise+limit&hl=en&gl=us), [splitwise alternative](https://suggestqueries.google.com/complete/search?client=firefox&q=splitwise+alternative&hl=en&gl=in)
- **HN comments:** 69 comments since 2024-01-01 match "splitwise" (some are false hits on "splitlines"). Relevant quotes:
  - "they at some point throttled the free accounts to 4 transactions/day… Paying a monthly subscription isn't worthwhile if I only use it in [trips]" (2024-09-06)
  - "Splitwise has been paywalling very hard recently" (2025-08-09)
  - "a huge pile of crap app with stupid paid features for such a simple concept" (2026-09-14)
  - At least five new alternatives were self-promoted in 2025–26 (sharebucks, peanutsplit, SplitMate, Medici, a poker splitter).
  - [HN Algolia query](https://hn.algolia.com/api/v1/search?query=splitwise&tags=comment&numericFilters=created_at_i%3E1704067200&hitsPerPage=40); [throttled comment](https://news.ycombinator.com/item?id=41468132); [paywalling comment](https://news.ycombinator.com/item?id=44849142)
- **Lemmy:**
  - "Splitwise alternative" on lemmy.world: 84 points, 32 comments (2025-03-19). The poster says Splitwise "removed some features from their free version" and ended up trying Spliit, Splid and Tricount. — [post](https://lemmy.world/post/27051857)
  - "Splitwise alternative" on lemmy.ca: 31 points, 8 comments (2024-01-17). — [post](https://lemmy.ca/post/13495733)
- **Open-source traction:** Spliit ("Free and Open Source Alternative to Splitwise") has 3,074 GitHub stars and 540 forks, and was last pushed 2026-11-14. — [GitHub API](https://api.github.com/repos/spliit-app/spliit). Its author says donations cover hosting of "~$150/month" (2026-08-26). — [HN](https://news.ycombinator.com/item?id=49451331)
- **Market size:** Splitwise Android has 35.8M installs, 195K ratings, 1.3M MAU, about $50K+/month (EST, 100% IAP), and +292K installs in 4 weeks. Tricount Android has 18.3M installs, 943K MAU and +226K in 4 weeks. — [AppGoblin Splitwise](https://appgoblin.info/apps/com.Splitwise.SplitwiseMobile), [AppGoblin tricount](https://appgoblin.info/apps/com.tribab.tricount.android) (2026)
- **Counter-signal:** Show HN posts for splitters get 1–12 points each (Kvittas 12, Spliit iOS 5, Medici 4). Developers keep building these, but no breakout. — round-1/15, [HN Kvittas](https://news.ycombinator.com/item?id=50351427)

### Inferences
- The pain clusters around Splitwise users who hit the daily cap during trips; "limit reset" and "per day" in autocomplete point to trip-time frustration. Demand to switch exists, but the main beneficiary so far is Tricount, which is free, offline and multi-currency.
- The India-specific "free india" and "UPI" angles are the part left under-served (see §3).

### Gaps
- Google Trends could not be reached, so there is no direction of travel over time.
- Reddit is blocked, so the Reddit threads behind "splitwise limit per day reddit" were not counted.
- No Play Store review text could be read, because Play pages are blocked. All review counts come from the App Store.

---

## 3. Competitors verified

### Takeaway
"No daily caps" is already offered free by Tricount (18.3M installs, no ads, offline) and now Splitkaro. What no verified rival offers is all of these together: no account, India-first UPI QR settle-up per debtor, one-phone offline use, and a pay-once price.

### Table

| App | Store link | Android installs | Rating | Price model | Account needed? | Last update | Biggest weakness |
|---|---|---|---|---|---|---|---|
| Splitwise | [Play](https://play.google.com/store/apps/details?id=com.Splitwise.SplitwiseMobile) / [AppGoblin](https://appgoblin.info/apps/com.Splitwise.SplitwiseMobile) | 35.8M | 4.26★ (195K) | Freemium. Pro "Unlimited expenses… each day" ([pro page](https://www.splitwise.com/pro)); IN iOS IAPs ₹49 / ₹149 / ₹199 / ₹999 / ₹1,399 ([App Store IN](https://apps.apple.com/in/app/splitwise/id458023433)); Rs 149/mo or Rs 999/yr (Dec 2023, [ITVoice](https://www.itvoice.in/splitwise-has-introduced-restrictions-on-the-number-of-free-expenses-users-can-add)) | Yes (common knowledge; not re-verified tonight) | 2026-11-06 | Daily expense cap on free tier; 34 of 71 low-star IN reviews are about the paywall |
| tricount (bunq) | [AppGoblin](https://appgoblin.info/apps/com.tribab.tricount.android) | 18.3M | 4.76★ (196K) | "100% free with no ads or limits", "No ads, no limits, no subscriptions" (Play description via AppGoblin; [tricount.com](https://tricount.com/) says "Free. No ads. No limits."). AppGoblin's model says "Ad 100%", which conflicts with the listing; it is an estimate. Monetised through bunq card cross-sell ("Connect a bunq Card…") | Can "try without signing up" ([tricount.com](https://tricount.com/)); whether an account is needed for sharing is unclear (help centre has an "Account" topic, [help](https://help.tricount.com/)) | 2026-11-10 | **Trust in its balances**, plus **export removed**. Latest 50 App Store reviews per storefront:<br>• GB: 25 of 50 low-star, 8 about wrong maths or balances. Quotes: "Bring back the export" (2024-07), "Can't login" (2024-05), "new updates are ruining the app" (2025-05).<br>• IN: 17 of 50 low-star, 5 about maths, 3 about export. Quotes: "can't export the data" (2026-06), "Where is the export to xlsx option?" (2026-05), and an old UPI ask: "Please add More payments Options like PAYTM,PHONEPE,Google pay. Would be much helpful for Indian youth" (2019-02).<br>• US: 11 of 50 low-star, 9 about maths.<br>Sources: [GB](https://itunes.apple.com/gb/rss/customerreviews/page=1/id=349866256/sortby=mostrecent/json), [IN](https://itunes.apple.com/in/rss/customerreviews/page=1/id=349866256/sortby=mostrecent/json), [US](https://itunes.apple.com/us/rss/customerreviews/page=1/id=349866256/sortby=mostrecent/json). No UPI or Pix support found. |
| Settle Up | [AppGoblin](https://appgoblin.info/apps/cz.destil.settleup) | 3.2M | 4.74★ (51K) | Ads plus Premium. IN iOS: Monthly ₹399, Yearly ₹1,999, **Group Premium 1 week ₹599, 2 weeks ₹999, 1 month ₹1,450, 2 months ₹2,900, 1 year ₹3,999, Lifetime Group ₹14,900** ([App Store IN](https://apps.apple.com/in/app/settle-up-group-expenses/id737534985)). Revenue $10K+/mo EST, 62% ads | Release notes mention login fixes (Facebook login); "doesn't need every group member to download the app" ([AppGoblin desc](https://appgoblin.info/apps/cz.destil.settleup)) | 2026-10-19 | **Scammy ads** in the free version: "Hacking and phishing ads" (GB 1★, 2026-03); "2/2026 scam alert… an 'ad' that was a 'security review'" (US 1★, 2026-02); "Advertisement Garbage… Used Splitwise for YEARS until… a set amount of daily entries" (US 1★, 2024-01). Also price: "10x the cost of Windows 11" (GB 1★, 2025-12). US: 21 of 44 low-star ([US feed](https://itunes.apple.com/us/rss/customerreviews/page=1/id=737534985/sortby=mostrecent/json), [GB feed](https://itunes.apple.com/gb/rss/customerreviews/page=1/id=737534985/sortby=mostrecent/json)). Installs "Declining" weekly (AppGoblin) |
| Splitkaro | [Play](https://play.google.com/store/apps/details?id=com.bsquare.splitkaro) / [AppGoblin](https://appgoblin.info/apps/com.bsquare.splitkaro) | 397K | 4.45★ (9.2K) | Listing now says "Free forever, no expense limits… Premium is optional — it adds expense search, custom categories, full analytics, PDF export and dark mode". Revenue <$10K/mo EST | Sync across devices implies an account (method not stated). A 2021–26 iOS review says "Everyone has to download the app 1st" ([App Store](https://apps.apple.com/in/app/id1573115695)) | 2026-11-13 | iOS reviews: "Became greedy just like Splitwise" (2025-10); "looking at my total share is a premium feature"; export is paid; no UPI settle-up on the site ([splitkaro.com](https://www.splitkaro.com/)) |
| Splid | Android package not found on AppGoblin (tried 3 IDs) | unknown | iOS 4.83★ (1,504) | IN iOS IAPs "Splid Plus ₹399" and "2 Groups ₹299" (likely one-time; model not stated). "Excel export available via in-app purchase" ([App Store IN](https://apps.apple.com/in/app/splid-split-group-bills/id991473495)) | **No: "there's no sign-up required"**; "works perfectly offline" | iOS 2026-05-04 | Closest to the Tier A concept, but European. No UPI found |
| Spliit | Web/PWA ([spliit.app](https://spliit.app)); iOS app 6 ratings ([iTunes](https://itunes.apple.com/search?term=spliit&country=in&entity=software&limit=3)); no Android listing found on AppGoblin | n/a | iOS 5★ (6) | Free, open source, donation-funded | No account (link-based groups; not verified tonight) | GitHub push 2026-11-14 | Web-first; donation-funded hosting at about $150/mo |
| Google Pay (India) split | [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.nbu.paisa.user) | 2B (whole app) | 3.96★ (11.5M) | Free | Yes (bank-linked UPI) | 2026-11-03 | **Not verified tonight.** The Play description in AppGoblin does not mention "split", and the help pages were unreachable. The only evidence is a Splitwise reviewer: "Moving to Gpay Split" (2026-06-30, round-1/02) |
| India UPI splitters on iOS (Fave UPI by Pine Labs 13 ratings, Ruply 17, Hisaab 9) | [iTunes search](https://itunes.apple.com/search?term=split+expenses+upi&country=in&entity=software&limit=12) | Android not checked | — | — | — | 2025–26 | None has broken out (round-1/02) |

### Inferences
- The global no-caps free-splitter slot is taken by Tricount. A FeedBlock-style entrant has to differentiate on **India UPI QR settle-up**, **zero-account one-phone mode** and **pay-once pricing with free CSV export**. On export: Splitkaro, Settle Up and Splid all charge for it, and Splitwise Pro lists "JSON backup exports" as paid.
- Settle Up's per-week "Group Premium" proves a per-trip pass sells in this category, at least as a listed SKU.
- Rival weaknesses map onto features the builder can ship:
  - Tricount users distrust its balances, so show a transparent "why you owe this" breakdown and Robolectric-tested split maths with no "orphan paise".
  - Tricount removed export, so make free CSV/XLSX export the promise.
  - Settle Up runs scam ads, so keep the free version ad-free, or allow only a vetted banner.
  - Indian Tricount users asked for UPI as long ago as 2019.

### Gaps
- Play review text could not be read; the weaknesses above come from App Store review feeds (latest 50 per storefront, not full histories).
- GPay split could not be verified; feature status is unknown.
- Splid's Android installs are unknown because the package ID was not found.

---

## 4. Feasibility

### Takeaway
Tier A is straightforward using Room, QR generation and the Android Sharesheet. UPI QR works for paying any UPI ID; deep-link intents to personal UPI IDs are unreliable. On Firestore, Spark handles about 500 active groups a day (about 2,000 DAU) with delta sync, and Blaze costs cents per 10K MAU.

### Tier A design (no backend)
- **Storage:** Room/SQLite, with amounts stored as integer paise or cents. Export uses the Storage Access Framework (`ACTION_CREATE_DOCUMENT`) to write CSV/JSON, so no storage permission is needed.
- **Sharing:** the Android Sharesheet `ACTION_SEND` sends a WhatsApp-ready summary of "who owes whom" after debt minimisation.
- **Multi-phone without a server:** a "group file" (JSON) or a compressed QR. The importer merges by expense UUID, with last-write-wins per expense.
- **Permissions:** only `CAMERA` (optional, to scan a group QR or a friend's UPI QR). No INTERNET permission is needed if there is no ads SDK; the ads variant needs INTERNET.
- **UPI settle-up:** for each debtor, generate `upi://pay?pa=<creditor VPA>&pn=<name>&am=<amount>&cu=INR&tn=<trip note>`.
  - **Primary path:** show it as a QR that the debtor scans in any UPI app (QR generated offline with ZXing).
  - **Secondary path:** an `ACTION_VIEW` intent on the debtor's own phone.
  - **Package visibility:** apps targeting Android 11+ must declare a `<queries>` `<intent>` (ACTION_VIEW, scheme `upi`) to discover the installed UPI apps. Per the docs, "If your app targets Android 11 or higher and needs to interact with apps other than the ones that are visible automatically, add the `<queries>` element". `QUERY_ALL_PACKAGES` is not needed. — [developer.android.com package visibility](https://developer.android.com/training/package-visibility/declaring)
  - **Reliability evidence:**
    - A 2024 Stack Overflow report says intent payments to a personal UPI ID through PhonePe and GPay "both failed. 'Your payment is declined due to security reasons. Please try using a mobile number, UPI ID, or QR Code.' I am not a merchant". — [SO 79045905](https://stackoverflow.com/questions/79045905/how-can-i-deep-link-to-upi-payment-apps-and-pay-without-being-a-merchant) (2024-10-02, 305 views)
    - An earlier answer found the security check "applies to in-app generated upi payment URI only… if we are scanning from an UPI payment app… it worked". — [SO 64585812](https://stackoverflow.com/questions/64585812/upi-payment-intent-is-showing-maximum-limit-exceeded) (2021 answer, question 10.9K views)
    - The Google Pay India deep-link doc is written for "merchant apps" and its example uses `pa`, `pn`, `mc` (merchant code), `tr`, `tn`, `am` and `cu`. — [Google Pay India in-app payments](https://developers.google.com/pay/india/api/android/in-app-payments)
  - **Design rule:** use QR first; show "Copy UPI ID + amount" as a fallback; offer the intent button as "try in app", with clear failure text.
- **Pix (Brazil) equivalent:** static Pix "copia e cola" / BR Code generation would be the analogue. It was not researched tonight (gap).
- **Multi-currency:** manual rate entry by default, which keeps the app offline. Live rates would need a third-party API.
- **Min SDK:** API 24+ is fine. The design uses no newer platform APIs; FeedBlock already targets SDK 35. The share of active devices on API 24+ was not fetched tonight (gap).

### NPCI rules relevant in 2026
- **P2P collect requests ended.** "By October 1, 2025, UPI P2P Collect shall not be allowed to be processed in UPI" (NPCI circular of 29 Jul 2025). Merchant collect continues for "legitimate business cases". **Implication:** an app cannot "request money" from friends through UPI collect. Push payment (the payer scans a QR or enters a UPI ID) is what remains, and that is exactly the QR design. — [Business Today, 2025-08-13](https://www.businesstoday.in/personal-finance/banking/story/npci-to-tighten-upi-rules-peer-to-peer-collect-feature-to-end-in-october-489244-2025-08-13)
- **Payee name display:** UPI apps must show "only the ultimate beneficiary's name" from bank records for P2P/P2PM (NPCI/UPI/OC No-101A/2025-26, 24 Apr 2025; compliance by 30 Jun 2025). This helps the debtor confirm the right friend.
- **P2P limit:** the per-transaction P2P limit stays at ₹1 lakh after the 15 Sep 2025 category-limit changes. — both points from the [WebSearch summary of Outlook Money/NPCI coverage](https://www.outlookmoney.com/banking/npci-changes-upi-transaction-limits-for-key-categories-from-september-15-2025-know-the-details) (snippet-level; article not opened)
- **Linking specification:** the NPCI site (npci.org.in) returned HTTP 403 for the spec URLs, and Wayback is blocked for this fetcher. The last public "UPI Linking Specs ver 1.6" is still cited by developers as requiring a signed intent for merchant flows. — [SO answer citing the spec](https://stackoverflow.com/questions/64605705/android-upi-payment-intent-always-fails). No 2026 NPCI rule specifically about third-party apps generating P2P `upi://pay` links was found.

### Tier B design (live shared groups on Firestore, Spark first)
**Schema.** Firebase Anonymous Auth means no account and no PII.
- `groups/{gid}` holds `{name, baseCurrency, members: {mid: {nick, color}}, memberUids: [uid…], inviteHash, updatedAt, ver}`.
  - Joining uses a link or QR with a 128-bit secret. Security rules allow a write that adds the caller's `uid` to `memberUids` only when the invite secret's hash matches.
- `groups/{gid}/expenses/{eid}` holds `{payerMid, amountMinor, currency, splits: {mid: shareMinor}, note, createdBy, updatedAt, deleted}`.
  - Settlements are stored as expenses with a type flag.
  - UPI IDs stay **local only**, entered by each creditor on their own phone and shown in the QR, so financial identifiers never go to the cloud.
- Balances are computed on the device; there is no server aggregation, so no Cloud Functions are needed. There is no push on Spark (FCM sending needs a server or Functions). The design uses real-time listeners while the app is open, plus WorkManager polling for local notifications.

**Billing rules (official).**
- A listener is "charged for a read each time a document in the result set is added or updated".
- "If offline persistence is enabled and the listener is disconnected for more than 30 minutes… you will be charged… as if you had issued a brand-new query."
- "There is a minimum charge of one document read for each query… even if the query returns no results."
- Source: [Firestore pricing](https://cloud.google.com/firestore/pricing).

**Free quota (Spark / Standard edition):**
- Stored data: 1 GiB.
- Reads: 50,000 per day.
- Writes: 20,000 per day.
- Deletes: 20,000 per day.
- Outbound transfer: 10 GiB per month.
- "Quotas are applied daily and reset around midnight Pacific time" (about 13:30 IST in winter and 12:30 IST in summer, so a Spark outage would land in the Indian afternoon).
- TTL deletes and PITR are not free.
- Sources: [Firestore pricing](https://cloud.google.com/firestore/pricing) and [Firebase pricing](https://firebase.google.com/pricing).

**Blaze unit prices (Standard, default tier, verified 2026-11-18)** from the region tables on [cloud.google.com/firestore/pricing](https://cloud.google.com/firestore/pricing):

| Location | Reads / 100K | Writes / 100K | Deletes / 100K | Storage GiB-month |
|---|---|---|---|---|
| us-central1 (Iowa) | $0.03 | $0.09 | $0.01 | $0.15 |
| asia-south1 (Mumbai) | $0.035 | $0.104 | $0.012 | $0.104 |
| asia-south2 (Delhi) | $0.035 | $0.104 | $0.012 | $0.173 |
| nam5 / eur3 (multi-region) | $0.06 | $0.18 | $0.02 | $0.18 |

The Round 1 figures held in memory ($0.09 per 100K writes and $0.03 per 100K reads for us-central1, from round-1/11) are confirmed. The table was parsed from embedded page data. The us-central1 row matches the page's default visible table ($0.03 / $0.09 / $0.01), which checks the label alignment.

**Reads and writes per active group-day (EST).** Assumptions: a 4-member trip group logs 10 expenses and 2 settlements a day and updates the group doc once (13 writes). Each member opens the app 5 times a day, and the trip averages 40 expense docs.
- **Writes:** 13 per group-day.
- **Listener fan-out reads:** 13 writes × 4 devices = 52 (conservative, counting the writer).
- **Naive design** (a full-collection listener re-queried after more than 30 minutes away): 4 members × 5 opens × 40 docs = 800, plus 52 fan-out, plus 20 group-doc reads, **≈ 870 reads per group-day**.
- **Delta design** (query `updatedAt > lastSeen`, about 1 read minimum per open): 20 + 52 + 20 group-doc reads, **≈ 92, or about 100 reads per group-day**.

**Where Spark breaks (EST).**
- Delta design: reads allow 50,000 / 100 = 500 groups a day; writes allow 20,000 / 13 ≈ 1,538. Reads bind first, at **≈ 500 active groups a day, or about 2,000 DAU**.
- Naive design: 50,000 / 870 ≈ **57 groups a day, or about 230 DAU**.
- Storage is not the limit. At about 1 KB per doc including indexes (EST), 1 GiB holds roughly 1M expense docs.

**Blaze cost (EST, Mumbai prices).** Assumptions: 10K MAU, one group per user with 4 members (2,500 groups), each group active 8 days a month, so about 667 active group-days per day.

| Scale | Design | Reads per day | Billable reads per month | Writes per day | Billable writes per month | Total per month |
|---|---|---|---|---|---|---|
| 10K MAU | Delta | ~66.7K | ~0.5M → **$0.18** | ~8.7K | 0 (under 20K/day) | **~$0.2** |
| 10K MAU | Naive | ~580K | ~15.9M → **$5.6** | ~8.7K | 0 | **~$5.6** |
| 100K MAU | Delta | ~667K | ~18.5M → $6.5 | ~86.7K | ~2.0M → $2.1 | **~$8.6** |
| 100K MAU | Naive | ~5.8M | ~172M → $60 | ~86.7K | ~2.0M → $2.1 | **~$62** |

Egress (EST, at about 1 KB per document read): the 10K MAU delta design uses about 2M reads, roughly 2 GB a month, which is under the 10 GiB free allowance. At 100K MAU the delta design uses about 20M reads, roughly 20 GB a month, which exceeds the free allowance and adds egress charges. The egress unit price was not extracted (gap).

### Inferences
- Tier B is financially trivial if reads use delta queries. The risk is the Spark daily hard stop during the Indian afternoon at around 2,000 DAU, so switch to Blaze with a budget alert before that point.
- Tier A covers 80% of the value: one phone holds the trip, and friends pay through the QR. Ship Tier A first.

### Gaps
- Anonymous Auth pricing was not quoted line by line. The pricing page lists "50K MAUs" with Identity Platform and 50 MAUs for SAML/OIDC.
- The FCM pricing line was not extracted.
- Egress unit price beyond the free tier was not extracted.
- Device share by API level was not fetched.

---

## 5. Play policy & legal risks

| Risk | Official link | Mitigation |
|---|---|---|
| **Financial features declaration** is required of "All developers that have an app published on Google Play". Categories cover banking/loans, payments/transfers, and others. Personal finance/expense tracking is not listed, and deep links are not addressed. | [Play Console Help 13849271](https://support.google.com/googleplay/android-developer/answer/13849271) | The app moves no money; it only shows a QR or opens the user's UPI app. Likely declare "My app doesn't provide any financial features", or "Payments and transfers" if a reviewer disagrees (judgement call; gap). |
| **UPI intent misuse or failed payments.** Personal-VPA intents are declined "for security reasons" by PhonePe and GPay. | [SO 79045905](https://stackoverflow.com/questions/79045905/how-can-i-deep-link-to-upi-payment-apps-and-pay-without-being-a-merchant) | QR first; never claim "guaranteed payment"; mark a settlement paid only when the user confirms. |
| **P2P collect ban (from 1 Oct 2025)** | [Business Today, NPCI circular](https://www.businesstoday.in/personal-finance/banking/story/npci-to-tighten-upi-rules-peer-to-peer-collect-feature-to-end-in-october-489244-2025-08-13) | No "request via UPI" feature. Reminders go out as WhatsApp text plus QR only. |
| **NPCI/UPI and BHIM brand use** | NPCI brand guidelines not reachable (403) | Use the plain text "Pay with any UPI app" and no NPCI logos until the guidelines are checked. |
| **DPDP Act/Rules 2025 (Tier B only).** Friends' nicknames and expenses are personal data. Rules notified 13 Nov 2025. | [Khaitan via Legal500](https://www.legal500.com/intelligence/india/privacy/digital-personal-data-protection-rules-2025-highlights) (round-1/12) | Anonymous Auth; nicknames only; UPI IDs local; "delete group for everyone" button; in-app notice. Tier A keeps everything on the device, so minimal exposure. |
| **Data safety form** | Play Data safety (standard) | Tier A without ads: "no data collected". With AdMob: declare the SDK's data. |

---

## 6. Money

### Takeaway
Anchors in this category sit at ₹49–₹1,399 for Splitwise tiers, ₹399 one-time-style for Splid Plus, and ₹599 for a one-week group pass up to ₹14,900 lifetime for Settle Up. Free rivals cap what an entrant can charge. A good fit is a ₹99–199 lifetime "Pro" (receipt photos, themes, multiple currencies) plus a ₹49–79 "trip pass" via Play's new rent option, with free core features and free export.

### Cited Findings
- Splitwise IN iOS IAPs: ₹49, ₹149, ₹199, ₹999, ₹1,399. — [App Store IN](https://apps.apple.com/in/app/splitwise/id458023433)
- A Splitwise reviewer asked for a per-trip plan lasting 7–10 days (2025-04-14). — round-1/02, [App Store IN](https://apps.apple.com/in/app/splitwise/id458023433)
- Settle Up IN iOS:
  - Group Premium: 1 week ₹599, 2 weeks ₹999, 1 month ₹1,450, 2 months ₹2,900, 1 year ₹3,999.
  - Lifetime Group ₹14,900.
  - Personal Premium: Monthly ₹399, Yearly ₹1,999.
  - [App Store IN](https://apps.apple.com/in/app/settle-up-group-expenses/id737534985)
- Splid IN iOS: "Splid Plus ₹399", "2 Groups ₹299". — [App Store IN](https://apps.apple.com/in/app/splid-split-group-bills/id991473495)
- Revenue (AppGoblin EST): Splitwise $50K+/mo (100% IAP); Settle Up $10K+/mo (62% ads); Splitkaro <$10K/mo; tricount $50K+/mo (model says ads, although the listing says no ads). — AppGoblin pages above
- **Play Billing supports time-limited one-time products.** "The rent purchase option lets users access the one-time products for a specified time duration. You can specify the rental period and it's expiration." Consumable products "can be bought multiple times". — [Play Billing multi-purchase options](https://developer.android.com/google/play/billing/one-time-product-multi-purchase-options-offers), [one-time products](https://developer.android.com/google/play/billing/one-time-products)
- India market context: about $0.03 IAP revenue per download versus more than $0.20 in SEA/LatAm; Android payers "overwhelmingly choose lifetime" (one developer). — round-1/12

### Inferences
- **Per-trip pass vs lifetime:**
  - The per-trip pass matches the actual usage pattern (bursty trips; the HN "only use it in [trips]" comment). Settle Up already lists it, but at ₹599 per week it is priced for Europe.
  - A ₹49–79 seven-day pass via the rent option (Billing Library with `getRentalDetails`) plus a ₹149–199 lifetime option is the cleanest test. It requires PBL 8+ and Play Console configuration through `monetization.onetimeproducts`.
  - Expect lifetime to dominate on Android (round-1/12 anecdote).
- **Realistic expectations (EST):** India IAP at about $0.03 per download means 100K downloads ≈ $3K lifetime revenue, plus banner ads at roughly 1/5 to 1/10 of US eCPM. This is a modest income app unless the "no-account + UPI QR" positioning pulls distribution through WhatsApp virality (every settle-up QR or summary carries the app name).
- Global anchors (EUR/USD) could not be extracted from the US/EU stores tonight.

### Gaps
- Play India regional price tiers for 2026 were not found. The only known floor is ₹10, from 2015 (round-1/12).
- There is no conversion data for per-trip passes.

---

## 7. MVP build plan (solo dev, Kotlin/Compose)

**v1 (Tier A, about 3 weeks; EST):**
1. Groups, members (nicknames) and expenses with equal, exact, share and percent splits; multiple payers; INR default plus manual multi-currency.
2. Debt minimisation, with a settle-up screen showing a **per-debtor UPI QR**, "copy UPI ID + amount", and a "try UPI app" intent with a `<queries>` entry.
3. A WhatsApp summary share with a per-person breakdown, plus a group file/QR for merging into another phone.
4. Free CSV/JSON export via SAF, with no caps ever. Widget for "add expense". App lock reused from FeedBlock if one exists.
5. Pro lifetime (₹149–199) and a 7-day trip pass (rent option) for receipt photos, categories/charts and themes. Optional banner ads in the free version.

**Reused from FeedBlock:** Play Billing flow, AdMob, the 78-language localisation pipeline (splitter rivals mostly ship EN-first; Settle Up says "translated to many languages"), Robolectric test harness, and the Compose design system. **Not reused:** Accessibility, Usage access and the overlay engine, so the fit is lower than for S1–S3.

**v1.5 (Tier B, +2 weeks; EST):** Anonymous Auth, Firestore live groups with delta listeners, App Check, a budget alert, and a "delete for everyone" button.

---

## 8. Weekend validation test
1. **Saturday morning:** publish a Play **closed-test listing** (or a landing page) titled "Split bills free: no signup, no daily limit, pay friends by UPI QR", with Hindi/Hinglish variants ("hisab barabar", "trip kharcha baantna"). Run 3 screenshot variants: no limit / UPI QR / no signup.
2. **Ad test:** spend ₹1,500–2,000 on Google App campaigns or Meta, targeting IN (18–30, travel interest). Measure CTR and pre-registration rate per variant.
3. **Communities:** post in college and travel WhatsApp/Telegram groups and on Lemmy (where Splitwise-alternative threads reached 84 points) with a demo GIF of the QR settle-up.
4. **Technical check:** on 5 real phones (GPay, PhonePe, Paytm, BHIM, a bank app), test QR scan and intent payments to a *personal* VPA for ₹1. Record which paths succeed; this decides the UX.
5. **Pass bar (EST):** at least 300 pre-registrations or more than 3% listing conversion, and QR succeeding in all 5 apps.

---

## 9. Key numbers
- Splitwise Android: 35.8M installs, +292K per 4 weeks. India iOS: 47% of recent reviews are low-star and nearly half of those are paywall complaints. Free rivals: tricount 18.3M (no ads, no limits) and Splitkaro 397K ("no expense limits").
- Firestore Mumbai: $0.035 reads / $0.104 writes per 100K. With delta sync, Spark lasts to about 2,000 DAU, and Blaze costs about $0.2 per month per 10K MAU (about $8.6 at 100K MAU).
- Price anchors: Settle Up 1-week group pass ₹599; Splid Plus ₹399; Splitwise ₹49–1,399.

---

## 10. Re-score (Round 1: P4 G3 R4 W3 B4 F4 = 25.5)

| Criterion | New | Justification |
|---|---|---|
| P (pain) | 4 | Cap complaints persist into 2026 (reviews, autocomplete "daily limit", HN 2024–26) |
| G (gap) | 2 (↓1) | Tricount (18.3M) is free, no ads, no limits and offline; Splitkaro is now "free forever, no expense limits". The remaining gap (no-account + UPI QR + India + free export + transparent maths) is real but narrower. It would be 3 if scored for India alone |
| R (reach) | 4 | Mass category: Splitwise 1.3M MAU, Tricount 943K MAU |
| W (WTP) | 2 (↓1) | Free rivals cap pricing; India IAP ≈ $0.03 per download; only Settle Up shows group passes (in EU-level prices) |
| B (build) | 4 | Tier A in about 3 weeks with standard APIs; Tier B +2 weeks and cheap |
| F (fit) | 3 (↓1) | Billing, AdMob and localisation reuse; no reuse of the Accessibility or overlay engine |
| **Total** | **1.5·4 + 1.5·2 + 4 + 2 + 4 + 3 = 22.0** | **↓3.5 vs Round 1 (25.5)** |

---

## 11. Open questions
- Does GPay India still offer group split (feature status in 2026)? Help pages were unreachable.
- How do UPI apps actually behave in 2026 for third-party P2P intents and QR to personal VPAs? This needs the 5-phone test. The NPCI linking spec and brand guidelines were unreachable (403).
- Does tricount need an account to share a group, and is it promoted in India at all? Its Play reviews could not be read.
- Pix BR Code (static QR) generation rules, to carry the same design to Brazil.
- Play Console: would Google treat the UPI QR/deep link as a "Payments and transfers" financial feature?
- 2026 Play India price tiers and the uptake of the rent option among Indian buyers.
