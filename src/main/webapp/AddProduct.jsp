<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
    <h2>Add Product</h2>

    <%
        String error = (String) request.getAttribute("error");
        if(error != null){
    %>
    <p style="color:red"><%= error %></p>
    <%
        }
    %>

    <form action="${pageContext.request.contextPath}/addProduct" method="post">
        Name: <input name="name"><br>
        Price: <input name="price"><br>
        Stock Quantity: <input name="stock"><br>
        <button type="submit">Add Product</button>
    </form>

    <a href="Dashboard.jsp">Back</a>

</body>
</html>
