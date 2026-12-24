<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Register | YuvaMart</title>
<link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<div class="form-card">
    <h1>Create Account</h1>
    <p>Join the YuvaMart community</p>

    <form action="auth" method="post">
        <input type="hidden" name="action" value="register">
        <input type="text" name="name" placeholder="Full Name" required>
        <input type="email" name="email" placeholder="Email" required>
        <input type="password" name="password" placeholder="Password (minimum 8 characters)" minlength="8" required>

        <select name="role" required>
            <option value="BUYER">Buyer</option>
            <option value="SELLER">Seller</option>
        </select>

        <button type="submit">Register</button>
    </form>

    <p>Already registered? <a href="login.jsp">Login</a></p>
</div>
</body>
</html>