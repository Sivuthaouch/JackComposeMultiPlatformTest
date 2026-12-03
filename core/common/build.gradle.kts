import org.gradle.kotlin.dsl.android

plugins {
    alias(libs.plugins.core.kotlinMultiplatform)
    alias(libs.plugins.core.composeMultiplatform)
}
kotlin {
    android {
        namespace = "com.core.common"
    }
    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)
                // Add KMP dependencies here
            }
        }

        commonTest {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }
    }
}