-- Tech Forge Academy - Spring Boot Student API sample database
-- MySQL 8.0+
-- Import this file in MySQL Workbench or run it using the MySQL command line.

CREATE DATABASE IF NOT EXISTS academy_springboot_db;
USE academy_springboot_db;

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    student_id BIGINT NOT NULL AUTO_INCREMENT,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(120) NOT NULL,
    age INT NOT NULL,
    course VARCHAR(80) NOT NULL,
    PRIMARY KEY (student_id),
    UNIQUE KEY uk_students_email (email)
);

INSERT INTO students (full_name, email, age, course) VALUES
('Aarav Sharma', 'aarav.sharma@example.com', 21, 'Java Full Stack'),
('Isha Patil', 'isha.patil@example.com', 22, 'Spring Boot'),
('Rohan Deshmukh', 'rohan.deshmukh@example.com', 20, 'Angular'),
('Ananya Kulkarni', 'ananya.kulkarni@example.com', 23, 'React JS'),
('Vivaan Joshi', 'vivaan.joshi@example.com', 21, 'Java Full Stack'),
('Saanvi More', 'saanvi.more@example.com', 24, 'Software Testing'),
('Aditya Pawar', 'aditya.pawar@example.com', 22, 'Spring Boot'),
('Mira Shah', 'mira.shah@example.com', 20, 'Python'),
('Kabir Nair', 'kabir.nair@example.com', 25, 'Java Full Stack'),
('Diya Gupta', 'diya.gupta@example.com', 21, 'Data Analytics'),
('Arjun Mehta', 'arjun.mehta@example.com', 23, 'React JS'),
('Sara Khan', 'sara.khan@example.com', 22, 'Angular'),
('Atharva Jadhav', 'atharva.jadhav@example.com', 19, 'Java Full Stack'),
('Kiara Fernandes', 'kiara.fernandes@example.com', 24, 'Software Testing'),
('Omkar Sawant', 'omkar.sawant@example.com', 21, 'Spring Boot');

SELECT * FROM students ORDER BY student_id;
