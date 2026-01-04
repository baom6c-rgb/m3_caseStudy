<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Xóa sách</title>

    <!-- Bootstrap -->
    <link
            href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
            rel="stylesheet"
    />
</head>

<body class="bg-light">
<jsp:include page="/common/navbar.jsp" />

<div class="container mt-5">

    <div class="card shadow border-danger">
        <div class="card-header bg-danger text-white text-center">
            <h3 class="m-0">Xác nhận xóa sách</h3>
        </div>

        <div class="card-body">
            <p class="fs-5 text-danger">
                ⚠ Bạn có chắc chắn muốn xóa sách này?
            </p>

            <ul class="list-group mb-4">
                <li class="list-group-item"><b>ID:</b> ${book.id}</li>
                <li class="list-group-item"><b>Tiêu đề:</b> ${book.title}</li>
                <li class="list-group-item"><b>Tác giả:</b> ${book.author}</li>
            </ul>

            <form method="post"
                  action="${pageContext.request.contextPath}/books/delete"
                  onsubmit="return confirm('Bạn có chắc chắn muốn xóa không?');">
                <input type="hidden" name="id" value="${book.id}" />
                <button type="submit" class="btn btn-danger px-4">
                    XÓA
                </button>
            </form>
        </div>

    </div>

</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
