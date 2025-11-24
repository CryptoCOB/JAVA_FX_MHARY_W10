-- MySQL Database Setup Script for Employment Application
-- Run this script in your MySQL client to create the database and table

CREATE DATABASE IF NOT EXISTS employmentdb;

USE employmentdb;

CREATE TABLE IF NOT EXISTS applicants (
    id INT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255),
    address VARCHAR(255),
    contact VARCHAR(255),
    email VARCHAR(255),
    education VARCHAR(255),
    gender VARCHAR(20),
    date_available VARCHAR(50),
    desired_position VARCHAR(255),
    desired_salary VARCHAR(255),
    work_auth VARCHAR(10),
    relatives VARCHAR(10),
    explanation VARCHAR(255),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Verify the table was created
DESCRIBE applicants;

-- You can also run this to insert a test row:
INSERT INTO applicants (full_name, address, contact, email, education, gender, date_available, desired_position, desired_salary, work_auth, relatives, explanation)
VALUES ('John Test', '123 Main St', '555-1234', 'john@test.com', 'Bachelor', 'Male', '2025-01-15', 'Software Engineer', '80000', 'Yes', 'No', 'Experienced developer');

-- View inserted data
SELECT * FROM applicants;

