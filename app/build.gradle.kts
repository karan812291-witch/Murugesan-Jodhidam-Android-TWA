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

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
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

    productFlavors {
        create("mainFriend") {
            dimension = "edition"
            applicationId = "com.murugesan.jodhidam.friend"
            resValue("string", "app_name", "முருகேசன் ஆப்")
            resValue("string", "launch_url", "https://karan812291-witch.github.io/Murugesan-jodhidam-/index.html")
            resValue("string", "host_name", "karan812291-witch.github.io")
            resValue("string", "path_prefix", "/Murugesan-jodhidam-")
            resValue("color", "colorPrimary", "#6b0f22")
            resValue("color", "colorPrimaryDark", "#2e050d")
            resValue("color", "navigationColor", "#2e050d")
            resValue("color", "navigationColorDark", "#2e050d")
            resValue("color", "backgroundColor", "#2a040b")
            resValue(
                "string",
                "asset_statements",
                """[{"relation":["delegate_permission/common.handle_all_urls"],"target":{"namespace":"android_app","package_name":"com.murugesan.jodhidam.friend","sha256_cert_fingerprints":["D2:E9:E9:A9:80:0C:85:B3:CA:AD:E8:8A:18:D9:F8:80:97:77:07:BB:C5:34:26:5F:3F:F9:87:FC:F2:3C:0C:DF","35:58:9A:4F:33:40:D7:7C:D9:54:24:E1:E5:E9:F9:6D:72:9C:12:D8:F0:D5:05:37:4F:E8:DF:C9:4B:D5:49:E4"]}}]"""
            )
        }

        create("mainMaster") {
            dimension = "edition"
            applicationId = "com.murugesan.jodhidam.master"
            resValue("string", "app_name", "முருகேசன் Master")
            resValue("string", "launch_url", "https://karan812291-witch.github.io/Murugesan-jodhidam-/master.html")
            resValue("string", "host_name", "karan812291-witch.github.io")
            resValue("string", "path_prefix", "/Murugesan-jodhidam-/master.html")
            resValue("color", "colorPrimary", "#3b0711")
            resValue("color", "colorPrimaryDark", "#2a040b")
            resValue("color", "navigationColor", "#2a040b")
            resValue("color", "navigationColorDark", "#2a040b")
            resValue("color", "backgroundColor", "#2a040b")
            resValue(
                "string",
                "asset_statements",
                """[{"relation":["delegate_permission/common.handle_all_urls"],"target":{"namespace":"android_app","package_name":"com.murugesan.jodhidam.master","sha256_cert_fingerprints":["33:EA:24:FC:92:A1:1A:4D:91:53:38:06:75:17:8C:65:61:BE:2A:A2:C1:0D:33:D6:E1:BF:CB:BE:36:2B:45:DD"]}}]"""
            )
        }

        create("kaiFriend") {
            dimension = "edition"
            applicationId = "com.murugesan.kaikanakku.friend"
            resValue("string", "app_name", "கைக்கணக்கு ஆப்")
            resValue("string", "launch_url", "https://karan812291-witch.github.io/Murugesan-jodhidam-manual-calculation-/index.html")
            resValue("string", "host_name", "karan812291-witch.github.io")
            resValue("string", "path_prefix", "/Murugesan-jodhidam-manual-calculation-")
            resValue("color", "colorPrimary", "#0f172a")
            resValue("color", "colorPrimaryDark", "#091224")
            resValue("color", "navigationColor", "#091224")
            resValue("color", "navigationColorDark", "#091224")
            resValue("color", "backgroundColor", "#091224")
            resValue(
                "string",
                "asset_statements",
                """[{"relation":["delegate_permission/common.handle_all_urls"],"target":{"namespace":"android_app","package_name":"com.murugesan.kaikanakku.friend","sha256_cert_fingerprints":["D1:24:FF:07:AD:8A:21:53:38:B9:75:B1:95:39:67:E0:A0:6A:6A:4A:34:24:92:42:44:AB:93:0F:7B:27:D9:09"]}}]"""
            )
        }

        create("kaiMaster") {
            dimension = "edition"
            applicationId = "com.murugesan.kaikanakku.master"
            resValue("string", "app_name", "கைக்கணக்கு Master")
            resValue("string", "launch_url", "https://karan812291-witch.github.io/Murugesan-jodhidam-manual-calculation-/master.html")
            resValue("string", "host_name", "karan812291-witch.github.io")
            resValue("string", "path_prefix", "/Murugesan-jodhidam-manual-calculation-/master.html")
            resValue("color", "colorPrimary", "#13294b")
            resValue("color", "colorPrimaryDark", "#091224")
            resValue("color", "navigationColor", "#091224")
            resValue("color", "navigationColorDark", "#091224")
            resValue("color", "backgroundColor", "#091224")
            resValue(
                "string",
                "asset_statements",
                """[{"relation":["delegate_permission/common.handle_all_urls"],"target":{"namespace":"android_app","package_name":"com.murugesan.kaikanakku.master","sha256_cert_fingerprints":["AF:BA:1D:1E:88:F0:05:FD:6F:1B:4E:3F:33:D1:49:2A:38:B7:A5:CC:67:50:B2:88:57:11:DE:11:23:98:8A:2C"]}}]"""
            )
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
