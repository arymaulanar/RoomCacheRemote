import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.JavaVersion
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinAndroidProjectExtension

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            with(pluginManager) {
                apply("com.android.application")
                apply("org.jetbrains.kotlin.android")
            }

            val libs = extensions.getByType<VersionCatalogsExtension>().named("libs")

            extensions.configure<ApplicationExtension> {
                compileSdk = libs.findVersion("app-compileSdk").get().toString().toInt()

                defaultConfig {
                    targetSdk = libs.findVersion("app-targetSdk").get().toString().toInt()
                    minSdk = libs.findVersion("app-minSdk").get().toString().toInt()

                    versionCode = libs.findVersion("app-versionCode").get().toString().toInt()
                    versionName = libs.findVersion("app-versionName").get().toString()
                }

                compileOptions {
                    sourceCompatibility = JavaVersion.VERSION_17
                    targetCompatibility = JavaVersion.VERSION_17
                }

                sourceSets {
                    getByName("main") {
                        java.srcDirs("src/main/kotlin")
                        kotlin.srcDirs("src/main/kotlin")
                    }
                    getByName("test") {
                        java.srcDirs("src/test/kotlin")
                        kotlin.srcDirs("src/test/kotlin")
                    }
                    getByName("androidTest") {
                        java.srcDirs("src/androidTest/kotlin")
                        kotlin.srcDirs("src/androidTest/kotlin")
                    }
                }

                buildTypes {
                    release {
                        isMinifyEnabled = false
                        proguardFiles(
                            getDefaultProguardFile("proguard-android-optimize.txt"),
                            "proguard-rules.pro"
                        )
                    }
                }
            }
            extensions.configure<KotlinAndroidProjectExtension> {
                compilerOptions {
                    jvmTarget.set(JvmTarget.JVM_17)
                }
            }
        }
    }
}
