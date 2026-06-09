<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Update Product</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#f4f6f9;display:flex;justify-content:center;align-items:center;min-height:100vh}
.card{background:#fff;padding:40px 35px;border-radius:12px;box-shadow:0 4px 20px rgba(0,0,0,.1);width:400px}
h2{text-align:center;color:#333;margin-bottom:25px}
label{display:block;font-weight:600;margin:12px 0 4px;color:#555;font-size:14px}
input{width:100%;padding:10px;border:1px solid #ccc;border-radius:6px;font-size:14px}
.btn{width:100%;padding:12px;background:#007bff;color:#fff;border:none;border-radius:6px;font-size:16px;cursor:pointer;margin-top:20px;font-weight:600}
.btn:hover{background:#0056b3}
.btn-back{width:100%;padding:10px;background:#6c757d;color:#fff;border:none;border-radius:6px;font-size:14px;cursor:pointer;margin-top:10px;text-decoration:none;display:block;text-align:center}
.btn-back:hover{background:#5a6268}
.error{background:#ffe0e0;color:#c00;padding:10px;border-radius:6px;margin-bottom:15px;font-size:14px;text-align:center}
</style>
</head>
<body>
<div class="card">
  <h2>Update Product</h2>
  <% String err = (String)request.getAttribute("errorMessage"); if(err!=null){ %>
  <div class="error"><%=err%></div>
  <% } %>
  <form action="${pageContext.request.contextPath}/product?action=update" method="post">
    <label>Product ID</label>
    <input type="number" name="id" placeholder="Enter existing product ID" required>
    <label>New Product Name</label>
    <input type="text" name="pname" placeholder="Enter new product name" required>
    <label>New Category</label>
    <input type="text" name="cname" placeholder="Enter new category" required>
    <button type="submit" class="btn">Update Product</button>
  </form>
  <a href="${pageContext.request.contextPath}/employee/dashboard" class="btn-back">← Back to Dashboard</a>
</div>
</body>
</html>
