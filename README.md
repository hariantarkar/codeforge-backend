# CodeForge — Cloud-Based Java Online IDE

CodeForge is a cloud-based online IDE that lets users write, save, and execute Java code directly from the browser — no local setup required. It provides secure user authentication, project and file management, and a sandboxed backend execution engine that compiles and runs submitted Java code with timeout and memory safeguards.

**Live Backend:** https://codeforge-backend-ywba.onrender.com
**API Docs (Swagger):** https://codeforge-backend-ywba.onrender.com/swagger-ui.html

> Note: this project runs on a free-tier instance, which spins down after periods of inactivity. The first request after idle time may take 30–50 seconds to respond while the server wakes up.

---

## Features

### Authentication
- User registration and login (email-based login, duplicate display names allowed)
- JWT-based authentication with Spring Security
- BCrypt password encryption

### Project & File Management
- Create, rename, and delete projects
- Create, rename, and delete Java files within a project
- Save and retrieve file content
- Full ownership validation — users can only access their own projects and files

### Code Execution
- Compile and run Java code directly from the browser
- Real-time console output (stdout/stderr)
- Compilation error and runtime error reporting
- Execution timeout to prevent infinite loops from hanging the server
- Per-execution isolated temp directories to prevent collisions between concurrent users
- JVM heap limit and output size capping to guard against resource abuse
- Support for programs that read input via `Scanner`

### User Profile
- View and update profile information
- Track total number of projects per user

### API Documentation
- Full interactive API documentation via Swagger / OpenAPI

---

## Tech Stack

**Backend**
- Java 17
- Spring Boot
- Spring Security
- JWT Authentication (JJWT)
- Spring Data JPA (Hibernate)
- Bean Validation (Jakarta Validation)
- Maven

**Database**
- MySQL (Aiven cloud MySQL in production)

**Code Execution**
- Java `ProcessBuilder` for sandboxed compilation and execution
- Per-request temp directory isolation
- Timeout and heap-limited execution

**Deployment**
- Docker (containerized JDK-based image)
- Render (backend hosting)
- Aiven (cloud MySQL hosting)

**API Testing & Docs**
- Postman
- Springdoc OpenAPI / Swagger UI

---

## Architecture

The backend follows a standard layered architecture:

```
Controller  → handles HTTP requests/responses
Service     → contains business logic
Repository  → Spring Data JPA interfaces for persistence
Entity      → JPA-mapped database tables
DTO         → request/response shapes, decoupled from entities
Security    → JWT generation, validation, and filter chain
Exception   → centralized global error handling
```

### Package Structure

```
com.hari.codeforge/
├── CodeforgeBackendApplication.java
├── config/          → Security, CORS, Swagger configuration
├── security/         → JWT utility, auth filter, user details service
├── entity/           → User, Project, CodeFile, Role
├── repository/       → JPA repositories
├── dto/
│   ├── request/       → Register, Login, Project, File, Execute requests
│   └── response/      → Auth, Project, File, Execution, Error responses
├── service/           → Auth, Project, File, Execution, User business logic
├── controller/        → REST endpoints
├── exception/         → Custom exceptions + global exception handler
└── util/              → Temp directory management for code execution
```

---

## API Overview

All protected endpoints require a JWT in the request header:
```
Authorization: Bearer <token>
```

| Category | Method | Endpoint | Description |
|---|---|---|---|
| Auth | POST | `/api/auth/register` | Register a new user |
| Auth | POST | `/api/auth/login` | Log in with email + password |
| Projects | GET | `/api/projects` | Get all projects for the logged-in user |
| Projects | GET | `/api/projects/{id}` | Get a specific project |
| Projects | POST | `/api/projects` | Create a new project |
| Projects | PUT | `/api/projects/{id}` | Rename a project |
| Projects | DELETE | `/api/projects/{id}` | Delete a project |
| Files | GET | `/api/projects/{projectId}/files` | Get all files in a project |
| Files | GET | `/api/projects/{projectId}/files/{fileId}` | Get a specific file |
| Files | POST | `/api/projects/{projectId}/files` | Create a new file |
| Files | PUT | `/api/projects/{projectId}/files/{fileId}/save` | Save file content |
| Files | PUT | `/api/projects/{projectId}/files/{fileId}/rename` | Rename a file |
| Files | DELETE | `/api/projects/{projectId}/files/{fileId}` | Delete a file |
| Execution | POST | `/api/projects/{projectId}/files/{fileId}/execute` | Compile and run Java code |
| Users | GET | `/api/users/me` | Get logged-in user's profile |
| Users | PUT | `/api/users/me` | Update profile |

Full request/response schemas are available via Swagger UI at the live URL above.

---

## Getting Started (Local Setup)

### Prerequisites
- Java 17
- Maven
- MySQL running locally

### Steps

1. Clone the repository:
```bash
git clone https://github.com/hariantarkar/codeforge-backend.git
cd codeforge-backend
```

2. Create a local MySQL database:
```sql
CREATE DATABASE codeforge_db;
```

3. Update `src/main/resources/application.properties` with your local MySQL credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/codeforge_db
spring.datasource.username=root
spring.datasource.password=yourpassword
```

4. Run the application:
```bash
./mvnw spring-boot:run
```

5. The API will be available at `http://localhost:8080`, and Swagger UI at `http://localhost:8080/swagger-ui.html`.

---

## Deployment

The backend is containerized with Docker and deployed on Render, using environment-variable-based configuration (`application-prod.properties`) so no secrets are committed to source control. The production database runs on Aiven's cloud MySQL service.

Key production environment variables:
```
SPRING_PROFILES_ACTIVE=prod
DB_URL
DB_USERNAME
DB_PASSWORD
JWT_SECRET
JWT_EXPIRATION
```

---

## Security Notes

- Passwords are hashed using BCrypt before storage — plaintext passwords are never stored.
- All project/file/execution endpoints validate resource ownership — a user can only access their own data.
- Code execution runs with a hard timeout, a JVM heap limit, and an isolated temp directory per request, to reduce the risk of resource abuse from user-submitted code.
- Secrets (database credentials, JWT signing key) are injected via environment variables in production and are never committed to the repository.

---

## Roadmap (Phase 2)

- Docker-based sandboxed execution (container-per-execution isolation)
- Support for additional languages (Python, JavaScript, C, C++)
- Real-time console streaming via WebSocket
- Project sharing via public links
- Admin dashboard (user management, execution logs, platform analytics)
- Version history for files

---

## Author

**Harishchandra Shahadeo Antarkar**
GitHub: [github.com/hariantarkar](https://github.com/hariantarkar)