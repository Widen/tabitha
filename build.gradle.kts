import com.vanniktech.maven.publish.MavenPublishBaseExtension

plugins {
    alias(libs.plugins.maven.publish) apply false
    alias(libs.plugins.shadow) apply false
}

val repoUrl = "https://github.com/Widen/tabitha"

// Inside subprojects {}, the libs accessor would look up the subproject's catalog extension.
val catalog = libs

subprojects {
    // The tests are Spock specifications, written in Groovy.
    apply(plugin = "groovy")

    configure<JavaPluginExtension> {
        toolchain {
            languageVersion = JavaLanguageVersion.of(8)
        }
    }

    dependencies {
        "compileOnly"(catalog.lombok)
        "annotationProcessor"(catalog.lombok)

        // Generates the index that PluginRegistry reads to find plugins.
        "compileOnly"(catalog.classindex)
        "annotationProcessor"(catalog.classindex)

        "testImplementation"(catalog.cglib.nodep)
        "testImplementation"(catalog.groovy.all)
        "testImplementation"(catalog.objenesis)
        "testImplementation"(catalog.slf4j.simple)
        "testImplementation"(catalog.spock.core)
    }

    // The Java 8 compiler and javadoc read sources in the machine's default encoding unless told otherwise.
    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
    }

    tasks.withType<Javadoc>().configureEach {
        (options as StandardJavadocDocletOptions).apply {
            encoding = "UTF-8"
            docEncoding = "UTF-8"
            charSet = "UTF-8"
        }
    }

    // Spock 1.1 runs on JUnit 4.
    tasks.withType<Test>().configureEach {
        useJUnit()
    }

    // A module that applies the plugin publishes to Maven Central, with sources and Javadoc JARs.
    plugins.withId("com.vanniktech.maven.publish") {
        configure<MavenPublishBaseExtension> {
            // Uploads a deployment that a maintainer publishes on the Central Portal.
            publishToMavenCentral()
            // Signing is required for release versions and skipped for snapshots without a key.
            signAllPublications()

            pom {
                name = project.name
                description = provider { project.description }
                url = repoUrl
                licenses {
                    license {
                        name = "The MIT License"
                        url = "https://opensource.org/licenses/MIT"
                        distribution = "repo"
                    }
                }
                organization {
                    name = "Widen Enterprises, Inc"
                    url = "https://www.widen.com"
                }
                developers {
                    developer {
                        id = "scoakley"
                        name = "Stephen Coakley"
                        email = "scoakley@widen.com"
                    }
                    developer {
                        id = "uriahcarpenter"
                        name = "Uriah Carpenter"
                        email = "uriah@widen.com"
                    }
                }
                scm {
                    url = repoUrl
                    connection = "scm:git:$repoUrl.git"
                    developerConnection = "scm:git:ssh://git@github.com/Widen/tabitha.git"
                }
            }
        }
    }
}
