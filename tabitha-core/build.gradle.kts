plugins {
    `java-library`
    alias(libs.plugins.maven.publish)
}

description = "Tabular data reading, writing, and processing library."

dependencies {
    api(libs.classindex)
    api(libs.commons.collections4)
    api(libs.commons.io)
    api(libs.commons.lang3)
    api(libs.rxjava)
    api(libs.slf4j.api)
    api(libs.tika.core)

    testImplementation(project(":tabitha-delimited"))
    testImplementation(project(":tabitha-excel"))
}
