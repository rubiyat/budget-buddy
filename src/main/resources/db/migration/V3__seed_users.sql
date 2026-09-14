-- =============================================================================
-- Flyway Migration: V3__seed_users.sql
-- Seeds demo users with BCrypt hashed passwords
--
-- CREDENTIALS (for testing/development only):
-- ┌─────────────────────────────────┬──────────────┬────────────┐
-- │ Email                           │ Password     │ Role       │
-- ├─────────────────────────────────┼──────────────┼────────────┤
-- │ admin@budgetbuddy.com           │ Admin@1234   │ ROLE_ADMIN │
-- │ john.doe@budgetbuddy.com        │ User@1234    │ ROLE_USER  │
-- │ jane.smith@budgetbuddy.com      │ User@1234    │ ROLE_USER  │
-- └─────────────────────────────────┴──────────────┴────────────┘
--
-- BCrypt hashes generated with strength 10
-- NEVER use these credentials in production!
-- =============================================================================

-- Clean existing seed users (safe re-run)
DELETE FROM users WHERE email IN (
    'admin@budgetbuddy.com',
    'john.doe@budgetbuddy.com',
    'jane.smith@budgetbuddy.com'
);

-- Insert Seed Users
-- Password: Admin@1234  → BCrypt(10)
INSERT INTO users (email, password_hash, first_name, last_name, role, is_active, created_at, updated_at)
VALUES (
    'admin@budgetbuddy.com',
    '.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi.',
    'System',
    'Admin',
    'ROLE_ADMIN',
    TRUE,
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

-- Password: User@1234  → BCrypt(10)
INSERT INTO users (email, password_hash, first_name, last_name, role, is_active, created_at, updated_at)
VALUES (
    'john.doe@budgetbuddy.com',
    '',
    'John',
    'Doe',
    'ROLE_USER',
    TRUE,
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

INSERT INTO users (email, password_hash, first_name, last_name, role, is_active, created_at, updated_at)
VALUES (
    'jane.smith@budgetbuddy.com',
    '',
    'Jane',
    'Smith',
    'ROLE_USER',
    TRUE,
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);

-- Verify inserted users
-- SELECT id, email, first_name, last_name, role, is_active FROM users;
