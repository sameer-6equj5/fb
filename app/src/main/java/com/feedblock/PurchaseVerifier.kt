package com.feedblock

import java.security.KeyFactory
import java.security.PublicKey
import java.security.Signature
import java.security.spec.X509EncodedKeySpec
import java.util.Base64

/**
 * Checks that a purchase really came from Google Play, on the phone, with no server.
 *
 * Play signs every purchase with Google's private key, which never leaves Google. The app holds
 * only the matching *public* key (Play Console → Monetize → Monetization setup → Licensing).
 * A public key can only check signatures, never make them, so shipping it in the APK is safe:
 * anyone who extracts it still can't forge a purchase.
 */
object PurchaseVerifier {

    /**
     * True if [signature] is Google's signature over [signedData] (Purchase.originalJson).
     * With no key configured (development builds) every purchase is accepted, since Play's
     * own response is all there is to go on.
     */
    fun isGenuine(base64PublicKey: String, signedData: String, signature: String): Boolean {
        if (base64PublicKey.isBlank()) return true
        if (signedData.isEmpty() || signature.isEmpty()) return false
        val key = publicKey(base64PublicKey) ?: return false
        return runCatching {
            Signature.getInstance("SHA1withRSA").run {
                initVerify(key)
                update(signedData.toByteArray(Charsets.UTF_8))
                verify(Base64.getDecoder().decode(signature))
            }
        }.getOrDefault(false)
    }

    private fun publicKey(base64: String): PublicKey? = runCatching {
        val bytes = Base64.getDecoder().decode(base64.filterNot { it.isWhitespace() })
        KeyFactory.getInstance("RSA").generatePublic(X509EncodedKeySpec(bytes))
    }.getOrNull()
}
