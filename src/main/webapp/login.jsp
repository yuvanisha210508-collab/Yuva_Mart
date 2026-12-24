<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<title>Login | YuvaMart</title>
<link rel="stylesheet" href="assets/css/style.css">
</head>
<body>
<div class="form-card">
    <h1>Welcome Back</h1>
    <p>Login to your YuvaMart account</p>

    <form action="auth" method="post">
        <input type="hidden" name="action" value="login">
        <input type="email" name="email" placeholder="Email" required>
        <input type="password" name="password" placeholder="Password" required>
        <button type="submit">Login</button>
    </form>

    <p>New here? <a href="register.jsp">Create Account</a></p>
</div>
</body>
</html>