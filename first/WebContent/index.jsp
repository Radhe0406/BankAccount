<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Login</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

<%
    String error = request.getParameter("error");
    String msg = request.getParameter("msg");
    String acc = request.getParameter("acc");
%>

<div class="container">
    <h2>Login</h2>

    <form action="StudentServlet" method="post" autocomplete="off">

    <input type="hidden" name="action" value="login">

    <!-- dummy fields to stop autofill -->
    <input type="text" style="display:none">
    <input type="password" style="display:none">

    <input type="text" name="accountNumber" placeholder="Account Number" autocomplete="off" required>
    <input type="password" name="password" placeholder="Password" autocomplete="new-password" required>

    <button type="submit">Login</button>
</form>

    <a href="addStudent.jsp">Create New Account</a>

    <!-- ERROR MESSAGE -->
    <% if ("invalid".equals(error)) { %>
        <div class="error">Invalid credentials</div>
    <% } %>

    <!-- ACCOUNT CREATED MESSAGE -->
    <% if ("created".equals(msg)) { %>
        <div class="success">
            Account Created!<br>
            Your Account Number: <b><%= acc %></b>
        </div>
    <% } %>

</div>

<!-- LOCK POPUP -->
<% if ("locked".equals(error)) { %>
<script>
alert("Too many wrong attempts. Account locked for 5 minutes.");
</script>
<% } %>

</body>
</html>