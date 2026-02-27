package org.demo.oms.servlets;

import org.demo.oms.dao.ProductDAO;
import org.demo.oms.model.Product;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class ProductServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String name = request.getParameter("name");
            String price = request.getParameter("price");
            String stockQuantity = request.getParameter("stock");

            Product product = new Product();
            product.setName(name);
            product.setPrice(Double.parseDouble(price));
            product.setStockQuantity(Long.parseLong(stockQuantity));

            if(product.getPrice()>0 && product.getStockQuantity()>0){
                ProductDAO.saveProductData(product);
                request.setAttribute("Product Added", product.getName());
                RequestDispatcher requestDispatcher = request.getRequestDispatcher("Dashboard.jsp");
                requestDispatcher.forward(request, response);
            } else {
                throw new RuntimeException("Error Product Data : Invalid Price or Stock Quantity");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
