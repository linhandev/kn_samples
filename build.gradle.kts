import org.jetbrains.kotlin.gradle.tasks.KotlinNativeCompile

plugins {
    kotlin("multiplatform") version "2.5.0"
    kotlin("jvm") version "2.5.0" apply false
}

val probeMode = providers.gradleProperty("probeMode").orElse("raw")

kotlin {
    linuxX64 {
        binaries.sharedLib {
            baseName = "probe"
        }
    }
    macosArm64 {
        binaries.framework {
            baseName = "Probe"
        }
    }
}

tasks.withType<KotlinNativeCompile>().configureEach {
    dependsOn(":irprobe-plugin:jar")
    compilerOptions.freeCompilerArgs.addAll(
        "-Xplugin=${rootProject.layout.buildDirectory.file("probe-plugin/irprobe-plugin.jar").get().asFile.absolutePath}",
        "-P",
        "plugin:probe:mode=${probeMode.get()}"
    )
}
