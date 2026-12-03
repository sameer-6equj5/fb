# S8 — Betting-urge blocker (L05), Round 2 dossier

Tier A (fully on-device). Researched 2026-11-18, 05:25–05:50 IST. The WebSearch tool worked once. Other sources: the Google suggest endpoint, the iTunes Search API and review RSS, AppGoblin (Play installs and ratings), Bing News RSS (headlines, snippets and publisher URLs), and direct fetches of gov.br, Agência Brasil, Exame, Vanguard, The Conversation, Wikipedia, developer.android.com and Play Help.
**Unreachable (HTTP 403):** MediaNama, Exchange4Media, SiGMA, TechCabal, Guardian NG and TechNext. Items from these are marked *headline only* or *snippet only*.
**Review evidence:** every low-star review counted below is an **iOS App Store** review. Android Play review text was not reachable.

**Where the *headline only* items come from** (Google News RSS, fetched 2026-11-18):
- Gamban unblock (MediaNama and e4m, 2 Nov 2026): [query](https://news.google.com/rss/search?q=Gamban+India+blocked+MeitY&hl=en-IN&gl=IN&ceid=IN:en)
- Brazil self-exclusion counts (Extra, Agência Brasil, NE9): [query](https://news.google.com/rss/search?q=autoexclus%C3%A3o+bets+CPFs&hl=pt-BR&gl=BR&ceid=BR:pt-419)
- Brazil Pix and Bolsa Família 2024 (O Globo, Folha, Senado): [query](https://news.google.com/rss/search?q=apostas+bets+Pix+bilh%C3%B5es+por+m%C3%AAs&hl=pt-BR&gl=BR&ceid=BR:pt-419)
- Kenya (TechCabal, The Star, Finance Uncovered, Polity): [query](https://news.google.com/rss/search?q=Kenya+betting+addiction&hl=en-KE&gl=KE&ceid=KE:en)
- Nigeria (Guardian NG $3.6bn): [query](https://news.google.com/rss/search?q=Nigeria+sports+betting&hl=en-NG&gl=NG&ceid=NG:en)
- India Telegram (Storyboard18, TOI): [query](https://news.google.com/rss/search?q=betting+Telegram+India+after+online+gaming+ban&hl=en-IN&gl=IN&ceid=IN:en)

Article bodies for these were not read.

---

## 1. Verdict snapshot

**Keep, with three changes: a different market order, a different blocking design, and a different money model.** Make it **Brazil + India co-primary** (Brazil has the stronger evidence), build v1 **on Accessibility only, without VPN**, and sell it as a **paid one-time "lock period" with no AdMob**.

- **Why keep.** People in all three regions search for this. Brazil has 25.2M bettors and a government self-exclusion tool that covers only licensed operators. Brazilians now search for "bets chinesas / ilegais / clandestina". India's betting moved to Telegram after the ban. FeedBlock's engine already does most of the job.
- **Why it's not a clean gap.** A **free charity incumbent exists: BetBlocker** (about 359K Play installs; Hindi and Punjabi are among its *website* language options, which is not confirmed for the Android app). There are also **Gamban** (about 974K installs, £24.99 a year) and **Gambling Block** (55K installs, subscription). On Play only BetBlocker is mid-rated (3.42★); Gamban is 4.12★ and Gambling Block 4.69★. Their iOS reviews describe the same failures: VPN connectivity breakage (BetBlocker 2026; Gamban mostly 2020–Jan 2022), overblocking, and missed local sites.
- **India-specific risk.** MeitY kept **Gamban blocked in India for about 3 years under Section 69A**. The reasons it reportedly gave are the capabilities this app needs. The order was reportedly reversed on 2 Nov 2026 (*headline only*).

## 2. Demand evidence (6 independent kinds; all fetched 2026-11-18 unless dated)

**A. Google autocomplete (demand phrasing; the endpoint gives no volumes).**

| Market | Query typed | Suggestions returned (selection) |
|---|---|---|
| IN, Hinglish (hl=hi, gl=in) | "betting ki lat" | **"betting ki lat kaise chhode", "online betting ki lat kaise chhode"** |
| IN, Hinglish | "satta ki lat" | **"satta ki lat kaise chhode", "satta khelne ki lat kaise chhode"** |
| IN, Hinglish | "gambling ki lat" / "online gaming ki lat" | "gambling ki lat kaise chhode"; "online gaming ki lat kaise chhode" |
| IN, Hinglish | "jua ki lat" | "jua ki lat kaise hataye / churaye / se kaise bache", "online jua ki lat kaise chhode", "jua khelne ki lat kaise chhudayen" |
| IN, Devanagari | "जुआ की लत" | "जुआ की लत कैसे छोड़े", "जुआ खेलने की लत कैसे छोड़े", "जुआ की लत कैसे छुड़ाएं"; "ऑनलाइन गेम की लत कैसे छुड़ाएं" |
| IN, **empty** | "betting chhodne ka tarika", "satta app band kaise kare", "betting app block kaise kare", "betting app kaise band kare", "betting se kaise bache", "सट्टा", "बेटिंग की लत" | **no suggestions** |
| IN, English | "betting app" | "betting apps legal in india", "betting app download apk", "betting apps banned in india", "betting app with minimum deposit 50" |
| BR (hl=pt, gl=br) | "bloquear bets" | "bloquear bets governo / pelo cpf / **no celular** / **chinesas** / ilegais / no iphone" |
| BR | "como bloquear bets" | "…no celular, pelo gov, **clandestina, chinesas, ilegais, não autorizadas, piratas**, no instagram, no google, no roteador, **no chrome**" |
| BR | "bloquear bets no celular" | "**aplicativo para bloquear bets no celular**", "como bloquear todas as bets no celular", "como bloquear **mensagens / sms de bets** no celular", "…propaganda de bets…" |
| BR | "app para bloquear bets" | "app para bloquear bets no celular", "app do governo para bloquear bets", "app para bloquear todas as bets" |
| BR | "como parar de apostar" | "…em bets, em cassino, **no tigrinho**, online, pelo gov"; "tigrinho vício", "tratamento vicio tigrinho" |
| BR | "vício em apostas" | 10 suggestions, including "…no brasil", "…dados", "…como tratar", "…questão de saúde pública" |
| EN (gl=in/ng/ke) | "how to block betting apps" | "…on android", "…permanently", "…on my phone", "how to block myself from betting apps", "how to block betting on opay app", "how to block betting sites in kenya" |

Source: `https://suggestqueries.google.com/complete/search?client=firefox&q=<q>&hl=<hl>&gl=<gl>` ([example](https://suggestqueries.google.com/complete/search?client=firefox&q=betting%20ki%20lat&hl=hi&gl=in)).

How to read it:
- The English lists are almost the same for gl=in, ng and ke ("in kenya" and "opay" also show up under gl=in). The `gl` parameter therefore does not localise English queries, so English rows are **not** evidence for any one country.
- **Only the Hinglish, Hindi and Portuguese rows count as country evidence.**
- Both exact phrases the longlist proposed returned **nothing**. Indians phrase this as quitting a habit ("…ki lat kaise chhode"), not as blocking an app. Brazilians phrase it as **blocking on the phone**, and specifically **illegal or Chinese bets**, which is exactly what the government tool does not cover.

**B. App-store rating counts (iOS, iTunes Search API, 2026-11-18).** These are a proxy for adoption. iOS undercounts India because Android dominates there.

| App (iOS) | BR ratings | US | IN | NG |
|---|---|---|---|---|
| Bet Block – Pare de Apostar (Lucas Yamashita) | **2,723** (4.78) | 516 | 11 | 33 |
| Pare de Jogar: GamblingBlock (Moxyz) | 675 | 543 | 7 | 17 |
| Parar de Apostar: BetBreaker (Moxyz) | 346 | 428 | 5 | 4 |
| Bloqueie apostas – Gamban | 264 | 129 | 0 | 2 |
| Bet Free: Bloqueador de Bets (Yamashita) | 257 | – | – | – |
| BetBlocker | 128 | 98 | 6 | 21 |

Sources: [iTunes search BR](https://itunes.apple.com/search?term=gambling%20blocker&country=br&entity=software&limit=8), [IN](https://itunes.apple.com/search?term=gambling%20blocker&country=in&entity=software&limit=8), [NG](https://itunes.apple.com/search?term=gambling%20blocker&country=ng&entity=software&limit=8), [BR "bloquear apostas"](https://itunes.apple.com/search?term=bloquear%20apostas&country=br&entity=software&limit=8).

Brazil has about 5x the US rating count for the top Portuguese app, and several new BR-only entrants in 2026 (Aegis, WealthLock, BetShield).

**C. Play installs (AppGoblin, 2026-11).**
- Gamban: about **974K** installs.
- BetBlocker: about **359K**.
- Gambling Block: about **55K**.
- Betcontrol Filter (a Kenyan developer): **410**.

Sources: [Gamban](https://appgoblin.info/apps/com.gamban.beanstalkhps.gambanapp), [BetBlocker](https://appgoblin.info/apps/mobile.betblocker), [Gambling Block](https://appgoblin.info/apps/com.moxyzstudio.gamblingblock), [Betcontrol](https://www.appgoblin.info/apps/com.blocker.blocker).

**D. Government self-exclusion uptake in Brazil (revealed behaviour).**
- The centralised CPF self-exclusion platform went live on 10 Dec 2025. Exclusion runs 1–12 months or indefinitely and is irreversible during the chosen period. **It covers only operators authorised by SPA-MF**, which must block the CPF within 72 hours, and it does no device-level blocking ([gov.br/Fazenda](https://www.gov.br/fazenda/pt-br/assuntos/noticias/2025/dezembro/plataforma-centralizada-de-autoexclusao-entra-no-ar-para-permitir-bloqueio-de-acesso-a-todos-os-sites-de-apostas)).
- About **700K** people had used it by June 2026. **69% chose an indefinite block** and **41% cited loss of control or mental health** ([Exame, Jul 2026](https://exame.com/tecnologia/examelab/autoexclusao-de-bets-como-bloquear-apps-de-apostas-no-celular-e-na-conta-bancaria/)).
- Conflicting counts: 574K by May 2026 (Extra, *headline only*); requests "grew 7x during the World Cup" (Agência Brasil and InfoMoney, Jul 2026, *headline only*); "5M+ already barred from betting" (NE9, Aug 2026, *headline only*; this probably includes Bolsa Família and debt-based blocks, so it is not comparable).
- Exame's own how-to for Android tells readers to set a 1-minute Digital Wellbeing limit and use BlockSite/AppBlock/Freedom with hand-typed domain lists. **No dedicated Android tool is recommended**, and "most banks still don't offer a bet-specific Pix filter" ([Exame](https://exame.com/tecnologia/examelab/autoexclusao-de-bets-como-bloquear-apps-de-apostas-no-celular-e-na-conta-bancaria/)).

**E. Low-star reviews on iOS (theme counts by reading each review).**

| App | Reviews counted | Themes |
|---|---|---|
| BetBlocker (GB) | 21 most recent; **17 rated 1–2★** | about 9 "doesn't block"; 4 phone slowed or no internet ("without internet access for exactly 14 hours"); 3 overblocking ("blocked sky go, bbc sport app and even my weather app") ([RSS](https://itunes.apple.com/gb/rss/customerreviews/page=1/id=1437450983/sortby=mostrecent/json)) |
| Gamban (GB) | 39; **25 rated 1–2★** | about 10 easy to uninstall or bypass (iOS-specific; most 2022–26); about 8 Wi-Fi or connection drops (**all dated 2020 to Jan 2022**, so possibly fixed); paid but not working ([RSS](https://itunes.apple.com/gb/rss/customerreviews/page=1/id=1459803064/sortby=mostrecent/json)) |
| Bet Block (BR) | 50; **21 rated 1–2★** | about 11 Safari-extension or "only works on Safari / doesn't block Chrome"; at least 6 "paid R$49.90/R$50 and nothing blocked"; "didn't block 1win"; "does it block Chinese bets too?" ([RSS](https://itunes.apple.com/br/rss/customerreviews/page=1/id=6744109036/sortby=mostrecent/json)) |
| GamblingBlock (BR) | 20; 7 rated 1★ | "stopped blocking… I relapsed and lost money"; overblocks Spotify/Netflix; charged R$39.90 ([RSS](https://itunes.apple.com/br/rss/customerreviews/page=1/id=6476784774/sortby=mostrecent/json)) |

- **Themes likely to carry over to Android:** VPN connectivity breakage, overblocking, missed local and illegal sites, no support.
- **iOS-only themes:** easy uninstall, Safari extension.

**F. India displacement and scale (context, not user voice).**
- Government figure as reported by media: 450M people lost $2.3B a year ([ARY](https://arynews.tv/india-bans-online-gambling-after-450mn-people-lost-2-3-billion), 2025).
- Takedowns: 7,800+ ([Organiser, Jan 2026](https://organiser.org/2026/01/20/335831/bharat/online-gaming-act-in-action-centre-blocks-242-illegal-betting-platforms-total-takedowns-cross-7800/)) versus 1,524 sites and apps blocked from 2022 to June 2025 per a Lok Sabha reply ([AGB](https://agbrief.com/news/25/07/2025/india-blocks-over-1500-illegal-gambling-sites-and-apps-since-2022-amid-regulatory-clampdown/), *search summary*). The scope and dates differ, so these numbers do not contradict each other.
- "IPL betting goes dark on Telegram" ([Exchange4Media, 7 Apr 2026](https://www.exchange4media.com/ipl-2026-news/ipl-betting-goes-dark-on-telegram-leaving-enforcement-agencies-scrambling-153590.html), *snippet*). Betting platforms reach users "through Telegram channels, WhatsApp links and direct phone calls" ([NDTV, 30 May 2026](https://www.ndtv.com/video/ipl-2026-the-dark-side-of-ipl-how-online-betting-apps-hook-users-with-easy-money-1106558), *snippet*).
- Tamil Nadu's regulator blocked Telegram betting groups with over 13,500 members (Storyboard18, 27 Jan 2026, *headline only*).
- The Act: passed 20–21 Aug 2025, assent 22 Aug 2025, rules reportedly notified 22 Apr 2026, challenges transferred to the Supreme Court ([Wikipedia](https://en.wikipedia.org/wiki/Promotion_and_Regulation_of_Online_Gaming_Act,_2025); the page carries an AI-text maintenance tag).

**H. Sobriety and urge-counter apps (S8 question 1, iTunes 2026-11-18).**
- Generic counters are saturated and well liked. I Am Sober has **191,454** US ratings, **10,133** BR and **483** IN, all 4.88–4.93★. Sober Time has 43,596 US and 606 BR. Days Since has 19,796 US and 1,039 IN ([US search](https://itunes.apple.com/search?term=sobriety%20counter&country=us&entity=software&limit=6), [BR](https://itunes.apple.com/search?term=sobriety%20counter&country=br&entity=software&limit=6), [IN](https://itunes.apple.com/search?term=sobriety%20counter&country=in&entity=software&limit=6)).
- Gambling-specific counters are small. "Quit Gambling: by Cashed Out" has 126 US ratings and 0 IN; QuitBet has 63 US; "Gambling Addiction Calendar" has 130 US ([US](https://itunes.apple.com/search?term=quit%20gambling&country=us&entity=software&limit=6), [IN](https://itunes.apple.com/search?term=quit%20gambling&country=in&entity=software&limit=6)).
- Review counts:
  - I Am Sober, 50 most recent US reviews: 6 rated ≤3★, **0 mention gambling**, 3 complain about paying ("the need to have a subscription in order to keep your data is ridiculous") ([RSS](https://itunes.apple.com/us/rss/customerreviews/page=1/id=672904239/sortby=mostrecent/json)).
  - I Am Sober, 50 BR reviews: 0 mention apostas.
  - Cashed Out, 11 US reviews: 9 mention gambling, all positive, e.g. "So much better than giving my hard earned money away everyday!!" ([RSS](https://itunes.apple.com/us/rss/customerreviews/page=1/id=6759234389/sortby=mostrecent/json)).
- **Reading:** counters alone are not a gap, and their WTP pain is subscription paywalls. The counter, delay and money-saved features are table stakes that **make the blocker stickier**, not a reason to buy. In India even generic counters are small (I Am Sober has 483 IN ratings).

**G. Forums (weak).**
- HN "Show HN: Pawl – iOS gambling blocker…": 1 point, 3 comments, Sep 2026 ([HN](https://news.ycombinator.com/item?id=49859862)).
- Lemmy "US gambling addiction is 'out of control'": 384 points, 41 comments, Apr 2026 ([Lemmy](https://lemmy.nz/post/36875219)).
- No Indian forum voices were reachable (Reddit is blocked).

**Scale in BR, NG and KE (the S8 question 4).**

*Brazil*
- **25.2M** bettors on online platforms in 2025 (SPA via [Exame](https://exame.com/tecnologia/examelab/autoexclusao-de-bets-como-bloquear-apps-de-apostas-no-celular-e-na-conta-bancaria/)).
- **R$62.5bn** net household losses in 2025, and about **R$351bn** sent by Pix to bets from Oct 2024 to Mar 2026 (Comsefaz on Banco Central data, [Agência Brasil, 6 Aug 2026](https://agenciabrasil.ebc.com.br/economia/noticia/2026-08/familias-brasileiras-perderam-r-625-bilhoes-para-bets-em-2025)). The article's monthly figures don't reconcile.
- Aug 2024 Banco Central study: about R$20bn a month, of which R$3bn came from Bolsa Família beneficiaries (O Globo, Folha and Senado, Sep 2024, *headlines only*).
- **Provisional Measure 1.394 (25 Sep 2026)** bans fixed-odds betting nationwide, with sites offline from 6 Oct 2026. Before it, 85 companies were authorised and about 40M active users were registered by mid-August 2026 (this is a count of accounts in the regulator's system, not people; it is not comparable with SPA's 25.2M bettors) ([Vanguard, Nov 2026](https://www.vanguardngr.com/2026/11/brazil-built-a-regulated-betting-market-then-moved-to-shut-it-down-could-african-regulators-change-course-too/)).
- **Conflict:** [Wikipedia](https://en.wikipedia.org/wiki/Gambling_in_Brazil) describes the measure as banning *online casinos*. Congress had not yet ruled when Vanguard published.
- **Implication:** if the measure stands, all remaining betting is illegal and offshore. The CPF platform then has nothing to block, and a device-level blocker becomes the only self-exclusion tool left.

*Kenya*
- 64% of Kenyan respondents bet on football in the past year (GeoPoll 2026; 2,866 people across 6 countries; *not nationally representative*), per [The Conversation, Nov 2026](https://theconversation.com/how-football-smartphones-and-mobile-money-drive-youth-sports-betting-in-africa-290999).
- Gambling taxes of KES 22.3bn in FY2023/24 ([Wikipedia BCLB](https://en.wikipedia.org/wiki/Betting_Control_and_Licensing_Board), citing Citizen Digital).
- Proposed rules would let families block relatives' betting accounts (TechCabal and The Star, Jul 2026, *headline only*).
- Leaked figures showed "£235m-a-month" (Finance Uncovered, 2020, *headline only, old*).
- **Conflict:** the Gambling Control Act is dated 2023 by Wikipedia but "Gambling Control Act, 2025" by Polity.org.za and Vanguard (2026).

*Nigeria*
- 54% bet on football (same GeoPoll caveat).
- A "$3.6bn sports betting market" (Guardian NG, Aug 2026, *headline only*).
- A 2024 Supreme Court ruling moved gaming regulation to the states ([Vanguard](https://www.vanguardngr.com/2026/11/brazil-built-a-regulated-betting-market-then-moved-to-shut-it-down-could-african-regulators-change-course-too/)).
- No reliable bettor count was found.

*Africa*: IBIA projects revenue rising from $3.5bn (2021) to $19.4bn (2030) ([The Conversation](https://theconversation.com/how-football-smartphones-and-mobile-money-drive-youth-sports-betting-in-africa-290999)).

## 3. Competitors verified

| App | Store link | Installs | Rating | Price model | Account needed? | Last update | Biggest weakness (from reviews) |
|---|---|---|---|---|---|---|---|
| Gamban | [AppGoblin](https://appgoblin.info/apps/com.gamban.beanstalkhps.gambanapp) / [iOS](https://apps.apple.com/us/app/-/id1459803064) | ~974K (Play) | 4.12★ / 5.8K (Play); iOS GB 25 of 39 recent reviews rated 1–2★ | 7-day trial, then **£24.99/yr or £2.49/mo** | not verified (likely: subscription login) | 25 Oct 2026 | Easy to bypass or uninstall on iOS (2022–26 reviews); Wi-Fi and data drops only in 2020–22 reviews; **blocked in India for about 3 years, reportedly unblocked 2 Nov 2026 (*headline only*)** |
| BetBlocker (UK charity) | [AppGoblin](https://appgoblin.info/apps/mobile.betblocker) / [site](https://betblocker.org/) | ~359K (Play); 149.9K active users claimed | **3.42★ / 4.8K** per AppGoblin; conflicts with 2.97★ / 1.3K in a search summary | **Free forever**, no ads | not verified | 13 Nov 2026 | Overblocks normal apps; misses sites; VPN connectivity problems (iOS GB reviews) |
| Gambling Block (Moxyz, FR) | [AppGoblin](https://appgoblin.info/apps/com.moxyzstudio.gamblingblock) | ~55K | 4.69★ / 5.8K | Subscription required for all features (price not retrieved; BR iOS reviews mention R$39.90) | not verified | 2 Nov 2026 | "Stopped blocking, I relapsed"; overblocks Spotify/Netflix; no support (BR iOS); ships AppsFlyer and Amplitude SDKs despite a "no data" claim |
| Betcontrol Filter (Wexastech, KE) | [AppGoblin](https://www.appgoblin.info/apps/com.blocker.blocker) | 410 | none | Free, ad-supported | not verified | 15 Aug 2025 | Tiny and stale. Its description mentions only Accessibility, so it is a **precedent that a no-VPN design can be listed**; its permissions were not verified |
| Bet Block / Bet Free / AntiBet (Lucas Yamashita) | [iOS](https://itunes.apple.com/search?term=bloquear%20apostas&country=br&entity=software&limit=8) | iOS only as far as checked (Android not verified) | 4.78★ / 2,723 (BR) | Paid; reviews cite R$49.90 | not verified | 30 Jul 2026 | Safari-only; misses 1win and Chinese bets |
| Generic blockers (AppBlock, BlockSite) | [iOS AppBlock](https://itunes.apple.com/search?term=gambling%20blocker&country=br&entity=software&limit=8) | large | 4.6–4.7★ | freemium | – | Nov 2026 | No betting list; users must type domains by hand (Exame's advice) |
| Brazil government CPF self-exclusion | [gov.br](https://www.gov.br/fazenda/pt-br/assuntos/noticias/2025/dezembro/plataforma-centralizada-de-autoexclusao-entra-no-ar-para-permitir-bloqueio-de-acesso-a-todos-os-sites-de-apostas) | ~700K users | – | free | gov.br silver or gold account | – | Licensed operators only, and those may no longer exist after the September 2026 ban |

**Searches that found nothing:**
- No India-specific or Hindi-first betting blocker turned up in the iTunes IN search. Every IN result was a global app with 0–11 ratings.
- An India-specific search of Play could not be run, because Play pages are blocked.
- **Gamban in India:**
  - Its app and site were made inaccessible under a Section 69A order for more than 3 years.
  - It filed in Delhi HC in July 2026. On 30 Sep 2026 the court told MeitY to decide within 4 weeks ([MediaNama, snippet](https://www.medianama.com/2026/09/223-delhi-hc-meity-gamban-blocking-order/)).
  - "MeitY reverses Section 69A blocking order, unblocks Gamban" (MediaNama and Exchange4Media, 2 Nov 2026, *headline only*).
  - Its iOS IN listing exists with 0 ratings, which fits a fresh unblock.
  - Whether it is available on Play in India now is not verified.

**Gap score.**
- Apply the §2 sensitivity rule: does BetBlocker count as a "good free incumbent"? It is free, ad-free and covers 1.5M+ sites. But it is rated 3.42★ (mixed), its reviews describe broken connectivity and overblocking, and it has no regional lists or urge tools.
- **Verdict: an adequate but mediocre free incumbent. G stays 3.**
- The gap that remains: **local, illegal, Chinese and Telegram coverage, no-VPN reliability, urge tools and money-saved, Hindi and Portuguese UX.**

## 4. Feasibility

**Detecting betting apps.**
- Read the foreground package from AccessibilityService window-state events, the same mechanism as FeedBlock, or from UsageStatsManager.
- Indian betting apps are often APK downloads ("betting app download apk" is a suggestion), so a package list will miss many of them. Add **label and keyword heuristics** on window text: "aviator", "satta matka", "1xbet", "deposit bonus", "odds", "tigrinho". This is an inference.
- No QUERY_ALL_PACKAGES is needed, because the package name arrives with the accessibility event. That policy applies only when an app needs broad visibility ([Play 10158779](https://support.google.com/googleplay/android-developer/answer/10158779)).

**Detecting betting sites without a VPN.**
- Accessibility can read the browser URL-bar text (Chrome, Samsung Internet, Edge, Opera, Firefox, Brave) and match it against an offline domain list plus keyword regexes, then show an overlay or perform GLOBAL_ACTION_BACK. This is an inference based on FeedBlock's existing view-reading. Browser view IDs change, so they need per-browser maintenance.
- **Precedent:** Betcontrol Filter is on Play, and its description mentions only Accessibility. Its permissions were not verified.
- **Where this cannot reach:**
  - In-app browsers and WebViews (Telegram, Instagram) don't always expose a URL. The fallback is on-screen keyword detection.
  - Telegram channels and bots: screen text can be scanned for betting keywords and handles, at the cost of false positives. Mini-app WebViews may not expose text.
  - Encrypted or obfuscated betting UIs and links sent by phone call are out of reach.
  - Desktop and other devices are out of reach.

**Private DNS.**
- `DevicePolicyManager.setGlobalPrivateDnsModeSpecifiedHost` (API 29) "**May only be called by the device owner**" ([developer.android.com](https://developer.android.com/reference/android/app/admin/DevicePolicyManager#setGlobalPrivateDnsModeSpecifiedHost(android.content.ComponentName,%20java.lang.String))). A Play consumer app cannot set it.
- The only route is a guided screen that walks the user to Settings → Private DNS and a third-party DNS-over-TLS filtering resolver. That breaks Tier A purity.
- Whether a free resolver with a gambling category exists is **not verified** (gap).

**Local VpnService (v2, optional).**
- All three main competitors use local VPN + Accessibility + Device Admin ([Gamban](https://appgoblin.info/apps/com.gamban.beanstalkhps.gambanapp), [BetBlocker](https://appgoblin.info/apps/mobile.betblocker), [Gambling Block](https://appgoblin.info/apps/com.moxyzstudio.gamblingblock)).
- This is the source of the connectivity complaints. It also blocks the user's own VPN, which matters in India, where Telegram itself is sometimes reached via VPN ([ET Telecom, Jun 2026](https://telecom.economictimes.indiatimes.com/news/mvas-apps/telegram-stops-working-for-existing-users-in-india-but-operational-on-vpn/131797294)).
- Recommendation: keep v1 VPN-free and offer DNS-filter VPN as opt-in strict mode later.

**Uninstall and tamper resistance.**
- Competitors use Device Administrator. Reuse FeedBlock's strict-mode approach.
- Whether Play permits Device Admin purely as uninstall protection was **not verified** on the policy page fetched.

**Urge tools.** The 10-minute delay screen with breathing or call-a-friend, the money-saved counter (user-entered weekly spend × days clean), streaks and lock periods (1–12 months or indefinite, mirroring Brazil's platform) are all plain Compose with local storage.

**Platform and offline.**
- Fully offline. The blocklist ships inside the app and updates with app updates. A static list hosted on GitHub raw is a borderline Tier A option, and it would break the no-INTERNET mitigation in §5.
- minSdk 26 should cover most devices, but the device share was not retrieved.
- targetSdk 35, as in FeedBlock.

## 5. Play policy and legal risks

| Risk | Rule | Mitigation |
|---|---|---|
| Accessibility (non-tool use) | Prominent in-app disclosure separate from other data disclosures, with affirmative consent; declaration form plus a video of the consent flow including decline; no autonomous AI actions; deterministic rules are allowed ([Play 10964491](https://support.google.com/googleplay/android-developer/answer/10964491)) | Reuse FeedBlock's passed declaration text and video; rule-based matching only |
| VpnService (if v2) | Must be core functionality; declaration plus a ≤90-second video and a consent video; no traffic manipulation for monetisation ([Play 12564964](https://support.google.com/googleplay/android-developer/answer/12564964), via Round 1 [12]) | Ship v1 without VPN; add VPN later as an opt-in with its own declaration; no ads in the app |
| Repetitive content vs FeedBlock | Multiple apps with highly similar functionality are banned ([Play 9899034](https://support.google.com/googleplay/android-developer/answer/9899034)) | A separate listing only if the features really differ (urge tools, money counter, lock periods, betting lists); otherwise make it a FeedBlock "Betting mode" |
| Health claims | Health declaration; non-medical apps must not claim to treat anything ([Play 9878878](https://support.google.com/googleplay/android-developer/answer/9878878)) | "Not a treatment"; link to helplines (numbers to verify) |
| **India Section 69A (state blocking)** | MeitY blocked Gamban for about 3 years. Reported reasons (*search summary* of Exchange4Media and SiGMA): Android privacy, "super app" ability to monitor browser activity and other apps, users seeing more gambling ads after cancelling. Reversed 2 Nov 2026 (*headline*) | No INTERNET permission in the betting build (provably offline, no analytics SDKs); publish a data-flow page; avoid ads. **This requires a separate listing** (FeedBlock carries AdMob) **with lists updated only through app updates** (no GitHub-raw fetch). Whether Play Billing's library adds INTERNET to the merged manifest is **unverified**: it may need INTERNET, in which case the claim becomes "no analytics, no ads, no data leaves the phone" |
| AdMob serving gambling ads to recovering gamblers | Not verified whether the "Gambling & betting" ad category can be fully blocked in AdMob | **No ads**; paid model only |
| Brazil regulatory flux | MP 1.394 lapses or converts at Congress; scope conflict (all fixed-odds betting vs casinos) | The product works either way; copy says "bloqueia bets legais e ilegais" |
| Kenya and Nigeria | No rule on blockers found; Kenya's proposed family-block rules (*headline*) | "Trusted person" PIN mode |

## 6. Money

**Price anchors.**
- Gamban: £24.99 a year or £2.49 a month after a 7-day trial ([AppGoblin](https://appgoblin.info/apps/com.gamban.beanstalkhps.gambanapp)).
- Brazil iOS blockers: R$39.90–R$49.90, inferred from reviews complaining about the charge ([BR reviews](https://itunes.apple.com/br/rss/customerreviews/page=1/id=6744109036/sortby=mostrecent/json)).
- BetBlocker: free.
- India: Round 1 anchor of ₹99–₹299 lifetime for no-account utilities ([12]).

**Revenue reality.**
- AppGoblin estimates **under $10K a month** each for Gamban and Gambling Block (IAP).
- A solo app should plan for hundreds of dollars a month, not thousands. This is an estimate with no direct data.

**Model.**
- Free core: block list, urge delay, counter.
- **Paid "Lock" one-time purchase:** lock periods, strict mode, trusted-person PIN, Telegram keyword shield. Suggested prices: ₹149–₹299 in India, R$19.90–R$29.90 in Brazil (undercutting the R$49.90 apps), about $4.99 for NG and KE on regional pricing.
- A short "commitment" product (e.g. 90-day lock at ₹99 / R$14.90) fits the 1–12-month framing of Brazil's platform.
- **No AdMob,** for policy, trust and MeitY-optics reasons.

## 7. MVP build plan (solo; about 4–5 weeks)

**v1 features**
1. Betting app and site blocking via Accessibility, using offline lists for IN (satta/matka, aviator, 1xbet-class offshore brands), BR (licensed brands plus Chinese and pirate brands, tigrinho) and NG/KE (SportyBet, Betika and others; lists to be compiled).
2. Keyword shield for in-app browsers and Telegram screen text.
3. Urge screen: a 10-minute delay with a breathing timer, "call my person", and "what I'd lose" from the user's own numbers.
4. Money-saved counter and streak in ₹, R$, ₦ and KSh.
5. Lock period (1–12 months or indefinite) plus a strict mode reused from FeedBlock.
6. Languages: Hindi, Hinglish, pt-BR, English and Swahili through the existing 78-language pipeline.
7. No network permission.

**Reused from FeedBlock:** the AccessibilityService engine, overlay, strict and uninstall protection, Play Billing, the localisation pipeline, Robolectric tests and the declaration text and video. **New work:** blocklist curation (the main ongoing cost), keyword matching, urge and counter UI.

**Schedule:** about 1 week on lists and matching, 1 week on the urge and counter UI, 1 week on lock and billing, 1 week on localisation and policy assets, plus a buffer.

**v2:** opt-in local-VPN DNS filter, a betting-notification blocker via NotificationListener (BR asks about blocking "sms/mensagens de bets"; NLS policy not verified), and Pix/UPI app friction after betting-like screens (overlaps with S-list Scam Shield).

## 8. Weekend validation test

1. Publish two Play custom store listings or pre-registration pages: "Bloqueador de Bets — bloqueia bets ilegais e chinesas" (pt-BR) and "Betting/Satta ki lat chhodo — blocker + paisa bachao counter" (hi). Run ₹2,000 / R$100 of Google Ads on "aplicativo para bloquear bets no celular", "bloquear bets chinesas", "betting ki lat kaise chhode" and "satta ki lat kaise chhode". Measure CTR, CPC and pre-registration rate by country.
2. Fake door in FeedBlock: add a "Betting blocker mode (beta)" toggle and count taps from IN and BR users over 72 hours.
3. Collect 50 Indian betting app or APK names and 50 Brazilian "bet chinesa" domains from public Telegram channels. Measure how many BetBlocker and Gamban already block, by testing on a spare phone. That number is the real size of the gap.
4. Scrape Android Play reviews (run a scraper locally) for BetBlocker, Gamban and Gambling Block. Count 1–3★ reviews about VPN connectivity, overblocking and missed local sites, to confirm the iOS themes carry over.

**Pass bar (a suggestion):** a pre-registration rate of at least 5% in either country and at least 30% of the sampled local sites unblocked by incumbents.

## 9. Key numbers

- **Brazil:** 25.2M bettors (2025); R$62.5bn net losses (2025); about 700K CPF self-exclusions, 69% indefinite; a nationwide ban from 6 Oct 2026 shifts betting to illegal sites.
- **India:** 450M players and $2.3B lost a year (government figure via media); betting has moved to Telegram; Gamban was blocked for about 3 years and reportedly unblocked on 2 Nov 2026 (*headline only*).
- **Incumbents:** Gamban ~974K installs at £24.99 a year; BetBlocker ~359K installs, free, 3.42★; the top BR iOS blocker has 2,723 ratings.

## 10. Re-score (Round 1 → Round 2)

| Factor | R1 | R2 | Why |
|---|---|---|---|
| P (pain) | 4 | 4 | Relapse and loss voices in reviews ("recaí e perdi dinheiro"); 41% of Brazil's self-excluders cite loss of control |
| G (gap) | 3 | 3 | Searched: the free incumbent BetBlocker is only 3.42★ on Play, with 2026 iOS complaints about overblocking and connectivity; there are no regional, illegal-site or Telegram lists and no urge tools. Paid Gamban (4.12★) and Gambling Block (4.69★) are better rated but charge subscriptions. I judge BetBlocker not "good", so no −1.5. **Sensitivity: with the −1.5 rule applied, total = 24.25** |
| R (reach) | 3 | 4 | Brazil adds 25.2M bettors and strong blocking-specific queries; India's Hinglish quit-queries exist; NG and KE remain the thinnest evidence |
| W (WTP) | 2 | 3 | Rests mainly on **iOS** payers in Brazil (R$39.90–49.90 for weak blockers) and Gamban's £24.99 a year. The only Android revenue signal is AppGoblin's estimate of under $10K a month per app. Hold at 2 if Android WTP must be shown directly; that gives a total of 25.5 |
| B (build) | 5 | 4 | Engine reused, but list curation and per-browser URL reading are ongoing work |
| F (fit) | 5 | 5 | The same Accessibility, overlay and strict-mode stack the builder has already shipped |
| **Total** | **25.5** | **26.5** | 1.5·4 + 1.5·3 + 4 + 3 + 4 + 5 = **26.5** (+1.0). Evidence strength moves from M-W to **M-S** (6 kinds, 3 regions, but iOS-heavy) |

## 11. Open questions

- What do Android Play reviews of BetBlocker, Gamban and Gambling Block say? This is the biggest gap: Play pages are blocked.
- Are the Brazilian iOS leaders (Bet Block, Bet Free, AntiBet by Lucas Yamashita; Moxyz's BetBreaker and Casino Block) on Play in Brazil, and with what installs? Only Moxyz's Gambling Block was confirmed on Play (55K). The Brazil pivot depends on this.
- Is Gamban actually live on Play India after 2 Nov 2026? What exactly did MeitY object to (primary text)?
- What share of Indian betting runs through sideloaded APKs, Telegram WebViews or mini-apps that Accessibility can't read?
- Is there a free filtering DNS-over-TLS resolver with a gambling category, for the guided Private DNS option?
- Does Play allow Device Admin as self-exclusion uninstall protection (the policy page was not checked)? Can AdMob's gambling category be blocked (moot if the app has no ads)?
- What happens to Brazil's MP 1.394 in Congress (deadline around late Nov 2026), and does it cover all fixed-odds betting or casinos only?
- Nigeria and Kenya: a nationally representative bettor count; Kenya Act year (2023 vs 2025); the status of the family-block rules.
- Which helpline numbers to list in-app (India Tele-MANAS, Brazil CVV/SUS)? These need verifying before shipping.
- Search volumes: the suggest endpoint shows phrasing only; Google Trends and Keyword Planner were not checked.
