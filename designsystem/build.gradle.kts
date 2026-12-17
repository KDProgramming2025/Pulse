plugins {
    id("pulse.android.library")
}

android {
    namespace = "com.kai.pulse.designsystem"
}

dependencies {
    api(libs.haze)
    implementation(libs.haze.glass)
}
