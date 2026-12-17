import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType

class PulseAndroidLibraryApiPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.pluginManager.apply("com.android.library")
        target.pluginManager.apply("org.jetbrains.kotlin.plugin.serialization")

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

        target.dependencies.add(
            "testImplementation",
            libs.findLibrary("junit").get()
        )

        target.dependencies.add(
            "api",
            libs.findLibrary("androidx-navigation3-runtime").get()
        )
        target.dependencies.add(
            "api",
            libs.findLibrary("kotlinx-serialization-core").get()
        )
    }
}
