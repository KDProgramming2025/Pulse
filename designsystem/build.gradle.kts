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
}
