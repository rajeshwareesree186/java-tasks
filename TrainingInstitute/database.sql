CREATE DATABASE IF NOT EXISTS training_institute_db;
USE training_institute_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    student_name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    phone VARCHAR(15),
    department VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_name VARCHAR(100),
    course_fee DECIMAL(10,2),
    duration INT
);

CREATE TABLE IF NOT EXISTS enrollments (
    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT,
    course_id INT,
    amount_paid DECIMAL(10,2),
    enrollment_status VARCHAR(30),
    CONSTRAINT fk_enrollment_student FOREIGN KEY (student_id)
        REFERENCES students(student_id) ON DELETE RESTRICT,
    CONSTRAINT fk_enrollment_course FOREIGN KEY (course_id)
        REFERENCES courses(course_id) ON DELETE RESTRICT
);

-- Optional sample records
INSERT INTO students (student_name, email, phone, department) VALUES
('Arun', 'arun@gmail.com', '9876543210', 'CSE'),
('Priya', 'priya@gmail.com', '9876543211', 'ECE'),
('Rahul', 'rahul@gmail.com', '9876543212', 'CSE');

INSERT INTO courses (course_name, course_fee, duration) VALUES
('Java Full Stack', 25000.00, 6),
('Python Programming', 15000.00, 3),
('Data Science', 30000.00, 8);
