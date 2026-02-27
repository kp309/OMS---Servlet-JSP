package org.demo.oms.servlets;

import org.demo.oms.dao.CustomerDAO;
import org.demo.oms.model.Customer;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class CustomerServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try{
            String name = request.getParameter("name");
            String email=request.getParameter("email");
            String phoneNo=request.getParameter("phone");
            String password=request.getParameter("password");
            String role=request.getParameter("role");

            if(CustomerDAO.emailExists(email)){
                request.setAttribute("error","Duplicate email, Customer with same email already exists");
                request.getRequestDispatcher("AddCustomer.jsp").forward(request,response);
                return;
            }

            HttpSession session = request.getSession();
            session.setAttribute("role",role);

            Customer customer=new Customer();
            customer.setName(name);
            customer.setEmail(email);
            customer.setPhoneNo(phoneNo);
            customer.setPassword(password);
            customer.setRole(role);
            CustomerDAO.save(customer);
            response.sendRedirect("Dashboard.jsp");
        }catch(Exception e) {
            e.printStackTrace();
        }
    }
}
