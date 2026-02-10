-- SQL query to create the table to hold all tasks and their information
CREATE TABLE Tasks (
    id BIGINT PRIMARY KEY AUTOINCREMENT,
    title VARCHAR(250) NOT NULL,
    description TEXT,
    completion BOOLEAN DEFAULT false,
    due_date DATETIME,
    priority VARCHAR(6)
);