import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.findByType

class ComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

            // Set compose = true on whichever android extension is present
            pluginManager.withPlugin("com.android.application") {
                extensions.findByType<ApplicationExtension>()?.apply {
                    buildFeatures.compose = true
                }
            }
            pluginManager.withPlugin("com.android.library") {
                extensions.findByType<LibraryExtension>()?.apply {
                    buildFeatures.compose = true
                }
            }
        }
    }
}
