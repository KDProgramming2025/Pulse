plugins {
    id("pulse.android.library.impl")
}

android {
    namespace = "com.kai.pulse.feature.friends.impl"
}

dependencies {
    implementation(project(":feature:friends:api"))
    implementation(project(":designsystem"))
}