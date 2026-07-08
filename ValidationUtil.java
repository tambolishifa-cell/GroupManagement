package com.group.util;

/**
 * ValidationUtil.java
 * 
 * Utility class for common validation operations
 * 
 * Purpose:
 * - Centralized validation logic
 * - Reusable across all servlets
 * - Separates validation from business logic
 * 
 * Features:
 * - Group name validation
 * - Email validation (optional for future features)
 * - String trimming and null checks
 * - Error message generation
 * 
 * Usage:
 * if (ValidationUtil.isValidGroupName(groupName)) {
 *     // Proceed with database operation
 * } else {
 *     // Show validation error
 * }
 * 
 * @author Development Team
 * @version 1.0
 * @since 2026
 */
public class ValidationUtil {
    
    // ============================================
    // VALIDATION CONSTANTS
    // ============================================
    
    /**
     * Minimum length for group name
     */
    public static final int MIN_GROUP_NAME_LENGTH = 2;
    
    /**
     * Maximum length for group name
     */
    public static final int MAX_GROUP_NAME_LENGTH = 255;
    
    // ============================================
    // GROUP NAME VALIDATION
    // ============================================
    
    /**
     * Validates group name
     * 
     * Checks:
     * - Not null
     * - Not empty after trim
     * - Length between MIN and MAX
     * - No leading/trailing whitespace
     * 
     * Purpose: Ensure group name meets requirements
     * Usage: Called from AddGroupServlet and UpdateGroupServlet
     * 
     * @param groupName The group name to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidGroupName(String groupName) {
        // Check if null
        if (groupName == null) {
            return false;
        }
        
        // Trim whitespace
        String trimmedName = groupName.trim();
        
        // Check if empty after trim
        if (trimmedName.isEmpty()) {
            return false;
        }
        
        // Check length
        if (trimmedName.length() < MIN_GROUP_NAME_LENGTH || trimmedName.length() > MAX_GROUP_NAME_LENGTH) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Gets validation error message for group name
     * 
     * Purpose: Display helpful error message to user
     * Usage: Show in JSP pages or redirect with message
     * 
     * @param groupName The group name that failed validation
     * @return String describing validation error
     */
    public static String getGroupNameErrorMessage(String groupName) {
        if (groupName == null || groupName.trim().isEmpty()) {
            return "Group name cannot be empty";
        }
        
        String trimmedName = groupName.trim();
        
        if (trimmedName.length() < MIN_GROUP_NAME_LENGTH) {
            return "Group name must be at least " + MIN_GROUP_NAME_LENGTH + " characters";
        }
        
        if (trimmedName.length() > MAX_GROUP_NAME_LENGTH) {
            return "Group name cannot exceed " + MAX_GROUP_NAME_LENGTH + " characters";
        }
        
        return "Invalid group name";
    }
    
    /**
     * Trims and cleans group name
     * 
     * Purpose: Normalize input before database operation
     * Usage: Called before validation and database insert
     * 
     * Examples:
     * - "  Developers  " → "Developers"
     * - "  " → null
     * - null → null
     * 
     * @param groupName The raw group name from form
     * @return Trimmed group name or null if empty
     */
    public static String sanitizeGroupName(String groupName) {
        if (groupName == null) {
            return null;
        }
        
        String trimmed = groupName.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
    
    // ============================================
    // STRING UTILITY METHODS
    // ============================================
    
    /**
     * Checks if string is null or empty
     * 
     * @param str The string to check
     * @return true if null or empty, false otherwise
     */
    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
    
    /**
     * Safely gets string parameter from request (with default)
     * 
     * Purpose: Prevent NullPointerException when getting request parameters
     * 
     * @param value The value to check
     * @param defaultValue Default if null or empty
     * @return Value or default if value is null/empty
     */
    public static String getOrDefault(String value, String defaultValue) {
        return isNullOrEmpty(value) ? defaultValue : value.trim();
    }
    
    /**
     * Converts string to integer safely
     * 
     * Purpose: Parse ID from form without crashing
     * 
     * @param value The string to convert
     * @param defaultValue Default if conversion fails
     * @return Converted integer or default
     */
    public static int parseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            System.err.println("Error parsing integer: " + e.getMessage());
            return defaultValue;
        }
    }
    
    /**
     * Escapes HTML special characters (prevents XSS attacks)
     * 
     * Purpose: Sanitize user input before displaying in JSP
     * Security: Prevents JavaScript injection
     * 
     * Characters escaped:
     * - & → &amp;
     * - < → &lt;
     * - > → &gt;
     * - " → &quot;
     * - ' → &#39;
     * 
     * @param input The string to escape
     * @return Escaped string safe for HTML display
     */
    public static String escapeHtml(String input) {
        if (input == null) {
            return null;
        }
        
        return input
            .replace("&", "&amp;")
            .replace("<", "&lt;")
            .replace(">", "&gt;")
            .replace("\"", "&quot;")
            .replace("'", "&#39;");
    }
    
    // ============================================
    // EMAIL VALIDATION (Optional for future features)
    // ============================================
    
    /**
     * Validates email format (basic validation)
     * 
     * Purpose: Check if email format is valid
     * Note: Comprehensive email validation is complex (RFC 5322)
     * This is basic validation for most common cases
     * 
     * Checks:
     * - Contains exactly one @
     * - Has text before @
     * - Has domain after @
     * - Contains at least one dot in domain
     * 
     * @param email The email to validate
     * @return true if email format appears valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        if (isNullOrEmpty(email)) {
            return false;
        }
        
        email = email.trim();
        
        // Must contain exactly one @
        if (email.split("@").length != 2) {
            return false;
        }
        
        // Split into local and domain parts
        String[] parts = email.split("@");
        String localPart = parts[0];
        String domainPart = parts[1];
        
        // Local part cannot be empty
        if (localPart.isEmpty()) {
            return false;
        }
        
        // Domain must have at least one dot and characters
        if (!domainPart.contains(".") || domainPart.isEmpty()) {
            return false;
        }
        
        return true;
    }
    
    // ============================================
    // DEBUGGING & LOGGING
    // ============================================
    
    /**
     * Logs validation result (for debugging)
     * 
     * @param fieldName The field being validated
     * @param value The value being validated
     * @param isValid Whether validation passed
     */
    public static void logValidation(String fieldName, String value, boolean isValid) {
        String status = isValid ? "✓ PASSED" : "✗ FAILED";
        System.out.println("Validation " + status + ": " + fieldName + " = '" + value + "'");
    }
}