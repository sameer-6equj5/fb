# FC1: Fact-check of Round 2 dossiers (S01–S12, T1, T2, T4, T5)

Checked 18 Nov 2026, 05:45–05:58 IST. Method: for each dossier, the 2–5 claims its verdict leans on were re-opened at the cited URL or a primary source (Play Console help, developer.android.com, firebase/cloud.google.com, rbi.org.in, Google Maven AAR manifests, AppGoblin app pages, the cited news article). A claim is ✅ only if the fetched text says it. Nothing is marked from memory.

Legend: ✅ verified · ⚠️ weaker or different (what is true is stated) · ❌ wrong · ❓ unverifiable tonight (reason given)

## Summary

| Result | Count |
|---|---|
| ✅ verified | 57 |
| ⚠️ weaker / different | 9 |
| ❌ wrong | 0 |
| ❓ unverifiable | 3 |
| **Total claims checked** | **69** |

**No verdict is overturned.** No load-bearing claim was found to be wrong. All ⚠️ items are wording, sourcing or nuance fixes; 3 of them touch how a verdict should be phrased (S08 Brazil ban, S08 Gamban, T1 "documentation") and 1 touches a design rationale (S02 bank apps and Accessibility).

Per dossier:

| Dossier | ✅ | ⚠️ | ❌ | ❓ |
|---|---|---|---|---|
| S01 | 4 | 1 | 0 | 0 |
| S02 | 5 | 1 | 0 | 1 |
| S03 | 2 | 1 | 0 | 0 |
| S04 | 5 | 0 | 0 | 0 |
| S05 | 3 | 0 | 0 | 0 |
| S06 | 4 | 0 | 0 | 0 |
| S07 | 4 | 0 | 0 | 0 |
| S08 | 3 | 3 | 0 | 0 |
| S09 | 3 | 0 | 0 | 1 |
| S10 | 4 | 0 | 0 | 0 |
| S11 | 3 | 0 | 0 | 0 |
| S12 | 3 | 1 | 0 | 0 |
| T1 | 3 | 1 | 0 | 1 |
| T2 | 3 | 1 | 0 | 0 |
| T4 | 4 | 0 | 0 | 0 |
| T5 | 4 | 0 | 0 | 0 |

## Corrections the report writer MUST apply

Ordered by how much they affect a verdict.

1. **S08, Brazil "nationwide ban from 6 Oct 2026" (touches verdict wording).** It is a *Provisional Measure* (MP 1.394, 25 Sep 2026) with immediate legal effect, but still before Congress: "awaiting installation of its mixed commission"; "the initial 60-day deliberation period runs to 23 November". Write "provisional ban (MP 1.394), in force since 6 Oct 2026, pending Congress" and do not present the ban as settled: the 60-day window ends within days of this report, so the status may change. The pain case holds either way (bettors on illegal sites are outside the government self-exclusion tool), but re-check the status before launch.
2. **S08, Gamban India (touches the India risk line).** Confirmed: blocked since the February 2023 crackdown under Section 69A; Gamban went to Delhi HC in July 2026; Exchange4Media reports MeitY reversed the block. This rests on search-result summaries of e4m and SiGMA; the articles themselves return 403. **Not confirmed: the date "2 Nov 2026" and the MediaNama attribution** (no MediaNama article found in two searches). Write "reportedly unblocked after the July 2026 Delhi HC direction (Exchange4Media; date not confirmed)". Keep the risk: a state block of a blocker app did happen and lasted about 3 years.
3. **S08, Play Billing and INTERNET (removes an "unverified").** S08 says it is unverified whether Play Billing adds INTERNET. It does not: the `billing-9.1.0.aar` manifest declares only `com.android.vending.BILLING` (checked directly on Google Maven). So "no INTERNET permission + paid one-time unlock" is feasible, as T5 says.
4. **T1, "23% file, documentation is the barrier" (touches verdict wording).** IPA's sentence is: only 23 percent filed "largely due to a complex case system that requires legal knowledge and documentation". Documentation is one of two stated causes. Write "legal knowledge and documentation", not "documentation" alone. A ledger addresses only half of the stated barrier; the NGO/paralegal channel covers the other half.
5. **S01, DPDP commencement "13 May 2027" (source fix only).** The date is right, but the cited page (dpdpa.com Rule 10) does not state it. Opened tonight: AZB & Partners, https://www.azbpartners.com/bank/update-indias-digital-personal-data-protection-framework-comes-into-effect/ : Rules notified "On November 13, 2025"; "The final phase, effective May 13, 2027", which includes children's data processing. (Search summaries show one firm writing 14 May 2027; the Gazette was not opened.) Cite AZB, not the Rule 10 mirror.
6. **S03, "QUERY_ALL_PACKAGES is not permitted for this category".** The Play page does not name data-usage monitors either way. It says permitted uses "include device search, antivirus apps, file managers, and browsers" and that QAP is invalid "when the required task can be done with a less broad app-visibility method". Write "not a listed permitted use, and not needed (use `<queries>`)". The design conclusion is unchanged.
7. **S12, "Are You Dead?" pricing.** Sixth Tone (13 Jan 2026) says the developers *plan to* introduce a subscription of about 8 yuan; it does not say it was added. The "#1 on Apple's paid chart in China, early January" claim is verified.
8. **T2, the offline-attendance competitor.** The cited package `com.devravik.attendassist` shows on AppGoblin as "Staff Attendance Tracker", **32K installs, 4.54★** (dossier: "Daily Attendance App - Offline", 10K+, 4.7★). "Works Offline / No internet required" is in the description; "no login" was not found there. Use 32K and the current name. This strengthens the point that "offline alone is not a gap".
9. **S02, Brazil partner names.** India partners (Navi, Paytm, Google Pay) are verified in TechCrunch. Google's own 3 Dec 2025 post names no India or Brazil partners (it names Cash App and JPMorganChase for the US). "Itaú and Google Wallet" for Brazil rests on Olhar Digital, not opened tonight. Either cite Olhar Digital explicitly or drop the Brazil partner names.
10. **S02, "bank apps refuse to run with Accessibility on" (touches the design rationale, not the verdict).** The one source opened (First Abu Dhabi Bank, UAE) says the bank may block access when it detects a security risk and warns about Accessibility access; it does not say an enabled Accessibility service alone causes the block. The other citations are malware write-ups (Drinik), not bank policy; they were not opened. Write "some banks' security checks may flag devices with risky Accessibility apps (one UAE bank documents device-level blocking)". "No Accessibility" is still the right design: Play's policy and Android 16's in-call restrictions already justify it.
11. **Minor, no verdict impact.** (a) T2: PagarBook is 12.1M installs / 4.21★ on AppGoblin (dossier: 10M+ / 4.4★ from Play; both fine, pick one source). (b) S01/S02: Google's flag is written `IsMonitoringTool` on the policy page. (c) T4: Remote Config also had a "upgrade to Blaze before 15 Nov 2026 → standard billing from 1 Feb 2027" option; that date has passed.

## Claim table

### S01 FeedBlock-engine family (ExamLock + Kid Budget)

| Claim | Cited URL | Result |
|---|---|---|
| Accessibility API may not "prevent the ability for users to disable or uninstall any app or service unless authorized by a parent or guardian…" (the reason Kid Budget must be a separate parental-control listing) | https://support.google.com/googleplay/android-developer/answer/9888170 | ✅ Full bullet confirmed, including the tail "through a parental control app or by authorized administrators through enterprise management software". |
| Stalkerware rule: monitoring apps must be "exclusively designed and marketed" for parents; need the monitoring flag, a persistent notification and a unique icon | https://support.google.com/googleplay/android-developer/answer/9888380 | ✅ All three requirements found, and the summary sentence "Google Play prohibits apps from monitoring another individual by collecting and transmitting personal and sensitive user data…" is on the page, so the Tier A reading ("nothing transmitted") has a textual basis. It is still the dossier's inference, not a Google statement. Flag is spelled `IsMonitoringTool`. |
| VpnService allowed for "Parental control and enterprise management apps" needing a remote server | 9888170 (same) | ✅ |
| DPDP Rule 10 text (verifiable parental consent) and commencement 13 May 2027 | https://www.dpdpa.com/dpdparules/rule10.html | ⚠️ Rule text ✅. The cited page gives **no** commencement date. The date itself is right: AZB & Partners (opened) says "The final phase, effective May 13, 2027" and lists children's data processing in that phase. See correction 5. |
| Family Link 223.7M installs / 5.5M MAU; Stay Focused 6.3M / 187K MAU / $10K+/mo est., IAP 70% | https://appgoblin.info/apps/com.google.android.apps.kids.familylink , https://appgoblin.info/apps/com.stayfocused | ✅ Exact match (AppGoblin estimates). |

### S02 Scam Shield for parents

| Claim | Cited URL | Result |
|---|---|---|
| Google in-call protection: 30-second pause when a participating financial app is opened while screen sharing on a call with a non-contact; Android 11+; UK, BR, IN, US pilots | https://blog.google/security/android-expands-pilot-in-call-scam-protection-financial-apps/ | ✅ (3 Dec 2025). "includes a 30-second pause period"; "number that is not saved in your contacts"; "Android 11+". |
| India pilot covers only Navi, Paytm, Google Pay; Pixel <1% India share; Pixel scam detection Pixel 9+ only, off by default | https://techcrunch.com/2025/11/20/google-steps-up-ai-scam-protection-in-india-but-gaps-remain | ✅ All found. The <1% is a 2024 figure. |
| Brazil pilot partners are Itaú and Google Wallet | Olhar Digital (not opened) | ❓ Google's post names no Brazil partner. See correction 9. |
| Stalkerware: monitoring apps "cannot be used to track anyone else (a spouse, for example)" (reason to stay Tier A) | https://support.google.com/googleplay/android-developer/answer/9888380 | ✅ |
| Siren: 166K installs, +5.6K/week, free, no ads/IAP, family of 3 with Guardian Alerts, screen-share warnings | https://appgoblin.info/apps/com.joinsiren.app | ✅ Exact match. (The dossier row says "Not on AppGoblin" for the rating; the app is on AppGoblin, ratings are just not available.) |
| Some banking apps refuse to run while a third-party Accessibility service is on (the reason for "no Accessibility") | https://www.bankfab.com/en-ae/personal/help-and-support/fraud-and-security/android-unsafe-apps | ⚠️ Weaker. The page (First Abu Dhabi Bank, UAE) says "FAB may block mobile banking access on the affected device" when "a security risk was detected", and warns about apps holding Accessibility access. It does **not** say that an enabled Accessibility service alone triggers the block, and it is one UAE bank, not an Indian or Brazilian one. See correction 10. |
| Play's SMS/Call-log exception list includes "Caller ID, spam detection, and/or spam blocking" (READ_CALL_LOG, PROCESS_OUTGOING_CALLS) | https://support.google.com/googleplay/android-developer/answer/10208820 | ✅ Row found with those permissions. |

### S03 Data Detective

| Claim | Cited URL | Result |
|---|---|---|
| My Data Manager: 17.4M installs, 4.48★ (307K), free, no ads, no IAP, updated 4 Oct 2026 (this changed the verdict) | https://appgoblin.info/apps/com.mobidia.android.mdm | ✅ Exact match. |
| QUERY_ALL_PACKAGES "is not permitted for this category" | https://support.google.com/googleplay/android-developer/answer/10158779 | ⚠️ Not stated. See correction 6. |
| NCC lists 7 causes of fast data depletion, including in-app ads | https://www.legit.ng/business-economy/technology/1597822-ncc-explains-nigerians-reasons-quick-depletion-data | ✅ 7 causes; in-app advertising and background apps both listed (18 Jun 2024). |

### S04 NagAlarm

| Claim | Cited URL | Result |
|---|---|---|
| USE_EXACT_ALARM permitted for "an alarm or timer app" and "a calendar app that shows event notifications"; others "will be disallowed from publishing" | https://support.google.com/googleplay/android-developer/answer/13986130 | ✅ |
| Full-screen intent auto-granted only for "setting an alarm or receiving phone or video calls"; declaration from 31 May 2024; 22 Jan 2025 step | https://support.google.com/googleplay/android-developer/answer/13392821 | ✅ All three found. |
| "Don't use this permission for disruptive ads or disruptive notifications" | 13986130 | ✅ Found there (not on 13392821). |
| Health apps declaration required for all apps after 31 Aug 2024; "Medication and Treatment Management" may include medication reminders | https://support.google.com/googleplay/android-developer/answer/14738291 | ✅ |
| Closest rival Calendar Alarm Clock Reminder: ~312K installs, 4.21★ (6.3K), ads + IAP | https://appgoblin.info/apps/com.app_by_LZ.calendar_alarm_clock | ✅ Exact match. |

Also confirmed on developer.android.com (Doze page): "Google Play policies prohibit apps from requesting direct exemption… unless the core function of the app is adversely affected."

### S05 Document glovebox

| Claim | Cited URL | Result |
|---|---|---|
| Only DigiLocker / mParivahan e-copies have legal parity: GSR 1081(E) of 2 Nov 2018 amending CMVR r.139; MoRTH SOP of 17 Dec 2018; "legally recognised at par with the original documents"; no third-party app, photocopy or screenshot named; r.139 allows posting "by registered post within 15 days" | https://taxguru.in/?p=694889 | ✅ All quotes found in the reproduced SOP and rule text. Secondary reproduction; the Gazette was not opened. |
| DigiLocker 195.3M installs / 15.5M MAU / 3.88★; CarInfo 89.2M / 6.9M MAU / 100% ads / $200K+/mo est. | https://appgoblin.info/apps/com.digilocker.android , https://appgoblin.info/apps/com.cuvora.carinfo | ✅ Exact match. |
| Data safety: "'Collect' means transmitting data from your app off a user's device"; on-device processing need not be disclosed; SDK collection must be declared | https://support.google.com/googleplay/android-developer/answer/10787469 | ✅ |

### S06 Nominee File / Claim Kit

| Claim | Cited URL | Result |
|---|---|---|
| RBI Directions 2025 (26 Sep 2025): implement by 31 Mar 2026; settle within 15 calendar days; simplified route up to ₹15 lakh (₹5 lakh co-op banks); delay compensation Bank Rate + 4%; lockers ₹5,000/day | Dossier cited IndiaLaw / Taxscan; **checked at primary** https://www.rbi.org.in/Scripts/NotificationUser.aspx?Id=12901&Mode=0 | ✅ Every figure found in the RBI text. The report can now cite RBI directly. |
| SEBI: simplified documentation up to ₹10 lakh physical / ₹30 lakh demat; 21 calendar days; mandatory probate removed; in force 30 days after issue | https://www.outlookbusiness.com/news/sebi-simplifies-transmission-of-securities-introduces-fast-track-route-for-low-value-claims | ✅ (24 Jul 2026). Secondary; SEBI circular not opened. |
| ₹1.84 lakh crore unclaimed financial assets; 3-month "Apki Poonji, Apka Adhikar" campaign | https://www.businesstoday.in/personal-finance/banking/story/finance-minister-launches-rs-1-84-lakh-crore-unclaimed-assets-campaign-496827-2025-10-04 | ✅ (4 Oct 2025). |
| Play: unaffiliated apps giving government information must be transparent about sources, show them in the listing, and say they don't represent a government; Financial features declaration required for every app, with a "My app doesn't provide any financial features" option | https://support.google.com/googleplay/android-developer/answer/9514050 , https://support.google.com/googleplay/android-developer/answer/13849271 | ✅ Both pages say this. "Financial advice", "Insurance" and "Other" sit under "Support services". |

Not checked: ~86.5 lakh registered deaths (CRS 2022); the nine competitor install counts.

### S07 Payment-notification engine

| Claim | Cited URL | Result |
|---|---|---|
| Demand proven: AlertPay 13.8M installs / 1.7M MAU (+137K/week); AlertBox 5.1M / 830K MAU, +1.5M in 4 weeks | https://appgoblin.info/apps/com.khatabook.alertpay , https://appgoblin.info/apps/com.alertbox.app | ✅ Exact match (AppGoblin estimates, as the dossier labels them). |
| Android 15 redacts OTP notifications for untrusted NotificationListenerService apps | https://developer.android.com/about/versions/15/behavior-changes-all | ✅ Quote matches word for word. Only OTP-detected notifications are covered, as the dossier says. |
| SMS route for the money-log SKU: exception row "SMS-based money management… apps that track and manage budget" (READ_SMS etc.); only a "temporary exception" when "there's currently no alternative method"; invalid uses include "SMS or phone notification enhancement and alerts" and "Text to voice"; budgeting apps "may not exfiltrate or share non-financial or personal SMS history" | https://support.google.com/googleplay/android-developer/answer/10208820 | ✅ Every quoted phrase found. This supports leading with notification access, not SMS. |
| Financial features declaration is required of every app, including those with no financial features | https://support.google.com/googleplay/android-developer/answer/13849271 | ✅ "Even developers with apps that do not offer any financial features must complete this form." The page does not settle "none" vs "Other" for a read-only verifier, as the dossier says. |

Not checked: Brazil/Peru listings and PIX VOZ pricing (Play pages; not attempted in the time).

### S08 Betting-urge blocker

| Claim | Cited URL | Result |
|---|---|---|
| Brazil: 25.2M online bettors in 2025; almost 700K self-exclusions by June 2026, 69% indefinite, 41% citing loss of control / mental health | https://exame.com/tecnologia/examelab/autoexclusao-de-bets-como-bloquear-apps-de-apostas-no-celular-e-na-conta-bancaria/ | ✅ (16 Jul 2026). Source says "quase 700 mil". |
| R$62.5bn net household losses to bets in 2025 | https://agenciabrasil.ebc.com.br/economia/noticia/2026-08/familias-brasileiras-perderam-r-625-bilhoes-para-bets-em-2025 | ✅ (6 Aug 2026, Comsefaz on Banco Central data). The article's monthly figures don't reconcile, as the dossier already notes. |
| "Nationwide ban from 6 Oct 2026" | https://www.vanguardngr.com/2026/11/brazil-built-a-regulated-betting-market-then-moved-to-shut-it-down-could-african-regulators-change-course-too/ | ⚠️ True but provisional. See correction 1. |
| Gamban blocked in India ~3 years under Section 69A; MeitY reasons (Android privacy, "super app"); reversed 2 Nov 2026 | Exchange4Media / MediaNama (headline only) | ⚠️ Block (Feb 2023), HC case (Jul 2026), reasons and reversal are confirmed by search results from e4m and SiGMA. **Date and MediaNama source not confirmed** (e4m and sigma.world return 403). See correction 2. |
| Incumbents: Gamban ~974K installs, 4.12★; BetBlocker ~359K, 3.42★, free, no ads | https://appgoblin.info/apps/com.gamban.beanstalkhps.gambanapp , https://appgoblin.info/apps/mobile.betblocker | ✅ Exact match. |
| "Whether Play Billing adds INTERNET is unverified" | (none) | ⚠️ Now resolved: it does not. See correction 3. |

### S09 Gig take-home & trip meter

| Claim | Cited URL | Result |
|---|---|---|
| GigU: 2.8M installs, 51K ratings, 4.84★, released Aug 2024 | https://appgoblin.info/apps/co.gigu.app | ✅ (released 2024-08-18). |
| Rapido Captain ~50M installs | https://appgoblin.info/apps/com.rapido.rider | ✅ 50.3M. |
| A user-started location foreground service is workable: on Android 14+ it can't be created from the background, but widget and notification interaction are exemptions | https://developer.android.com/develop/background-work/services/fgs/restrictions-bg-start | ✅ Page says exactly this. |
| "India has no dedicated captain/rider tracker on Play" | Play searches | ❓ An absence claim from Play searches that can't be re-run here. Present it as "none found in 4 searches", not as fact. |

### S10 Split without caps

| Claim | Cited URL | Result |
|---|---|---|
| Tricount: 18.3M installs, 4.76★, 943K MAU; listing says "100% free with no ads or limits" and "No ads, no limits, no subscriptions" | https://appgoblin.info/apps/com.tribab.tricount.android | ✅ Exact match. |
| Splitkaro: 397K installs; listing says "Free forever, no expense limits" | https://appgoblin.info/apps/com.bsquare.splitkaro | ✅ |
| Firestore Mumbai (asia-south1): $0.035 reads / $0.104 writes / $0.012 deletes per 100K | https://cloud.google.com/firestore/pricing | ✅ Read from the page's embedded price table. |
| Firestore free quota: 50K reads, 20K writes, 20K deletes per day, 1 GiB | https://firebase.google.com/docs/firestore/quotas | ✅ |

Not checked: the Splitwise free daily cap (rests on review quotes).

### S11 Fasting & vrat tracker

| Claim | Cited URL | Result |
|---|---|---|
| Easy Fast already offers the original pitch: 1.1M installs, 4.8★ (30K), "No ads or account", "Core features (Free forever)", Edit History (this drove the pivot) | https://appgoblin.info/apps/com.easyfastapp.app | ✅ Exact match. |
| Drik Panchang ~4.7M installs | https://appgoblin.info/apps/com.drikp.core | ✅ 4.7M, 4.63★ (215K). |
| Health apps declaration applies (category "Nutrition and Weight Management"); new personal accounts need 12 testers for 14 days | https://support.google.com/googleplay/android-developer/answer/14738291 , https://support.google.com/googleplay/android-developer/answer/14151465 | ✅ Declaration is required of all apps. The category exists ("tracking dietary intake, planning meals, managing diets…"); fasting is not named, so the category choice is the dossier's judgement. Testing rule: "a minimum of 12 testers… opted in continuously for at least 14 days", personal accounts created after 13 Nov 2023. |

Not checked: Zero's 410/500 low iOS reviews (review-RSS count).

### S12 Parent Care Loop

| Claim | Cited URL | Result |
|---|---|---|
| A device can't send FCM to another device without server credentials: HTTP v1 needs an OAuth 2.0 token from a service account, meant for "your app server or trusted environment" | https://firebase.google.com/docs/cloud-messaging/auth-server | ✅ Quotes found. The page doesn't say "clients can't" in so many words; the conclusion is a sound reading. |
| "Safety app" is an acceptable use of the battery-optimisation exemption | https://developer.android.com/training/monitoring-device-state/doze-standby | ✅ Table row: "Safety app. Apps that keep their users and their families safe… Acceptable". |
| "Are You Dead?" hit #1 on Apple's paid chart in China (Jan 2026), then added a ~8 yuan subscription | https://www.sixthtone.com/news/1018076 | ⚠️ #1 paid ✅. The subscription was *planned*, not added. See correction 7. |
| Snug: ~32K Android installs, 3.99★ | https://appgoblin.info/apps/snugsafety.com.snugsafety | ✅ (392 ratings; no ads, no IAP). |

### T1 Migrant ledger + Gulf docs

| Claim | Cited URL | Result |
|---|---|---|
| Nepal: 8% of migrant households defrauded; only 23% of those file; "documentation" is the barrier | https://poverty-action.org/increasing-legal-access-migrant-victims-fraud-evidence-nepal | ⚠️ Numbers ✅. Stated cause is "a complex case system that requires legal knowledge and documentation". See correction 4. |
| Bangladesh: BMET online Complaint Management Module launched (Jul 2026) with document upload; 500 complaints settled manually and Tk 100M recovered in 2025 | https://en.prothomalo.com/amp/story/bangladesh/tf29nqrz54 | ✅ (30 Jul 2026). Built with RMMRU and Systech Digital. |
| Nepal DoFE: 608 online cases in one month after the July 2026 portal launch | ekantipur (21 Aug 2026) | ❓ 403 again tonight. The dossier already marks it "snippet". Keep that label in the report. |
| Muddah: Iqama & Doc Expiry already ships the offline Hijri vault (iOS Jul 2026, one-time Pro, EN/AR/JA/HI/UR, 0 ratings). This triggered the vault downgrade | Checked at https://itunes.apple.com/search?term=Muddah+iqama&country=sa&entity=software | ✅ Released 2026-07-14; free with "A one-time Pro purchase (no subscription…)"; "in both Hijri and Gregorian, completely offline"; "Multi-stage on-device reminders"; languages Arabic, English, Hindi, Japanese, Urdu; 0 ratings. Android availability not checked. |
| Play: no false government affiliation, no impersonating government entities | https://support.google.com/googleplay/android-developer/answer/9888077 | ✅ "Apps that falsely claim affiliation with a government entity"; "Don't impersonate other apps, brands, or government entities." |

### T2 SME staff ledger

| Claim | Cited URL | Result |
|---|---|---|
| Category is large: PagarBook 10M+; SalaryBox 5M+, est. $10K+/mo | https://appgoblin.info/apps/com.gyantech.pagarbook , https://appgoblin.info/apps/in.product.salary | ✅ PagarBook 12.1M (4.21★, 216K MAU est.); SalaryBox 5M, "$10K+ monthly revenue est." |
| "Offline, no login" already exists: "Daily Attendance App - Offline", 10K+, 4.7★ | https://appgoblin.info/apps/com.devravik.attendassist | ⚠️ Now "Staff Attendance Tracker", 32K installs, 4.54★. See correction 8. |
| Tier B sync fits Spark (free quota basis) | https://firebase.google.com/docs/firestore/quotas | ✅ for the quota (50K reads / 20K writes a day). The "~800 shops" result is the dossier's own model and was not audited. |
| Play Billing is required for the unlock and sync tier ("business productivity software, and financial management software"); apps "may not lead users to a payment method other than Google Play's billing system"; Earned Wage Access apps must be in Finance and can't access photos or contacts | https://support.google.com/googleplay/android-developer/answer/9858738 , https://support.google.com/googleplay/android-developer/answer/9876821 | ✅ All phrases found. Whether merely *recording* advances counts as a financial feature is not stated, as the dossier says. |

Not checked: SalaryBox ₹1,350–2,700/mo and PagarBook quote prices.

### T4 Loan-app shield

| Claim | Cited URL | Result |
|---|---|---|
| Accessory loan apps ("loan calculators, loan guides, etc.") are barred from READ_CONTACTS, QUERY_ALL_PACKAGES, READ_MEDIA_IMAGES and five other permissions | https://support.google.com/googleplay/android-developer/answer/9876821 | ✅ All 8 permissions listed; scope covers accessory apps. |
| Contacts policy mandatory from 27 Jan 2027 for apps targeting API 37+ | Primary found: https://support.google.com/googleplay/android-developer/answer/16935362 | ✅ "January 27, 2027: Policy compliance is mandatory for all apps that target Android 17 or later (API level 37+)." Announced 15 Apr 2026. |
| Remote Config usage pricing from 1 Sep 2026: 100K fetches/day free; then $0.06 per 10K to 10M/day, $0.01 beyond; Spark throttled from day 31; existing Spark projects billed from 1 Dec 2026 | https://firebase.google.com/docs/remote-config/pricing | ✅ Every figure found. |
| FCCPC lists: 526 approved, 35 conditional, 112 watchlist, 54 delisted, 33 CBN waivers | https://fccpc.gov.ng/registration-of-digital-money-lenders/approvals-of-dmls/ | ✅ Serial numbers run to exactly these counts. |

### T5 No-internet trust positioning

| Claim | Cited URL | Result |
|---|---|---|
| AdMob 25.5.0 injects INTERNET, ACCESS_NETWORK_STATE and AD_ID, so a "no internet" app cannot carry AdMob | Google Maven: `play-services-ads-api-25.5.0.aar` | ✅ Manifest downloaded and read: INTERNET, ACCESS_NETWORK_STATE, AD_ID, plus three ACCESS_ADSERVICES_* permissions. |
| Play Billing 9.1.0 adds only `com.android.vending.BILLING` | Google Maven: `billing-9.1.0.aar` | ✅ Manifest read: BILLING is the only permission. |
| AdMob shares 4 data types; Data safety is not verified by Google | https://developers.google.com/admob/android/privacy/play-data-disclosure , https://support.google.com/googleplay/android-developer/answer/10787469 | ✅ IP address, user product interactions, diagnostics, device/account identifiers. "Google's review process is not designed to verify the accuracy and completeness of your data safety declarations." |
| Simple Gallery Pro: 2.2M installs, 160K ratings, paid, frozen since Oct 2023; shutdowns: 313 in 52 countries in 2025, India 65 | https://appgoblin.info/apps/com.simplemobiletools.gallery.pro , https://www.accessnow.org/press-release/one-region-half-the-worlds-shutdowns-internet-shutdowns-in-the-asia-pacific-in-2025/ | ✅ Both exact. |

## Limits of this check

- **Install, MAU and revenue figures are AppGoblin estimates.** "Verified" means the AppGoblin page shows that number today, not that Google confirms it. Play pages themselves were not opened.
- **Derived capacity and cost figures were not audited** (e.g. S12 "860–1,700 families on Spark", T2 "~800 shops", S10 "$0.2/month per 10K MAU", T4 "$72/month per 500K DAU"). Their inputs (Firestore quota, Mumbai prices, Remote Config prices) are verified; the usage models are the dossiers' own.
- **Review-count claims were not re-counted** (e.g. Qustodio 131/150, PagarBook 93/150, Zero 410/500, Uber Driver BR 91%).
- **Search-autocomplete and "none found" claims can't be re-run** and should be worded as "none found in our searches".
- WebFetch answers through a summarising model. Quotes were requested verbatim, but a quote longer than about 125 characters may have been cut; the substance was checked in each case.
- Blocked tonight: exchange4media.com, sigma.world, ekantipur.com (all 403). The Gamban timeline therefore rests on search-result summaries, not opened articles.
- Dossier files were unchanged between my read (05:46) and the end of the check (latest mtime 05:44:50).
