<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Thêm sách mới</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/resources/css/style.css" rel="stylesheet">

</head>
<body>
<jsp:include page="/common/navbar.jsp" />

<div class="container mt-5">
    <h2 class="mb-4">➕ Thêm sách mới</h2>

    <form action="${pageContext.request.contextPath}/books/add" method="post" class="needs-validation" novalidate>

        <div class="mb-3">
            <label for="title" class="form-label">Tên sách:</label>
            <input type="text" class="form-control" id="title" name="title" required>
            <div class="invalid-feedback">
                Vui lòng nhập tên sách.
            </div>
        </div>

        <div class="mb-3">
            <label for="author" class="form-label">Tác giả:</label>
            <input type="text" class="form-control" id="author" name="author" required>
            <div class="invalid-feedback">
                Vui lòng nhập tên tác giả.
            </div>
        </div>

        <div class="mb-3">
            <label for="publishYear" class="form-label">Năm xuất bản:</label>
            <input type="number" class="form-control" id="publishYear" name="publishYear" required>
            <div class="invalid-feedback">
                Vui lòng nhập năm xuất bản hợp lệ.
            </div>
        </div>

        <div class="mb-3">
            <label for="category" class="form-label">Thể loại:</label>
            <input type="text" class="form-control" id="category" name="category">
        </div>

        <!-- ✅ MÔ TẢ SÁCH -->
        <div class="mb-3">
            <label for="description" class="form-label">Mô tả sách:</label>
            <textarea class="form-control" id="description" name="description" rows="4"></textarea>
        </div>

        <button type="submit" class="btn btn-primary">Lưu</button>
        <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary ms-2">← Quay lại</a>
    </form>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
<script>
    // Bootstrap form validation
    (function () {
        'use strict'
        const forms = document.querySelectorAll('.needs-validation')
        Array.from(forms).forEach(function (form) {
            form.addEventListener('submit', function (event) {
                if (!form.checkValidity()) {
                    event.preventDefault()
                    event.stopPropagation()
                }
                form.classList.add('was-validated')
            }, false)
        })
    })()
</script>

</body>
</html>
