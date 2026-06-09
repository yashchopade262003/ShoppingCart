<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Forgot Password</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#f0f2f5;display:flex;justify-content:center;align-items:center;height:100vh}
.card{background:#fff;padding:40px 35px;border-radius:12px;box-shadow:0 4px 20px rgba(0,0,0,.1);width:360px;text-align:center}
h2{color:#333;margin-bottom:20px}
p{color:#666;font-size:14px;margin-bottom:20px}
input{width:100%;padding:10px;border:1px solid #ccc;border-radius:6px;font-size:14px;margin-bottom:20px}
.btn{width:100%;padding:12px;background:#28a745;color:#fff;border:none;border-radius:6px;font-size:16px;cursor:pointer}
.btn:hover{background:#218838}
.error{background:#ffe0e0;color:#c00;padding:10px;border-radius:6px;margin-bottom:15px;font-size:14px}
</style>
</head>
<body>
<div class="card">
  <h2>Forgot Password</h2>
  <p>Enter your registered mobile number to reset your password.</p>
  <% String err = (String)request.getAttribute("errorMessage"); if(err!=null){ %>
  <div class="error"><%=err%></div>
  <% } %>
  <form action="${pageContext.request.contextPath}/customer/forgot" method="post">
    <input type="tel" name="mobno" placeholder="Enter registered mobile number" required>
    <button type="submit" class="btn">Verify & Continue</button>
  </form>
</div>
</body>
</html>
