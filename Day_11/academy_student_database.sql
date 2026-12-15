CREATE DATABASE IF NOT EXISTS academy_db;
USE academy_db;
CREATE TABLE IF NOT EXISTS courses (
  course_id INT NOT NULL AUTO_INCREMENT,
  course_name VARCHAR(100) NOT NULL,
  duration SMALLINT UNSIGNED NULL,
  PRIMARY KEY (course_id)
) ENGINE = InnoDB;
CREATE TABLE IF NOT EXISTS students (
  student_id INT NOT NULL AUTO_INCREMENT,
  full_name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL,
  age INT NULL,
  course_id INT NOT NULL,
  PRIMARY KEY (student_id),
  CONSTRAINT uq_students_email UNIQUE (email),
  CONSTRAINT fk_students_course FOREIGN KEY (course_id) REFERENCES courses (course_id) ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE = InnoDB;
-- Insert three courses only when that course name is not already present.
INSERT INTO courses (course_name, duration)
SELECT seed.course_name,
  seed.duration
FROM (
    SELECT 'Database Fundamentals' AS course_name,
      12 AS duration
    UNION ALL
    SELECT 'Web Development',
      16
    UNION ALL
    SELECT 'Python Programming',
      14
  ) AS seed
WHERE NOT EXISTS (
    SELECT 1
    FROM courses AS c
    WHERE c.course_name = seed.course_name
  );
-- Insert six students only when that email is not already present.
INSERT INTO students (full_name, email, age, course_id)
SELECT seed.full_name,
  seed.email,
  seed.age,
  (
    SELECT c.course_id
    FROM courses AS c
    WHERE c.course_name = seed.course_name
    ORDER BY c.course_id
    LIMIT 1
  )
FROM (
    SELECT 'Aarav Shah' AS full_name,
      'aarav.shah@example.com' AS email,
      19 AS age,
      'Database Fundamentals' AS course_name
    UNION ALL
    SELECT 'Diya Patel',
      'diya.patel@example.com',
      20,
      'Web Development'
    UNION ALL
    SELECT 'Kabir Mehta',
      'kabir.mehta@example.com',
      18,
      'Database Fundamentals'
    UNION ALL
    SELECT 'Anaya Rao',
      'anaya.rao@example.com',
      21,
      'Python Programming'
    UNION ALL
    SELECT 'Vivaan Nair',
      'vivaan.nair@example.com',
      22,
      'Web Development'
    UNION ALL
    SELECT 'Isha Desai',
      'isha.desai@example.com',
      19,
      'Python Programming'
  ) AS seed
WHERE NOT EXISTS (
    SELECT 1
    FROM students AS s
    WHERE s.email = seed.email
  );
-- 1. List all students and their course names.
SELECT s.student_id,
  s.full_name,
  s.email,
  s.age,
  c.course_name
FROM students AS s
  JOIN courses AS c ON c.course_id = s.course_id
ORDER BY s.student_id;
-- 2. Search for a student by email (edit the email value as needed).
SELECT student_id,
  full_name,
  email,
  age,
  course_id
FROM students
WHERE email = 'aarav.shah@example.com';
-- 3. Filter students by course (edit the course name as needed).
SELECT s.student_id,
  s.full_name,
  s.email,
  s.age,
  c.course_name
FROM students AS s
  JOIN courses AS c ON c.course_id = s.course_id
WHERE c.course_name = 'Database Fundamentals'
ORDER BY s.full_name;
-- 4. Sort students by age, youngest first.
SELECT student_id,
  full_name,
  email,
  age,
  course_id
FROM students
ORDER BY age ASC,
  full_name ASC;
-- 5. Count students per course, including courses with no students.
SELECT c.course_id,
  c.course_name,
  COUNT(s.student_id) AS student_count
FROM courses AS c
  LEFT JOIN students AS s ON s.course_id = c.course_id
GROUP BY c.course_id,
  c.course_name
ORDER BY c.course_id;
-- Verify duplicate-email and invalid-course foreign-key constraints.
-- The handlers catch the expected MySQL errors and allow the script to finish.
DELIMITER $$ DROP PROCEDURE IF EXISTS test_academy_student_constraints_hour6 $$ CREATE PROCEDURE test_academy_student_constraints_hour6() BEGIN
DECLARE duplicate_email_rejected BOOLEAN DEFAULT FALSE;
DECLARE invalid_course_rejected BOOLEAN DEFAULT FALSE;
DECLARE valid_course_id INT;
SELECT course_id INTO valid_course_id
FROM courses
WHERE course_name = 'Database Fundamentals'
ORDER BY course_id
LIMIT 1;
BEGIN
DECLARE CONTINUE HANDLER FOR 1062
SET duplicate_email_rejected = TRUE;
INSERT INTO students (full_name, email, age, course_id)
VALUES (
    'Duplicate Email Test',
    'aarav.shah@example.com',
    20,
    valid_course_id
  );
END;
IF duplicate_email_rejected THEN
SELECT 'PASS: duplicate email was rejected' AS constraint_test;
ELSE
DELETE FROM students
WHERE email = 'aarav.shah@example.com'
  AND full_name = 'Duplicate Email Test';
SIGNAL SQLSTATE '45000'
SET MESSAGE_TEXT = 'FAIL: duplicate email was unexpectedly accepted';
END IF;
BEGIN
DECLARE CONTINUE HANDLER FOR 1452
SET invalid_course_rejected = TRUE;
INSERT INTO students (full_name, email, age, course_id)
VALUES (
    'Invalid Course Test',
    'invalid.course.hour6@example.com',
    20,
    -1
  );
END;
IF invalid_course_rejected THEN
SELECT 'PASS: invalid course_id was rejected' AS constraint_test;
ELSE
DELETE FROM students
WHERE email = 'invalid.course.hour6@example.com';
SIGNAL SQLSTATE '45000'
SET MESSAGE_TEXT = 'FAIL: invalid course_id was unexpectedly accepted';
END IF;
END $$ CALL test_academy_student_constraints_hour6() $$ DROP PROCEDURE test_academy_student_constraints_hour6 $$ DELIMITER;
