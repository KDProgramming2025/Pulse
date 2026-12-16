plugins {
    id("pulse.android.library")
}

android {
    namespace = "com.kai.pulse.feature.friends"
}

dependencies {
    implementation(project(":designsystem"))
}