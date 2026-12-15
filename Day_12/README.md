# Academy Student Registration

A beginner-friendly JSP, Jakarta Servlet, and JDBC application for registering academy students.

## Technologies

Java 21, Maven 3.10.2, JSP, Jakarta Servlet 6.1, JDBC, MySQL Connector/J, MySQL, and Apache Tomcat 11.

## Project structure

```text
src/main/java/com/academy/
  dao/StudentDAO.java
  model/Student.java
  servlet/StudentServlet.java
  servlet/StudentListServlet.java
src/main/webapp/
  index.jsp
  register.jsp
  students.jsp
  styles.css
database/schema.sql
```

## Database setup

In MySQL Workbench, connect to your local MySQL server and run `database/schema.sql`. It creates `academy_db` and the `students` table when absent. If the table exists from an earlier exercise, the script adds the missing `course` field and widens the name/email fields while preserving existing rows and columns. The email field has a unique constraint, so duplicates are rejected by MySQL. The script does not delete existing rows.

Set these environment variables in the terminal used to run Tomcat; do not commit credentials:

```powershell
$env:ACADEMY_DB_USER = "your_mysql_username"
$env:ACADEMY_DB_PASSWORD = "your_mysql_password"
# Optional; defaults to jdbc:mysql://127.0.0.1:3306/academy_db?serverTimezone=UTC
$env:ACADEMY_DB_URL = "jdbc:mysql://127.0.0.1:3306/academy_db?serverTimezone=UTC"
```

## Build

From this directory run `mvn clean package`. The resulting WAR is `target\Day_12.war`.

## Tomcat 11

With Tomcat 11 installed at `D:\Ketan\Applications\apache-tomcat-11.0.29`, copy `target\Day_12.war` into its `webapps` directory. Set the database environment variables in the same session, then run `bin\startup.bat`. Open `http://localhost:8080/Day_12/`. Run `bin\shutdown.bat` to stop Tomcat cleanly.

## Use and verify

Open the homepage, choose **Register a student**, and submit full name, email, age (16–100), and course. A successful registration redirects to the student list. Blank fields, invalid email, invalid age, and duplicate email are rejected with a helpful message. To confirm rows in Workbench, run `SELECT * FROM academy_db.students;`.
