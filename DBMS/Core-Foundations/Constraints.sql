USE dbms_learnings;

-- AUTO INCREMENT
CREATE TABLE IF NOT EXISTS users(
	user_id INT AUTO_INCREMENT,
    user_name VARCHAR(30),
    email VARCHAR(30),
    is_active BOOLEAN,
    account_balance DECIMAL,
    sign_up_date_time DATETIME,
    last_seen DATETIME,
    PRIMARY KEY(user_id,email)
);

-- NOT NULL
CREATE TABLE IF NOT EXISTS users(
	user_id INT AUTO_INCREMENT,
    user_name VARCHAR(30) NOT NULL,
    email VARCHAR(30) NOT NULL,
    is_active BOOLEAN,
    account_balance DECIMAL,
    sign_up_date_time DATETIME,
    last_seen DATETIME,
    PRIMARY KEY(user_id,email)
);

-- UNIQUE
CREATE TABLE IF NOT EXISTS users(
	user_id INT AUTO_INCREMENT,
    user_name VARCHAR(30) NOT NULL,
    email VARCHAR(30) NOT NULL UNIQUE,
    is_active BOOLEAN,
    account_balance DECIMAL,
    sign_up_date_time DATETIME,
    last_seen DATETIME,
    PRIMARY KEY(user_id)
);

-- CHECK
CREATE TABLE IF NOT EXISTS users(
	user_id INT AUTO_INCREMENT,
    user_name VARCHAR(30),
    email VARCHAR(30),
    age INT,
    is_active BOOLEAN,
    account_balance DECIMAL,
    sign_up_date_time DATETIME,
    last_seen DATETIME,
    
    PRIMARY KEY(user_id),
    UNIQUE KEY(email),
    CONSTRAINT `age_check` CHECK( age >= 18 )
);

-- DEFAULT
CREATE TABLE IF NOT EXISTS users(
	user_id INT AUTO_INCREMENT,
    user_name VARCHAR(30),
    email VARCHAR(30),
    age INT,
    is_active BOOLEAN DEFAULT TRUE,
    account_balance DECIMAL DEFAULT 0.0,
    sign_up_date_time DATETIME,
    last_seen DATETIME,
    
    PRIMARY KEY(user_id),
    UNIQUE KEY(email),
    CONSTRAINT `age_check` CHECK( age >= 18 )
);

INSERT INTO users (
user_name,
email,
age
) VALUES (
'Santhose H.M',
'santhose@gmail.com',
18
),(
'Hayagreevan S.',
'hayagreevan@gmail.com',
18
);

SELECT * FROM users;