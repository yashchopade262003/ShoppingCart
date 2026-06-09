<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Customer Sign In</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#f4f4f4;display:flex;justify-content:center;align-items:center;height:100vh}
.card{background:#fff;padding:40px 35px;border-radius:12px;box-shadow:0 4px 20px rgba(0,0,0,.1);width:360px}
h2{text-align:center;color:#333;margin-bottom:25px}
label{display:block;font-weight:600;margin:12px 0 4px;color:#555;font-size:14px}
input{width:100%;padding:10px;border:1px solid #ccc;border-radius:6px;font-size:14px}
.btn{width:100%;padding:12px;background:#4CAF50;color:#fff;border:none;border-radius:6px;font-size:16px;cursor:pointer;margin-top:20px}
.btn:hover{background:#45a049}
.links{text-align:center;margin-top:12px;font-size:14px}
.links a{color:#007bff;text-decoration:none;margin:0 8px}
.error{background:#ffe0e0;color:#c00;padding:10px;border-radius:6px;margin-bottom:15px;font-size:14px;text-align:center}
</style>
</head>
<body>
<div class="card">
  <h2>Customer Sign In</h2>
  <% String err = (String)request.getAttribute("errorMessage"); if(err!=null){ %>
  <div class="error"><%=err%></div>
  <% } %>
  <form action="${pageContext.request.contextPath}/customer/login" method="post">
    <label>Username</label>
    <input type="text" name="username" placeholder="Enter username" required>
    <label>Password</label>
    <input type="password" name="pass" placeholder="Enter password" required>
    <button type="submit" class="btn">Login</button>
  </form>
  <div class="links">
    <a href="${pageContext.request.contextPath}/customer-forgot.jsp">Forgot Password?</a>
    <a href="${pageContext.request.contextPath}/customer-signup.jsp">New User</a>
  </div>
</div>
</body>
</html>
