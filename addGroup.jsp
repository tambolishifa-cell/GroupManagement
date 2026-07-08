<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Group - Group Management System</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <!-- Font Awesome Icons -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    
    <!-- Custom CSS -->
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
</head>
<body>
    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container-fluid">
            <a class="navbar-brand" href="${pageContext.request.contextPath}/">
                <i class="fas fa-project-diagram"></i>
                Group Management System
            </a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/">Home</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Main Content -->
    <div class="container mt-5">
        
        <!-- Page Header -->
        <div class="page-header mb-4">
            <h1>
                <i class="fas fa-plus-circle"></i> Add New Group
            </h1>
            <p class="text-muted">Create a new group in the system</p>
        </div>

        <!-- Error Messages -->
        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle"></i>
                <strong>Error!</strong> ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <!-- Form Card -->
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow-lg">
                    <div class="card-header">
                        <h5 class="mb-0">
                            <i class="fas fa-form"></i> Group Information
                        </h5>
                    </div>
                    <div class="card-body">
                        <!-- Add Group Form -->
                        <form method="POST" action="${pageContext.request.contextPath}/add-group" id="addGroupForm">
                            
                            <!-- Group Name Field -->
                            <div class="form-group mb-4">
                                <label for="groupName" class="form-label">
                                    Group Name
                                    <span class="required">*</span>
                                </label>
                                <input type="text" 
                                       class="form-control" 
                                       id="groupName" 
                                       name="groupName"
                                       placeholder="Enter group name (e.g., 'Frontend Developers')"
                                       value="${groupName}"
                                       required
                                       minlength="2"
                                       maxlength="255">
                                <small class="form-text text-muted">
                                    <i class="fas fa-info-circle"></i> 
                                    Group name must be between 2 and 255 characters
                                </small>
                            </div>

                            <!-- Form Actions -->
                            <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                                <!-- Cancel Button -->
                                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">
                                    <i class="fas fa-times"></i> Cancel
                                </a>
                                
                                <!-- Submit Button -->
                                <button type="submit" class="btn btn-success">
                                    <i class="fas fa-save"></i> Create Group
                                </button>
                            </div>
                        </form>
                    </div>
                </div>

                <!-- Info Box -->
                <div class="alert alert-info mt-4">
                    <h6>
                        <i class="fas fa-lightbulb"></i> Tips
                    </h6>
                    <ul class="mb-0">
                        <li>Use descriptive group names for easy identification</li>
                        <li>Group names must be unique in the system</li>
                        <li>Names are case-sensitive</li>
                        <li>You can edit or delete groups anytime from the dashboard</li>
                    </ul>
                </div>
            </div>
        </div>
    </div>

    <!-- Footer -->
    <footer class="bg-dark text-white text-center py-4 mt-5">
        <p>&copy; 2026 Group Management System. All rights reserved.</p>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- Form Validation Script -->
    <script>
        document.getElementById('addGroupForm').addEventListener('submit', function(e) {
            const groupName = document.getElementById('groupName').value.trim();
            
            // Additional validation
            if (groupName.length < 2) {
                e.preventDefault();
                alert('Group name must be at least 2 characters long');
                return false;
            }
            
            if (groupName.length > 255) {
                e.preventDefault();
                alert('Group name cannot exceed 255 characters');
                return false;
            }
            
            return true;
        });
    </script>
</body>
</html>