package com.feedblock

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.security.KeyPairGenerator
import java.security.Signature
import java.time.LocalDate
import java.time.ZoneOffset
import java.util.Base64

class StatsAndVerifierTest {

    // ---- purchase signatures ----

    private val keys = KeyPairGenerator.getInstance("RSA").apply { initialize(2048) }.generateKeyPair()
    private val publicKey = Base64.getEncoder().encodeToString(keys.public.encoded)
    private val json = """{"orderId":"GPA.1234","productId":"premium_yearly","purchaseState":0}"""
    private fun sign(data: String): String = Base64.getEncoder().encodeToString(
        Signature.getInstance("SHA1withRSA").run { initSign(keys.private); update(data.toByteArray()); sign() },
    )

    @Test fun genuinePurchasePasses() {
        assertTrue(PurchaseVerifier.isGenuine(publicKey, json, sign(json)))
    }

    @Test fun editedOrUnsignedPurchasesFail() {
        val sig = sign(json)
        assertFalse(PurchaseVerifier.isGenuine(publicKey, json.replace("yearly", "lifetime"), sig))
        assertFalse(PurchaseVerifier.isGenuine(publicKey, json, ""))
        assertFalse(PurchaseVerifier.isGenuine(publicKey, json, "not base64!"))
        // Signed by someone else's key (a fake store).
        val other = KeyPairGenerator.getInstance("RSA").apply { initialize(2048) }.generateKeyPair()
        val fake = Base64.getEncoder().encodeToString(
            Signature.getInstance("SHA1withRSA").run { initSign(other.private); update(json.toByteArray()); sign() },
        )
        assertFalse(PurchaseVerifier.isGenuine(publicKey, json, fake))
    }

    @Test fun badKeyFailsButNoKeyMeansUnchecked() {
        assertFalse(PurchaseVerifier.isGenuine("garbage", json, sign(json)))
        assertTrue(PurchaseVerifier.isGenuine("", json, "")) // development builds before the key is pasted
    }

    // ---- stats ----

    @Test fun dayCountsRoundTrip() {
        var day: String? = null
        repeat(3) { day = Stats.addBlock(day, "instagram") }
        day = Stats.addBlock(day, "custom:com.reddit.frontpage")
        assertEquals(mapOf("instagram" to 3, "custom:com.reddit.frontpage" to 1), Stats.decodeDay(day))
        assertEquals(emptyMap<String, Int>(), Stats.decodeDay(null))
        assertEquals(emptyMap<String, Int>(), Stats.decodeDay("junk,=4,x=y"))
    }

    private val h = 3600_000L

    @Test fun monkSessionsCountOnlyTimeReallySpent() {
        var s = Stats.start(emptyList(), now = 0, until = 2 * h) // a 2-hour session...
        s = Stats.end(s, now = h)                                // ...ended after 1 hour
        assertEquals(h, Stats.monkMs(s, 0, 10 * h))
        s = Stats.start(s, now = 5 * h, until = Long.MAX_VALUE)  // "until I turn it off", still running
        assertEquals(h + 30 * 60_000L, Stats.monkMs(s, 0, 5 * h + 30 * 60_000L))
        assertEquals(30 * 60_000L, Stats.monkMs(s, 5 * h, 5 * h + 30 * 60_000L)) // window start clips
        assertEquals(s, Stats.decodeSessions(Stats.encodeSessions(s)))
    }

    @Test fun startingAgainClosesTheOldSession() {
        val s = Stats.start(Stats.start(emptyList(), 0, Long.MAX_VALUE), now = h, until = 3 * h)
        assertEquals(listOf(Stats.Session(0, h), Stats.Session(h, 3 * h)), s)
        assertEquals(listOf(Stats.Session(h, 3 * h)), Stats.prune(s, cutoff = 2 * h))
    }

    @Test fun weekSumsTheLastSevenDays() {
        val today = LocalDate.of(2026, 11, 17)
        val data = mapOf(
            today to mapOf("instagram" to 4, Stats.MONK to 1),
            today.minusDays(2) to mapOf("youtube" to 5, "instagram" to 2),
            today.minusDays(7) to mapOf("tiktok" to 99), // eight days ago: not in the week
        )
        val w = Stats.week(today, { data[it].orEmpty() }, emptyList(), now = 0, zone = ZoneOffset.UTC)
        assertEquals(7, w.days.size)
        assertEquals(today, w.days.last())
        assertEquals(listOf(0, 0, 0, 0, 7, 0, 5), w.perDay)
        assertEquals(12, w.total)
        assertEquals(listOf("instagram" to 6, "youtube" to 5, Stats.MONK to 1), w.top)
    }
}
