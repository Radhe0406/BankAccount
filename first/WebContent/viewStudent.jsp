<%@ page import="model.Student" %>
<%@ page import="dao.TransactionDAO" %>
<%@ page import="model.Transaction" %>
<%@ page import="java.util.List" %>

<%
    Student user = (Student) session.getAttribute("loggedInUser");
    if (user == null) {
        response.sendRedirect("index.jsp");
        return;
    }

    TransactionDAO tdao = new TransactionDAO();
    List<Transaction> transactions = tdao.getTransactions(user.getAccountNumber());
%>

<!DOCTYPE html>
<html>
<head>
<title>Dashboard</title>
<link rel="stylesheet" href="<%= request.getContextPath() %>/css/style.css">

<style>
/* TABLE STYLING */
table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 15px;
}

th, td {
    padding: 10px;
    text-align: center;
    border-bottom: 1px solid #e5e7eb;
    font-size: 14px;
}

th {
    background-color: #f3f4f6;
}

tr:hover {
    background-color: #f9fafb;
}
</style>

</head>
<body>

<div class="container" style="width:600px;">

    <h2>Dashboard</h2>

    <div class="info">
        <p><b>Account No:</b> <%= user.getAccountNumber() %></p>
        <p><b>Name:</b> <%= user.getName() %></p>
        <p><b>Balance:</b> ₹ <%= user.getBalance() %></p>
    </div>

    <a href="edit.jsp?type=deposit"><button>Deposit</button></a>
    <a href="edit.jsp?type=transfer"><button>Transfer</button></a>
    <a href="StudentServlet?action=logout"><button class="secondary">Logout</button></a>

    <%
        String msg = request.getParameter("msg");
        if ("success".equals(msg)) {
    %>
        <div class="success">Transaction Successful</div>
    <%
        }
    %>

    <h3 style="margin-top:20px;">Transaction History</h3>

    <table>
        <tr>
            <th>Type</th>
            <th>From</th>
            <th>To</th>
            <th>Amount</th>
            <th>Date</th>
        </tr>

        <%
            if (transactions != null && !transactions.isEmpty()) {
                for (Transaction t : transactions) {
        %>
        <tr>
            <td><%= t.getType() %></td>
            <td><%= t.getSenderAcc() %></td>
            <td><%= t.getReceiverAcc() %></td>
            <td>₹ <%= t.getAmount() %></td>
            <td><%= t.getCreatedAt() %></td>
        </tr>
        <%
                }
            } else {
        %>
        <tr>
            <td colspan="5">No transactions found</td>
        </tr>
        <%
            }
        %>
    </table>

</div>

</body>
</html>