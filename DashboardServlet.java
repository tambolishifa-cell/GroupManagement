package com.group.controller;

import com.group.dao.GroupDAO;
import com.group.model.Group;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * DashboardServlet.java
 * 
 * Servlet for Dashboard Display
 * 
 * Purpose:
 * - Displays main dashboard page with all active groups
 * - Shows group statistics (total count)
 * - Provides interface for CRUD operations
 * - Handles both GET and POST requests
 * 
 * URL Pattern: /dashboard
 * 
 * Request Flow:
 * 1. User accesses /dashboard (GET)
 * 2. Servlet fetches all active groups from database
 * 3. Gets total group count
 * 4. Sets as request attributes
 * 5. Forwards to dashboard.jsp for display
 * 
 * Features:
 * - Displays all active groups in table
 * - Shows total active groups count
 * - Provides buttons for Add/Edit/Delete operations
 * - Responsive Bootstrap table
 * - Error handling
 * 
 * @author Development Team
 * @version 1.0
 * @since 2026
 */
public class DashboardServlet extends HttpServlet {
    
    // ============================================
    // SERVLET CONFIGURATION
    // ============================================
    
    /**
     * Serial Version UID for Serialization
     * Required for Serializable classes
     * Ensures version compatibility
     */
    private static final long serialVersionUID = 1L;
    
    /**
     * DAO instance for database operations
     * Handles all database queries
     */
    private GroupDAO groupDAO;
    
    // ============================================
    // SERVLET LIFECYCLE: init()
    // ============================================
    
    /**
     * Servlet initialization method
     * 
     * Purpose: Called once when servlet is first loaded
     * Initialization: Creates GroupDAO instance
     * 
     * Lifecycle: init() → service() → destroy()
     * 
     * @throws ServletException If initialization fails
     */
    @Override
    public void init() throws ServletException {
        super.init();
        // Initialize GroupDAO
        groupDAO = new GroupDAO();
        System.out.println("✓ DashboardServlet initialized");
    }
    
    // ============================================
    // DOGET() - HANDLE GET REQUESTS
    // ============================================
    
    /**
     * Handles GET requests to /dashboard
     * 
     * Purpose: Display dashboard with all active groups
     * 
     * Process:
     * 1. Fetch all active groups from database
     * 2. Get total active groups count
     * 3. Set as request attributes
     * 4. Forward to dashboard.jsp
     * 
     * Request Attributes Set:
     * - groups: List<Group> of all active groups
     * - totalGroups: Integer total count
     * - timestamp: System timestamp for cache busting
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
            // Set response encoding for UTF-8 support
            response.setContentType("text/html;charset=UTF-8");
            request.setCharacterEncoding("UTF-8");
            
            // Log request
            System.out.println("✓ DashboardServlet - GET request received");
            
            // Fetch all active groups from database
            List<Group> groups = groupDAO.getAllGroups();
            
            // Get total count
            int totalGroups = groupDAO.getTotalActiveGroupsCount();
            
            // Set as request attributes for JSP
            request.setAttribute("groups", groups);
            request.setAttribute("totalGroups", totalGroups);
            request.setAttribute("timestamp", System.currentTimeMillis());
            
            // Log data
            System.out.println("✓ Retrieved " + groups.size() + " groups from database");
            System.out.println("✓ Total active groups: " + totalGroups);
            
            // Forward to dashboard.jsp for display
            request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            // Handle exceptions
            System.err.println("✗ Error in DashboardServlet - doGet()");
            e.printStackTrace();
            
            // Set error message
            request.setAttribute("error", "Error loading dashboard: " + e.getMessage());
            
            // Forward to error page
            try {
                request.getRequestDispatcher("/WEB-INF/views/error/500.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                System.err.println("✗ Error forwarding to error page: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }
    
    // ============================================
    // DOPOST() - HANDLE POST REQUESTS
    // ============================================
    
    /**
     * Handles POST requests to /dashboard
     * 
     * Purpose: Handle dashboard filters or actions
     * Currently: Redirects to doGet() for consistency
     * Future: Can handle search, filters, etc.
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
        // This handles the POST-Redirect-GET pattern
        doGet(request, response);
    }
    
    // ============================================
    // SERVLET LIFECYCLE: destroy()
    // ============================================
    
    /**
     * Servlet destruction method
     * 
     * Purpose: Called when servlet is unloaded
     * Cleanup: Release any resources
     * 
     * Called when:
     * - Application stops
     * - Servlet is updated
     * - Server shuts down
     */
    @Override
    public void destroy() {
        System.out.println("✓ DashboardServlet destroyed");
        super.destroy();
    }
    
    /**
     * Gets servlet information
     * 
     * @return String describing servlet purpose
     */
    @Override
    public String getServletInfo() {
        return "Dashboard Servlet - Displays all active groups";
    }
}