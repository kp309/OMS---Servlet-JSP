<%--
  Created by IntelliJ IDEA.
  User: pct202
  Date: 23-02-2026
  Time: 16:13
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
</head>
<body>

<h2>Admin User Login</h2>

<%
  String error = (String) request.getAttribute("error");
  if(error != null){
%>
<p style="color:red"><%= error %></p>
<%
  }
%>

<form action="login" method="post">
  Username: <input name="username" required><br>
  Password: <input type="password" name="password" required><br>
  <button type="submit">Login</button>
  <button><a href="index.jsp">Home</a> </button>
</form>

</body>
</html>
