<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/style.css">

</head>

<body>

<nav class="navbar navbar-expand-lg site-navbar mb-4">
    <div class="container">

        <a class="navbar-brand fw-bold text-white" href="${pageContext.request.contextPath}/books">
            📚 Library Manager
        </a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                data-bs-target="#navbarNav" aria-controls="navbarNav" aria-expanded="false"
                aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto align-items-center">

                <li class="nav-item">
                    <a class="nav-link ${request.getRequestURI().contains("/books") ? "active" : ""}"
                       href="${pageContext.request.contextPath}/books">
                        📘 Danh sách sách
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link ${request.getRequestURI().contains("/borrow") ? "active" : ""}"
                       href="${pageContext.request.contextPath}/borrow">
                        📗 Mượn / Trả sách
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link ${request.getRequestURI().contains("/stats") ? "active" : ""}"
                       href="${pageContext.request.contextPath}/stats">
                        📊 Thống kê
                    </a>
                </li>

            </ul>
        </div>

    </div>
</nav>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
