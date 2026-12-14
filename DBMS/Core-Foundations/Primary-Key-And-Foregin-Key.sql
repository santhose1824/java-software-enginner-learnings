USE dbms_learnings;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS users;

-- Primary Key
CREATE TABLE IF NOT EXISTS users(
	user_id INT,
    user_name VARCHAR(30),
    email VARCHAR(30),
    is_active BOOLEAN,
    account_balance DECIMAL,
    sign_up_date_time DATETIME,
    last_seen DATETIME,
    PRIMARY KEY(user_id,email)
);


-- Forigen Key

CREATE TABLE IF NOT EXISTS orders(
	order_id INT,
    user_id INT REFERENCES users(user_id),
    date_order DATE,
    amount decimal,
    PRIMARY KEY(order_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);
