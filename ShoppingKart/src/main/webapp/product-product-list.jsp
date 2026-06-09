<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>All Products</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#f4f6f9;min-height:100vh}
.navbar{background:#2c3e50;padding:15px 30px;display:flex;justify-content:space-between;align-items:center}
.navbar h1{color:#fff;font-size:1.3rem}
.navbar a{color:#bdc3c7;text-decoration:none;font-size:14px;margin-left:15px}
.navbar a:hover{color:#fff}
.container{max-width:900px;margin:40px auto;padding:0 20px}
h2{color:#2c3e50;margin-bottom:20px}
.alert-success{background:#d4edda;color:#155724;padding:12px 16px;border-radius:6px;margin-bottom:20px;font-size:14px}
.alert-error{background:#f8d7da;color:#721c24;padding:12px 16px;border-radius:6px;margin-bottom:20px;font-size:14px}
table{width:100%;border-collapse:collapse;background:#fff;border-radius:10px;overflow:hidden;box-shadow:0 2px 10px rgba(0,0,0,.08)}
thead{background:#2c3e50;color:#fff}
th,td{padding:14px 18px;text-align:left;font-size:14px}
tbody tr:nth-child(even){background:#f8f9fa}
tbody tr:hover{background:#e9ecef}
.btn-delete{padding:7px 14px;background:#dc3545;color:#fff;border:none;border-radius:5px;cursor:pointer;font-size:13px;text-decoration:none}
.btn-delete:hover{background:#c82333}
.empty{text-align:center;color:#888;padding:40px;font-size:15px}
.actions{margin-bottom:20px;display:flex;gap:12px}
.btn-action{padding:10px 20px;border:none;border-radius:7px;font-size:14px;cursor:pointer;text-decoration:none;display:inline-block;font-weight:600}
.btn-add{background:#28a745;color:#fff}.btn-add:hover{background:#218838}
.btn-back{background:#6c757d;color:#fff}.btn-back:hover{background:#5a6268}
</style>
</head>
<body>
<div class="navbar">
  <h1>🛒 ShoppingKart — Product List</h1>
  <div>
    <a href="${pageContext.request.contextPath}/employee/dashboard">Dashboard</a>
    <a href="${pageContext.request.contextPath}/employee/logout" style="margin-left:15px">Logout</a>
  </div>
</div>
<div class="container">

  <c:if test="${not empty requestScope.message}">
    <div class="alert-success">${requestScope.message}</div>
  </c:if>
  <c:if test="${not empty requestScope.errorMessage}">
    <div class="alert-error">${requestScope.errorMessage}</div>
  </c:if>

  <div class="actions">
    <a href="${pageContext.request.contextPath}/product?action=showAdd" class="btn-action btn-add">+ Add Product</a>
    <a href="${pageContext.request.contextPath}/employee/dashboard" class="btn-action btn-back">← Back</a>
  </div>

  <h2>All Products</h2>

  <table>
    <thead>
      <tr>
        <th>#</th>
        <th>Product ID</th>
        <th>Product Name</th>
        <th>Category</th>
        <th>Action</th>
      </tr>
    </thead>
    <tbody>
      <c:choose>
        <c:when test="${empty products}">
          <tr><td colspan="5" class="empty">No products found. Add one to get started.</td></tr>
        </c:when>
        <c:otherwise>
          <c:forEach var="product" items="${products}" varStatus="loop">
            <tr>
              <td>${loop.count}</td>
              <td>${product.id}</td>
              <td>${product.productName}</td>
              <td>${product.category}</td>
              <td>
                <a href="${pageContext.request.contextPath}/product?action=delete&id=${product.id}"
                   class="btn-delete"
                   onclick="return confirm('Delete product #${product.id}?')">Delete</a>
              </td>
            </tr>
          </c:forEach>
        </c:otherwise>
      </c:choose>
    </tbody>
  </table>
</div>
</body>
</html>
