plugins {
    kotlin("multiplatform") version "2.5.0"
    id("dev.zacsweers.metro") version "1.6.1"
}

kotlin {
    linuxX64 {
        binaries.sharedLib {
            baseName = "metrorepro"
        }
    }
}

metro {
    enableDerivedBindings.set(true)
}
