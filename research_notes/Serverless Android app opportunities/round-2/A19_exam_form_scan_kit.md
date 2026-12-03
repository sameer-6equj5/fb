# A19 (alternate L19): Local-only scanner + exact-KB exam-form kit (Tier A)

Researched 2026-11-18, 05:43-06:00 IST. Sources reached: Google suggest (gl=in), AppGoblin app pages, iTunes India search + review RSS, Lemmy API, HN Algolia, the official IBPS CRP-PO-XVI notice PDF and the NTA NEET(UG)-2026 bulletin PDF (both text-extracted locally), Microsoft Support, Play policy pages, ML Kit docs. **WebSearch worked once** (a single call, returned competitor package names). Blocked or unreachable: upsc.gov.in PDF (403), neet.nta.nic.in via WebFetch (403; reached with curl instead), chrome-stats (403), resizer.exammint.in (403), DuckDuckGo (blocked), Google Play pages. **No Play review text was read**, so every "weakness" below comes from listings and AppGoblin metadata, not from reviews.

---

## 1. Verdict snapshot
**Pivot / low-priority keep (alternate stays an alternate). Not a drop: no hard blocker.**
- Demand is real and recurring. The official IBPS 2026 notice requires **4 images with exact pixel and KB windows** (photo, signature, thumb, declaration), plus a 10th-certificate upload and a separate live photo capture; the portal "will not allow the candidate to move forward" until photo and signature match. Google suggest is full of "photo 20kb kaise kare" and "signature resize 10 to 20 kb" phrasings.
- The alternatives gap is much smaller than Round 1 assumed:
  - Generic KB resizers are huge (43.3M installs, and 4M).
  - Free in-browser tools already claim "0 uploads", offline use and 121 exam presets.
  - Free no-ads FOSS scanners exist (OSS Document Scanner 104K, FairScan 75K installs); no evidence on whether they absorbed Lens users.
  - Exam-specific Android apps are tiny (94-16K installs, no ratings). iOS India lists 8 exam-KB apps with current versions dated Aug-Nov 2026; 5 of 8 have zero ratings (max 4).
- Longlist CONFLICT flag resolved: generic scanning **is** saturated (installs in §3); only the exam-form packet niche is open, and free web tools contest it.
- The best angle is the whole **"form packet"** (photo + signature + thumb + 800×400 declaration + certificates turned into PDFs under a KB limit), with dated presets and a Hindi/regional UI. It works as a cheap ASO/SEO side-project or a funnel to ExamLock (L01), not as a main bet.

## 2. Demand evidence (≥3 kinds)

**A. Official requirement (primary source, 2026)**
- **IBPS CRP-PO/MT-XVI (notice dated 30.06.2026):**
  - Photo: 200×230 px (preferred), 20-50 KB.
  - Signature: 140×60 px, 10-20 KB, "NOT IN CAPITAL LETTERS".
  - Left thumb impression: 240×240 px at 200 DPI (3×3 cm), 20-50 KB.
  - Hand-written declaration: 800×400 px at 200 DPI (10×5 cm), 50-100 KB, in English, written in the candidate's own hand.
  - 10th certificate upload.
  - "Candidates will also be required to capture and upload their live photograph through webcam or mobile phone", either directly or via a QR code that opens a mobile web page.
  - "Until photographs and signature are as per the specifications provided, the system will not allow the candidate to move forward to the next stage."
  - Fee: Rs 850 (Rs 175 for SC/ST/PwBD).
  - Source: [IBPS notice PDF](https://www.ibps.in/wp-content/uploads/Detailed-Notification_CRP-PO-XVI_Final_V1_30.06.2026.pdf)
- **NTA NEET(UG)-2026 Information Bulletin:**
  - Left and right hand fingers and thumb impressions, JPG/JPEG, "File size must be between 50 kb to 300 kb".
  - Candidates are told to keep 6-8 passport-size and 4-6 postcard-size (4"×6") colour photos "with white background".
  - "Polaroid and Computer-generated photos are not acceptable".
  - Uploaded photos "found to be fabricated i.e. de-shaped or seem to be hand-made or computer made" lead to rejection.
  - Source: [NTA bulletin PDF](https://cdnbbsr.s3waas.gov.in/s37bc1ec1d9c3426357e69acd5bf320061/uploads/2026/02/202602231394640855.pdf). The photo and signature KB lines did not extract (likely rendered as images), so that is a gap.
- **Other exams (secondary, unverified)**, from one aggregator that contradicts itself in places ([examphotoresize.pages.dev](https://examphotoresize.pages.dev/), 2026):

| Exam | Photo | Signature |
|---|---|---|
| UPSC CSE | 200×230, 20-300 KB | 140×60, 10-300 KB |
| RRB NTPC / Group D | 200×230, 20-50 KB | 10-40 KB |
| SBI PO/Clerk | 20-50 KB | 10-20 KB; thumb 240×240, 20-50 KB |
| NEET UG | 3.5×4.5 cm at 200 DPI, 10-200 KB (secondary) | 3.5×1.5 cm, 4-30 KB |
| JEE Main | up to 300 KB | up to 30 KB |
| GATE | 480×640, 5-500 KB | 160×560, 3-150 KB |
| BPSC | 200×230, 20-200 KB | 140×60, 10-200 KB |
| UPPSC | 20-300 KB | 10-100 KB |
| MPSC | ≤50 KB | ≤30 KB |
| UP Police | 100×100, ≤50 KB | 100×50, ≤20 KB |
| PAN | 200×260, ≤50 KB | ≤30 KB |
| Passport | 600×600, ≤500 KB | none listed |

  - The aggregator's SSC CGL/CHSL entry (100×120 px, 4-12 KB) looks odd and is unverified.
- **Takeaway:** the specs **differ by exam and by year**, and the thumb, declaration and fingerprint items are newer. A single "20 KB" button is not enough; this is the product's reason to exist.

**B. Search phrasing** (Google suggest, gl=in, fetched 2026-11-18; this shows phrasing, not volume)
- "photo 20kb kaise kare" expands to 10 variants, including "photo ko 10kb se 20kb kaise kare" and "photo ko 20kb se 50kb kaise kare".
- "signature resize" expands to "signature resize 10 to 20 kb", "… for ssc", "… width and height in px", "… 30 to 50 kb".
- "ssc photo" expands to "ssc photo resizer", "ssc photo and signature size converter".
- "exam photo" expands to "exam photo resizer", "… maker", "… and signature resizer".
- "upsc photo size" expands to "… maker", "… converter", "… 2026".
- "neet photo size" expands to "… postcard", "… in pixels", "… in kb".
- "pdf 100kb" expands to "pdf 100kb compressor i love pdf".
- "aadhar pdf kb" expands to "aadhar card 200 kb pdf", "aadhaar pdf 300 kb".
- "photo ka kb kam karne wala app" and "photo resizer pi7" (pi7 is a web tool) also appear.
- "microsoft lens alternative" expands to "… android", "… free", "… open source".
- Endpoint: [suggestqueries](https://suggestqueries.google.com/complete/search?client=firefox&hl=en&gl=in&q=photo%2020kb%20kaise%20kare)

**C. Audience size** (from Round 1 note 01, its sources)
- NEET UG registered 22,79,743 in 2026 ([Wikipedia](https://en.wikipedia.org/wiki/National_Eligibility_cum_Entrance_Test_(Undergraduate))).
- JEE Main 16,04,854 in 2026 ([Wikipedia](https://en.wikipedia.org/wiki/Joint_Entrance_Examination_%E2%80%93_Main)).
- SSC CGL 34,83,411 registrations in 2024 and 28,15,445 in 2025 ([Careerpower](https://www.careerpower.in/blog/28-lakhs-candidates-applied-for-ssc-cgl-2025-exam)).
- UPSC CSE 8,19,732 applied in 2026 ([Manorama](https://www.manoramayearbook.in/current-affairs/india/2026/05/25/over-5-lakh-candidates-appear-in-upsc-cse-2026.html)).
- SBI Clerk 9,00,771 applied in 2025 ([Careerpower](https://www.careerpower.in/blog/sbi-clerk-2025-applicants-data-released)).
- (Inference) aspirants apply to several forms a year, so form-fills plausibly run to tens of lakhs per year.

**D. Supply-side signal that demand exists**
- A web tool claims "20 Lakh+" aspirants served and 121 exam presets ([ExamMint about](https://exammint-resizer.pages.dev/about), self-reported).
- At least 4 other free web tools are listed: [examphotoresize](https://examphotoresize.pages.dev/), [imageconverter-521](https://imageconverter-521.pages.dev/tools/exam-photo-resizer), [turnfile360](https://turnfile360.vercel.app/tools/form-resizer.html), and pi7 (from suggest).
- The iTunes India store lists 8 exam-KB resizer apps whose current versions are dated Aug-Nov 2026 (first-release dates not checked); 5 of 8 have 0 ratings, max 4 ([iTunes search](https://itunes.apple.com/search?term=exam+photo+resizer&country=in&entity=software&limit=8)).
- Builders see the demand; that cuts both ways.

**E. Lens refugee signal (weak)**
- Microsoft Lens:
  - Retired 9 Jan 2026.
  - Removed from Play and the App Store 9 Feb 2026.
  - Scanning stopped 9 Mar 2026.
  - The official replacement, OneDrive, "does not support saving scans locally on your device".
  - Source: [Microsoft Support](https://support.microsoft.com/en-gb/topic/retirement-of-microsoft-lens-fc965de7-499d-4d38-aeae-f6e48271652d)
- HN "Retirement of Microsoft Lens" / "Microsoft Lens has been retired" posts scored only 2-5 points ([HN Algolia](https://hn.algolia.com/api/v1/search?query=microsoft%20lens%20retire&tags=(story,comment))).
- Lemmy "FOSS scanner app surpasses Microsoft" scored 325 points but dates from Apr 2024, before the retirement. It recommends OSS Document Scanner ([lemmy.world/post/14064081](https://lemmy.world/post/14064081)).
- Where Lens users went is **not measured** (gap). Free no-ads alternatives exist, with no evidence they absorbed Lens users: FairScan (75K installs, first released 2025-09-11) and OSS Document Scanner (104K).

## 3. Competitors verified

Install counts are AppGoblin estimates fetched 2026-11-18. "Weakness" is drawn from listings and metadata only, since no Play reviews were readable. **"Account?" was not verified** for any app (listings not read; every "No"/"Adobe ID"/"Optional" entry is an unverified assumption). Revenue figures are AppGoblin **bucket floors** ("$10K+", "$200K+", "$1M+"), not point estimates. Lookups that returned nothing: Foldio (com.foldio.app), PDFgear (com.pdfgear.scanner), guessed passport-photo-maker packages; AppGoblin search is JS-only, so no keyword-ranking list.

| App | Store link | Installs | Rating | Price model | Account? | Last update | Biggest weakness (evidence basis) |
|---|---|---|---|---|---|---|---|
| Photo & Picture Resizer (Farluner, PL) | [appgoblin](https://appgoblin.info/apps/com.simplemobilephotoresizer) | 43.3M | 4.59 (271K) | Ads + IAP (65% IAP est.), revenue bucket "$10K+/mo", 153K MAU | not verified | 2026-11-04 | Generic batch resizer; exam presets and signature cleanup not mentioned on the listing |
| Photo Resizer: Crop, Resize (zmobileapps, IN) | [appgoblin](https://appgoblin.info/apps/com.zmobileapps.photoresizer) | 4M | 4.57 (46K) | Ads + IAP, <$10K/mo | No | 2026-10-26 | Generic |
| Image Compressor Resizer in KB (H. Arthur, IN) | [appgoblin](https://appgoblin.info/apps/com.arthur.hritik.shotcom) | 108K | 4.33 (393) | 100% ads | No | 2026-06-21 | "Compress photo to exact KB", but ads-only and no form-packet flow |
| Image Resizer for SSC, Forms (4ever wallpaper, IN) | [appgoblin](https://appgoblin.info/apps/com.forever.optipic) | 16K | none | Ads, no IAP | No | 2026-09-18 | No ratings; wallpaper-studio developer |
| Exam Photo Resizer & Editor (Apptivize, IN) | [appgoblin](https://appgoblin.info/apps/com.apptivize.examphotoresize) | 2.3K (269 MAU) | none | Ads | No | 2026-11-08 | Tiny |
| FormFit Photo & Signature 20kb (Zentools, PL) | [appgoblin](https://appgoblin.info/apps/com.zentools.formfit) | 380 | none | Ads + IAP | No | 2026-01-12 (stale) | Abandoned? |
| Photo Resizer for Govt Forms (HanuApps, IN) | [appgoblin](https://appgoblin.info/apps/com.hanuapps.imageresizeformfit) | 243 | none | IAP, **no ads** | No | 2026-06-22 | Tiny; description reportedly says on-device (via WebSearch snippet) |
| ExamScan: Photo & Sign Editor (marsman, IN) | [appgoblin](https://appgoblin.info/apps/mm.marsman.examscan) | 94 | none | Ads | No | 2026-07-16 | Snippet says a permissions summary flags broad media access |
| FilePrep: Photo & PDF Tools (oor, IN) | [appgoblin](https://appgoblin.info/apps/com.oor.fileprep) | ~0-few (new) | none | Ads | No | 2026-10-04 | New; ID/passport/signature maker bundle |
| Free web tools (ExamMint, examphotoresize, pi7, iLovePDF) | [ExamMint](https://exammint-resizer.pages.dev/about) | "20 Lakh+" (claim) | n/a | Free | No | 2026 | **Strongest competitor**: in-browser, claims zero uploads, 121 presets, offline after load |
| Adobe Scan | [appgoblin](https://appgoblin.info/apps/com.adobe.scan.android) | 261.5M | 4.69 (3M) | IAP sub | Adobe ID | 2026-11-03 | iOS IN reviews: "doesn't let you download the pdf… until you subscribe", "All my data is gone" ([R1 note 15](https://apps.apple.com/in/app/id1199564834)) |
| Document Scanner (Lufick, IN) | [appgoblin](https://appgoblin.info/apps/com.cv.docscanner) | 99.6M | 4.58 (3M) | Ads + IAP, ~$200K+/mo | No | 2026-11-14 | Generic; ads |
| CamScanner | [appgoblin](https://appgoblin.info/apps/com.intsig.camscanner) | 582.9M | 4.63 | Ads + sub, $1M+/mo | Optional | 2026-11-05 | Not in the India iOS store (R1 note 09); India Play status unverified |
| OSS Document Scanner (Akylas, FOSS) | [appgoblin](https://appgoblin.info/apps/com.akylas.documentscanner) | 104K | 4.42 (714) | Free, no ads | No | 2026-10-22 | Generic scanner, no KB targeting known |
| FairScan – PDF Scanner & OCR (FOSS) | [appgoblin](https://appgoblin.info/apps/org.fairscan.app) | 75K | 4.75 (410) | Free, no ads | not verified | 2026-11-13 | Generic scanner; first released 2025-09-11 |
| Microsoft Lens | [appgoblin](https://appgoblin.info/apps/com.microsoft.office.officelens) | crawl failed | — | — | — | 2026-01-07 (final) | Retired |

On iOS India, generic compressors carry ad and paywall complaints. For Compress Photos (8,530 ratings), 10 of the 24 reviews in the feed (2020-2026) are ≤3★; 2 mention ads and 2 mention payment, including "can only compress 50 photos" and "just purchased the app and realised…" ([RSS](https://itunes.apple.com/in/rss/customerreviews/page=1/id=1449007043/sortby=mostrecent/json)).

**Do any Android competitors upload images to a server?** Not verified (gap); no SDK or data-flow scans were read.

## 4. Feasibility (Tier A, fully on-device)
- **Input:**
  - Photo Picker (`PickVisualMedia`), so no READ_MEDIA_IMAGES permission. Play allows broad photo access only when it is core functionality; full compliance has been mandatory since 28 May 2025 ([Play policy 14115180](https://support.google.com/googleplay/android-developer/answer/14115180)).
  - ML Kit Document Scanner for signature, thumb, declaration and certificates:
    - API 21+, minimum 1.7 GB device RAM (UNSUPPORTED below that).
    - JPEG and/or PDF output.
    - Optional gallery import and page limit.
    - Models and UI are downloaded by Play services before first use ([ML Kit doc-scanner Android](https://developers.google.com/ml-kit/vision/doc-scanner/android)).
    - "No camera permission needed" per the overview page cited in R1 note 11 ([overview](https://developers.google.com/ml-kit/vision/doc-scanner)).
  - Fallback for <1.7 GB phones: CameraX with CAMERA permission, or gallery import only.
- **Core engine** (inference, standard Android):
  - Crop to the aspect ratio, then `createScaledBitmap` to exact pixels.
  - Binary-search JPEG quality (and, if needed, downscale) until the size falls inside [min, max] KB.
  - Pad to the minimum KB when the file is too small. Forms like IBPS have a 20 KB floor; padding via EXIF/COM segment or quality-up must be tested against portals.
  - Signature: ML Kit scan, then threshold to black on white, trim, and fit to 140×60.
  - Write JFIF/EXIF DPI = 200 where cm-at-DPI is specified (NEET/IBPS).
- **PDF under X KB:** pre-compress page JPEGs, then write a minimal PDF that embeds them as DCTDecode streams. `android.graphics.pdf.PdfDocument` may re-encode bitmaps and blow the size, so this needs testing; it is unverified.
- **Live-photo steps (IBPS-style webcam/QR) cannot be served**; the app should say so.
- **Offline:** (inference) should work fully once the ML Kit modules are downloaded; the doc does not state offline behaviour.
- **Storage:** MediaStore Downloads/Pictures, or a SAF share. No INTERNET permission is needed for the core features.

## 5. Play policy & legal risks
| Risk | Link | Mitigation |
|---|---|---|
| Implying government/exam-body affiliation (exam names, logos in the icon or title) | [Misrepresentation 9888077](https://support.google.com/googleplay/android-developer/answer/9888077): "Don't falsely claim affiliation with a government…" | No logos. A "Not affiliated with UPSC/SSC/IBPS/NTA" disclaimer in the listing and the app. Generic title ("Form Photo & Signature KB Kit"). |
| Broad media permission | [14115180](https://support.google.com/googleplay/android-developer/answer/14115180) | Photo Picker only |
| Stale or wrong presets lead to a rejected form, then 1★ reviews or liability claims | Official notices change yearly (IBPS 2026 added the declaration and live photo) | Each preset shows "as per <notice, date>" + a link; user-editable custom preset; Remote Config is unavailable in Tier A, so ship presets in app updates before exam season |
| "Fabricated/computer-made photo" rejection (NTA) if background replacement or AI enhancement is offered | [NTA bulletin](https://cdnbbsr.s3waas.gov.in/s37bc1ec1d9c3426357e69acd5bf320061/uploads/2026/02/202602231394640855.pdf) | No AI face edits; background cleanup only for signatures and documents |
| AdMob needs INTERNET, which undercuts a "no internet" trust claim | — | Claim "images never leave your phone" (true either way), or ship ad-free with one-time IAP. Whether Play Billing works without the app's own INTERNET permission is an open question. |
| Repetitive-content risk vs other tool apps | R1 note 12 (9899034) | One app, distinct listing |

## 6. Money
**Anchors**
- Exam fee is Rs 850 for IBPS ([notice](https://www.ibps.in/wp-content/uploads/Detailed-Notification_CRP-PO-XVI_Final_V1_30.06.2026.pdf)).
- India IAP is about $0.03 per download, and banner eCPM is about 1/5-1/10 of the US; price anchors are Rs 49-299 (R1 note 12).

**Category revenue** (AppGoblin buckets: floors, not point estimates)
- The 43.3M-install leader is in the "$10K+/mo" bucket (65% IAP).
- The 4M-install app is "<$10K/mo".
- All exam-specific apps are "<$10K" (the bucket says nothing finer).
- Lufick scanner is "$200K+", CamScanner and Adobe "$1M+": the money is in generic scanning and subscriptions, not exam resizing.

**Competitive price pressure:** free web tools are the default.

**Model:** free core features with a small banner, plus a **Rs 49-99 one-time "Pro"**:
- Batch "full packet" export.
- PDF merge under X KB.
- No ads.
- Unlimited custom presets.

**Realistic expectations:** seasonal spikes around big notifications. Expect a few hundred to low thousands of Rs per month unless ASO wins head terms. This is inference: no revenue data for exam-specific apps was found beyond "<$10K".

**Global Lens angle:** FairScan and OSS Document Scanner are free and ad-free, so willingness to pay outside India is unproven. The 78-language pipeline is less of an edge here than in India-regional UI.

## 7. MVP build plan (solo dev)
**v1 features**
- Pick exam from the preset list (IBPS/SBI/RRB/UPSC/NEET/JEE/state PSC/police/PAN/passport, each dated) or a custom preset (px, KB min/max, DPI, format).
- Photo: crop to ratio and hit the exact KB window.
- Signature, thumb and declaration: scan, clean, resize.
- Certificate or Aadhaar to PDF under X KB.
- "Packet" checklist per exam, with share or save to Downloads.
- Hindi plus 8-10 Indian languages.

**Timeline:** about **3-4 weeks**.
- Engine plus tests: 1 week.
- Presets plus UI: 1 week.
- PDF writer plus scanner: 0.5-1 week.
- Localisation, ASO, release: 0.5 week.

**Reuse from FeedBlock:** Compose UI kit, Play Billing, AdMob, the 78-language pipeline, Robolectric tests (the engine is pure and unit-testable). The Accessibility, Usage and overlay engine is **not** reused, so fit is lower.

## 8. Weekend validation test
1. **Engine accuracy:** run 30 real phone photos and signatures through a prototype engine. Hit 200×230 and 20-50 KB, 140×60 and 10-20 KB, and 800×400 and 50-100 KB at ≥95% first-try success. Upload the outputs to a live portal's test or registration step where possible; IBPS-style portals validate immediately.
2. **Search competition:** on a phone in India, type "photo resize kb", "signature resize", "exam photo" and "ssc photo" in Play search. Screenshot the top 10, with install badges and ratings, to see whether the head terms are winnable.
3. **Demand pull:** publish one landing page with a waitlist, or a closed-test listing. Post in 3 aspirant Telegram/WhatsApp groups ("free app: photo + signature + thumb + declaration in exact KB, offline"). Success means ≥100 sign-ups or opt-ins in 48 h.
4. **Cyber-café price:** ask 2-3 local cyber cafés what they charge per form-fill and for photo/signature resizing (unknown, see gaps). This anchors the Rs 49 price.

## 9. Key numbers
- Official IBPS 2026: 4 images with exact px+KB windows (photo 20-50 KB, signature 10-20 KB, thumb 20-50 KB, declaration 50-100 KB), plus a 10th certificate and a separate live photo capture; the portal blocks progress until photo and signature comply. NEET 2026: finger impressions 50-300 KB.
- The audience is huge: NEET 22.8L, SSC CGL 28-35L, JEE 16L, UPSC 8.2L. Supply is large too: a 43.3M-install generic resizer, free web tools claiming 20L+ users, and exam-specific Android apps at 94-16K installs.
- Monetisation is weak: the category leader sits in the "$10K+/mo" bucket on 43M installs, exam-specific apps are all "<$10K", and free web tools set the price expectation at Rs 0.

## 10. Re-score (1-5)
| Criterion | R1 | R2 | Why |
|---|---|---|---|
| Pain (P) | 3 | 3 | Official "cannot proceed" gating is real, but it is episodic and solvable by free tools |
| Alternatives gap (G) | 3 | **2** | 43.3M/4M/108K KB resizers, multiple free on-device web tools, free no-ads FOSS scanners (104K, 75K). The only gap left is the "full packet + dated presets + regional language" bundle. |
| Reach (R) | 5 | 5 | Tens of lakhs of applicants per exam; recurring every year |
| WTP (W) | 2 | **1** | Free web tools (claimed 20L+ users) set the price at Rs 0; exam-specific apps all "<$10K" with no visible IAP traction |
| Build speed (B) | 5 | **4** | Engine is easy, but preset maintenance, the KB floor, the PDF size writer and the 1.7 GB RAM fallback add work |
| Fit (F) | 4 | **3** | Reuses Billing, AdMob, i18n and tests; not the FeedBlock engine |
| **Total (1.5P+1.5G+R+W+B+F)** | 25.0 | **20.5** | −4.5: verified competitor density and a low revenue ceiling |

## 11. Open questions
- Does SSC (and do other portals) now require **live webcam/app photo capture** instead of an uploaded photo? IBPS already adds a live capture *in addition to* the upload. If others replace the upload, the photo use case shrinks. Unverified: the ssc.gov.in page is JS-only.
- Official UPSC, SSC, RRB, NTA (photo/signature KB) and state PSC specs need fetching. Only IBPS and NEET fingerprints were confirmed; the aggregator table is unverified.
- Cyber-café charge per job: no source found (search engines blocked; the NEET bulletin has a "Common Services Centres/Facilitation Centres" section but its text did not extract).
- Where Lens users went: no data. Lens's final install count is also unknown (AppGoblin crawl failed).
- Do Android competitors upload images to a server? Not checked; SDK scans not read.
- Does Play Billing work in an app without its own INTERNET permission (for a "no-internet" Pro build)?
- Does `PdfDocument` keep JPEG compression? This decides whether a custom PDF writer is needed.
- Do portals accept padded files when the photo is under the minimum KB?
- Play search ranking and difficulty for head terms: Play is unreachable from here.
