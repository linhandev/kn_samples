plugins {
    kotlin("multiplatform") version "2.5.0"
}

kotlin {
    linuxX64 {
        binaries.sharedLib {
            baseName = "ktorrepro"
            export("io.ktor:ktor-server-core:3.6.3")
        }
    }
    macosArm64 {
        binaries.framework {
            baseName = "KtorRepro"
            export("io.ktor:ktor-server-core:3.6.3")
        }
    }
    sourceSets {
        commonMain.dependencies {
            api("io.ktor:ktor-server-core:3.6.3")
        }
    }
}
