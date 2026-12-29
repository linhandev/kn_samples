plugins {
    kotlin("multiplatform") version "2.5.0"
    id("io.insert-koin.compiler.plugin") version "1.3.0-Beta1"
}

kotlin {
    linuxX64 {
        binaries.sharedLib {
            baseName = "koinrepro"
        }
    }
    sourceSets {
        commonMain.dependencies {
            implementation("io.insert-koin:koin-core:4.2.2")
            implementation("io.insert-koin:koin-annotations:4.2.2")
            implementation("androidx.datastore:datastore-core:1.3.0")
            implementation("androidx.datastore:datastore-preferences-core:1.3.0")
        }
    }
}
