# Quick Run Guide

1. Start MySQL Server.
2. Execute `database/course_platform_db.sql` in MySQL Workbench.
3. Set your MySQL password in `src/main/resources/application.properties`.
4. Open a terminal in this project directory (same directory as `pom.xml`).
5. Run:
   ```bash
   mvn clean spring-boot:run
   ```
6. Import `postman/Course_Management_JWT_Collection.postman_collection.json` into Postman.
7. Run **Register Student**. The collection automatically saves the returned token in `token`.
8. Run **Get All Courses**. It should work with the saved Bearer token.
9. To test admin endpoints, register a second account, promote it in MySQL:
   ```sql
   USE course_platform_db;
   UPDATE users SET role='ADMIN' WHERE email='admin@example.com';
   ```
   Then login as that account and copy `accessToken` into Postman collection variable `adminToken`.
10. Use the ADMIN token for Create / Update / Delete course.

If a request returns 401, check the Authorization header and login again. If a student gets 403 on a course write operation, that is expected: those operations are ADMIN-only.
