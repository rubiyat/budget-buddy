-- =============================================================================
-- Flyway Migration: V4__seed_all_tables.sql
-- Complete seed data for ALL tables
--
-- TABLE ORDER (respects FK constraints):
--   1. users        (no FK dependencies)
--   2. categories   (depends on users — NULL = global)
--   3. accounts     (depends on users)
--   4. transactions (depends on users, accounts, categories)
--   5. budgets      (depends on users, categories)
--
-- TEST CREDENTIALS:
--   admin@budgetbuddy.com    / Admin@1234   (ROLE_ADMIN)
--   john.doe@budgetbuddy.com / User@1234    (ROLE_USER)
--   jane.smith@budgetbuddy.com / User@1234  (ROLE_USER)
--
-- NOTE: BCrypt hashes below use strength=10
--   Admin@1234 hash → $2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi.
--   User@1234  hash → $2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG
--
-- IMPORTANT: Replace BCrypt hashes before production use!
-- Generate: new BCryptPasswordEncoder(10).encode("yourpassword")
-- =============================================================================

-- =============================================================================
-- CLEAN UP (safe re-run — delete in reverse FK order)
-- =============================================================================
DELETE FROM budgets      WHERE user_id IN (SELECT id FROM users WHERE email IN ('admin@budgetbuddy.com','john.doe@budgetbuddy.com','jane.smith@budgetbuddy.com'));
DELETE FROM transactions WHERE user_id IN (SELECT id FROM users WHERE email IN ('admin@budgetbuddy.com','john.doe@budgetbuddy.com','jane.smith@budgetbuddy.com'));
DELETE FROM accounts     WHERE user_id IN (SELECT id FROM users WHERE email IN ('admin@budgetbuddy.com','john.doe@budgetbuddy.com','jane.smith@budgetbuddy.com'));
DELETE FROM categories   WHERE user_id IN (SELECT id FROM users WHERE email IN ('admin@budgetbuddy.com','john.doe@budgetbuddy.com','jane.smith@budgetbuddy.com'));
DELETE FROM users        WHERE email IN ('admin@budgetbuddy.com','john.doe@budgetbuddy.com','jane.smith@budgetbuddy.com');

-- =============================================================================
-- 1. USERS
-- =============================================================================
INSERT INTO users (email, password_hash, first_name, last_name, role, is_active, created_at, updated_at)
VALUES
    -- Admin user  | password: Admin@1234
    (
        'admin@budgetbuddy.com',
        '$2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi.',
        'System', 'Admin', 'ROLE_ADMIN', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    -- Regular user 1  | password: User@1234
    (
        'john.doe@budgetbuddy.com',
        '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG',
        'John', 'Doe', 'ROLE_USER', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    -- Regular user 2  | password: User@1234
    (
        'jane.smith@budgetbuddy.com',
        '$2a$10$dXJ3SW6G7P50lGmMkkmwe.20cQQubK3.HZWzG3YB1tlRy.fqvM/BG',
        'Jane', 'Smith', 'ROLE_USER', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    );

-- =============================================================================
-- 2. CATEGORIES (user-specific — references seeded users above)
-- =============================================================================

-- John Doe custom categories
INSERT INTO categories (user_id, name, type, icon, color, is_default, created_at, updated_at)
VALUES
    ((SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'), 'Side Business',   'INCOME',  'briefcase-business', '#0D9488', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ((SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'), 'Pet Expenses',    'EXPENSE', 'paw-print',          '#78350F', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ((SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'), 'Gym & Fitness',   'EXPENSE', 'dumbbell',           '#4338CA', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Jane Smith custom categories
INSERT INTO categories (user_id, name, type, icon, color, is_default, created_at, updated_at)
VALUES
    ((SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'), 'Tutoring Income', 'INCOME',  'graduation-cap', '#7C3AED', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ((SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'), 'Beauty & Care',   'EXPENSE', 'sparkles',       '#BE185D', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ((SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'), 'Books & Courses', 'EXPENSE', 'book-open',      '#1D4ED8', FALSE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- =============================================================================
-- 3. ACCOUNTS
-- =============================================================================

-- John Doe accounts
INSERT INTO accounts (user_id, name, type, balance, currency, is_active, created_at, updated_at)
VALUES
    ((SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'), 'Main Checking',    'CHECKING',    5250.00,  'USD', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ((SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'), 'Savings Account',  'SAVINGS',     12800.00, 'USD', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ((SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'), 'Cash Wallet',      'CASH',        320.00,   'USD', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ((SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'), 'Visa Credit Card', 'CREDIT_CARD', -1450.00, 'USD', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Jane Smith accounts
INSERT INTO accounts (user_id, name, type, balance, currency, is_active, created_at, updated_at)
VALUES
    ((SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'), 'Personal Checking', 'CHECKING', 3800.00,  'USD', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ((SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'), 'Emergency Fund',    'SAVINGS',  8500.00,  'USD', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    ((SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'), 'Cash on Hand',      'CASH',     150.00,   'USD', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Admin accounts
INSERT INTO accounts (user_id, name, type, balance, currency, is_active, created_at, updated_at)
VALUES
    ((SELECT id FROM users WHERE email = 'admin@budgetbuddy.com'), 'Admin Checking',  'CHECKING', 9999.99, 'USD', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- =============================================================================
-- 4. TRANSACTIONS (John Doe — September 2026)
-- =============================================================================
INSERT INTO transactions (user_id, account_id, category_id, amount, type, transaction_date, description, notes, created_at, updated_at)
VALUES
    -- INCOME transactions
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Main Checking'),
        (SELECT id FROM categories WHERE name = 'Salary' AND user_id IS NULL),
        5000.00, 'INCOME', '2026-09-01 09:00:00+00', 'Monthly Salary - September',
        'Net salary after tax deductions', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Main Checking'),
        (SELECT id FROM categories WHERE name = 'Freelance' AND user_id IS NULL),
        750.00, 'INCOME', '2026-09-05 14:30:00+00', 'Freelance Web Project',
        'Frontend development for client ABC', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    -- EXPENSE transactions
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Main Checking'),
        (SELECT id FROM categories WHERE name = 'Housing & Rent' AND user_id IS NULL),
        1200.00, 'EXPENSE', '2026-09-02 10:00:00+00', 'Monthly Rent Payment',
        'Apartment rent for September', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Cash Wallet'),
        (SELECT id FROM categories WHERE name = 'Groceries' AND user_id IS NULL),
        185.50, 'EXPENSE', '2026-09-03 11:20:00+00', 'Weekly Grocery Shopping',
        'Walmart superstore weekly run', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Main Checking'),
        (SELECT id FROM categories WHERE name = 'Utilities' AND user_id IS NULL),
        95.00, 'EXPENSE', '2026-09-04 08:00:00+00', 'Electricity Bill',
        'August electricity bill', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Visa Credit Card'),
        (SELECT id FROM categories WHERE name = 'Dining Out' AND user_id IS NULL),
        68.00, 'EXPENSE', '2026-09-06 19:30:00+00', 'Dinner at Italian Restaurant',
        'Date night dinner', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Main Checking'),
        (SELECT id FROM categories WHERE name = 'Transportation' AND user_id IS NULL),
        45.00, 'EXPENSE', '2026-09-07 07:45:00+00', 'Monthly Bus Pass',
        'Public transit pass for September', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Visa Credit Card'),
        (SELECT id FROM categories WHERE name = 'Entertainment' AND user_id IS NULL),
        15.99, 'EXPENSE', '2026-09-08 20:00:00+00', 'Netflix Subscription',
        'Monthly streaming subscription', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Cash Wallet'),
        (SELECT id FROM categories WHERE name = 'Groceries' AND user_id IS NULL),
        92.30, 'EXPENSE', '2026-09-10 10:15:00+00', 'Grocery Top-Up',
        'Midweek grocery top-up from local store', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Visa Credit Card'),
        (SELECT id FROM categories WHERE name = 'Shopping' AND user_id IS NULL),
        210.00, 'EXPENSE', '2026-09-12 15:00:00+00', 'Clothing Purchase',
        'New work clothes from department store', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com') AND name = 'Main Checking'),
        (SELECT id FROM categories WHERE name = 'Health & Medical' AND user_id IS NULL),
        120.00, 'EXPENSE', '2026-09-13 09:00:00+00', 'Doctor Visit Copay',
        'Annual checkup and blood work', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    );

-- =============================================================================
-- 5. TRANSACTIONS (Jane Smith — September 2026)
-- =============================================================================
INSERT INTO transactions (user_id, account_id, category_id, amount, type, transaction_date, description, notes, created_at, updated_at)
VALUES
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com') AND name = 'Personal Checking'),
        (SELECT id FROM categories WHERE name = 'Salary' AND user_id IS NULL),
        4200.00, 'INCOME', '2026-09-01 09:00:00+00', 'Monthly Salary - September',
        'Net salary deposit', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com') AND name = 'Personal Checking'),
        (SELECT id FROM categories WHERE name = 'Groceries' AND user_id IS NULL),
        210.75, 'EXPENSE', '2026-09-03 12:00:00+00', 'Weekly Grocery Shopping',
        'Whole Foods weekly groceries', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com') AND name = 'Personal Checking'),
        (SELECT id FROM categories WHERE name = 'Housing & Rent' AND user_id IS NULL),
        1100.00, 'EXPENSE', '2026-09-02 08:00:00+00', 'Rent Payment September',
        'Studio apartment rent', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com') AND name = 'Cash on Hand'),
        (SELECT id FROM categories WHERE name = 'Dining Out' AND user_id IS NULL),
        42.50, 'EXPENSE', '2026-09-08 13:00:00+00', 'Lunch with Colleagues',
        'Team lunch at Thai restaurant', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com') AND name = 'Personal Checking'),
        (SELECT id FROM categories WHERE name = 'Transportation' AND user_id IS NULL),
        38.00, 'EXPENSE', '2026-09-06 07:30:00+00', 'Monthly Transit Pass',
        'September metro card', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM accounts WHERE user_id = (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com') AND name = 'Personal Checking'),
        (SELECT id FROM categories WHERE name = 'Utilities' AND user_id IS NULL),
        88.00, 'EXPENSE', '2026-09-05 08:00:00+00', 'Internet Bill',
        'High-speed fiber internet monthly', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    );

-- =============================================================================
-- 6. BUDGETS (John Doe — September 2026)
-- =============================================================================
INSERT INTO budgets (user_id, category_id, amount, period, start_date, end_date, created_at, updated_at)
VALUES
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Groceries' AND user_id IS NULL),
        400.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Dining Out' AND user_id IS NULL),
        200.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Entertainment' AND user_id IS NULL),
        100.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Shopping' AND user_id IS NULL),
        300.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Transportation' AND user_id IS NULL),
        150.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'john.doe@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Health & Medical' AND user_id IS NULL),
        200.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    );

-- =============================================================================
-- 7. BUDGETS (Jane Smith — September 2026)
-- =============================================================================
INSERT INTO budgets (user_id, category_id, amount, period, start_date, end_date, created_at, updated_at)
VALUES
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Groceries' AND user_id IS NULL),
        350.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Dining Out' AND user_id IS NULL),
        150.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Transportation' AND user_id IS NULL),
        100.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    ),
    (
        (SELECT id FROM users WHERE email = 'jane.smith@budgetbuddy.com'),
        (SELECT id FROM categories WHERE name = 'Entertainment' AND user_id IS NULL),
        80.00, 'MONTHLY', '2026-09-01', '2026-09-30', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP
    );
