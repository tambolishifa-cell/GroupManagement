<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>500 - Server Error</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <!-- Font Awesome Icons -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    
    <style>
        body {
            display: flex;
            align-items: center;
            justify-content: center;
            min-height: 100vh;
            background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
        }
        
        .error-container {
            text-align: center;
            background: white;
            padding: 60px 40px;
            border-radius: 10px;
            box-shadow: 0 10px 40px rgba(0, 0, 0, 0.2);
            max-width: 500px;
        }
        
        .error-code {
            font-size: 6rem;
            font-weight: bold;
            color: #f5576c;
            margin-bottom: 20px;
        }
        
        .error-message {
            font-size: 1.5rem;
            color: #333;
            margin-bottom: 10px;
        }
        
        .error-description {
            color: #666;
            margin-bottom: 20px;
            font-size: 1rem;
        }
        
        .error-details {
            background-color: #f8f9fa;
            padding: 15px;
            border-radius: 5px;
            text-align: left;
            margin-bottom: 30px;
            font-size: 0.9rem;
            color: #666;
            max-height: 150px;
            overflow-y: auto;
        }
    </style>
</head>
<body>
    <div class="error-container">
        <div class="error-code">
            <i class="fas fa-server"></i> 500
        </div>
        <h1 class="error-message">Server Error</h1>
        <p class="error-description">
            An unexpected error occurred while processing your request.
        </p>
        
        <c:if test="${not empty error}">
            <div class="error-details">
                <strong>Error Details:</strong><br>
                ${error}
            </div>
        </c:if>
        
        <p class="text-muted mb-4">
            Our team has been notified. Please try again later.
        </p>
        
        <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-danger btn-lg me-2">
            <i class="fas fa-home"></i> Go to Dashboard
        </a>
        <a href="javascript:history.back()" class="btn btn-secondary btn-lg">
            <i class="fas fa-arrow-left"></i> Go Back
        </a>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>