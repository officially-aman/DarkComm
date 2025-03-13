plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("kotlin-kapt")
}

android {
    namespace = "com.aman.darkcomm"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.aman.darkcomm"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        ndk {
            abiFilters += listOf("armeabi-v7a", "arm64-v8a", "x86", "x86_64")
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
    buildFeatures {
        compose = true
    }

    packaging {
        resources.excludes.add("META-INF/AL2.0")
        resources.excludes.add("META-INF/LGPL2.1")
        jniLibs.useLegacyPackaging = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)

//    implementation ("androidx.navigation:navigation-compose:2.8.8")
//
//    implementation ("androidx.navigation:navigation-compose:2.8.8")
//
//    // Encryption (libsodium for secure key exchange)
//    implementation(libs.lazysodium.android)
//
//    // Secure Local Database (Room + SQLCipher)
//    implementation(libs.androidx.room.runtime)
//    implementation(libs.androidx.room.ktx)
//    kapt(libs.androidx.room.compiler)
//    implementation("net.zetetic:android-database-sqlcipher:4.5.3")
//
//    // WebRTC for P2P Messaging
////    implementation("com.infobip:google-webrtc:1.0.0035529")
////    implementation("org.webrtc:google-webrtc:1.0.32006")
//    implementation(files("libs/libwebrtc-123.0.0.aar"))
////    implementation("org.webrtc:google-webrtc:1.0.32006")
//
//
//    // File Picker (SAF - Storage Access Framework)
//    implementation(libs.androidx.documentfile)
//
//    // QR Code Alternative (Optional)
//    implementation(libs.core)
//
//    // Libsodium
//    implementation("com.goterl:lazysodium-android:5.0.2")
//    // Java Native Access (JNA) - Required for LazySodium to work
//    implementation("net.java.dev.jna:jna:5.14.0")
//    implementation("net.java.dev.jna:jna-platform:5.14.0")
//
//    implementation ("org.apache.commons:commons-io:1.3.2")
//
//    implementation("com.google.crypto.tink:tink-android:1.9.0")
    // Navigation
    implementation("androidx.navigation:navigation-compose:2.8.8")

    // Secure Local Database (Room + SQLCipher)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    kapt(libs.androidx.room.compiler)
    implementation("net.zetetic:android-database-sqlcipher:4.5.3")

    // WebRTC for P2P Messaging
    implementation(files("libs/libwebrtc-123.0.0.aar"))

    // File Picker (SAF - Storage Access Framework)
    implementation(libs.androidx.documentfile)

    // QR Code Alternative (Optional)
    implementation(libs.core)

    // Encryption (Tink instead of Libsodium)
    implementation("com.google.crypto.tink:tink-android:1.9.0")

    // Apache Commons IO
    implementation("org.apache.commons:commons-io:1.3.2")
    implementation(platform("androidx.compose:compose-bom:2023.08.00"))
    implementation("androidx.compose.material:material-icons-extended")

}