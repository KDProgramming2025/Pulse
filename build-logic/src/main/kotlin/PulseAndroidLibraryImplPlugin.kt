import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType

class PulseAndroidLibraryImplPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        target.pluginManager.apply("pulse.android.library")

        val libs = target.extensions
            .getByType<VersionCatalogsExtension>()
            .named("libs")

        target.dependencies.add(
            "api",
            libs.findLibrary("androidx-navigation3-runtime").get()
        )
    }
}
