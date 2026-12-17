plugins {
    `kotlin-dsl`
    `java-gradle-plugin`
}

dependencies {
    implementation(libs.gradle)
    implementation("org.jetbrains.kotlin:kotlin-serialization:${libs.versions.kotlin.get()}")
    implementation(
        "org.jetbrains.kotlin.plugin.compose:" +
                "org.jetbrains.kotlin.plugin.compose.gradle.plugin:" +
                libs.versions.kotlin.get()
    )
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "pulse.android.application"
            implementationClass = "PulseAndroidApplicationPlugin"
        }
        register("androidLibrary") {
            id = "pulse.android.library"
            implementationClass = "PulseAndroidLibraryPlugin"
        }
        register("androidLibraryApi") {
            id = "pulse.android.library.api"
            implementationClass = "PulseAndroidLibraryApiPlugin"
        }
        register("androidLibraryImpl") {
            id = "pulse.android.library.impl"
            implementationClass = "PulseAndroidLibraryImplPlugin"
        }
    }
}
