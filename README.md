# SlotWise

An appointment booking platform where customers book time slots with service providers, and providers manage their services and availability.

> **Status:** under active development. The project foundation is complete, and features are being added one module at a time.

## Tech Stack

- Java 21, Spring Boot 4
- Spring Data JPA (Hibernate), PostgreSQL, Flyway migrations
- Springdoc OpenAPI (Swagger UI)
- JUnit 5 and MockMvc
- Planned: Spring Security with JWT, React, Docker

## Roadmap

- [x] Project foundation: configuration, global error handling, API docs, health check
- [ ] Authentication and role-based access
- [ ] Provider profiles
- [ ] Service management
- [ ] Weekly availability
- [ ] Slot calculation
- [ ] Booking with double-booking prevention
- [ ] React frontend
- [ ] Docker and deployment

## Getting Started

### Prerequisites

- JDK 21
- PostgreSQL 15 or newer

### Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/NeerajKumar431/slotwise.git
   cd slotwise
   ```
2. Create the database:
   ```sql
   CREATE DATABASE slotwise_db;
   ```
3. Create `src/main/resources/application-local.properties` (this file is git-ignored):
   ```properties
   spring.datasource.password=your_postgres_password
   spring.jpa.show-sql=true
   management.endpoint.health.show-details=always
   ```
4. Run the application with the `local` profile:
   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=local
   ```

On Windows PowerShell, use `.\mvnw spring-boot:run "-Dspring-boot.run.profiles=local"`.

## Useful Endpoints

| URL | Purpose |
|-----|---------|
| `/actuator/health` | Application and database health |
| `/swagger-ui/index.html` | Interactive API documentation |

## Running Tests

```bash
./mvnw test
```

## Documentation

- [Requirements](docs/requirements.md)
  [ER diagram](docs/er-diagram.md)