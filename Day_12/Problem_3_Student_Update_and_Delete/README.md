# Problem 3 - Student Update and Delete

This is the **Problem 3 - Student Update and Delete** Maven WAR project for **Java 17+, Tomcat 11.0.x, Jakarta Servlet 6.1, JSP 4.0, JSTL 3 and MySQL 8**.

## Student table columns

The application uses these exact columns:

- `student_id` — integer primary key, AUTO_INCREMENT
- `full_name` — student full name
- `email` — email address
- `age` — integer age
- `course` — course name

The Add Student form intentionally does not ask the user to enter `student_id`. MySQL generates it automatically. Edit and delete use the generated ID.

## 1. Create or verify the database

Run `database/schema.sql` in MySQL Workbench.

If you already have a `students` table, inspect it first:

```sql
USE academy_db;
DESCRIBE students;
```

The `student_id` column must be an integer primary key with `AUTO_INCREMENT`. If your existing table is not configured that way, back up your data and adjust its schema before using this version. Do not blindly drop a table containing data.

## 2. Configure MySQL credentials

Edit:

`src/main/resources/db.properties`

Set the username and password that work in your local MySQL installation. The included password is only a placeholder for local training.

## 3. Build

Open a terminal in the folder containing `pom.xml`:

```cmd
mvn clean package
```

The output WAR should be:

`target/problem-3-student-update-and-delete.war`

## 4. Confirm the MySQL driver is packaged

Open the WAR using 7-Zip and verify this file exists:

`WEB-INF/lib/mysql-connector-j-9.4.0.jar`

The MySQL driver is a normal Maven dependency, not `provided`, so it is packaged with the web application.

## 5. Deploy to Tomcat 11.0

1. Stop Tomcat.
2. Remove the old `problem-3-student-update-and-delete` folder and `problem-3-student-update-and-delete.war` from your Tomcat 11 `webapps` folder (e.g. `C:\apache-tomcat-11.0.29\webapps`).
3. Copy the newly built WAR from `target` into Tomcat's `webapps` folder.
4. Start Tomcat.
5. Open `http://localhost:8080/problem-3-student-update-and-delete/`.

## 6. Test the application

- Enquiry demo: `/enquiry` — session and cookie demonstration only; it does not insert an enquiry into MySQL.
- Add student: `/student-form`
- Student list: `/students`
- Edit: click Edit in the Student Directory.
- Delete: click Delete in the Student Directory.

After adding a student, verify in MySQL:

```sql
USE academy_db;
SELECT student_id, full_name, email, age, course FROM students;
```

## Important: HTML pages vs JSON APIs

`/students` is a traditional Servlet endpoint that forwards to a JSP page, so a successful response is HTML. It is not a REST/JSON API. Tomcat's HTTP 500 error page is also HTML; inspect the root cause in the Tomcat console/logs.

## Troubleshooting

- `An invalid character [32] was present in the Cookie value`: Tomcat 11 enforces RFC 6265, so cookie values cannot contain spaces. `EnquiryServlet` now URL-encodes the name before storing it in the cookie and `SessionServlet` decodes it.

- `No suitable driver found`: check that `mysql-connector-j-9.4.0.jar` is inside `WEB-INF/lib`, rebuild and redeploy the WAR. This version also explicitly loads `com.mysql.cj.jdbc.Driver`.
- `Access denied for user`: correct `db.username` and `db.password`.
- `Unknown database`: run `database/schema.sql`.
- `Unknown column`: your table schema does not match the five column names above.
- Duplicate email: the sample schema enforces unique email; use a different email or handle the duplicate.

## Problem 3 routes

| Route | Method | What it does |
|---|---|---|
| `/student-form?id=ID` | GET | Loads one student into the form for editing (unknown ID goes back to the list with a message) |
| `/student-update` | POST | Validates and updates full_name, email, age and course, then redirects to `/students?message=updated` |
| `/student-delete` | POST | Deletes the student with the given ID, then redirects (a GET request is rejected with 405) |

Unknown IDs show "student not found" on the list page. A duplicate email shows a message on the edit form and keeps what you typed.
