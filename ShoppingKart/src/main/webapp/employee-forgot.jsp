<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Employee Forgot Password</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:linear-gradient(to right,#74ebd5,#ACB6E5);display:flex;justify-content:center;align-items:center;height:100vh}
.card{background:#fff;padding:40px 35px;border-radius:12px;box-shadow:0 10px 25px rgba(0,0,0,.15);width:380px;text-align:center}
h2{color:#333;margin-bottom:10px}p{color:#666;font-size:14px;margin-bottom:20px}
input{width:100%;padding:12px;border:1px solid #ccc;border-radius:8px;font-size:14px;margin-bottom:20px}
.btn{width:100%;padding:12px;background:#5A67D8;color:#fff;border:none;border-radius:8px;font-size:16px;cursor:pointer;font-weight:500}
.btn:hover{background:#434190}
.error{background:#ffe0e0;color:#c00;padding:10px;border-radius:6px;margin-bottom:15px;font-size:14px}
</style>
</head>
<body>
<div class="card">
  <h2>Reset Employee Password</h2>
  <p>Enter your registered mobile number.</p>
  <% String err = (String)request.getAttribute("errorMessage"); if(err!=null){ %>
  <div class="error"><%=err%></div>
  <% } %>
  <form action="${pageContext.request.contextPath}/employee/forgot" method="post">
    <input type="tel" name="mob" placeholder="Enter mobile number" required>
    <button type="submit" class="btn">Verify & Continue</button>
  </form>
</div>
</body>
</html>
