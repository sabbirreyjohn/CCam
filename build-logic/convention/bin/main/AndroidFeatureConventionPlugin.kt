import org.gradle.api.Plugin
import org.gradle.api.Project

class AndroidFeatureConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("ccam.android.library")
            pluginManager.apply("ccam.android.compose")
            pluginManager.apply("ccam.android.hilt")
        }
    }
}
