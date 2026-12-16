# The Tech Forge Academy — Spring Boot Student REST API

A beginner-friendly Spring Boot REST API for teaching a 12-hour introduction to Spring Boot, REST, Spring MVC, Spring Data JPA, validation and MySQL.

## Project technology

- Java 21
- Spring Boot 4.2.0
- Maven
- Spring MVC REST (`spring-boot-starter-webmvc`)
- Spring Data JPA / Hibernate
- MySQL 8.x
- Jakarta Bean Validation
- Embedded Tomcat (starts with the application)

Spring Boot 4.2 requires Java 17 or newer and Maven 3.6.3 or newer. This project targets Java 21. You do **not** need to install or configure an external Tomcat server: Spring Boot starts its embedded server.

## 1. Install and verify prerequisites

Install:
1. JDK 21 (not only JRE).
2. Apache Maven 3.6.3+ (Maven 3.9.x recommended).
3. MySQL Server 8.x.
4. MySQL Workbench (optional, recommended for importing SQL).
5. Visual Studio Code with Extension Pack for Java, or IntelliJ IDEA Community.

Open a **new Command Prompt** after setting environment variables.

Verify Java:
```bat
java -version
javac -version
```
Expected: Java 21.

Verify Maven:
```bat
mvn -version
```
The output should show Maven and Java 21. If Maven uses a different Java installation, correct `JAVA_HOME` and reopen the terminal.

Example Windows environment variables (adjust the JDK folder if yours differs):
```bat
setx JAVA_HOME "C:\Program Files\Java\jdk-21"
setx PATH "%PATH%;%JAVA_HOME%\bin"
```
Close and reopen Command Prompt, then verify again. Do not blindly overwrite an existing PATH; if the command causes issues, set JAVA_HOME and add `%JAVA_HOME%\bin` through Windows Environment Variables.

## 2. Import the SQL database

### Option A — MySQL Workbench
1. Open MySQL Workbench and connect to your local MySQL server.
2. Select **File → Open SQL Script**.
3. Open `database/academy_springboot_db.sql`.
4. Click the lightning-bolt Execute button.
5. Refresh Schemas and confirm `academy_springboot_db` → `students` contains 15 rows.

### Option B — Command Prompt
From the project folder:
```bat
mysql -u root -p
```
Enter your MySQL password, then:
```sql
SOURCE database/academy_springboot_db.sql;
USE academy_springboot_db;
SELECT * FROM students;
```
If `SOURCE` cannot find the file, use its full path, for example:
```sql
SOURCE C:/Users/YourName/Downloads/TechForge_SpringBoot_Student_API/database/academy_springboot_db.sql;
```

**Important:** The SQL file drops and recreates only the `students` table inside `academy_springboot_db`. Back up any existing table with that name before importing if it contains data you need.

## 3. Configure the database password

Open:
`src/main/resources/application.properties`

Change:
```properties
spring.datasource.password=${DB_PASSWORD:CHANGE_ME}
```
to your actual local MySQL password, for example:
```properties
spring.datasource.password=YourActualMySQLPassword
```
Do not share or commit your real password. Alternatively, set an environment variable in the same Command Prompt before starting:
```bat
set DB_PASSWORD=YourActualMySQLPassword
```
The app uses MySQL username `root` by default. To use another account:
```bat
set DB_USERNAME=your_mysql_user
set DB_PASSWORD=your_mysql_password
```

## 4. Open and run the project

1. Extract the ZIP.
2. Open the extracted `TechForge_SpringBoot_Student_API` folder in VS Code or IntelliJ. Open the folder that contains `pom.xml`.
3. Confirm MySQL is running and the SQL script has been imported.
4. Open the VS Code terminal / Command Prompt in the project folder.

Run the app:
```bat
mvn clean spring-boot:run
```

You should see a Spring Boot startup banner and a message similar to:
`Tomcat started on port 8080`
`Started StudentApiApplication`

Open the API base URL:
`http://localhost:8080/api/students`

Stop the app with `Ctrl + C`.

## 5. Build and run the executable JAR

Build:
```bat
mvn clean package
```
Run:
```bat
java -jar target/student-api-1.0.0.jar
```
Stop with `Ctrl + C`.

Other useful Maven commands:
```bat
mvn clean
mvn compile
mvn test
mvn package
mvn spring-boot:run
```

If port 8080 is already in use, change `server.port=8081` in `application.properties` and restart. Then use `http://localhost:8081`.

## 6. REST API information

Base URL:
`http://localhost:8080/api/students`

All request/response bodies use JSON. For POST and PUT, set header:
`Content-Type: application/json`

| Method | Endpoint | Purpose | Typical success |
|---|---|---|---|
| GET | `/api/students` | Get all students | 200 OK |
| GET | `/api/students/1` | Get one student by ID | 200 OK |
| GET | `/api/students?keyword=java` | Search name or course | 200 OK |
| POST | `/api/students` | Add a student | 201 Created |
| PUT | `/api/students/1` | Update a student | 200 OK |
| DELETE | `/api/students/1` | Delete a student | 204 No Content |

### Example JSON body for POST and PUT
```json
{
  "fullName": "Neha Patil",
  "email": "neha.patil@example.com",
  "age": 22,
  "course": "Spring Boot"
}
```

### Example cURL commands (Windows CMD)

Get all:
```bat
curl http://localhost:8080/api/students
```

Get student ID 1:
```bat
curl http://localhost:8080/api/students/1
```

Search:
```bat
curl "http://localhost:8080/api/students?keyword=java"
```

Create:
```bat
curl -X POST http://localhost:8080/api/students -H "Content-Type: application/json" -d "{\"fullName\":\"Neha Patil\",\"email\":\"neha.patil@example.com\",\"age\":22,\"course\":\"Spring Boot\"}"
```

Update:
```bat
curl -X PUT http://localhost:8080/api/students/1 -H "Content-Type: application/json" -d "{\"fullName\":\"Aarav Sharma Updated\",\"email\":\"aarav.updated@example.com\",\"age\":22,\"course\":\"Spring Boot\"}"
```

Delete:
```bat
curl -X DELETE http://localhost:8080/api/students/15
```

You can also use Postman:
- Method: select GET / POST / PUT / DELETE.
- URL: use the endpoint from the table.
- For POST/PUT: Body → raw → JSON, paste the sample JSON.
- Click Send and inspect status code and response.

## 7. Validation and expected errors

The API validates:
- `fullName`: required, max 100 characters.
- `email`: required, valid email format, max 120 characters, unique.
- `age`: required, between 16 and 100.
- `course`: required, max 80 characters.

Common status codes:
- `200`: request successful.
- `201`: resource created.
- `204`: resource deleted successfully; response has no body.
- `400`: invalid request data or malformed JSON.
- `404`: student ID does not exist.
- `409`: duplicate email address.

## 8. Understand the project layers

Request flow:
`Client (Postman) → StudentController → StudentService → StudentRepository → JPA/Hibernate → MySQL`

- **Controller:** receives HTTP requests and returns JSON.
- **Service:** holds application/business logic.
- **Repository:** Spring Data JPA interface; Spring creates the implementation at runtime.
- **Entity:** Java class mapped to a database table.
- **DTO:** request data contract and validation rules.
- **application.properties:** database and server configuration.

Important annotations:
- `@SpringBootApplication`: main application configuration and component scanning.
- `@RestController`: controller whose return values are written to the response body.
- `@RequestMapping`: common route prefix.
- `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`: map HTTP methods to Java methods.
- `@PathVariable`: reads a value from the URL path.
- `@RequestParam`: reads a query-string parameter.
- `@RequestBody`: converts JSON request body into a Java object.
- `@Valid`: triggers DTO validation.
- `@Entity`, `@Table`, `@Id`, `@GeneratedValue`: map a Java class to a database table.
- `JpaRepository`: provides common database operations without writing basic SQL.

## 9. 12-hour teaching plan

Suggested delivery: two days × six hours, or three days × four hours.

| Hours | Topic | Trainer-led activity |
|---|---|---|
| 1 | Spring vs Spring Boot, benefits, architecture, REST, JSON, HTTP methods and status codes | Explain request/response using Postman |
| 2 | JDK/Maven setup, Spring Initializr, project structure, pom.xml, main class, embedded server | Open and run this project |
| 3 | Dependency Injection, IoC, Beans, component scanning, constructor injection | Trace Controller → Service → Repository |
| 4 | REST Controller, route mappings, PathVariable, RequestParam, RequestBody | Build GET and POST endpoints |
| 5 | Entity, Repository, Spring Data JPA, Hibernate, datasource configuration | Connect to MySQL and read seeded data |
| 6 | Create and update APIs, DTOs, validation | Test POST and PUT |
| 7 | Delete, search, exception/status handling | Complete CRUD and search |
| 8 | Postman collections, JSON, headers, status codes, API testing | Students test all endpoints |
| 9 | Layered architecture, clean code, debugging and logs | Trace a request through each layer |
| 10 | Mini-project enhancements: course filter, sorting or pagination | Students implement one enhancement |
| 11 | Independent practical challenge | Students build a new endpoint |
| 12 | Revision, viva, code review and assessment | Demonstration and viva |

## 10. Student practice tasks

1. Add `phoneNumber` to the Student entity, SQL table and request DTO.
2. Add an endpoint to return students filtered by course.
3. Add an endpoint to return the total student count.
4. Add pagination using `Pageable` and `Page<Student>`.
5. Create a Course entity and implement a one-to-many relationship (trainer-guided extension).
6. Add a global exception handler with `@RestControllerAdvice` and structured error responses.

## 11. Troubleshooting

**Access denied for user root**
- Confirm the MySQL username/password.
- Test separately using `mysql -u root -p`.
- Check that the MySQL service is running.
- Update `DB_PASSWORD` or `application.properties`.

**Unknown database**
- Import the SQL file first.
- Confirm the database name is exactly `academy_springboot_db`.

**Table students doesn't exist / schema validation failed**
- Import the supplied SQL file.
- Check column names and types against the `Student` entity.
- This project uses `spring.jpa.hibernate.ddl-auto=validate`; it does not silently recreate your table.

**Port 8080 already in use**
- Stop the other app or change `server.port` to `8081`.

**Maven dependency download/build error**
- Check internet access and Maven Central access.
- Run `mvn -U clean package`.
- Verify `mvn -version` uses JDK 21.

**404**
- Confirm the app started successfully and use `/api/students`.
- Check the controller route and port.

## 12. Official references

- Spring Boot system requirements: https://docs.spring.io/spring-boot/system-requirements.html
- Spring Boot reference documentation: https://docs.spring.io/spring-boot/reference/
- Spring Initializr: https://start.spring.io/
- Spring Data JPA: https://spring.io/projects/spring-data-jpa

---
Prepared for classroom practice by The Tech Forge Academy.
