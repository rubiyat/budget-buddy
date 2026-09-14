-- =============================================================================
-- Flyway Migration: V2__seed_default_categories.sql
-- Seeds global default categories (user_id = NULL = shared for all users)
-- =============================================================================

-- Clean any partial data first (safe to re-run)
DELETE FROM categories WHERE is_default = TRUE AND user_id IS NULL;

-- Insert Default Global Categories
INSERT INTO categories (user_id, name, type, icon, color, is_default, created_at, updated_at)
VALUES
    -- INCOME Categories
    (NULL, 'Salary',           'INCOME',  'briefcase',    '#10B981', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Investments',      'INCOME',  'trending-up',  '#059669', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Freelance',        'INCOME',  'code',         '#34D399', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Rental Income',    'INCOME',  'building',     '#16A34A', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Gift Received',    'INCOME',  'gift',         '#0EA5E9', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    -- EXPENSE Categories
    (NULL, 'Housing & Rent',   'EXPENSE', 'home',         '#EF4444', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Groceries',        'EXPENSE', 'shopping-cart','#F59E0B', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Dining Out',       'EXPENSE', 'utensils',     '#F97316', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Utilities',        'EXPENSE', 'zap',          '#6366F1', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Transportation',   'EXPENSE', 'car',          '#3B82F6', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Entertainment',    'EXPENSE', 'film',         '#8B5CF6', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Health & Medical', 'EXPENSE', 'heart-pulse',  '#EC4899', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Shopping',         'EXPENSE', 'shopping-bag', '#14B8A6', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Education',        'EXPENSE', 'book',         '#7C3AED', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Travel',           'EXPENSE', 'plane',        '#D97706', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Insurance',        'EXPENSE', 'shield',       '#64748B', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (NULL, 'Subscriptions',    'EXPENSE', 'repeat',       '#DC2626', TRUE, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
