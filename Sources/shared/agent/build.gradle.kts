plugins {
    id("lab.java-library-conventions")
}

dependencies {
    api(platform("org.springframework.ai:spring-ai-bom:2.1.0"))
    api(project(":shared-llm"))
    api("org.springframework.ai:spring-ai-client-chat")
    api("org.springframework.ai:spring-ai-model")
    api("io.projectreactor:reactor-core")
    compileOnly("org.springframework.boot:spring-boot-autoconfigure")
    testImplementation(libs.archunit.junit5)
}
