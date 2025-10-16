CREATE SCHEMA IF NOT EXISTS expense;

-- Users Table
CREATE TABLE expense.users (
                       id SERIAL PRIMARY KEY,
                       email VARCHAR(100) UNIQUE NOT NULL,
                       password_hash VARCHAR(255) NOT NULL,
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Categories Table
CREATE TABLE expense.categories (
                            id SERIAL PRIMARY KEY,
                            user_id INT REFERENCES users(id),
                            name VARCHAR(50) NOT NULL,
                            created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Expenses Table
CREATE TABLE expense.expenses (
                          id SERIAL PRIMARY KEY,
                          user_id INT REFERENCES users(id),
                          category_id INT REFERENCES categories(id),
                          amount DECIMAL(12, 2) NOT NULL,
                          currency VARCHAR(3) NOT NULL,
                          spent_at DATE NOT NULL,
                          note TEXT,
                          created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Indexes for Optimized Queries
CREATE INDEX idx_expenses_user_date ON expense.expenses(user_id, spent_at);
