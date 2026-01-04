<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Trả sách</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<jsp:include page="/common/navbar.jsp" />

<div class="container mt-5">

    <div class="card shadow">

        <div class="card-header bg-success text-white">
            <h3 class="m-0 text-center">📘 Ghi nhận trả sách</h3>
        </div>

        <div class="card-body">

            <p><b>Người mượn:</b> ${borrow.borrowerName}</p>
            <p><b>Ngày mượn:</b> ${borrow.borrowDate}</p>

            <form action="${pageContext.request.contextPath}/borrow/returnBook" method="post">

                <input type="hidden" name="id" value="${borrow.id}">

                <label class="form-label">Ngày trả:</label>
                <input type="date" name="returnDate" class="form-control mb-3" required>

                <button class="btn btn-success px-4">✔ Xác nhận</button>
                <a href="${pageContext.request.contextPath}/borrow"
                   class="btn btn-secondary px-4 ms-2">Hủy</a>

            </form>

        </div>
    </div>

</div>

</body>
</html>
