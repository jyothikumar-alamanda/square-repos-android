import java.util.Properties
import java.io.FileInputStream

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt)
    id("kotlin-kapt")
}

android {
    namespace = "com.example.github_repos"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.github_repos"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    // Function to get GITHUB_TOKEN from various sources
    fun getGithubToken(): String {
        // 1. Check local.properties (standard for sensitive local keys)
        val localProperties = Properties()
        val localPropertiesFile = rootProject.file("local.properties")
        if (localPropertiesFile.exists()) {
            localProperties.load(FileInputStream(localPropertiesFile))
        }
        val tokenFromLocal = localProperties.getProperty("GITHUB_TOKEN")
        if (!tokenFromLocal.isNullOrEmpty()) return tokenFromLocal

        // 2. Check gradle.properties or command line -PGITHUB_TOKEN
        val tokenFromProject = project.findProperty("GITHUB_TOKEN")?.toString()
        if (!tokenFromProject.isNullOrEmpty()) return tokenFromProject

        // 3. Check System Environment Variable
        val tokenFromEnv = System.getenv("GITHUB_TOKEN")
        if (!tokenFromEnv.isNullOrEmpty()) return tokenFromEnv

        // 4. Default / Fallback (Not recommended for production)
        return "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"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // Use the token fetched from properties/env
            buildConfigField("String", "GITHUB_TOKEN", "\"${getGithubToken()}\"")
            
            // Note: In a real production app, you'd use a real signing config here
            signingConfig = signingConfigs.getByName("debug")
        }
        debug {
            // Use the same function or a default for debug
            buildConfigField("String", "GITHUB_TOKEN", "\"${getGithubToken()}\"")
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
        buildConfig = true
    }
    testOptions {
        unitTests.isReturnDefaultValues = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.material.icons.extended)

    // Retrofit
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)

    // Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)
    implementation(libs.hilt.navigation.compose)

    testImplementation(libs.junit)
    testImplementation(libs.mockk)
    testImplementation(libs.kotlinx.coroutines.test)
    
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}