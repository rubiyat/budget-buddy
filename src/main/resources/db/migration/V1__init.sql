-- =============================================================================
-- Flyway Database Migration: V1__init.sql
-- Budget Buddy Schema Initialization
-- =============================================================================

-- 1. Users Table
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    email VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    role VARCHAR(50) NOT NULL DEFAULT 'ROLE_USER',
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_users_email ON users(email);

-- 2. Accounts Table
CREATE TABLE accounts (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(50) NOT NULL,
    balance NUMERIC(15, 2) NOT NULL DEFAULT 0.00,
    currency VARCHAR(3) NOT NULL DEFAULT 'USD',
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_accounts_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX idx_accounts_user_id ON accounts(user_id);

-- 3. Categories Table
CREATE TABLE categories (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT,
    name VARCHAR(100) NOT NULL,
    type VARCHAR(50) NOT NULL,
    icon VARCHAR(50),
    color VARCHAR(20),
    is_default BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_categories_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE INDEX idx_categories_user_id ON categories(user_id);
CREATE INDEX idx_categories_type ON categories(type);

-- 4. Transactions Table
CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    account_id BIGINT NOT NULL,
    category_id BIGINT,
    amount NUMERIC(15, 2) NOT NULL,
    type VARCHAR(50) NOT NULL,
    transaction_date TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    description VARCHAR(255) NOT NULL,
    notes TEXT,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_transactions_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_transactions_account FOREIGN KEY (account_id) REFERENCES accounts(id) ON DELETE CASCADE,
    CONSTRAINT fk_transactions_category FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL
);

CREATE INDEX idx_transactions_user_date ON transactions(user_id, transaction_date DESC);
CREATE INDEX idx_transactions_account_id ON transactions(account_id);
CREATE INDEX idx_transactions_category_id ON transactions(category_id);

-- 5. Budgets Table
CREATE TABLE budgets (
    id BIGSERIAL PRIMARY KEY,
    user_id BIGINT NOT NULL,
    category_id BIGINT,
    amount NUMERIC(15, 2) NOT NULL,
    period VARCHAR(50) NOT NULL DEFAULT 'MONTHLY',
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_budgets_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_budgets_category FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL
);

CREATE INDEX idx_budgets_user_id ON budgets(user_id);
CREATE INDEX idx_budgets_category_id ON budgets(category_id);
CREATE INDEX idx_budgets_user_date_range ON budgets(user_id, start_date, end_date);

-- Insert Default Global Categories (System Templates)
INSERT INTO categories (user_id, name, type, icon, color, is_default, created_at, updated_at)
VALUES
    (NULL, 'Salary', 'INCOME', 'briefcase', '#10B981', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Investments', 'INCOME', 'trending-up', '#059669', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Freelance', 'INCOME', 'code', '#34D399', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Housing & Rent', 'EXPENSE', 'home', '#EF4444', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Groceries', 'EXPENSE', 'shopping-cart', '#F59E0B', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Dining Out', 'EXPENSE', 'utensils', '#F97316', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Utilities', 'EXPENSE', 'zap', '#6366F1', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Transportation', 'EXPENSE', 'car', '#3B82F6', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Entertainment', 'EXPENSE', 'film', '#8B5CF6', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Health & Medical', 'EXPENSE', 'heart-pulse', '#EC4899', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Shopping', 'EXPENSE', 'shopping-bag', '#14B8A6', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
