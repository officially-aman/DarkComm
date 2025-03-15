package com.aman.darkcomm.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.aman.darkcomm.network.WebRTCManager
import com.aman.darkcomm.utils.QRCodeGenerator
import com.aman.darkcomm.utils.UserIdManager
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions

@ExperimentalMaterial3Api
@Composable
fun SettingsScreen() {
    val context = LocalContext.current
    val webrtcManager = remember { WebRTCManager(context) }

    var uniqueId by remember { mutableStateOf(UserIdManager.getOrCreateUserId(context)) }
    var enteredUserId by remember { mutableStateOf("") }
    var connectedUserId by remember { mutableStateOf<String?>(null) }
    var qrBitmap by remember { mutableStateOf<Bitmap?>(null) }

    // QR Code Scanner
    val scanQrLauncher = rememberLauncherForActivityResult(ScanContract()) { result ->
        if (result.contents != null) {
            connectedUserId = result.contents
            showToast(context, "✅ Connection Request from ${result.contents}")
            Log.i("DarkComm", "Scanned QR for user: ${result.contents}")
            webrtcManager.initiateConnection(result.contents)
        } else {
            showToast(context, "❌ QR Scan Failed")
        }
    }

    // Generate QR Code
    LaunchedEffect(uniqueId) {
        qrBitmap = QRCodeGenerator.generateQRCode(uniqueId)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Your Unique ID:", color = Color.Green)
        Text(uniqueId, fontWeight = FontWeight.Bold, color = Color.Green)

        Button(onClick = { copyToClipboard(context, uniqueId) }) {
            Icon(imageVector = Icons.Default.ContentCopy, contentDescription = "Copy")
            Text("Copy ID")
        }

        qrBitmap?.let {
            Image(
                bitmap = it.asImageBitmap(),
                contentDescription = "QR Code",
                modifier = Modifier
                    .size(200.dp)
                    .padding(10.dp)
                    .background(Color.White, shape = RoundedCornerShape(10.dp))
                    .clickable { copyToClipboard(context, uniqueId) }
            )
        }

        Button(onClick = { scanQrLauncher.launch(ScanOptions()) }) {
            Text("Scan QR Code to Connect")
        }

        connectedUserId?.let {
            Text("Connected to: $it", color = Color.Cyan, fontWeight = FontWeight.Bold)
        }
    }
}

fun showToast(context: Context, message: String) {
    Toast.makeText(context, message, Toast.LENGTH_LONG).show()
}

fun copyToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("User ID", text)
    clipboard.setPrimaryClip(clip)
    showToast(context, "Copied to clipboard!")
}

@ExperimentalMaterial3Api
@Composable
@Preview(showBackground = true)
fun SettingsScreenPreview() {
    SettingsScreen()
}
