-- Check course description and class name
SELECT course_id, course_name, course_description, class_name
FROM courses;

-- Students with fees greater than 5000
SELECT s.full_name, s.course, c.fee
FROM students s
JOIN courses c ON s.course = c.course_name
WHERE c.fee > 5000;

-- Check interested subjects
SELECT student_id, full_name, interested_subject
FROM students;