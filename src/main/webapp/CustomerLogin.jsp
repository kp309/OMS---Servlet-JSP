<%--
  Created by IntelliJ IDEA.
  User: pct202
  Date: 24-02-2026
  Time: 17:28
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Customer Login</title>
</head>
<body>
    <h2>Customer Login</h2>

    <form method="post" action="${pageContext.request.contextPath}/customerLogin">
        Email: <input type="text" name="email"><br>
        Password: <input type="password" name="password"><br>
        <button type="submit">Login</button>
        <button><a href="index.jsp">Home</a> </button>
    </form>
</body>
</html>
