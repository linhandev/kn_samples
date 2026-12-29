plugins {
    kotlin("multiplatform") version "2.5.0"
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0"
}

kotlin {
    linuxX64 {
        binaries.sharedLib {
            baseName = "cmprepro"
        }
    }
    macosArm64 {
        binaries.framework {
            baseName = "CmpRepro"
        }
    }
    sourceSets {
        commonMain.dependencies {
            implementation("org.jetbrains.compose.runtime:runtime:1.13.0")
        }
    }
}
