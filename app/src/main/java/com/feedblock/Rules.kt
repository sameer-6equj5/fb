package com.feedblock

import androidx.annotation.StringRes

/** What FeedBlock does when it finds a blocked feed. */
enum class Action {
    /** Press Back. For full-screen video feeds (Shorts, Reels): leaving also stops the audio. */
    BACK,

    /**
     * Cover the feed with a calm card that offers [Feature.shortcuts] (e.g. Search).
     * For suggestion screens you still need to pass through, like YouTube Home.
     */
    COVER,

    /** Go to the launcher. Used when the whole app is blocked. */
    LEAVE_APP,
}

/**
 * A screen counts as an exception when every marker in [allOf] is visible and none in [noneOf] is.
 * A marker matches a node whose view id contains it, or whose label equals it (or its
 * translation in the phone's language, see Labels).
 */
data class Exemption(val allOf: List<String>, val noneOf: List<String> = emptyList())

/**
 * A button on the cover card that taps the first matching element in the app, e.g. its Search
 * icon. [targets] are the app's English labels; translations are added at runtime.
 */
data class Shortcut(@StringRes val title: Int, val targets: List<String>)

/**
 * One thing the user can switch on or off, e.g. "Instagram Reels".
 *
 * A screen is this feed when any visible node:
 *  - has a view id containing one of [viewIds] (only ids of the full-screen viewer itself,
 *    never a tab button or an inline preview, which also show on normal screens), or
 *  - is a *selected* tab in the bottom bar whose view id contains one of [bottomTabIds]
 *    (works in every language) or whose label is one of [bottomTabs] (English, plus the
 *    app's own translation at runtime), or
 *  - is a selected tab labelled like "Video, tab 4 of 6" for one of [numberedTabs]
 *    (Facebook, whose tab bar may sit at the top), and no [exemptions] apply.
 *
 * These markers come from open-source blockers and tests on real phones. Apps rename views
 * now and then; when a feed stops being blocked, this table is what to update.
 */
data class Feature(
    val id: String,
    @StringRes val title: Int,
    /** May contain %1$s, filled with the app's name. */
    @StringRes val subtitle: Int,
    val defaultOn: Boolean,
    val action: Action = Action.BACK,
    val viewIds: List<String> = emptyList(),
    val bottomTabs: List<String> = emptyList(),
    val bottomTabIds: List<String> = emptyList(),
    val numberedTabs: List<String> = emptyList(),
    val exemptions: List<Exemption> = emptyList(),
    val shortcuts: List<Shortcut> = emptyList(),
    /** Action when a full-screen viewer id matches, if different from [action] (e.g. Back for a video viewer). */
    val viewerAction: Action? = null,
) {
    val wholeApp get() = action == Action.LEAVE_APP
}

data class TargetApp(
    val id: String,
    /** Brand name, never translated. */
    val name: String,
    val packages: Set<String>,
    /** ARGB accent for the badge in the UI. */
    val color: Long,
    val section: Section,
    val features: List<Feature>,
    /** Which apps exam mode shuts during study hours. Null: never shut whole (YouTube keeps lectures). */
    val examGroup: ExamGroup? = null,
)

enum class Section(@StringRes val title: Int) {
    SOCIAL(R.string.section_social),
    SHORT_VIDEO(R.string.section_short_video),
    STREAMING(R.string.section_streaming),
    GAMES(R.string.section_games),
    SHOPPING(R.string.section_shopping),
    /** Apps the user added themselves (see CustomApps); not part of [Rules.apps]. */
    CUSTOM(R.string.section_custom),
}

private fun wholeApp(defaultOn: Boolean = false, @StringRes subtitle: Int = R.string.f_whole_app_sub) =
    Feature("all", R.string.f_whole_app, subtitle, defaultOn, action = Action.LEAVE_APP)

/** A back arrow on screen means you navigated somewhere (search results, a channel, a post). */
private val navigatedAway = listOf(Exemption(listOf("Navigate up")), Exemption(listOf("Back")))

private fun streaming(id: String, name: String, color: Long, vararg packages: String) = TargetApp(
    id, name, packages.toSet(), color, Section.STREAMING,
    listOf(Feature("all", R.string.f_whole_app, R.string.f_whole_app_sub, defaultOn = false, action = Action.LEAVE_APP)),
    ExamGroup.STREAMING,
)

/**
 * Shopping and food apps: cover the recommendations on Home ("people buy whatever they're
 * shown") and offer Search; search results, product pages, cart and orders stay usable.
 * Tab labels are best guesses until checked with a screen capture; wrong labels just don't
 * match (nothing gets covered), so they fail safe.
 */
private fun shop(id: String, name: String, color: Long, tabs: List<String>, search: List<String>, @StringRes sub: Int, vararg packages: String) = TargetApp(
    id, name, packages.toSet(), color, Section.SHOPPING,
    listOf(
        Feature(
            "home", R.string.f_home_suggestions, sub, defaultOn = false, action = Action.COVER,
            bottomTabs = tabs,
            exemptions = navigatedAway,
            shortcuts = listOf(Shortcut(R.string.shortcut_search_in, search + "Search")),
        ),
        wholeApp(),
    ),
)

private fun game(id: String, name: String, color: Long, vararg packages: String) = TargetApp(
    id, name, packages.toSet(), color, Section.GAMES,
    listOf(Feature("all", R.string.f_whole_app, R.string.f_whole_app_sub, defaultOn = false, action = Action.LEAVE_APP)),
    ExamGroup.GAMES,
)

private fun feedApp(id: String, name: String, color: Long, defaultOn: Boolean, @StringRes subtitle: Int, pkg: String) = TargetApp(
    id, name, setOf(pkg), color, Section.SHORT_VIDEO,
    listOf(Feature("all", R.string.f_whole_app, subtitle, defaultOn, action = Action.LEAVE_APP)),
    ExamGroup.SHORT_VIDEO,
)

object Rules {
    val apps: List<TargetApp> = listOf(
        TargetApp(
            id = "youtube", name = "YouTube", color = 0xFFFF3B30, section = Section.SOCIAL,
            packages = setOf("com.google.android.youtube", "app.revanced.android.youtube", "app.morphe.android.youtube"),
            features = listOf(
                Feature(
                    "shorts", R.string.f_shorts, R.string.f_shorts_sub, defaultOn = true,
                    // reel_recycler is deliberately absent: it also matches the Shorts shelf on Home and search.
                    viewIds = listOf("reel_player_page", "reel_watch_player", "reel_player_underlay"),
                    bottomTabs = listOf("Shorts"),
                ),
                Feature(
                    "home", R.string.f_home_suggestions, R.string.f_yt_home_sub,
                    defaultOn = true, action = Action.COVER,
                    bottomTabs = listOf("Home"),
                    bottomTabIds = listOf("pivot_home"),
                    // Not "results": that id is the Home feed list itself (curbox hides it on Home).
                    // Search pages are recognised by their search box instead.
                    exemptions = navigatedAway + Exemption(listOf("search_query")),
                    shortcuts = listOf(
                        Shortcut(R.string.shortcut_search_in, listOf("Search")),
                        Shortcut(R.string.shortcut_subscriptions, listOf("Subscriptions")),
                    ),
                ),
                wholeApp(),
            ),
        ),
        TargetApp(
            examGroup = ExamGroup.SOCIAL, id = "instagram", name = "Instagram", color = 0xFFE1306C, section = Section.SOCIAL,
            packages = setOf("com.instagram.android"),
            features = listOf(
                Feature(
                    "reels", R.string.f_reels, R.string.f_ig_reels_sub, defaultOn = true,
                    viewIds = listOf("clips_viewer_view_pager"),
                    bottomTabs = listOf("Reels"),
                    bottomTabIds = listOf("clips_tab"),
                    // A Reel opened from a DM thread (marker set used by the Scrolless blocker).
                    exemptions = listOf(
                        Exemption(listOf("sender_username_or_fullname", "reply_bar_edittext"), noneOf = listOf("suggested_title")),
                    ),
                ),
                Feature(
                    "home", R.string.f_home_feed, R.string.f_ig_home_sub,
                    defaultOn = true, action = Action.COVER,
                    bottomTabs = listOf("Home"),
                    bottomTabIds = listOf("feed_tab"),
                    exemptions = navigatedAway,
                    shortcuts = listOf(
                        Shortcut(R.string.shortcut_messages, listOf("Messages", "Message", "Direct", "Messenger")),
                        Shortcut(R.string.shortcut_search, listOf("Search and explore", "Search")),
                    ),
                ),
                Feature(
                    "explore", R.string.f_explore, R.string.f_ig_explore_sub,
                    defaultOn = true, action = Action.COVER,
                    bottomTabs = listOf("Search and explore", "Explore"),
                    bottomTabIds = listOf("search_tab"),
                    exemptions = navigatedAway,
                    shortcuts = listOf(Shortcut(R.string.shortcut_search_in, listOf("Search"))),
                ),
                wholeApp(),
            ),
        ),
        TargetApp(
            examGroup = ExamGroup.SOCIAL, id = "tiktok", name = "TikTok", color = 0xFF111111, section = Section.SOCIAL,
            packages = setOf("com.zhiliaoapp.musically", "com.ss.android.ugc.trill", "com.ss.android.ugc.aweme"),
            features = listOf(wholeApp(defaultOn = true, subtitle = R.string.f_tiktok_whole_sub)),
        ),
        TargetApp(
            examGroup = ExamGroup.SOCIAL, id = "facebook", name = "Facebook", color = 0xFF1877F2, section = Section.SOCIAL,
            packages = setOf("com.facebook.katana"),
            features = listOf(
                Feature(
                    "reels", R.string.f_reels_video, R.string.f_fb_reels_sub, defaultOn = true,
                    numberedTabs = listOf("Reels", "Video", "Watch"),
                ),
                Feature(
                    "home", R.string.f_news_feed, R.string.f_fb_home_sub,
                    defaultOn = true, action = Action.COVER,
                    numberedTabs = listOf("Home"),
                    exemptions = navigatedAway,
                    shortcuts = listOf(Shortcut(R.string.shortcut_search_in, listOf("Search", "Search Facebook"))),
                ),
                wholeApp(),
            ),
        ),
        TargetApp(
            examGroup = ExamGroup.SOCIAL, id = "snapchat", name = "Snapchat", color = 0xFFF5C400, section = Section.SOCIAL,
            packages = setOf("com.snapchat.android"),
            features = listOf(
                Feature(
                    "spotlight", R.string.f_spotlight, R.string.f_spotlight_sub, defaultOn = true,
                    viewIds = listOf("spotlight_container"),
                    bottomTabs = listOf("Spotlight"),
                ),
                wholeApp(),
            ),
        ),
        TargetApp(
            id = "whatsapp", name = "WhatsApp", color = 0xFF25D366, section = Section.SOCIAL,
            packages = setOf("com.whatsapp", "com.whatsapp.w4b"),
            features = listOf(
                Feature(
                    "status", R.string.f_status, R.string.f_status_sub,
                    defaultOn = false, action = Action.COVER,
                    // The Updates tab (Status + Channels); older builds call the tab "Status".
                    bottomTabs = listOf("Updates", "Status"),
                    // The full-screen status player, opened from a contact's photo ring. Id unconfirmed:
                    // needs a screen capture; a wrong guess simply never matches.
                    viewIds = listOf("status_playback"),
                    viewerAction = Action.BACK,
                    exemptions = navigatedAway,
                    shortcuts = listOf(Shortcut(R.string.shortcut_chats, listOf("Chats"))),
                ),
                wholeApp(),
            ),
        ),
        TargetApp(
            examGroup = ExamGroup.STREAMING, id = "netflix", name = "Netflix", color = 0xFFE50914, section = Section.STREAMING,
            packages = setOf("com.netflix.mediaclient"),
            features = listOf(
                Feature("clips", R.string.f_clips, R.string.f_clips_sub, defaultOn = true, bottomTabs = listOf("Clips")),
                Feature(
                    "home", R.string.f_home_suggestions, R.string.f_nf_home_sub,
                    defaultOn = false, action = Action.COVER,
                    bottomTabs = listOf("Home"),
                    exemptions = navigatedAway,
                    shortcuts = listOf(
                        Shortcut(R.string.shortcut_search_in, listOf("Search")),
                        Shortcut(R.string.shortcut_my_netflix, listOf("My Netflix")),
                    ),
                ),
                wholeApp(),
            ),
        ),
        streaming("prime", "Prime Video", 0xFF00A8E1, "com.amazon.avod.thirdpartyclient"),
        streaming("hulu", "Hulu", 0xFF1CE783, "com.hulu.plus"),
        streaming("disney", "Disney+", 0xFF113CCF, "com.disney.disneyplus"),
        streaming("max", "HBO Max", 0xFF5822B4, "com.wbd.stream"),
        streaming("hotstar", "JioHotstar", 0xFF0F1F4B, "in.startv.hotstar"),
        streaming("peacock", "Peacock", 0xFF000000, "com.peacocktv.peacockandroid"),
        streaming("paramount", "Paramount+", 0xFF0064FF, "com.cbs.app"),
        streaming("mxplayer", "MX Player", 0xFF1E88E5, "com.mxtech.videoplayer.ad"),
        feedApp("moj", "Moj", 0xFFFF6A00, true, R.string.f_sub_short_dramas_videos, "in.mohalla.video"),
        feedApp("sharechat", "ShareChat", 0xFF7B2CF5, true, R.string.f_sub_video_feed_live, "in.mohalla.sharechat"),
        feedApp("kukutv", "Kuku TV", 0xFFFF2E63, true, R.string.f_sub_short_drama, "com.vlv.aravali.reels"),
        feedApp("reelshort", "ReelShort", 0xFFE6007E, true, R.string.f_sub_short_drama, "com.newleaf.app.android.victor"),
        feedApp("josh", "Josh", 0xFF2D2D8C, false, R.string.f_sub_live_calls, "com.eterno.shortvideos"),
        feedApp("chingari", "Chingari", 0xFFFF7A00, false, R.string.f_sub_audio_rooms, "io.chingari.app"),
        game("bgmi", "BGMI", 0xFFF2A900, "com.pubg.imobile"),
        game("pubg", "PUBG Mobile", 0xFFE0A100, "com.tencent.ig"),
        game("freefire", "Free Fire", 0xFFFF5722, "com.dts.freefiremax", "com.dts.freefireth"),
        game("mlbb", "Mobile Legends", 0xFF2B59C3, "com.mobile.legends"),
        game("ludo", "Ludo King", 0xFFE53935, "com.ludo.king"),
        game("roblox", "Roblox", 0xFF393B3D, "com.roblox.client"),
        game("candycrush", "Candy Crush", 0xFFE91E63, "com.king.candycrushsaga"),
        shop("amazon", "Amazon", 0xFFFF9900, listOf("Home"), listOf("Search Amazon.in", "Search Amazon"), R.string.f_shop_home_sub,
            "in.amazon.mShop.android.shopping", "com.amazon.mShop.android.shopping"),
        shop("flipkart", "Flipkart", 0xFF2874F0, listOf("Home"), listOf("Search for products", "Search for Products"), R.string.f_shop_home_sub, "com.flipkart.android"),
        shop("myntra", "Myntra", 0xFFFF3F6C, listOf("Home"), listOf("Search for brands & products"), R.string.f_shop_home_sub, "com.myntra.android"),
        shop("meesho", "Meesho", 0xFF9F2089, listOf("Home"), listOf("Search for Sarees, Kurtis, Cosmetics, etc."), R.string.f_shop_home_sub, "com.meesho.supply"),
        shop("temu", "Temu", 0xFFFB7701, listOf("Home"), emptyList(), R.string.f_shop_home_sub, "com.einnovation.temu"),
        shop("zepto", "Zepto", 0xFF5A189A, listOf("Home"), listOf("Search for"), R.string.f_shop_home_sub, "com.zeptoconsumerapp"),
        shop("blinkit", "Blinkit", 0xFFF8CB46, listOf("Home"), listOf("Search \""), R.string.f_shop_home_sub, "com.grofers.customerapp"),
        shop("swiggy", "Swiggy & Instamart", 0xFFFC8019, listOf("Home", "Food", "Instamart"), listOf("Search for"), R.string.f_food_home_sub, "in.swiggy.android"),
        shop("zomato", "Zomato", 0xFFE23744, listOf("Delivery", "Home"), listOf("Restaurant name or a dish...", "Search"), R.string.f_food_home_sub, "com.application.zomato"),
        shop("doordash", "DoorDash", 0xFFFF3008, listOf("Home"), emptyList(), R.string.f_food_home_sub, "com.dd.doordash"),
        shop("ubereats", "Uber Eats", 0xFF06C167, listOf("Home"), emptyList(), R.string.f_food_home_sub, "com.ubercab.eats"),
    )

    val allPackages: Set<String> = apps.flatMap { it.packages }.toSet()

    fun appFor(pkg: String): TargetApp? = apps.firstOrNull { pkg in it.packages }
}
