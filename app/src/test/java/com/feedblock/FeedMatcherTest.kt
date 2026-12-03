package com.feedblock

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class FeedMatcherTest {

    private val defaults: (TargetApp, Feature) -> Boolean = { _, f -> f.defaultOn }
    private val onlyFeeds: (TargetApp, Feature) -> Boolean = { _, f -> f.defaultOn && !f.wholeApp }
    private val screen = 2400
    private val barTop = 2250 // a bottom tab bar
    private val pageTabTop = 600 // tabs on a channel or profile page

    private fun nodes(vararg n: UiNode): () -> Sequence<UiNode> = { n.asSequence() }
    private fun match(pkg: String, vararg n: UiNode, isOn: (TargetApp, Feature) -> Boolean = defaults) =
        FeedMatcher.match(pkg, nodes(*n), isOn, screen)

    private val yt = "com.google.android.youtube"
    private val ig = "com.instagram.android"
    private fun bottomTab(label: String, selected: Boolean = false) = UiNode(desc = label, selected = selected, top = barTop)

    // ---- YouTube ----

    @Test fun shortsPlayerIsClosed() {
        val m = match(yt, UiNode(viewId = "$yt:id/reel_player_page_container"))
        assertEquals("shorts", m?.feature?.id)
        assertEquals(Action.BACK, m?.feature?.action)
    }

    @Test fun shortsShelfOnHomeOrSearchDoesNotCloseYouTube() {
        // reel_recycler is also used by the Shorts shelf embedded in Home and search results.
        val m = match(
            yt,
            UiNode(desc = "Navigate up"),
            UiNode(viewId = "$yt:id/reel_recycler"),
            bottomTab("Home", selected = true),
        )
        assertNull(m)
    }

    @Test fun youtubeHomeIsCoveredAboveTheTabBar() {
        val m = match(yt, bottomTab("Home", selected = true), bottomTab("Shorts"), bottomTab("Subscriptions"))
        assertEquals("home", m?.feature?.id)
        assertEquals(Action.COVER, m?.feature?.action)
        assertEquals(barTop, m?.tabTop)
        assertTrue(m!!.feature.shortcuts.any { "Search" in it.targets })
    }

    @Test fun youtubeSearchResultsAreNeverCovered() {
        // On results the bottom bar still shows Home selected, but there's a back arrow.
        assertNull(match(yt, UiNode(desc = "Navigate up"), bottomTab("Home", selected = true)))
        assertNull(match(
            yt,
            UiNode(viewId = "$yt:id/search_query"),
            UiNode(viewId = "$yt:id/results"),
            bottomTab("Home", selected = true),
        ))
    }

    @Test fun youtubeHomeFeedListDoesNotExemptHome() {
        // Regression: on a real phone Home stayed visible because "results" (the Home feed
        // list) was treated as a search-results marker.
        val m = match(
            yt,
            UiNode(viewId = "$yt:id/youtube_logo"),
            UiNode(viewId = "$yt:id/results"),
            bottomTab("Home", selected = true),
        )
        assertEquals("home", m?.feature?.id)
    }

    @Test fun exemptionLaterOnScreenStillWins() {
        // The back arrow may come after the tab in traversal order.
        assertNull(match(yt, bottomTab("Home", selected = true), UiNode(text = "x"), UiNode(desc = "Navigate up")))
    }

    @Test fun idsContainingBackDontCountAsABackArrow() {
        // Regression: "Back" matched ids like "background" and silently disabled the Home cover.
        val m = match(yt, UiNode(viewId = "$yt:id/background_container"), UiNode(viewId = "$yt:id/feedback_button"), bottomTab("Home", selected = true))
        assertEquals("home", m?.feature?.id)
        assertTrue(FeedMatcher.isMarker("Back", UiNode(desc = "Back")))
        assertFalse(FeedMatcher.isMarker("Back", UiNode(viewId = "x:id/playback")))
        assertTrue(FeedMatcher.isMarker("search_query", UiNode(viewId = "x:id/search_query")))
        assertFalse(FeedMatcher.isMarker("search_query", UiNode(text = "search_query")))
    }

    @Test fun channelPageTabsDontTriggerRules() {
        // An educator's channel has its own Home / Shorts tabs near the top of the screen.
        val m = match(
            yt,
            UiNode(desc = "Home", selected = true, top = pageTabTop),
            UiNode(desc = "Shorts", selected = false, top = pageTabTop),
            bottomTab("Subscriptions", selected = true),
        )
        assertNull(m)
        assertNull(match(yt, UiNode(desc = "Shorts", selected = true, top = pageTabTop)))
    }

    @Test fun shortsTabInBottomBarIsClosed() {
        assertEquals("shorts", match(yt, bottomTab("Shorts", selected = true))?.feature?.id)
    }

    @Test fun subscriptionsAndLibraryAreFree() {
        assertNull(match(yt, bottomTab("Subscriptions", selected = true)))
        assertNull(match(yt, bottomTab("You", selected = true)))
    }

    // ---- Instagram ----

    @Test fun reelsFeedIsClosed() {
        assertEquals("reels", match(ig, UiNode(viewId = "$ig:id/clips_viewer_view_pager"))?.feature?.id)
        assertEquals("reels", match(ig, bottomTab("Reels", selected = true))?.feature?.id)
    }

    @Test fun reelSentInADmStaysOpen() {
        val m = match(
            ig,
            UiNode(viewId = "$ig:id/clips_viewer_view_pager"),
            UiNode(viewId = "$ig:id/sender_username_or_fullname"),
            UiNode(viewId = "$ig:id/reply_bar_edittext"),
        )
        assertNull(m)
    }

    @Test fun dmExemptionNeedsAllMarkersAndNoSuggestedTitle() {
        // Only one DM marker: still the Reels feed.
        assertEquals("reels", match(
            ig,
            UiNode(viewId = "$ig:id/clips_viewer_view_pager"),
            UiNode(viewId = "$ig:id/reply_bar_edittext"),
        )?.feature?.id)
        // Suggested reels after a DM reel: blocked again.
        assertEquals("reels", match(
            ig,
            UiNode(viewId = "$ig:id/clips_viewer_view_pager"),
            UiNode(viewId = "$ig:id/sender_username_or_fullname"),
            UiNode(viewId = "$ig:id/reply_bar_edittext"),
            UiNode(viewId = "$ig:id/suggested_title"),
        )?.feature?.id)
    }

    @Test fun instagramHomeAndExploreAreCoveredWithSearch() {
        val home = match(ig, bottomTab("Home", selected = true))
        assertEquals(Action.COVER, home?.feature?.action)
        assertEquals("home", home?.feature?.id)
        val explore = match(ig, bottomTab("Search and explore", selected = true))
        assertEquals("explore", explore?.feature?.id)
        assertTrue(explore!!.feature.shortcuts.isNotEmpty())
    }

    @Test fun instagramPostOrSearchResultsOpenedFromTabsStayUsable() {
        assertNull(match(ig, UiNode(desc = "Back"), bottomTab("Search and explore", selected = true)))
        assertNull(match(ig, UiNode(desc = "Back"), bottomTab("Home", selected = true)))
    }

    @Test fun profileReelsTabIsNotTheReelsFeed() {
        assertNull(match(ig, UiNode(desc = "Reels", selected = true, top = pageTabTop), bottomTab("Profile", selected = true)))
    }

    @Test fun inlineReelInHomeFeedDoesNotTriggerReels() {
        val m = match(ig, UiNode(viewId = "$ig:id/clips_video_container"), bottomTab("Home", selected = true), isOn = { _, f -> f.id == "reels" })
        assertNull(m)
    }

    // ---- Facebook, Snapchat, Netflix ----

    @Test fun facebookNumberedTabsMatchAnywhere() {
        val fb = "com.facebook.katana"
        assertEquals("reels", match(fb, UiNode(desc = "Video, tab 4 of 6", selected = true, top = 200))?.feature?.id)
        // A Page's "Videos"/"Reels" tab has no "tab N of M" part.
        assertNull(match(fb, UiNode(desc = "Reels", selected = true, top = 900), isOn = onlyFeeds))
    }

    @Test fun matchCarriesTabEdgesSoTheCoverLeavesBarsVisible() {
        val bottom = match(yt, UiNode(desc = "Home", selected = true, top = barTop, bottom = 2400))
        assertEquals(barTop, bottom?.tabTop)
        assertEquals(2400, bottom?.tabBottom)
        // Facebook's tab row at the top: the cover starts below it.
        val top = match("com.facebook.katana", UiNode(desc = "Home, tab 1 of 6", selected = true, top = 180, bottom = 300))
        assertEquals("home", top?.feature?.id)
        assertEquals(300, top?.tabBottom)
        // A viewer-id match has no tab.
        assertNull(match(yt, UiNode(viewId = "$yt:id/reel_watch_player"))?.tabTop)
    }

    @Test fun capturesDropNumbersAndLongText() {
        assertEquals("Shorts", ScreenCapture.label("Shorts"))
        assertEquals("…number", ScreenCapture.label("OTP 482913"))
        assertEquals("…number", ScreenCapture.label("Balance ₹1,204"))
        val msg = "This is a long private message to a friend"
        assertEquals("…${msg.length} chars", ScreenCapture.label(msg))
        assertNull(ScreenCapture.label("  "))
    }

    @Test fun snapchatSpotlight() {
        val sc = "com.snapchat.android"
        assertEquals("spotlight", match(sc, UiNode(viewId = "$sc:id/spotlight_container"))?.feature?.id)
        // The Spotlight tab button is visible on chat and camera screens: never a match.
        assertNull(match(sc, UiNode(viewId = "$sc:id/ngs_spotlight_icon_container", desc = "Spotlight", top = barTop)))
    }

    @Test fun netflixClipsTab() {
        assertEquals("clips", match("com.netflix.mediaclient", bottomTab("Clips", selected = true))?.feature?.id)
        assertNull(match("com.netflix.mediaclient", bottomTab("Home", selected = true))) // Home suggestions off by default
    }

    // ---- WhatsApp Status ----

    private val wa = "com.whatsapp"
    private val allOn: (TargetApp, Feature) -> Boolean = { _, f -> !f.wholeApp }

    @Test fun whatsappUpdatesTabIsCoveredWithAChatsButton() {
        val m = match(wa, bottomTab("Updates", selected = true), bottomTab("Chats"), isOn = allOn)
        assertEquals("status", m?.feature?.id)
        assertEquals(Action.COVER, m?.action)
        assertTrue(m!!.feature.shortcuts.any { "Chats" in it.targets })
    }

    @Test fun whatsappChatsAndCallsAreFree() {
        assertNull(match(wa, bottomTab("Chats", selected = true), bottomTab("Updates"), isOn = allOn))
        assertNull(match(wa, bottomTab("Calls", selected = true), isOn = allOn))
    }

    @Test fun whatsappStatusViewerIsClosedNotCovered() {
        val m = match(wa, UiNode(viewId = "$wa:id/status_playback_container"), isOn = allOn)
        assertEquals(Action.BACK, m?.action) // Back also stops a video status playing
        assertNull(m?.tabTop)
    }

    @Test fun whatsappStatusIsOffUntilChosen() {
        assertNull(match(wa, bottomTab("Updates", selected = true)))
        assertNull(match("com.whatsapp.w4b", bottomTab("Updates", selected = true)))
        assertEquals("status", match("com.whatsapp.w4b", bottomTab("Updates", selected = true), isOn = allOn)?.feature?.id)
    }

    // ---- whole-app and general behaviour ----

    @Test fun wholeAppBlockSkipsTheScreenWalk() {
        var walked = false
        val m = FeedMatcher.match("com.zhiliaoapp.musically", { walked = true; emptySequence() }, defaults, screen)
        assertTrue(m!!.feature.wholeApp)
        assertFalse(walked)
    }

    @Test fun streamingAppsAreOffByDefault() {
        assertNull(match("com.hulu.plus"))
        assertTrue(match("com.hulu.plus", isOn = { _, _ -> true })!!.feature.wholeApp)
    }

    @Test fun wholeAppSwitchBeatsFeedSwitches() {
        val m = match(ig, bottomTab("Reels", selected = true), isOn = { _, f -> f.wholeApp || f.defaultOn })
        assertTrue(m!!.feature.wholeApp)
    }

    @Test fun walkStopsAtFirstMatchWhenNoExemptionsApply() {
        var pulled = 0
        val seq = generateSequence { pulled++; UiNode(viewId = "x:id/reel_player_page_container") }
        FeedMatcher.match(yt, { seq }, { _, f -> f.id == "shorts" }, screen)
        assertEquals(1, pulled)
    }

    @Test fun switchedOffFeaturesAndOtherAppsAreIgnored() {
        assertNull(match(yt, UiNode(viewId = "$yt:id/reel_player_page_container"), isOn = { _, _ -> false }))
        assertNull(match("com.whatsapp", bottomTab("Reels", selected = true)))
        assertNull(FeedMatcher.match(null, nodes(), defaults, screen))
    }

    @Test fun invisibleNodesAreIgnored() {
        assertNull(match(ig, UiNode(viewId = "$ig:id/clips_viewer_view_pager", visible = false)))
    }

    @Test fun tabLabelVariants() {
        assertTrue(FeedMatcher.isTabLabel("Reels", "Reels"))
        assertTrue(FeedMatcher.isTabLabel("reels, Tab 3 of 5", "Reels"))
        assertTrue(FeedMatcher.isTabLabel("Video tab", "Video"))
        assertFalse(FeedMatcher.isTabLabel("Reels by Ana", "Reels"))
        assertFalse(FeedMatcher.isTabLabel("Homework", "Home"))
        assertTrue(FeedMatcher.isNumberedTab("Video, tab 4 of 6", "Video"))
        assertFalse(FeedMatcher.isNumberedTab("Video", "Video"))
        assertFalse(FeedMatcher.isNumberedTab("Videos, tab 2 of 3", "Video"))
    }

    // ---- catalogue consistency ----

    @Test fun accessibilityConfigListsExactlyTheRulePackages() {
        val xml = File("src/main/res/xml/accessibility_config.xml").readText()
        val listed = Regex("""packageNames="([^"]+)"""").find(xml)!!.groupValues[1].split(',').map { it.trim() }.toSet()
        assertEquals(Rules.allPackages, listed)
    }

    @Test fun idsAreUniqueAndEachPackageBelongsToOneApp() {
        Rules.apps.forEach { app -> assertEquals(app.name, app.features.size, app.features.map { it.id }.toSet().size) }
        assertEquals(Rules.apps.size, Rules.apps.map { it.id }.toSet().size)
        assertEquals(Rules.apps.sumOf { it.packages.size }, Rules.allPackages.size)
    }

    @Test fun coverFeaturesAlwaysOfferAWayOut() {
        Rules.apps.flatMap { it.features }.filter { it.action == Action.COVER }.forEach {
            assertTrue(it.id, it.shortcuts.isNotEmpty())
            assertTrue(it.id, it.exemptions.isNotEmpty())
        }
    }

    @Test fun manifestQueriesListExactlyTheRulePackages() {
        val xml = File("src/main/AndroidManifest.xml").readText()
        val queried = Regex("""<package android:name="([^"]+)"""").findAll(xml).map { it.groupValues[1] }.toSet()
        assertEquals(Rules.allPackages, queried)
    }

    // ---- other phone languages ----

    private val hindi = Labels(
        aliases = mapOf("Home" to setOf("होम"), "Back" to setOf("वापस जाएं"), "Navigate up" to setOf("ऊपर जाएं")),
        exemptionsReady = true,
    )

    @Test fun translatedTabsMatchOnHindiPhones() {
        val m = FeedMatcher.match(ig, nodes(UiNode(desc = "होम", selected = true, top = barTop)), defaults, screen, hindi)
        assertEquals("home", m?.feature?.id)
    }

    @Test fun tabIdsMatchInAnyLanguage() {
        val m = FeedMatcher.match(ig, nodes(UiNode(viewId = "$ig:id/feed_tab", desc = "ホーム", selected = true, top = barTop)), defaults, screen, hindi)
        assertEquals("home", m?.feature?.id)
        assertEquals("reels", match(ig, UiNode(viewId = "$ig:id/clips_tab", desc = "リール", selected = true, top = barTop))?.feature?.id)
    }

    @Test fun translatedBackArrowStillProtectsPostsAndSearch() {
        val m = FeedMatcher.match(
            ig,
            nodes(UiNode(viewId = "$ig:id/feed_tab", selected = true, top = barTop), UiNode(desc = "वापस जाएं")),
            defaults, screen, hindi,
        )
        assertNull(m)
    }

    @Test fun noLocalizedCoverUntilExemptionsAreUnderstood() {
        // Translations still loading (or "Back" not found): tab ids and translated tabs must not
        // cover anything, because a translated back arrow wouldn't be recognised yet.
        val notReady = Labels(aliases = mapOf("Home" to setOf("होम")), exemptionsReady = false)
        assertNull(FeedMatcher.match(ig, nodes(UiNode(viewId = "$ig:id/feed_tab", selected = true, top = barTop)), defaults, screen, notReady))
        assertNull(FeedMatcher.match(ig, nodes(UiNode(desc = "होम", selected = true, top = barTop)), defaults, screen, notReady))
        // Closing Reels by its tab id is still fine: it doesn't depend on exemption labels.
        assertEquals("reels", FeedMatcher.match(ig, nodes(UiNode(viewId = "$ig:id/clips_tab", selected = true, top = barTop)), defaults, screen, notReady)?.feature?.id)
    }

    @Test fun aliasesComeFromTheAppsOwnTranslations() {
        val pairs = sequenceOf("Home" to "होम", "Back" to "वापस", "back" to "पीछे", "Shorts" to "Shorts", "Settings" to "सेटिंग")
        val a = FeedMatcher.aliasesFrom(pairs, setOf("Home", "Back", "Shorts"))
        assertEquals(setOf("होम"), a["Home"])
        assertEquals(setOf("वापस", "पीछे"), a["Back"])
        assertNull(a["Shorts"]) // same as English: nothing to add
        assertNull(a["Settings"]) // not used by any rule
    }

    @Test fun onlyLabelsNotIdsAreTranslated() {
        val yt = Rules.apps.first { it.id == "youtube" }
        val used = FeedMatcher.labelsUsedBy(yt)
        assertTrue("Home" in used && "Back" in used && "Navigate up" in used && "Search" in used)
        assertFalse("search_query" in used)
        assertEquals(setOf("Navigate up", "Back"), FeedMatcher.exemptionLabels(yt))
    }

    @Test fun noRuleUsesIdsKnownToMatchEmbeddedFeeds() {
        val banned = setOf("reel_recycler", "clips_video_container", "spotlight", "clips_tab", "search_tab", "video_view")
        Rules.apps.flatMap { it.features }.flatMap { it.viewIds }.forEach { assertFalse(it, it in banned) }
    }
}
