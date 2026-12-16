@file:Suppress("unused")

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType

class PulseAndroidLibraryPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.pluginManager.apply("com.android.library")
        target.pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")
        target.pluginManager.apply("org.jetbrains.kotlin.plugin.compose")
        target.extensions.configure<LibraryExtension> {
            compileSdk {
                version = release(37) {
                    minorApiLevel = 2
                }
            }

            defaultConfig {
                minSdk = 26
            }
        }

        val libs = target.extensions
            .getByType<VersionCatalogsExtension>()
            .named("libs")

        val junit = libs.findLibrary("junit").get()

        target.dependencies.add(
            "testImplementation",
            junit
        )

        target.addNavigationDependencies(libs)
        target.addComposeDependencies(libs)
        target.addInstrumentedTestDependencies(libs)
    }
}
