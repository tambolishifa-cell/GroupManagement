<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Edit Group - Group Management System</title>
    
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
                <i class="fas fa-edit"></i> Edit Group
            </h1>
            <p class="text-muted">Update group information</p>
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
        <c:if test="${not empty group}">
            <div class="row justify-content-center">
                <div class="col-md-6">
                    <div class="card shadow-lg">
                        <div class="card-header">
                            <h5 class="mb-0">
                                <i class="fas fa-info-circle"></i> Update Group Details
                            </h5>
                        </div>
                        <div class="card-body">
                            <!-- Edit Group Form -->
                            <form method="POST" action="${pageContext.request.contextPath}/update-group" id="editGroupForm">
                                
                                <!-- Group ID (Hidden) -->
                                <input type="hidden" name="groupId" value="${group.groupId}">
                                
                                <!-- Group Information -->
                                <div class="alert alert-info">
                                    <strong>Group ID:</strong> ${group.groupId}<br>
                                    <strong>Created:</strong> ${group.formattedCreatedAt}<br>
                                    <strong>Last Updated:</strong> ${group.formattedUpdatedAt}
                                </div>
                                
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
                                           placeholder="Enter group name"
                                           value="${group.groupName}"
                                           required
                                           minlength="2"
                                           maxlength="255">
                                    <small class="form-text text-muted">
                                        <i class="fas fa-info-circle"></i> 
                                        Group name must be between 2 and 255 characters
                                    </small>
                                </div>

                                <!-- Active Status Checkbox -->
                                <div class="form-group mb-4">
                                    <div class="form-check">
                                        <input type="checkbox" 
                                               class="form-check-input" 
                                               id="isActive" 
                                               name="isActive"
                                               <c:if test="${group.active}">checked</c:if>>
                                        <label class="form-check-label" for="isActive">
                                            <i class="fas fa-check-circle text-success"></i> 
                                            Active (Unchecking will hide this group from dashboard)
                                        </label>
                                    </div>
                                </div>

                                <!-- Form Actions -->
                                <div class="d-grid gap-2 d-md-flex justify-content-md-end">
                                    <!-- Cancel Button -->
                                    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">
                                        <i class="fas fa-times"></i> Cancel
                                    </a>
                                    
                                    <!-- Submit Button -->
                                    <button type="submit" class="btn btn-primary">
                                        <i class="fas fa-save"></i> Update Group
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
                            <li>Change the group name to something more descriptive if needed</li>
                            <li>Uncheck "Active" to hide the group from the dashboard (soft delete)</li>
                            <li>Group creation date cannot be changed</li>
                            <li>All changes are saved immediately</li>
                        </ul>
                    </div>
                </div>
            </div>
        </c:if>

        <!-- Group Not Found -->
        <c:if test="${empty group}">
            <div class="alert alert-danger">
                <i class="fas fa-exclamation-triangle"></i>
                <strong>Error:</strong> Group not found. It may have been deleted or the ID is invalid.
            </div>
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary">
                <i class="fas fa-arrow-left"></i> Back to Dashboard
            </a>
        </c:if>
    </div>

    <!-- Footer -->
    <footer class="bg-dark text-white text-center py-4 mt-5">
        <p>&copy; 2026 Group Management System. All rights reserved.</p>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- Form Validation Script -->
    <script>
        document.getElementById('editGroupForm').addEventListener('submit', function(e) {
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