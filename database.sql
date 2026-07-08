-- ============================================
-- GROUP MANAGEMENT SYSTEM DATABASE SCRIPT
-- ============================================
-- Database: group_management_db
-- Created for: Java Web Application
-- Date: 2026
-- Description: Complete database setup with tables and sample data

-- ============================================
-- CREATE DATABASE
-- ============================================

-- Drop database if it exists (for fresh installations)
DROP DATABASE IF EXISTS group_management_db;

-- Create new database with UTF-8 charset for proper character encoding
CREATE DATABASE group_management_db 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Select the newly created database for use
USE group_management_db;

-- ============================================
-- CREATE GROUPS TABLE
-- ============================================

-- Table: groups
-- Purpose: Stores all group records with soft delete support
-- Features:
--   - Auto-incrementing primary key
--   - Unique group names to prevent duplicates
--   - Active/Inactive status (soft delete)
--   - Automatic timestamp tracking for created and updated records

CREATE TABLE groups (
    -- Primary Key: Unique identifier for each group
    group_id INT AUTO_INCREMENT PRIMARY KEY COMMENT 'Unique identifier for each group',
    
    -- Group Name: Unique group name (cannot have duplicates)
    group_name VARCHAR(255) UNIQUE NOT NULL COMMENT 'Name of the group (must be unique)',
    
    -- Active Status: Boolean flag for soft delete (1 = active, 0 = inactive)
    is_active BOOLEAN DEFAULT TRUE COMMENT 'Status flag: TRUE = Active, FALSE = Soft deleted',
    
    -- Created Timestamp: Records when the group was created (automatically set)
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP COMMENT 'Timestamp when group was created',
    
    -- Updated Timestamp: Records when the group was last modified (automatically updated)
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT 'Timestamp when group was last updated',
    
    -- Index for faster searches by active status
    INDEX idx_is_active (is_active),
    
    -- Index for faster searches by group name
    INDEX idx_group_name (group_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='Stores group information with soft delete capability';

-- ============================================
-- INSERT SAMPLE DATA
-- ============================================

-- Sample data for testing and demonstration purposes
-- These groups will be used to verify CRUD operations during development

INSERT INTO groups (group_name, is_active, created_at, updated_at) VALUES
-- Active Groups
('Frontend Developers', TRUE, NOW(), NOW()),
('Backend Developers', TRUE, NOW(), NOW()),
('UI/UX Designers', TRUE, NOW(), NOW()),
('Project Managers', TRUE, NOW(), NOW()),
('Quality Assurance', TRUE, NOW(), NOW()),

-- Additional Active Groups
('DevOps Engineers', TRUE, NOW(), NOW()),
('Database Administrators', TRUE, NOW(), NOW()),
('Security Team', TRUE, NOW(), NOW()),
('Business Analysts', TRUE, NOW(), NOW()),
('Support Team', TRUE, NOW(), NOW());

-- ============================================
-- SAMPLE SOFT DELETED DATA (INACTIVE)
-- ============================================

-- These groups are soft-deleted (is_active = FALSE)
-- They will NOT appear in the dashboard but records are preserved in database

INSERT INTO groups (group_name, is_active, created_at, updated_at) VALUES
('Legacy Support Team', FALSE, DATE_SUB(NOW(), INTERVAL 30 DAY), DATE_SUB(NOW(), INTERVAL 15 DAY)),
('Archived Project Team', FALSE, DATE_SUB(NOW(), INTERVAL 60 DAY), DATE_SUB(NOW(), INTERVAL 45 DAY));

-- ============================================
-- VERIFY TABLE CREATION AND DATA
-- ============================================

-- Display all groups (including soft-deleted ones for verification)
SELECT 'All Groups (including inactive):' as status;
SELECT * FROM groups;

-- Display only active groups (what users will see in dashboard)
SELECT 'Active Groups Only (Dashboard View):' as status;
SELECT * FROM groups WHERE is_active = TRUE;

-- Display statistics
SELECT 'Database Statistics:' as status;
SELECT 
    COUNT(*) as total_groups,
    SUM(CASE WHEN is_active = TRUE THEN 1 ELSE 0 END) as active_groups,
    SUM(CASE WHEN is_active = FALSE THEN 1 ELSE 0 END) as inactive_groups
FROM groups;

-- ============================================
-- CREATE DATABASE USER (Optional)
-- ============================================

-- Create a dedicated MySQL user for the application
-- This provides better security than using root account

-- Uncomment the following lines to create a dedicated user:
/*
-- Drop user if exists
DROP USER IF EXISTS 'group_mgmt_user'@'localhost';

-- Create new user with password
CREATE USER 'group_mgmt_user'@'localhost' IDENTIFIED BY 'group@123456';

-- Grant all privileges on the database to the user
GRANT ALL PRIVILEGES ON group_management_db.* TO 'group_mgmt_user'@'localhost';

-- Refresh privilege tables
FLUSH PRIVILEGES;

-- Verify user creation
SHOW GRANTS FOR 'group_mgmt_user'@'localhost';
*/

-- ============================================
-- END OF DATABASE SCRIPT
-- ============================================