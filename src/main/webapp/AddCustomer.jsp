<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
    <h2>Add Customer</h2>

    <%
        String error = (String) request.getAttribute("error");
        if(error != null){
    %>
    <p style="color:red"><%= error %></p>
    <%
        }
    %>

    <form action="${pageContext.request.contextPath}/addCustomer" method="post">
        Name: <input name="name" required><br>
        Email: <input name="email" type="email" required><br>
        Phone: <input name="phone" required><br>
        Password: <input name="password" type="password" required><br>
        Role: <select name="role">
        <option value="Admin">Admin</option>
        <option value="Normal">Normal</option>
    </select><br>
        <button type="submit">Add Customer</button>
    </form>

    <a href="Dashboard.jsp">Back</a>
</body>
</html>
