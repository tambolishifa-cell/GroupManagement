package com.group.controller;

import com.group.dao.GroupDAO;
import com.group.model.Group;
import com.group.util.ValidationUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * SearchServlet.java
 * 
 * Servlet for Searching Groups
 * 
 * Purpose:
 * - Handles group search functionality
 * - Searches by group name (partial match)
 * - Displays filtered results
 * - Supports both GET and POST requests
 * 
 * URL Pattern: /search
 * 
 * Request Flow:
 * 1. User types search keyword in search bar
 * 2. Browser sends GET /search?query=developers
 * 3. Servlet queries database for matching groups
 * 4. Forwards results to search results page or dashboard
 * 
 * Search Features:
 * - Partial name matching (LIKE pattern)
 * - Case-insensitive search
 * - Returns only active groups
 * - Ordered by creation date (newest first)
 * - Handles empty search (returns all groups)
 * 
 * Query Examples:
 * - /search?query=dev → matches "Developers", "DevOps", "Backend Dev"
 * - /search?query=frontend → matches "Frontend Team", "Frontend Developers"
 * - /search?query= (empty) → returns all active groups
 * - /search (no parameter) → returns all active groups
 * 
 * Validation:
 * - Sanitizes search keyword
 * - Prevents SQL injection (PreparedStatement)
 * - Handles null/empty input gracefully
 * 
 * @author Development Team
 * @version 1.0
 * @since 2026
 */
public class SearchServlet extends HttpServlet {
    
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
        System.out.println("✓ SearchServlet initialized");
    }
    
    // ============================================
    // DOGET() - HANDLE SEARCH REQUESTS
    // ============================================
    
    /**
     * Handles GET requests to /search
     * 
     * Purpose: Process search query and return results
     * 
     * Query Parameters:
     * - query: Search keyword (optional)
     * - Example: /search?query=developers
     * 
     * Behavior:
     * - If query provided → Search for matching groups
     * - If query empty or missing → Return all groups
     * - Returns only active groups (is_active = TRUE)
     * 
     * Process:
     * 1. Get search query parameter
     * 2. Sanitize and validate input
     * 3. If query provided → search database
     * 4. If query empty → get all groups
     * 5. Set results as request attributes
     * 6. Forward to search results page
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
            
            System.out.println("✓ SearchServlet - GET request received");
            
            // ============================================
            // STEP 1: GET SEARCH QUERY PARAMETER
            // ============================================
            
            String searchQuery = request.getParameter("query");
            System.out.println("Received search query: '" + searchQuery + "'");
            
            // ============================================
            // STEP 2: SANITIZE AND VALIDATE INPUT
            // ============================================
            
            // Handle null or empty search
            List<Group> searchResults = new ArrayList<>();
            
            if (searchQuery != null && !searchQuery.trim().isEmpty()) {
                // Search query provided
                searchQuery = searchQuery.trim();
                System.out.println("Sanitized search query: '" + searchQuery + "'");
                
                // ============================================
                // STEP 3: PERFORM DATABASE SEARCH
                // ============================================
                
                // Query database for matching groups
                searchResults = groupDAO.searchGroups(searchQuery);
                System.out.println("✓ Search completed. Found " + searchResults.size() + " matching groups");
                
            } else {
                // No search query provided - return all groups
                System.out.println("✓ No search query provided. Returning all groups.");
                searchResults = groupDAO.getAllGroups();
                System.out.println("✓ Retrieved " + searchResults.size() + " total groups");
            }
            
            // ============================================
            // STEP 4: SET REQUEST ATTRIBUTES
            // ============================================
            
            // Set search results
            request.setAttribute("groups", searchResults);
            
            // Set search query (for displaying in search box)
            request.setAttribute("searchQuery", searchQuery != null ? searchQuery : "");
            
            // Set result count
            request.setAttribute("resultCount", searchResults.size());
            
            // Set flag to indicate this is search results
            request.setAttribute("isSearch", true);
            
            System.out.println("Setting attributes:");
            System.out.println("  - groups: " + searchResults.size() + " items");
            System.out.println("  - searchQuery: '" + (searchQuery != null ? searchQuery : "") + "'");
            System.out.println("  - resultCount: " + searchResults.size());
            
            // ============================================
            // STEP 5: FORWARD TO DASHBOARD/SEARCH RESULTS
            // ============================================
            
            // Can forward to dashboard.jsp (reuse same page for results)
            // Or create separate searchResults.jsp
            request.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(request, response);
            
        } catch (Exception e) {
            // ============================================
            // EXCEPTION HANDLING
            // ============================================
            
            System.err.println("✗ Error in SearchServlet - doGet()");
            e.printStackTrace();
            
            request.setAttribute("error", "Search error: " + e.getMessage());
            
            try {
                request.getRequestDispatcher("/WEB-INF/views/error/500.jsp").forward(request, response);
            } catch (ServletException | IOException ex) {
                ex.printStackTrace();
            }
        }
    }
    
    // ============================================
    // DOPOST() - HANDLE POST SEARCH REQUESTS
    // ============================================
    
    /**
     * Handles POST requests to /search
     * 
     * Purpose: Process search form submission via POST
     * 
     * Form Parameters:
     * - query: Search keyword from form input
     * 
     * Process:
     * - Redirect to GET with query parameter
     * - This follows REST conventions
     * - Enables bookmarking search results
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
            System.out.println("✓ SearchServlet - POST request received");
            
            // Get search query from POST
            String searchQuery = request.getParameter("query");
            System.out.println("POST search query: '" + searchQuery + "'");
            
            // ============================================
            // REDIRECT TO GET FOR PROPER HANDLING
            // ============================================
            
            // Build redirect URL
            String redirectUrl = request.getContextPath() + "/search";
            
            if (searchQuery != null && !searchQuery.trim().isEmpty()) {
                // Append query parameter
                redirectUrl += "?query=" + java.net.URLEncoder.encode(searchQuery, "UTF-8");
                System.out.println("Redirecting to: " + redirectUrl);
            }
            
            // Redirect to GET endpoint
            response.sendRedirect(redirectUrl);
            
        } catch (Exception e) {
            System.err.println("✗ Error in SearchServlet - doPost()");
            e.printStackTrace();
            request.setAttribute("error", "Search error: " + e.getMessage());
            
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
        System.out.println("✓ SearchServlet destroyed");
        super.destroy();
    }
    
    /**
     * Gets servlet information
     * 
     * @return 
    @Override
    public String getServletInfo() {
        return "Search Servlet - Handles group search functionality";
    }
}