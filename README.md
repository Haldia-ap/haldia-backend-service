# halida-backend-service 🧱

A modular, monorepo-based Spring Boot architecture for scalable microservice development using Gradle.

## 🧭 Overview

`maia-stack-service` is structured for building microservices with a shared codebase. It contains:

- ✅ **Shared Modules** — Reusable code like DB config and utility functions.
- ✅ **Core Service** — A sample Spring Boot microservice (more can be added).
- ✅ **Docker Setup** — Ready-to-use Dockerfiles for containerization.

---

## 📁 Project Structure

```
haldia-backend-service/
├── build.gradle.kts
├── settings.gradle.kts
├── shared/
│   ├── build.gradle.kts
│   ├── common/         # Common utility code
│   │   └── build.gradle.kts
│   └── db/             # MongoDB config
│       ├── build.gradle.kts
│       └── src/main/java/com/maia/shared/db/config/MongoConfig.java
├── services/
│   └── core/           # Core microservice
│       ├── build.gradle.kts
│       └── src/main/java/com/maia/core/
│           ├── CoreServiceApplication.java
│           └── controller/HelloController.java
├── docker/
│   ├── core-service.Dockerfile
│   └── .dockerignore
```

---

## 🚀 Getting Started

### 1. Clone the repo
```bash
git clone https://your-repo-url.git
cd maia-stack-service
```

### 2. Build the project
```bash
./gradlew build
```

### 3. Run core service locally
```bash
./gradlew :services:core:bootRun
```

### 4. Test the endpoint
```bash
curl http://localhost:8080/hello
# → "Hello from Core Service"
```

---

## 🐳 Docker

### Build Docker Image
```bash
docker build -f docker/core-service.Dockerfile -t core-service:latest .
```

### Run the Container
```bash
docker run -p 8080:8080 core-service:latest
```

---

## 🔗 Dependencies

- Java 17
- Spring Boot 3.2.x
- Gradle Kotlin DSL
- MongoDB Driver

---

## 🔧 Extending the Stack

You can easily add more services like this:

1. Create a new folder: `services/your-service-name`
2. Add a `build.gradle.kts` and `YourServiceApplication.java`
3. Register the module in `settings.gradle.kts`:
```kotlin
include("services:your-service-name")
```
4. Use `shared` modules by adding dependencies like:
```kotlin
implementation(project(":shared:common"))
```

---
.
