plugins {
    id("com.android.application")
}

android {
    namespace = "co.kr.koweld.csdpc"
    compileSdk = 34

    defaultConfig {
        applicationId = "co.kr.koweld.csdpc"
        minSdk = 26
        targetSdk = 34
        versionCode = 2
        versionName = "1.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
