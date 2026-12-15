-- Problem 1: Academy Student Registration
CREATE DATABASE IF NOT EXISTS academy_db;
USE academy_db;
CREATE TABLE IF NOT EXISTS students (
  student_id INT NOT NULL AUTO_INCREMENT,
  full_name VARCHAR(120) NOT NULL,
  email VARCHAR(150) NOT NULL,
  age INT NOT NULL,
  course VARCHAR(120) NOT NULL,
  PRIMARY KEY (student_id),
  UNIQUE KEY uk_students_email (email)
);
DESCRIBE students;
SELECT student_id,
  full_name,
  email,
  age,
  course
FROM students;
