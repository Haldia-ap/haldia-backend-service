
plugins {
    id("org.springframework.boot") version "3.2.5"
    id("io.spring.dependency-management")
    id("java")
}
java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17)) // Set Java 17 or higher
    }
}

dependencies {
    implementation(project(":shared"))
    implementation(project(":shared:db"))
    implementation(project(":shared:common"))
    implementation("org.springframework.boot:spring-boot-starter-web")
    //for swagger
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.5.0")

    implementation("org.springframework.boot:spring-boot-starter-data-mongodb:3.2.0")

    implementation("io.mongock:mongodb-springdata-v3-driver:5.3.3")
    implementation("io.mongock:mongock-springboot-v3:5.3.3")
    //lombok
    // Lombok
    implementation("org.projectlombok:lombok:1.18.30")
    annotationProcessor("org.projectlombok:lombok:1.18.30")

    //security
    implementation ("org.springframework.boot:spring-boot-starter-security")
    implementation ("io.jsonwebtoken:jjwt-api:0.11.5")
    runtimeOnly ("io.jsonwebtoken:jjwt-impl:0.11.5")
    runtimeOnly ("io.jsonwebtoken:jjwt-jackson:0.11.5")

    implementation ("org.springframework.cloud:spring-cloud-starter-openfeign")

    //MapStruct
    implementation("org.mapstruct:mapstruct:1.5.5.Final")
    annotationProcessor("org.mapstruct:mapstruct-processor:1.5.5.Final")
    implementation("com.fasterxml.jackson.core:jackson-annotations:2.15.3")
    implementation( project(":shared:db"))

}

dependencyManagement {
    imports {
        mavenBom ("org.springframework.cloud:spring-cloud-dependencies:2023.0.5") // latest patch
    }
}

