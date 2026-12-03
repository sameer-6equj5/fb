package com.feedblock

import android.content.Context
import android.content.res.Configuration
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.Locale

/**
 * Android 15 stopped converting Indonesian "id" → "in" (and Hebrew "he" → "iw") in Locale.
 * Our folders use the old codes (values-in, values-iw): phones must still find them.
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class LocaleFolderTest {

    private fun titleIn(tag: String): String {
        val base = ApplicationProvider.getApplicationContext<Context>()
        val conf = Configuration(base.resources.configuration).apply { setLocale(Locale.forLanguageTag(tag)) }
        return base.createConfigurationContext(conf).getString(R.string.zen_title)
    }

    @Test fun indonesianPhonesFindTheIndonesianStrings() {
        val english = titleIn("en")
        assertNotEquals(english, titleIn("id"))
        assertEquals(titleIn("in"), titleIn("id"))
    }

    @Test fun hebrewPhonesFindTheHebrewStrings() {
        assertNotEquals(titleIn("en"), titleIn("he"))
        assertEquals(titleIn("iw"), titleIn("he"))
    }
}
