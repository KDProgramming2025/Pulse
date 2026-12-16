plugins {
    id("pulse.android.library")
}

android {
    namespace = "com.kai.pulse.feature.profile"
}

dependencies {
    implementation(project(":designsystem"))
}