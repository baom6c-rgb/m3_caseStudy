<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Chỉnh sửa phiếu mượn</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body { background-color: #f8f9fa; }
        .card {
            border-radius: 10px;
            overflow: hidden;
        }
        .card-header {
            background-color: #ffc107;
            color: #212529;
            font-size: 1.5rem;
            font-weight: 600;
        }
        .form-label { font-weight: 600; }
    </style>
</head>

<body>
<jsp:include page="/common/navbar.jsp" />

<div class="container mt-5">
    <div class="card shadow">
        <div class="card-header text-center">✏️ Chỉnh sửa phiếu mượn</div>

        <div class="card-body">
            <form action="${pageContext.request.contextPath}/borrow/edit" method="post">

                <input type="hidden" name="id" value="${borrow.id}">

                <!-- Sách -->
                <div class="mb-3">
                    <label class="form-label">Sách:</label>
                    <select name="bookId" class="form-select" disabled>
                        <c:forEach var="b" items="${books}">
                            <option value="${b.id}" ${b.id == borrow.bookId ? 'selected' : ''}>${b.title}</option>
                        </c:forEach>
                    </select>
                </div>

                <!-- Người mượn -->
                <div class="mb-3">
                    <label class="form-label">Người mượn:</label>
                    <input type="text" name="borrowerName" class="form-control"
                           value="${borrow.borrowerName}" required>
                </div>

                <!-- Ngày mượn -->
                <div class="mb-3">
                    <label class="form-label">Ngày mượn:</label>
                    <input type="date" name="borrowDate" class="form-control"
                           value="${borrow.borrowDate}" required>
                </div>

                <!-- Ngày trả -->
                <div class="mb-3">
                    <label class="form-label">Ngày trả:</label>
                    <input type="date" name="returnDate" class="form-control"
                           value="${borrow.returnDate}">
                </div>

                <!-- ✅ ĐÃ XÓA phần Dropdown trạng thái -->

                <div class="d-flex justify-content-start gap-3 mt-4">
                    <button class="btn btn-success px-4">
                        💾 Lưu thay đổi
                    </button>
                    <a href="${pageContext.request.contextPath}/borrow"
                       class="btn btn-secondary px-4">
                        ↩️ Quay lại
                    </a>
                </div>

            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
