plugins {
    `java-library`
    alias(libs.plugins.maven.publish)
}

description = "Tabitha plugins for delimiter-based formats."

dependencies {
    api(project(":tabitha-core"))
    implementation(libs.opencsv)
}
