-- WHERE: Filter individual student records
SELECT *
FROM students
WHERE age >= 20;

-- HAVING: Filter grouped results
SELECT course, COUNT(*) AS student_count
FROM students
GROUP BY course
HAVING COUNT(*) >= 2;