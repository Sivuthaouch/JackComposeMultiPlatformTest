plugins {
    alias(libs.plugins.core.kotlinMultiplatform)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    android {
        namespace = "com.core.data"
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
                implementation(libs.koin.core)
                implementation(libs.kotlinx.serialization.json)
                implementation(projects.core.network)
                implementation(projects.core.datastore)
            }
        }
        androidMain {
            dependencies {

            }
        }
    }
}