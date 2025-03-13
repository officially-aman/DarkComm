package com.aman.darkcomm.network

import android.content.Context
import android.net.Uri
import com.google.crypto.tink.Aead
import com.google.crypto.tink.KeysetHandle
import com.google.crypto.tink.aead.AeadConfig
import com.google.crypto.tink.aead.AeadKeyTemplates
import org.apache.commons.io.IOUtils
import java.nio.charset.StandardCharsets

object FileImportManager {

    init {
        AeadConfig.register() // Register AEAD encryption
    }

    fun importConnectionFile(context: Context, uri: Uri): String? {
        val keysetHandle = generateEncryptionKey()
        val aead = keysetHandle.getPrimitive(Aead::class.java)

        return try {
            val encryptedData = context.contentResolver.openInputStream(uri)?.use {
                IOUtils.toByteArray(it)
            } ?: return null

            decrypt(encryptedData, aead)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun decrypt(encryptedData: ByteArray, aead: Aead): String? {
        return try {
            val associatedData = "DarkCommConnection".toByteArray()
            val decryptedBytes = aead.decrypt(encryptedData, associatedData)
            String(decryptedBytes, StandardCharsets.UTF_8)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun generateEncryptionKey(): KeysetHandle {
        return KeysetHandle.generateNew(AeadKeyTemplates.AES256_GCM)
    }
}


//package com.aman.darkcomm.network
//
//import android.content.Context
//import android.net.Uri
//import com.goterl.lazysodium.LazySodiumAndroid
//import com.goterl.lazysodium.SodiumAndroid
//import com.goterl.lazysodium.interfaces.SecretBox
//import org.apache.commons.io.IOUtils
//import java.nio.charset.StandardCharsets
//import java.security.SecureRandom
//
//object FileImportManager {
//    private const val NONCE_SIZE = 24
//    private val lazySodium = LazySodiumAndroid(SodiumAndroid())
//
//    fun importConnectionFile(context: Context, uri: Uri): String? {
//        val key = getEncryptionKey()
//        return try {
//            context.contentResolver.openInputStream(uri)?.use { inputStream ->
//                val encryptedData = IOUtils.toByteArray(inputStream)
//                val nonce = encryptedData.sliceArray(0 until NONCE_SIZE)
//                val cipherText = encryptedData.sliceArray(NONCE_SIZE until encryptedData.size)
//                decrypt(cipherText, key, nonce)
//            }
//        } catch (e: Exception) {
//            e.printStackTrace()
//            null
//        }
//    }
//
//    private fun decrypt(data: ByteArray, key: ByteArray, nonce: ByteArray): String? {
//        val message = ByteArray(data.size - SecretBox.MACBYTES) // ✅ Fixed MAC_BYTES issue
//        return if (lazySodium.cryptoSecretBoxOpenEasy(message, data, data.size.toLong(), nonce, key)) {
//            message.toString(StandardCharsets.UTF_8)
//        } else {
//            null
//        }
//    }
//
//    private fun getEncryptionKey(): ByteArray {
//        return ByteArray(32).apply { SecureRandom().nextBytes(this) }
//    }
//}
