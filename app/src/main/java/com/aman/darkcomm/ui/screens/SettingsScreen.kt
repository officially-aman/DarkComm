package com.aman.darkcomm.ui.screens

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.sp
import com.aman.darkcomm.network.FileExportManager
import com.aman.darkcomm.network.FileImportManager
import com.aman.darkcomm.utils.UserIdManager

@Composable
fun SettingsScreen() {
    val context = LocalContext.current
    var userId by remember { mutableStateOf(UserIdManager.getOrCreateUserId(context)) }
    var importedUserId by remember { mutableStateOf<String?>(null) }

    val exportFileLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("text/plain")) { uri ->
        uri?.let { FileExportManager.exportConnectionFile(context, it) }
    }

    val importFileLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            importedUserId = FileImportManager.importConnectionFile(context, it)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Your Unique ID:", color = Color.White, fontSize = 18.sp)
        Text(text = userId, color = Color.Green, fontSize = 20.sp)

        Button(onClick = { exportFileLauncher.launch("darkcomm_connection.txt") }) {
            Text("Export Connection File")
        }

        Button(onClick = { importFileLauncher.launch(arrayOf("text/plain")) }) {
            Text("Import Connection File")
        }

        importedUserId?.let {
            Text("Imported User ID: $it", color = Color.Cyan, fontSize = 16.sp)
        }
    }
}
