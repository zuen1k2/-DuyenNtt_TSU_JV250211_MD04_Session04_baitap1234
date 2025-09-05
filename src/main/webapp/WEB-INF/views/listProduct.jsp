<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title> Danh sach san pham </title>
</head>
<body>
<h1>Danh sách sản phẩm</h1>
<form action="products" method="get">
    <label for="searchProductName">Tìm kiếm sản phẩm:</label>
    <input type="text" value="${not empty searchProductName ? searchProductName : ""}" id="searchProductName" name="searchProductName" placeholder="Nhập tên sản phẩm">
    <input type="submit" value="Tìm kiếm">
</form>

<table border="1">
    <thead>
    <tr>
        <th>ID</th>
        <th>Tên sản phẩm</th>
        <th>Giá</th>
        <th>Số lượng</th>
        <th>Mô tả</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="product" items="${products}">
        <tr>
            <td>${product.id}</td>
            <td>${product.productName}</td>
            <td>${product.price}</td>
            <td>${product.stock}</td>
            <td>${product.description}</td>
        </tr>
    </c:forEach>
    </tbody>
</table>
</body>
</html>
