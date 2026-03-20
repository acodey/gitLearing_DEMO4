# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run

This is a Spring Boot 3.2.5 project using Maven wrapper (Maven 3.9.12), Java 21.

```bash
# Build (no Maven wrapper scripts present — use system Maven)
mvn clean package -DskipTests

# Run
mvn spring-boot:run
# or: java -jar target/demo4-0.0.1-SNAPSHOT.jar

# Run tests (requires MySQL running with demo4_db database)
mvn test

# Run a single test
mvn test -Dtest=Demo4ApplicationTests#testTop3
```

The app starts on port 8080.

## Architecture

Standard Spring Boot layered architecture with MyBatis for data access:

- **Controller** → **Service (interface + Impl)** → **Mapper** → MySQL
- MyBatis mappers use annotation-based SQL (`@Select`), not XML mapper files
- Entities use Lombok `@Data` for boilerplate generation
- Camel-case mapping is enabled (`map-underscore-to-camel-case: true`)

## Key Conventions

- Package root: `com.example.demo`
- Service implementations go in `service.Impl` (capital I)
- The main application class (`Demo4Application`) doubles as a controller with a `/hello` endpoint
- Database: MySQL on `localhost:3306/demo4_db`, tables: `student`, `grade`
- Redis dependency is included but not actively used
- SQL logging to stdout is enabled for debugging

## Database Schema

Two tables joined via `student.id = grade.student_id`:
- `student`: id, name, gender, age, class_name
- `grade`: id, student_id, subject, score (DECIMAL)

## API Endpoints

- `GET /hello` — defined in `Demo4Application`, returns plain string
- `GET /{id}` — defined in `UserController`, returns `Stu` JSON by student ID

## Known Gaps

- `UserService.listAll()` is defined but has no controller endpoint
- `Grade` entity exists but is not used in the service layer; it only appears in the `findTop3PerSubject` mapper query which returns `Map<String, Object>`
- Tests autowire `UserMapper` directly, bypassing the service layer
- `UserServiceImpl` has an unused `import org.apache.catalina.User` (harmless but present)
