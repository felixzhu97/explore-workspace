plugins {
    id("com.diffplug.spotless")
}

val libs = the<VersionCatalogsExtension>().named("libs")

spotless {
    java {
        // Spotless only formats files inside the project directory. Subprojects
        // keep Sources/.../src; the root project formats Tests/<name>/src/test.
        if (project == rootProject) {
            target("Tests/**/src/test/java/**/*.java")
        } else {
            target("src/*/java/**/*.java")
        }
        // Javadoc stays as written so class comments can keep their multi-line form.
        googleJavaFormat(libs.findVersion("google-java-format").get().requiredVersion)
            .formatJavadoc(false)
        removeUnusedImports()
        trimTrailingWhitespace()
        endWithNewline()
    }
}
