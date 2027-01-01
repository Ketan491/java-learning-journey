# Course Management Platform – JWT Authentication

A classroom-ready Spring Boot REST API project demonstrating layered architecture, JWT authentication, role-based authorization, password hashing, validation, centralized error handling, JPA repositories, and MySQL.

## Technology
- Java 21
- Spring Boot 3.5.7
- Spring Security (stateless)
- JWT using JJWT 0.12.6
- BCrypt password hashing (strength 12)
- Spring Data JPA / Hibernate
- MySQL 8.x
- Swagger UI / OpenAPI

## 1. Prerequisites
- JDK 21
- MySQL Server 8.x running on localhost:3306
- Maven 3.8+
- Postman

## 2. Create the database
In MySQL Workbench, open and execute `database/course_platform_db.sql`.

## 3. Configure database credentials
Open `src/main/resources/application.properties` and replace:
`spring.datasource.password=CHANGE_ME`
with the MySQL root password used on your machine.

The demo JWT key in the properties file is for classroom use only. Replace it before deployment with a secure random Base64 key of at least 32 bytes. Do not commit production secrets.

## 4. Run the application
Open a terminal in the folder containing `pom.xml`:
```bash
mvn clean spring-boot:run
```
Base URL: `http://localhost:8080`
Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## 5. Authentication flow
1. Register with `POST /api/auth/register`.
2. Registration returns a signed JWT.
3. Alternatively login using `POST /api/auth/login`.
4. Copy `accessToken` from the response.
5. In Postman, set collection variable `token` to that token, or use the collection's Register/Login requests (they save it automatically).
6. All course and enrollment APIs require:
`Authorization: Bearer <JWT>`

Passwords are never returned. Passwords are stored as BCrypt hashes.

## 6. Roles and permissions
- New registrations always receive `STUDENT`. Clients cannot choose their role in the registration payload.
- STUDENT: read published courses, view own profile, enroll in courses, view own enrollments.
- ADMIN: all student permissions plus create/update/delete courses and enable/disable users. Course write routes are explicitly ADMIN-only.
- To promote a trusted test account to ADMIN, first register normally, then execute in MySQL:
```sql
USE course_platform_db;
UPDATE users SET role='ADMIN' WHERE email='admin@example.com';
```
Log out and log in again to receive a token with the ADMIN role. Do not expose this SQL operation to students in a public application.

## 7. API endpoints

### Public
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/register` | Create student account and return JWT |
| POST | `/api/auth/login` | Authenticate and return JWT |

### Authenticated (valid JWT required)
| Method | Endpoint | Permission | Purpose |
|---|---|---|---|
| GET | `/api/auth/me` | Any | Current profile |
| GET | `/api/courses` | Any | List published courses |
| GET | `/api/courses?category=Frontend` | Any | Filter courses |
| GET | `/api/courses/{id}` | Any | Course details |
| POST | `/api/enrollments/courses/{courseId}` | Student/Admin | Enroll current user |
| GET | `/api/enrollments/me` | Any | Current user's enrollments |

### Admin only (valid ADMIN JWT required)
| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/courses` | Create course |
| PUT | `/api/courses/{id}` | Update course |
| DELETE | `/api/courses/{id}` | Delete course |
| PATCH | `/api/admin/users/{id}/disable` | Disable account |
| PATCH | `/api/admin/users/{id}/enable` | Enable account |

## 8. Sample JSON

Register:
```json
{
  "fullName": "Aarav Sharma",
  "email": "aarav@example.com",
  "password": "Student@123"
}
```

Login:
```json
{
  "email": "aarav@example.com",
  "password": "Student@123"
}
```

Create course (ADMIN):
```json
{
  "title": "Spring Boot REST API",
  "description": "Build secure REST APIs using Spring Boot, JPA and MySQL.",
  "category": "Backend",
  "durationHours": 30,
  "price": 3500.00,
  "published": true
}
```

Password rules: 8–72 characters, at least one uppercase letter, one lowercase letter, one digit and one special character from `@#$%^&+=!`.

## 9. Security and edge cases included
- BCrypt password hashing
- JWT signature and expiry validation
- Stateless sessions; no server-side HTTP session
- Protected APIs return 401 without a valid JWT
- ADMIN-only write operations return 403 for students
- Duplicate email returns 409
- Invalid request fields return 400 with field-level errors
- Invalid credentials return a generic 401 message
- Disabled account cannot authenticate
- Missing course/user returns 404
- Duplicate enrollment returns 409
- Enrollment unique constraint protects against duplicate records
- Registration cannot assign ADMIN role
- Centralized exception response format

## 10. Notes / production hardening
This is a teaching project, not a complete production identity platform. Before production use, add refresh-token rotation/revocation, email verification, password reset, login rate limiting/account lockout, audit logging, HTTPS, secrets management, database backups, monitoring, and security review. JWT logout is client-side token disposal in this stateless demo; an already-issued token remains usable until expiry unless the user is disabled (the filter checks the current account status).

## 11. Troubleshooting
- Communications link failure: start MySQL service and verify port 3306.
- Access denied: correct the root password in `application.properties`.
- Unknown database: execute the SQL script or keep `createDatabaseIfNotExist=true`.
- 401 Unauthorized: login again and send `Authorization: Bearer <accessToken>`.
- 403 Forbidden: course write endpoints require ADMIN role. Promote a trusted account using the SQL in section 6, then login again.
- Port 8080 in use: change `server.port` in `application.properties`.
