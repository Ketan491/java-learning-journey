SELECT course, COUNT(*) AS student_count
FROM students
GROUP BY course
HAVING COUNT(*) >= 2;