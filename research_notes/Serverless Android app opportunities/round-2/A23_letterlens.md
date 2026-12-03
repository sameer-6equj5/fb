# A23 LetterLens: on-device official-letter reader (Round 2b deep dive, alternate L23)

Researched 18 Nov 2026, 05:43-06:2x IST. WebSearch was not used. Working sources: Google suggest, iTunes Search API (DE storefront), App Store pages, HN Algolia, Lemmy, AppGoblin (WebFetch), developers.google.com, and support.google.com. Every number has a URL. Anything without one is labelled inference or gap.

---

## 1. Verdict snapshot

### Takeaway
**Keep, but pivot the positioning.** Make it "LetterLens: Frist and amount finder with offline translation, nothing uploaded", not "letter translator". Google Translate already does offline camera translation (1.7B installs). In 2026 the German App Store filled with about 30 near-identical cloud-AI "Briefe verstehen" apps, none of which has traction (11 ratings at most). The open gap is narrow but real:
- private, offline, structured extraction of deadline, amount, IBAN and reference number;
- a reminder;
- an Amtsdeutsch glossary in the user's language;
- all of it on Android, where 3 of the 4 iOS clones we checked have no listing and the fourth (Brievly) has 49 installs.

The trade-off is that v1 cannot offer the plain-language explanation the cloud apps sell, because Gemini Nano summarisation is EN/JA/KO and flagship-only. So v1 is translate + extract + glossary + reminder.

### Cited Findings
- Google Translate Android: 1.7B+ installs, 4.27★, 9M ratings, updated 10 Nov 2026 — [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.translate). Camera translation works offline: "After the download is complete, camera translations will work for the downloaded language(s) even when you're disconnected from the internet" — [Google Translate Help](https://support.google.com/translate/answer/6142483?hl=en)
- About 30 German-storefront iOS apps for "Briefe verstehen", "Behördenbrief", "Amtsdeutsch" and "Fristen" were released Feb-Nov 2026. The highest rating count is 11 (Dokko, BriefBox) — [iTunes Search API, DE](https://itunes.apple.com/search?term=briefe%20verstehen&country=de&entity=software&limit=10) (see §3)

### Inferences
- Many builders converging on the idea is a supply signal (AI-wrapper gold rush), not proof of demand. Zero traction across about 30 apps also says that ASO alone does not win here. Distribution through migrant NGOs, integration courses and Ukrainian communities would be the moat.

### Gaps
- No Play-side install data for any dedicated letter app (see §3).

---

## 2. Demand evidence

### Takeaway
Real but only moderately quantified:
- a large target population;
- explicit "verstehen" search phrasing tied to specific notices (Bürgergeld, Jobcenter, BAföG, tax);
- deadline-calculation searches;
- a 49-point Lemmy thread on absurd official language;
- strong supply-side signals: about 30 iOS apps in 2026, and NGO and state pilots in Round 1.

There is no Ukrainian-language search signal, and HN is silent.

### Cited Findings
1. **Population (2026).** About 4.37M Ukrainians under EU temporary protection at end Sept 2026: DE 1,300,070, PL 858,545, CZ 391,720 — [Eurostat](https://ec.europa.eu/eurostat/statistics-explained/index.php?title=Temporary_protection_for_persons_fleeing_Ukraine_-_monthly_statistics) (via Round 1 note 04).
2. **Search phrasing (Google suggest, DE, Nov 2026; Google gives no volumes, so these are qualitative).**
   - "behördenbrief" → "behördenbriefe verstehen", "behördenbrief vorlage", "behördenbrief schreiben" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=de&gl=de&q=beh%C3%B6rdenbrief)
   - "bescheid verstehen" → "bürgergeld bescheid verstehen", "bafög bescheid verstehen", "jobcenter bescheid verstehen", "grundsteuerbescheid verstehen", "bescheid steuererklärung verstehen", "kinderzuschlag bescheid verstehen" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=de&gl=de&q=bescheid%20verstehen)
   - "amtsdeutsch" → "amtsdeutsch übersetzer", "amtsdeutsch wörterbuch", "amtsdeutsch lernen" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=de&gl=de&q=amtsdeutsch)
   - "brief übersetzen" → "brief übersetzen foto", "brief übersetzen lassen" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=de&gl=de&q=brief%20%C3%BCbersetzen)
   - "widerspruchsfrist" → "widerspruchsfrist berechnen", "…steuerbescheid", "…nebenkostenabrechnung", "…pflegegrad", "…mahnbescheid" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=de&gl=de&q=widerspruchsfrist). This supports a deadline calculator.
   - "brief vom jobcenter" → "…zu spät erhalten", "…nicht erhalten", "gelber brief vom jobcenter" — [suggest](https://suggestqueries.google.com/complete/search?client=firefox&hl=de&gl=de&q=brief%20vom%20jobcenter). People worry about timing.
   - **Negatives:** "brief übersetzen app", "amtsdeutsch übersetzer app", "behördenbriefe verstehen app" and "finanzamt brief verstehen" return no suggestions. Ukrainian-script queries ("лист від jobcenter", "переклад листа jobcenter") also return none. People search for the letter type, not for an app.
3. **Community.** feddit.de "Warum darf sich der Staat so absurd ausdrücken?": 49 points, 24 comments, Aug 2023 — [Lemmy/feddit](https://feddit.de/post/2513150). HN Algolia searches for "Amtsdeutsch", "German bureaucracy letters" and "official letters translate" found no relevant story ([HN API](https://hn.algolia.com/api/v1/search?query=Amtsdeutsch&tags=story)). Negative result.
4. **Supply-side and institutional signals (Round 1, note 04).**
   - Totoy (Vienna; founder Francis Rafal): photo → AI translation/summary for migrants and functional illiterates — [derStandard](https://www.derstandard.at/story/3000000187573/app-wien-uebersetzung-behoerden-deutsch)
   - mika "kostenloser Behördenbrief-Übersetzer" showing steps and Fristen — [ingenieur.de, Feb 2025](https://www.ingenieur.de/technik/fachbereiche/kuenstliche-intelligenz/amtsdeutsch-entziffern-so-hilft-ki-bei-behoerdenbriefen/). The article is labelled "Anzeige"; its claims are company quotes.
   - Amal pilot in Baden-Württemberg — [evangelisch.de Dec 2024](https://www.evangelisch.de/inhalte/237444/19-12-2024/amal-tour-app-will-umgang-mit-behoerden-erleichtern)
   - 2026 iOS glut: about 30 apps (§3).
5. **Severity.** A journalist's machine-translated school letter changed meaning ("completely wrong letter"), and a missed deadline can make a notice final — Round 1 note 04, citing [Tagesspiegel Background](https://background.tagesspiegel.de/digitalisierung-und-ki/monitoring/ki-hilfe-bei-amtsdeutsch-un) (URL truncated in note 04; not re-opened).

### Inferences
- The suggest data points to an SEO and landing-page play ("Jobcenter Bescheid verstehen", "Widerspruchsfrist berechnen") feeding the app. Each letter type is a long-tail page.
- Elderly native German speakers ("selbst Muttersprachler haben ihre Schwierigkeiten" — [ingenieur.de](https://www.ingenieur.de/technik/fachbereiche/kuenstliche-intelligenz/amtsdeutsch-entziffern-so-hilft-ki-bei-behoerdenbriefen/)) need explanation, not translation. LetterLens v1 serves them only through extraction and glossary.

### Gaps
- No search volumes (no Trends or Keyword Planner access).
- Reddit (r/germany, r/Ukrainians_in_Germany) and Telegram groups were unreachable. These are probably where the real voice is.
- No survey figure on how many migrants struggle with letters. The ingenieur.de article gives none, only ifo's €146bn bureaucracy cost.
- Round 1's claim "hallucination risk per ingenieur.de" is **not supported**: the article contains no hallucination or privacy warning.

---

## 3. Competitors verified

### Takeaway
There are three groups:
1. Giant general translators (Google Translate offline camera; DeepL, which is cloud-based).
2. General chat AIs (ChatGPT 1.7B installs).
3. About 30 tiny 2026 iOS "Briefe verstehen" apps, all cloud-processed and none with traction.

On Android, we checked 4 iOS bundle IDs on AppGoblin. Three return 404 (foldy, LetterGuard, Postklar). One exists: Brievly, with **49 installs and 0 ratings**. AppGoblin search is unusable, so other Android apps cannot be ruled out. **Bottom line: no Android letter app with traction was found.**

| App | Store link | Installs / ratings | Rating | Price model | Account? | Last update | Biggest weakness |
|---|---|---|---|---|---|---|---|
| Google Translate (camera) | [AppGoblin](https://appgoblin.info/apps/com.google.android.apps.translate) | 1.7B+ inst, 9M ratings | 4.27 | Free | No | 10 Nov 2026 | Translates line by line. No deadline, amount or action extraction, no reminders. Overlay camera text is hard to reread or save. Pivot via English for non-EN pairs is inferred (ML Kit uses the same offline models). |
| DeepL | [AppGoblin](https://appgoblin.info/apps/com.deepl.mobiletranslator) | 27M inst, 437K ratings | 4.66 | Freemium/sub | Optional | 12 Nov 2026 | Cloud upload. No extraction. |
| ChatGPT | [AppGoblin search page](https://appgoblin.info/search?q=briefe%20verstehen) | 1.7B inst, 67.8M ratings | n/a | Free/sub | Yes | n/a | Cloud upload of sensitive letters, account required, hallucination risk (inference). |
| Dokko: Briefe & Post verstehen (iOS) | [App Store](https://apps.apple.com/de/app/id6761738484) | 11 ratings | 5.0 | 2 free analyses, then Basic €3.99 / Pro €6.99 / Pro yearly €69.90 / Plus €14.99 (one-time vs recurring unclear) | Not stated | 31 May 2026 | "Dokumente werden zur Analyse verschlüsselt übertragen" (uploads), which contradicts "Scans bleiben lokal". 25 output languages incl. UK, Dari, Tigrinya, Somali. Developer is not a declared trader. |
| KlarBlick (iOS) | [App Store](https://apps.apple.com/de/app/id6796895370) | 3 ratings | 5.0 | Premium €4.99 (period unclear), 7-day trial | Name and email linked | 11 Nov 2026 | Uploads documents. Output only DE/EN/TR/AR/RU, so no Ukrainian. |
| BriefBox (pdm solutions GmbH, iOS) | [iTunes](https://itunes.apple.com/search?term=fristen%20briefe&country=de&entity=software) | 11 ratings | 4.8 | Free + IAP | n/a | 30 Oct 2026 | Bookkeeping and letters for SMEs, not migrants. |
| foldy: Papierkram & Fristen (iOS) | same | 7 ratings | 5.0 | Free + IAP | n/a | 14 Nov 2026 | `com.foldy.foldy` has no Android listing ([AppGoblin 404](https://appgoblin.info/apps/com.foldy.foldy)). |
| LetterGuard: Briefe verstehen (iOS) | [iTunes](https://itunes.apple.com/search?term=amtsdeutsch&country=de&entity=software) | 3 ratings | 5.0 | Free + IAP | n/a | 6 Nov 2026 | `com.letterguard.app` has no Android listing ([AppGoblin 404](https://appgoblin.info/apps/com.letterguard.app)). |
| Brievly – AI Letter Assistant (**Android**) | [AppGoblin](https://appgoblin.info/apps/com.brievly) | **49 installs**, 0 ratings | — | Free + IAP (iOS) | n/a | 23 Aug 2026 | The only Android letter app verified. Negligible traction. Cloud "KI". |
| Postklar | [AppGoblin 404](https://appgoblin.info/apps/app.postklar.Postklar) | iOS 5 ratings | 5.0 | — | — | 21 Oct 2026 | No Android listing under its iOS bundle ID. |
| Other 2026 iOS clones, each 0-5 ratings | [iTunes searches](https://itunes.apple.com/search?term=briefe%20verstehen&country=de&entity=software&limit=10) | 0-5 | — | Free + IAP | — | Jul-Nov 2026 | Brievly, Postklar, Clarta, bliqq, Letrin, BriefAI Germany, BriefEasy, Terminoo, Papierpilot, Paperly, Briefwacht, MeinKompass, Amtwise, Amtsbrief, Brief verstanden, BriefPilot, Brief-ly, Brief-Erklärer, Klaroo AI, DocCheck, SpecterAI, CalmClick ("Ist das Betrug?"). All "KI" by naming. |
| Totoy | [derStandard](https://www.derstandard.at/story/3000000187573/app-wien-uebersetzung-behoerden-deutsch) | unknown | — | unknown | — | — | totoy.ai now 301-redirects to [closingloops.ai](https://www.closingloops.ai/), a B2B AI-enablement consultancy that doesn't mention Totoy. Inference: the consumer product may have been discontinued or pivoted (unconfirmed). |
| mika Behördenbrief-Übersetzer | [ingenieur.de](https://www.ingenieur.de/technik/fachbereiche/kuenstliche-intelligenz/amtsdeutsch-entziffern-so-hilft-ki-bei-behoerdenbriefen/) | unknown | — | Free | — | 2025 | Cloud AI. App availability not verified. |

### Inferences
- Positioning gap: every dedicated app that discloses processing uploads the letter. None of them claims "no INTERNET permission".
- Google Translate covers "what does this line say". Nobody on Android was verified to do "when is the deadline, how much, which reference, remind me" offline.

### Gaps
- Play installs for Android versions of these apps. AppGoblin search returns generic charts, and only two bundle IDs were checked.
- Low-star review text: all the iOS apps have under 12 ratings, so there is nothing to mine.

---

## 4. Feasibility (Tier A, fully on-device)

### Takeaway
Feasible on almost any Play-services phone using four free ML Kit components. There are hard limits:
- OCR has no Cyrillic, which is fine because the letters are Latin-script.
- Translation is "casual" quality and pivots through English for DE→UK.
- Entity extraction is beta and doesn't cover Czech.
- Gemini Nano summarisation is not usable for DE or UK.

### Cited Findings
- **Capture.** ML Kit Document Scanner handles capture, auto-crop and stain removal. UI and models come from Play services, it is fully on-device, and **no camera permission** is needed — [Doc scanner](https://developers.google.com/ml-kit/vision/doc-scanner) (Round 1 note 11).
- **OCR.** Text recognition v2 covers Latin, Chinese, Devanagari, Japanese and Korean — [Text recognition v2](https://developers.google.com/ml-kit/vision/text-recognition/v2). DE, PL, CZ, NL and FR letters are Latin, so they are covered. Cyrillic is not listed, so the app cannot OCR Ukrainian or Russian text (it doesn't need to).
- **Translation.** "Translate text between 58 languages, entirely on device" ([ML Kit](https://developers.google.com/ml-kit/language/translation/translation-guidelines)). The language list includes uk, de, pl, cs, nl, fr, ro, ru, ar, fa, tr, be, bg — [Language support](https://developers.google.com/ml-kit/language/translation/translation-language-support). **Not supported:** Pashto, Tigrinya, Kurdish, Somali, all of which Dokko offers through the cloud. Google warns: "While suitable for casual translations, it's recommended to evaluate the quality for specific use cases and consider Cloud Translation API for higher fidelity needs" and "When you translate between non-English languages, English is used as an intermediate translation, which can affect quality" — [ML Kit Translation](https://developers.google.com/ml-kit/language/translation). DE→UK is therefore DE→EN→UK.
- **Extraction.** ML Kit Entity Extraction (beta, "not subject to any SLA or deprecation policy") detects Date-Time, Money/Currency (Arabic numerals only), IBAN, Address, Phone, Email, URL and Tracking number. Languages include **German, Polish, Dutch, French**, Russian, Turkish and Arabic, but **not Czech or Ukrainian**. "This API focuses on precision over recognition" — [Entity extraction](https://developers.google.com/ml-kit/language/entity-extraction).
- **GenAI.** Gemini Nano Summarization supports English, Japanese and Korean only, about 4,000 tokens, beta, and runs only on flagship devices. All GenAI inference runs foreground only — [Summarization docs](https://developers.google.com/ml-kit/genai/summarization/android.md.txt), [ML Kit GenAI](https://developers.google.com/ml-kit/genai) (Round 1 note 11). The Prompt API needs Nano 2-4 flagships.

### Inferences (design)
- **Pipeline.** Doc scanner → OCR (Latin) → language ID → run entity extraction **on the German source text** (more accurate than on the translation) → German rule layer → translate paragraph by paragraph to the user's language, with the German original shown side by side → "Key facts" card: deadline, amount, IBAN, Kassenzeichen/Aktenzeichen/Steuernummer/BG-Nummer, sender type → Calendar intent plus a local reminder through AlarmManager (FeedBlock-style scheduling).
- **German rule layer: regex plus keyword tables.**
  - Sender classification: Jobcenter, Finanzamt, Ausländerbehörde, Familienkasse, Krankenkasse, Rundfunkbeitrag, Inkasso.
  - Reference keys: "Aktenzeichen", "Kassenzeichen", "BG-Nummer", "Steuernummer", "Kundennummer".
  - Amount cues: "zu zahlen", "Nachzahlung", "Erstattung", "Betrag".
  - Deadline cues: "bis zum", "spätestens", "innerhalb von … Wochen/eines Monats", "Frist".
  - Document types: "Rechtsbehelfsbelehrung" (= appealable decision), "Anhörung", "Mahnung", "Vollstreckung".
- **Relative deadlines are the hard part.** Many Fristen read "innerhalb eines Monats nach Bekanntgabe", so an absolute-date detector misses them. The app should compute: letter date + 4 days (deemed delivery) + 1 month. Always show it as "estimated, check the letter", and let the user enter the envelope receipt date.
- **Verified rule.** §41(2) VwVfG: a posted administrative act "gilt am vierten Tag nach der Aufgabe zur Post als bekannt gegeben". This wording comes from the Postrechtsmodernisierungsgesetz, in force since 1 Jan 2025 (it was the third day before). The fiction does not apply if the letter arrived later, and in doubt the authority must prove receipt — [dejure.org §41 VwVfG](https://dejure.org/gesetze/VwVfG/41.html). Tax (§122 AO) and social-law (SGB X §37) equivalents were not checked. Inference: they were changed in parallel.
- **Glossary.** About 300-500 curated Amtsdeutsch terms (Bescheid, Widerspruch, Mitwirkungspflicht, Bedarfsgemeinschaft, Säumniszuschlag, Fiktionsbescheinigung…). Each gets a plain-language explanation pre-translated into the builder's 78 languages through the existing localisation pipeline. This is the defensible content asset, and it works offline even where ML Kit Translation fails (Pashto, Tigrinya).
- **Model and device footprint.** Language packs download on demand (Round 1 recorded roughly 30 MB per pack; not re-verified). OCR and the doc scanner work on low-end devices with Play services. No Nano dependency in v1.
- **Permissions.** None needed for scanning. Add POST_NOTIFICATIONS and SCHEDULE_EXACT_ALARM or a calendar intent for reminders. INTERNET is needed only for the one-time ML Kit model download, because models come through Play services. Inference: the app can still claim "no data leaves the phone", but probably not "no INTERNET permission" if ads or billing are added.
- **minSdk.** ML Kit supports API 21+ (not re-verified tonight). Target minSdk 24-26 and reuse the FeedBlock baseline.

### Gaps
- Real-letter accuracy of DE→UK via the English pivot on Amtsdeutsch. This needs a test set of 20 letters.
- Exact pack sizes. ML Kit translation attribution and usage guidelines (the fetched guidelines page was the wrong page).
- On-device alternative for plain-language rewriting in DE/UK on mid-range phones (a LiteRT-LM Gemma model of 0.5-1.5 GB is a possible v2; not evaluated).

---

## 5. Play policy and legal risks

### Cited Findings
- **Data safety.** "'Collect' means transmitting data from your app off a user's device". Out of scope: "User data accessed by your app that is only processed locally on the user's device and not sent off device" — [Play Data safety help](https://support.google.com/googleplay/android-developer/answer/10787469). A truly on-device LetterLens can declare **no data collected**. KlarBlick, by contrast, declares name, email, photos and user content linked to identity ([App Store](https://apps.apple.com/de/app/id6796895370)).
  - **Mitigation:** do not use cloud crash logs containing OCR text. AdMob, if used, must be disclosed and conflicts with the "nothing leaves" message, so go ad-free.
- **Legal-advice risk (DE Rechtsdienstleistungsgesetz).** A legal service is "jede Tätigkeit in konkreten fremden Angelegenheiten, sobald sie eine rechtliche Prüfung des Einzelfalls erfordert" — [Wikipedia RDG](https://de.wikipedia.org/wiki/Rechtsdienstleistungsgesetz).
  - **Mitigation:** translation, extraction, a generic glossary and "where to get free help" referrals (Migrationsberatung, Verbraucherzentrale). No "you should object" advice and no generated objection letters in v1. Show a disclaimer: "not legal advice; deadline is an estimate". Case law on automated legal tools (e.g. BGH Smartlaw 2021) was not verified tonight, so this is an open question.
- **Mistranslation liability.** Google itself calls the models suitable for "casual translations" ([ML Kit](https://developers.google.com/ml-kit/language/translation)).
  - **Mitigation:** always show the German original next to the translation, mark the extracted fields "check against original", and keep a terms-of-use limitation.
- **GDPR (inference, not legal advice).** Letters from Jobcenter, Ausländerbehörde and health insurers carry identifiers, residence status and sometimes health data. Art. 9(1) GDPR special categories include data "revealing racial or ethnic origin… religious or philosophical beliefs" and health data — [gdpr-info.eu Art. 9](https://gdpr-info.eu/art-9-gdpr/). Inference: some letters (Krankenkasse, asylum-related) can contain such data. If nothing leaves the device, the developer arguably processes no personal data, which removes the need for processor agreements and AI-provider transfers. This is a credible marketing line against apps that upload ("verschlüsselt übertragen", per [Dokko](https://apps.apple.com/de/app/id6761738484)). Do not say "GDPR-certified".
- **EU trader status.** Dokko's developer "has not identified itself as a trader" ([App Store](https://apps.apple.com/de/app/id6761738484)). The builder must publish trader details for EU paid apps; the EU trader-address deadline is 1 Feb 2027 (secondary) per Round 1 note 12.

### Gaps
- No Play policy was found that restricts translation or OCR apps. No specific Play "legal advice" policy was checked.

---

## 6. Money

### Cited Findings
- iOS anchors in the DE niche (2026):
  - Dokko: 2 free analyses, then €3.99 Basic, €6.99 Pro, €69.90 per year Pro, €14.99 Plus — [App Store](https://apps.apple.com/de/app/id6761738484)
  - KlarBlick: €4.99 Premium with a 7-day trial — [App Store](https://apps.apple.com/de/app/id6796895370)
  - For both, the listings don't show whether the price is one-time or recurring.
- DeepL is freemium/subscription (27M installs) — [AppGoblin](https://appgoblin.info/apps/com.deepl.mobiletranslator).
- Round 1: EU anchor €1.99 for utility apps, and Android payers "overwhelmingly choose lifetime" (one developer's claim) — Round 1 notes 04 and 12.

### Inferences
- Model: free tier = unlimited scan + translate + glossary (to beat Google Translate on reach and NGO goodwill). **One-time €4.99-6.99 "Pro"** = key-facts extraction, deadline reminders, letter archive with search, PDF export to share with a counsellor. Regional pricing: PLN 14.99, CZK 99, UAH-equivalent low.
- Do not run ads on the scan path. They break the privacy pitch, and the audience is low-income.
- Realistic expectation: refugees and Bürgergeld recipients have low willingness to pay. Revenue more likely comes from expats, elderly users' adult children, and B2B/NGO licences (Migrationsberatung, Jobcenter-adjacent projects, integration-course providers). That route is unvalidated.
- Order of magnitude: about 1-3k paying users in year 1 at €5 means €5-15k. This is a guess, not data.

### Gaps
- No conversion data for this category. No evidence that NGOs or municipalities pay for apps (Amal was a state pilot).

---

## 7. MVP build plan (solo dev, Kotlin/Compose)

### Inferences
- **v1 (5-6 weeks):**
  - Doc scanner and gallery/PDF import (Photo Picker).
  - OCR and side-by-side translation for German → 15 priority languages: UK, RU, AR, FA, TR, PL, RO, EN, FR, ES, BG, CS, IT, VI, SQ (all in the ML Kit list).
  - Key-facts card: dates/money/IBAN from entity extraction plus the German rule layer for reference numbers, relative Fristen and sender type.
  - One-tap reminder and calendar entry.
  - Offline Amtsdeutsch glossary (start with about 300 terms, translated through the 78-language pipeline).
  - "Free help near you" static list of national hotlines.
  - Local encrypted archive.
  - Play Billing one-time Pro.
- **Reused from FeedBlock:** Play Billing one-time flow, 78-language localisation pipeline (UI and glossary), Robolectric test harness (golden tests on the regex/rule layer with anonymised letters), reminder/alarm scheduling, Compose design system.
- **Weeks:**
  - week 1: scanner, OCR and translate
  - weeks 2-3: rule layer and a test corpus of about 40 letters
  - week 4: glossary and localisation
  - week 5: reminders, archive, billing
  - week 6: store listing in DE/UK/RU/AR and testers
  - Round 1: a new personal developer account needs 12 testers for 14 days.
- **v1.1:** Polish and Dutch rule layers (entity extraction supports PL and NL). Czech after that, with rules only (no entity-extraction support).
- **v2:** optional on-device plain-language rewrite via LiteRT-LM or Gemma on capable phones, plus the Nano Prompt API on flagships when DE/UK support appears.

---

## 8. Weekend validation test

### Inferences
1. Collect 15-20 real anonymised letters (Jobcenter Bescheid, Finanzamt, Rundfunkbeitrag, Ausländerbehörde Anhörung, Krankenkasse, landlord Nebenkostenabrechnung) from the builder's network or public sample PDFs from authorities and Verbraucherzentrale pages.
2. Prototype the pipeline in a debug app (1 day). Measure:
   - Frist detection recall, including relative deadlines;
   - amount and IBAN accuracy;
   - DE→UK and DE→AR translation, judged by one native speaker each on a 1-5 scale.
   - Kill or pivot if Frist recall is under 80% or the translation is judged misleading on more than 2 of 20 letters.
3. Post a short screen recording in 2-3 Ukrainian-in-Germany Telegram/Facebook groups and r/germany (manually, from a personal account). Count sign-ups on a one-page landing page (DE/UK) with a "notify me / €4.99 lifetime pre-order interest" button. Target: at least 100 sign-ups in 72 hours.
4. Email 5 Migrationsberatung or refugee-counselling offices (Caritas, Diakonie, AWO local branches) and ask whether they would recommend an offline tool and which letter types dominate.
5. Build an SEO probe: two landing pages for "Jobcenter Bescheid verstehen" and "Widerspruchsfrist berechnen" (both phrases appear in Google suggest), with a working web deadline calculator. Watch Search Console impressions for 2-4 weeks.

---

## 9. Key numbers

- 4.37M Ukrainians under EU protection (DE 1.30M, PL 859K, CZ 392K; Sept 2026).
- About 30 DE iOS letter-AI apps launched in 2026, maximum 11 ratings. Google Translate offline camera has 1.7B installs.
- ML Kit: 58 offline languages including uk; entity extraction covers DE/PL/NL/FR but not CS; OCR is Latin-only for this use. Competitor price anchors €3.99-6.99 one-time-ish and €69.90/yr.

---

## 10. Re-score (Round 1 longlist row: P4 G3 R4 W2 B3 F5 = 24.5)

### Inferences
| Dim | R2 | Justification | Change |
|---|---|---|---|
| Pain | 4 | Missed Fristen make notices final. The suggest data shows letter-specific "verstehen" queries, but there is no quantified survey. | = |
| Alternatives gap | 3 | Google Translate covers translation offline for free. About 30 cloud apps cover explanation (on iOS). The only gap is private, offline structured extraction and reminders on Android. | = (held only because no Android clone was verified; would drop to 2 if Play has several) |
| Reach | 3 | Large population (4.37M Ukrainians plus other migrants and the elderly). Discovery is hard: no "app" search phrasing, and zero traction for 30 entrants. | down 1 vs 4 |
| WTP | 2 | Low-income core audience. €4-7 anchors exist, but no evidence anyone pays. | = |
| Build speed | 4 | All-ML-Kit pipeline with no server and no Nano. The rule layer and test corpus take most of the effort. | up 1 |
| Fit | 5 | 78-language localisation of the glossary and UI is a unique asset. Play Billing and Robolectric reuse. | = |

Weighted (1.5·P + 1.5·G + R + W + B + F) = 6 + 4.5 + 3 + 2 + 4 + 5 = **24.5**, the same total as Round 1. Lower gap and reach are offset by better build speed.

---

## 11. Open questions

- Do the iOS "Briefe verstehen" clones have Android versions? Check Play directly by device or with a Play-scraping tool.
- DE→UK quality through the English pivot on Amtsdeutsch: weekend test.
- Deemed-delivery rule: VwVfG is verified at 4 days since 2025. AO §122 and SGB X §37 still need checking, as do the equivalent rules in AT, PL and CZ.
- Legal advice under the RDG: does a deadline/explanation tool cross the line? Check the BGH Smartlaw ruling and get a lawyer's view.
- Would NGOs, integration-course providers or municipalities license or distribute it? That is the realistic distribution channel.
- **DMA and alternative stores: not researched tonight.** Round 1 note 04 records the Google developer-verification change (F-Droid open letter: start Sept 2026; keepandroidopen.org: 2027; dates conflict) — [F-Droid](https://f-droid.org/2026/02/24/open-letter-opposing-developer-verification.html), [keepandroidopen.org](https://keepandroidopen.org/). An F-Droid build without Play Billing or ads would suit privacy-minded users, but ML Kit's dependence on Play services conflicts with F-Droid's FOSS rules (inference). Tesseract plus Bergamot/Firefox Translations models would be the FOSS alternative and would need evaluation.
- Totoy's status: did the consumer app shut down? totoy.ai redirects to a B2B consultancy.
