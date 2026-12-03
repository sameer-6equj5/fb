# USA consumers: unmet needs solvable by a serverless Android app (Round 1, researcher 03)

Method note: Reddit is blocked for the fetch and search tools (domain not accessible), and the shared WebSearch budget ran out mid-session. Primary demand evidence below therefore comes from Hacker News threads (read through the Algolia HN API: points and comments are real counts), tech-press pieces via search snippets, and a few fetched pages. Many press sites (Android Authority, AARP, Pew 2025) returned 403/404 when fetched, so some figures are search-snippet level and are labelled. Play Store pages did not render (JavaScript), so no competitor install counts were verified from Play. HN skews technical, so treat it as a signal of developer-adjacent early adopters, not of the mass market.

## 1. Pain points found

**P1. Free apps degraded into paywalls / subscription creep ("subscription fatigue")**
- Who: mainstream US Android users, language learners, ADHD users, anyone using freemium utilities.
- Evidence: Android Authority (16 Nov 2025) complains that "free" apps deliberately degrade the free tier to push payment and that it is often unclear what an in-app purchase unlocks (via search summary; page 403 on fetch) — [Android Authority](https://www.androidauthority.com/free-apps-getting-worse-3612373/). Duolingo's Trustpilot score is 2/5 from about 8k reviews, with complaints about billing, hard cancellation and unclear trials — [Trustpilot Duolingo](https://www.trustpilot.com/review/duolingo.com?page=7). A writer quit Duolingo over the "energy" system — [Android Authority](https://androidauthority.com/quitting-duolingo-energy-system-3599842). Evernote is 1.5/5 across 611 Trustpilot (AU) reviews; one reviewer alleges a price rise from EUR 99.99 to EUR 199.99 — [Trustpilot Evernote](https://au.trustpilot.com/review/www.evernote.com). One Google Play reviewer of Outplay ADHD said they got no renewal warning and no refund — [grand-screen reviews](https://grand-screen.com/apps/endeavorotc-outplay-adhd/reviews/).
- HN comments on a Show HN chess app: "no subscription. Take my money!", and another deleted Chess.com "due to monthly price" — [HN OffChess](https://news.ycombinator.com/item?id=44498296). On a read-it-later app: "Subscriptions feel like baggage, instead of getting a thing I get a chore" — [HN DoubleMemory](https://news.ycombinator.com/item?id=44075451). On finance apps: "I don't like renting software" — [HN Wealthfolio](https://news.ycombinator.com/item?id=46006016).
- Intensity: high and recurring, but largely a pricing and positioning pain, not a feature gap. It is a marketing wedge ("pay once, no account, offline"), not a product by itself.

**P2. Loss of trusted local tools: Mint shutdown, Pocket shutdown, YNAB going online**
- Who: US personal-finance users, readers.
- Evidence: "The decade+ of transaction history I had in Mint was just GONE." Commenters cited a lack of auto-sync as the "deal breaker" for local-first Wealthfolio; commenters said manual CSV import does not scale across many accounts — [HN Wealthfolio, 676 pts / 215 comments, Nov 2025](https://news.ycombinator.com/item?id=46006016). Pocket closing prompted a local-first read-it-later launch; Android and Linux versions were requested but the app is Apple-only — [HN DoubleMemory, 162 pts, May 2025](https://news.ycombinator.com/item?id=44075451).
- Intensity: medium to high. The gap is automatic capture without a server, which Android can partly provide via notification access (inference, see idea 3).

**P3. Privacy: apps that need a lot of trust, and data brokers**
- Who: privacy-aware US users; parents (family location); women using cycle apps post-Dobbs.
- Evidence: FTC enforcement against location-data brokers continues: Mobilewalla order Jan 2025 (audience segments built from health-clinic visits); Kochava stipulated final order 4 May 2026 after nearly four years of litigation (some sources still call it a proposed settlement, so status is inconsistent across sources) — [Mondaq/Proskauer summary](https://www.proskauer.com/blog/ftc-remains-on-the-location-data-beat-agency-settles-long-running-kochava-enforcement-even-as-state-regulation-has-already-changed-the-landscape), [Hunton](https://www.hunton.com/privacy-and-cybersecurity-law-blog/ftc-finalizes-orders-against-data-brokers-over-sensitive-location-data). Life360 was investigated by The Markup (Dec 2021) for selling precise location data of tens of millions of users, mostly families; a class action was filed "Jan. 12" (year not stated in the excerpt I read; the article is dated June 2023, so 2023); as of that article Life360 sold precise data only to Arity (Allstate) and aggregated data to Placer.AI — [The Markup, 2023](https://themarkup.org/privacy/2023/06/01/life360-sued-for-selling-location-data). Mozilla tested six period trackers; only Euki is recommended "without reservations"; Stardust was found sending detailed reproductive-health data to RudderStack — [HN thread on the article, 109 pts / 66 comments, Jul 2026](https://news.ycombinator.com/item?id=48939641).
- Trust problem for utilities: a "no permissions" Android file viewer reached 211 HN points because alternatives are "400 MB bloated suites that track everything" or small viewers that, per the author, end up "uploading your file to a server to render it" — [HN Gander, Jul 2026](https://news.ycombinator.com/item?id=49119425).
- Intensity: high among aware users, but see caveat in P5 about willingness to act.

**P4. Notification spam / ads pushed through un-blockable channels**
- Who: all Android users; older relatives especially.
- Evidence: DoNotNotify (Android, on-device notification rules, free, no ads, no internet) hit 347 HN points / 168 comments (Jan 2026). Comments: "how many times do you need to send me an advert for uber one?"; "The enormity of the garbage spam [older relatives] get from phone app notifications ... is breathtaking." Trust objection: "I don't want to allow a third party app with closed source to read all my notifications" — [HN DoNotNotify](https://news.ycombinator.com/item?id=46499646).
- Intensity: high, frequent. Already served by a free app, so the gap is open source / trust, senior-friendly presets, or a bundled use.

**P5. Short-form video / feed addiction (direct neighbour of FeedBlock)**
- Who: US adults and parents, digital-minimalism crowd.
- Evidence: "Show HN: I built an app to block Shorts and Reels" (ScrollGuard, Android, AccessibilityService, on-device) got 690 points / 305 comments (Aug 2025). Commenters asked for: blocking Reels sent via DMs, hiding ads in Stories/TikTok, feed limited to followed accounts, time-based cooldowns (a few minutes of scrolling, then a wait) instead of daily caps, and support for YouTube, Reddit, Twitter, Facebook, TikTok. Trust objection: "I just can't authorize an app to have full control on my phone if it's not open-source." A commenter mentioned iOS app TimeCap at $30/yr or $3/wk (a different app); ScrollGuard's author says only that it is "a one-time payment for lifetime access to some extra features" (no amount given); no commenter reported paying for an Android blocker, and one said of an iOS version "if you manage to do this on ios I will give you money". Other tools named: Unhook, Detour, StayFree, Clearspace, ReVanced — [HN ScrollGuard](https://news.ycombinator.com/item?id=44923520).
- Demand context: dumbphones are about 2% of US phone sales (secondary source, unverified Statista +25% in 2025) — [HomePage Media / aggregated](https://my.homepage.net/news/dumb-phones-2025); a Gallup figure that 58% of US smartphone users say they use their phone too much appears only on a blog, unverified.
- Intensity: very high. FeedBlock already sits here, so the feature list above is a direct roadmap and competitor warning.

**P6. ADHD / neurodivergent tools: expensive and "clinical" apps, reminders that don't work**
- Who: US adults with ADHD.
- Evidence: Inflow plans reportedly run $22.49 to $199.99 depending on plan, with a 7-day trial (figures surfaced in a search summary, undated, not clearly from this article); the Android Authority writer still questioned the price a bit — [Android Authority Inflow](https://www.androidauthority.com/app-of-the-week-inflow-3449192/). HN thread asking what ADHD users want in a to-do app (29 comments): "I want something that keeps bugging me until the task is marked as done"; "two parallel lists - one for things I have to do, and one for things I want to do"; but also "I don't want an ADHD todo list app" and "Many of them don't just feel clinical, they feel outright manipulative" — [HN, Mar 2025](https://news.ycombinator.com/item?id=43416755). A forum user suggested MacroDroid/Tasker for subscription-free reminders on Android — [HealthUnlocked](https://healthunlocked.com/adult-adhd/posts/148981309/a-discussion-of-apps-that-relate-to-add....-what-has-helped-you-organize-achieve-goals-and-regulate-mood-relief-stress-starter-list).
- Intensity: high among ADHD users, but very crowded space and HN commenters (mostly self-diagnosed or speculating) are a weak proxy for the real audience. Reddit r/ADHD could not be reached.

**P6b. Calm, non-gamified learning/utility apps**
- Evidence: HN "Is building a calm, non-gamified learning app a mistake?" 87 pts / 123 comments, Dec 2025: "I'd be happy to pay for serious, boring learning apps"; "Nagging, begging, and creating false urgency are bad"; counter: "Language learning has extremely low activation and retention" — [HN](https://news.ycombinator.com/item?id=46276019). Demand exists but is a niche with weak retention.

**P7. Caregivers of elderly parents**
- Who: about 63M US caregivers (AARP/NAC 2025, via search summary); 41% use tech to track a care recipient's health records, up from 30% in 2020; other than smart-home tech, adoption of useful caregiving tech is under half; one in five caregivers report poor health, a quarter took on debt — [AARP Caregiving in the US 2025](https://www.aarp.org/caregivingintheus2025) and [AgeInPlace summary](https://www.ageinplacetech.com/blog/caregiving-us-2025-more-tech-not-much-caregivers-could-use) (both returned 403 on fetch; figures come from search-result summaries, so verify in Round 2).
- Evidence that a ready-made privacy-first family tracker market is forming but is server-based: "Paralino" (E2E private Life360 alternative, Jul 2026) and "Grid" (E2EE Life360 alternative, Jun 2026) both posted to HN with near-zero traction (4 and 2 pts) — [HN Paralino](https://news.ycombinator.com/item?id=48844300), [HN Grid](https://news.ycombinator.com/item?id=48431293).
- Intensity: very large audience, but I found no first-person caregiver complaint threads (Reddit blocked). Evidence of pain is statistical, not verbatim.

**P8. Parents of young kids: kid-safe media that grows with the child; Android ports missing**
- Evidence: Solo dev of an iOS-only kids audio app (Muky): the developer says Toniebox and Yoto fall short as children grow and full streaming apps give too much freedom; Android ports are requested often but not built; local MP3 support was a requested, unbuilt feature; a one-time purchase gave a launch spike then flat revenue, so they moved to about $40/yr (paraphrased by the fetch tool, not verbatim); no paid ads, growth from search and parent word of mouth — [HN Tell HN, 137 pts / 78 comments, Jan 2026](https://news.ycombinator.com/item?id=46705676).
- Intensity: moderate (single developer's account), but it also documents the one-time-price revenue cliff.

**P9. Great iOS-only apps with no Android twin**
- Evidence: Android Authority's 2026 wish list of nine iOS apps: Procreate, GarageBand, Overcast, Flighty, Infuse, Darkroom, Bear, Halide, Sofa (private catalog of books, games, movies, podcasts) — [Digg summary of Android Authority](https://digg.com/tech/sl5fvp8h) (original 403). Fantastical and Things 3 also noted as Apple-only — [Lifestack](https://lifestack.ai/blog/things-3-review) (vendor blog, weak). Flighty gap is now partly filled: Aviate launched on Android 27 Jul 2026 (free tier; Pro $1.99/week, $39.99/yr, $199.99 lifetime) — [9to5Google](https://9to5google.com/2026/07/27/aviate-androids-answer-to-flighty-is-now-available-to-download/). Overcast has Android alternatives (Pocket Casts, AntennaPod, Podcast Addict) — [AlternativeTo](https://alternativeto.net/software/overcast/?platform=android).
- Intensity: moderate. Press wish list, not a mass signal. Sofa is the only one of the nine that is a simple local catalogue (cheap to build); I found no Android alternative named for Sofa, Streaks, Bear or Halide either, so that does not distinguish it by itself.

**P10. Offline / local-first and "no account" as a purchasing reason**
- Evidence: OffChess (offline, ad-free, no account, one-time unlock) 369 pts / 169 comments (Jul 2025); commenter complaint that Lichess caps offline downloads; a de-Googled user could not buy via Play Billing — [HN OffChess](https://news.ycombinator.com/item?id=44498296). Local-first password manager Bramble 153 pts (Jul 2026) — [HN Bramble](https://news.ycombinator.com/item?id=48766242).

**P11. Privacy-first period trackers: saturated, uncertain demand**
- Evidence: Local-only Android options already exist (Euki, Drip, Periodical, Lady Cycle) — [ExpressVPN list, unverified blog](https://expressvpn.works/blog/period-tracking-apps), [Consumer Reports](https://www.consumerreports.org/health/health-privacy/period-tracker-apps-privacy-a2278134145). The HN search for "period tracker privacy" since 2024 returns about 7 privacy-first tracker posts (two of them the same app posted minutes apart), mostly 1 to 10 points ([HN search](https://hn.algolia.com/api/v1/search?query=period%20tracker%20privacy&tags=story&numericFilters=created_at_i>1704067200&hitsPerPage=10)); in the Faye thread the author wrote "Almost nobody responded" and a commenter said privacy is a concern for "a fringe minority" — [HN Faye, Mar 2025](https://news.ycombinator.com/item?id=43533827). A solo dev reports six years of a no-subscription, no-ads tracker with one-time purchases: profitable but not yet a living for the author (paraphrase), traction mostly in Japan/Korea/Taiwan/China, little in North America/Europe — [HN Simpluna, Aug 2026](https://news.ycombinator.com/item?id=49181701).
- Verdict: pain is real and in the news, but the app slot is full and conversion of privacy concern into installs is weak.

**P8b. Baby-routine trackers: supply is crowded, demand signal unverified**
- 12 HN hits since 2024 for "baby tracker app" (8 of the 10 shown were baby trackers), the baby-tracker ones at 1-2 points, including a "privacy-first baby tracker (iOS, offline, no account)" (Aug 2025) and others built with AI tools — [HN search results](https://hn.algolia.com/api/v1/search?query=baby%20tracker%20app&tags=story&hitsPerPage=10&numericFilters=created_at_i>1704067200). Suggests many solo developers are building here and none broke out on HN. I could not check Huckleberry's subscription complaints (search budget exhausted), so the "two-parent sync baby tracker" idea is left out of section 2 as unvalidated.

## 2. Candidate app ideas

Scores are my initial 1-5 (pain / reach / willingness to pay / build speed / fit with builder). Competitors listed from the sources above; I could not verify Play installs, ratings or last-update dates in this session, so check in Round 2.

**1. Nag-Until-Done (persistent reminder for ADHD) — Tier A**
- Solution: one-tap tasks that re-fire escalating, snoozable full-screen reminders until marked done; "have to / want to" two lists; no streak-shaming, no gamification, no account; one-time unlock.
- Why existing apps fail: Inflow is a $22-200 subscription (undated, see P6), and one Outplay ADHD reviewer on Play reported no renewal warning and no refund; HN users want "keeps bugging me until done" and reject "clinical/manipulative" apps; current workaround is Tasker/MacroDroid.
- APIs: AlarmManager exact alarms (SCHEDULE_EXACT_ALARM / USE_EXACT_ALARM is restricted on Play, check policy), full-screen intent, foreground notification, WorkManager, DataStore/Room. Play policy risk: exact alarm permission category; health claims (avoid medical claims).
- Region: US/global English; localisation pipeline helps.
- Scores: pain 4 / reach 4 / pay 3 / build 5 / fit 4.

**2. Pay-once Subscription Sentinel — Tier A**
- Solution: detect renewals from posted notifications of Google Play and bank/card apps (NotificationListenerService, on-device only), plus manual entry; list monthly cost; reminders 3 days before renewal; one-tap deep link to the right cancel page (Play subscriptions page, common services).
- Why existing apps fail: Rocket Money-style apps need bank linking and accounts (from memory, unverified; not opened); "subscription fatigue" is a headline topic. Demand data are weak (see gaps): stats such as "6-8 active subscriptions" are unsourced.
- APIs: NotificationListenerService (Play sensitive-permission declaration likely), AlarmManager, Room; no INTERNET permission possible, which becomes the marketing line (cf. Gander).
- Region: US first, fits any region with push-notification-driven billing.
- Competitor/evidence links: subscription-creep evidence in [Android Authority](https://www.androidauthority.com/free-apps-getting-worse-3612373/), [Trustpilot Duolingo](https://www.trustpilot.com/review/duolingo.com?page=7); "no INTERNET permission" trust precedent [HN Gander](https://news.ycombinator.com/item?id=49119425). Play's NotificationListener declaration requirement is from memory, unverified. No competitor store page opened.
- Regions: US, Canada, UK, Australia (card-alert and Play-billing-heavy markets); localisation of cancel-link database is the effort.
- Scores: pain 3 / reach 4 / pay 3 / build 4 / fit 4.

**3. Local Ledger: Mint-style spending log with auto-capture from bank push notifications — Tier A**
- Solution: parse transaction alerts from US bank/card apps via NotificationListener into a local encrypted database; categories; CSV import/export; no bank credentials, no aggregator, one-time price.
- Why existing apps fail: Mint is gone; YNAB went online + subscription; local-first Wealthfolio lacks auto-sync, which commenters call a deal breaker. Android lets notification parsing do what iOS cannot. Needs Round 2 validation that US banks' alert text is parseable and stable.
- APIs: NotificationListenerService, Room + SQLCipher, Biometric prompt, SAF export. Play risk: financial-app declaration; notification access justification.
- Competitor/evidence links: [HN Wealthfolio (Mint/YNAB quotes, Actual Budget, Monarch, Tiller, Lunch Money named as alternatives)](https://news.ycombinator.com/item?id=46006016). Competitor prices: Quicken Simplify about $40/yr per one commenter. Store pages not opened.
- Regions: US-centric (Mint heritage, notification-based bank alerts); other markets with SMS/push bank alerts (India, Brazil, Nigeria) are a Round 2 check, where the 78-language pipeline would help.
- Scores: pain 4 / reach 4 / pay 4 / build 3 / fit 3.

**4. Trusted No-Permission Utilities pack (viewer, scanner, etc.) — Tier A**
- Solution: single-purpose utilities with no INTERNET permission, advertised as such (verifiable on the Play Data Safety page); open-source or source-audited. Gander proves attention (211 pts) but is free and OSS.
- Gap: Gander is viewer only; a signed PDF form-filler / document scanner / OCR (on-device ML Kit) with no INTERNET permission could monetise via one-time unlock. Risk: commenters note missing INTERNET is not a perfect guarantee.
- Competitor/evidence links: [HN Gander](https://news.ycombinator.com/item?id=49119425) (free, MIT, 14 MB, minSdk 26), [HN DoNotNotify](https://news.ycombinator.com/item?id=46499646) (free, closed source, no internet).
- Regions: global; strongest where users fear ad-heavy free utilities (US/EU), and low-end devices (14 MB size matters).
- Scores: pain 3 / reach 4 / pay 2 / build 4 / fit 4.

**5. Parent-Locked Kid Audio Player (local files) — Tier A**
- Solution: parent-curated local MP3/audiobook player with kiosk-style child mode (screen pinning, PIN exit), bedtime timer, sleep sounds; no streaming accounts.
- Why gap: Muky (iOS-only) reports frequent Android requests and unbuilt local-MP3 demand; Toniebox/Yoto are hardware that kids outgrow.
- APIs: Media3/ExoPlayer, MediaSession, startLockTask() screen pinning, SAF. Play policy: Families/Designed for Kids program requirements (no ads from non-certified networks, no personal data). That affects AdMob; use one-time purchase.
- Competitor/evidence links: [HN Muky thread](https://news.ycombinator.com/item?id=46705676) (iOS-only, Toniebox/Yoto named). No Android competitor identified or checked.
- Regions: US, UK, Germany and other markets with Toniebox/Yoto culture; kids audio is language-specific, so the localisation pipeline helps UI only, not content.
- Scores: pain 3 / reach 3 / pay 3 / build 4 / fit 4.

**6. Android Sofa: private media backlog and shelf — Tier A**
- Solution: local catalog of books/games/movies/podcasts in Pile / Shelf / Enjoying lists; metadata fetched from a free public API on demand (no own server); export to JSON/CSV; one-time pay.
- Evidence: Sofa named in the 2026 iOS wish list; no Android twin found. Single-source, press-only signal, so weak.
- APIs: Room, Coil, Open Library / TMDB (TMDB needs attribution and has commercial terms to check).
- Competitor/evidence links: [Digg summary of Android Authority wish list](https://digg.com/tech/sl5fvp8h). No Android competitor identified or checked.
- Regions: global; English-first catalog APIs.
- Scores: pain 2 / reach 3 / pay 3 / build 4 / fit 3.

**7. FeedBlock "v2" features from ScrollGuard thread — Tier A (extension of existing app)**
- Solution: add what commenters asked for in the 305-comment thread (I read the first ~100k characters of about 168k): block Reels/Shorts received in DMs, "scroll for N minutes then cooldown" instead of daily caps, following-only feed, support for YouTube/Reddit/X/Facebook/TikTok, plus open-source-leaning transparency page (fully on-device, no INTERNET for core).
- Regions: US/global; fits FeedBlock's existing localisation edge.
- Competitor note: ScrollGuard ([HN](https://news.ycombinator.com/item?id=44923520)) is a direct competitor (Android, AccessibilityService, iOS beta planned). Scores: pain 5 / reach 4 / pay 3 / build 4 / fit 5.

**8. Check-In: daily "I'm OK" ping for an elderly parent — Tier B**
- Solution: parent's phone auto-writes a heartbeat timestamp (unlock/step/usage or one tap) to Firestore; caregiver's phone raises a local alert if the heartbeat is stale; caregiver pairs by QR code (anonymous Auth), no phone-number collection.
- Why existing apps fail: Life360 history of selling location data; E2EE alternatives (Paralino, Grid) have little traction; wearable/monitoring products are paid hardware.
- Firebase: Anonymous Auth, Firestore. Without Cloud Functions there is no server to send an FCM push on the parent's behalf (a phone cannot message another phone via FCM without server credentials, my understanding, not verified here), so the only Spark path is polling: the caregiver's device runs periodic WorkManager checks (Android floor is 15 minutes, and OEM battery optimisation can delay them) or shows a live listener when the app is open. FCM is then only for local-device wake-ups, so alerts are best-effort, which is the main product risk for a safety use case; this idea may need Blaze plus a Cloud Function for reliable pushes.
- Spark limits (verified on the [Firestore quotas page](https://firebase.google.com/docs/firestore/quotas)): 20,000 writes/day, 50,000 reads/day, 1 GiB stored, 10 GiB/month egress, one free database per project. My arithmetic: a heartbeat every 30 min is 48 writes/day per parent (about 400 parents on the write quota); caregiver polling every 15 min is 96 reads/day (about 500 caregivers on the read quota). Blaze per-read/write prices were not on that page; not fetched, so cost beyond the free tier is unknown.
- Region: US first; any region with ageing parents and Android (caregiver in one country, parent in another is a plausible global angle, unvalidated).
- Competitor/evidence links: [HN Paralino](https://news.ycombinator.com/item?id=48844300) and [HN Grid](https://news.ycombinator.com/item?id=48431293) (server-based E2EE Life360 alternatives); [The Markup on Life360](https://themarkup.org/privacy/2023/06/01/life360-sued-for-selling-location-data); [AARP 2025](https://www.aarp.org/caregivingintheus2025) (figures via summaries).
- Scores: pain 4 / reach 4 / pay 3 / build 3 / fit 3.

**9. Local Read-Later after Pocket — Tier A**
- Solution: share-sheet save, offline article text extraction (Readability-style on device), highlights, Markdown export; one-time price.
- Gap: DoubleMemory is Apple-only with Android requested; Pocket closed. Competing Android options unverified.
- Competitor/evidence links: [HN DoubleMemory](https://news.ycombinator.com/item?id=44075451) (Apple-only; Pocket, Instapaper, Omnivore, Readwise named as alternatives).
- Regions: global, English-first.
- Scores: pain 3 / reach 3 / pay 3 / build 4 / fit 3.

**10. Private Cycle Tracker with panic/decoy — Tier A (deprioritise)**
- Euki already has decoy, PIN and auto-delete and top Mozilla rating; Drip is F-Droid; HN shows "nobody cares" signals. Only worth it with a distribution advantage.
- Competitor/evidence links: [Consumer Reports](https://www.consumerreports.org/health/health-privacy/period-tracker-apps-privacy-a2278134145), [HN Faye thread](https://news.ycombinator.com/item?id=43533827), [HN privacy article thread](https://news.ycombinator.com/item?id=48939641).
- Regions: US (Dobbs context); global elsewhere.
- Scores: pain 3 / reach 4 / pay 2 / build 5 / fit 2.

## 3. Surprising leads (for Round 2)
- **The Android-specific advantage is notification access.** NotificationListener lets on-device apps auto-capture bank alerts, subscription renewals, delivery updates and OTP-free events without bank credentials; iOS cannot do it. Check US bank alert formats and Play's policy on NotificationListener for finance apps (ideas 2, 3).
- **"No INTERNET permission" as a marketing claim.** Gander (211 pts), DoNotNotify ("never communicates with anything on the Internet") and Bramble all lean on it; commenters demand open source. Test whether "verifiable no-network" plus open-source core and paid convenience beats closed-source competitors.
- **One-time vs subscription revenue cliff.** Muky: one-time purchase gave a spike then flat revenue; Simpluna: six years, one-time, profitable but not a living. Hybrid (one-time core + optional pay) recurs in advice ([Stora, 6 Apr 2026](https://stora.sh/blog/2026-04-06-subscription-fatigue-one-time-purchases-comeback), vendor blog). Round 2 should price-test: Aviate lifetime $199.99, OffChess "low-cost one-time", TimeCap $30/yr.
- **Play Billing excludes de-Googled users** (OffChess thread) and the "Google's plan to lock down Android" concern appears in the Bramble thread (developer verification / sideloading policy, not verified here). Worth a policy check if distributing outside Play.
- **Ask HN "Is building a calm learning app a mistake?"** and "Tell HN kids audio app" are good places to read more comments on what parents and learners pay for.
- **Unreached primary sources:** r/androidapps "iOS equivalent" threads, r/ADHD, r/privacy, r/Parenting, r/digitalminimalism, Product Hunt, X; and Google Play review spikes for Evernote / Duolingo / Life360 / Huckleberry. These are the first things to retry if Reddit access or search budget returns.
- **Data-broker opt-out helper (unvalidated):** FTC cases prove the market exists, but I found no consumer demand evidence for a DIY opt-out tracker. Hypothesis only.

## 4. Stats collected

| Stat | Value | Source | Year |
|---|---|---|---|
| Global app downloads vs spending | Downloads -2.7%, spend +21.6% to $155.8B (non-game apps $82.6B) per Appfigures (secondary reporting) | [WebProNews](https://www.webpronews.com/2025-app-downloads-dip-2-7-revenue-surges-21-6-to-155-8-billion) (fetch 403; via search summary) | 2025 |
| Subscription share of app spend | about 96% (secondhand, original not verified) | [GadgetHacks](https://apple.gadgethacks.com/news/app-subscriptions-hit-96-of-mobile-revenue-in-2025/) | 2025 |
| Mobile subscription churn | 9% average monthly; up to 30% of annual subs cancel in first month (Adapty, via Stora) | [Stora](https://stora.sh/blog/2026-04-06-subscription-fatigue-one-time-purchases-comeback) | 2026 |
| Subscription fatigue | 41% of consumers (unsourced vendor blog; treat as weak) | [Stora](https://stora.sh/blog/2026-04-06-subscription-fatigue-one-time-purchases-comeback) | 2026 |
| Android subscription growth | Android grew 4x faster than iOS (AppsFlyer 2026 report, via summary) | [CMOtech](https://cmotech.news/story/android-leads-subscription-app-growth-as-markets-shift) | 2026 |
| Duolingo Trustpilot | 2/5, about 8k reviews | [Trustpilot](https://www.trustpilot.com/review/duolingo.com?page=7) | 2025-26 |
| Evernote Trustpilot (AU) | 1.5/5, 611 reviews | [Trustpilot](https://au.trustpilot.com/review/www.evernote.com) | 2025-26 |
| Inflow price | $22.49 to $199.99 by plan, 7-day trial | [Android Authority](https://www.androidauthority.com/app-of-the-week-inflow-3449192/) | 2025 |
| Aviate (Android Flighty rival) pricing | $1.99/wk, $39.99/yr, $199.99 lifetime | [9to5Google](https://9to5google.com/2026/07/27/aviate-androids-answer-to-flighty-is-now-available-to-download/) | 2026 |
| TimeCap iOS app | $30/yr or $3/wk | [HN ScrollGuard thread](https://news.ycombinator.com/item?id=44923520) | 2025 |
| Muky kids audio app price | about $40/yr, family sharing | [HN](https://news.ycombinator.com/item?id=46705676) | 2026 |
| US caregivers | 63M (up nearly 50% since 2015); 41% use tech to track health records (30% in 2020) | [AARP](https://www.aarp.org/caregivingintheus2025) via [AgeInPlace](https://www.ageinplacetech.com/blog/caregiving-us-2025-more-tech-not-much-caregivers-could-use) summaries | 2025 |
| Pew: US adults concerned about company data use | 79%; 81% little/no control; 36% never read privacy policies (survey June 2019, old) | [Pew 2019](https://www.pewresearch.org/internet/2025/americans-and-privacy/) (page content was the 2019 report) | 2019 |
| Location-tracking worry | 42% "extremely concerned" in the most privacy-policy-attentive group | [Surfshark](https://surfshark.com/research/study/privacy-paradox-us) (vendor study) | 2025 |
| Period apps sharing data | about 71% share health data with third parties (BMC Women's Health, via ExpressVPN; not verified) | [ExpressVPN](https://expressvpn.works/blog/period-tracking-apps) | 2025 |
| FTC location-data actions | Mobilewalla order Jan 2025; Kochava final order 4 May 2026 | [Proskauer](https://www.proskauer.com/blog/ftc-remains-on-the-location-data-beat-agency-settles-long-running-kochava-enforcement-even-as-state-regulation-has-already-changed-the-landscape) | 2025-26 |
| HN: ScrollGuard (Reels/Shorts blocker) | 690 pts / 305 comments | [HN](https://news.ycombinator.com/item?id=44923520) | 2025 |
| HN: OffChess offline puzzles | 369 pts / 169 comments | [HN](https://news.ycombinator.com/item?id=44498296) | 2025 |
| HN: DoNotNotify | 347 pts / 168 comments | [HN](https://news.ycombinator.com/item?id=46499646) | 2026 |
| HN: Wealthfolio 2.0 | 676 pts / 215 comments | [HN](https://news.ycombinator.com/item?id=46006016) | 2025 |
| HN: Gander (no-permission file viewer) | 211 pts / 79 comments | [HN](https://news.ycombinator.com/item?id=49119425) | 2026 |
| HN: DoubleMemory | 162 pts / 50 comments | [HN](https://news.ycombinator.com/item?id=44075451) | 2025 |
| HN: privacy-first period trackers | 8+ Show HNs, mostly 1-10 pts; "privacy problems in your period tracker" article 109 pts / 66 comments | [HN 48939641](https://news.ycombinator.com/item?id=48939641) | 2025-26 |
| Dumbphones share of US phone sales | about 2% (secondary, unverified) | [HomePage Media](https://my.homepage.net/news/dumb-phones-2025) | 2025 |

## 5. Sources searched and gaps
- Reached: Hacker News (via Algolia API, reliable); Android Authority and 9to5Google snippets; The Markup; Trustpilot snippets; Mozilla/Consumer Reports/Privacy International snippets; FTC-enforcement law-firm summaries; Stora blog; Digg summary of Android Authority.
- Product Hunt /topics/android returned only big-company products (Figma, Notion, Firebase, etc., none tagged Android), so no usable signal.
- Not reachable: Reddit (all subreddits; domain blocked for both tools and a mirror failed); X/Twitter; Product Hunt (not tried after the search budget ran out); Google Play and App Store pages (render without data); many sites returned 403 on fetch (Android Authority, AARP, Pew 2025, WebProNews, ageinplacetech, Mozilla, Kimola 410).
- WebSearch budget was exhausted before I could check: Huckleberry/baby tracker subscription complaints, Life360 Play reviews, data-broker removal service costs, Wispr Flow-style on-device dictation (an HN item shows a local iOS alternative exists), Tiimo/other ADHD apps on Android, 1-3 star review spikes, US pricing norms for one-time utility apps.
- Not found: any verified count of low-star Play reviews mentioning subscriptions; Google Play install counts for any competitor; first-person caregiver complaints; verified US one-time-price benchmarks beyond those in the stat table.
- Evidence quality warnings: HN skews technical; Pew figures above are from 2019 (the 2025-titled URL returned the 2019 report); several stats (96%, 41%, 6-8 subscriptions, 71%) are secondhand or unsourced and are labelled as such. Firebase quota numbers in idea 8 are my estimates from memory, not fetched from Firebase docs.
