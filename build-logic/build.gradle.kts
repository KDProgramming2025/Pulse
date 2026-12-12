plugins {
    `kotlin-dsl`
    `java-gradle-plugin`
}

dependencies {
    implementation(libs.gradle)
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
    }
}
