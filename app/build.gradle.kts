import com.gradle.develocity.agent.gradle.test.ImportJUnitXmlReports
import com.gradle.develocity.agent.gradle.test.JUnitXmlDialect

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.android.legacy-kapt") version ("9.0.0-alpha03")
   // id("kotlin-kapt")

}
//
android.applicationVariants.all { d ->
    println("sss"+d.name)
    d.javaCompileProvider.get()

    true
  //project.tasks.named("compileDebugJavaWithJavac")

}

android {
    namespace = "com.example.myapplication"
    compileSdk {
        version = release(36)
    }
    dataBinding.isEnabled = true
    defaultConfig {
        applicationId = "com.example.myapplication"
        minSdk = 24
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        testInstrumentationRunnerArguments["annotation"] = "com.example.myapplication.RequiresPermissionTest"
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
}


afterEvaluate {
    ImportJUnitXmlReports.register(
        tasks,
        tasks.named("connectedDebugAndroidTest"),
        JUnitXmlDialect.ANDROID_CONNECTED
    )
}

//
//```
//<?xml version='1.0' encoding='UTF-8' ?>
//<testsuite tests="0" failures="0" errors="0" skipped="0" time="0.765" timestamp="2025-09-06T00:21:24" hostname="localhost">
//<properties>
//<property name="device" value="Pixel_3a_API_34(AVD) - 14" />
//<property name="flavor" value="" />
//<property name="project" value=":app" />
//</properties>
//</testsuite>
