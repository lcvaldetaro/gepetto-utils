plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.library)
    alias(libs.plugins.compose)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.maven.publish)
    alias(libs.plugins.nmcp)
}

android {
    namespace = "club.gepetto"
    compileSdk {
        version = release(libs.versions.compileSdk.get().toInt()) {
            minorApiLevel = libs.versions.compileSdkMinor.get().toInt()
        }
    }
    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()
        consumerProguardFiles("consumer-rules.pro")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    testOptions {
        unitTests {
            isIncludeAndroidResources = true
        }
    }
    externalNativeBuild {
        cmake {
            path("CMakeLists.txt")
        }
    }
}

androidComponents {
    beforeVariants { variantBuilder ->
        (variantBuilder as? com.android.build.api.variant.HasUnitTestBuilder)?.enableUnitTest = true
    }
}

compose {
    resources {
        packageOfResClass = "club.gepetto.composeutils"
        publicResClass = true
    }
}

kotlin {
    applyDefaultHierarchyTemplate()

    androidTarget {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
            freeCompilerArgs.addAll(
                "-opt-in=androidx.compose.ui.ExperimentalComposeUiApi",
                "-opt-in=androidx.compose.animation.ExperimentalSharedTransitionApi",
                "-opt-in=androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi",
                "-opt-in=androidx.compose.material3.ExperimentalMaterial3Api"
            )
        }
    }
    jvm("desktop") {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21)
            freeCompilerArgs.addAll(
                "-opt-in=androidx.compose.ui.ExperimentalComposeUiApi",
                "-opt-in=androidx.compose.animation.ExperimentalSharedTransitionApi",
                "-opt-in=androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi",
                "-opt-in=androidx.compose.material3.ExperimentalMaterial3Api"
            )
        }
    }
    @OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)
    wasmJs {
        browser()
    }

    // === iOS Targets ===
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(libs.circum)
                implementation(compose.runtime)
                implementation(compose.foundation)
                implementation(compose.material3)
                implementation(compose.ui)
                implementation(compose.components.resources)
                implementation(libs.androidx.lifecycle.viewmodel)
                implementation(libs.kotlinx.serialization.json)
                
                // Adaptive layout
                api(libs.adaptive)
                api(libs.adaptive.layout)
                api(libs.adaptive.navigation)
                api(libs.compose.material3.adaptive.navigation.suite)
                
                // Navigation3
                implementation(libs.androidx.navigation3.runtime)
                implementation(libs.androidx.navigation3.ui)
                implementation(libs.androidx.lifecycle.viewmodel.navigation3)
                
                // Coil 3 KMP
                implementation(libs.coil3.coil.compose)
                implementation(libs.coil.network.ktor3)
                
                // Ktor Client
                implementation(libs.ktor.client.core)
                
                // Okio
                implementation(libs.okio)
                
                // Koin
                implementation(libs.koin.core)
                implementation(libs.koin.compose)
                
                // Markdown Renderer
                implementation(libs.multiplatform.markdown.renderer)
                implementation(libs.multiplatform.markdown.renderer.m3)
            }
        }

        val commonTest by getting {
            dependencies {
                implementation(kotlin("test"))
            }
        }

        val androidMain by getting {
            dependencies {
                implementation(libs.androidx.core.ktx)
                implementation(libs.kotlinx.coroutines.android)
                implementation(libs.androidx.appcompat)
                compileOnly(libs.androidx.activity.compose)
            //    implementation(libs.timber)
                implementation(libs.okhttp)
                implementation(libs.squareup.retrofit2)
                implementation(libs.retrofit.converter)
                implementation(libs.zxing.core)
                api("com.journeyapps:zxing-android-embedded:${libs.versions.zxingAndroidEmbedded.get()}") { isTransitive = false }
                implementation(libs.androidx.window)
                implementation(libs.coil.compose)
                implementation(libs.accompanist.pager)
                implementation(libs.ktor.client.okhttp)
            }
        }

        val desktopMain by getting {
            dependencies {
                implementation(libs.ktor.client.okhttp)
            }
        }

        val desktopTest by getting {
            dependencies {
                implementation(compose.desktop.currentOs)
            }
        }

        named("iosMain") {
            dependencies {
                implementation(libs.ktor.client.darwin)
            }
        }
    }
}

// Put the license files into every published sources jar (META-INF/LICENSE, META-INF/NOTICE),
// so license scanners find them. Main jars stay unchanged, so apps that use the library
// get no new META-INF files to merge.
// Use org.gradle.jvm.tasks.Jar: the plain `Jar` name here is the subclass
// org.gradle.api.tasks.bundling.Jar, which the Kotlin and Android sources-jar tasks are not.
tasks.withType<org.gradle.jvm.tasks.Jar>().configureEach {
    if (name == "sourcesJar" || name.endsWith("SourcesJar")) {
        from(rootProject.file("LICENSE")) { into("META-INF") }
        from(rootProject.file("NOTICE")) { into("META-INF") }
    }
}

nmcp {
    publishAllPublicationsToCentralPortal {
        username.set(project.findProperty("nmcp.username") as? String ?: "")
        password.set(project.findProperty("nmcp.password") as? String ?: "")
    }
}
