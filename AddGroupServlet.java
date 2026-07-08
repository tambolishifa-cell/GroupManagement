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
 * AddGroupServlet.java
 * 
 * Servlet for Adding New Groups
 * 
 * Purpose:
 * - Handles GET requests to display Add Group form
 * - Handles POST requests to add new group to database
 * - Implements client-side and server-side validation
 * - Shows success/error messages
 * 
 * URL Pattern: /add-group
 * 
 * Request Flow (GET):
 * 1. User clicks "Add Group" button
 * 2. Browser requests GET /add-group
 * 3. Servlet forwards to addGroup.jsp (form)
 * 
 * Request Flow (POST):
 * 1. User fills form and clicks "Save"
 * 2. Browser sends POST /add-group with form data
 * 3. Servlet validates group name
 * 4. Check for duplicate names
 * 5. Insert into database if valid
 * 6. Redirect to dashboard with success message
 * 
 * Validation:
 * - Client-side: HTML5 form validation
 * - Server-side: ValidationUtil and GroupDAO checks
 * 
 * Features:
 * - Bootstrap form with validation
 * - Prevents duplicate group names
 * - Error messages displayed
 * - Success message after insertion
 * 
 * @author Development Team
 * @version 1.0
 * @since 2026
 */
public class AddGroupServlet extends HttpServlet {
    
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
        System.out.println("✓ AddGroupServlet initialized");
    }
    
    // ============================================
    // DOGET() - DISPLAY ADD GROUP FORM
    // ============================================
    
    /**
     * Handles GET requests to /add-group
     * 
     * Purpose: Display blank Add Group form
     * 
     * Process:
     * 1. Set UTF-8 encoding
     * 2. Forward to addGroup.jsp
     * 
     * @param request The HTTP request object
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
            
            System.out.println("✓ AddGroupServlet - GET request received (display form)");
            
            // Forward to form page
            request.getRequestDispatcher("/WEB-INF/views/addGroup.jsp").forward(request, response);
            
        } catch (Exception e) {
            System.err.println("✗ Error in AddGroupServlet - doGet()");
            e.printStackTrace();
            request.setAttribute("error", "Error loading form: " + e.getMessage());
            
            try {
                request.getRequestDispatcher("/WEB-INF/views/error/500.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    // ============================================
    // DOPOST() - PROCESS ADD GROUP FORM
    // ============================================
    
    /**
     * Handles POST requests to /add-group
     * 
     * Purpose: Process form submission and add new group
     * 
     * Process:
     * 1. Get form parameters
     * 2. Validate group name (client + server validation)
     * 3. Trim and sanitize input
     * 4. Check for duplicate names
     * 5. Insert into database if valid
     * 6. Redirect to dashboard with message or show error
     * 
     * Validation Checks:
     * - Not empty
     * - Valid length (2-255 characters)
     * - Unique (no duplicates)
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
            
            System.out.println("✓ AddGroupServlet - POST request received (process form)");
            
            // ============================================
            // STEP 1: GET FORM PARAMETERS
            // ============================================
            
            String groupName = request.getParameter("groupName");
            System.out.println("Received groupName: '" + groupName + "'");
            
            // ============================================
            // STEP 2: VALIDATE INPUT (Server-side)
            // ============================================
            
            // Validate group name format
            if (!ValidationUtil.isValidGroupName(groupName)) {
                String errorMsg = ValidationUtil.getGroupNameErrorMessage(groupName);
                System.out.println("✗ Validation failed: " + errorMsg);
                
                // Set error and redisplay form
                request.setAttribute("error", errorMsg);
                request.setAttribute("groupName", groupName);
                request.getRequestDispatcher("/WEB-INF/views/addGroup.jsp").forward(request, response);
                return;
            }
            
            // ============================================
            // STEP 3: SANITIZE INPUT
            // ============================================
            
            groupName = ValidationUtil.sanitizeGroupName(groupName);
            System.out.println("Sanitized groupName: '" + groupName + "'");
            
            // ============================================
            // STEP 4: CHECK FOR DUPLICATE NAMES
            // ============================================
            
            if (groupDAO.isDuplicate(groupName)) {
                String errorMsg = "Group name '" + groupName + "' already exists. Please use a different name.";
                System.out.println("✗ Duplicate detected: " + errorMsg);
                
                // Set error and redisplay form with previous value
                request.setAttribute("error", errorMsg);
                request.setAttribute("groupName", groupName);
                request.getRequestDispatcher("/WEB-INF/views/addGroup.jsp").forward(request, response);
                return;
            }
            
            // ============================================
            // STEP 5: CREATE GROUP OBJECT
            // ============================================
            
            Group group = new Group();
            group.setGroupName(groupName);
            group.setIsActive(true);
            
            System.out.println("Created Group object: " + group);
            
            // ============================================
            // STEP 6: INSERT INTO DATABASE
            // ============================================
            
            boolean success = groupDAO.addGroup(group);
            
            if (success) {
                System.out.println("✓ Group added successfully");
                
                // ============================================
                // STEP 7: REDIRECT TO DASHBOARD WITH SUCCESS MESSAGE
                // ============================================
                
                // Store success message in session for one-time display
                request.getSession().setAttribute("successMessage", 
                    "Group '" + groupName + "' added successfully!");
                
                // Redirect to dashboard
                response.sendRedirect(request.getContextPath() + "/dashboard");
                
            } else {
                // ============================================
                // STEP 7B: DATABASE ERROR
                // ============================================
                
                String errorMsg = "Failed to add group. Please try again.";
                System.out.println("✗ Database insertion failed");
                
                request.setAttribute("error", errorMsg);
                request.setAttribute("groupName", groupName);
                request.getRequestDispatcher("/WEB-INF/views/addGroup.jsp").forward(request, response);
            }
            
        } catch (Exception e) {
            // ============================================
            // EXCEPTION HANDLING
            // ============================================
            
            System.err.println("✗ Error in AddGroupServlet - doPost()");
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
        System.out.println("✓ AddGroupServlet destroyed");
        super.destroy();
    }
    
    /**
     * Gets servlet information
     * 
     * @return String describing servlet purpose
     */
    @Override
    public String getServletInfo() {
        return "Add Group Servlet - Handles group creation";
    }
}