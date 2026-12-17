package com.omnicontrol.core.security

import android.content.Context
import android.util.Base64
import java.security.KeyPairGenerator
import java.security.MessageDigest
import java.security.Signature
import java.security.spec.ECGenParameterSpec

object DeviceIdentityKeyManager {
    private val keyPair by lazy {
        val kpg = KeyPairGenerator.getInstance("EC")
        kpg.initialize(ECGenParameterSpec("secp256r1"))
        kpg.generateKeyPair()
    }

    @Suppress("UNUSED_PARAMETER")
    fun getPublicIdentityKey(context: Context? = null): String {
        return Base64.encodeToString(keyPair.public.encoded, Base64.NO_WRAP)
    }

    fun getPublicIdentityKey(): String {
        return Base64.encodeToString(keyPair.public.encoded, Base64.NO_WRAP)
    }

    fun signWithDeviceIdentity(data: ByteArray): String {
        val signature = Signature.getInstance("SHA256withECDSA")
        signature.initSign(keyPair.private)
        signature.update(data)
        return Base64.encodeToString(signature.sign(), Base64.NO_WRAP)
    }

    fun signWithDeviceIdentity(data: String): String {
        return signWithDeviceIdentity(data.toByteArray(Charsets.UTF_8))
    }

    fun computeFingerprint(input: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(input.toByteArray(Charsets.UTF_8))
        return digest.joinToString(":") { "%02X".format(it) }.take(23)
    }
}
