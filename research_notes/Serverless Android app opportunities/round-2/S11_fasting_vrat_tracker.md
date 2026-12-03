# S11 — Fasting & vrat tracker with free history (L11), Round 2 dossier

Researched 2026-11-18, 05:24–05:45 IST. Sources: appgoblin.info app pages and search (the search endpoint hit a quota error, `{"error":"payment_required"}`, after about 10 queries), the iTunes reviews RSS, the Google suggest endpoint, F-Droid, developer.android.com, Play Console Help, and one WebSearch.

**Data caveats**
- **appgoblin install counts** look like exact numbers, not Play's "X+" ranges. appgoblin's method is not confirmed.
- **appgoblin MAU** figures are appgoblin's own estimates. Its revenue estimates are not used here because they are not credible (for example, "<$10K/month" for a 22M-install app).
- **Play Store reviews** could not be reached. iOS reviews stand in for them, and every such case is labelled "iOS proxy".

---

## Q1–Q4 answered by number (the §3 questions)

**Q1. Android competitors (verified on appgoblin and F-Droid).**
- **Market size:** Android has a large, crowded market of fasting timers. The leader is Leap Fitness "Fasting" at about 57.2M installs, rated 4.89, with ads and in-app purchases. Next come BodyFast (22.5M), Fastic (18.0M), Kompanion (11.2M), GoFasting (10.4M), Simple (7.5M) and Zero (4.0M).
- **Our pitch already exists:** Easy Fast (1.1M installs, 4.8★, updated 2026-11-10) says "No ads or account" and "Core features (Free forever)", including "Edit History".
- **Open source:** F-Droid lists three FOSS offline trackers added in 2026: FastTrack, FastTimes and MyFastingApp.
- See the table in §3.

**Q2. Did Zero's Android app also paywall history?**
- **Likely yes, but not verified.**
- **Evidence for:**
  - A competitor's blog quotes Zero's help centre: the free tier keeps "one rolling week of your tracked data", and monthly and yearly charts need Zero Plus ([NutriScan, 2026-09-19, secondary and from a competitor](https://nutriscan.app/blog/posts/is-zero-app-free-2026-zero-plus-pricing-bb793eebac)).
  - The limit is tied to the account, not the platform, so it probably applies on Android too.
- **Evidence against or stale:**
  - The Play description still lists "STATISTICS – Chart your progress" under FREE ZERO FEATURES ([appgoblin Zero page](https://appgoblin.info/apps/com.zerofasting.zero)).
  - The Play build was last updated 2026-10-05, before the 2026-11-02 iOS review about a "new version".
  - Zero's help centre returned 403, and Play reviews could not be reached.
  - Zero's primary blog post of 2026-05-06 ("Quick update: what's new in Zero") covers meal logging and "six health pillars" but says nothing about history limits or platform differences ([zerolongevity.com](https://zerolongevity.com/blog/quick-update-whats-new-in-zero/)).
- **How big the Android audience is:** Zero on Android has 4.0M installs but only about 40K MAU (appgoblin estimate). It gains about 2.1K installs a week and is rated 3.9, against 4.82 on US iOS. The pool of Zero users who might leave on Android is small.

**Q3. Navratri, Ekadashi and Ramadan apps, and their complaints.**
- **Vrat apps are kathas, calendars and reminders, not trackers.**
  - Ekadashi Reminder for ISKCON: about 389K installs, no ads, no in-app purchases.
  - Ekadashi Vrat Reminder (Mindful Bytes): about 15K installs, last updated in 2024.
  - Navratri Vrat Katha: about 156K installs.
  - Drik Panchang: about 4.7M installs, with ads and in-app purchases.
- **Main complaints (iOS proxy):** wrong dates ("I skipped my fast due to trusting this App") and paywall drift ("brought this app for 200 rupees and now … yearly subscription cost 500 rupees").
- **Ramadan:** it is covered by large prayer-time apps. Muslim Pro's complaints are about ads, including indecent ads, and paid ad-free tiers that still show ads ("Purchased ad free subscription of Rs 499 … still getting advertisements").
- **Missed-fast (qaza) tracker:** Qadaa has about 67K installs and is free and open source.
- **New entrants on iOS (country=in):** a wave of new tiny roza and vrat trackers, all with 0–5 ratings: Niyam: The Vrat Companion (2026-11-06), Sawm, Thabit, My Roza Tracker, Missed Fast Tracker. The Android equivalents could not be searched because appgoblin hit its quota error.

**Q4. Health declaration scope for a timer.**
- **Who must file:** every Play app must file the Health apps declaration ([Play Help 14738291](https://support.google.com/googleplay/android-developer/answer/14738291)).
- **Category to pick:** a fasting timer with weight and water logging falls under "Nutrition and Weight Management" in the Health and fitness group. This is light-touch.
- **Rules that come with it:** a privacy policy, the required disclaimer that it is "not a medical device and does not diagnose, treat, cure, or prevent any medical condition", a prompt to consult a professional, and no misleading health claims ([Play Help 16679511, Health content and services](https://support.google.com/googleplay/android-developer/answer/16679511)).
- **What to avoid:** Health Connect, clinical claims, and any eating-disorder messaging.

---

## 1. Verdict snapshot

**Pivot: from a generic "free-history fasting timer" to a "Vrat & Roza fasting companion" for India, MENA and Indonesia, with the intermittent-fasting timer as a secondary feature.**
- On Android, the free-history, no-ads, no-account intermittent-fasting tracker already exists: Easy Fast (1.1M installs), three FOSS apps, and 4.8★ ad-supported giants. Zero's data-hostage anger is mostly an iOS story.
- The unfilled angle is religious-fast tracking. That means accurate vrat and Ekadashi dates by location and tradition, a log of fasts kept and missed (qaza), and Ramadan sehri and iftar countdowns in 50+ languages, with no ads at all. The angle is real but needs validation:
  - Search demand is mostly for dates, katha and food. The exception is "ramadan fasting tracker printable/for kids".
  - Other indie developers are entering on iOS in 2025–26 (Niyam, Sawm, Thabit, My Roza Tracker), none with traction yet. Speed matters.
- **Keep as a niche pick.** If the coordinator needs a mass-market pick, promote an alternate.

## 2. Demand evidence (four kinds)

**1. App reviews: data-hostage anger at Zero (iOS proxy, 2025–26)**
- **US store:** 410 of Zero's latest 500 US reviews are 1–3★ (window 2025-07-01 to 2026-11-15). 58 of those match the keyword regex `histor|past fasts|data|week|record`; this count includes false positives ([iTunes RSS US](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1168348542/sortby=mostrecent/json)).
- **Clear examples:**
  - "can't see the past fasts unless I pay for it. I've been using Zero since 2019 … switching to a free app that will save all of my fasts" (3★, 2026-11-04).
  - "locks your own historical data … behind a subscription" (1★, 2026-11-02).
  - "doesn't even let you see your past fast if you don't pay now" (1★, 2026-09-18).
  - "can't access the screen to delete data without accepting subscription" (1★, 2026-10-28).
- **Rating base:** Zero has 445,318 US ratings ([iTunes search US](https://itunes.apple.com/search?term=simple+fasting&country=us&entity=software&limit=8)). Round 1 counted 127 of 150 low reviews (Apr–Nov 2026) but did not state the store; it cited 6,040 ratings.
- **UK and India stores:** UK has 282 low of 450 (window 2020–2026) and India 60 low of 138 (window 2017–2026). Neither has a clear history-paywall review: the regex hits there are login loss or older reviews. The pain is concentrated in the US ([UK RSS](https://itunes.apple.com/gb/rss/customerreviews/page=1/id=1168348542/sortby=mostrecent/json), [IN RSS](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1168348542/sortby=mostrecent/json)).
- **Others:** Fastic US has 140 low of 450, with 52 subscription, data or paywall hits ("fasting is not something that should cost money", 2026-11-11). Simple US has 81 low of 500, with 17 subscription or charge hits ("You will be charged $79").

**2. Search autocomplete (Google suggest, gl=in, 2026-11-18)**
- **"fasting app without subscription":** returns 10 variants, including "free fasting app for android without subscription", "best fasting app no subscription" and "free fasting app no subscription reddit".
- **Other "free" phrasing:** "fasting app free" returns "…no subscription", "…no ads" and "…android". "zero fasting app" returns "…free vs paid" and "…cost". "intermittent fasting app india" returns "free intermittent fasting app india" and "best intermittent fasting app free india".
- **Indonesia (hl=id):** "aplikasi puasa" returns "…gratis", "…if gratis", "…sunnah", "…ramadhan" and "…daud".
- **Vrat-side demand is about dates, katha and food, not tracking:**
  - "व्रत" returns "व्रत कब है" (when is the fast) and "व्रत कथा".
  - "navratri fasting" returns "rules", "food list", "days 2026" and "dates".
  - "qaza roza" returns "niyat", "dua" and "fidya".
  - "roza tracker" returns only itself.
  - "ekadashi app" returns "…download", "…2026" and "…iphone".
- **Tracker-specific queries:**
  - "ramadan fasting tracker" returns "…for kids", "…printable", "…pdf" and "…app": people track Ramadan fasts on paper.
  - "ekadashi tracker" returns "…app".
  - "vrat tracker" returns nothing; "missed fasts tracker" returns only itself.
- Source: [suggest endpoint](https://suggestqueries.google.com/complete/search?client=firefox&q=fasting%20app%20without%20subscription&hl=en&gl=in).

**3. Install base of religious-fast apps (appgoblin, 2026-11)**

| App | Installs | Rating | Model |
|---|---|---|---|
| [Ekadashi Reminder for ISKCON](https://appgoblin.info/apps/com.acd.ekadashi) | about 389K | 4.63 | no ads, no IAP |
| Bengali Ekadashi 2026 | about 201K | 4.73 | |
| Navratri Vrat Katha | about 156K | | |
| Hindi Vrat Katha | about 156K | | |
| [Drik Panchang](https://appgoblin.info/apps/com.drikp.core) | about 4.7M | | |
| [Ramadan Calendar & Time Table](https://appgoblin.info/apps/com.fazutech.ramadan_2018) | about 1.7M | | ads and IAP |
| [Muslim Fasting Sunnah Alarm](https://appgoblin.info/apps/com.muslim.fasting) | about 40K | | |
| [Qadaa (missed prayers and fasts)](https://appgoblin.info/apps/com.hassaneltantawy.qadaa) | about 67K | | |

Most of these come from the same source, [appgoblin search for ekadashi, vrat, ramadan and navratri](https://appgoblin.info/search/ekadashi).

**4. A wave of new indie entrants (iOS proxy, iTunes search country=in, 2026-11-18)**
- Niyam: The Vrat Companion (released 2026-11-06, 2 ratings), Sawm: Ramadan Fasting Tracker (2026-09), Thabit: Ramadan Fast Tracker (2026-03), My Roza Tracker (2026-11-13), RozaTracker (2025-10), Qadha Tracker (2026-09), Missed Fast Tracker – Ramadan (5 ratings).
- Other developers see the same gap, but nobody has traction yet.
- Source: [iTunes search "roza tracker"](https://itunes.apple.com/search?term=roza%20tracker&country=in&entity=software&limit=6) and [iTunes search "karva chauth"](https://itunes.apple.com/search?term=karva%20chauth&country=in&entity=software&limit=6).

**5. Builder and forum signals (weak)**
- On HN, "I cloned a $150/year fasting app with one prompt. It's now on the App Store" (2026-03-06) scored 5 points, and two "Show HN" simple fasting timers (2025 and 2026) scored 1–3 points ([HN Algolia](https://hn.algolia.com/api/v1/search?query=fasting%20app&tags=story)).
- These posts point to anti-subscription sentiment and also to how easy clones are to make.
- Lemmy and softwarerecs had no relevant threads.

## 3. Competitors verified

**Intermittent-fasting trackers**

| App | Store link | Installs (appgoblin) | Rating | Price model | Account? | Last update | Biggest weakness (evidence) |
|---|---|---|---|---|---|---|---|
| Leap Fitness "Fasting" | [Play](https://play.google.com/store/apps/details?id=bodyfast.zero.fastingtracker.weightloss) / [ag](https://appgoblin.info/apps/bodyfast.zero.fastingtracker.weightloss) | about 57.2M (641K MAU est.) | 4.89 (981K) | Free, ads + IAP | unknown | 2026-10-20 | Ads; claims like "Lose weight without diet and exercise". Reviews unreachable |
| BodyFast | [ag](https://appgoblin.info/apps/com.bodyfast) | about 22.5M | 4.7 (371K) | Free + subscription, no ads | unknown | 2026-11-13 | Subscription coaching. Reviews unreachable |
| Fastic | [ag](https://appgoblin.info/apps/de.fastic.app) | about 18.0M (211K MAU est.) | 4.34 (421K) | Free + Fastic Plus subscription, no ads | yes on iOS (Round 1: 16 login hits) | 2026-11-06 | iOS proxy: 140 of 450 low; "charge 44.99 after 3 days", "cannot … end my subscription" |
| Kompanion | [ag](https://appgoblin.info/apps/com.kompanion.fasting.android) | about 11.2M | 4.29 | Free + IAP, no ads | unknown | 2026-10-02 | unknown |
| GoFasting | [ag](https://appgoblin.info/apps/gofasting.fastingtracker.fasting.intermittentfasting) | about 10.4M (349K MAU est.) | 4.89 | Free, ads + IAP | unknown | 2026-10-28 | Ads |
| Simple | [ag](https://appgoblin.info/apps/life.simple) | about 7.5M (121K MAU est.) | 4.39 (147K) | Free, ads + IAP (AI coach) | yes (iOS review: confirmation email) | 2026-11-10 | iOS proxy: "Impossible to cancel", "charged $79". Now an AI weight-loss coach, not a timer |
| Zero | [ag](https://appgoblin.info/apps/com.zerofasting.zero) | about 4.0M (40K MAU est.) | **3.9** (61K) | Free + Zero Plus ($69.99/yr or $9.99/mo US), no ads | yes | 2026-10-05 | History limited to one week on the free tier (help centre, secondary source); see Q2 |
| "Intermittent Fasting Tracker" (dev: Cards) | [ag](https://appgoblin.info/apps/de.whisp.clear) | about 2.1M | 4.77 | ads + IAP | unknown | 2026-10-27 | unknown |
| **Easy Fast** | [ag](https://appgoblin.info/apps/com.easyfastapp.app) | about 1.1M (62K MAU est.) | **4.8** (30K) | **"No ads or account", core "Free forever"**, optional Pro and optional cloud sync | **no** | 2026-11-10 | Unknown. It is the closest match to our pitch, launched Feb 2024 |
| FastTrack (FOSS) | [F-Droid](https://f-droid.org/en/packages/com.darkrockstudios.apps.fasttrack/) | F-Droid, n/a | – | free | no | v5.1.1, added 2026-10-27 | small reach |
| FastTimes (FOSS) | [F-Droid](https://f-droid.org/en/packages/com.tmdev.fasttimes/) | n/a | – | free | no | added 2026-06-02 | "Simple, private, open-source" |
| MyFastingApp (FOSS) | [F-Droid](https://f-droid.org/en/packages/org.myfastingapp.app/) | n/a | – | free | no | added 2026-07-05 | "Fully offline … with an Android widget" |

**Religious-fast apps**

| App | Store link | Installs (appgoblin) | Rating | Price model | Account? | Last update | Biggest weakness (evidence) |
|---|---|---|---|---|---|---|---|
| Ekadashi Reminder for ISKCON | [ag](https://appgoblin.info/apps/com.acd.ekadashi) | about 389K (5.6K MAU est.) | 4.63 | free, no ads | unknown | 2026-06-22 | ISKCON only; reminder, not a tracker |
| Ekadashi Vrat Reminder (Mindful Bytes) | [ag](https://appgoblin.info/apps/com.mindfulbytes.ekadashivrat) | about 15K | 4.65 | IAP | unknown | **2024-09-13 (stale)** | Same-named iOS app id6447491145 (developer Mykhailo Denysov; link to this Android app unverified) (IN): 10 of 22 low, mostly "wrong dates", no notifications ([RSS](https://itunes.apple.com/in/rss/customerreviews/page=1/id=6447491145/sortby=mostrecent/json)) |
| Ekadashi Vrats For Vaishnava (iOS: Raghav Sharma; Android: Infinex Solutions; same product unverified) | iOS [id1406243705](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1406243705/sortby=mostrecent/json); Android about 5.9K | | | ₹200 one-time, then ₹500/yr subscription (review) | | | 11 of 35 low: paywall drift, ads in a devotional app, wrong dates |
| Drik Panchang | [ag](https://appgoblin.info/apps/com.drikp.core) | about 4.7M (139K MAU est.) | 4.63 (215K) | ads + IAP | unknown | 2026-09-21 | A calendar, with no personal fast log (inferred from its category; not verified) |
| Muslim Pro | iOS id388389451 | not pulled | | ads + premium (₹499 ad-free) | | | Mostly liked: only 27 of 300 recent US reviews are low (17 of those mention ads or paywall), and 22 of 200 in IN (13 do). "adult ads", "paid … still getting ads" ([RSS US](https://itunes.apple.com/us/rss/customerreviews/page=1/id=388389451/sortby=mostrecent/json)) |
| Qadaa (FOSS) | [ag](https://appgoblin.info/apps/com.hassaneltantawy.qadaa) / [F-Droid](https://f-droid.org/en/packages/com.hassaneltantawy.qadaa/) | about 67K | 4.18 | free | no | 2025-10-16 | Missed prayers and fasts only; no timer |

**Searches that found nothing or failed**
- **Hit the quota error:** "roza", "karva chauth", "vrat katha", "ekadashi vrat", "fasting timer", "vrat tracker", "qaza", "panchang" and "puasa" returned the appgoblin quota error. These are unreachable, not "nothing found".
- **Real results, no tracker:** the "vrat", "navratri" and "ekadashi" searches returned real results. None of them is a personal fast log that combines several traditions; they are kathas, calendars, bhajans and reminders.

## 4. Feasibility (Tier A, fully offline)

**Timer**
- Store the start and target timestamps in Room.
- Show an ongoing notification using `Notification.Builder.setUsesChronometer` and `setChronometerCountDown` ([docs](https://developer.android.com/reference/android/app/Notification.Builder)), so no foreground service is needed.
- Add a Glance home-screen widget and a Quick Settings tile ("start/stop fast").

**Alarms**
- The end-of-fast alert can use an inexact `setWindow()` call. Reminders for sehri, iftar and parana (the vrat-breaking time) need tighter timing.
- `SCHEDULE_EXACT_ALARM` is denied by default for new installs on Android 14+. `USE_EXACT_ALARM` is only allowed for calendar and alarm-clock apps ([docs](https://developer.android.com/about/versions/14/changes/schedule-exact-alarms)).
- **Plan:** request `SCHEDULE_EXACT_ALARM` at runtime and fall back to `setWindow` (a 10-minute minimum window).

**Hijri and Ramadan dates**
- `android.icu.util.IslamicCalendar` is available from API 24 ([docs](https://developer.android.com/reference/android/icu/util/IslamicCalendar)).
- The docs warn that the start of a religious month can differ "by up to three days" from the calculated date, because it depends on moon sighting.
- **Mitigation:** a user setting to shift the date by ±1 or 2 days, plus local sunrise and sunset times from an on-device solar calculation.

**Vrat and Ekadashi dates (the hard part)**
- Ekadashi is "the 11th tithi". Each tithi is a 12° arc of moon–sun elongation, and there are "usually 24 Ekadashis in a calendar year". Some dates differ between traditions, for example "(11-12 January in Eastern Traditions)" ([Wikipedia](https://en.wikipedia.org/wiki/Ekadashi)).
- Wrong dates are the number-one complaint about existing apps (Q3).
- **Options:**
  - (a) Compute tithi at local sunrise from sun and moon longitudes (an ephemeris library; check the licence, since Swiss Ephemeris is AGPL or commercial — licence not verified tonight).
  - (b) Ship pre-computed tables for each city and tradition (Smarta and ISKCON/Vaishnava) for 2027–2030, cross-checked against published calendars.
  - Budget 1–2 weeks for this and a test suite of known dates.

**Base platform**
- minSdk 26 (Android 8), which matches FeedBlock's targetSdk 35 setup. Device share for API 26+ is unknown (not fetched tonight).
- `POST_NOTIFICATIONS` runtime permission (Android 13+), and `RECEIVE_BOOT_COMPLETED` to re-register alarms after a reboot.
- Sunrise and sunset times use a city picker plus an on-device solar calculation, so no location permission is needed.
- Network: the Play Billing library merges in `INTERNET` itself (not verified tonight), so "no network" can't be claimed literally. Promise "no account, no data leaves the phone" instead. Export to CSV with the Storage Access Framework.

## 5. Play policy and legal risks

| Risk | Official link | Mitigation |
|---|---|---|
| Health apps declaration (category "Nutrition and Weight Management") | [14738291](https://support.google.com/googleplay/android-developer/answer/14738291) | File it accurately. Optionally skip weight logging in v1 to stay closer to "no health features" (a judgement call; the declaration is still required) |
| Disclaimer required; no misleading health claims | [16679511](https://support.google.com/googleplay/android-developer/answer/16679511) | Put "not a medical device…" in the listing and the app. No "burn fat" claims (competitors make them; we shouldn't). Show warnings for fasts over 24 h, for pregnancy and for diabetes |
| Exact alarms | [Android 14 change](https://developer.android.com/about/versions/14/changes/schedule-exact-alarms) | Use the runtime grant plus the `setWindow` fallback; don't declare `USE_EXACT_ALARM` |
| Religious content accuracy and sensitivity | n/a (reputation risk) | Choose the tradition at onboarding, show the calculation method openly, offer a "report wrong date" mailto link, and serve no ads in religious views (Muslim Pro "adult ads" backlash) |
| Repetitive-content risk if cloned per religion | flagged REP in longlist [12] | Ship one app with tradition packs, not several near-duplicate apps |
| New-account 12 testers × 14 days | [14151465](https://support.google.com/googleplay/android-developer/answer/14151465) | Run the closed test during the date-table work |

## 6. Money

**Price anchors**

| Market | Anchor | Source |
|---|---|---|
| US | Zero Plus $69.99/yr or $9.99/mo | [NutriScan, secondary](https://nutriscan.app/blog/posts/is-zero-app-free-2026-zero-plus-pricing-bb793eebac) |
| US | Fastic "44.99" and Simple "$79" | iOS US reviews (RSS above) |
| India | Ekadashi app ₹200 one-time, then ₹500/yr (resented); Muslim Pro ad-free ₹499 | iOS reviews above |
| Android generally | Paying users "overwhelmingly choose lifetime" | Round 1 [12], [Value Study write-up, secondary](https://news.lavx.hu/article/the-android-monetization-puzzle-an-indie-developer-s-four-year-journey-with-value-study) |

**Model**
- Free forever: timer, full history, export, and one tradition.
- One-time Pro at about ₹149–199 in India and about $4.99 in the US. It adds all tradition packs, widgets, themes, a family list (for example, tracking a parent's Ekadashi) and backup to a file.
- No ads in religious views. Banner ads elsewhere are optional, but they undercut the brand.

**Expectations**
- The religious niche is large but devotional users have low willingness to pay. No revenue data was found for comparable apps (appgoblin revenue estimates are not credible). Expect a small side income, not a business. This is unquantified.
- The intermittent-fasting segment on Android is dominated by free apps rated 4.8+ with ads, so willingness to pay there is low as well.

## 7. MVP build plan (solo, about 4–5 weeks)

**Week 1**
- Fast timer (presets 16:8, 18:6, OMAD and custom), Room history with edit, calendar heatmap, streaks, CSV export.

**Week 2**
- Tradition packs v1: Ekadashi (Smarta and ISKCON), Navratri (both a year), Pradosh, Purnima and Amavasya, Karva Chauth, Shravan Mondays, and Ramadan with sehri and iftar countdowns.
- Missed-fast (qaza) counter.
- Food-rule cards (what is allowed in a vrat) using static text.

**Week 3**
- Date engine or precomputed tables, with a test suite of known dates. Reuse FeedBlock's Robolectric harness.

**Week 4**
- Glance widget, Quick Settings tile, notifications, Play Billing one-time Pro (reused from FeedBlock), localisation through the 78-language pipeline (Hindi, Marathi, Gujarati, Bengali, Tamil, Telugu, Urdu, Arabic, Bahasa).

**Week 5**
- Closed test and listing.

**Reused from FeedBlock:** Billing, the localisation pipeline, the Robolectric setup, the no-signup privacy brand, and the onboarding patterns.

## 8. Weekend validation test

1. **Landing-page split test:** store-listing experiments only run on an existing app's listing, so use two landing pages with a waitlist (or ads pointing to each). Version A: "Fasting tracker — free history forever, no account". Version B: "Vrat & Roza tracker — correct Ekadashi/Navratri/Ramadan dates for your city, log every fast".
2. **Community posts (₹0):** post the B mock-up in 3–5 Hindu and ISKCON Telegram or WhatsApp groups and 2 Muslim community groups. Ask "would you use this?" and "which fasts do you keep?" Target at least 100 responses.
3. **Date-accuracy spike:** compute the 2027 Ekadashi dates for Delhi, Mumbai, Kolkata and Bengaluru and check them against Drik Panchang and the ISKCON calendar. If they don't match within one evening, budget for precomputed tables.
4. **Go/no-go:** at least 15% waitlist conversion on variant B, or at least 50 positive group replies. Otherwise drop to an alternate idea.

## 9. Key numbers

- **Android intermittent-fasting market:** Leap at about 57M installs and 4.89★; Easy Fast (no ads, no account, free history) at about 1.1M and 4.8★; Zero on Android at about 4M installs, about 40K MAU and 3.9★.
- **Zero's data-hostage anger:** about 410 of 500 recent US iOS reviews are low.
- **Religious-fast apps:** ISKCON Ekadashi about 389K, Drik Panchang about 4.7M, Ramadan Calendar about 1.7M. Their top complaints are wrong dates and ads or paywall drift.

## 10. Re-score (P G R W B F; Total = 1.5P + 1.5G + R + W + B + F)

| Score | Round 1 | Now | Why |
|---|---|---|---|
| P (pain) | 4 | **3** | The anger is real but iOS- and US-heavy (US 410 of 500 low vs India 3 history hits). Android users have free alternatives. The vrat wrong-date pain is real but the sample is small (about 20 reviews) |
| G (alternatives gap) | 3 | **3** | For plain intermittent fasting G = 2 (Easy Fast and 3 FOSS apps already offer this). For the vrat and roza tracker G = 3: an iTunes IN search found a 2025–26 wave of new indie trackers (Niyam: The Vrat Companion, 2 ratings; Sawm; Thabit; My Roza Tracker; Missed Fast Tracker, 5 ratings), but none is established. Android equivalents were not searched (appgoblin quota) |
| R (reach) | 3 | **3** | Vrat and Ramadan audiences are huge, but searches are about dates and katha, not tracking |
| W (willingness to pay) | 3 | **2** | Devotional users resent paywalls (₹200 → ₹500/yr backlash), and Android payers prefer lifetime purchases |
| B (build speed) | 5 | **4** | The timer is trivial, but date accuracy adds 1–2 weeks |
| F (fit) | 4 | **4** | Reuses Billing, localisation and the no-signup brand; no Accessibility or overlay edge |
| **Total** | **25.5** | **22.0** | **−3.5** |

The pure intermittent-fasting version scores about 21.5 (P3 G2 R3 W2 B5 F4).

## 11. Open questions

- **Zero on Android:** does it really cap history at one week (rather than the Play text still saying Statistics are free)? Check by installing Zero on Android and reading its help centre directly (403 tonight).
- **Play reviews:** what do Play reviews say for Leap, GoFasting and Easy Fast? They were unreachable; a share of ad and paywall complaints would sharpen G.
- **Missing searches:** does any Android "vrat tracker", "upvas tracker", Karva Chauth or roza log exist? Searches hit the appgoblin quota error, so re-run them on Play directly.
- **Date engine:** which ephemeris library and licence fits a closed-source app, and how accurate are the calculated Smarta and Vaishnava Ekadashi rules against published calendars?
- **Jain fasting:** is Jain fasting (upvas or pachkhan, which shows up in suggest results: "upvas pachkhan") a sharper and higher-willingness-to-pay sub-niche? Not researched.
- **Indonesia:** is there real demand there ("aplikasi puasa … gratis", "puasa daud/sunnah")? Not quantified.
