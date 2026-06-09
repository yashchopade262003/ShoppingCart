<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Registration Successful</title>
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Segoe UI',sans-serif;background:#f0f4f8;display:flex;justify-content:center;align-items:center;height:100vh}
.card{background:#fff;padding:40px;border-radius:12px;box-shadow:0 4px 20px rgba(0,0,0,.1);text-align:center;width:360px}
h2{color:#28a745;margin-bottom:15px}
.msg{color:#555;margin-bottom:25px;font-size:15px}
.btn{display:inline-block;padding:12px 28px;background:#007bff;color:#fff;border-radius:8px;text-decoration:none;font-size:15px}
.btn:hover{background:#0056b3}
</style>
</head>
<body>
<div class="card">
  <h2>✅ Registration Successful!</h2>
  <p class="msg">${requestScope.message}</p>
  <a href="${pageContext.request.contextPath}/customer-signin.jsp" class="btn">Go to Sign In</a>
</div>
</body>
</html>
