USE dbms_learnings;

--- Create table
CREATE TABLE IF NOT EXISTS users(
	user_id INT,
    user_name VARCHAR(30),
    email VARCHAR(30),
    is_active BOOLEAN,
    account_balance DECIMAL,
    sign_up_date_time DATETIME,
    last_seen DATETIME
);

-- Show tables
SHOW TABLES;

-- Drop tables
 DROP TABLE IF EXISTS users;


-- Insert table
INSERT INTO users(
    user_id,
    email,
    is_active,
    account_balance,
    sign_up_date_time,
    last_seen
) VALUES
(
    1,
    'arun.kumar@example.com',
    TRUE,
    2500.75,
    '2026-01-15 09:30:00',
    '2026-11-29 18:45:12'
),
(
    2,
    'priya.sharma@example.com',
    FALSE,
    0.00,
    '2026-03-08 14:20:45',
    '2026-06-02 11:05:30'
);

-- Select
SELECT * FROM users;

-- Alter
ALTER TABLE users_demo RENAME TO user_demo; 





