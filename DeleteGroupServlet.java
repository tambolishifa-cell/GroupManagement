package com.group.controller;

import com.group.dao.GroupDAO;
import com.group.model.Group;
import com.group.util.ValidationUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * DeleteGroupServlet.java
 * 
 * Servlet for Deleting (Soft Delete) Groups
 * 
 * Purpose:
 * - Handles group deletion via soft delete
 * - Does NOT physically delete records from database
 * - Sets is_active = FALSE to hide from dashboard
 * - Preserves data for auditing and historical purposes
 * - Requires confirmation to prevent accidental deletion
 * 
 * URL Pattern: /delete-group
 * 
 * Request Flow:
 * 1. User clicks "Delete" button on dashboard
 * 2. Browser sends GET /delete-group?id=1
 * 3. Servlet soft-deletes group (sets is_active = FALSE)
 * 4. Redirects back to dashboard with success message
 * 
 * Soft Delete Implementation:
 * - Instead of: DELETE FROM groups WHERE group_id = ?
 * - We do: UPDATE groups SET is_active = FALSE WHERE group_id = ?
 * 
 * Benefits:
 * - Data preservation (audit trail)
 * - Can restore by setting is_active = TRUE
 * - No foreign key constraint issues
 * - Prevents accidental data loss
 * - GDPR compliance (data retention)
 * 
 * Client-side Protection:
 * - JavaScript confirmation dialog: "Are you sure?"
 * - Prevents accidental clicks
 * - User must confirm deletion
 * 
 * Server-side Validation:
 * - Validates group ID
 * - Verifies group exists
 * - Prevents deletion of non-existent groups
 * - Exception handling
 * 
 * @author Development Team
 * @version 1.0
 * @since 2026
 */
public class DeleteGroupServlet extends HttpServlet {
    
    // ============================================
    // SERVLET CONFIGURATION
    // ============================================
    
    private static final long serialVersionUID = 1L;
    private GroupDAO groupDAO;
    
    // ============================================
    // SERVLET LIFECYCLE: init()
    // ============================================
    
    /**
     * Servlet initialization
     * 
     * @throws ServletException If initialization fails
     */
    @Override
    public void init() throws ServletException {
        super.init();
        groupDAO = new GroupDAO();
        System.out.println("✓ DeleteGroupServlet initialized");
    }
    
    // ============================================
    // DOGET() - HANDLE DELETE REQUEST
    // ============================================
    
    /**
     * Handles GET requests to /delete-group
     * 
     * Purpose: Process group deletion (soft delete)
     * 
     * Query Parameter:
     * - id: The group ID to delete (e.g., /delete-group?id=1)
     * 
     * Important:
     * - Soft delete implementation
     * - Sets is_active = FALSE instead of physical deletion
     * - Records preserved in database
     * 
     * Process:
     * 1. Get group ID from query parameter
     * 2. Validate group ID
     * 3. Verify group exists
     * 4. Perform soft delete (set is_active = FALSE)
     * 5. Redirect to dashboard with success/error message
     * 
     * @param request The HTTP request object (contains query parameters)
     * @param response The HTTP response object
     * @throws ServletException If request dispatching fails
     * @throws IOException If I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Set response encoding
            response.setContentType("text/html;charset=UTF-8");
            request.setCharacterEncoding("UTF-8");
            
            System.out.println("✓ DeleteGroupServlet - GET request received");
            
            // ============================================
            // STEP 1: GET GROUP ID FROM QUERY PARAMETER
            // ============================================
            
            String groupIdParam = request.getParameter("id");
            System.out.println("Received groupId parameter: '" + groupIdParam + "'");
            
            // Validate group ID parameter exists
            if (groupIdParam == null || groupIdParam.trim().isEmpty()) {
                System.out.println("✗ Missing group ID parameter");
                request.setAttribute("error", "Group ID is required for deletion");
                request.getRequestDispatcher("/WEB-INF/views/error/404.jsp").forward(request, response);
                return;
            }
            
            // ============================================
            // STEP 2: PARSE AND VALIDATE GROUP ID
            // ============================================
            
            // Convert string ID to integer safely
            int groupId = ValidationUtil.parseInt(groupIdParam, -1);
            
            if (groupId <= 0) {
                System.out.println("✗ Invalid group ID: " + groupIdParam);
                request.setAttribute("error", "Invalid group ID");
                request.getRequestDispatcher("/WEB-INF/views/error/404.jsp").forward(request, response);
                return;
            }
            
            // ============================================
            // STEP 3: VERIFY GROUP EXISTS
            // ============================================
            
            Group group = groupDAO.getGroupById(groupId);
            
            if (group == null) {
                System.out.println("✗ Group not found with ID: " + groupId);
                request.setAttribute("error", "Group not found. It may have been already deleted.");
                request.getRequestDispatcher("/WEB-INF/views/error/404.jsp").forward(request, response);
                return;
            }
            
            System.out.println("✓ Group retrieved: " + group.getGroupName());
            
            // ============================================
            // STEP 4: CHECK IF ALREADY INACTIVE (ALREADY DELETED)
            // ============================================
            
            if (!group.isActive()) {
                System.out.println("✓ Group is already inactive (already soft-deleted)");
                request.getSession().setAttribute("infoMessage", 
                    "Group '" + group.getGroupName() + "' is already inactive.");
                response.sendRedirect(request.getContextPath() + "/dashboard");
                return;
            }
            
            // ============================================
            // STEP 5: PERFORM SOFT DELETE
            // ============================================
            
            // Call DAO to update is_active = FALSE
            // Important: NOT physical deletion, just marking as inactive
            boolean success = groupDAO.deleteGroup(groupId);
            
            if (success) {
                System.out.println("✓ Group soft-deleted successfully: " + group.getGroupName());
                
                // ============================================
                // STEP 6: REDIRECT WITH SUCCESS MESSAGE
                // ============================================
                
                // Store success message in session for one-time display
                request.getSession().setAttribute("successMessage", 
                    "Group '" + group.getGroupName() + "' has been deleted successfully!");
                
                System.out.println("✓ Redirecting to dashboard...");
                response.sendRedirect(request.getContextPath() + "/dashboard");
                
            } else {
                // ============================================
                // STEP 6B: DELETION FAILED
                // ============================================
                
                System.out.println("✗ Failed to soft-delete group: " + group.getGroupName());
                request.setAttribute("error", 
                    "Failed to delete group '" + group.getGroupName() + "'. Please try again.");
                request.getRequestDispatcher("/WEB-INF/views/error/500.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            // ============================================
            // EXCEPTION HANDLING
            // ============================================
            
            System.err.println("✗ Error in DeleteGroupServlet - doGet()");
            e.printStackTrace();
            
            request.setAttribute("error", "Unexpected error during deletion: " + e.getMessage());
            
            try {
                request.getRequestDispatcher("/WEB-INF/views/error/500.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    // ============================================
    // DOPOST() - NOT USED FOR DELETION
    // ============================================
    
    /**
     * Handles POST requests to /delete-group
     * 
     * Purpose: Redirect POST to GET
     * Note: Deletion is handled via GET with confirmation from client
     * 
     * For extra security in production, consider:
     * - Using POST instead of GET
     * - Adding CSRF tokens
     * - Requiring authentication
     * 
     * @param request The HTTP request object
     * @param response The HTTP response object
     * @throws ServletException If request dispatching fails
     * @throws IOException If I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // For POST requests, redirect to GET
        doGet(request, response);
    }
    
    // ============================================
    // SERVLET LIFECYCLE: destroy()
    // ============================================
    
    /**
     * Servlet destruction method
     */
    @Override
    public void destroy() {
        System.out.println("✓ DeleteGroupServlet destroyed");
        super.destroy();
    }
    
    /**
     * Gets servlet information
     * 
     * @return String describing servlet purpose
     */
    @Override
    public String getServletInfo() {
        return "Delete Group Servlet - Handles soft deletion of groups";
    }
}