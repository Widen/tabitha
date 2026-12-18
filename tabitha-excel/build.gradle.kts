plugins {
    `java-library`
    alias(libs.plugins.maven.publish)
}

description = "Tabitha plugins for Excel formats."

dependencies {
    api(project(":tabitha-core"))
    api(libs.poi)

    implementation(libs.poi.ooxml)
    implementation(libs.poi.ooxml.schemas)
    implementation(libs.slf4j.api)
}
