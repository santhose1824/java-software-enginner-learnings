USE db_design_learnings;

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