<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<title>Products | YuvaMart</title>
<link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header>
    <h2>YuvaMart</h2>
    <nav>
        <a href="index.jsp">Home</a>
        <a href="cart.jsp">Cart</a>
        <a href="login.jsp">Login</a>
    </nav>
</header>

<main class="container">
    <h1>Explore Products</h1>

    <div class="product-grid">
        <c:forEach var="p" items="${products}">
            <div class="product-card">
                <img src="${p.imageUrl}" alt="Product">
                <h3><c:out value="${p.productName}"/></h3>
                <p><c:out value="${p.description}"/></p>
                <h3>₹${p.price}</h3>
                <form action="cart" method="post">
                    <input type="hidden" name="action" value="add">
                    <input type="hidden" name="productId" value="${p.productId}">
                    <input type="hidden" name="quantity" value="1">
                    <button type="submit">Add to Cart</button>
                </form>
            </div>
        </c:forEach>
    </div>
</main>
</body>
</html>