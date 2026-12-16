plugins {
    id("pulse.android.library")
}

android {
    namespace = "com.kai.pulse.feature.lab"
}

dependencies {
    implementation(project(":designsystem"))
}