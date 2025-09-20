# Oracle Flyway Spring Boot Demo

This repository demonstrates database version control using **Flyway** in a **Spring Boot** application with **Oracle
Database**.

---

## Features

- Integration of **Spring Boot** with **Oracle Database**
- Database migration using **Flyway**
- Gradle build system support
- Minimal setup for local development

---

## Requirements

- **Java 21+**
  > The project uses JDK 21 by default.
  > You can change the version in `libs.versions.toml`.
- **Oracle Database 21** (recommended for compatibility)
  > **Oracle 23ai Free** is also supported.
- **Gradle 9+** 
  > The project uses Gradle 9 by default.
  > You can change the version in `gradle/wrapper/gradle-wrapper.properties`.

---

## How to Run

```bash
# Build the project
./gradlew clean build

# Run with active profile (example: dev)
java -jar build/libs/oracle-flyway-springboot-demo-0.0.1-M1.jar --spring.profiles.active=dev
```

At runtime, you need to configure the necessary variables (e.g., database and Flyway credentials).
Refer to `src/main/resources/application.yml` for the full list of configuration options.
You can modify the yml as needed or provide default values for local development.

You can also use profile-specific files like application-dev.yml to override defaults.

---

## License

This project is licensed under the [MIT License](./LICENSE).  
