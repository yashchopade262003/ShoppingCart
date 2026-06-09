<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Customer Portal</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#f0f2f5;display:flex;justify-content:center;align-items:center;height:100vh}
.card{background:#fff;padding:40px;border-radius:12px;box-shadow:0 4px 20px rgba(0,0,0,.1);text-align:center;width:300px}
h2{margin-bottom:30px;color:#333}
.btn{display:block;width:100%;padding:12px;margin:10px 0;border:none;border-radius:8px;font-size:16px;cursor:pointer;text-decoration:none;text-align:center;transition:.2s}
.btn-green{background:#4CAF50;color:#fff}.btn-green:hover{background:#45a049}
.btn-blue{background:#007bff;color:#fff}.btn-blue:hover{background:#0056b3}
</style>
</head>
<body>
<div class="card">
  <h2>🛒 Customer Portal</h2>
  <a href="${pageContext.request.contextPath}/customer-signup.jsp" class="btn btn-green">Sign Up</a>
  <a href="${pageContext.request.contextPath}/customer-signin.jsp" class="btn btn-blue">Sign In</a>
</div>
</body>
</html>
