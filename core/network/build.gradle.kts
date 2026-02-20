plugins {
    alias(libs.plugins.ccam.android.library)
    alias(libs.plugins.ccam.android.hilt)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.ccam.core.network"
}

dependencies {
    implementation(libs.retrofit)
    implementation(libs.retrofit.serialization)
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.kotlinx.coroutines.android)
}
