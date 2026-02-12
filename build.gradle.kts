
plugins {
    id("io.spring.dependency-management") version "1.1.4" apply false
    id("java")
}

allprojects {
    group = "com.maia"
    version = "0.0.1-SNAPSHOT"

    repositories {
        mavenCentral()
    }
}
