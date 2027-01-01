import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.kotlin.parcelize)
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
    alias(libs.plugins.google.services)
    alias(libs.plugins.crashlytics)
}

// QuizAPI key comes from the QUIZ_API_KEY environment variable (CI) or local.properties (local).
// It is never committed. Without it the app builds, but tech categories get HTTP 401.
val quizApiKey: String = System.getenv("QUIZ_API_KEY")
    ?: Properties().apply {
        rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use { load(it) }
    }.getProperty("QUIZ_API_KEY")
    ?: ""

android {
    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt()) {
            minorApiLevel = 1
        }
    }
    namespace = "com.earth.testomania"
    defaultConfig {
        applicationId = "com.earth.testomania"
        minSdk = libs.versions.minSdk.get().toInt()
        targetSdk = libs.versions.targetSdk.get().toInt()
        versionCode = libs.versions.versionCode.get().toInt()
        versionName = libs.versions.versionName.get()

        buildConfigField("String", "QUIZ_API_KEY", "\"$quizApiKey\"")

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }

    signingConfigs {
        create("release") {
            keyAlias = System.getenv("KEYSTORE_ALIAS")
            keyPassword = System.getenv("KEYSTORE_PRIVATE_KEY")
            storeFile = file("../keystore.jks")
            storePassword = System.getenv("KEYSTORE_PASSWORD")
        }
    }

    buildTypes {
        debug {
            extra.apply {
                set("enableCrashlytics", false)
                set("alwaysUpdateBuildId", false)
                set("enableCrashlytics", false)
            }
        }
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            signingConfig = signingConfigs.getByName("release")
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
    buildFeatures {
        buildConfig = true
        compose = true
    }
    packaging {
        resources {
            excludes += ("/META-INF/{AL2.0,LGPL2.1}")
        }
    }
    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

dependencies {

    implementation(platform(libs.androidx.compose.bom))
    implementation(platform(libs.firebase.analytics))
    implementation(libs.bundles.androidx)
    implementation(libs.bundles.kiwi)
    implementation(libs.bundles.google)
    implementation(libs.coil)
    implementation(libs.bundles.firebase)
    implementation(libs.bundles.androidx.compose)
    implementation(libs.bundles.retrofit)
    implementation(libs.bundles.moshi)
    implementation(libs.bundles.coroutines)
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)

    implementation(libs.firebase.analytics.ktx)

    testImplementation(libs.bundles.test)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.bundles.android.test)
    debugImplementation(libs.bundles.debug.tools)

    ksp(libs.moshi.codegen)
    ksp(libs.room.compiler)
    ksp(libs.google.hilt.androidCompiler)
    kspTest(libs.google.hilt.androidCompiler)
    ksp(libs.google.hilt.compiler)
    ksp(libs.raamcosta.destinations.ksp)
}

tasks.register("version") {
    doLast {
        println("versionName: " + android.defaultConfig.versionName)
    }
}
