# FC2: Fact-check of alternates (A12, A16, A19, A23, A24, A49) and cross-cutting themes (00_longlist §1)

Checked 18 Nov 2026, about 05:57–06:05 IST. Method: each claim was re-opened at the cited URL or a primary source (pages downloaded with curl and searched for the claimed text; the two exam-notice PDFs were text-extracted locally; iTunes review feeds were re-pulled and re-counted). A claim is ✅ only if the fetched text says it. Nothing is marked from memory.

Legend: ✅ verified · ⚠️ weaker or different (what is true is stated) · ❌ wrong · ❓ unverifiable tonight (reason given)

## Summary

| Result | Count |
|---|---|
| ✅ verified | 40 |
| ⚠️ weaker / different | 8 |
| ❌ wrong | 0 |
| ❓ unverifiable | 2 |
| **Total claims checked** | **50** |

**No verdict is overturned.** No load-bearing claim was found to be wrong. One ⚠️ needs a real wording change (A19, NEET fingerprint file size: the official bulletin gives two different ranges). The other seven are precision fixes.

| Block | ✅ | ⚠️ | ❌ | ❓ |
|---|---|---|---|---|
| Themes (00_longlist §1) | 10 | 3 | 0 | 1 |
| A12 Mistake Bank | 5 | 0 | 0 | 0 |
| A16 Shagun register | 5 | 0 | 0 | 0 |
| A19 Exam-form scan kit | 4 | 2 | 0 | 0 |
| A23 LetterLens | 7 | 1 | 0 | 0 |
| A24 Offline read-aloud | 5 | 0 | 0 | 1 |
| A49 Call screener | 4 | 2 | 0 | 0 |

## Corrections the report writer MUST apply

Ordered by how much they affect what the report says.

1. **A19, NEET 2026 fingerprint file size.** The NTA bulletin contradicts itself. One list says finger and thumb impressions must be "in JPG/JPEG format between 10 kb to 200 kb"; the upload instructions say "File size must be between 50 kb to 300 kb". Do not print "NEET: finger impressions 50–300 KB" as a fact. Write "the NEET 2026 bulletin gives two ranges for the same upload (10–200 KB and 50–300 KB)". This strengthens the dossier's point that specs are confusing, and it means a NEET preset must be tested on the live portal.
2. **A19, "6 separate uploads with exact pixel and KB windows" (verdict snapshot).** The IBPS notice gives pixel + KB windows for **4** images (photo, signature, left thumb, hand-written declaration). The 10th certificate and the live webcam photo are the 5th and 6th uploads and have no such window in the text checked. Use the dossier's own §9 wording: "4 images with exact px + KB windows, plus a certificate and a live photo". The "system will not allow the candidate to move forward" sentence names "photographs and signature" only.
3. **Themes, review-keyword counts.** The low-star totals are exact on re-pull: Splitwise IN 71/150, Zero US 127/150, PagarBook IN 67/100. The keyword sub-counts depend on the regex: my narrower pattern gives 29 (not 34) paywall hits for Splitwise and 60 (not 67) subscription hits for Zero. Write "about 30 of 71" and "about 60–67 of 127", or keep the numbers and label them "keyword hits".
4. **Themes, PagarBook "67/100 recent".** True, but the latest 100 reviews span Aug 2024 to Nov 2026. The newest 50 alone (Aug 2025–Nov 2026) are 42 low (84%). Say "67 of the latest 100 (Aug 2024–Nov 2026)", not just "recent". The "₹15,000… my entire data will be lost" quote is real (1★, 21 Aug 2026).
5. **Themes / A19, "Microsoft Lens retired Feb 2026".** Microsoft's page: retired "starting January 9, 2026", "no longer supported after February 9", removed from both stores on 9 February 2026, scanning possible until 9 March 2026. Write "retired Jan–Mar 2026 (removed from stores 9 Feb 2026)". A19's own dates are right.
6. **A49 / themes, TRAI 140/1600 rule: keep "per PTI".** Both quotes are in the PTI report (10 Jul 2026) word for word. The TRAI press release itself was not reachable (dossier: connection refused), so cite "TRAI, as reported by PTI". The article's summary says TRAI "has banned third-party applications from blocking or tagging calls from the 1600 and 140 series"; that sentence is the publisher's summary, not a TRAI quote. A49's caution ("legal force on apps unclear") is the right level.
7. **A49, install figures drifted slightly.** AppGoblin tonight: Easy Call Blocker (now listed as "Block Unknown Callers") 632K, not 642K; KnownCalls 197K, not 199K. Calls Blacklist 43.1M is exact. Round to "about 630K" and "about 200K".
8. **A23, "58 languages".** ML Kit's translation overview says "more than 50 languages"; "58" appears only in the ML Kit site's menu text; the language-support table lists 59 codes tonight. Write "50+ languages (59 listed, including Ukrainian)".
9. **A24, "@Voice sells a $20 permanent licence".** Not confirmed. AppGoblin shows the licence as a separate paid app (124K installs) with no price, and shows the main app's revenue as 100% ads. Write "sells a one-time paid licence (price not confirmed tonight)".
10. **Themes, "12 testers: per-app vs per-account unresolved".** Still unresolved from the page alone. The page says personal accounts "must run a closed test for their app with a minimum of 12 testers… opted in continuously for at least 14 days" and never says "each app" or "first app only". Plan for a closed test per app.

## Detail: cross-cutting themes (00_longlist.md §1 and Round 1 notes 09, 11, 12, 15, 16)

| # | Claim | File | URL | Result |
|---|---|---|---|---|
| T1 | Play: new apps and updates must target API 36 (Android 16) from 31 Aug 2026; extension to 1 Nov 2026; existing apps need API 35+ | 00_longlist / R1-12 | [Play Help 11926878](https://support.google.com/googleplay/android-developer/answer/11926878) | ✅ "Starting August 31, 2026: New apps and app updates must target Android 16 (API level 36) or higher"; "extension to November 1, 2026"; "Existing apps must target Android 15 (API level 35) or higher". The extension date has passed. |
| T2 | New personal accounts (created after 13 Nov 2023) need a closed test with 12 testers opted in for 14 days | 00_longlist §1.10 / R1-12 | [Play Help 14151465](https://support.google.com/googleplay/android-developer/answer/14151465) | ✅ "a minimum of 12 testers who have been opted in continuously for at least 14 days" |
| T3 | Whether that is per app or per account | 00_longlist §1.10 | same | ❓ The page says "for their app" and has no "each app" / "first app" wording. Not settled by the page. |
| T4 | Cloud Storage for Firebase needs Blaze since 3 Feb 2026 | 00_longlist §1.10 / R1-11 | [Firebase Storage FAQ](https://firebase.google.com/docs/storage/faqs-storage-changes-announced-sept-2024) | ✅ "now requires projects to be on the pay-as-you-go Blaze pricing plan"; "This requirement went into effect starting February 03, 2026". No-cost usage remains on Blaze. |
| T5 | Remote Config: 100K fetches/day free; $0.06 per 10K above that on Blaze from 1 Sep 2026 | R1-11 | [Firebase pricing](https://firebase.google.com/pricing) | ✅ "This pricing takes effect starting September 1, 2026. No-cost up to 100,000 per day per project. Then, $0.000006 per request ($0.06 / 10K requests)… between 100,001 and 10,000,000 per day"; $0.01 / 10K above 10M. Spark column: "Up to 100,000 per day per project". |
| T6 | Spark has no phone-OTP auth and no Functions | 00_longlist §1.10 / R1-11 | [Firebase pricing](https://firebase.google.com/pricing) | ✅ Spark column shows "Phone Auth – All regions: Not applicable" and "Cloud Functions Invocations: Not applicable". |
| T7 | Firestore free quota: 50K reads, 20K writes, 20K deletes per day, 1 GiB, 10 GiB/month egress | R1-11 / A16 | [Firestore pricing](https://cloud.google.com/firestore/pricing) | ✅ exact; "reset around midnight Pacific time"; one free database per project. |
| T8 | TRAI, 10 Jul 2026: 140-series calls may not be tagged or filtered except via DND; 1600-series may not be tagged, blocked or filtered | 00_longlist (L49) / A49 | [Outlook Business / PTI](https://www.outlookbusiness.com/news/phone-calls-from-1600-number-series-cannot-be-blocked-dnd-app-can-block-calls-from-140-series-trai) | ✅ both quotes word for word, dated 10 July 2026. Secondary source; TRAI's own release not opened (see correction 6). |
| T9 | Android 15 redacts OTP notifications for notification listeners | 00_longlist (L03) / R1-16 | [Android 15 behavior changes](https://developer.android.com/about/versions/15/behavior-changes-all) | ✅ "Android will stop untrusted apps that implement a NotificationListenerService from reading unredacted content from notifications where an OTP has been detected. Trusted apps such as companion device manager associations are exempt". The page limits this to notifications "where an OTP has been detected". The `RECEIVE_SENSITIVE_NOTIFICATIONS` permission name is not on this page. |
| T10 | Splitwise IN iOS: 71 of 150 latest reviews are 1–3★ | 00_longlist §1.1 / R1-15 | [iTunes RSS, IN, id 458023433](https://itunes.apple.com/in/rss/customerreviews/page=1/id=458023433/sortby=mostrecent/json) (pages 1–3) | ✅ 71/150, window 2 Nov 2025–15 Nov 2026. |
| T11 | …of which 34 mention the paywall | same | same | ⚠️ 29 with my regex (subscri, premium, paywall, price, pro, paid, limit). Keyword count, not hand-classified. |
| T12 | PagarBook IN iOS: 67/100 low; "premium of ₹15,000… my entire data will be lost" | 00_longlist §1.1 / R1-15 | [iTunes RSS, IN, id 1547809321](https://itunes.apple.com/in/rss/customerreviews/id=1547809321/sortby=mostrecent/json) (+ page=2) | ⚠️ 67/100 is exact (42/50 + 25/50) and the quote is real (1★, 21 Aug 2026). But the 100 reviews span Aug 2024–Nov 2026, so "recent" is loose. |
| T13 | Zero (fasting) US iOS: 127/150 low; "locks your own historical data" (Nov 2026) | 00_longlist §1.1 / R1-09 | [iTunes RSS, US, id 1168348542](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1168348542/sortby=mostrecent/json) (pages 1–3) | ✅ 127/150, window 18 Apr–15 Nov 2026; quote found (1★, 2 Nov 2026). The "67 subscription" sub-count is 60 with my regex (keyword count). |
| T14 | Microsoft Lens "retired Feb 2026 (official)" | 00_longlist (L19) | [Microsoft Support](https://support.microsoft.com/en-gb/topic/retirement-of-microsoft-lens-fc965de7-499d-4d38-aeae-f6e48271652d) | ⚠️ Retired "starting January 9, 2026"; removed from stores 9 Feb 2026; scans until 9 Mar 2026. |

Not re-checked here (covered by FC1 or out of time): DPDP 13 May 2027 date (FC1 item 5), Splitwise US 80/150, Evernote 140/150, EU trader-address deadline 1 Feb 2027 (already labelled "secondary").

## Detail: A12 Mistake Bank

| # | Claim | URL | Result |
|---|---|---|---|
| 1 | Best dedicated app, Missnote: about 1.7K installs in 6 months, 191 MAU, +371 per 4 weeks | [AppGoblin](https://appgoblin.info/apps/com.mooncode.missnote) | ✅ "Released in May 2026… about 1.7K+ installs… roughly 191 monthly active users… 371 over 4 weeks" |
| 2 | Reviser: 17K installs in 10 months, 1.1K MAU | [AppGoblin](https://appgoblin.info/apps/com.por7al.reviser) | ✅ "Released in Jan 2026… 17K+ installs… 1.1K monthly active users" (the "declining" label was not checked) |
| 3 | Testbook 54.7M installs | [AppGoblin](https://appgoblin.info/apps/com.testbook.tbapp) | ✅ 54.7M+, 4.17★ |
| 4 | ML Kit Text Recognition v2 has Devanagari; bundled about 4 MB per script per architecture, unbundled about 260 KB; minSdk 23; no Tamil | [ML Kit v2 Android](https://developers.google.com/ml-kit/vision/text-recognition/v2/android), [languages](https://developers.google.com/ml-kit/vision/text-recognition/v2/languages) | ✅ all four. "This API requires Android API level 23 or above"; Hindi "Deva; supported in v2"; "Tamil" does not appear on the languages page. (The page's auto-summary still says API 21; the body says 23.) |
| 5 | Play photo policy: use the Photo Picker; full compliance mandatory since 28 May 2025 | [Play Help 14115180](https://support.google.com/googleplay/android-developer/answer/14115180) | ✅ "May 28, 2025: Full policy compliance is mandatory for all developers" |

## Detail: A16 Shagun / Moi register

| # | Claim | URL | Result |
|---|---|---|---|
| 1 | Tamil demand is proven by installs: Moitech 10K+, 3.2★ (152), updated 11 Oct 2026; MOI SOFT 10K+ | [Play Moitech](https://play.google.com/store/apps/details?id=com.moitecch.moimanager&hl=en_IN&gl=IN), [AppGoblin MOI SOFT](https://appgoblin.info/apps/com.moisoft1.moisoft1) | ✅ Play: "10K+ Downloads", "Rated 3.2 stars", "152 reviews", "11 Oct 2026". AppGoblin: MOI SOFT 10K+, 1.6K MAU. |
| 2 | The North-India gap is closed: Chandlo ships no login + offline, has 0+ installs, updated 11 Nov 2026 | [Play Chandlo](https://play.google.com/store/apps/details?id=com.trinetraailabs.chandlo&hl=en_IN&gl=IN) | ✅ "0+ Downloads"; "No login needed; your gift book opens even without internet"; "11 Nov 2026" |
| 3 | Firestore: TTL deletes have no free usage; Blaze rates $0.03 / $0.09 / $0.01 per 100K reads / writes / deletes | [Firestore pricing](https://cloud.google.com/firestore/pricing) | ✅ "do not include free usage. You must enable billing…: TTL deletes"; rates match the default row. |
| 4 | Tier B maths: about 4,000 reads and 520 writes per wedding → about 12 synced weddings per day on Spark; about $0.0017 per wedding on Blaze | (arithmetic on the row above) | ✅ 50,000 ÷ 4,000 = 12.5; $0.0012 + $0.00047 + $0.00005 ≈ $0.0017. The inputs are the dossier's own estimate. |
| 5 | Moi virundhu scale: ₹4.5 crore from about 9,000 guests (2019); ₹10 crore, about 15,000 guests, 40 counters (2022) | [DT Next 2019](https://www.dtnext.in/tamilnadu/2019/07/26/moi-virundhu-fetches-rs-45-crore-for-pudukai-host), [DT Next 2022](https://www.dtnext.in/news/tamilnadu/mla-organises-moi-virunthu-collects-rs-10-crore) | ✅ both. Older than 2024; the dossier already says to cite as culture and scale only. |

## Detail: A19 Exam-form scan kit

| # | Claim | URL | Result |
|---|---|---|---|
| 1 | IBPS PO 2026: photo 200×230 px, 20–50 KB; signature 140×60, 10–20 KB; thumb 240×240, 20–50 KB; declaration 800×400, 50–100 KB; live photo; fee Rs 850 / 175; portal blocks progress | [IBPS notice PDF](https://www.ibps.in/wp-content/uploads/Detailed-Notification_CRP-PO-XVI_Final_V1_30.06.2026.pdf) | ✅ every number and both quotes found in the PDF text (54 pages). |
| 2 | "6 separate uploads with exact pixel and KB windows" (verdict snapshot) | same | ⚠️ 4 uploads have pixel + KB windows; the certificate and live photo make 6 uploads in total. See correction 2. |
| 3 | NEET 2026: finger and thumb impressions 50–300 KB; "Polaroid and Computer-generated photos are not acceptable" | [NTA bulletin PDF](https://cdnbbsr.s3waas.gov.in/s37bc1ec1d9c3426357e69acd5bf320061/uploads/2026/02/202602231394640855.pdf) | ⚠️ "File size must be between 50 kb to 300 kb" is there, but another list in the same bulletin says "between 10 kb to 200 kb" for the same item. The Polaroid quote and the 6–8 passport / 4–6 postcard photo line are ✅. See correction 1. |
| 4 | ML Kit Document Scanner: no camera permission, API 21+, needs 1.7 GB RAM | [overview](https://developers.google.com/ml-kit/vision/doc-scanner), [Android](https://developers.google.com/ml-kit/vision/doc-scanner/android) | ✅ "No camera permission is required"; "minimal device total RAM of 1.7GB… returns an MlKitException with error code UNSUPPORTED" |
| 5 | Microsoft Lens: retired 9 Jan 2026, removed from stores 9 Feb, scanning stopped 9 Mar; OneDrive "does not support saving scans locally" | [Microsoft Support](https://support.microsoft.com/en-gb/topic/retirement-of-microsoft-lens-fc965de7-499d-4d38-aeae-f6e48271652d) | ✅ all four points. |
| 6 | The gap is small: generic resizer at 43.3M installs (about $10K+/month); free FOSS scanners at 104K and 75K | [Photo & Picture Resizer](https://appgoblin.info/apps/com.simplemobilephotoresizer), [OSS Document Scanner](https://appgoblin.info/apps/com.akylas.documentscanner), [FairScan](https://appgoblin.info/apps/org.fairscan.app) | ✅ 43.3M+, $10K+ est.; 104K+; 75K+ (released Sep 2025). |

## Detail: A23 LetterLens

| # | Claim | URL | Result |
|---|---|---|---|
| 1 | 4.37M Ukrainians under EU temporary protection at end Sept 2026; DE 1,300,070, PL 858,545, CZ 391,720 | [Eurostat](https://ec.europa.eu/eurostat/statistics-explained/index.php?title=Temporary_protection_for_persons_fleeing_Ukraine_-_monthly_statistics) | ✅ exact. |
| 2 | Google Translate: 1.7B installs; camera translation works offline after download | [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.translate), [Translate Help](https://support.google.com/translate/answer/6142483?hl=en&co=GENIE.Platform%3DAndroid) | ✅ 1.7B+, 4.27★, updated 10 Nov 2026; "After the download is complete, camera translations will work for the downloaded…" (Android tab of the help page). |
| 3 | ML Kit Translation: 58 languages on-device, includes Ukrainian, not Pashto; "casual translations"; pivots through English | [ML Kit Translation](https://developers.google.com/ml-kit/language/translation), [language support](https://developers.google.com/ml-kit/language/translation/translation-language-support) | ⚠️ The overview says "more than 50 languages"; the table lists 59 codes, with `uk` and without Pashto. Both quality quotes are ✅. See correction 8. |
| 4 | ML Kit Entity Extraction: beta, no SLA; detects date-time, money, IBAN; German, Polish, Dutch, French supported; Czech and Ukrainian not | [Entity extraction](https://developers.google.com/ml-kit/language/entity-extraction) | ✅ "offered in beta, and is not subject to any SLA or deprecation policy"; language list has no Czech or Ukrainian; "focuses on precision over recognition". |
| 5 | Gemini Nano Summarization: English, Japanese, Korean only; about 4,000 tokens | [Summarization docs](https://developers.google.com/ml-kit/genai/summarization/android.md.txt) | ✅ "supports English, Japanese, and Korean"; "Input must be under 4000 tokens". |
| 6 | §41(2) VwVfG: posted act deemed delivered on the fourth day; in force 1 Jan 2025 | [dejure.org](https://dejure.org/gesetze/VwVfG/41.html) | ✅ "gilt am vierten Tag nach der Aufgabe zur Post als bekannt gegeben"; Postrechtsmodernisierungsgesetz "in Kraft getreten am 01.01.2025". |
| 7 | About 30 German-store iOS letter apps from 2026, at most 11 ratings | [iTunes Search, DE](https://itunes.apple.com/search?term=briefe%20verstehen&country=de&entity=software&limit=50) | ✅ Dokko has 11 ratings; the other letter apps have 0–7; almost all release dates are 2026. (One result with 17 ratings, BlueSpeech, is a speech app, not a letter app.) |
| 8 | ML Kit Document Scanner needs no camera permission | [overview](https://developers.google.com/ml-kit/vision/doc-scanner) | ✅ (same as A19 item 4) |

## Detail: A24 Offline read-aloud

| # | Claim | URL | Result |
|---|---|---|---|
| 1 | The core feature already exists free: @Voice Aloud Reader, 13.9M installs, updated 12 Nov 2026 | [AppGoblin](https://appgoblin.info/apps/com.hyperionics.avar) | ✅ "13.9M+ installs… 138K ratings… 4.38★… Store last updated Nov 12, 2026"; +81K per 4 weeks. |
| 2 | …and sells a $20 permanent licence | [AppGoblin, licence app](https://appgoblin.info/apps/com.hyperionics.avarLic) | ❓ A separate paid licence app exists (124K installs, "Price: Paid"), but no price is shown. $20 not confirmed. |
| 3 | Speechify iOS: 82/100 low in US (52 money/subscription hits); 71/100 in GB (41) | [iTunes RSS US](https://itunes.apple.com/us/rss/customerreviews/page=1/id=1209815023/sortby=mostrecent/json), [GB](https://itunes.apple.com/gb/rss/customerreviews/page=1/id=1209815023/sortby=mostrecent/json) | ✅ re-pulled and re-counted with the dossier's regex: 82/100 and 52; 71/100 and 41. Same windows. |
| 4 | `PdfRenderer.Page.getTextContents()` is API 35; `PdfRendererPreV` is "Also in S Extensions 13" | [PdfRenderer.Page](https://developer.android.com/reference/android/graphics/pdf/PdfRenderer.Page), [PdfRendererPreV](https://developer.android.com/reference/android/graphics/pdf/PdfRendererPreV) | ✅ both. |
| 5 | Piper Hindi voice (pratham) is CC BY-NC-SA 4.0 (non-commercial) | [model card](https://huggingface.co/rhasspy/piper-voices/raw/main/hi/hi_IN/pratham/medium/MODEL_CARD) | ✅ "License: http://creativecommons.org/licenses/by-nc-sa/4.0/" |
| 6 | Foreground-service declaration: video needed; media playback must be user-initiated | [Play Help 13392821](https://support.google.com/googleplay/android-developer/answer/13392821) | ✅ "Include a link to a video demonstrating each foreground service feature"; "Playback must be user-initiated". |

## Detail: A49 Contacts-only call screener

| # | Claim | URL | Result |
|---|---|---|---|
| 1 | `CallScreeningService` needs no READ_CONTACTS: only non-contact calls are passed; must answer in 5 s; sees outgoing calls; one app holds the role | [CallScreeningService](https://developer.android.com/reference/android/telecom/CallScreeningService) | ✅ "only calls which are not in the user's contacts are passed for screening, unless… READ_CONTACTS"; "within 5 seconds"; "Telecom will bind to a single app chosen by the user… when there are new incoming and outgoing calls". |
| 2 | TRAI 140 / 1600 rule (10 Jul 2026) | [Outlook Business / PTI](https://www.outlookbusiness.com/news/phone-calls-from-1600-number-series-cannot-be-blocked-dnd-app-can-block-calls-from-140-series-trai) | ⚠️ Quotes exact, but secondary; TRAI release not opened. Whether it binds a local on-device filter is not stated. See correction 6. |
| 3 | Truecaller claim: over 5.1 crore 140/1600 calls unanswered daily | same article | ✅ "over 5.1 crore calls from both series going…"; also "4 lakh calls from the 140 series and 1.25 lakh calls from the 1600 series every day". Company figure. |
| 4 | The exact spec already ships: KnownCalls 199K (Play 100K+), Easy Call Blocker 642K, Calls Blacklist 43.1M | [Play KnownCalls](https://play.google.com/store/apps/details?id=com.felenasoft.callblocker), AppGoblin: [KnownCalls](https://appgoblin.info/apps/com.felenasoft.callblocker), [Easy Call Blocker](https://appgoblin.info/apps/com.lifesoftwarelab.android.incomingcallcontrol), [Calls Blacklist](https://appgoblin.info/apps/com.vladlee.easyblacklist) | ⚠️ Play: KnownCalls "100K+", updated 28 Oct 2026. AppGoblin tonight: KnownCalls 197K, Easy Call Blocker 632K (4.55★, 3.9K), Calls Blacklist 43.1M (4.64★). Small drift only. |
| 5 | Aptora "Contacts Only – Ring Blocker": 100+ installs, Jul 2026, repeat-caller bypass | [Play](https://play.google.com/store/apps/details?id=com.aptora.contactsonly) | ✅ "100+ Downloads"; "Updated on Jul 28, 2026"; "repeat caller within a specified number of minutes rings through". Price and "no internet" wording were not re-checked. |
| 6 | Play call-log policy lists "Caller ID, spam detection, and/or spam blocking" as an exception | [Play Help 10208820](https://support.google.com/googleplay/android-developer/answer/10208820) | ✅ exact phrase, with READ_CALL_LOG among the permissions. The dossier's design needs neither permission. |

## Not checked (time)

- A12: the "44 installs" exact-spec clone and the count of "about 10 Android / 15 iOS" apps.
- A16: Moi Biller IAP ₹399–₹599; CAIT wedding counts; Tribune page (the dossier already says it returned 0 bytes).
- A19: Google suggest phrases; the "121 exam presets" web tool (the dossier says it returned 403).
- A23: KlarBlick and Dokko App Store privacy labels; RDG wording.
- A24: Google TTS Indic voice list (the dossier already marks it unverified); Android version shares.
- A49: Stack Exchange view counts; "minSdk 29 ≈ 96.6%".
