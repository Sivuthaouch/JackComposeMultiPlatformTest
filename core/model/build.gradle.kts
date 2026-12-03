plugins {
    alias(libs.plugins.core.kotlinMultiplatform)
}

kotlin {
    android {
        namespace = "com.core.model"
    }
    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlin.stdlib)
            }
        }
    }
}