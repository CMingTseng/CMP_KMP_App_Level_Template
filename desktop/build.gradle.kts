import org.jetbrains.compose.compose
import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm")
    id("org.jetbrains.compose")
//    alias(libs.plugins.jetbrains.compose)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.jetbrains.compose.hot.reload)
}

group = "idv.neo.app.level.template.desktop"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

//java {
//    toolchain {
//        languageVersion.set(JavaLanguageVersion.of(17))
//    }
//}

kotlin {
////   alias(libs.plugins.kotlin.multiplatform) or  kotlin("multiplatform")
//    jvm {
//        compilations.all {
//            kotlinOptions.jvmTarget = "17"
//        }
//        withJava()
//    }
//   alias(libs.plugins.kotlin.jvm) or  kotlin("jvm")
    jvmToolchain(17)
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17
    }

    sourceSets {
        //   alias(libs.plugins.kotlin.jvm) or  kotlin("jvm")
        val main by getting {
            dependencies {
                implementation(libs.kotlinx.coroutines.swing)
                implementation(project(":shared"))
            }
        }
//        //   alias(libs.plugins.kotlin.multiplatform) or  kotlin("multiplatform")
//        val jvmMain by getting {
//            dependencies {
//                implementation(compose.desktop.currentOs)
//                implementation(libs.kotlinx.coroutines.swing)
//               implementation(projects.shared)
//            }
//        }
//        //val jvmTest by getting
    }
}

//https://medium.com/@makeevrserg/compose-desktop-shadowjar-1cba3aba9a58
compose.desktop {
    application {
        mainClass = "idv.neo.app.level.template.desktop.MainKt"
        jvmArgs += listOf("--add-opens", "java.base/java.lang=ALL-UNNAMED")
        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "idv.neo.app.level.template.desktop"
//            description = ""
            packageVersion = "1.0.0"
            println("JMODS Folder: ${compose.desktop.application.javaHome}/jmods/java.base.jmod")
            includeAllModules = false
        }
    }
}
