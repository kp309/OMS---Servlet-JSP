package org.demo.oms.servlets;

import org.demo.oms.dao.UserDAO;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String name = request.getParameter("username");
        String password = request.getParameter("password");

        try {
            if (UserDAO.login(name, password)) {
                HttpSession session = request.getSession();
                session.setAttribute("user", name);

                request.getRequestDispatcher("Dashboard.jsp")
                        .forward(request, response);
            } else {
                request.getRequestDispatcher("LoginError.jsp")
                        .include(request, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
