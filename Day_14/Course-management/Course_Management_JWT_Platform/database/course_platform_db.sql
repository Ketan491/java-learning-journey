CREATE DATABASE IF NOT EXISTS course_platform_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE course_platform_db;

-- Tables are also managed by Spring Data JPA (ddl-auto=update).
-- This script is safe for a fresh classroom database. It does not drop existing data.

CREATE TABLE IF NOT EXISTS users (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  full_name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  role VARCHAR(20) NOT NULL DEFAULT 'STUDENT',
  enabled BOOLEAN NOT NULL DEFAULT TRUE,
  created_at DATETIME(6) NOT NULL,
  updated_at DATETIME(6) NOT NULL
);

CREATE TABLE IF NOT EXISTS courses (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(150) NOT NULL,
  description VARCHAR(2000) NOT NULL,
  category VARCHAR(80) NOT NULL,
  duration_hours INT NOT NULL,
  price DECIMAL(10,2) NOT NULL,
  published BOOLEAN NOT NULL DEFAULT TRUE,
  created_at DATETIME(6) NOT NULL,
  updated_at DATETIME(6) NOT NULL
);

CREATE TABLE IF NOT EXISTS enrollments (
  id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
  user_id BIGINT NOT NULL,
  course_id BIGINT NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'ENROLLED',
  enrolled_at DATETIME(6) NOT NULL,
  CONSTRAINT fk_enrollment_user FOREIGN KEY (user_id) REFERENCES users(id),
  CONSTRAINT fk_enrollment_course FOREIGN KEY (course_id) REFERENCES courses(id),
  CONSTRAINT uk_enrollment_user_course UNIQUE (user_id, course_id)
);

INSERT INTO courses (title, description, category, duration_hours, price, published, created_at, updated_at)
SELECT 'Java Full Stack Development', 'Core Java, Spring Boot, REST APIs, MySQL and frontend integration.', 'Full Stack', 120, 8500.00, TRUE, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title='Java Full Stack Development');
INSERT INTO courses (title, description, category, duration_hours, price, published, created_at, updated_at)
SELECT 'Angular Frontend Development', 'Build responsive single-page applications using Angular, TypeScript and RxJS.', 'Frontend', 40, 4500.00, TRUE, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title='Angular Frontend Development');
INSERT INTO courses (title, description, category, duration_hours, price, published, created_at, updated_at)
SELECT 'React.js Development', 'Learn React components, hooks, routing, state management and API integration.', 'Frontend', 40, 4500.00, TRUE, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title='React.js Development');
INSERT INTO courses (title, description, category, duration_hours, price, published, created_at, updated_at)
SELECT 'Software Testing and QA', 'Manual testing, test design, Selenium, TestNG and automation fundamentals.', 'Testing', 60, 5000.00, TRUE, NOW(), NOW()
WHERE NOT EXISTS (SELECT 1 FROM courses WHERE title='Software Testing and QA');
