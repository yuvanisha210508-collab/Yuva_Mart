<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Seller Dashboard | YuvaMart</title>
<link rel="stylesheet" href="assets/css/style.css">
</head>
<body>

<header>
    <h2>YuvaMart Seller</h2>
    <nav>
        <a href="index.jsp">Home</a>
        <a href="products">Products</a>
        <a href="logout">Logout</a>
    </nav>
</header>

<main class="container">
    <h1>Seller Dashboard</h1>
    <p>Welcome to your seller workspace.</p>

    <div class="form-card">
        <h2>Add New Product</h2>

        <form action="products" method="post">
            <input name="productName" placeholder="Product Name" required>
            <textarea name="description" placeholder="Description"></textarea>
            <input name="category" placeholder="Category">
            <input name="price" type="number" step="0.01" min="0.01" placeholder="Price" required>
            <input name="stock" type="number" min="0" placeholder="Stock" required>
            <input name="imageUrl" placeholder="Image URL">
            <button type="submit">Add Product</button>
        </form>
    </div>
</main>

</body>
</html>