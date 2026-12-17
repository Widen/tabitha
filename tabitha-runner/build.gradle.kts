plugins {
    application
    alias(libs.plugins.shadow)
}

application {
    mainClass = "com.widen.tabitha.runner.Runner"
}

dependencies {
    implementation(project(":tabitha-core"))
    implementation(libs.groovy.all)
    implementation(libs.slf4j.simple)
}
