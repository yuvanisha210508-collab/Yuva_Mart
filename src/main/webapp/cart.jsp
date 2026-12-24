<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<title>My Cart | YuvaMart</title>
<link rel="stylesheet" href="assets/css/style.css">
</head>

<body>

<header>
    <h2>YuvaMart</h2>
    <nav>
        <a href="index.jsp">Home</a>
        <a href="products">Products</a>
        <a href="orders">Orders</a>
    </nav>
</header>

<main class="container">

    <h1>My Shopping Cart</h1>

    <c:set var="total" value="0"/>

    <c:forEach var="item" items="${cartItems}">
        <div class="product-card">
            <h3><c:out value="${item.productName}"/></h3>

            <p>Price: ₹${item.price}</p>
            <p>Quantity: ${item.quantity}</p>

            <form action="cart" method="post">
                <input type="hidden" name="action" value="remove">
                <input type="hidden" name="productId" value="${item.productId}">
                <button type="submit">Remove</button>
            </form>
        </div>

        <c:set var="total"
               value="${total + (item.price * item.quantity)}"/>
    </c:forEach>

    <h2>Total: ₹${total}</h2>

    <a class="btn" href="products">Continue Shopping</a>

</main>
</body>
</html>