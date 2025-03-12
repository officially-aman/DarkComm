package com.aman.darkcomm.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay
import kotlin.random.Random
import com.aman.darkcomm.R
import com.aman.darkcomm.ui.theme.NeonCyan
import com.aman.darkcomm.ui.theme.NeonGreen
import com.aman.darkcomm.ui.theme.NeonRedOrange

@Composable
fun SplashScreen(navController: NavController) {
    LaunchedEffect(true) {
        delay(2500) // Transition lasts 2.5 seconds, then navigates
        navController.navigate("main") {
            popUpTo("splash") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            GlitchImageEffect()
            HackerMatrixEffect()
        }
    }
}

@Composable
fun GlitchImageEffect() {
    val infiniteTransition = rememberInfiniteTransition()

    val glitchOffsetX by infiniteTransition.animateFloat(
        initialValue = -3f, targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(80, easing = FastOutLinearInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    val glitchOffsetY by infiniteTransition.animateFloat(
        initialValue = -2f, targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    Image(
        painter = painterResource(id = R.drawable.darkcomm),
        contentDescription = "DarkComm Logo",
        modifier = Modifier
            .offset(glitchOffsetX.dp, glitchOffsetY.dp)
            .size(250.dp) // Adjust size to fit all devices
    )
}

@Composable
fun HackerMatrixEffect() {
    val infiniteTransition = rememberInfiniteTransition()
    val randomChars = List(100) { (33 + Random.nextInt(94)).toChar() }.joinToString("")

    val alphaAnimation by infiniteTransition.animateFloat(
        initialValue = 0.3f, targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )

    val gradientBrush = Brush.linearGradient(
        colors = listOf(
            NeonCyan,      // Start with Cyan
            NeonGreen,     // Transition to Green
            NeonRedOrange, // Add a fiery contrast
            Color.Magenta, // Cyberpunk-style purple
            Color.Blue,    // Deep blue for depth
            NeonCyan       // End with Cyan (same as start for smooth looping)
        ),
        start = Offset(0f, 0f),
        end = Offset(700f, 700f) // Extended for a broader blend
    )


    Text(
        text = randomChars,
        fontSize = 18.sp,
        style = TextStyle(brush = gradientBrush),
        modifier = Modifier
            .padding(top = 10.dp)
            .alpha(alphaAnimation) // Apply fading effect
    )
}


// Function to generate static random characters (prevents flickering)
fun generateMatrixText(): String {
    return List(100) { (33 + Random.nextInt(94)).toChar() }.joinToString("")
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen(navController = rememberNavController())
}


//package com.aman.darkcomm.ui.screens
//
//import androidx.compose.animation.core.*
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.material3.Text
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.res.painterResource
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import androidx.navigation.NavController
//import androidx.navigation.compose.rememberNavController
//import kotlinx.coroutines.delay
//import kotlin.random.Random
//import com.aman.darkcomm.R
//
//@Composable
//fun SplashScreen(navController: NavController) {
//    LaunchedEffect(Unit) {
//        delay(2500) // Transition lasts 2.5 seconds, then navigates
//        navController.navigate("home") {
//            popUpTo("splash") { inclusive = true }
//        }
//    }
//
//    GlitchImageEffect()
//}
//
//@Composable
//fun GlitchImageEffect() {
//    val infiniteTransition = rememberInfiniteTransition()
//
//    val glitchOffsetX by infiniteTransition.animateFloat(
//        initialValue = -3f, targetValue = 3f,
//        animationSpec = infiniteRepeatable(
//            animation = tween(100, easing = FastOutLinearInEasing),
//            repeatMode = RepeatMode.Reverse
//        )
//    )
//
//    val glitchOffsetY by infiniteTransition.animateFloat(
//        initialValue = -2f, targetValue = 2f,
//        animationSpec = infiniteRepeatable(
//            animation = tween(120, easing = FastOutSlowInEasing),
//            repeatMode = RepeatMode.Reverse
//        )
//    )
//
//    Box(
//        modifier = Modifier.fillMaxSize().background(Color.Black),
//        contentAlignment = Alignment.Center
//    ) {
//        Column(horizontalAlignment = Alignment.CenterHorizontally) {
//            Image(
//                painter = painterResource(id = R.drawable.darkcomm),
//                contentDescription = "DarkComm Logo",
//                modifier = Modifier
//                    .offset(glitchOffsetX.dp, glitchOffsetY.dp)
//                    .size(400.dp) // Adjust size as needed
//            )
//
//            HackerMatrixEffect()
//        }
//    }
//}
//
//@Composable
//fun HackerMatrixEffect() {
//    val infiniteTransition = rememberInfiniteTransition()
//    val randomChars = List(100) { (33 + Random.nextInt(94)).toChar() }.joinToString("")
//
//    val alphaAnimation by infiniteTransition.animateFloat(
//        initialValue = 0.3f, targetValue = 1f,
//        animationSpec = infiniteRepeatable(
//            animation = tween(1000, easing = LinearEasing),
//            repeatMode = RepeatMode.Reverse
//        )
//    )
//
//    Text(
//        text = randomChars,
//        fontSize = 18.sp,
//        color = Color.Green.copy(alpha = alphaAnimation),
//        modifier = Modifier.padding(top = 10.dp)
//    )
//}
//
//@Preview(showBackground = true)
//@Composable
//fun SplashScreenPreview() {
//    SplashScreen(navController = rememberNavController())
//}
