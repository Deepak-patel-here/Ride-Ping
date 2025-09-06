plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    id("kotlin-kapt")
    id("com.google.dagger.hilt.android")
    kotlin("plugin.serialization") version "2.2.0"
}

android {
    namespace = "com.deepakjetpackcompose.rideping"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.deepakjetpackcompose.rideping"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        compose = true
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    //hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.android.compiler)
    implementation(libs.androidx.hilt.navigation.compose)

    //coil
    implementation(libs.coil.compose)
    implementation(libs.coil.network.okhttp)

    //navigation
    implementation(libs.androidx.navigation.compose)
    implementation(libs.jetbrains.kotlinx.serialization.json)


    //ktor client
    implementation(libs.ktor.client.core)
    implementation(libs.ktor.client.android) // Ktor Client for Android
    implementation(libs.ktor.serialization.kotlinx.json) // JSON Serialization (for handling JSON responses)
    implementation(libs.jetbrains.kotlinx.serialization.json)
    implementation(libs.ktor.client.content.negotiation)// Content Negotiation (for automatic serialization)
    implementation(libs.ktor.client.logging)// Logging (for debugging API requests and responses)
    implementation(libs.slf4j.simple)// SLF4J Logger (for better logging support)

    //lottie animation
    implementation (libs.lottie.compose)

    //constraint layout
    implementation (libs.androidx.constraintlayout.compose)

    //swipe to refresh
    implementation(libs.accompanist.swiperefresh)

    //permission
    implementation(libs.accompanist.permissions.v0373)

}