<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>ShoppingKart</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            background: linear-gradient(135deg, #6a11cb 0%, #2575fc 100%);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            display: flex; flex-direction: column;
            align-items: center; justify-content: center;
            min-height: 100vh;
        }
        h1 { color: #fff; font-size: 2.8rem; margin-bottom: 10px; letter-spacing: 1px; }
        p  { color: rgba(255,255,255,0.8); margin-bottom: 40px; font-size: 1.1rem; }
        .btn-group { display: flex; gap: 20px; }
        .btn {
            display: inline-block; padding: 14px 36px;
            background: #fff; color: #2575fc;
            font-size: 1.1rem; font-weight: 600;
            border-radius: 30px; text-decoration: none;
            box-shadow: 0 4px 15px rgba(0,0,0,0.2);
            transition: all 0.3s ease;
        }
        .btn:hover {
            background: #2575fc; color: #fff;
            transform: translateY(-3px);
            box-shadow: 0 8px 20px rgba(0,0,0,0.3);
        }
        .btn.secondary { background: transparent; color: #fff; border: 2px solid #fff; }
        .btn.secondary:hover { background: #fff; color: #2575fc; }
    </style>
</head>
<body>
    <h1>🛒 ShoppingKart</h1>
    <p>Your one-stop shop management portal</p>
    <div class="btn-group">
        <a href="${pageContext.request.contextPath}/customer-portal.jsp" class="btn">Customer Portal</a>
        <a href="${pageContext.request.contextPath}/employee-portal.jsp" class="btn secondary">Employee Portal</a>
    </div>
</body>
</html>
