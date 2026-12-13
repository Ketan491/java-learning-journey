SELECT
    s.student_id,
    s.full_name,
    s.email,
    s.age,
    c.course_name,
    c.fee,
    c.description,
    c.class_name
FROM students s
INNER JOIN courses c
ON s.course_id = c.course_id
WHERE c.fee > 5000;