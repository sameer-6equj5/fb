# Latin America (Brazil, Mexico, Colombia, Argentina, Peru, Chile): unmet needs solvable on-device / Firebase-only (Round 1)

Researcher note: roughly 40 tool calls total (above the usual 15 because several were quick Play-listing fetches). The shared WebSearch budget ran out partway, and Reddit is blocked for our crawler (both search and fetch). No Reddit, Reclame Aqui, X or YouTube-comment evidence was reached. Evidence is therefore mostly Portuguese/Spanish press, Play search listings (opened live, Nov 2026) and primary-ish surveys. Play search pages show ratings only for some apps and never show install counts or review counts; I did not obtain per-app install numbers. All of this is flagged below.

## 1. Pain points found

**P1. Gig drivers and riders cannot see what they really earn, and the pay model keeps changing (BR, MX).**
- Who: Uber/99/iFood/Rappi/DiDi drivers and couriers. Brazil: 1.7 million app workers (IBGE, as cited by Diario de Pernambuco, an indirect cite). Mexico: no national count found.
- Evidence BR: Uber and 99 are swapping per-ride commission for prepaid subscriptions ("Passe para Motoristas", "Taxa Zero"). 99 plans R$6.99 to R$40.99; union quote "O motorista paga para trabalhar" (union president Rodrigo Lopes) [Diario de Pernambuco, Aug 2026](https://www.diariodepernambuco.com.br/economia/2026/08/11721270-aplicativos-trocam-percentual-por-assinatura-e-motoristas-passam-a-pagar-antes-para-rodar.html). One driver reported weekly pay rising from about R$20/h to R$28/h, so the net effect is unclear to drivers themselves.
- Very fresh (13 Nov 2026): a court suspended Uber's subscription programme after a Public Labour Prosecutor (MPT, Bahia) suit. Programme ran in 42 cities; MPT says monthly cost could exceed R$1,000 per driver; MPT seeks R$321M in collective damages [AmdJus, 13 Nov 2026](https://amdjus.com.br/justica-suspende-programa-de-assinatura-da-uber-para-motoristas-no-brasil/). This is a trade-press/aggregator source; the primary court record was not opened.
- Evidence MX: courier start-up kit about 4,767 MXN (47% of average pay by the article's own maths; the article's components actually sum to 4,797, so the total may be off); petrol about 200 MXN/day (about 1,000/week); data about 70 MXN/week; accountant 150 MXN/month. Average monthly pay 10,037 MXN (Indeed figure cited) [Expansion, Jan 2026](https://expansion.mx/tecnologia/2026/01/23/ser-repartidor-rappi-uber-eats-didi-tiene-precios-ocultos). A news summary notes that each platform withholds tax separately "and none knows your total" (Praxium blog / summary, indirect).
- Intensity: high and recurring (daily decision "is this ride worth it", weekly "what did I net", annual tax). The pain is structurally permanent because platforms keep changing the pay formula.

**P2. Small merchants get scammed with fake Pix/Yape/Plin receipts (BR, PE; likely MX/CO).**
- Who: bodegueros, shopkeepers, pharmacies, sellers via WhatsApp.
- Evidence BR: scammers show a forged receipt or a scheduled (cancellable) Pix; advice from Transfeera/Stone/Serasa is "check your own bank statement, not the receipt" [Transfeera](https://transfeera.com/blog/pix-falso/), [Tecnoblog forum thread](https://tecnoblog.net/comunidade/t/cuidado-com-o-pix-falso-golpistas-agendam-transferencia-e-cancelam-depois/65927). A merchant there writes that if Inter/Nubank do not push the notice "provavelmente é golpe" (quote is from a search-result snippet, forum page not opened).
- Evidence PE: "falso Yape" replica apps scan a QR and show a voucher with no money moved; a liquor-store owner lost S/420 and an optical shop S/190; police say gangs can hit ten or more shops a day [Peru Retail, Mar 2023](https://www.peru-retail.com/cuidado-con-el-falso-yape-como-funciona-esta-nueva-modalidad-de-estafa-a-comerciantes/), [El Comercio, May 2023](https://www.elcomercio.pe/lima/yape-falso-como-reconocer-esta-modalidad-de-estafa-nueva-modalidad-falso-yape-raqueteo-estafa-con-yape-robo-de-celulares-noticia/). A June 2026 report (via a search summary of Panamericana, not opened) says AI is now used to alter receipts [Panamericana](https://panamericana.pe/locales/470196-alerta-nueva-modalidad-estafa-ia-alterar-comprobantes-pago).
- Scale: ADDP estimate 28 million Pix-related scam cases in Brazil in 2025 (advocacy-group estimate, other sources give 24M victims, so methodology differs) [Portal Contabeis, Dec 2025](https://www.contabeis.com.br/noticias/74404/golpes-via-pix-28-milhoes-de-casos-em-2025-e-como-combate-los/).
- Telling gap: a Play search for "conferir pix recebido comprovante falso" returned mostly receipt generators and Pix QR generators, not verifiers [Play search](https://play.google.com/store/search?q=conferir%20pix%20recebido%20comprovante%20falso&c=apps&hl=pt_BR). That is, the store shows supply of forging-adjacent tools and no obvious verifier. I did not search every phrasing, so "no verifier exists" is not proven.

**P3. Phone theft, then bank/Pix/WhatsApp takeover (BR, PE, MX, CO).**
- BR: 792,284 phone thefts+robberies in 2025 (-7.7% vs 2024; robbery -18.6%, theft +0.9%; peak 1.05M in 2019) [O Povo citing Anuario FBSP 2026](https://www.opovo.com.br/noticias/seguranca-publica/2026/07/24/furtos-e-roubos-de-celulares-cairam-77-no-brasil-em-2025.html). Other outlets quote 830k or 918k totals; sources disagree, so use "about 0.8M".
- Survey (Mobile Time/Opinion Box, n=2,039, May 2025): 34% of Brazilians had a phone stolen or robbed at least once; only 15% have theft insurance; only 21% registered in Celular Seguro [Olhar Digital](https://olhardigital.com.br/2025/07/03/pro/mais-de-30-dos-brasileiros-ja-tiveram-o-celular-roubado-ou-furtado-segundo-levantamento/).
- PE: thieves guess the PIN/pattern, enter banking and wallet apps, and message the victim's contacts asking for money via Yape; default SIM PINs (Movistar/Entel 1234, Claro 1111, Bitel 0000) are an extra gap [El Comercio, 2023](https://www.elcomercio.pe/lima/yape-falso-como-reconocer-esta-modalidad-de-estafa-nueva-modalidad-falso-yape-raqueteo-estafa-con-yape-robo-de-celulares-noticia/).
- MX: about 2.2M phones stolen in 2025 per The CIU (via El Universal search summary; I did not open the article) .
- Play gap check: "anti roubo celular alarme" returns 20+ near-identical motion/pocket-grab alarm apps rated 2.9 to 4.5 [Play search](https://play.google.com/store/search?q=anti%20roubo%20celular%20alarme%20bloqueio&c=apps&hl=pt_BR). So alarms are saturated; a pre/post-theft preparation kit was not seen in the list.

**P4. Scams target older people through WhatsApp + Pix ("novo número", fake bank call) (BR).**
- 53% of Pix-scam victims are over 50 (ADDP via Contabeis, above). Febraban survey: 39% of Brazilians were victims or targeted in 2025, highest since 2021; Febraban put 2024 fraud losses at R$10.1bn vs R$8.6bn in 2023 [Jornal de Brasilia](https://jornaldebrasilia.com.br/noticias/economia/prejuizo-com-golpe-financeiro-subiu-a-mais-de-r-10-bi-ano-passado-diz-febraban/) (snippet-level, not opened).
- 1.6 million WhatsApp frauds and 1.5M phishing cases in 2025 (ADDP via Contabeis).

**P5. Inflation and price comparison (AR).**
- Argentina has many supermarket-price apps already: Mirá! (built by three ITBA graduates; Cronista, 12 Jun 2024, opened and confirmed) [Cronista](https://www.cronista.com/infotechnology/actualidad/argentinos-crearon-una-app-que-compara-precios-y-te-dice-cual-es-la-oferta-imbatible-del-dia-en-cualquier-supermercado). Comprando (claimed 65,000 products), Pricely, PrecioYa, Tu-Alacena and the government Precios Cuidados app come from a web-search summary only; the 65,000 figure is NOT in the Cronista article and its source URL is unconfirmed. Precios Cuidados app was reported as most-downloaded in a ranking [La Voz de San Justo](https://www.lavozdesanjusto.com.ar/la-app-de-precios-cuidados-primera--en-el-ranking-de-las-mas-bajadas-80423) (snippet only). These need server-side price databases, so they are not on-device territory for us.
- Under-served niche: "cash vs instalments (cuotas) under inflation". Infleta exists only as a web tool [Unidiversidad](https://www.unidiversidad.com.ar/infleta-la-app-para-cuidar-los-pesos-y-calcular-mejor-la-forma-de-pago26) (2023-era; date not verified). No Android equivalent surfaced, but I did not run a Play search for it. Evidence of pain intensity is thin (press roundups, no user quotes).

**P6. Fiado (store credit) on paper (BR).**
- Survey cited in a 2022 school-fair poster (Febrace): about 57% of micro-entrepreneurs record fiado by hand in a notebook [Febrace 2022](https://virtual.febrace.org.br/2022/SOC/283/poster) (weak source, small prototype study).
- Competition is extreme: a Play search for "fiado caderneta clientes" shows 23+ dedicated apps (Fiado: Caderneta Digital, Meu Fiado, Caderno do MEI, Fiado Zap, Prazzo, Quem Deve, Crediado...) plus Kyte, PagVendas, Jarbas [Play search](https://play.google.com/store/search?q=fiado%20caderneta%20clientes&c=apps&hl=pt_BR). Conclusion: pain is real, but the niche is saturated and a poor first pick.

**P7. WhatsApp and notification overload (BR).**
- WhatsApp is on 99% of Brazilian smartphones and on the home screen of 53% (Mobile Time/Opinion Box, n=2,019, Mar 2025) [Mobile Time](https://www.mobiletime.com.br/noticias/30/04/2025/instagram-tiktok/).
- Willingness to pay evidence: BuzzKill (rule-based notification filtering/grouping) was reviewed by Hardware.com.br at R$12.99 one-time, no subscription [Hardware.com.br, 31 May 2025](https://www.hardware.com.br/artigos/buzzkill-gerenciador-notificacoes-android/amp/). Forum users say they mute all groups and archive the rest (Tecnoblog forum, anecdotal). The Play search "gerenciador notificações whatsapp grupos" returns notification-history apps (Notisave 4.7, etc.) and bulk-sender tools, no Portuguese-first WhatsApp-group triage app [Play search](https://play.google.com/store/search?q=gerenciador%20notifica%C3%A7%C3%B5es%20whatsapp%20grupos&c=apps&hl=pt_BR).
- The first search I tried (Reddit-flavoured) returned no Reddit threads. No direct "I hate WhatsApp groups" user-quote dataset found.

**P8. Pre-installed bloat and betting apps (BR).**
- Tecnoblog documents a betting app (Sportingbet) found pre-installed on Motorola phones, with a reported download count above 5 million (search-snippet figure, article not opened); Motorola says it removed it from allow-lists [Tecnoblog](https://tecnoblog.net/noticias/criminoso-brasileira-compra-celular-com-bet-instalado-de-fabrica/). Preloaded apps often cannot be uninstalled and return after updates [Olhar Digital](https://olhardigital.com.br/2025/07/26/dicas-e-tutoriais/atualizou-o-android-veja-5-dicas-essenciais-para-conferir-no-seu-celular-depois/). Only a lead; intensity not quantified.

**P9. ENEM prep (BR).**
- ENEM 2025: 4,811,338 confirmed registrations (+11.22% vs 2024, +38% vs 2022) [Diario de Pernambuco / MEC via search summary](https://www.diariodepernambuco.com.br/dp-/dp-educacao/2025/07/7795086-enem-2025-tem-mais-de-48-milhoes-de-candidatos-inscritos.html).
- Saturated: Play search "ENEM simulado offline" lists 23+ simulado apps, two paid [Play search](https://play.google.com/store/search?q=ENEM%20simulado%20offline&c=apps&hl=pt_BR). I found no user complaints; ENEM is not an obvious gap.

## 2. Candidate app ideas

Scores 1-5 (pain / reach / willingness to pay / build speed / fit with builder). "Fit" is high where FeedBlock's UsageStats + overlay + Accessibility + localisation skills apply. Scores are initial judgments, not measured.

**I1. "Recebido" Pix/Yape/Plin payment confirmation ledger (working title). Tier A.**
- Solution: a NotificationListenerService reads the bank/wallet push ("Pix recebido R$ 25,00 de FULANO", "Yapeaste..."/"te yapearon") and shows a large, hard-to-fake green "RECEBIDO R$ X de NOME, hh:mm" screen the cashier can see, plus a local daily ledger and CSV export. Sellers on WhatsApp can use it to match an incoming payment to a chat. Everything stays on-device; no account.
- Why existing apps fail: Play search surfaces receipt generators, not verifiers (see P2). Banks only push; they do not log merchants' totals by day or per cashier. Competitor present in PE: "Cobro Listo: Pagos Yape y Plin" (CaifanDev, package com.cobrolisto.app; listed in Play search, but its detail-page fetch returned no rating, installs or features) [Play search](https://play.google.com/store/search?q=registro%20de%20ventas%20yape%20plin%20bodega&c=apps&hl=es_PE). Its feature set was not verified.
- Regions: BR, PE, CO, MX, AR. Android APIs: NotificationListenerService (BIND_NOTIFICATION_LISTENER_SERVICE), Room/SQLite, Compose full-screen confirmation, optional Remote Config.
- Android feasibility: NotificationListenerService is allowed but requires special access and a clear disclosure; notification text parsing needs per-bank regexes (Nubank, Inter, Itaú, Mercado Pago, PicPay, BBVA, Yape, Plin, Nequi, Daviplata, Mach...). Parsing varies by app version, a real maintenance cost. Remote Config (Tier B option) could ship regex updates without releases. Play policy: no SMS/call-log; notification access still draws review scrutiny. Not verified in policy text this round.
- Regions: BR, PE, CO (Nequi/Daviplata), MX (CoDi/SPEI/Mercado Pago), AR (Mercado Pago/Transferencias 3.0). Localisation pipeline is an edge.
- Score: pain 4, reach 4, WTP 3, build 3, fit 4.

**I2. Driver/courier "real take-home" tracker with subscription-model ROI (working title "Líquido"). Tier A.**
- Solution: manual or one-tap logging of gross per day, fuel, subscription (Passe/Taxa Zero) and fixed costs; computes net per hour/km and "was the subscription worth it this week". MX variant adds monthly platform CFDI/withholding tallies for tax time. Offline, local DB.
- Why existing apps fail: category is crowded (Drivvo 4.7, Mantis, DRIVH, Ganhos Pro, Lucro do Motor, GigU, rebU, Copiloto Pro, Calculaço; "Ganancias Pro para Conductores" in MX) [Play search BR drivers](https://play.google.com/store/search?q=controle%20ganhos%20motorista%20aplicativo&c=apps&hl=pt_BR), [Play search BR couriers](https://play.google.com/store/search?q=calculadora%20ganhos%20entregador%20iFood&c=apps&hl=pt_BR), [Play search MX](https://play.google.com/store/search?q=gastos%20repartidor%20ganancias%20Rappi%20DiDi&c=apps&hl=es_MX). Gap to test: none of them was verified to cover the new subscription pricing models or Mexican tax tally; that is a guess to validate.
- Regions: BR (Uber/99/iFood), MX (Uber/DiDi/Rappi). Android APIs: Room/SQLite, local reminders, widget; nothing sensitive. Verified competitor data: Drivvo 4.7, ~116k reviews, 5M+ installs (generic vehicle-cost tracker); rebU 1M+ installs; Mantis installs not shown.
- Legal/policy risk is concentrated in the auto-accept/reject variant: Uber sued GigU (ex-StopClub, 500k+ Android installs per Tecnoblog via search summary) for unfair competition over earnings calculation and auto-refusal of rides; outcome unclear across sources Tecnoblog's StopClub dispute article (https://tecnoblog.net/noticias/2023/08/23/entenda-a-disputa-entre-uber-e-stopclub-nos-tribunais/) and a Seu Credito Digital article; both returned 403 on direct fetch, so all GigU/StopClub facts here (Uber lawsuit, 500k+ installs, Accessibility use) are from web-search summaries only and unconfirmed; GigU itself did not appear in Play search by name. Experts also warn those apps use Accessibility to read the screen. Recommendation: keep the idea manual/analytical only, no screen reading, no auto-action.
- Score: pain 4, reach 4, WTP 3, build 5, fit 3. Saturated, so differentiation must come from the new subscription/tax angle.

**I3. "Pix Freio": cooling-off friction gate on banking apps during calls and at night. Tier A.**
- Solution: using UsageStatsManager to detect that a banking app was opened and READ_PHONE_STATE (call state) plus an overlay, show a 30-60 second pause/warning ("Você está em ligação. Banco nunca pede transferência por telefone") when a bank app is opened during an active call, right after a WhatsApp "novo número" chat, or inside user-set night hours; optional trusted-contact override. This reuses FeedBlock's usage + overlay engine.
- Regions: BR first (also PE, MX, CO; scam patterns differ). Android APIs: UsageStatsManager (PACKAGE_USAGE_STATS), SYSTEM_ALERT_WINDOW overlay, TelephonyCallback/READ_PHONE_STATE, optional NotificationListener.
- Round 2 flag: check whether Brazilian banking apps refuse to run or warn when an overlay is present (many banking apps block overlays); this could break the idea.
- Why existing apps may fail: AppLock-type apps lock but do not apply scam-specific context. I did not run a competitor search for this exact concept, so "no direct competitor" is unverified.
- Evidence: 28M Pix scam cases; 53% of victims over 50; "falsa central" fraud pattern (P4 sources). The buyer is often a younger family member installing for parents, which suggests a family/gift purchase; no WTP data found.
- Risks: Android already ships or is shipping OS-level anti-scam protections (screen-share/call protections), and banks add their own friction. I recall this from general knowledge and did not verify it this round. Also overlay-on-banking-app can look like phishing to Play Protect; needs careful disclosure.
- Score: pain 4, reach 4, WTP 2-3, build 4, fit 5.

**I4. Phone-theft preparation and aftermath kit ("Kit Anti-Roubo"). Tier A.**
- Solution: guided checklist (set SIM PIN, hide notification content on lock screen, set bank per-transaction limits, enable system theft protection/Find Hub, turn off lock-screen quick settings), local vault of IMEI/serial/invoice photo and emergency numbers, and a "I was robbed" one-tap guide with prefilled text for the boletim de ocorrência and carrier/bank/Celular Seguro blocking, localised per country (BR Celular Seguro, MX IMEI/IFT through carrier, PE SIM PIN defaults, CO carrier unblock steps).
- Why existing apps fail: alarm apps dominate and are generic (see P3); the stats (21% registered in Celular Seguro) show a preparedness gap. Nothing found aimed at this checklist-plus-vault use. Not an exhaustive search.
- Regions: BR, MX, PE, CO. Android APIs: none sensitive (Room, share/tel intents, PDF export, deep links to Settings screens).
- Feasibility: pure local app, no sensitive permissions. Weakness: one-time use, low engagement and WTP; seasonal spikes (Carnaval, holidays) could help acquisition.
- Score: pain 4, reach 4, WTP 2, build 5, fit 3.

**I5. WhatsApp group triage / notification digest in Portuguese-first UX. Tier A.**
- Solution: NotificationListenerService groups WhatsApp group notifications into a scheduled digest, keyword/person VIP rules, quiet hours; no message upload. Overlaps with FeedBlock's attention-protection brand.
- Regions: BR first (also MX, AR, CO). Android APIs: NotificationListenerService, WorkManager/AlarmManager for digest times, notification channels. Verified Play data: Notisave 4.7, ~107k reviews, 10M+ installs (history/log tool, not triage); BuzzKill 4.5, 3.08k reviews, 100k+ installs.
- Evidence: BuzzKill sells at R$12.99 one-time, showing someone pays; WhatsApp on 99% of phones (P7). Weakness: BuzzKill and Notisave exist; WhatsApp is adding mute/limit features itself (Tecnoblog "silenciar grupos para sempre", from search results).
- Score: pain 3, reach 5, WTP 3, build 4, fit 5.

**I6. Fiado ledger, no-account/offline/one-time price, with WhatsApp reminder deep link. Tier A.**
- Pain is real but 23+ competitors (P6). Include only as a niche variant (e.g., "fiado for bodega in Spanish", "Mensalidades"). Differentiator would be speed and privacy only. Score: pain 3, reach 4, WTP 2, build 5, fit 3.

**I7. "Cuotas vs contado" and personal inflation calculator + widget (AR, also BR/MX/CO). Tier A.**
- Regions: AR, BR, MX, CO. Android APIs: App Widget/Glance, Room; optional Remote Config for the inflation rate (Tier B).
- Solution: enter price, number of instalments and monthly inflation (user-edited or Remote Config-fed number if Tier B); shows break-even; a home-screen widget; personal basket log to compute your own inflation. Offline, small.
- Evidence: Infleta web tool exists for this exact question (2023-era). Android competitor status not checked. Pain evidence thin; no user quotes. Score: pain 3, reach 3, WTP 2, build 5, fit 3.

**I8. Merchant "cierre de caja" for Pix/Yape from SMS-free sources (extension of I1). Tier A.**
- Daily close that reconciles recorded notifications against the cash drawer, per shift. Bundle into I1 rather than separate.

**I9. ENEM offline study/essay trainer. Tier A, seasonal.** Saturated (23+ apps, P9); drop unless a distinct redação-correction on-device angle (ML Kit text recognition plus rubric checklist) is validated. Score: pain 3, reach 4, WTP 3, build 3, fit 2.

## 3. Surprising leads (chase in Round 2)

- **Uber subscription suspended 13 Nov 2026** (MPT Bahia, R$100k to 300k/day fines, no "predictable earnings" advertising) while 99 expands "Taxa Zero": drivers now need a break-even calculator more than ever. Verify with a primary court source and driver forums; check Play for existing "Passe/Taxa Zero" calculators.
- **Notification-parsing as a platform**: I1 and I2 share the same technique (read bank/ride notifications locally). If it works for Pix, it extends to Mexican SPEI/CoDi, Yape, Nequi. Test with a handful of real notification texts per bank.
- **Pix-scam tools in the Play listing**: the search surfaced "LarpBank: Fake Bank" and many receipt generators. Worth checking whether Play policy changes or report-abuse paths affect a verifier app positively (policy angle, not verified).
- **Accessibility-based gig-driver tools under legal fire** (GigU/Uber): keep any driver app off screen-reading; check final outcome of Uber v. GigU.
- **PE raqueteo**: phone theft combined with Yape account takeover and social-engineering requests to contacts; a "second PIN on payment apps" angle for I3/I4.
- **Android share is lower than the brief assumed** (see stats): 74% in BR/MX/CO means iOS niches exist; do not assume 85%+ everywhere.
- **Mexican gig tax**: each platform withholds separately and issues monthly CFDI; a tax-prep helper (RESICO/ISR) could be an I2 extension. Not researched beyond one blog-level summary; needs an accountant-grade source.

## 4. Stats collected

| Stat | Value | Source | Year |
|---|---|---|---|
| Android share of mobile OS, Brazil | 73.76% (iOS 26.23%) | [StatCounter BR](https://gs.statcounter.com/os-market-share/mobile/brazil) | Oct 2026 |
| Android share, Mexico | 74.1% (iOS 25.89%) | [StatCounter MX](https://gs.statcounter.com/os-market-share/mobile/mexico) | Oct 2026 |
| Android share, Colombia | 73.68% | [StatCounter CO](https://gs.statcounter.com/os-market-share/mobile/colombia) | Oct 2026 |
| Android share, Argentina | 85.77% | [StatCounter AR](https://gs.statcounter.com/os-market-share/mobile/argentina) | Oct 2026 |
| Android share, Peru | 82.66% | [StatCounter PE](https://gs.statcounter.com/os-market-share/mobile/peru) | Oct 2026 |
| Android share, Chile | 79.28% | [StatCounter CL](https://gs.statcounter.com/os-market-share/mobile/chile) | Oct 2026 |
| Android share Brazil (conflicting) | 82% of OS; 93% of $2.85B UA spend | AppsFlyer via search summary (year not shown; not opened) | unknown |
| WhatsApp installed on smartphones, Brazil | 99%; on home screen of 53% | [Mobile Time/Opinion Box](https://www.mobiletime.com.br/noticias/30/04/2025/instagram-tiktok/) (n=2,019) | 2025 |
| Phone thefts+robberies, Brazil | 792,284 (-7.7%); robberies 308,723 (-18.6%); thefts 483,561 (+0.9%) | [O Povo / FBSP](https://www.opovo.com.br/noticias/seguranca-publica/2026/07/24/furtos-e-roubos-de-celulares-cairam-77-no-brasil-em-2025.html) | 2025 |
| Brazilians ever robbed of phone | 34% | [Olhar Digital / Mobile Time](https://olhardigital.com.br/2025/07/03/pro/mais-de-30-dos-brasileiros-ja-tiveram-o-celular-roubado-ou-furtado-segundo-levantamento/) | 2025 |
| Theft insurance / Celular Seguro registered | 15% / 21% | same | 2025 |
| Celular Seguro devices registered | more than 3 million (from a web-search summary of Anuario coverage; TecMundo page fetch failed, so the link is a likely but UNCONFIRMED source) | [TecMundo](https://www.tecmundo.com.br/seguranca/414762-celular-seguro-e-apps-da-apple-e-samsung-podem-ter-diminuido-roubos-no-brasil.htm) | 2025 |
| Phones stolen in Mexico | about 2.2 million (The CIU estimate) | El Universal via search summary, not opened | 2025 |
| Pix-related scam cases, Brazil | 28 million (ADDP estimate); 53% of victims over 50 | [Portal Contabeis](https://www.contabeis.com.br/noticias/74404/golpes-via-pix-28-milhoes-de-casos-em-2025-e-como-combate-los/) | 2025 |
| WhatsApp frauds / phishing, Brazil | 1.6M / 1.5M | same | 2025 |
| Fraud losses, Brazil | R$10.1bn (2024) vs R$8.6bn (2023) per Febraban | [Jornal de Brasilia](https://jornaldebrasilia.com.br/noticias/economia/prejuizo-com-golpe-financeiro-subiu-a-mais-de-r-10-bi-ano-passado-diz-febraban/) (snippet) | 2024 |
| Brazilians victim/target of financial scam | 39% (Febraban survey) | search summary (not opened) | 2025 |
| App workers, Brazil | 1.7 million (+25%), IBGE as cited | Diario de Pernambuco (indirect) | 2026 |
| 99 subscription plans | R$6.99 to R$40.99 | [Diario de Pernambuco](https://www.diariodepernambuco.com.br/economia/2026/08/11721270-aplicativos-trocam-percentual-por-assinatura-e-motoristas-passam-a-pagar-antes-para-rodar.html) | Aug 2026 |
| Uber Passe: cities / MPT claim | 42 cities; cost could exceed R$1,000/month per driver | [AmdJus](https://amdjus.com.br/justica-suspende-programa-de-assinatura-da-uber-para-motoristas-no-brasil/) | Nov 2026 |
| MX courier start-up kit | about 4,767 MXN; petrol about 200 MXN/day; avg pay 10,037 MXN/month | [Expansion](https://expansion.mx/tecnologia/2026/01/23/ser-repartidor-rappi-uber-eats-didi-tiene-precios-ocultos) | Jan 2026 |
| MX informal-ish work | 54.8% of economically active pop. outside offices/traditional contracts (INEGI, as cited) | same | 2026 |
| ENEM registrations | 4,811,338 confirmed (+11.22% vs 2024) | [Diario de Pernambuco](https://www.diariodepernambuco.com.br/dp-/dp-educacao/2025/07/7795086-enem-2025-tem-mais-de-48-milhoes-de-candidatos-inscritos.html) | 2025 |
| Fiado recorded by hand | about 57% of micro-entrepreneurs (weak source) | [Febrace poster](https://virtual.febrace.org.br/2022/SOC/283/poster) | 2022 |
| Price point: notification manager | R$12.99 one-time (BuzzKill) | [Hardware.com.br](https://www.hardware.com.br/artigos/buzzkill-gerenciador-notificacoes-android/amp/) | 2025 |
| Competitor density on Play (search results seen) | fiado 23+; ENEM simulado 23+; anti-theft alarm 20+; WhatsApp transcription 20+; driver earnings 20+ | Play search pages linked above | Nov 2026 |
| Anti-theft alarm ratings | 2.9 to 4.5 (spread, no install counts) | [Play search](https://play.google.com/store/search?q=anti%20roubo%20celular%20alarme%20bloqueio&c=apps&hl=pt_BR) | Nov 2026 |
| Argentina price-compare apps | Mirá! confirmed (Cronista); Comprando (65,000 products claim), PrecioYa, Pricely, Precios Cuidados from search summary only, 65,000 unconfirmed | [Cronista](https://www.cronista.com/infotechnology/actualidad/argentinos-crearon-una-app-que-compara-precios-y-te-dice-cual-es-la-oferta-imbatible-del-dia-en-cualquier-supermercado) | 2024 |
| Verified Play data (search-by-name result pages, pt_BR, Nov 2026) | Drivvo (br.com.ctncardoso.ctncar) 4.7, ~116k reviews, 5M+ installs; rebU (com.uberdomarlon.rebu) 1M+ installs, rating not shown; Notisave (com.tenqube.notisave) 4.7, ~107k reviews, 10M+ installs; BuzzKill (com.samruston.buzzkill) 4.5, 3.08k reviews, 100k+ installs, price shown as INR 99.99 in the fetch (Brazil price R$12.99 per Hardware.com.br) | [Drivvo](https://play.google.com/store/search?q=drivvo&c=apps&hl=pt_BR), [rebU](https://play.google.com/store/search?q=rebU%20motorista%20profissional&c=apps&hl=pt_BR), [Notisave](https://play.google.com/store/search?q=notisave&c=apps&hl=pt_BR), [BuzzKill](https://play.google.com/store/search?q=buzzkill&c=apps&hl=pt_BR) | Nov 2026 |

## 5. Sources searched and gaps

Searched and used: Brazilian/Mexican/Peruvian/Argentine press (Tecnoblog, O Povo, Olhar Digital, Expansion, El Comercio, Peru Retail, Cronista, Diario de Pernambuco, AmdJus), Mobile Time/Opinion Box surveys, StatCounter (6 countries), and live Google Play search result pages (pt_BR, es_MX, es_PE, es_AR) for 10 queries (driver earnings, couriers BR/MX, fiado, ENEM, Pix verification, anti-theft, WhatsApp notifications, WhatsApp transcription, price comparison, Yape sales).

Not reached or weak:
- Reddit (r/brasil, r/mexico, r/argentina, r/Colombia): blocked for both search and fetch, so there are no upvote/comment counts and no user quotes from Reddit. Twitter/X, Quora, YouTube comments and Reclame Aqui were not reached (search budget exhausted partway; none surfaced in results). This is the biggest evidence gap: pain intensity is inferred from press and scam statistics, not user voices.
- Google Play: search pages give ratings for only some apps and no install or review counts. Direct detail-page fetches either 404'd (guessed IDs) or returned only page chrome (com.cobrolisto.app, Drivvo). Search-by-name result pages did give ratings/installs for Drivvo, rebU, Notisave and BuzzKill (see stats table), but price, last-update date and "needs account" were not verified for any competitor, and GigU, Mantis, Cobro Listo stats are missing. Round 2 should capture those.
- Colombia and Chile: nothing specific beyond OS share and older IMEI-blocking items (no 2025 Colombian theft figure; one undated "16 million phones blocked in 3 years" claim not verified). Mexico: only the CIU theft estimate and courier cost article.
- Willingness to pay: only one price point (BuzzKill R$12.99). No Brazilian/Mexican price sensitivity data, no data on what Play-subscription conversion looks like in LatAm, no payment-method data (Play billing carrier/Pix availability not checked).
- "Apps that went bad" in LatAm: only generic examples (Spotify podcast ads in Brazil Sep 2025, YouTube Premium Lite ads, BeReal ads); no LatAm-specific local app with a review-spike found.
- Brazil MEI/DAS reminder and Pix night-limit/Celular Seguro mechanics: planned searches were blocked by the budget; not covered.
- Source quality notes: several searches returned articles with inconsistent dates (e.g., iProfesional pieces stamped 2026 but published 2024); the Uber v. GigU court status conflicts across sources; Uber "Passe" launch date as reported (May 2024) was not cross-checked; Tecnoblog's StopClub article and Seu Credito Digital returned 403 on direct fetch, so their facts here come from search-result summaries.
- Policy checks (NotificationListener, overlay, call-state permissions vs Play policy) were not verified against official docs this round; treat as open feasibility questions for Round 2.

- Tier note: all ideas above are Tier A (fully on-device). No Tier B idea surfaced in this slice; the only Tier B hooks are Remote Config shipping bank-notification regexes (I1) or an inflation rate (I7), both of which fit the free Spark plan.
