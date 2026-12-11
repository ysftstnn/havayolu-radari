plugins { id("com.android.application") }

val ksPath = System.getenv("RADAR_KEYSTORE")

android {
    namespace = "com.havayolu.radar"
    compileSdk = 35
    defaultConfig {
        applicationId = "com.havayolu.radar"
        minSdk = 24
        targetSdk = 34
        versionCode = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
        versionName = "1." + (System.getenv("GITHUB_RUN_NUMBER") ?: "0")
    }
    signingConfigs {
        create("release") {
            if (ksPath != null) {
                storeFile = file(ksPath)
                storePassword = System.getenv("RADAR_KS_PASS")
                keyAlias = "radar"
                keyPassword = System.getenv("RADAR_KS_PASS")
            }
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            signingConfig = if (ksPath != null) signingConfigs.getByName("release") else signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
