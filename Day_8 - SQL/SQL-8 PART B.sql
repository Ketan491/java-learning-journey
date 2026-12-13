
USE academy_db;

-- 5. Create courses table
CREATE TABLE courses (
    course_id INT PRIMARY KEY,
    course_name VARCHAR(100) NOT NULL,
    fee DECIMAL(10,2)
);

-- 6. Insert five records
INSERT INTO courses (course_id, course_name, fee)
VALUES
(1, 'Java', 15000),
(2, 'Python', 12000),
(3, 'Web Development', 18000),
(4, 'Data Science', 25000),
(5, 'C Programming', 8000);

-- 7. Filter and sort
SELECT *
FROM courses
WHERE fee > 10000
ORDER BY fee DESC;

-- 8A. Update course fee
UPDATE courses
SET fee = fee + 2000
WHERE course_id = 1;

-- 8B. Delete selected course
DELETE FROM courses
WHERE course_id = 5;

-- 9. Aggregate queries
SELECT
    COUNT(*) AS total_courses,
    AVG(fee) AS average_fee,
    MIN(fee) AS minimum_fee,
    MAX(fee) AS maximum_fee
FROM courses;

-- 10. Group students by course
SELECT
    course,
    COUNT(*) AS total_students
FROM students
GROUP BY course;

-- Verify courses table
SELECT * FROM courses;