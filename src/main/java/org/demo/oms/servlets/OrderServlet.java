package org.demo.oms.servlets;

import org.demo.oms.dao.CustomerDAO;
import org.demo.oms.dao.OrderDAO;
import org.demo.oms.dao.ProductDAO;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class OrderServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) {
        try {
            request.setAttribute("customers", CustomerDAO.getAll());
            request.setAttribute("products", ProductDAO.getAll());

            request.getRequestDispatcher("CreateOrder.jsp")
                    .forward(request,response);

        } catch(Exception e){
            e.printStackTrace();
        }
    }


    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            int customerId = Integer.parseInt(request.getParameter("customerId"));

            int orderId = OrderDAO.createOrder(customerId);

            String[] prodIds = request.getParameterValues("productId");

            String[] quantity = request.getParameterValues("qty");

            double total = 0;

            for(int i=0;i<prodIds.length;i++){

                int qty = Integer.parseInt(quantity[i]);
                if(qty <= 0) continue;

                int pid = Integer.parseInt(prodIds[i]);
                double price = ProductDAO.getPrice(pid);

                OrderDAO.addItem(orderId,pid,qty,price);
                total += price * qty;
            }

            request.setAttribute("total", total);
            request.setAttribute("customerId", Long.parseLong(request.getParameter("customerId")));
            request.getRequestDispatcher("OrderSummary.jsp")
                    .forward(request,response);

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
