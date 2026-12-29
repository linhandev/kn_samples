plugins {
    kotlin("jvm")
}

dependencies {
    compileOnly("org.jetbrains.kotlin:kotlin-compiler-embeddable:2.5.0")
}

kotlin {
    jvmToolchain(21)
}

tasks.jar {
    archiveFileName.set("irprobe-plugin.jar")
    destinationDirectory.set(rootProject.layout.buildDirectory.dir("probe-plugin"))
}
