package com.aman.darkcomm.utils

import android.util.Base64
import com.google.crypto.tink.Aead
import com.google.crypto.tink.KeysetHandle
import com.google.crypto.tink.aead.AeadConfig
import com.google.crypto.tink.aead.AesGcmKeyManager
import com.google.crypto.tink.aead.AesGcmParameters
import com.google.crypto.tink.aead.AesGcmKey
import java.nio.charset.StandardCharsets

object EncryptionUtil {
    private lateinit var aead: Aead

    init {
        try {
            // Register AEAD Config
            AeadConfig.register()

            // Generate a key (or use a stored one)
            val keyTemplate = AesGcmKeyManager.aes256GcmTemplate()
            val keysetHandle = KeysetHandle.generateNew(keyTemplate)

            // Get AEAD primitive
            aead = keysetHandle.getPrimitive(Aead::class.java)
        } catch (e: Exception) {
            throw RuntimeException("Error initializing encryption", e)
        }
    }

    fun encryptData(data: String): String {
        return try {
            val encryptedData = aead.encrypt(data.toByteArray(StandardCharsets.UTF_8), null)
            Base64.encodeToString(encryptedData, Base64.NO_WRAP)
        } catch (e: Exception) {
            throw RuntimeException("Encryption failed", e)
        }
    }

    fun decryptData(encryptedData: String): String? {
        return try {
            val decoded = Base64.decode(encryptedData, Base64.NO_WRAP)
            val decryptedBytes = aead.decrypt(decoded, null)
            String(decryptedBytes, StandardCharsets.UTF_8)
        } catch (e: Exception) {
            null // Return null if decryption fails
        }
    }
}
