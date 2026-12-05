plugins {
    java
    checkstyle
    jacoco
}

val libs = the<VersionCatalogsExtension>().named("libs")

fun version(alias: String): String = libs.findVersion(alias).get().requiredVersion

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(version("java"))
    }
}

// Apple container layout: production under Sources/, tests under Tests/<project>/.
// Keep the src/test path segment so ArchUnit DO_NOT_INCLUDE_TESTS still matches.
sourceSets {
    named("test") {
        java.setSrcDirs(
            listOf(
                rootProject.layout.projectDirectory.dir("Tests/${project.name}/src/test/java")))
        resources.setSrcDirs(
            listOf(
                rootProject.layout.projectDirectory.dir(
                    "Tests/${project.name}/src/test/resources")))
    }
}

// Uses <root>/config/checkstyle/checkstyle.xml unless a project sets its own configFile.
checkstyle {
    toolVersion = version("checkstyle")
    isIgnoreFailures = false
    maxWarnings = 0
}

tasks.withType<Checkstyle>().configureEach {
    reports {
        xml.required = true
        html.required = true
    }
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
    // Boot 4.x + Spring contexts exceed Gradle's default 512m worker heap in CI.
    maxHeapSize = "1g"
}

jacoco {
    toolVersion = version("jacoco")
}

tasks.withType<JacocoReport>().configureEach {
    reports {
        xml.required = true
        html.required = true
    }
}
