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
 * UpdateGroupServlet.java
 * 
 * Servlet for Updating Existing Groups
 * 
 * Purpose:
 * - Handles GET requests to display Edit Group form with existing data
 * - Handles POST requests to update group in database
 * - Implements client-side and server-side validation
 * - Shows success/error messages
 * 
 * URL Pattern: /update-group
 * 
 * Request Flow (GET):
 * 1. User clicks "Edit" button on dashboard
 * 2. Browser requests GET /update-group?id=1
 * 3. Servlet fetches group from database
 * 4. Forwards to editGroup.jsp with pre-filled data
 * 
 * Request Flow (POST):
 * 1. User modifies group name and clicks "Update"
 * 2. Browser sends POST /update-group with form data
 * 3. Servlet validates group name
 * 4. Check for duplicate names (excluding current group)
 * 5. Update database if valid
 * 6. Redirect to dashboard with success message
 * 
 * Validation:
 * - Client-side: HTML5 form validation
 * - Server-side: ValidationUtil and GroupDAO checks
 * - Special duplicate check excluding current group ID
 * 
 * Features:
 * - Pre-filled form with current data
 * - Bootstrap form with validation
 * - Prevents duplicate group names
 * - Error messages displayed
 * - Success message after update
 * 
 * @author Development Team
 * @version 1.0
 * @since 2026
 */
public class UpdateGroupServlet extends HttpServlet {
    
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
        System.out.println("✓ UpdateGroupServlet initialized");
    }
    
    // ============================================
    // DOGET() - DISPLAY EDIT FORM WITH EXISTING DATA
    // ============================================
    
    /**
     * Handles GET requests to /update-group
     * 
     * Purpose: Display Edit Group form with existing data pre-filled
     * 
     * Query Parameter:
     * - id: The group ID to edit (e.g., /update-group?id=1)
     * 
     * Process:
     * 1. Get group ID from query parameter
     * 2. Fetch group from database
     * 3. Check if group exists
     * 4. Set as request attributes
     * 5. Forward to editGroup.jsp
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
            
            System.out.println("✓ UpdateGroupServlet - GET request received (display form)");
            
            // ============================================
            // STEP 1: GET GROUP ID FROM QUERY PARAMETER
            // ============================================
            
            String groupIdParam = request.getParameter("id");
            System.out.println("Received groupId parameter: '" + groupIdParam + "'");
            
            // Validate group ID parameter
            if (groupIdParam == null || groupIdParam.trim().isEmpty()) {
                System.out.println("✗ Missing group ID parameter");
                request.setAttribute("error", "Group ID is required for editing");
                request.getRequestDispatcher("/WEB-INF/views/error/404.jsp").forward(request, response);
                return;
            }
            
            // Convert string ID to integer safely
            int groupId = ValidationUtil.parseInt(groupIdParam, -1);
            
            if (groupId <= 0) {
                System.out.println("✗ Invalid group ID: " + groupIdParam);
                request.setAttribute("error", "Invalid group ID");
                request.getRequestDispatcher("/WEB-INF/views/error/404.jsp").forward(request, response);
                return;
            }
            
            // ============================================
            // STEP 2: FETCH GROUP FROM DATABASE
            // ============================================
            
            Group group = groupDAO.getGroupById(groupId);
            
            // ============================================
            // STEP 3: CHECK IF GROUP EXISTS
            // ============================================
            
            if (group == null) {
                System.out.println("✗ Group not found with ID: " + groupId);
                request.setAttribute("error", "Group not found");
                request.getRequestDispatcher("/WEB-INF/views/error/404.jsp").forward(request, response);
                return;
            }
            
            System.out.println("✓ Group retrieved: " + group);
            
            // ============================================
            // STEP 4: SET AS REQUEST ATTRIBUTES
            // ============================================
            
            request.setAttribute("group", group);
            
            // ============================================
            // STEP 5: FORWARD TO EDIT FORM
            // ============================================
            
            System.out.println("✓ Forwarding to editGroup.jsp");
            request.getRequestDispatcher("/WEB-INF/views/editGroup.jsp").forward(request, response);
            
        } catch (Exception e) {
            // Handle exceptions
            System.err.println("✗ Error in UpdateGroupServlet - doGet()");
            e.printStackTrace();
            request.setAttribute("error", "Error loading edit form: " + e.getMessage());
            
            try {
                request.getRequestDispatcher("/WEB-INF/views/error/500.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    // ============================================
    // DOPOST() - PROCESS EDIT GROUP FORM
    // ============================================
    
    /**
     * Handles POST requests to /update-group
     * 
     * Purpose: Process form submission and update group in database
     * 
     * Form Parameters:
     * - groupId: The group ID (hidden field)
     * - groupName: Updated group name
     * - isActive: Active status checkbox
     * 
     * Process:
     * 1. Get form parameters
     * 2. Validate group ID
     * 3. Validate group name (server-side)
     * 4. Trim and sanitize input
     * 5. Check for duplicate names (excluding current group)
     * 6. Update database if valid
     * 7. Redirect to dashboard with message or show error
     * 
     * Validation Checks:
     * - Valid group ID
     * - Group exists
     * - Group name not empty
     * - Valid length
     * - Unique (no other groups with same name)
     * - Properly trimmed
     * 
     * @param request The HTTP request object
     * @param response The HTTP response object
     * @throws ServletException If request dispatching fails
     * @throws IOException If I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            // Set response encoding
            response.setContentType("text/html;charset=UTF-8");
            request.setCharacterEncoding("UTF-8");
            
            System.out.println("✓ UpdateGroupServlet - POST request received (process form)");
            
            // ============================================
            // STEP 1: GET FORM PARAMETERS
            // ============================================
            
            String groupIdParam = request.getParameter("groupId");
            String groupName = request.getParameter("groupName");
            String isActiveParam = request.getParameter("isActive");
            
            System.out.println("Received groupId: '" + groupIdParam + "'");
            System.out.println("Received groupName: '" + groupName + "'");
            System.out.println("Received isActive: '" + isActiveParam + "'");
            
            // ============================================
            // STEP 2: VALIDATE GROUP ID
            // ============================================
            
            if (groupIdParam == null || groupIdParam.trim().isEmpty()) {
                System.out.println("✗ Missing group ID");
                request.setAttribute("error", "Group ID is required");
                request.getRequestDispatcher("/WEB-INF/views/error/404.jsp").forward(request, response);
                return;
            }
            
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
            
            Group existingGroup = groupDAO.getGroupById(groupId);
            
            if (existingGroup == null) {
                System.out.println("✗ Group not found with ID: " + groupId);
                request.setAttribute("error", "Group not found");
                request.getRequestDispatcher("/WEB-INF/views/error/404.jsp").forward(request, response);
                return;
            }
            
            // ============================================
            // STEP 4: VALIDATE GROUP NAME
            // ============================================
            
            if (!ValidationUtil.isValidGroupName(groupName)) {
                String errorMsg = ValidationUtil.getGroupNameErrorMessage(groupName);
                System.out.println("✗ Validation failed: " + errorMsg);
                
                // Set error and redisplay form
                request.setAttribute("error", errorMsg);
                request.setAttribute("group", existingGroup);
                request.getRequestDispatcher("/WEB-INF/views/editGroup.jsp").forward(request, response);
                return;
            }
            
            // ============================================
            // STEP 5: SANITIZE INPUT
            // ============================================
            
            groupName = ValidationUtil.sanitizeGroupName(groupName);
            System.out.println("Sanitized groupName: '" + groupName + "'");
            
            // ============================================
            // STEP 6: CHECK FOR DUPLICATE NAMES (EXCLUDING CURRENT GROUP)
            // ============================================
            
            // Important: Use isDuplicateExcludeId to allow keeping same name
            // This prevents error if user doesn't change the name
            if (groupDAO.isDuplicateExcludeId(groupName, groupId)) {
                String errorMsg = "Group name '" + groupName + "' already exists. Please use a different name.";
                System.out.println("✗ Duplicate detected: " + errorMsg);
                
                // Set error and redisplay form
                request.setAttribute("error", errorMsg);
                request.setAttribute("group", existingGroup);
                request.getRequestDispatcher("/WEB-INF/views/editGroup.jsp").forward(request, response);
                return;
            }
            
            // ============================================
            // STEP 7: PARSE ACTIVE STATUS
            // ============================================
            
            // Checkbox value: "on" if checked, null if unchecked
            boolean isActive = "on".equals(isActiveParam);
            System.out.println("isActive status: " + isActive);
            
            // ============================================
            // STEP 8: CREATE UPDATED GROUP OBJECT
            // ============================================
            
            Group updatedGroup = new Group();
            updatedGroup.setGroupId(groupId);
            updatedGroup.setGroupName(groupName);
            updatedGroup.setIsActive(isActive);
            updatedGroup.setCreatedAt(existingGroup.getCreatedAt()); // Keep original creation time
            updatedGroup.setUpdatedAt(existingGroup.getUpdatedAt()); // Database will update this
            
            System.out.println("Created updated Group object: " + updatedGroup);
            
            // ============================================
            // STEP 9: UPDATE IN DATABASE
            // ============================================
            
            boolean success = groupDAO.updateGroup(updatedGroup);
            
            if (success) {
                System.out.println("✓ Group updated successfully");
                
                // ============================================
                // STEP 10: REDIRECT TO DASHBOARD WITH SUCCESS MESSAGE
                // ============================================
                
                // Store success message in session for one-time display
                request.getSession().setAttribute("successMessage", 
                    "Group '" + groupName + "' updated successfully!");
                
                // Redirect to dashboard
                response.sendRedirect(request.getContextPath() + "/dashboard");
                
            } else {
                // ============================================
                // STEP 10B: DATABASE ERROR
                // ============================================
                
                String errorMsg = "Failed to update group. Please try again.";
                System.out.println("✗ Database update failed");
                
                request.setAttribute("error", errorMsg);
                request.setAttribute("group", existingGroup);
                request.getRequestDispatcher("/WEB-INF/views/editGroup.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            // ============================================
            // EXCEPTION HANDLING
            // ============================================
            
            System.err.println("✗ Error in UpdateGroupServlet - doPost()");
            e.printStackTrace();
            
            request.setAttribute("error", "Unexpected error: " + e.getMessage());
            
            try {
                request.getRequestDispatcher("/WEB-INF/views/error/500.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    // ============================================
    // SERVLET LIFECYCLE: destroy()
    // ============================================
    
    /**
     * Servlet destruction method
     */
    @Override
    public void destroy() {
        System.out.println("✓ UpdateGroupServlet destroyed");
        super.destroy();
    }
    
    /**
     * Gets servlet information
     * 
     * @return String describing servlet purpose
     */
    @Override
    public String getServletInfo() {
        return "Update Group Servlet - Handles group editing";
    }
}