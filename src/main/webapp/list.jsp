<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Danh sách mượn</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body { background-color: #f8f9fa; }
        h2 { font-weight: 600; }

        .table thead th { vertical-align: middle; }
        .table td, .table th { padding: 12px 16px; }

        .btn-sm {
            padding: 6px 12px;
            font-size: 14px;
            border-radius: 6px;
        }

        /* ✅ Căn trái cột hành động */
        .action-buttons {
            display: flex;
            justify-content: flex-start;
            align-items: center;
            gap: 8px;
            flex-wrap: wrap;
        }

        /* ✅ Tô màu nhẹ nhàng, chuyên nghiệp */
        .btn-info {
            background-color: #17a2b8;
            border: none;
        }
        .btn-warning {
            background-color: #ffc107;
            border: none;
        }
        .btn-danger {
            background-color: #dc3545;
            border: none;
        }
        .btn-success {
            background-color: #28a745;
            border: none;
        }

        /* ✅ Hover mượt hơn */
        .btn:hover {
            opacity: 0.85;
            transform: translateY(-1px);
            transition: all 0.15s ease-in-out;
        }

        /* ✅ Bóng nhẹ cho bảng */
        .table-container {
            background: white;
            border-radius: 10px;
            box-shadow: 0 3px 10px rgba(0, 0, 0, 0.08);
            padding: 10px;
        }
    </style>
</head>

<body>
<jsp:include page="/common/navbar.jsp" />

<div class="container mt-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h2>📚 Danh sách phiếu mượn</h2>
        <a href="${pageContext.request.contextPath}/borrow/borrowBook" class="btn btn-primary shadow-sm">
            ➕ Tạo phiếu mượn
        </a>
    </div>

    <div class="table-container">
        <div class="table-responsive">
            <table class="table table-bordered table-hover align-middle">
                <thead class="table-dark text-center">
                <tr>
                    <th>ID</th>
                    <th>ID Sách</th>
                    <th>Người mượn</th>
                    <th>Ngày mượn</th>
                    <th>Ngày trả</th>
                    <th width="30%">Hành động</th>
                </tr>
                </thead>

                <tbody>
                <c:forEach var="b" items="${borrowList}">
                    <tr>
                        <td class="text-center fw-semibold">${b.id}</td>
                        <td class="text-center">${b.bookId}</td>
                        <td>${b.borrowerName}</td>
                        <td class="text-center">${b.borrowDate}</td>

                        <td class="text-center">
                            <c:choose>
                                <c:when test="${not empty b.returnDate}">
                                    ✅ ${b.returnDate}
                                </c:when>
                                <c:otherwise>⏳ Chưa trả</c:otherwise>
                            </c:choose>
                        </td>

                        <!-- ✅ Cột hành động căn trái -->
                        <td>
                            <div class="action-buttons">
                                <a href="${pageContext.request.contextPath}/borrow/detail?id=${b.id}"
                                   class="btn btn-info btn-sm text-white">📖 Chi tiết</a>

                                <a href="${pageContext.request.contextPath}/borrow/edit?id=${b.id}"
                                   class="btn btn-warning btn-sm text-dark">✏️ Cập nhật</a>

                                <a href="${pageContext.request.contextPath}/borrow/delete?id=${b.id}"
                                   class="btn btn-danger btn-sm"
                                   onclick="return confirm('Bạn có chắc muốn xoá phiếu mượn #${b.id} không?');">
                                    🗑 Xoá
                                </a>

                                <c:if test="${empty b.returnDate}">
                                    <a href="${pageContext.request.contextPath}/borrow/returnBook?id=${b.id}"
                                       class="btn btn-success btn-sm">📦 Trả sách</a>
                                </c:if>
                            </div>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
