package com.yuvamart.controller;

import com.yuvamart.dao.UserDAO;
import com.yuvamart.model.User;
import com.yuvamart.service.AuthService;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/auth")
public class AuthServlet extends HttpServlet {

    private AuthService authService;

    @Override
    public void init() {
        DataSource ds = (DataSource) getServletContext()
                .getAttribute("dataSource");
        authService = new AuthService(new UserDAO(ds));
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        try {
            if ("login".equals(action)) {
                User user = authService.login(email, password);

                if (user != null) {
                    HttpSession session = req.getSession();
                    session.setAttribute("user", user);
                    resp.sendRedirect(req.getContextPath() + "/");
                } else {
                    resp.sendRedirect("login.jsp?error=invalid");
                }

            } else if ("register".equals(action)) {
                String name = req.getParameter("name");
                String role = req.getParameter("role");

                authService.register(name, email, password, role);
                resp.sendRedirect("login.jsp?registered=true");

            } else {
                resp.sendError(400);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}