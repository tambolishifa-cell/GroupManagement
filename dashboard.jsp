<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Group Management System</title>
    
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
                        <a class="nav-link active" href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
                    </li>
                </ul>
                
                <!-- Search Form in Navbar -->
                <form method="GET" action="${pageContext.request.contextPath}/search" class="d-flex ms-3">
                    <input class="form-control me-2" type="search" name="query" placeholder="Search groups..." 
                           value="${searchQuery}" aria-label="Search">
                    <button class="btn btn-outline-light" type="submit">
                        <i class="fas fa-search"></i>
                    </button>
                </form>
            </div>
        </div>
    </nav>

    <!-- Main Content -->
    <div class="container-fluid mt-4">
        
        <!-- Page Header -->
        <div class="page-header mb-4">
            <h1>
                <i class="fas fa-chart-bar"></i> Dashboard
            </h1>
            <p class="text-muted">Manage your groups efficiently</p>
        </div>

        <!-- Success Messages -->
        <c:if test="${not empty sessionScope.successMessage}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle"></i>
                <strong>Success!</strong> ${sessionScope.successMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <c:set var="successMessage" value="${null}" scope="session"/>
        </c:if>

        <!-- Info Messages -->
        <c:if test="${not empty sessionScope.infoMessage}">
            <div class="alert alert-info alert-dismissible fade show" role="alert">
                <i class="fas fa-info-circle"></i>
                <strong>Info:</strong> ${sessionScope.infoMessage}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <c:set var="infoMessage" value="${null}" scope="session"/>
        </c:if>

        <!-- Error Messages -->
        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle"></i>
                <strong>Error!</strong> ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <!-- Statistics Row -->
        <div class="row mb-4">
            <div class="col-md-4 col-lg-3">
                <div class="card stat-card">
                    <div class="stat-number">${totalGroups}</div>
                    <div class="stat-label">Total Active Groups</div>
                </div>
            </div>
            <div class="col-md-4 col-lg-3">
                <div class="card stat-card">
                    <div class="stat-number" style="border-left-color: #28a745;">
                        <i class="fas fa-check-circle text-success"></i>
                    </div>
                    <div class="stat-label">System Status</div>
                    <small class="text-success"><i class="fas fa-circle text-success"></i> All Systems Operational</small>
                </div>
            </div>
        </div>

        <!-- Action Buttons -->
        <div class="row mb-4">
            <div class="col-12">
                <div class="d-flex gap-2 flex-wrap">
                    <a href="${pageContext.request.contextPath}/add-group" class="btn btn-success">
                        <i class="fas fa-plus"></i> Add New Group
                    </a>
                    <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-info">
                        <i class="fas fa-sync-alt"></i> Refresh
                    </a>
                    <c:if test="${not empty searchQuery}">
                        <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-secondary">
                            <i class="fas fa-times"></i> Clear Search
                        </a>
                    </c:if>
                </div>
            </div>
        </div>

        <!-- Search Results Message -->
        <c:if test="${isSearch}">
            <div class="alert alert-info mb-4">
                <i class="fas fa-search"></i>
                <c:choose>
                    <c:when test="${resultCount == 0}">
                        No groups found matching "<strong>${searchQuery}</strong>"
                    </c:when>
                    <c:otherwise>
                        Showing <strong>${resultCount}</strong> result(s) for "<strong>${searchQuery}</strong>"
                    </c:otherwise>
                </c:choose>
            </div>
        </c:if>

        <!-- Groups Table -->
        <div class="card">
            <div class="card-header">
                <h5 class="mb-0">
                    <i class="fas fa-list"></i>
                    <c:choose>
                        <c:when test="${isSearch}">
                            Search Results
                        </c:when>
                        <c:otherwise>
                            All Active Groups
                        </c:otherwise>
                    </c:choose>
                </h5>
            </div>
            <div class="card-body">
                <c:choose>
                    <c:when test="${empty groups}">
                        <!-- Empty State -->
                        <div class="text-center py-5">
                            <i class="fas fa-inbox" style="font-size: 3rem; color: #ccc;"></i>
                            <p class="text-muted mt-3">No groups found</p>
                            <a href="${pageContext.request.contextPath}/add-group" class="btn btn-primary mt-3">
                                <i class="fas fa-plus"></i> Create Your First Group
                            </a>
                        </div>
                    </c:when>
                    <c:otherwise>
                        <!-- Groups Table -->
                        <div class="table-responsive">
                            <table class="table table-hover">
                                <thead>
                                    <tr>
                                        <th width="60">ID</th>
                                        <th>Group Name</th>
                                        <th width="120">Status</th>
                                        <th>Created Date</th>
                                        <th>Last Updated</th>
                                        <th width="200">Actions</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <!-- Iterate through groups -->
                                    <c:forEach var="group" items="${groups}">
                                        <tr>
                                            <!-- Group ID -->
                                            <td>
                                                <span class="badge bg-primary">${group.groupId}</span>
                                            </td>
                                            
                                            <!-- Group Name -->
                                            <td>
                                                <strong>${group.groupName}</strong>
                                            </td>
                                            
                                            <!-- Status Badge -->
                                            <td>
                                                <c:choose>
                                                    <c:when test="${group.active}">
                                                        <span class="status-badge active">
                                                            <i class="fas fa-check-circle"></i> Active
                                                        </span>
                                                    </c:when>
                                                    <c:otherwise>
                                                        <span class="status-badge inactive">
                                                            <i class="fas fa-times-circle"></i> Inactive
                                                        </span>
                                                    </c:otherwise>
                                                </c:choose>
                                            </td>
                                            
                                            <!-- Created Date -->
                                            <td>
                                                <small class="text-muted">${group.formattedCreatedAt}</small>
                                            </td>
                                            
                                            <!-- Updated Date -->
                                            <td>
                                                <small class="text-muted">${group.formattedUpdatedAt}</small>
                                            </td>
                                            
                                            <!-- Actions -->
                                            <td>
                                                <div class="table-actions">
                                                    <!-- Edit Button -->
                                                    <a href="${pageContext.request.contextPath}/update-group?id=${group.groupId}" 
                                                       class="btn btn-primary btn-sm">
                                                        <i class="fas fa-edit"></i> Edit
                                                    </a>
                                                    
                                                    <!-- Delete Button -->
                                                    <button class="btn btn-danger btn-sm" 
                                                            onclick="deleteGroup(${group.groupId}, '${group.groupName}')">
                                                        <i class="fas fa-trash"></i> Delete
                                                    </button>
                                                </div>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </tbody>
                            </table>
                        </div>
                        
                        <!-- Table Footer -->
                        <div class="text-muted text-center mt-3">
                            <small>Showing ${fn:length(groups)} of ${totalGroups} groups</small>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>

    <!-- Footer -->
    <footer class="bg-dark text-white text-center py-4 mt-5">
        <p>&copy 2026 Group Management System. All rights reserved.</p>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- Delete Confirmation Script -->
   <script>
function deleteGroup(groupId, groupName) {
    if (confirm("Are you sure you want to delete group '" + groupName + "'?")) {
        window.location.href = "${pageContext.request.contextPath}/DeleteGroupServlet?id=" + groupId;
    }
}
</script>
</body>
</html>