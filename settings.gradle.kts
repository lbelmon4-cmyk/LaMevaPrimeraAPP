rootProject.name = "LaMevaPrimeraAPP"

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include(":shared")      // UI comuna (composables)
include(":androidApp")  // punt d'entrada Android
include(":desktopApp")  // punt d'entrada escriptori (JVM)
include(":webApp")      // punt d'entrada web (Kotlin/Wasm)
