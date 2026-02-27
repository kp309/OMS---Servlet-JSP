
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Dashboard</title>
</head>
<body>
    <h2>Admin Dashboard</h2>

    <%
        String user = (String) session.getAttribute("user");
        if(user == null){
            response.sendRedirect("Login.jsp");
        }
    %>

    <h2>Welcome <%= user %></h2>

    <button><a href="AddCustomer.jsp">Add Customer</a></button>
    <button><a href="AddProduct.jsp">Add Product</a></button>
    <button><a href="OrderSummary.jsp">View Order Summary</a></button>
    <button><a href="Login.jsp">Logout</a></button>

    <br>

</body>
</html>
