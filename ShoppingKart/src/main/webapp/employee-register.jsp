<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8"><title>Employee Registration</title>
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;500;600&display=swap" rel="stylesheet">
<style>
*{box-sizing:border-box;margin:0;padding:0}
body{font-family:'Poppins',sans-serif;background:linear-gradient(to right,#ffecd2,#fcb69f);display:flex;justify-content:center;align-items:center;min-height:100vh}
.card{background:#fff;padding:40px 35px;border-radius:12px;box-shadow:0 8px 25px rgba(0,0,0,.12);width:420px}
h2{text-align:center;color:#333;margin-bottom:25px;font-weight:600}
label{display:block;font-weight:500;margin:12px 0 4px;color:#555;font-size:13px;text-transform:uppercase;letter-spacing:.5px}
input{width:100%;padding:10px 12px;border:1px solid #ddd;border-radius:8px;font-size:14px;transition:.2s}
input:focus{outline:none;border-color:#ff7e5f;box-shadow:0 0 0 2px rgba(255,126,95,.15)}
.btn{width:100%;padding:12px;background:#ff7e5f;color:#fff;border:none;border-radius:8px;font-size:16px;cursor:pointer;margin-top:20px;font-weight:500;transition:.2s}
.btn:hover{background:#e64c3c}
.link{text-align:center;margin-top:15px;font-size:14px}
.link a{color:#555;text-decoration:none}
.link a:hover{color:#000}
.error{background:#ffe0e0;color:#c00;padding:10px;border-radius:6px;margin-bottom:15px;font-size:14px;text-align:center}
</style>
</head>
<body>
<div class="card">
  <h2>Employee Registration</h2>
  <% String err = (String)request.getAttribute("errorMessage"); if(err!=null){ %>
  <div class="error"><%=err%></div>
  <% } %>
  <form action="${pageContext.request.contextPath}/employee/register" method="post">
    <label>Full Name</label>
    <input type="text" name="name" placeholder="Enter full name" required>
    <label>Mobile Number</label>
    <input type="tel" name="mob" placeholder="10-digit mobile number" required>
    <label>Designation</label>
    <input type="text" name="designation" placeholder="e.g. Manager, Cashier" required>
    <label>Salary</label>
    <input type="number" step="0.01" name="sal" placeholder="Monthly salary" required>
    <label>Email</label>
    <input type="email" name="email" placeholder="Work email address" required>
    <label>Password</label>
    <input type="password" name="pass" placeholder="Create a strong password" required>
    <button type="submit" class="btn">Register</button>
  </form>
  <div class="link">
    <a href="${pageContext.request.contextPath}/employee-login.jsp">Already have an account? Sign In</a>
  </div>
</div>
</body>
</html>
