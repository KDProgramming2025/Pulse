plugins {
    id("pulse.android.library.impl")
}

android {
    namespace = "com.kai.pulse.feature.lab.impl"
}

dependencies {
    implementation(project(":feature:lab:api"))
}