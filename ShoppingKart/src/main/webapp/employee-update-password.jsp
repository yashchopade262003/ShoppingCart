<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Reset Password</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#f0f2f5;display:flex;justify-content:center;align-items:center;height:100vh}
.card{background:#fff;padding:40px 35px;border-radius:12px;box-shadow:0 4px 20px rgba(0,0,0,.1);width:360px;text-align:center}
h2{color:#333;margin-bottom:20px}
input{width:100%;padding:10px;border:1px solid #ccc;border-radius:6px;font-size:14px;margin-bottom:20px}
.btn{width:100%;padding:12px;background:#28a745;color:#fff;border:none;border-radius:6px;font-size:16px;cursor:pointer}
.btn:hover{background:#218838}
</style>
</head>
<body>
<div class="card">
  <h2>Set New Password</h2>
  <form action="${pageContext.request.contextPath}/employee/reset-password" method="post">
    <input type="password" name="pass" placeholder="Enter new password" required>
    <button type="submit" class="btn">Reset Password</button>
  </form>
</div>
</body>
</html>
