package com.core.plugin

import com.android.build.api.dsl.KotlinMultiplatformAndroidLibraryTarget
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

internal fun Project.configureKotlinAndroid(
    extension: KotlinMultiplatformExtension
) = extension.apply {
    androidLibrary {
        compileSdk = libs.findVersion("android.compileSdk").get().requiredVersion.toInt()
        minSdk = libs.findVersion("android.minSdk").get().requiredVersion.toInt()
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
        packaging {
            resources {
                excludes += "/META-INF/{AL2.0,LGPL2.1}"
            }
        }
    }
}

internal fun KotlinMultiplatformExtension.androidLibrary(
    block: KotlinMultiplatformAndroidLibraryTarget.() -> Unit
) {
    configure<KotlinMultiplatformAndroidLibraryTarget>(block)
}