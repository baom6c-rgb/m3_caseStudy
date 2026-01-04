<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Chi tiết phiếu mượn</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<jsp:include page="/common/navbar.jsp" />

<div class="container mt-4">

    <a href="${pageContext.request.contextPath}/borrow" class="btn btn-secondary mb-3">
        ← Quay lại
    </a>

    <div class="card shadow">

        <div class="card-header bg-info text-white">
            <h3 class="m-0">📄 Chi tiết phiếu mượn</h3>
        </div>

        <div class="card-body">

            <p><b>ID phiếu:</b> ${borrow.id}</p>
            <p><b>ID sách:</b> ${borrow.bookId}</p>
            <p><b>Người mượn:</b> ${borrow.borrowerName}</p>
            <p><b>Ngày mượn:</b> ${borrow.borrowDate}</p>

            <p>
                <b>Ngày trả:</b>
                <c:choose>
                    <c:when test="${empty borrow.returnDate}">
                        <span class="text-danger">⏳ Chưa trả</span>
                    </c:when>
                    <c:otherwise>
                        ✅ ${borrow.returnDate}
                    </c:otherwise>
                </c:choose>
            </p>

        </div>
    </div>

</div>

</body>
</html>
