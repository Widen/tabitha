plugins {
    `java-library`
    alias(libs.plugins.maven.publish)
}

description = "Tabular data reading, writing, and processing library."

dependencies {
    api(libs.classindex)
    api(libs.commons.lang3)
    api(libs.rxjava)

    implementation(libs.commons.collections4)
    implementation(libs.slf4j.api)
    implementation(libs.tika.core)

    testImplementation(project(":tabitha-delimited"))
    testImplementation(project(":tabitha-excel"))
}
