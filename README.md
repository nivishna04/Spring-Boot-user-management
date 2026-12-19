# User Management REST API (Spring Boot)

A REST API for managing users with full CRUD, built with Spring Boot, Spring Data JPA (Hibernate), bean validation and centralized error handling. Tested with Postman.
Built for **Module 05: Java Web & REST API Development**.

## Objectives covered
| Objective | Where |
|---|---|
| HTTP routing, Spring Boot REST | `UserController` (`GET/POST/PUT/DELETE /api/users`) |
| MVC: Controller, Service, Repository, JSON | `controller/`, `service/`, `repository/`, `dto/` |
| JPA/Hibernate, validation, custom errors | `entity/User`, `UserRequest` annotations, `GlobalExceptionHandler` |
| REST API tested with Postman | `postman/User-Management-API.postman_collection.json` |

## Project structure
```
src/main/java/com/example/usermanagement/
  controller/   UserController
  service/      UserService
  repository/   UserRepository
  entity/       User
  dto/          UserRequest, UserResponse
  exception/    ResourceNotFoundException, DuplicateEmailException,
                ErrorResponse, GlobalExceptionHandler
postman/        Postman collection
```

## Run it
Requires JDK 17+ and Maven.

**Default (H2 in-memory, no setup):**
```bash
mvn spring-boot:run
```
API: `http://localhost:8080/api/users` · H2 console: `http://localhost:8080/h2-console` (JDBC URL `jdbc:h2:mem:usersdb`, user `sa`, empty password)

**With MySQL:**
```sql
CREATE DATABASE usersdb;
```
```bash
export DB_USER=root DB_PASSWORD=your_password
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

Run tests: `mvn test`

## Endpoints
| Method | URL | Description | Success |
|---|---|---|---|
| POST | `/api/users` | Create a user | 201 |
| GET | `/api/users` | List users (optional `?search=name`) | 200 |
| GET | `/api/users/{id}` | Get one user | 200 |
| PUT | `/api/users/{id}` | Update a user | 200 |
| DELETE | `/api/users/{id}` | Delete a user | 204 |

**Request body (POST / PUT)**
```json
{ "name": "Asha Kumar", "email": "asha@example.com", "phone": "9876543210", "age": 21 }
```

**Validation rules:** name 2-100 chars, valid unique email, phone optional but exactly 10 digits, age 1-120.

## Error responses
| Status | When |
|---|---|
| 400 | Validation failed, malformed JSON, or bad id format |
| 404 | User or endpoint not found |
| 409 | Email already registered |
| 500 | Unexpected server error |

Example (400):
```json
{
  "timestamp": "2027-01-04T10:15:30",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/api/users",
  "validationErrors": { "email": "Email must be a valid address", "age": "Age must be at least 1" }
}
```

## Testing with Postman
1. Start the app.
2. In Postman choose **Import** and select `postman/User-Management-API.postman_collection.json`.
3. Run the collection in order. Each request has a test script, and request 1 saves the new id for later requests.

## Screenshots
Add your Postman results here (create, get, update, delete, validation error, 404).
