<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Xoá phiếu mượn</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/common/navbar.jsp" />

<div class="container mt-5">
    <h3 class="text-danger mb-4">⚠️ Xác nhận xoá phiếu mượn</h3>

    <p>Bạn có chắc muốn xoá phiếu mượn của <strong>${borrow.borrowerName}</strong> (sách ID ${borrow.bookId}) không?</p>

    <form action="${pageContext.request.contextPath}/borrow/delete" method="post">
        <input type="hidden" name="id" value="${borrow.id}">
        <button type="submit" class="btn btn-danger">Xoá</button>
        <a href="${pageContext.request.contextPath}/borrow" class="btn btn-secondary">Huỷ</a>
    </form>
</div>

</body>
</html>
