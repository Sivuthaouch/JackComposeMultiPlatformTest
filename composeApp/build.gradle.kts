
plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.androidKotlinMultiplatformLibrary)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.core.featureMultiplatform)
    alias(libs.plugins.kotlin.serialization)
}

kotlin {
    android {
        namespace = "com.jack.multiplatform.shared"
        compileSdk { version = release(libs.versions.android.compileSdk.get().toInt()) }
        minSdk { version = release(libs.versions.android.minSdk.get().toInt()) }
    }
    jvmToolchain(17)

    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
            optimized = !debuggable
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.composeMaterialIconsExtended)
            implementation(libs.compose.ui)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.ui.tooling.preview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.jetbrains.navigation3.ui)
            implementation(libs.jetbrains.lifecycle.viewmodelNavigation3)
            implementation(libs.bundles.koin.common)
            implementation(libs.kotlinx.serialization.json)
            implementation(projects.core.designsystem)
            implementation(projects.core.data)
            implementation(projects.core.common)

            implementation(project(":core:designsystem"))

            // For Adaptive UI components
            api(libs.calf.ui)

            // For WebView
            implementation(libs.calf.webview)

            // For FilePicker
            implementation(libs.calf.file.picker)

            // For Permissions
            implementation(libs.calf.permissions.core)
            implementation(libs.calf.permissions.camera)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.ui.tooling)
}

