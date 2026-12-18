plugins {
    // Downloads a JDK the build's toolchains ask for when none is installed.
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

rootProject.name = "tabitha"

include("examples")
include("tabitha-core")
include("tabitha-delimited")
include("tabitha-excel")
include("tabitha-json")
include("tabitha-runner")
