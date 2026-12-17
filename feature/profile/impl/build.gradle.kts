plugins {
    id("pulse.android.library.impl")
}

android {
    namespace = "com.kai.pulse.feature.profile.impl"
}

dependencies {
    implementation(project(":feature:profile:api"))
}