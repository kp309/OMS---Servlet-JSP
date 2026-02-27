package org.demo.oms.filter;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

public class AdminRoleFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {

        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        HttpSession session = request.getSession();

        if(session == null || !"CUSTOMER".equals(session.getAttribute("loginType"))){

            request.setAttribute("error", "Please login as customer first");

            request.getRequestDispatcher("/CustomerLogin.jsp")
                    .forward(request,response);
            return;
        }

        String role = (String) session.getAttribute("role");
        if(role == null || !role.equalsIgnoreCase("ADMIN")){

            request.getRequestDispatcher("/AdminError.jsp")
                    .include(request,response);
            return;
        }

        filterChain.doFilter(servletRequest,servletResponse);
    }
}
