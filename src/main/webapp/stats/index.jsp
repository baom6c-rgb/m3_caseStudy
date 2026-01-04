<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Thống kê thư viện</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>

<jsp:include page="/common/navbar.jsp" />

<div class="container mt-4">

    <h2>📊 Thống kê thư viện</h2>
    <div class="row mt-4">

        <!-- Tổng quan -->
        <div class="col-md-4">
            <div class="card p-3 shadow">
                <h5>Tổng sách</h5>
                <p class="fw-bold fs-4">${stats.totalBooks}</p>

                <h6 class="text-success">Còn: ${stats.availableBooks}</h6>
                <h6 class="text-danger">Hết: ${stats.unavailableBooks}</h6>
            </div>
        </div>

        <!-- Lượt mượn -->
        <div class="col-md-4">
            <div class="card p-3 shadow">
                <h5>Lượt mượn</h5>
                <p class="fw-bold fs-4">${stats.totalBorrow}</p>

                <h6 class="text-danger">Quá hạn: ${stats.overdueBorrow}</h6>
            </div>
        </div>

    </div>

    <!-- Top sách mượn nhiều -->
    <h3 class="mt-5">📈 Top sách mượn nhiều nhất</h3>
    <table class="table table-bordered mt-3">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Tên sách</th>
            <th>Tác giả</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="b" items="${topBooks}">
            <tr>
                <td>${b.id}</td>
                <td>${b.title}</td>
                <td>${b.author}</td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

</div>

</body>
</html>
