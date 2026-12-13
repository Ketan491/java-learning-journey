-- 1. Display unique courses
SELECT DISTINCT course
FROM students;

-- 2. Count total students
SELECT COUNT(*) AS total_students
FROM students;

-- 3. Count students in each course
SELECT course, COUNT(*) AS student_count
FROM students
GROUP BY course;

-- 4. Calculate average age
SELECT AVG(age) AS average_age
FROM students;
