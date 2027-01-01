# SlotWise

An appointment booking platform where customers book time slots with service providers, and providers manage their services and availability.

> **Status:** under active development. The foundation and authentication are complete, and features are being added one module at a time.

## Tech Stack

- Java 21, Spring Boot 4
- Spring Data JPA (Hibernate), PostgreSQL, Flyway migrations
- Spring Security with JWT (OAuth2 resource server)
- Springdoc OpenAPI (Swagger UI)
- JUnit 5, Mockito, and MockMvc
- Planned: React, Docker

## Roadmap

- [x] Project foundation: configuration, global error handling, API docs, health check
- [x] Authentication and role-based access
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
   app.jwt.secret=a-random-string-of-at-least-32-characters
   spring.jpa.show-sql=true
   management.endpoint.health.show-details=always
   ```
4. Run the application with the `local` profile:
   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.profiles=local
   ```

On Windows PowerShell, use `.\mvnw spring-boot:run "-Dspring-boot.run.profiles=local"`.

## API

| Method | Endpoint | Access | Description |
|--------|----------|--------|-------------|
| POST | `/api/auth/register` | Public | Register as `CUSTOMER` or `PROVIDER` |
| POST | `/api/auth/login` | Public | Log in and receive a JWT |
| GET | `/api/users/me` | Authenticated | Current user's profile |

Send the token as `Authorization: Bearer <token>`. Full documentation is in Swagger UI.

## Useful Endpoints

| URL | Purpose |
|-----|---------|
| `/actuator/health` | Application and database health |
| `/swagger-ui/index.html` | Interactive API documentation |

## Running Tests

```bash
./mvnw test -Dspring.profiles.active=local
```

The full suite needs PostgreSQL running and the local profile configured.

## Documentation

- [Requirements](docs/requirements.md)
- [ER diagram](docs/er-diagram.md)
