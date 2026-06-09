<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Delete Product</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#f4f6f9;display:flex;justify-content:center;align-items:center;min-height:100vh}
.card{background:#fff;padding:40px 35px;border-radius:12px;box-shadow:0 4px 20px rgba(0,0,0,.1);width:380px;text-align:center}
h2{color:#333;margin-bottom:10px}
p{color:#666;font-size:14px;margin-bottom:20px}
label{display:block;font-weight:600;margin:12px 0 4px;color:#555;font-size:14px;text-align:left}
input{width:100%;padding:10px;border:1px solid #ccc;border-radius:6px;font-size:14px;margin-bottom:5px}
.btn{width:100%;padding:12px;background:#dc3545;color:#fff;border:none;border-radius:6px;font-size:16px;cursor:pointer;margin-top:15px;font-weight:600}
.btn:hover{background:#c82333}
.btn-back{width:100%;padding:10px;background:#6c757d;color:#fff;border:none;border-radius:6px;font-size:14px;cursor:pointer;margin-top:10px;text-decoration:none;display:block;text-align:center}
.btn-back:hover{background:#5a6268}
</style>
</head>
<body>
<div class="card">
  <h2>🗑️ Delete Product</h2>
  <p>Enter the Product ID you want to permanently remove.</p>
  <form action="${pageContext.request.contextPath}/product?action=delete" method="get">
    <label>Product ID</label>
    <input type="number" name="id" placeholder="Enter product ID" required>
    <button type="submit" class="btn"
            onclick="return confirm('Are you sure you want to delete this product?')">
      Delete Product
    </button>
  </form>
  <a href="${pageContext.request.contextPath}/employee/dashboard" class="btn-back">← Back to Dashboard</a>
</div>
</body>
</html>
