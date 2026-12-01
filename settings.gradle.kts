plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.9.0"
}

rootProject.name = "cherriesweight"

include("leavesweight-core", "paperweight-lib", "leavesweight-userdev")

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
