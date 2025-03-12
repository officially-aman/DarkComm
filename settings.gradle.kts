pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }  // Needed for LazySodium
        maven { url = uri("https://maven.webrtc.org") }  // Add this for WebRTC
        maven { url = uri("https://oss.sonatype.org/content/repositories/snapshots/") }
        flatDir {
            dirs("app/libs")
        }
    }
}

rootProject.name = "DarkComm"
include(":app")
 