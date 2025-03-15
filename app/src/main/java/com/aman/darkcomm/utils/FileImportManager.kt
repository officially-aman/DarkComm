package com.aman.darkcomm.network

import android.content.Context
import android.net.Uri
import com.aman.darkcomm.utils.EncryptionUtil
import java.io.BufferedReader
import java.io.InputStreamReader

object FileImportManager {

    fun importConnectionData(context: Context, uri: Uri): String? {
        context.contentResolver.openInputStream(uri)?.use { inputStream ->
            val reader = BufferedReader(InputStreamReader(inputStream))
            val encryptedData = reader.readText()
            return EncryptionUtil.decryptData(encryptedData)
        }
        return null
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
