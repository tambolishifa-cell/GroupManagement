<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Group Management System - Home</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <!-- Font Awesome Icons -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    
    <!-- Custom CSS -->
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    
    <style>
        /* Hero Section */
        .hero-section {
            background: linear-gradient(135deg, #007bff 0%, #0056b3 100%);
            color: white;
            padding: 80px 0;
            text-align: center;
            margin-bottom: 60px;
        }
        
        .hero-section h1 {
            font-size: 3rem;
            font-weight: bold;
            margin-bottom: 20px;
        }
        
        .hero-section p {
            font-size: 1.25rem;
            margin-bottom: 30px;
            opacity: 0.9;
        }
        
        .feature-card {
            border: none;
            border-radius: 10px;
            padding: 30px;
            text-align: center;
            transition: all 0.3s ease;
            height: 100%;
        }
        
        .feature-card:hover {
            transform: translateY(-10px);
            box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
        }
        
        .feature-card i {
            font-size: 3rem;
            color: #007bff;
            margin-bottom: 20px;
        }
        
        .feature-card h5 {
            font-weight: bold;
            margin-bottom: 15px;
        }
        
        .feature-card p {
            color: #666;
            margin-bottom: 0;
        }
        
        .cta-section {
            background-color: #f8f9fa;
            padding: 60px 0;
            text-align: center;
        }
        
        .cta-section h2 {
            font-size: 2rem;
            font-weight: bold;
            margin-bottom: 30px;
            color: #333;
        }
    </style>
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
                        <a class="nav-link active" href="${pageContext.request.contextPath}/">Home</a>
                    </li>
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
                    </li>
                </ul>
            </div>
        </div>
    </nav>

    <!-- Hero Section -->
    <section class="hero-section">
        <div class="container">
            <h1><i class="fas fa-users"></i> Group Management System</h1>
            <p>Manage groups efficiently with our simple and powerful application</p>
            <div class="d-flex gap-3 justify-content-center">
                <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-light btn-lg">
                    <i class="fas fa-arrow-right"></i> Go to Dashboard
                </a>
                <a href="${pageContext.request.contextPath}/add-group" class="btn btn-outline-light btn-lg">
                    <i class="fas fa-plus"></i> Add New Group
                </a>
            </div>
        </div>
    </section>

    <!-- Features Section -->
    <section class="features-section">
        <div class="container">
            <h2 class="text-center mb-5" style="font-size: 2rem; font-weight: bold; color: #333;">
                Features
            </h2>
            <div class="row g-4">
                <!-- Feature 1: Create -->
                <div class="col-md-6 col-lg-4">
                    <div class="feature-card bg-light">
                        <i class="fas fa-plus-circle"></i>
                        <h5>Create Groups</h5>
                        <p>Easily create new groups with just a few clicks. Simple and intuitive form.</p>
                    </div>
                </div>
                
                <!-- Feature 2: View -->
                <div class="col-md-6 col-lg-4">
                    <div class="feature-card bg-light">
                        <i class="fas fa-list"></i>
                        <h5>View & List</h5>
                        <p>View all your groups in a clean, organized table with full details.</p>
                    </div>
                </div>
                
                <!-- Feature 3: Edit -->
                <div class="col-md-6 col-lg-4">
                    <div class="feature-card bg-light">
                        <i class="fas fa-edit"></i>
                        <h5>Edit Groups</h5>
                        <p>Update group information anytime with our easy-to-use edit form.</p>
                    </div>
                </div>
                
                <!-- Feature 4: Delete -->
                <div class="col-md-6 col-lg-4">
                    <div class="feature-card bg-light">
                        <i class="fas fa-trash"></i>
                        <h5>Delete Groups</h5>
                        <p>Safely remove groups with soft delete - no permanent data loss.</p>
                    </div>
                </div>
                
                <!-- Feature 5: Search -->
                <div class="col-md-6 col-lg-4">
                    <div class="feature-card bg-light">
                        <i class="fas fa-search"></i>
                        <h5>Search Groups</h5>
                        <p>Quickly find groups by name with our powerful search functionality.</p>
                    </div>
                </div>
                
                <!-- Feature 6: Responsive -->
                <div class="col-md-6 col-lg-4">
                    <div class="feature-card bg-light">
                        <i class="fas fa-mobile-alt"></i>
                        <h5>Responsive Design</h5>
                        <p>Works perfectly on desktop, tablet, and mobile devices.</p>
                    </div>
                </div>
            </div>
        </div>
    </section>

    <!-- CTA Section -->
    <section class="cta-section my-5">
        <div class="container">
            <h2>Ready to Get Started?</h2>
            <p class="mb-4" style="font-size: 1.1rem; color: #666;">
                Start managing your groups today with our easy-to-use platform
            </p>
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary btn-lg me-3">
                <i class="fas fa-arrow-right"></i> View Dashboard
            </a>
            <a href="${pageContext.request.contextPath}/add-group" class="btn btn-success btn-lg">
                <i class="fas fa-plus"></i> Create First Group
            </a>
        </div>
    </section>

    <!-- Footer -->
    <footer class="bg-dark text-white text-center py-4 mt-5">
        <p>&copy; 2026 Group Management System. All rights reserved.</p>
        <p>Built with <i class="fas fa-heart text-danger"></i> using Java, Jakarta Servlet, and Bootstrap</p>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>