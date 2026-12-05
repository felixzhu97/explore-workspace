pluginManagement {
    includeBuild("build-logic")
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

dependencyResolutionManagement {
    repositories {
        mavenCentral()
    }
}

rootProject.name = "lab"

include(":ai-server")
project(":ai-server").projectDir = file("Sources/ai/server")

include(":iam-server")
project(":iam-server").projectDir = file("Sources/iam/server")

include(":chat-server")
project(":chat-server").projectDir = file("Sources/chat/server")

include(":portfolio-server")
project(":portfolio-server").projectDir = file("Sources/portfolio/server")

listOf("architecture", "errors", "identity", "kernel", "provisioning", "llm", "tools", "mcp", "agent").forEach { library ->
    include(":shared-$library")
    project(":shared-$library").projectDir = file("Sources/shared/$library")
}
