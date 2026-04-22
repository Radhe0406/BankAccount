<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Transaction</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">
</head>
<body>

<%
    String type = request.getParameter("type");
    String error = request.getParameter("error");
%>

<div class="container">

<% if ("deposit".equals(type)) { %>

    <h2>Deposit Money</h2>

    <form action="StudentServlet" method="post" autocomplete="off">

        <input type="hidden" name="action" value="deposit">

        <!-- dummy fields -->
        <input type="text" style="display:none">
        <input type="password" style="display:none">

        <input type="number" name="amount" placeholder="Enter amount" autocomplete="off" required>
        <input type="password" name="pin" placeholder="Enter PIN" autocomplete="off" required>

        <button type="submit">Deposit</button>
    </form>

<% } else if ("transfer".equals(type)) { %>

    <h2>Transfer Money</h2>

    <form action="StudentServlet" method="post" autocomplete="off">

        <input type="hidden" name="action" value="transfer">

        <!-- dummy fields -->
        <input type="text" style="display:none">
        <input type="password" style="display:none">

        <input type="text" name="receiverAccount" placeholder="Receiver Account Number" autocomplete="off" required>
        <input type="number" name="amount" placeholder="Enter amount" autocomplete="off" required>
        <input type="password" name="pin" placeholder="Enter PIN" autocomplete="off" required>

        <button type="submit">Transfer</button>
    </form>

<% } %>

<a href="viewStudent.jsp">Back</a>

<% if ("pin".equals(error)) { %>
    <div class="error">Invalid PIN</div>
<% } else if ("minbalance".equals(error)) { %>
    <div class="error">Minimum ₹2000 balance required</div>
<% } else if ("nouser".equals(error)) { %>
    <div class="error">Receiver not found</div>
<% } else if ("self".equals(error)) { %>
    <div class="error">Cannot transfer to your own account</div>
<% } else if ("invalid".equals(error)) { %>
    <div class="error">Invalid amount</div>
<% } %>

</div>

</body>
</html>