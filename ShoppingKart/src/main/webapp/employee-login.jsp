<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Employee Login</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#eef2f3;display:flex;justify-content:center;align-items:center;height:100vh}
.card{background:#fff;padding:40px 35px;border-radius:12px;box-shadow:0 4px 20px rgba(0,0,0,.12);width:360px}
h2{text-align:center;color:#333;margin-bottom:25px}
label{display:block;font-weight:600;margin:12px 0 4px;color:#555;font-size:14px}
input{width:100%;padding:10px;border:1px solid #ccc;border-radius:6px;font-size:14px}
.btn{width:100%;padding:12px;background:#007bff;color:#fff;border:none;border-radius:6px;font-size:16px;cursor:pointer;margin-top:20px}
.btn:hover{background:#0056b3}
.btn-grey{background:#6c757d;margin-top:10px}.btn-grey:hover{background:#5a6268}
.error{background:#ffe0e0;color:#c00;padding:10px;border-radius:6px;margin-bottom:15px;font-size:14px;text-align:center}
</style>
</head>
<body>
<div class="card">
  <h2>Employee Login</h2>
  <% String err = (String)request.getAttribute("errorMessage"); if(err!=null){ %>
  <div class="error"><%=err%></div>
  <% } %>
  <form action="${pageContext.request.contextPath}/employee/login" method="post">
    <label>Name</label>
    <input type="text" name="name" placeholder="Enter your name" required>
    <label>Password</label>
    <input type="password" name="pass" placeholder="Enter password" required>
    <button type="submit" class="btn">Login</button>
  </form>
  <a href="${pageContext.request.contextPath}/employee-forgot.jsp" class="btn btn-grey" style="display:block;text-align:center;text-decoration:none;margin-top:10px;padding:10px;background:#6c757d;color:#fff;border-radius:6px">Forgot Password</a>
</div>
</body>
</html>
