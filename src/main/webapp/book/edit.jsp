<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
    <meta charset="UTF-8">
    <title>Sửa sách</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/css/style.css">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>

</head>
<body>
<jsp:include page="/common/navbar.jsp" />
<div class="container mt-4">
    <h2>✏️ Sửa sách</h2>

    <form action="${pageContext.request.contextPath}/books/edit" method="post" class="mt-3">
        <input type="hidden" name="id" value="${book.id}">

        <div class="mb-3">
            <label class="form-label">Tên sách</label>
            <input type="text" name="title" class="form-control" value="${book.title}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Tác giả</label>
            <input type="text" name="author" class="form-control" value="${book.author}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Năm xuất bản</label>
            <input type="number" name="publishYear" class="form-control" value="${book.publishYear}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Thể loại</label>
            <input type="text" name="category" class="form-control" value="${book.category}">
        </div>

        <!-- ✅ THÊM PHẦN MÔ TẢ -->
        <div class="mb-3">
            <label class="form-label">Mô tả sách</label>
            <textarea name="description" rows="4" class="form-control"
                      placeholder="Nhập mô tả nội dung sách...">${book.description}</textarea>
        </div>

        <div class="mb-3 form-check">
            <input type="checkbox" class="form-check-input" name="available"
            ${book.available ? "checked" : ""}>
            <label class="form-check-label">Còn sách</label>
        </div>


        <button type="submit" class="btn btn-primary">Cập nhật</button>
        <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Quay lại</a>
    </form>
</div>
</body>
</html>
