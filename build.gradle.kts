plugins {
    id("com.android.application")
}

android {
    namespace = "com.murugesan.twa"
    compileSdk = 35

    defaultConfig {
        minSdk = 24
        targetSdk = 35
        versionCode = 2648
        versionName = "26.48"
    }

    val keystoreFilePath = System.getenv("ANDROID_KEYSTORE_PATH")
    val hasReleaseKeystore = !keystoreFilePath.isNullOrBlank() && file(keystoreFilePath).exists()

    signingConfigs {
        if (hasReleaseKeystore) {
            create("release") {
                storeFile = file(keystoreFilePath!!)
                storePassword = System.getenv("ANDROID_KEYSTORE_PASSWORD") ?: ""
                keyAlias = System.getenv("ANDROID_KEY_ALIAS") ?: ""
                keyPassword = System.getenv("ANDROID_KEY_PASSWORD") ?: ""
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            if (hasReleaseKeystore) {
                signingConfig = signingConfigs.getByName("release")
            }
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            isMinifyEnabled = false
        }
    }

    flavorDimensions += "edition"

    val twaAssetStatements = """[{"relation":["delegate_permission/common.handle_all_urls"],"target":{"namespace":"web","site":"https://karan812291-witch.github.io"}}]"""

    productFlavors {
        create("mainFriend") {
            dimension = "edition"
            applicationId = "com.murugesan.jodhidam.friend"
            resValue("string", "app_name", "MJ ASTRO PRO")
            resValue("string", "launch_url", "https://karan812291-witch.github.io/Murugesan-jodhidam-/index.html")
            resValue("string", "host_name", "karan812291-witch.github.io")
            resValue("string", "path_prefix", "/Murugesan-jodhidam-")
            resValue("color", "colorPrimary", "#6b0f22")
            resValue("color", "colorPrimaryDark", "#2e050d")
            resValue("color", "navigationColor", "#2e050d")
            resValue("color", "navigationColorDark", "#2e050d")
            resValue("color", "backgroundColor", "#2a040b")
            resValue("string", "asset_statements", twaAssetStatements)
        }

        create("mainMaster") {
            dimension = "edition"
            applicationId = "com.murugesan.jodhidam.master"
            resValue("string", "app_name", "MAIN MASTER")
            resValue("string", "launch_url", "https://karan812291-witch.github.io/Murugesan-jodhidam-/master.html")
            resValue("string", "host_name", "karan812291-witch.github.io")
            resValue("string", "path_prefix", "/Murugesan-jodhidam-/master.html")
            resValue("color", "colorPrimary", "#3b0711")
            resValue("color", "colorPrimaryDark", "#2a040b")
            resValue("color", "navigationColor", "#2a040b")
            resValue("color", "navigationColorDark", "#2a040b")
            resValue("color", "backgroundColor", "#2a040b")
            resValue("string", "asset_statements", twaAssetStatements)
        }

        create("kaiFriend") {
            dimension = "edition"
            applicationId = "com.murugesan.kaikanakku.friend"
            resValue("string", "app_name", "MJ ASTRO")
            resValue("string", "launch_url", "https://karan812291-witch.github.io/Murugesan-jodhidam-manual-calculation-/index.html")
            resValue("string", "host_name", "karan812291-witch.github.io")
            resValue("string", "path_prefix", "/Murugesan-jodhidam-manual-calculation-")
            resValue("color", "colorPrimary", "#0f172a")
            resValue("color", "colorPrimaryDark", "#091224")
            resValue("color", "navigationColor", "#091224")
            resValue("color", "navigationColorDark", "#091224")
            resValue("color", "backgroundColor", "#091224")
            resValue("string", "asset_statements", twaAssetStatements)
        }

        create("kaiMaster") {
            dimension = "edition"
            applicationId = "com.murugesan.kaikanakku.master"
            resValue("string", "app_name", "MANUAL MASTER")
            resValue("string", "launch_url", "https://karan812291-witch.github.io/Murugesan-jodhidam-manual-calculation-/master.html")
            resValue("string", "host_name", "karan812291-witch.github.io")
            resValue("string", "path_prefix", "/Murugesan-jodhidam-manual-calculation-/master.html")
            resValue("color", "colorPrimary", "#13294b")
            resValue("color", "colorPrimaryDark", "#091224")
            resValue("color", "navigationColor", "#091224")
            resValue("color", "navigationColorDark", "#091224")
            resValue("color", "backgroundColor", "#091224")
            resValue("string", "asset_statements", twaAssetStatements)
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("com.google.androidbrowserhelper:androidbrowserhelper:2.5.0")
    implementation("androidx.browser:browser:1.8.0")
}
