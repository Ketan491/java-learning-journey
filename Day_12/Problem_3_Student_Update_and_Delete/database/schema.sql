-- Problem 1: Academy Student Registration
CREATE DATABASE IF NOT EXISTS academy_db;
USE academy_db;

-- If you already created an old students table WITHOUT AUTO_INCREMENT
-- (error: Field 'student_id' doesn't have a default value) and you do not
-- need its data, uncomment the next line to rebuild it correctly:
-- DROP TABLE IF EXISTS students;

CREATE TABLE IF NOT EXISTS students (
  student_id INT NOT NULL AUTO_INCREMENT,
  full_name  VARCHAR(120) NOT NULL,
  email      VARCHAR(150) NOT NULL,
  age        INT NOT NULL,
  course     VARCHAR(120) NOT NULL,
  PRIMARY KEY (student_id),
  UNIQUE KEY uk_students_email (email)
);

-- Verify the final structure (student_id must show auto_increment):
DESCRIBE students;
SELECT student_id, full_name, email, age, course FROM students;
