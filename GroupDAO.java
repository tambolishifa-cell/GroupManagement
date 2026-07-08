package com.group.dao;

import com.group.model.Group;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * GroupDAO.java
 * 
 * Data Access Object (DAO) class for Group entity
 * 
 * Purpose:
 * - Implements all database operations (CRUD) for groups
 * - Abstracts database logic from business logic
 * - Provides reusable methods for group management
 * 
 * CRUD Operations:
 * - CREATE: addGroup()
 * - READ: getAllGroups(), getGroupById(), searchGroups()
 * - UPDATE: updateGroup()
 * - DELETE: deleteGroup() (soft delete)
 * - UTILITY: isDuplicate()
 * 
 * Design Pattern: Data Access Object (DAO)
 * - Separates data access logic from business logic
 * - Makes code maintainable and testable
 * - Allows easy switching between databases
 * 
 * @author Development Team
 * @version 1.0
 * @since 2026
 */
public class GroupDAO {
    // ... (class implementation)
}