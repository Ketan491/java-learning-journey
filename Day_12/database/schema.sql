CREATE DATABASE IF NOT EXISTS academy_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE academy_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(120) NOT NULL,
    email VARCHAR(254) NOT NULL UNIQUE,
    age TINYINT UNSIGNED NOT NULL,
    course VARCHAR(120) NULL,
    CONSTRAINT chk_students_age CHECK (age BETWEEN 16 AND 100)
);

-- academy_db may already contain the students table from another exercise.
-- Add only the missing assignment field; this preserves existing rows and columns.
SET @has_course_column := (
    SELECT COUNT(*)
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'students'
      AND column_name = 'course'
);
SET @course_ddl := IF(
    @has_course_column = 0,
    'ALTER TABLE students ADD COLUMN course VARCHAR(120) NULL',
    'SELECT 1'
);
PREPARE academy_course_column FROM @course_ddl;
EXECUTE academy_course_column;
DEALLOCATE PREPARE academy_course_column;

-- Widen text fields from the earlier table definition without changing stored data.
ALTER TABLE students
    MODIFY full_name VARCHAR(120) NOT NULL,
    MODIFY email VARCHAR(254) NOT NULL;
