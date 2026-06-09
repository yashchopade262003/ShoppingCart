<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Employee Dashboard</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#f4f6f9;min-height:100vh}
.navbar{background:#2c3e50;padding:15px 30px;display:flex;justify-content:space-between;align-items:center}
.navbar h1{color:#fff;font-size:1.4rem}
.navbar span{color:#bdc3c7;font-size:14px}
.container{max-width:900px;margin:40px auto;padding:0 20px}
h2{color:#2c3e50;margin-bottom:25px}
.grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(200px,1fr));gap:20px}
.card{background:#fff;padding:25px;border-radius:10px;box-shadow:0 2px 10px rgba(0,0,0,.08);text-align:center;text-decoration:none;color:#333;transition:.2s;border-top:4px solid #007bff}
.card:hover{transform:translateY(-3px);box-shadow:0 6px 20px rgba(0,0,0,.12)}
.card .icon{font-size:2rem;margin-bottom:10px}
.card h3{font-size:1rem;color:#555}
.card.green{border-top-color:#28a745}
.card.red{border-top-color:#dc3545}
.card.orange{border-top-color:#fd7e14}
.card.teal{border-top-color:#20c997}
.msg{background:#d4edda;color:#155724;padding:12px;border-radius:6px;margin-bottom:20px;font-size:14px}
</style>
</head>
<body>
<div class="navbar">
  <h1>🛒 ShoppingKart — Employee Dashboard</h1>
  <span>Welcome, <strong>${sessionScope.employeeName}</strong></span>
</div>
<div class="container">
  <c:if test="${not empty requestScope.message}">
    <div class="msg">${requestScope.message}</div>
  </c:if>
  <h2>Product Management</h2>
  <div class="grid">
    <a href="${pageContext.request.contextPath}/product?action=showAdd" class="card green">
      <div class="icon">➕</div>
      <h3>Add Product</h3>
    </a>
    <a href="${pageContext.request.contextPath}/product?action=list" class="card teal">
      <div class="icon">📋</div>
      <h3>View All Products</h3>
    </a>
    <a href="${pageContext.request.contextPath}/product?action=showUpdate" class="card orange">
      <div class="icon">✏️</div>
      <h3>Update Product</h3>
    </a>
    <a href="${pageContext.request.contextPath}/product-delete-product.jsp" class="card red">
      <div class="icon">🗑️</div>
      <h3>Delete Product</h3>
    </a>
  </div>
</div>
</body>
</html>
