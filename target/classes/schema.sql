-- Create database and use it
CREATE DATABASE IF NOT EXISTS srms;
USE srms;

-- Users table
DROP TABLE IF EXISTS users;
CREATE TABLE users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  username VARCHAR(50) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  role ENUM('teacher','student') NOT NULL
);

-- Students table
DROP TABLE IF EXISTS students;
CREATE TABLE students (
  roll_no VARCHAR(20) PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  class VARCHAR(50) NOT NULL
);

-- Results table
DROP TABLE IF EXISTS results;
CREATE TABLE results (
  roll_no VARCHAR(20) NOT NULL,
  subject VARCHAR(100) NOT NULL,
  marks INT NOT NULL,
  PRIMARY KEY (roll_no, subject),
  FOREIGN KEY (roll_no) REFERENCES students(roll_no) ON DELETE CASCADE
);

-- Demo users with realistic names
INSERT INTO users (username, password, role) VALUES
('arjun.mishra', 'Arjun@123', 'teacher'),
('ritika.sharma', 'Ritika@123', 'teacher'),
('ananya.singh', 'Ananya@123', 'student'),
('rohan.mehta', 'Rohan@123', 'student'),
('neha.gupta', 'Neha@123', 'student');

-- Demo students
INSERT INTO students (roll_no, name, class) VALUES
('S001', 'Ananya Singh', 'BSc-IT Sem 5'),
('S002', 'Rohan Mehta', 'BSc-IT Sem 5'),
('S003', 'Neha Gupta', 'BSc-IT Sem 5'),
('S004', 'Vikram Patel', 'BSc-IT Sem 5'),
('S005', 'Priya Sharma', 'BSc-IT Sem 5');

-- Demo results for students
INSERT INTO results (roll_no, subject, marks) VALUES
-- Ananya
('S001','Mathematics', 85),
('S001','Java Programming', 92),
('S001','Database Systems', 88),
('S001','Networking', 80),
('S001','Operating Systems', 90),

-- Rohan
('S002','Mathematics', 78),
('S002','Java Programming', 85),
('S002','Database Systems', 80),
('S002','Networking', 82),
('S002','Operating Systems', 79),

-- Neha
('S003','Mathematics', 88),
('S003','Java Programming', 90),
('S003','Database Systems', 85),
('S003','Networking', 87),
('S003','Operating Systems', 89),

-- Vikram
('S004','Mathematics', 65),
('S004','Java Programming', 70),
('S004','Database Systems', 68),
('S004','Networking', 72),
('S004','Operating Systems', 66),

-- Priya
('S005','Mathematics', 90),
('S005','Java Programming', 95),
('S005','Database Systems', 92),
('S005','Networking', 88),
('S005','Operating Systems', 91);
