package org.demo.oms.servlets;

import org.demo.oms.dao.CustomerDAO;
import org.demo.oms.model.Customer;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class CustomerLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {
            Customer customer = CustomerDAO.login(email, password);

            if(customer != null){

                HttpSession session = request.getSession();

                session.setAttribute("loginType", "CUSTOMER");
                session.setAttribute("customerId", customer.getId());
                session.setAttribute("role", customer.getRole());

                response.sendRedirect("CustomerDashboard.jsp");

            }else{
                request.setAttribute("error","Invalid login");
                request.getRequestDispatcher("CustomerLogin.jsp")
                        .forward(request,response);
            }

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
