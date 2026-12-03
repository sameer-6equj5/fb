# ML Recommender Systems and Algorithmic vs User-Initiated Surfaces in Popular Apps (Southeast Asia and Global), for a "search-only" blocker

Research date: 2026-11-17. Surface classification used throughout:
- **(A) Unconnected / recommended**: content from sources the user did not choose (For You, Explore, Reels, Shorts, Up Next, suggested posts). FeedBlock's main block target.
- **(B) ML-ranked ordering of chosen content**: the user picked the sources (follows, subscriptions), but an ML model orders or filters them. Examples: the default Instagram/Facebook feed of followed accounts, the Stories tray, search results.
- **(C) Chronological or purely user-chosen**: Following/Favorites views, Subscriptions, DMs.

Source-quality labels: "primary" means a company help page, transparency page or paper. "Snippet-level" means the page itself was not fetched and the claim comes from a search-result summary. "Secondary" means press or blog coverage.

---

## 1. What is publicly known about each app's recommender system, and what do companies' own transparency pages say?

### Takeaway
The big platforms (YouTube, Meta, ByteDance/TikTok, Kuaishou, Netflix, Xiaohongshu) have published primary material on their recommenders: papers, transparency "system cards" and help pages. All describe multi-stage ML pipelines (candidate retrieval followed by deep ranking) or, more recently, generative recommenders trained on engagement signals. The Southeast Asian commerce and live apps (Shopee, Lazada, Likee, Bigo, LINE) publish little beyond job ads, app-store copy and the odd engineering post. For Mobile Legends I found no source at all.

### Cited Findings

**YouTube (Google)**
- Foundational paper (2016): Covington, Adams and Sargin, "Deep Neural Networks for YouTube Recommendations", ACM RecSys 2016. "The paper is split according to the classic two-stage information retrieval dichotomy: first, we detail a deep candidate generation model and then describe a separate deep ranking model." — [Google Research](https://research.google/pubs/deep-neural-networks-for-youtube-recommendations/)
- YouTube's current help page (undated, ©2026) lists these recommendation signals: watch history, search history, liked videos, "data from your Google Account activity", and "Not interested" / "Don't recommend channel" feedback. — [YouTube Help: Manage your recommendations & search results](https://support.google.com/youtube/answer/6342839?hl=en)
- The same page names the surfaces that show recommendations or use personalization: Home, Watch Next pages, Shorts grids on Home and Watch Next, search results (including a "Top channels you watch" shelf), "in-app notifications, and suggested videos in other places". — [YouTube Help](https://support.google.com/youtube/answer/6342839?hl=en)

**TikTok (ByteDance)**
- Monolith paper: Liu et al., "Monolith: Real Time Recommendation System With Collisionless Embedding Table", arXiv:2209.07663, submitted 16 Sep 2022 (ORSUM@ACM RecSys 2022). It describes "a production-ready online training architecture with high fault-tolerance" and "a collisionless embedding table with optimizations such as expirable embeddings and frequency filtering", built because batch training prevents "the model from interacting with customer feedback in real-time". The paper says only that "Monolith has successfully landed in the BytePlus Recommend product". — [arXiv](https://arxiv.org/abs/2209.07663)
- TikTok's newsroom explainer "How TikTok recommends videos #ForYou" (18 June 2020; a Malaysian-locale version is dated 1 Nov 2023) exists at the URLs below. Both returned HTTP 503 when fetched, so I could not quote it. — [TikTok Newsroom (2020)](https://newsroom.tiktok.com/en-us/how-tiktok-recommends-videos-for-you); [TikTok Newsroom en-MY (2023)](https://newsroom.tiktok.com/how-tik-tok-recommends-video-for-you?lang=en-MY)

**Meta (Facebook, Instagram, Threads)**
- Meta published 22 AI "system cards" in June 2023 to explain how its recommender systems work across Facebook and Instagram. — [Meta Newsroom, Jun 2023](https://about.fb.com/news/2023/06/how-ai-ranks-content-on-facebook-and-instagram/); [Meta AI blog](https://ai.meta.com/blog/how-ai-powers-experiences-facebook-instagram-system-cards/)
- The Transparency Center index (marked "UPDATED DEC 31, 2023") now lists 30 cards (primary):
  - **Facebook:** Feed, Feed Ranked Comments, Feed Recommendations, Reels, Stories, People You May Know, Notifications, Marketplace, Video, Search, Groups Feed, Individual Groups Feed, Suggested Groups, Pages You May Like, Dating
  - **Instagram:** Feed, Stories, Explore, Reels Chaining, Search, Feed Recommendations, Suggested Accounts, Notifications, Comments, Threads Feed

  — [Meta Transparency Center: Our approach to explaining ranking](https://transparency.meta.com/features/explaining-ranking/)
- Meta runs two separate systems: "one AI system ranks content from friends and Pages and groups that people are connected to" and "another AI system ranks recommended content that they may be interested in from others they are not connected to." — [Meta Transparency Center](https://transparency.meta.com/features/explaining-ranking/)
- Instagram Explore system card (updated 22 Jun 2026):
  - **Candidate sources:** "author-based sources (media from authors that you've engaged with)" and "media-based sources (media similar to media you've engaged with)".
  - **Example signals:** "How many people have seen the post on Explore", "The amount of time you've spent on Explore viewing posts from post's author".

  — [Meta: Instagram Explore system card](https://transparency.meta.com/features/explaining-ranking/ig-explore/)
- Adam Mosseri's 2023 explanation, as relayed by a third-party blog: post-level engagement and its speed "matter much more in Explore than in Feed or Stories". In Feed and Stories, "your relationship with the author does most of the work." Snippet-level and unattributed: the search summary did not name the relaying outlet. Results for that search included [Meta Newsroom](https://about.fb.com/news/2023/06/how-ai-ranks-content-on-facebook-and-instagram/) and [Mubert blog](https://mubert.com/blog/?p=5485).

**X (Twitter)**
- X: reporting from late 2025 says X moved to having Grok assess all content in the recommender. Grok now ranks posts in the Following feed by predicted engagement instead of chronologically, and Musk said an unfiltered chronological view remains available. A June 2026 report says Musk and product head Nikita Bier want to overhaul the For You algorithm, including prompt-steered feeds. Secondary. — [Social Media Today](https://www.socialmediatoday.com/news/x-formerly-twitter-sorts-following-feed-algorithm-ai-grok); [Social Samosa](https://www.socialsamosa.com/news-2/x-chronological-following-grok-ai-algorithm-10827353); [Roboin, Jun 2026](https://roboin.io/article/en/2026/06/27/x-to-overhaul-recommendation-algorithm/). An Oct 2026 Tesla North article titled "X Just Changed What Shows Up in Your Timeline" was seen as a title only ([link](https://teslanorth.com/2026/10/19/x-timeline-new-ranking-model/)); its content is unverified.

**Kuaishou** (the domestic Kuaishou app; the Kwai / Snack Video link is discussed under Inferences)
- OneRec Technical Report (arXiv:2506.13695, June 2025, revised Sep 2025):
  - Replaces the retrieval, pre-ranking and ranking cascade with a single encoder-decoder generative model guided by a reward model.
  - Deployed in the Kuaishou and Kuaishou Lite apps, where it handles about 25% of QPS.
  - Company-reported gains in App Stay Time of +0.54% and +1.24%.

  — [arXiv 2506.13695](https://arxiv.org/pdf/2506.13695)
- Earlier OneRec paper (arXiv:2502.18965, Feb 2025) reported +1.6% watch time in Kuaishou's main scene. OneRec-V2 (arXiv:2508.20900, Aug 2025) reported further stay-time gains. — [arXiv 2502.18965](https://arxiv.org/abs/2502.18965v1); [arXiv 2508.20900](https://web3.arxiv.org/pdf/2508.20900)

**Xiaohongshu (RedNote)**
- Several Xiaohongshu-authored papers describe the "Explore Feed" (发现). It is described as a recommender that "serves hundreds of millions of users". The work covers generative ranking at the ranking stage and IDProxy, deployed in "both Content Feed and Display Ads features of Xiaohongshu's Explore Feed", with gains in "user spent time". Snippet-level, via aggregator author pages, so the arXiv IDs are not verified. — [CatalyzeX: Liujie Zhang](https://www.catalyzex.com/author/Liujie%20Zhang); [CatalyzeX: Yanhua Huang](https://www.catalyzex.com/author/Yanhua%20Huang)
- NoteLLM is described as Xiaohongshu's content-to-content (item-to-item) recommender. Secondary (Substack). — [xyzlabs Substack](https://xyzlabs.substack.com/p/inside-rednotes-ai-magic-how-two)

**Netflix**
- Netflix has moved from many specialised models to a single transformer-based "foundation model" for personalised recommendation, learning from full interaction histories. Secondary summaries of the 2025 Netflix Tech Blog post; the original was not fetched. — [ZenML summary](https://www.zenml.io/llmops-database/foundation-model-for-unified-personalization-at-scale); [QCon London 2025 talk](https://qconlondon.com/presentation/apr2025/foundation-models-recommenders-challenges-successes-and-lessons-learned)
- A later Netflix Tech Blog post, "GenRec: Towards LLM-native recommendation at Netflix" (aggregator date 31 Jul 2026), describes an LLM-based ranker post-trained on Netflix data. Secondary. — [daily.dev summary](https://daily.dev/posts/genrec-towards-llm-native-recommendation-at-netflix-wygnl3h1u)

**Snapchat**
- Snap's recommendation eligibility guidelines govern content shown beyond a creator's friends or subscribers, i.e. Spotlight and Discover. "We may restrict or decline to recommend any content based on moderation history, user feedback, engagement signals, or our own editorial discretion." — [Snap Content Guidelines for Recommendation Eligibility](https://snap.com/content-recommendation-guidelines)
- Snap language quoted in a search summary: "We organize or rank content for Discover and Spotlight based on a combination of your preferences and the content tags." Snippet-level and unattributed. Results for that search included [Tinuiti](https://tinuiti.com/blog/paid-social/snapchat-algorithm/), [Lilach Bullock](https://www.lilachbullock.com/?p=174725) and [Medium: Snap's recommendation platform](https://medium.com/acing-ai/snaps-recommendation-platform-76fc0cb84262).

**Shopee (Sea)**
- No official Shopee engineering blog post was found. Shopee job ads describe:
  - a "centralized recommendation platform" with online, nearline and offline pipelines;
  - "retrieval, coarse ranking, fine ranking, and hybrid ranking stages";
  - models such as DIN/DIEN/MMoE/SIM and generative recommenders (HSTU, NoteLLM).

  — [foundit.sg job listing](https://www.foundit.sg/job/backend-expert-engineer-recommendation-shopee-singapore-41180903); [Careerjet SG](https://www.careerjet.sg/jobad/sg744ceaf06b16a902af3550377258d10d)
- Shopee Video (short-video shopping) has "um feed próprio e indica conteúdos que possam ser de interesse da audiência" ("its own feed that suggests content likely to interest the audience"). Secondary, Brazil, Mar 2025. — [Mercado&Consumo](https://mercadoeconsumo.com.br/18/03/2025/ecommerce/shopee-aposta-em-novo-formato-de-conteudo-para-compras-online-e-lanca-ferramenta-de-video/)
- A Thai agency article states Shopee has not published its ranking formula or factor weights. — [Relevant Audience TH](https://www.relevantaudience.com/th/%E0%B8%AD%E0%B8%B5%E0%B8%84%E0%B8%AD%E0%B8%A1%E0%B9%80%E0%B8%A1%E0%B8%B4%E0%B8%A3%E0%B9%8C%E0%B8%8B/shopee-algorithm-%E0%B8%97%E0%B8%B3%E0%B8%87%E0%B8%B2%E0%B8%99%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B9%84%E0%B8%87-%E0%B8%97%E0%B8%B3%E0%B9%84%E0%B8%A1%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%82%E0%B8%B6%E0%B9%89%E0%B8%99/)

**Lazada (Alibaba)**
- Lazada's App Store listing: "Lazada uses superior products recommendation algorithm to ensure personalized products, deals, and vouchers created just for YOU." — [Apple App Store (TH)](https://apps.apple.com/th/app/id785385147)
- Lazada's careers page says its AI team "brings together experts in search, recommendation and advertising algorithms". — [Lazada Group careers](https://group.lazada.com/en/careers/department/technology-ai-product/)

**LINE (LY Corp)**
- LINE VOOM is ending. LY Corp announced on 15 Jul 2026 that VOOM would close around 11:00 on 30 Sep 2026, and its Stories, birthday-card and follow/follower functions go with it. In Japan the VOOM tab is replaced by a Shopping tab. The renewed Home tab adds an interest-based "content" area (news, sports, entertainment, official accounts, popular videos). It has a "きになる" reaction button that shows more matching content and will carry in-feed ads. Secondary (innovaTopia, 28 Jul 2026), citing official notices: [LINE notice](https://notice.line.me/line/ios/document/notice?documentId=100026857&lang=ja), [LY Corp release](https://www.lycorp.co.jp/ja/news/release/020196/), [LINE guide: Home renewal 2026](https://guide.line.me/ja/update/home-renewal2026.html). — [innovaTopia](https://innovatopia.jp/ai/ai-news/114492/)
- LY Corp's tech blog has a July 2025 post titled "Milvus: Building a large-scale vector DB for LINE VOOM's real-time recommendation system", plus OpenChat recommendation-model posts. Title only, snippet-level. — [LY Corp Tech Blog](https://techblog.lycorp.co.jp/en/improve-openchat-recommendation-model-with-offline-and-online-ab-test)
- LINE TODAY (news portal) launched an "artificial intelligence-based recommendation system". Secondary, DailySocial.id. — [DailySocial](https://en.dailysocial.id/post/the-line-today-application-presents-a-new-look-and-recommendation-system-based-on-artificial-intelligence)

**Likee and Bigo Live (Bigo / JOYY)**
- Likee: a republished engineering summary describes the homepage "waterfall feed" as "the primary consumption scenario". The pipeline runs log collection, training data, model training and online scoring. It moved from XGBoost to deep learning, with a reported 6x throughput gain and 2% AUC lift for coarse ranking. Secondary; the original post was not located. — [BestHub.dev](https://www.besthub.dev/articles/how-likee-scales-short-video-recommendations-with-flink-auto-stats-and-cache-tensor-d3059edb9a3a)
- Likee "features an artificial intelligence algorithm for precise recommendations." Secondary. — [KrASIA](https://kr-asia.com/video-is-likee-becoming-the-next-tiktok)
- Bigo Live: "Bigo Technology has developed proprietary artificial intelligence and machine learning that is integrated into the application." Wikipedia mirror, 2024; no recommender detail. — [Wikipedia mirror](https://kiwix.lema.org/wikipedia_en_all_mini_2024-02/A/Bigo_Live)

### Inferences
- Monolith is ByteDance work (its authors and BytePlus are ByteDance's), and it is widely cited as TikTok-style real-time recommendation. The paper itself names only BytePlus, so "Monolith powers TikTok's For You" is an inference, not a documented fact.
- For FeedBlock, "ML recommender" is the default on every surface whose content set is not fully determined by the user's explicit choices. Even "chosen" surfaces (Meta Feed, YouTube search) are ML-ranked, which is class B.
- Kwai and Snack Video are generally understood to be Kuaishou's international apps (Snack Video was prominent in Indonesia and Pakistan). They very likely share Kuaishou's recommender lineage, but I found no source that confirms either the corporate link or that the same models are deployed there.
- LINE TODAY is generally understood to be strongest in Taiwan, Thailand and Indonesia (unsourced here).

### Gaps
- I could not fetch TikTok's own "How TikTok recommends videos #ForYou" text or TikTok support pages (HTTP 503), so TikTok signal weightings are not quoted from primary text.
- I found no primary Shopee, Lazada, Bigo Live or Likee engineering publications.
- **Mobile Legends: Bang Bang:** I found no reliable source on any in-game recommendation or "recommended live/match" system. Search results were low-quality SEO pages. Treat MLBB as unknown and inspect the app directly.
- Xiaohongshu paper IDs are unverified (aggregator-level only).
- Netflix's 2025 foundation-model blog was not fetched directly.

---

## 2. Which surfaces/tabs are algorithmically ranked vs chronological/user-chosen, per app?

### Takeaway
Across apps the pattern is the same. The default landing tab is a class A recommended feed: YouTube Home, TikTok For You, Instagram Home (with suggested posts), Facebook Home, Threads For You, X For You, Snapchat Spotlight/Discover, Shopee and Lazada homepages, and Netflix rows. Short-video tabs (Shorts, Reels, Spotlight) and "Explore" grids are pure class A. Many apps also have a separate chronological class C view: Instagram Following/Favorites, Facebook Feeds, TikTok Following, Threads Following and YouTube Subscriptions. Search and the "connected" feeds are still ML-ranked (class B), and some user-initiated pages embed recommendation shelves.

### Cited Findings

**YouTube**
- Class A: Home, Watch Next (Up Next/related), Shorts grids on Home and Watch Next, and "suggested videos in other places". — [YouTube Help](https://support.google.com/youtube/answer/6342839?hl=en)
- Class B: search results are personalised by watch, search and like history. The search page can include a "Top channels you watch" shelf, which clearing search history removes. — [YouTube Help](https://support.google.com/youtube/answer/6342839?hl=en)
- The Shorts feed is a dedicated recommended feed; YouTube offers a time limit for it (see Q3). — [YouTube Help: Set a Shorts feed limit](https://support.google.com/youtube/answer/16671528?hl=en)
- Autoplay plays the next video automatically and can be toggled in the mobile player. — [YouTube Help: Autoplay](https://support.google.com/youtube/answer/6327615) (snippet-level)

**Instagram** (Meta system cards)
- Class B, Feed: "content from accounts you follow", ranked by AI. — [Meta Transparency](https://transparency.meta.com/features/explaining-ranking/)
- Class A: Feed Recommendations (suggested posts injected into Feed), Explore, Reels Chaining (the Reels tab and its "chain" of reels), Suggested Accounts. Each has its own system card. — [Meta Transparency](https://transparency.meta.com/features/explaining-ranking/)
- Class B or A: Search and Notifications also have ML system cards, so search results and notifications are AI-ranked. — [Meta Transparency](https://transparency.meta.com/features/explaining-ranking/)
- Class C: Following ("posts just from the accounts you follow, in chronological order. There are no suggested posts in this view") and Favorites ("There are no suggested posts in this view"). — [Instagram blog, 2022](https://about.instagram.com/blog/tips-and-tricks/control-your-instagram-feed)
- Explore candidates come from "authors that you've engaged with" and "media similar to media you've engaged with". — [Instagram Explore system card, Jun 2026](https://transparency.meta.com/features/explaining-ranking/ig-explore/)

**Facebook**
- System cards exist for Feed (connected content, "content you've chosen to see") and Feed Recommendations ("suggested content to your Feed on the Facebook Home tab"). There are also separate cards for Reels, Video, Stories, Marketplace, Search, People You May Know, Suggested Groups, Pages You May Like, Groups Feed and Notifications. — [Meta Transparency](https://transparency.meta.com/features/explaining-ranking/)
- Snippet-level search summary of 2022 coverage, unattributed to a specific outlet:
  - The Home tab "uses Facebook's discovery engine to recommend posts, Reels and other content".
  - The Feeds tab shows friends, groups and Pages "in a linear timeline", with All/Friends/Groups/Pages/Favorites sub-tabs and up to 30 Favorites.
  - One outlet said Feeds has no "Suggested For You" items or ads; another said it would carry some ads.

  Results included [Android Central](https://www.androidcentral.com/apps-software/facebook-introduces-home-feeds-tabs), [Techlicious](https://www.techlicious.com/blog/facebook-feeds-tab-puts-you-in-control), [Engadget](https://www.engadget.com/facebook-home-feeds-tab-recommendations-143258328.html) and [How-To Geek](https://www.howtogeek.com/820080/facebook-finally-has-a-chronological-feed/).

**Threads**
- The Threads Feed system card covers "content from accounts that you follow and recommendations" in a single For You feed (class A+B mixed). — [Meta Transparency](https://transparency.meta.com/features/explaining-ranking/)
- A Following feed (class C) and custom feeds exist. Since about March 2025 users can make Following or a custom feed the default (previously the default was always For You). — [The Star (MY), 30 Mar 2025](https://www.thestar.com.my/tech/tech-news/2025/03/30/meta039s-x-rival-threads-is-no-longer-forcing-its-algorithm-on-you); [Sherwood News](https://sherwood.news/tech/meta-ok-ok-you-can-set-your-following-feed-as-the-default-in-threads/)

**TikTok**
- For You is class A. In the EU, the non-personalised option shows "some videos that are popular in their area and others that are uploaded by accounts they follow". Tubefilter, verified by fetch. — [Tubefilter, Aug 2023](https://tubefilter.com/2023/08/14/tiktok-depersonalized-recommendation-algorithm-european-union-digital-services-act/)
- A search summary of Aug 2023 DSA coverage made three further claims. The non-personalised For You and LIVE feeds "will display popular videos from users' local areas and around the world", which implies the LIVE feed is personalised by default. The Following and Friends tabs stay in posting order. They show only followed creators (class C). Snippet-level and unattributed: the summary did not name an outlet, and the Tubefilter fetch did not mention Following or Friends. Results included [TechCrunch](https://techcrunch.com/2023/08/04/tiktok-algorithm-dsa/), [PhoneArena](https://phonearena.com/news/TikTok-adapts-to-EU-digital-rules-non-personalized-For-You-feed-coming-soon_id149482) and [Engadget](https://www.engadget.com/tiktok-will-let-european-users-decide-whether-they-want-a-personalized-for-you-page-120548491.html?src=rss).

**X (Twitter)**
- For You is class A, and the app opens on For You by default. Since about Nov 2025 the Following tab has been reported to be Grok-ranked rather than chronological, making it class B; Musk said a chronological view remains. Secondary. — [Social Media Today](https://www.socialmediatoday.com/news/x-formerly-twitter-sorts-following-feed-algorithm-ai-grok); [NetInfluencer](https://www.netinfluencer.com/x-ends-chronological-following-feed-with-ai-ranking/)
- Grok custom topic timelines draw "from across X… including accounts you don't follow" (class A). Mostly Premium. — [iGeeksBlog](https://www.igeeksblog.com/x-grok-ai-custom-timelines/)

**Snapchat**
- Discover and Spotlight are class A: algorithmically personalised and ranked. The recommendation eligibility guidelines apply to content shown beyond a creator's friends or subscribers. — [Snap recommendation guidelines](https://snap.com/content-recommendation-guidelines); [Tinuiti](https://tinuiti.com/blog/paid-social/snapchat-algorithm/)

**Netflix**
- Netflix autoplays previews while the user browses the homepage, and autoplays the next episode. Both are separately toggleable (see Q3). — [Netflix Help](https://help.netflix.com/en/node/2102)
**Shopee and Lazada**
- Lazada: personalised "products, deals, and vouchers created just for YOU". The listing does not name the surface. — [Apple App Store, Lazada](https://apps.apple.com/th/app/id785385147)
- Shopee: a "centralized recommendation platform" exists. The job ad does not name the surfaces. — [Shopee job ad](https://www.foundit.sg/job/backend-expert-engineer-recommendation-shopee-singapore-41180903)
- Shopee Video has its own interest-based feed. — [Mercado&Consumo](https://mercadoeconsumo.com.br/18/03/2025/ecommerce/shopee-aposta-em-novo-formato-de-conteudo-para-compras-online-e-lanca-ferramenta-de-video/)
- Per a Thai agency, Shopee's search and homepage recommendation placements are algorithmic and their factor weights are unpublished. Secondary. — [Relevant Audience TH](https://www.relevantaudience.com/th/%E0%B8%AD%E0%B8%B5%E0%B8%84%E0%B8%AD%E0%B8%A1%E0%B9%80%E0%B8%A1%E0%B8%B4%E0%B8%A3%E0%B9%8C%E0%B8%8B/shopee-algorithm-%E0%B8%97%E0%B8%B3%E0%B8%87%E0%B8%B2%E0%B8%99%E0%B8%A2%E0%B8%B1%E0%B8%87%E0%B9%84%E0%B8%87-%E0%B8%97%E0%B8%B3%E0%B9%84%E0%B8%A1%E0%B8%AA%E0%B8%B4%E0%B8%99%E0%B8%84%E0%B9%89%E0%B8%B2%E0%B9%84%E0%B8%A1%E0%B9%88%E0%B8%82%E0%B8%B6%E0%B9%89%E0%B8%99/)

**LINE**
- VOOM (class A short-video feed with a recommended area) is being shut down as of 30 Sep 2026, at least in Japan. The renewed Home tab now has an interest-based "content" area (class A), and LINE TODAY uses AI recommendations (class A).
- OpenChat has its own recommendation model (LY Tech Blog).

— [innovaTopia](https://innovatopia.jp/ai/ai-news/114492/); [DailySocial](https://en.dailysocial.id/post/the-line-today-application-presents-a-new-look-and-recommendation-system-based-on-artificial-intelligence); [LY Tech Blog](https://techblog.lycorp.co.jp/en/improve-openchat-recommendation-model-with-offline-and-online-ab-test)

**Kuaishou, Xiaohongshu, Likee, Bigo**
- Kuaishou: the main recommendation scene is generative (OneRec). — [arXiv 2506.13695](https://arxiv.org/pdf/2506.13695)
- Xiaohongshu: the Explore Feed (发现) is a recommended feed with content and ads. — [CatalyzeX](https://www.catalyzex.com/author/Yanhua%20Huang)
- Likee: the homepage waterfall feed is the main recommended surface. — [BestHub.dev](https://www.besthub.dev/articles/how-likee-scales-short-video-recommendations-with-flink-auto-stats-and-cache-tensor-d3059edb9a3a)

### Inferences
- **Netflix:** Netflix homepage rows are most likely produced by the foundation model described in Q1. Not confirmed from a primary page.
- **Snapchat and LINE:** Snapchat chat, Snaps and friends' Stories, and LINE chats, are user-initiated (class C), based on common app structure rather than a fetched source.
- **Instagram Search:** the Search tab's landing grid is effectively the Explore surface (class A), while typed search results are class B. A search-only blocker should therefore block the pre-query grid and allow the results list. This matches common app behaviour, but it was not explicitly quoted from a fetched Meta page.
- **YouTube watch page:** related and Up Next videos sit under the player on the same watch page that search results lead to. "Allow search, block Up Next" therefore requires hiding a sub-region of the watch screen, not blocking a whole screen.
- **YouTube Subscriptions:** the Subscriptions feed is chronological (class C) in common understanding. The fetched help page did not describe it, so it is unconfirmed here.
- **TikTok Following and Friends:** these tabs can contain suggested-account modules. Not confirmed by a fetched source.
- **Other Chinese short-video and live apps:** for Snack Video/Kwai, Likee and Bigo Live, the default home and "Hot/Popular" tabs should be treated as class A by default. Follow and DM tabs are likely class C or B.

### Gaps
- I found no primary source on whether TikTok's Following tab is strictly chronological outside the EU (the DSA-era coverage describes the EU).
- I found no primary source on surface layout for Bigo Live, Likee, Snack Video, Xiaohongshu tabs (Follow / Explore / Nearby) or Mobile Legends.
- The Facebook Feeds tab's current (2026) existence and contents are not confirmed beyond 2022 coverage.
- The current state of X's Following tab (Grok-ranked vs chronological toggle) is secondary-only.

---

## 3. What built-in settings let a user approach "search-only" mode?

### Takeaway
No app offers a single "search-only" switch. Several built-in controls get partway there:
- YouTube: delete and turn off watch history to empty Home; Shorts feed limit set to zero; autoplay off.
- Instagram: Following/Favorites views and a 30-day suggested-post snooze, plus Reset Suggested Content. Explore and Reels cannot be turned off.
- Facebook: Feeds tab.
- Threads: Following as default.
- TikTok: a non-personalised For You feed exists only in the EU (DSA). Elsewhere there are only topic sliders, keyword filters and "refresh".
- Netflix: per-profile autoplay toggles.
- Snapchat: personalisation off only in EEA/UK/Switzerland.

Most of these reduce personalisation or hide one module. They do not remove the recommendation surfaces, so FeedBlock-style blocking is still needed.

### Cited Findings

**YouTube**
- "If you don't want video recommendations on Home, you can delete and turn off your watch history." — [YouTube Help (current, ©2026)](https://support.google.com/youtube/answer/6342839?hl=en)
- The August 2023 change, as described in a snippet-level search summary of 2023 coverage that did not attribute each point to an outlet:
  - With watch history off and no significant prior history, features that rely on history, including the Home feed, are disabled.
  - Home is reduced to the search bar, left-rail menu, subscriptions shortcuts and topic tabs.
  - Signed-out viewers still get recommendations.

  The summary attributed one claim to Laptop Mag specifically: Up Next suggestions also stop. — [9to5Google, Aug 2023](https://9to5google.com/2023/08/08/youtube-watch-history-changes/); [Laptop Mag](https://www.laptopmag.com/how-to/tired-of-getting-recommended-videos-on-youtube-this-new-trick-turns-it-off); [TechRadar](https://techradar.com/computing/software/got-a-blank-youtube-homepage-you-may-now-need-to-turn-on-your-watch-history)
- Shorts feed limit: You tab > Settings > Time management > Shorts feed limit. Options include "the option to set your Shorts feed limit to zero". "When your set time limit is reached in the Shorts feed, a message will appear reminding you. You will be prompted with an option to dismiss or ignore your set limit." The page gives no date or region. It does not say what happens at zero, does not cover supervised accounts in the body, and does not say whether Shorts disappear from Home. — [YouTube Help: Set a Shorts feed limit](https://support.google.com/youtube/answer/16671528?hl=en)
- **Conflict on the zero limit:** the help page describes a dismissable reminder for limits in general. Press coverage says setting zero hides or removes the Shorts feed. I could not determine whether a zero limit is dismissable for adult accounts.
- April 2026 coverage says the zero option is available on iOS and Android for all ages and is mobile-only. Non-zero options run from 15 minutes to 2 hours. Some reports say it also removes Shorts from Home. For supervised teens, parents can make the limit non-dismissable. Secondary. — [MediaPost](https://www.mediapost.com/publications/article/414369/youtube-lets-users-remove-shorts-from-its-home-fee.html); [Tom's Guide](https://www.tomsguide.com/phones/youtube-now-lets-you-hide-shorts-completely-heres-how-to-turn-them-off); [India TV, 17 Apr 2026](https://www.indiatvnews.com/technology/news/youtube-shorts-can-now-be-hidden-using-new-0-minute-feed-limit-setting-2026-04-17-1037872)
- Other YouTube controls:
  - "Show fewer Shorts" (More menu above a Shorts grid on Home)
  - "Not interested" and "Don't recommend channel"
  - clearing search history, which removes the "Top channels you watch" shelf

  — [YouTube Help](https://support.google.com/youtube/answer/6342839?hl=en)
- Autoplay can be toggled in the mobile player. Autoplay stops after 30 minutes of inactivity on mobile data and 4 hours on Wi-Fi. Snippet-level. — [YouTube Help: Autoplay](https://support.google.com/youtube/answer/6327615)

**Instagram**
- Following and Favorites feeds have no suggested posts. Suggested posts in the main feed can be snoozed for 30 days (tap the X on a suggested post) and must be re-snoozed after 30 days. Explore and Reels are unaffected by the snooze. — [Instagram blog, 2022](https://about.instagram.com/blog/tips-and-tricks/control-your-instagram-feed); [Kapwing](https://kapwing.com/resources/can-you-turn-off-suggested-posts-on-instagram)
- Explore system card controls: "Not Interested", "Tune Your Algorithm" ("tell us the types of content you'd like to see more or less of"), Like, Report. "Options shown here may not be available to everyone." There is no off switch or non-personalised option on the card. — [Instagram Explore system card, Jun 2026](https://transparency.meta.com/features/explaining-ranking/ig-explore/)
- Reset recommendations: announced as a test in Nov 2024 and later rolled out. It resets suggestions across Explore, Reels and Feed, and personalisation then rebuilds from new activity. The menu path varies by guide (Settings > Content preferences / Suggested content > Reset). Secondary. — [The Star (MY), Jan 2025](https://www.thestar.com.my/tech/tech-news/2025/01/12/delete-all-bias-how-to-reset-your-algorithm-on-instagram); [Buffer](https://buffer.com/resources/reset-instagram-algorithm/)

**Facebook and Threads**
- Facebook Feeds tab: chronological friends, groups and Pages, plus up to 30 Favorites. 2022 coverage, snippet-level. — [Android Central](https://www.androidcentral.com/apps-software/facebook-introduces-home-feeds-tabs)
- Threads: long-press the feed names, reorder, and place Following first to make it the default. The selection persists across app restarts. This started as a test in early 2025, and later reports describe a wider rollout. — [The Star (MY)](https://www.thestar.com.my/tech/tech-news/2025/03/30/meta039s-x-rival-threads-is-no-longer-forcing-its-algorithm-on-you); [Engadget](https://www.engadget.com/social-media/threads-latest-test-will-finally-let-you-make-the-following-feed-the-default-180857332.html)

**TikTok**
- EU: under the DSA, users can turn off personalisation. The feed then shows "some videos that are popular in their area and others that are uploaded by accounts they follow". — [Tubefilter, Aug 2023 (fetched)](https://tubefilter.com/2023/08/14/tiktok-depersonalized-recommendation-algorithm-european-union-digital-services-act/)
- Outside the EU: a TikTok spokesperson said the app "has no plans to bring its depersonalized feed to non-E.U. regions" (2023). Users there can use "keyword filtering" and the "not interested" button instead. — [Tubefilter (fetched)](https://tubefilter.com/2023/08/14/tiktok-depersonalized-recommendation-algorithm-european-union-digital-services-act/)
- Global tools (June 2025 announcement):
  - "Manage Topics" sliders for 10+ categories, which adjust frequency but do not remove a topic
  - Smart Keyword Filtering
  - "Refresh your For You feed", which makes the feed behave like a new account while keeping follows

  — [TikTok Newsroom (en-ZA), 4 Jun 2025](https://newsroom.tiktok.com/ssa-for-your-feed-announcement?lang=en-ZA); [iPhone in Canada](https://www.iphoneincanada.ca/2025/06/03/tiktok-tools-personalize-for-your-feed/)

**Netflix**
- Autoplay Previews:
  - In the app: My Netflix > profile name > Manage Profiles > select profile > toggle "Autoplay Previews".
  - On the web: Account > Profiles > profile > Playback settings.
  - The setting is per profile.
  - "iPads and some older TVs and TV streaming devices don't support preview autoplay."

  — [Netflix Help](https://help.netflix.com/en/node/2102)
- Autoplay of the next episode is a separate per-profile setting (since 2014; the preview toggle was added in 2020). — [Variety, 2020](https://variety.com/2020/digital/news/netflix-autoplay-turn-off-1203495489); [Netflix Help](https://help.netflix.com/en/node/2102)

**Snapchat**
- Lilach Bullock's article "Snapchat Discover Page: Why You See What You See and How to Change It" (fetched, undated, third-party):
  - **Region:** "Personalization Controls" is available to "People in the European Economic Area, the UK and Switzerland". The intro instead says "the UK, the EU and Switzerland", a small internal inconsistency.
  - **Effect:** it "Turns off personalised recommendations so content is chosen using basics like language, age and country".
  - **Disabling Discover:** "Snapchat says you can't completely disable the Discover section, a topic or a theme."

  The Snap help page itself was not fetched. — [Lilach Bullock](https://www.lilachbullock.com/?p=174725)
- Users can hide Stories or Shows and reset suggested content, though "most personalisation signals reset, though not all". Snippet-level. — [Lilach Bullock](https://www.lilachbullock.com/?p=174725)

**X and LINE**
- X: a chronological view reportedly remains available even though Following is now Grok-ranked by default. Secondary. — [Social Media Today](https://www.socialmediatoday.com/news/x-formerly-twitter-sorts-following-feed-algorithm-ai-grok)
- LINE VOOM: users could mark posts or accounts "not interested" or hide them for a period. The official help showed no setting to disable the recommended area or hide the VOOM tab. — [innovaTopia](https://innovatopia.jp/ai/ai-news/114492/)

### Inferences
- YouTube's history-off approach empties Home, but it is not documented to remove the Shorts tab or the Watch Next/related panel on current builds. Pair it with Shorts limit = 0 and autoplay off. The 2023 reports that Up Next also disappears are secondary and may be outdated.
- Non-zero Shorts limits are documented as dismissable reminders, and zero-limit dismissability is unclear (see conflict above). As a hard block the setting is likely weaker than FeedBlock, which is a reason for FeedBlock to exist.
- Instagram has no persistent built-in way to disable Explore or Reels, so they must be blocked by UI interception. Following/Favorites gives a usable class C feed to leave open.
- Among the SEA-relevant short-video and live apps (TikTok, Likee, Bigo, Snack Video, Shopee Video), I found no documented "turn recommendations off" setting outside the EU.

### Gaps
- I could not fetch the current Snapchat help page to verify the region restriction directly.
- No source confirms whether YouTube history-off currently also disables Up Next or the Shorts feed (2026 behaviour).
- I found no documented controls for Shopee, Lazada, Likee, Bigo, Snack Video, Xiaohongshu or MLBB recommendation surfaces.
- Whether the Facebook Feeds tab and Instagram's 30-day snooze still exist in exactly this form in late 2026 is not verified from a current help page.

---

## 4. Which of these settings work in Southeast Asia (not only the EU under the DSA)?

### Takeaway
The DSA-mandated "non-personalised feed" options are EU-only (TikTok) or EEA/UK/CH-only (Snapchat), so SEA users do not get them. Most other controls are not documented as region-restricted, and several are covered by Malaysian outlets, which suggests availability there: YouTube watch-history-off, Shorts limit, YouTube autoplay, Netflix autoplay, Instagram Following/Favorites, snooze and reset, Threads Following default, and TikTok Manage Topics/refresh. Help pages almost never state a region, so "available in SEA" is mostly inference.

### Cited Findings
- **TikTok non-personalised For You:** EU only. "no plans" for non-EU regions as of 2023. — [Tubefilter](https://tubefilter.com/2023/08/14/tiktok-depersonalized-recommendation-algorithm-european-union-digital-services-act/); [TechCrunch](https://techcrunch.com/2023/08/04/tiktok-algorithm-dsa/)
- **Snapchat personalisation off:** EEA, UK and Switzerland only. Third-party article, fetched; not verified on Snap's own help page. — [Lilach Bullock](https://www.lilachbullock.com/?p=174725)
- **TikTok Manage Topics and keyword filters:** global rollout after a US test (June 2025). Regional newsrooms (Sub-Saharan Africa, UAE) covered the launch. — [TikTok Newsroom en-ZA](https://newsroom.tiktok.com/ssa-for-your-feed-announcement?lang=en-ZA); [Gulf News](https://gulfnews.com/business/markets/tiktok-unveils-new-features-tools-for-better-content-discovery-in-uae-1.500155456)
- **YouTube:** the watch-history and Shorts-limit help pages state no regional restriction. — [YouTube Help 6342839](https://support.google.com/youtube/answer/6342839?hl=en); [YouTube Help 16671528](https://support.google.com/youtube/answer/16671528?hl=en)
- **Meta:** "The controls listed in the system cards may not be available on all devices or to everyone." The Explore card says "Options shown here may not be available to everyone." — [Meta Transparency](https://transparency.meta.com/features/explaining-ranking/); [Explore card](https://transparency.meta.com/features/explaining-ranking/ig-explore/)
- **Malaysian coverage:** Threads' Following-default feature (The Star Malaysia; SAYS Malaysia) and the Instagram reset (The Star Malaysia; SAYS Malaysia) were covered by Malaysian outlets. — [The Star](https://www.thestar.com.my/tech/tech-news/2025/03/30/meta039s-x-rival-threads-is-no-longer-forcing-its-algorithm-on-you); [SAYS](https://says.com/my/tech/threads-default-feed); [The Star, Jan 2025](https://www.thestar.com.my/tech/tech-news/2025/01/12/delete-all-bias-how-to-reset-your-algorithm-on-instagram); [SAYS](https://says.com/my/tech/instagram-new-feature-lets-you-reset-your-entire-algorithm)
- **Netflix:** the autoplay-preview help page lists device limits only, not regions. — [Netflix Help](https://help.netflix.com/en/node/2102)
- **LINE VOOM:** the shutdown article's user figures are Japan-only, and the regional scope of the closure (Thailand, Taiwan, Indonesia) is not stated. — [innovaTopia](https://innovatopia.jp/ai/ai-news/114492/)

### Inferences
- In SEA (Indonesia, Philippines, Vietnam, Thailand, Malaysia, Singapore) no major app offers a legally mandated non-personalised feed. This strengthens the case for FeedBlock. A blocker cannot rely on toggling a TikTok, Snapchat or Instagram "non-personalised" mode for SEA users.
- Controls that are not region-gated in their documentation can reasonably be assumed to work in SEA, but should be verified on-device: YouTube history-off, Shorts limit 0, autoplay toggles, Netflix autoplay, Instagram Following/Favorites, Threads Following default, and TikTok refresh/topics. Meta's own caveat ("may not be available to everyone") means staged rollouts can leave some SEA users without a given control.
- LINE's interest-based Home "content" area may not exist identically in LINE's SEA markets (Thailand, Indonesia), which run separate LINE TODAY products.

### Gaps
- I found no source explicitly listing country availability for the YouTube Shorts feed limit, the Instagram snooze or reset, the Threads default feed, or Facebook Feeds in SEA countries.
- I found no source on SEA-specific regulation requiring non-personalised feeds. Indonesia's, Vietnam's and Malaysia's platform rules were not researched here and belong to an adjacent topic.
- Whether the LINE VOOM shutdown applies to Thailand, Taiwan or Indonesia was not confirmed. Check the official notice (https://notice.line.me/line/ios/document/notice?documentId=100026857&lang=ja) and the regional LINE notices.
