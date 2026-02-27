<%--
  Created by IntelliJ IDEA.
  User: pct202
  Date: 24-02-2026
  Time: 10:38
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Order Summary</title>
</head>
<body>

  <h1>Order Created</h1>

  <%
    Long customerId = (Long) request.getAttribute("customerId");
    Double total = (Double) request.getAttribute("total");
  %>
  CustomerId : <%= customerId %>
  Total Amount : <b><%= total %></b>
  <br><br>

  <a href="CustomerDashboard.jsp">Back</a>

</body>
</html>
