plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "mx.wixarika.teclado"
    compileSdk = 35

    defaultConfig {
        applicationId = "mx.wixarika.teclado"
        minSdk = 23
        targetSdk = 34
        versionCode = 8
        versionName = "8.0"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}
