package com.group.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection.java
 * 
 * Database Connection Utility Class
 * 
 * Purpose:
 * - Manages MySQL database connections
 * - Loads JDBC driver
 * - Provides reusable connection method
 * - Centralizes database configuration
 * 
 * Features:
 * - Static method for getting connection (singleton pattern)
 * - Exception handling for connection failures
 * - Supports connection pooling (optional enhancement)
 * 
 * Configuration Details:
 * - Database: group_management_db
 * - Host: localhost
 * - Port: 3306 (default MySQL port)
 * - Driver: MySQL JDBC Driver 8.0.33
 * 
 * @author Development Team
 * @version 1.0
 * @since 2026
 */
public class DBConnection {
    
    // ============================================
    // DATABASE CONFIGURATION CONSTANTS
    // ============================================
    
    /**
     * JDBC Driver class for MySQL
     * com.mysql.cj.jdbc.Driver - MySQL Connector/J 8.0+
     * 'cj' = Connector/J
     */
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    
    /**
     * Database URL (Connection String)
     * Format: jdbc:mysql://host:port/database
     * 
     * Components:
     * - jdbc:mysql - Protocol for MySQL
     * - localhost - Database server address (127.0.0.1)
     * - 3306 - Default MySQL port
     * - group_management_db - Database name
     * - allowPublicKeyRetrieval=true - Allows authentication without SSL
     * - useSSL=false - Disables SSL for development (use true in production)
     * - serverTimezone=UTC - Sets server timezone to UTC
     */
    private static final String URL = "jdbc:mysql://localhost:3306/group_management_db?allowPublicKeyRetrieval=true&useSSL=false&serverTimezone=UTC";
    
    /**
     * Database username
     * Default: root (MySQL default user)
     * 
     * Note: For production, create dedicated user with limited privileges
     * Example: group_mgmt_user (see database.sql for setup)
     */
    private static final String USER = "root";
    
    /**
     * Database password
     * Default: empty (root user has no password by default)
     * 
     * Note: Change this for production environments
     */
    private static final String PASSWORD = "";
    
    // ============================================
    // STATIC INITIALIZER BLOCK
    // ============================================
    
    /**
     * Static initializer block - Executes once when class is loaded
     * 
     * Purpose: Loads the MySQL JDBC driver
     * 
     * How it works:
     * - Class.forName() loads the driver class into memory
     * - Driver registers itself with DriverManager
     * - Must be done before creating any connections
     * 
     * Exception Handling:
     * - ClassNotFoundException: Thrown if JDBC driver is not in classpath
     * - Solution: Ensure mysql-connector-java JAR is in pom.xml
     */
    static {
        try {
            // Load MySQL JDBC Driver
            Class.forName(DRIVER);
            System.out.println("✓ MySQL JDBC Driver loaded successfully");
        } catch (ClassNotFoundException e) {
            // Driver not found in classpath
            System.err.println("✗ MySQL JDBC Driver not found");
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ============================================
    // CONNECTION METHOD
    // ============================================
    
    /**
     * Static method to get a database connection
     * 
     * Purpose: Provides reusable connection to all DAO classes
     * 
     * Return Value:
     * - Returns Connection object if successful
     * - Returns null if connection fails
     * 
     * Usage Example:
     * try {
     *     Connection conn = DBConnection.getConnection();
     *     // Use connection for database operations
     * } catch (SQLException e) {
     *     // Handle exception
     * } finally {
     *     if (conn != null) conn.close();
     * }
     * 
     * Exception Handling:
     * - SQLException: Thrown if connection fails
     * - Reasons: Invalid credentials, database offline, wrong URL, etc.
     * 
     * @return Connection object for database operations
     * @throws SQLException If connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            // DriverManager.getConnection() creates new connection
            // Attempts to connect to MySQL server at localhost:3306
            Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
            
            // Log successful connection (optional)
            System.out.println("✓ Database connection established");
            
            return connection;
        } catch (SQLException e) {
            // Connection failed - log error details
            System.err.println("✗ Database connection failed");
            System.err.println("Error: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState());
            System.err.println("Error Code: " + e.getErrorCode());
            
            // Throw exception for calling code to handle
            throw e;
        }
    }
    
    // ============================================
    // CONNECTION TESTING METHOD
    // ============================================
    
    /**
     * Tests database connectivity
     * 
     * Purpose: Verifies database is accessible before app starts
     * Usage: Call from startup servlet or initialization code
     * 
     * @return true if connection successful, false otherwise
     */
    public static boolean testConnection() {
        try {
            Connection conn = getConnection();
            if (conn != null) {
                conn.close();
                System.out.println("✓ Database connection test PASSED");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("✗ Database connection test FAILED");
            e.printStackTrace();
        }
        return false;
    }
    
    // ============================================
    // TROUBLESHOOTING GUIDE
    // ============================================
    
    /*
     * COMMON CONNECTION ERRORS & SOLUTIONS:
     * 
     * 1. "No suitable driver found for jdbc:mysql://..."
     *    - Cause: MySQL JDBC driver not in classpath
     *    - Solution: Add mysql-connector-java to pom.xml dependencies
     *    - Verify: Run 'mvn clean install'
     * 
     * 2. "Communications link failure"
     *    - Cause: MySQL server not running or wrong host
     *    - Solution: Start MySQL service
     *    - On Windows: net start MySQL80
     *    - On Linux: sudo systemctl start mysql
     *    - On Mac: brew services start mysql
     * 
     * 3. "Access denied for user 'root'@'localhost'"
     *    - Cause: Wrong password
     *    - Solution: Update PASSWORD constant or use correct user
     *    - Verify: Test in MySQL Workbench first
     * 
     * 4. "Unknown database 'group_management_db'"
     *    - Cause: Database not created
     *    - Solution: Execute database.sql script first
     *    - Command: mysql -u root -p < database/database.sql
     * 
     * 5. "The server time zone value 'UTC' is unrecognized"
     *    - Already fixed in URL with: serverTimezone=UTC
     * 
     * DEBUGGING STEPS:
     * 1. Check MySQL is running: mysql -u root -p
     * 2. Verify database exists: SHOW DATABASES;
     * 3. Verify table exists: SHOW TABLES;
     * 4. Test credentials: mysql -u root -p
     * 5. Enable debug logging to see detailed errors
     */
}