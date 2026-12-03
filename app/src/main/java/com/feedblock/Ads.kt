package com.feedblock

import android.app.Activity
import android.os.Bundle
import com.google.ads.mediation.admob.AdMobAdapter
import android.util.Log
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration
import com.google.android.ump.ConsentInformation
import com.google.android.ump.ConsentRequestParameters
import com.google.android.ump.UserMessagingPlatform
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Ads for the free version: one banner on FeedBlock's own home screen, nothing else.
 *  - Never on the cover card or anywhere over other apps (Play's disruptive-ads policy).
 *  - Nothing FeedBlock sees through Accessibility is ever used for ads: requests carry no
 *    keywords or targeting.
 *  - Non-personalized ads only (npa=1): never based on the user's profile or interests.
 *  - Max content rating G (general audiences). Block categories (gambling, betting, loans,
 *    dating, games...) and single ads in the AdMob console's Blocking controls and Ad review center.
 *  - EEA/UK/Swiss users get Google's consent form first (UMP); no ad is requested before it.
 *
 * Ids come from BuildConfig and are Google's public test ids until real ones are set in
 * app/build.gradle.kts.
 */
object Ads {
    private val started = AtomicBoolean(false)
    private lateinit var consent: ConsentInformation

    /** Shows the consent form if the law requires it, then starts the ads SDK. Call from onCreate. */
    fun init(activity: Activity, onReady: () -> Unit) {
        consent = UserMessagingPlatform.getConsentInformation(activity)
        consent.requestConsentInfoUpdate(
            activity,
            ConsentRequestParameters.Builder().build(),
            {
                UserMessagingPlatform.loadAndShowConsentFormIfRequired(activity) { error ->
                    if (error != null) Log.w("FeedBlock", "consent: ${error.message}")
                    if (consent.canRequestAds()) startSdk(activity, onReady)
                }
            },
            { error -> Log.w("FeedBlock", "consent update: ${error.message}") },
        )
        // A consent from an earlier session is enough to start right away.
        if (consent.canRequestAds()) startSdk(activity, onReady)
    }

    /** True when the user must be offered a way to change their ad consent (EEA/UK/CH). */
    fun privacyOptionsRequired(): Boolean = ::consent.isInitialized &&
        consent.privacyOptionsRequirementStatus == ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED

    fun showPrivacyOptions(activity: Activity) = UserMessagingPlatform.showPrivacyOptionsForm(activity) { }

    private fun startSdk(activity: Activity, onReady: () -> Unit) {
        if (!started.compareAndSet(false, true)) return
        MobileAds.setRequestConfiguration(
            RequestConfiguration.Builder()
                .setMaxAdContentRating(RequestConfiguration.MAX_AD_CONTENT_RATING_G)
                .build(),
        )
        Thread {
            MobileAds.initialize(activity.applicationContext) { activity.runOnUiThread(onReady) }
        }.start()
    }
}

/** A single adaptive banner, sized to the screen width. */
@Composable
fun AdBanner(modifier: Modifier = Modifier) {
    // Reserve the banner's exact height up front, so nothing moves when the ad arrives.
    val ctx = androidx.compose.ui.platform.LocalContext.current
    val heightDp = androidx.compose.runtime.remember {
        val widthDp = (ctx.resources.displayMetrics.widthPixels / ctx.resources.displayMetrics.density).toInt() - 40
        AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(ctx, widthDp).height
    }
    AndroidView(
        modifier = modifier.fillMaxWidth().height(androidx.compose.ui.unit.Dp(heightDp.toFloat())),
        factory = { ctx ->
            AdView(ctx).apply {
                val widthDp = (ctx.resources.displayMetrics.widthPixels / ctx.resources.displayMetrics.density).toInt() - 40
                setAdSize(AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(ctx, widthDp))
                adUnitId = BuildConfig.ADMOB_BANNER_ID
                loadAd(
                    AdRequest.Builder()
                        // Non-personalized: no interest-based targeting for anyone.
                        .addNetworkExtrasBundle(AdMobAdapter::class.java, Bundle().apply { putString("npa", "1") })
                        .build(),
                )
            }
        },
        onRelease = { it.destroy() },
    )
}
