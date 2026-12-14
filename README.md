# Spring Boot Student CRUD API (`spring-demo`)

A Spring Boot 3.3 REST API demonstrating full CRUD operations for student records with Jakarta Bean Validation, OpenAPI/Swagger UI, a zero-setup H2 in-memory default profile, and an environment-configured MySQL profile.

## Features

- **Spring Boot 3.3.6 (Java 17)** & `jakarta.persistence` / `jakarta.validation`
- **Full CRUD REST API** (`GET`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}`) with proper HTTP status codes (`200`, `201`, `204`, `400`, `404`, `409`)
- **Zero-Setup Dev Mode:** Uses an in-memory **H2** database by default (console at `/h2-console`)
- **MySQL Profile:** Activate via `SPRING_PROFILES_ACTIVE=mysql` using `DB_URL`, `DB_USER`, and `DB_PASSWORD` environment variables (no hardcoded credentials or `allowMultiQueries=true`)
- **Interactive API Docs:** Swagger UI served at `/swagger-ui.html` via `springdoc-openapi`
- **Integration Tests:** MockMvc full CRUD + validation test suite in `StudentControllerTest`

## Quick Start (H2 Default)

```bash
./mvnw spring-boot:run
```

Open Swagger UI at `http://localhost:8080/swagger-ui.html`.

### Run with MySQL

```bash
export SPRING_PROFILES_ACTIVE=mysql
export DB_URL="jdbc:mysql://localhost:3306/demo?serverTimezone=UTC"
export DB_USER="root"
export DB_PASSWORD="your-password"
./mvnw spring-boot:run
```

## API Endpoints (`/api/v1/student`)

| Method | Endpoint | Description | Status |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/student` | List all students | `200 OK` |
| `GET` | `/api/v1/student/{id}` | Fetch student by ID | `200 OK` / `404` |
| `POST` | `/api/v1/student` | Create a validated student | `201 Created` / `400` / `409` |
| `PUT` | `/api/v1/student/{id}` | Update student name, email, phone, DOB | `200 OK` / `400` / `404` / `409` |
| `DELETE` | `/api/v1/student/{id}` | Delete student by ID | `204 No Content` / `404` |

## Testing

```bash
./mvnw test
```

## License

MIT — see [LICENSE](LICENSE).
