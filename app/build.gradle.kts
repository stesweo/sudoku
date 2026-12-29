plugins {
    id("com.android.application")
}

val signingVariables = listOf("SUDOKU_KEYSTORE", "SUDOKU_STORE_PASSWORD", "SUDOKU_KEY_ALIAS", "SUDOKU_KEY_PASSWORD")
val signingValues = signingVariables.associateWith { providers.environmentVariable(it).orNull }
val hasSigning = signingValues.values.all { !it.isNullOrBlank() }
require(signingValues.values.all { it.isNullOrBlank() } || hasSigning) {
    "Release signing requires all four SUDOKU signing environment variables."
}

android {
    namespace = "app.qinsudoku"
    compileSdk = 37

    defaultConfig {
        applicationId = "app.qinsudoku"
        minSdk = 23
        targetSdk = 37
        versionCode = (project.findProperty("versionCode") as String?)?.toInt() ?: 5
        versionName = (project.findProperty("versionName") as String?) ?: "0.2.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (hasSigning) {
            create("distribution") {
                storeFile = file(signingValues.getValue("SUDOKU_KEYSTORE")!!)
                storePassword = signingValues.getValue("SUDOKU_STORE_PASSWORD")
                keyAlias = signingValues.getValue("SUDOKU_KEY_ALIAS")
                keyPassword = signingValues.getValue("SUDOKU_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            if (hasSigning) signingConfig = signingConfigs.getByName("distribution")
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

}

dependencies {
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test:core:1.7.0")
    androidTestImplementation("androidx.test:rules:1.7.0")
    androidTestImplementation("androidx.test:runner:1.7.0")
    androidTestImplementation("androidx.test.ext:junit:1.3.0")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.7.0")
}
