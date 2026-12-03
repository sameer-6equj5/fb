package com.feedblock

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDateTime

class CustomAppsTest {

    private val reddit = CustomApps.targetApp("com.reddit.frontpage", "Reddit")
    private val apps = Rules.apps + reddit

    @Test fun anAddedAppIsClosedTheMomentItOpens() {
        var walked = false
        val m = FeedMatcher.match("com.reddit.frontpage", { walked = true; emptySequence() }, { _, f -> f.defaultOn }, apps = apps)
        assertTrue(m!!.feature.wholeApp)
        assertEquals(Action.LEAVE_APP, m.action)
        assertFalse(walked) // no screen reading needed
    }

    @Test fun removedOrUnknownAppsAreLeftAlone() {
        assertNull(FeedMatcher.match("com.reddit.frontpage", { emptySequence() }, { _, f -> f.defaultOn }))
        assertNull(FeedMatcher.match("com.reddit.frontpage", { emptySequence() }, { _, _ -> false }, apps = apps))
    }

    @Test fun nobodyCanLockThemselvesOut() {
        val protected = setOf("com.feedblock", "com.google.android.dialer", "com.sec.android.app.launcher")
        assertFalse(CustomApps.isAllowed("com.feedblock", protected))
        assertFalse(CustomApps.isAllowed("com.google.android.dialer", protected))
        assertFalse(CustomApps.isAllowed("com.sec.android.app.launcher", protected))
        assertFalse(CustomApps.isAllowed("com.android.settings", protected))
        assertFalse(CustomApps.isAllowed("com.samsung.android.settings.intelligence", protected))
        assertTrue(CustomApps.isAllowed("com.reddit.frontpage", protected))
    }

    @Test fun builtInAppsKeepTheirOwnSwitches() {
        assertFalse(CustomApps.isAllowed("com.instagram.android", emptySet()))
        assertFalse(CustomApps.isAllowed("com.google.android.youtube", emptySet()))
    }

    @Test fun addedAppsStayBlockedOutsideStudyTimeAndWithoutPremium() {
        val f = reddit.features.single()
        assertTrue(Policy.isOn(reddit, f, { _, x -> x.defaultOn }, premium = false, plan = StudyPlan(), now = LocalDateTime.now()))
        assertEquals(Section.CUSTOM, reddit.section)
    }

    @Test fun blockAllKeepsCallsTextsAndKeyboardsOpen() {
        val installed = listOf(
            CustomApps.Installed("com.android.chrome", "Chrome"),
            CustomApps.Installed("org.telegram.messenger", "Telegram"),
            CustomApps.Installed("com.google.android.apps.messaging", "Messages"),
            CustomApps.Installed("com.truecaller", "Truecaller"),
            CustomApps.Installed("com.touchtype.swiftkey", "SwiftKey"),
        )
        val essentials = setOf("com.truecaller", "com.touchtype.swiftkey") // default dialer + keyboard on this phone
        assertEquals(listOf("com.android.chrome", "org.telegram.messenger"), CustomApps.blockAllCandidates(installed, essentials).map { it.pkg })
    }

    @Test fun whatsappCanBeBlockedWhole() {
        val wa = Rules.apps.first { it.id == "whatsapp" }
        assertTrue(wa.features.any { it.wholeApp && !it.defaultOn })
        assertEquals(setOf("com.whatsapp", "com.whatsapp.w4b"), wa.packages)
    }

    @Test fun shoppingAppsCanBeBlockedWhole() {
        Rules.apps.filter { it.section == Section.SHOPPING }.forEach { app ->
            assertTrue(app.name, app.features.any { it.wholeApp && !it.defaultOn })
        }
    }
}
