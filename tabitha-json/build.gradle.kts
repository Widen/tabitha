plugins {
    `java-library`
    alias(libs.plugins.maven.publish)
}

description = "Tabitha plugins for line-separated JSON."

dependencies {
    api(project(":tabitha-core"))
    implementation(libs.gson)
}
