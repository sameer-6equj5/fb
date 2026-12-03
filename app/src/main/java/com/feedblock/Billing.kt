package com.feedblock

import android.app.Activity
import android.content.Context
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.PendingPurchasesParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams

/**
 * Google Play Billing for Premium. Product ids must exist in the Play Console:
 * subscriptions [MONTHLY] and [YEARLY], and a one-time product [LIFETIME].
 *
 * Only works when the app was installed from Google Play; a sideloaded APK reports
 * "unavailable" and the paywall says so. The result is cached in [Prefs.purchased], which
 * the blocking service reads, so the service never talks to Play itself.
 */
class Billing(context: Context, private val prefs: Prefs, private val onChange: () -> Unit) : PurchasesUpdatedListener {

    data class Offer(val productId: String, val price: String, val details: ProductDetails, val offerToken: String?)

    var offers: List<Offer> = emptyList()
        private set
    var available = false
        private set

    private val client = BillingClient.newBuilder(context.applicationContext)
        .setListener(this)
        .enablePendingPurchases(PendingPurchasesParams.newBuilder().enableOneTimeProducts().build())
        .build()

    fun start() {
        if (client.isReady) return refresh()
        client.startConnection(object : BillingClientStateListener {
            override fun onBillingSetupFinished(result: BillingResult) {
                available = result.responseCode == BillingClient.BillingResponseCode.OK
                if (available) refresh() else onChange()
            }

            override fun onBillingServiceDisconnected() {
                available = false
                onChange()
            }
        })
    }

    fun end() = client.endConnection()

    fun buy(activity: Activity, offer: Offer) {
        val product = BillingFlowParams.ProductDetailsParams.newBuilder()
            .setProductDetails(offer.details)
            .apply { offer.offerToken?.let { setOfferToken(it) } }
            .build()
        client.launchBillingFlow(activity, BillingFlowParams.newBuilder().setProductDetailsParamsList(listOf(product)).build())
    }

    override fun onPurchasesUpdated(result: BillingResult, purchases: MutableList<Purchase>?) {
        if (result.responseCode == BillingClient.BillingResponseCode.OK) refresh()
    }

    /** Re-reads what the user owns from Play (also catches refunds and lapsed subscriptions). */
    private fun refresh() {
        var subsOwned = false
        client.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.SUBS).build()) { r, subs ->
            if (r.responseCode != BillingClient.BillingResponseCode.OK) return@queryPurchasesAsync
            subsOwned = subs.any(::owned)
            client.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.INAPP).build()) { r2, inapp ->
                if (r2.responseCode != BillingClient.BillingResponseCode.OK) return@queryPurchasesAsync
                (subs + inapp).filter { it.purchaseState == Purchase.PurchaseState.PURCHASED && !it.isAcknowledged }
                    .forEach(::acknowledge)
                prefs.purchased = subsOwned || inapp.any(::owned)
                onChange()
            }
        }
        loadOffers()
    }

    private fun owned(p: Purchase) = p.purchaseState == Purchase.PurchaseState.PURCHASED &&
        p.products.any { it in setOf(MONTHLY, YEARLY, LIFETIME) } && genuine(p)

    /** Signed by Google Play? Stops patched Play stores from faking a purchase (see PurchaseVerifier). */
    private fun genuine(p: Purchase) = PurchaseVerifier.isGenuine(BuildConfig.PLAY_LICENSE_KEY, p.originalJson, p.signature)

    private fun acknowledge(p: Purchase) {
        client.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder().setPurchaseToken(p.purchaseToken).build()) { }
    }

    private fun loadOffers() {
        val subs = QueryProductDetailsParams.newBuilder().setProductList(
            listOf(MONTHLY, YEARLY).map {
                QueryProductDetailsParams.Product.newBuilder().setProductId(it).setProductType(BillingClient.ProductType.SUBS).build()
            },
        ).build()
        val inapp = QueryProductDetailsParams.newBuilder().setProductList(
            listOf(QueryProductDetailsParams.Product.newBuilder().setProductId(LIFETIME).setProductType(BillingClient.ProductType.INAPP).build()),
        ).build()
        client.queryProductDetailsAsync(subs) { _, subDetails ->
            client.queryProductDetailsAsync(inapp) { _, inappDetails ->
                offers = (subDetails + inappDetails).mapNotNull { d ->
                    val sub = d.subscriptionOfferDetails?.firstOrNull()
                    val price = sub?.pricingPhases?.pricingPhaseList?.lastOrNull()?.formattedPrice
                        ?: d.oneTimePurchaseOfferDetails?.formattedPrice
                        ?: return@mapNotNull null
                    Offer(d.productId, price, d, sub?.offerToken)
                }.sortedBy { listOf(YEARLY, MONTHLY, LIFETIME).indexOf(it.productId) }
                onChange()
            }
        }
    }

    companion object {
        const val MONTHLY = "premium_monthly"
        const val YEARLY = "premium_yearly"
        const val LIFETIME = "premium_lifetime"
    }
}
