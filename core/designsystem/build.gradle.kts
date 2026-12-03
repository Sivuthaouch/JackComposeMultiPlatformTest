plugins {
    alias(libs.plugins.core.kotlinMultiplatform)
    alias(libs.plugins.core.composeMultiplatform)
}

kotlin {
    android {
        namespace = "com.core.designsystem"
        experimentalProperties["android.experimental.kmp.enableAndroidResources"] = true
    }
    sourceSets {
        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)
                implementation(libs.compose.ui.tooling.preview)
            }
        }
        androidMain {
            dependencies {
                implementation(libs.compose.ui.tooling)
                implementation(libs.androidx.activity.compose) // Add to support in android native
            }
        }
    }
}

compose.resources {
    publicResClass = true
    packageOfResClass = "com.core.designsystem.generated.resources"
    generateResClass = auto
}