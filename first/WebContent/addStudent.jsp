<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Create Account</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

<div class="container">
    <h2>Create Account</h2>

    <form action="StudentServlet" method="post" autocomplete="off">

    <input type="hidden" name="action" value="create">

    <!-- dummy fields -->
    <input type="text" style="display:none">
    <input type="password" style="display:none">

    <input type="text" name="name" placeholder="Full Name" autocomplete="off" required>
    <input type="email" name="email" placeholder="Email" autocomplete="off" required>

    <input type="password" name="password" placeholder="Password" autocomplete="new-password" required>
    <input type="password" name="pin" placeholder="4-digit PIN" autocomplete="off" required>

    <button type="submit">Create Account</button>
</form>

    <a href="index.jsp">Back to Login</a>

    <%
        String error = request.getParameter("error");
    %>

    <% if ("weakpass".equals(error)) { %>
        <div class="error">
            Password must include uppercase, lowercase, number & special character
        </div>
    <% } %>
</div>

</body>
</html>