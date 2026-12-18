plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.hilt)

}

android {
    namespace = "com.rutvik.docscanner"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.rutvik.docscanner"
        minSdk = 24
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation(libs.activity.ktx)
    implementation(libs.appcompat)
    implementation(libs.constraintlayout)
    implementation(libs.material)
    testImplementation(libs.junit)
    // Dragger hlt
    implementation(libs.hilt.android)
    annotationProcessor(libs.hilt.compiler)

    // RxJava 3 & RxAndroid
    implementation(libs.rxjava)
    implementation(libs.rxandroid)
    androidTestImplementation(libs.espresso.core)
    androidTestImplementation(libs.ext.junit)
}