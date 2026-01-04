<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sách sách</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css">
</head>
<body>
<jsp:include page="/common/navbar.jsp" />

<div class="container">
    <h2 class="mb-4">📚 Quản lý sách</h2>

    <!-- FORM SEARCH -->
    <form class="row g-3 mb-3" method="get" action="${pageContext.request.contextPath}/books">
        <div class="col-auto">
            <input type="text" class="form-control" name="keyword" value="${keyword}" placeholder="Tìm theo tên hoặc tác giả...">
        </div>
        <div class="col-auto">
            <button type="submit" class="btn btn-primary">Tìm</button>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Reset</a>
            <a href="${pageContext.request.contextPath}/books/add" class="btn btn-success">+ Thêm sách</a>
        </div>
    </form>

    <!-- TABLE SÁCH -->
    <table class="table table-striped table-bordered">
        <thead>
        <tr>
            <th>ID</th>
            <th>Tên sách</th>
            <th>Tác giả</th>
            <th>Năm XB</th>
            <th>Thể loại</th>
            <th>Tình trạng</th>
            <th>Action</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="b" items="${books}">
            <tr>
                <td>${b.id}</td>
                <td>${b.title}</td>
                <td>${b.author}</td>
                <td>${b.publishYear}</td>
                <td>${b.category}</td>
                <td>
                    <c:choose>
                        <c:when test="${b.available}">Còn</c:when>
                        <c:otherwise>Hết</c:otherwise>
                    </c:choose>
                </td>
                <td>
                    <a href="${pageContext.request.contextPath}/books/detail?id=${b.id}" class="btn btn-info btn-sm">Xem</a>
                    <a href="${pageContext.request.contextPath}/books/edit?id=${b.id}" class="btn btn-warning btn-sm">Sửa</a>
                    <a href="${pageContext.request.contextPath}/books/delete?id=${b.id}" class="btn btn-danger btn-sm">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

    <c:if test="${empty books}">
        <p>Không có sách.</p>
    </c:if>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
