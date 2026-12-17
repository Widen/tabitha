plugins {
    `java-library`
    alias(libs.plugins.maven.publish)
}

description = "Tabitha plugins for Excel formats."

dependencies {
    api(project(":tabitha-core"))
    api(libs.poi)
    api(libs.poi.ooxml)
    api(libs.poi.ooxml.schemas)
}
