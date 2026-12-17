plugins {
    id("pulse.android.library")
}

android {
    namespace = "com.kai.pulse.feature.friends.impl"
}

dependencies {
    implementation(project(":designsystem"))
    implementation(project(":feature:friends:api"))
}