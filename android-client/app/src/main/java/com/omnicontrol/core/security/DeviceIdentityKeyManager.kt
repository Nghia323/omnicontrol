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
    fun getPublicIdentityKey(context: Context? = null): ByteArray {
        return keyPair.public.encoded
    }

    fun getPublicIdentityKey(): ByteArray {
        return keyPair.public.encoded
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

    fun computeFingerprint(input: ByteArray): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(input)
        return digest.joinToString(":") { "%02X".format(it) }.take(23)
    }

    fun computeFingerprint(input: String): String {
        return computeFingerprint(input.toByteArray(Charsets.UTF_8))
    }
}
