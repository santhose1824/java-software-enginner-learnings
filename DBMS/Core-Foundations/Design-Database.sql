USE db_design_learnings;

-- Create the tables

CREATE TABLE IF NOT EXISTS students(
	student_id INT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    
    CONSTRAINT `unique_students_email` UNIQUE(email)
);

CREATE TABLE IF NOT EXISTS students_profile(
	student_id INT PRIMARY KEY,
    country_code CHAR(2) NULL,
    graduation_year INT NULL,
    
    CONSTRAINT `fk_student_student_profiles` FOREIGN KEY (student_id) REFERENCES students(student_id)
    ON DELETE CASCADE
    ON update RESTRICT
);

CREATE TABLE IF NOT EXISTS instructors(
	instructor_id INT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(255) NOT NULL,
    full_name VARCHAR(30) NOT NULL,
    
	CONSTRAINT `unique_instructors_email` UNIQUE(email)
);


CREATE TABLE IF NOT EXISTS courses(
	course_id INT AUTO_INCREMENT PRIMARY KEY,
    course_code INT NOT NULL,
    title VARCHAR(30) NOT NULL,
    instructor_id INT NOT NULL,
    base_price DECIMAL(10,2) NOT NULL,
    currency CHAR(3) NOT NULL,
    is_active TINYINT NOT NULL DEFAULT 1,
    
    
    CONSTRAINT `unqiue_courses_code` UNIQUE(course_code),
    CONSTRAINT `check_courses_currency` CHECK(currency IN ('INR','USD')),
    CONSTRAINT `check_course_prices` CHECK(base_price >=0),
    CONSTRAINT `fk_courses_instructors` FOREIGN KEY (instructor_id) REFERENCES instructors(instructor_id)
    ON DELETE RESTRICT
    ON UPDATE RESTRICT
);

CREATE TABLE IF NOT EXISTS enrollments(
	enrollment_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    enrolled_at DATETIME NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    
    
    CONSTRAINT `check_enrollment_status` CHECK(status in ('ACTIVE','COMPLETED','DROPPED')),
    CONSTRAINT `fk_enroll_student` 
			FOREIGN KEY(student_id) REFERENCES students(student_id)
            ON DELETE RESTRICT
            ON UPDATE RESTRICT,
	CONSTRAINT `fk_enroll_course`
				FOREIGN KEY(course_id) REFERENCES courses(course_id)
                ON DELETE RESTRICT
                ON UPDATE RESTRICT,
                
	CONSTRAINT `unique_enrollment` UNIQUE(student_id,course_id)
);


CREATE TABLE IF NOT EXISTS payments(
	payment_pk INT AUTO_INCREMENT PRIMARY KEY,
    payment_id VARCHAR(40) NOT NULL,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    currency CHAR(3) NOT NULL,
    status VARCHAR(40) NOT NULL,
    created_at DATETIME NOT NULL,
    paid_at DATETIME NULL,
    
    
    CONSTRAINT `unique_payments_payment_id` UNIQUE(payment_id),
    CONSTRAINT `check_payment_currency` CHECK(currency IN ('INR','USD')),
    CONSTRAINT `check_payment_amount` CHECK(amount >= 0),
    CONSTRAINT `check_payement_status` CHECK (status IN ('PENDING','PAID','REFUNDED')),
    
    CONSTRAINT `fk_payment_student` FOREIGN KEY
			(student_id) REFERENCES students(student_id)
            ON DELETE RESTRICT
            ON UPDATE RESTRICT,
	CONSTRAINT `fk_payment_course` FOREIGN KEY
			(course_id) REFERENCES courses(course_id)
            ON DELETE RESTRICT
            ON UPDATE RESTRICT
);

-- Insert the data into the tables


INSERT INTO students (email, full_name) VALUES
('arun@gmail.com', 'Arun Kumar'),
('priya@gmail.com', 'Priya Sharma'),
('rahul@gmail.com', 'Rahul Verma'),
('sneha@gmail.com', 'Sneha Reddy'),
('karthik@gmail.com', 'Karthik Raj');


INSERT INTO students_profile (student_id, country_code, graduation_year) VALUES
(1, 'IN', 2024),
(2, 'IN', 2025),
(3, 'US', 2023),
(4, 'IN', 2026),
(5, 'GB', 2024);


INSERT INTO instructors (email, full_name) VALUES
('john@gmail.com', 'John Mathew'),
('sarah@gmail.com', 'Sarah Wilson'),
('amit@gmail.com', 'Amit Sharma');


INSERT INTO courses
(course_code, title, instructor_id, base_price, currency, is_active)
VALUES
(101, 'Java Programming', 1, 4999.00, 'INR', 1),
(102, 'Spring Boot', 1, 5999.00, 'INR', 1),
(103, 'Database Design', 2, 3999.00, 'INR', 1),
(104, 'System Design', 3, 99.99, 'USD', 1),
(105, 'Data Structures', 2, 2999.00, 'INR', 0);


INSERT INTO enrollments
(student_id, course_id, enrolled_at, status)
VALUES
(1, 1, '2026-01-10 10:00:00', 'ACTIVE'),
(1, 2, '2026-01-12 11:00:00', 'ACTIVE'),
(2, 1, '2026-01-15 09:30:00', 'COMPLETED'),
(2, 3, '2026-02-01 12:00:00', 'ACTIVE'),
(3, 2, '2026-02-05 14:00:00', 'DROPPED'),
(3, 4, '2026-02-10 15:30:00', 'ACTIVE'),
(4, 3, '2026-02-15 10:00:00', 'COMPLETED'),
(4, 5, '2026-02-20 11:00:00', 'ACTIVE'),
(5, 1, '2026-03-01 13:00:00', 'ACTIVE'),
(5, 4, '2026-03-05 16:00:00', 'COMPLETED');


INSERT INTO payments
(payment_id, student_id, course_id, amount, currency, status, created_at, paid_at)
VALUES
('PAY-1001', 1, 1, 4999.00, 'INR', 'PAID', '2026-01-10 10:05:00', '2026-01-10 10:06:00'),
('PAY-1002', 1, 2, 5999.00, 'INR', 'PENDING', '2026-01-12 11:05:00', NULL),
('PAY-1003', 2, 1, 4999.00, 'INR', 'PAID', '2026-01-15 09:35:00', '2026-01-15 09:36:00'),
('PAY-1004', 2, 3, 3999.00, 'INR', 'PAID', '2026-02-01 12:05:00', '2026-02-01 12:06:00'),
('PAY-1005', 3, 2, 5999.00, 'INR', 'REFUNDED', '2026-02-05 14:05:00', '2026-02-05 14:10:00'),
('PAY-1006', 3, 4, 99.99, 'USD', 'PAID', '2026-02-10 15:35:00', '2026-02-10 15:36:00'),
('PAY-1007', 4, 3, 3999.00, 'INR', 'PAID', '2026-02-15 10:05:00', '2026-02-15 10:06:00'),
('PAY-1008', 4, 5, 2999.00, 'INR', 'PENDING', '2026-02-20 11:05:00', NULL),
('PAY-1009', 5, 1, 4999.00, 'INR', 'PAID', '2026-03-01 13:05:00', '2026-03-01 13:06:00'),
('PAY-1010', 5, 4, 99.99, 'USD', 'PAID', '2026-03-05 16:05:00', '2026-03-05 16:06:00');




	

