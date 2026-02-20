plugins {
    alias(libs.plugins.ccam.android.library)
    alias(libs.plugins.ccam.android.hilt)
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.ccam.core.data"
}

dependencies {
    implementation(project(":core:domain"))
    implementation(project(":core:network"))

    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)

    implementation(libs.datastore.preferences)
    implementation(libs.workmanager.ktx)
    implementation(libs.hilt.work)
    ksp(libs.hilt.compiler)

    implementation(libs.kotlinx.coroutines.android)
}
