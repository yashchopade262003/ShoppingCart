<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>ShoppingKart — Shop</title>
<style>
  * { box-sizing: border-box; margin: 0; padding: 0; }

  body {
    font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
    background: #f4f6f9;
    min-height: 100vh;
  }

  /* ── Navbar ── */
  .navbar {
    background: linear-gradient(135deg, #6a11cb 0%, #2575fc 100%);
    padding: 15px 30px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    box-shadow: 0 2px 10px rgba(0,0,0,.2);
  }
  .navbar h1 { color: #fff; font-size: 1.5rem; letter-spacing: 1px; }
  .navbar .nav-right { display: flex; align-items: center; gap: 20px; }
  .navbar .welcome { color: rgba(255,255,255,.85); font-size: 14px; }
  .navbar .welcome strong { color: #fff; }
  .navbar a {
    color: rgba(255,255,255,.85);
    text-decoration: none;
    font-size: 14px;
    padding: 7px 18px;
    border: 1px solid rgba(255,255,255,.5);
    border-radius: 20px;
    transition: .2s;
  }
  .navbar a:hover { background: rgba(255,255,255,.2); color: #fff; }

  /* ── Container ── */
  .container { max-width: 1100px; margin: 40px auto; padding: 0 24px; }

  .section-title {
    font-size: 1.4rem;
    color: #2c3e50;
    margin-bottom: 24px;
    font-weight: 600;
  }

  /* ── Product Grid ── */
  .product-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(220px, 1fr));
    gap: 22px;
  }

  .product-card {
    background: #fff;
    border-radius: 12px;
    box-shadow: 0 2px 12px rgba(0,0,0,.08);
    overflow: hidden;
    transition: transform .2s, box-shadow .2s;
    display: flex;
    flex-direction: column;
  }
  .product-card:hover {
    transform: translateY(-4px);
    box-shadow: 0 8px 24px rgba(0,0,0,.14);
  }

  .product-banner {
    height: 110px;
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 3rem;
    background: linear-gradient(135deg, #e0c3fc 0%, #8ec5fc 100%);
  }

  .product-body { padding: 16px; flex: 1; display: flex; flex-direction: column; }
  .product-id { font-size: 11px; color: #aaa; margin-bottom: 4px; }
  .product-name { font-size: 1rem; font-weight: 600; color: #2c3e50; margin-bottom: 6px; }
  .product-category {
    display: inline-block;
    background: #e8f4fd;
    color: #2575fc;
    font-size: 12px;
    padding: 3px 10px;
    border-radius: 12px;
    font-weight: 500;
    margin-bottom: 14px;
  }

  .btn-add-cart {
    margin-top: auto;
    padding: 9px;
    background: linear-gradient(135deg, #6a11cb, #2575fc);
    color: #fff;
    border: none;
    border-radius: 7px;
    font-size: 13px;
    cursor: pointer;
    font-weight: 600;
    letter-spacing: .4px;
    transition: opacity .2s;
  }
  .btn-add-cart:hover { opacity: .88; }

  /* ── Empty state ── */
  .empty-state {
    text-align: center;
    color: #aaa;
    padding: 70px 0;
    font-size: 1.1rem;
  }
  .empty-state span { font-size: 3rem; display: block; margin-bottom: 14px; }

  /* ── Toast ── */
  #toast {
    position: fixed;
    bottom: 30px;
    right: 30px;
    background: #2c3e50;
    color: #fff;
    padding: 12px 22px;
    border-radius: 8px;
    font-size: 14px;
    box-shadow: 0 4px 16px rgba(0,0,0,.25);
    opacity: 0;
    pointer-events: none;
    transition: opacity .3s;
    z-index: 999;
  }
  #toast.show { opacity: 1; }
</style>
</head>
<body>

<div class="navbar">
  <h1>🛒 ShoppingKart</h1>
  <div class="nav-right">
    <span class="welcome">Welcome, <strong>${customer.name}</strong></span>
    <a href="${pageContext.request.contextPath}/customer/logout">Logout</a>
  </div>
</div>

<div class="container">
  <p class="section-title">🛍️ Browse Products</p>

  <c:choose>
    <c:when test="${empty products}">
      <div class="empty-state">
        <span>📦</span>
        No products available right now. Check back soon!
      </div>
    </c:when>
    <c:otherwise>
      <div class="product-grid">
        <c:forEach var="p" items="${products}">
          <div class="product-card">
            <div class="product-banner">🛍️</div>
            <div class="product-body">
              <div class="product-id">ID #${p.id}</div>
              <div class="product-name">${p.productName}</div>
              <span class="product-category">${p.category}</span>
              <button class="btn-add-cart" onclick="showToast('${p.productName} added to cart!')">
                + Add to Cart
              </button>
            </div>
          </div>
        </c:forEach>
      </div>
    </c:otherwise>
  </c:choose>
</div>

<div id="toast"></div>

<script>
  function showToast(msg) {
    const t = document.getElementById('toast');
    t.textContent = msg;
    t.classList.add('show');
    setTimeout(() => t.classList.remove('show'), 2500);
  }
</script>

</body>
</html>
