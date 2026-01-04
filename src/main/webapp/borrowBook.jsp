<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Mượn sách</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<jsp:include page="/common/navbar.jsp" />

<div class="container mt-5">

    <div class="card shadow">
        <div class="card-header bg-primary text-white">
            <h3 class="m-0 text-center">📗 Tạo phiếu mượn sách</h3>
        </div>

        <div class="card-body">
            <form action="${pageContext.request.contextPath}/borrow/borrowBook" method="post">

                <!-- Chọn sách -->
                <label class="form-label">Sách:</label>
                <select name="bookId" class="form-select mb-3" required>
                    <c:forEach var="b" items="${books}">
                        <option value="${b.id}">${b.title}</option>
                    </c:forEach>
                </select>

                <!-- Người mượn -->
                <label class="form-label">Người mượn:</label>
                <input type="text" name="borrowerName" class="form-control mb-3" required>

                <!-- Ngày mượn -->
                <label class="form-label">Ngày mượn:</label>
                <input type="date" name="borrowDate" class="form-control mb-3" required>

                <!-- Ngày trả -->
                <label class="form-label">Ngày trả (không bắt buộc):</label>
                <input type="date" name="returnDate" class="form-control mb-3">

                <div class="d-flex justify-content-start">
                    <button class="btn btn-success px-4">✔ Xác nhận</button>
                    <a href="${pageContext.request.contextPath}/borrow"
                       class="btn btn-secondary px-4 ms-2">Hủy</a>
                </div>
            </form>
        </div>
    </div>
</div>

</body>
</html>
