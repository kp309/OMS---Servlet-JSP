<%--
  Created by IntelliJ IDEA.
  User: pct202
  Date: 23-02-2026
  Time: 16:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*,org.demo.oms.model.*" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

<h2>Create Order</h2>

<form action="${pageContext.request.contextPath}/createOrder" method="post">

  Customer :
  <select name="customerId">
    <%
      List<Customer> customers = (List<Customer>)request.getAttribute("customers");
      if (customers != null) {
      for(Customer c : Collections.unmodifiableList(customers)){
    %>
    <option value="<%=c.getId()%>"><%=c.getName()%></option>
    <% }
    } else {
        %>
      <option>No customers found</option>
      <% } %>
  </select>

  <br><br>

  <table border="1">
    <tr>
      <th>Product</th>
      <th>Price</th>
      <th>Qty</th>
      <th>Add</th>
    </tr>

    <%
      List<Product> products = (List<Product>)request.getAttribute("products");
      if(products != null){
      for(Product p : products){
    %>
    <tr>
      <td><%=p.getName()%></td>
      <td>₹<%=p.getPrice()%></td>

      <td>
        <input type="number"
               name="qty"
               id="q<%=p.getId()%>"
               value="0" min="0">
      </td>

      <td>
        <button type="button"
                onclick="inc(<%=p.getId()%>)">+</button>
      </td>

      <input type="hidden"
             name="productId"
             value="<%=p.getId()%>">
    </tr>
    <% }
    } else {
    %>
    <option>No Products found</option>
    <% } %>
  </table>

  <br>
  <button type="submit">Create Order</button>
</form>

<script>
  function inc(id){
    let q = document.getElementById("q"+id);
    q.value = parseInt(q.value || 0) + 1;
  }
</script>

  <a href="CustomerDashboard.jsp">Back</a>

</body>
</html>
