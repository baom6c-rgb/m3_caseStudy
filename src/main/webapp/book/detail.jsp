<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Chi tiết sách</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>
<jsp:include page="/common/navbar.jsp" />

<div class="container mt-4">

    <h2 class="mb-3">📘 Chi tiết sách</h2>

    <div class="card shadow-sm">
        <div class="card-body">

            <h4 class="fw-bold mb-3">${book.title}</h4>

            <p><strong>Tác giả:</strong> ${book.author}</p>
            <p><strong>Năm xuất bản:</strong> ${book.publishYear}</p>
            <p><strong>Thể loại:</strong> ${book.category}</p>

            <p>
                <strong>Tình trạng:</strong>
                <c:choose>
                    <c:when test="${book.available}">✅ Còn</c:when>
                    <c:otherwise>❌ Hết</c:otherwise>
                </c:choose>
            </p>

            <!-- ✅ MÔ TẢ SÁCH -->
            <div class="book-description">
                <p>
                    <strong>Mô tả:</strong><br>
                    <span>
            <c:choose>
                <c:when test="${not empty book.description}">
                    ${book.description}
                </c:when>
                <c:otherwise>
                    <i>Không có mô tả.</i>
                </c:otherwise>
            </c:choose>
        </span>
                </p>
            </div>


            <!-- ✅ SỐ LƯỢT MƯỢN -->
            <p><strong>Số lượt mượn:</strong> ${borrowCount}</p>

            <a href="${pageContext.request.contextPath}/books"
               class="btn btn-secondary mt-3">
                ← Quay lại danh sách
            </a>

        </div>
    </div>

</div>
</body>
</html>
