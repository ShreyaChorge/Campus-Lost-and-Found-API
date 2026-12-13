-- Campus Lost & Found Management System
-- Database creation script

CREATE DATABASE IF NOT EXISTS campus_lost_found;

USE campus_lost_found;

-- Student Table
CREATE TABLE IF NOT EXISTS students (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'STUDENT'
);

-- Items Table
CREATE TABLE IF NOT EXISTS items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    item_name VARCHAR(255) NOT NULL,
    description TEXT,
    category VARCHAR(100) NOT NULL,
    location VARCHAR(255),
    contact_details VARCHAR(100),
    status VARCHAR(50) NOT NULL,
    student_id BIGINT,
    CONSTRAINT fk_item_student
        FOREIGN KEY (student_id)
        REFERENCES students(id)
);

-- Sample Student Records
-- Use BCrypt-encoded passwords when inserting real accounts.
-- Students should normally register through the API.

-- Sample Item Records
-- Add actual student_id values after registering students.

-- View Students
SELECT id, name, email, role FROM students;

-- View Items
SELECT * FROM items;