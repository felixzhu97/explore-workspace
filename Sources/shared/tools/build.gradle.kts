plugins {
    id("lab.java-library-conventions")
}

dependencies {
    api(platform("org.springframework.ai:spring-ai-bom:2.1.0"))
    api("org.springframework.ai:spring-ai-model")
    api("org.springframework:spring-context")
    compileOnly("org.springframework.boot:spring-boot-autoconfigure")
    testImplementation(libs.archunit.junit5)
}
