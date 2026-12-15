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
    phone VARCHAR(20) NULL,
    age INT NOT NULL,
    course_id INT NOT NULL,
    PRIMARY KEY (student_id),
    CONSTRAINT uq_students_email UNIQUE (email),
    CONSTRAINT fk_students_course FOREIGN KEY (course_id)
        REFERENCES courses (course_id)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE = InnoDB;

-- Add phone to the existing Day_11 students table only when it is missing.
SET @phone_column_exists = (
    SELECT COUNT(*)
    FROM information_schema.columns
    WHERE table_schema = DATABASE()
      AND table_name = 'students'
      AND column_name = 'phone'
);
SET @phone_column_ddl = IF(
    @phone_column_exists = 0,
    'ALTER TABLE students ADD COLUMN phone VARCHAR(20) NULL AFTER email',
    'SELECT ''phone column already exists'' AS setup_status'
);
PREPARE phone_column_statement FROM @phone_column_ddl;
EXECUTE phone_column_statement;
DEALLOCATE PREPARE phone_column_statement;

-- Add starter courses only when the names are not already present.
INSERT INTO courses (course_name, duration)
SELECT seed.course_name, seed.duration
FROM (
    SELECT 'Database Fundamentals' AS course_name, 12 AS duration
    UNION ALL SELECT 'Web Development', 16
    UNION ALL SELECT 'Python Programming', 14
) AS seed
WHERE NOT EXISTS (
    SELECT 1 FROM courses AS c WHERE c.course_name = seed.course_name
);

-- Useful result grids for checking the installed data and available course IDs.
SELECT student_id, full_name, email, phone, age, course_id
FROM students
ORDER BY student_id;

SELECT course_id, course_name, duration
FROM courses
ORDER BY course_id;

SELECT c.course_id, c.course_name, COUNT(s.student_id) AS student_count
FROM courses AS c
LEFT JOIN students AS s ON s.course_id = c.course_id
GROUP BY c.course_id, c.course_name
ORDER BY c.course_id;
