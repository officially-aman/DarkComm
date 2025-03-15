package com.aman.darkcomm.ui.screens

import android.annotation.SuppressLint
import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.*

@SuppressLint("ContextCastToActivity")
@OptIn(ExperimentalMaterial3Api::class) // ✅ Fix for experimental API
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val activity = LocalContext.current as? Activity

    // Handle back press behavior
    BackHandler {
        if (currentRoute != "home") {
            // If not on home, navigate back to home
            navController.navigate("home") {
                popUpTo("home") { inclusive = false } // Clear backstack
            }
        } else {
            // If already on home, move app to background
            activity?.moveTaskToBack(true)
        }
    }

    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            composable("home") { HomeScreen() }
            composable("call") { CallScreen() }
            composable("settings") { SettingsScreen() } // ✅ Fix applied
        }
    }
}
