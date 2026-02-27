<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>JSP - Hello World</title>
</head>
<body>
<h1> Order Management System </h1>
<br/>
<h3>Admin Login</h3>
<p>Click below button to login.</p>
<button><a href="${pageContext.request.contextPath}/Login.jsp">User Login</a></button>
<button><a href="${pageContext.request.contextPath}/CustomerLogin.jsp">Customer Login</a></button>
<br/>
</body>
</html>