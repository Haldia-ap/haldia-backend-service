plugins {
    id("java")
    id("io.spring.dependency-management")
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-data-mongodb:3.2.0")
    implementation("org.springframework.boot:spring-boot-starter-aop:3.2.0")
    implementation("org.springframework.boot:spring-boot-starter-web:3.2.0")
    compileOnly("org.projectlombok:lombok:1.18.28")
    annotationProcessor("org.projectlombok:lombok:1.18.28")
    implementation(project(":shared:common"))
    implementation(platform("io.mongock:mongock-bom:5.4.2"))
    compileOnly ("org.springframework.boot:spring-boot-starter-security:3.2.0")
    implementation("io.mongock:mongock-springboot-v3:5.3.1")
    implementation("io.mongock:mongodb-springdata-v4-driver:5.4.2")
}
