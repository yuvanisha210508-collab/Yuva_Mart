<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<title>Admin Dashboard | YuvaMart</title>
<link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<header><h2>YuvaMart Admin</h2><a href="index.jsp">Home</a></header>

<main class="container">
    <h1>Admin Dashboard</h1>
    <h2>Registered Users</h2>

    <c:forEach var="u" items="${users}">
        <div class="product-card">
            <p><c:out value="${u}"/></p>
        </div>
    </c:forEach>
</main>
</body>
</html>