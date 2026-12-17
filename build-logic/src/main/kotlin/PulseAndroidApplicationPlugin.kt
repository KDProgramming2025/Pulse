@file:Suppress("unused")

import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType

class PulseAndroidApplicationPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.pluginManager.apply("com.android.application")
        target.extensions.configure<ApplicationExtension> {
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

        target.dependencies.add(
            "testImplementation",
            libs.findLibrary("junit").get()
        )

        target.addComposeDependencies(libs)
        target.addInstrumentedTestDependencies(libs)
    }
}

internal fun Project.addComposeDependencies(libs: VersionCatalog) {
    dependencies.add(
        "implementation",
        dependencies.platform(libs.findLibrary("androidx-compose-bom").get())
    )
    dependencies.add("implementation", libs.findLibrary("androidx-activity-compose").get())
    dependencies.add("implementation", libs.findLibrary("androidx-compose-material3").get())
    dependencies.add("implementation", libs.findLibrary("androidx-compose-ui").get())
    dependencies.add("implementation", libs.findLibrary("androidx-compose-ui-graphics").get())
    dependencies.add(
        "implementation",
        libs.findLibrary("androidx-compose-ui-tooling-preview").get()
    )
    dependencies.add("implementation", libs.findLibrary("androidx-core-ktx").get())
    dependencies.add(
        "implementation",
        libs.findLibrary("androidx-lifecycle-runtime-ktx").get()
    )
    dependencies.add("debugImplementation", libs.findLibrary("androidx-compose-ui-tooling").get())
}

internal fun Project.addInstrumentedTestDependencies(
    libs: VersionCatalog
) {
    val composeBom = libs.findLibrary("androidx-compose-bom").get()

    dependencies.add("androidTestImplementation", dependencies.platform(composeBom))
    dependencies.add("androidTestImplementation", libs.findLibrary("androidx-junit").get())
    dependencies.add("androidTestImplementation", libs.findLibrary("androidx-espresso-core").get())
    dependencies.add(
        "androidTestImplementation",
        libs.findLibrary("androidx-compose-ui-test-junit4").get()
    )
    dependencies.add(
        "debugImplementation",
        libs.findLibrary("androidx-compose-ui-test-manifest").get()
    )
}
