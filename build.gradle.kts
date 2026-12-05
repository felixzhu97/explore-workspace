plugins {
    alias(libs.plugins.nx.project.graph)
    // Apply on the root so Spotless can format Tests/ (outside each Sources
    // project dir). Subprojects still apply via lab.java-*-conventions.
    id("lab.java-format-conventions")
}

allprojects {
    apply(plugin = "dev.nx.gradle.project-graph")
}
