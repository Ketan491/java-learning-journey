CREATE DATABASE academy_db;

USE academy_db;

CREATE TABLE students (
    student_id INT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) UNIQUE,
    age INT,
    course VARCHAR(60)
);