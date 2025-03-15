package com.aman.darkcomm.network

import android.content.Context
import android.net.Uri
import com.aman.darkcomm.utils.EncryptionUtil
import java.io.OutputStreamWriter

object FileExportManager {

    fun exportConnectionData(context: Context, uri: Uri, userId: String) {
        val encryptedData = EncryptionUtil.encryptData(userId)

        context.contentResolver.openOutputStream(uri)?.use { outputStream ->
            val writer = OutputStreamWriter(outputStream)
            writer.write(encryptedData)
            writer.close()
        }
    }
}


//package com.aman.darkcomm.network
//
//import android.content.Context
//import android.net.Uri
//import com.aman.darkcomm.utils.UserIdManager
//import com.goterl.lazysodium.LazySodiumAndroid
//import com.goterl.lazysodium.SodiumAndroid
//import com.goterl.lazysodium.interfaces.SecretBox
//import org.apache.commons.io.IOUtils
//import java.nio.charset.StandardCharsets
//import java.security.SecureRandom
//
//object FileExportManager {
//    private const val NONCE_SIZE = 24
//    private val lazySodium = LazySodiumAndroid(SodiumAndroid())
//
//    fun exportConnectionFile(context: Context, uri: Uri): Boolean {
//        val uniqueId = UserIdManager.getOrCreateUserId(context)
//        val key = getEncryptionKey()
//        val nonce = generateNonce()
//        val encryptedData = encrypt(uniqueId, key, nonce) ?: return false
//
//        return try {
//            context.contentResolver.openOutputStream(uri)?.use { outputStream ->
//                outputStream.write(nonce + encryptedData)
//                true
//            } ?: false
//        } catch (e: Exception) {
//            e.printStackTrace()
//            false
//        }
//    }
//
//    private fun encrypt(data: String, key: ByteArray, nonce: ByteArray): ByteArray? {
//        val message = data.toByteArray(StandardCharsets.UTF_8)
//        val cipherText = ByteArray(message.size + SecretBox.MACBYTES) // ✅ Fixed MAC_BYTES issue
//
//        return if (lazySodium.cryptoSecretBoxEasy(cipherText, message, message.size.toLong(), nonce, key)) {
//            cipherText
//        } else {
//            null
//        }
//    }
//
//    private fun generateNonce(): ByteArray {
//        return ByteArray(NONCE_SIZE).apply { SecureRandom().nextBytes(this) }
//    }
//
//    private fun getEncryptionKey(): ByteArray {
//        return ByteArray(32).apply { SecureRandom().nextBytes(this) }
//    }
//}
