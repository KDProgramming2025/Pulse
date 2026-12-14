plugins {
    id("pulse.android.library")
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.kai.pulse.designsystem"
}

dependencies {
    api(libs.haze)
    implementation(libs.haze.glass)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core)
    implementation(libs.androidx.ui.graphics)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
