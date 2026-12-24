package com.yuvamart.controller;

import com.yuvamart.dao.AdminDAO;
import com.yuvamart.service.AdminService;
import com.yuvamart.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {

    private AdminService adminService;

    @Override
    public void init() {
        DataSource ds = (DataSource) getServletContext()
                .getAttribute("dataSource");
        adminService = new AdminService(new AdminDAO(ds));
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = session == null ? null :
                (User) session.getAttribute("user");

        if (user == null || !"ADMIN".equals(user.getRole())) {
            resp.sendError(403);
            return;
        }

        try {
            req.setAttribute("users", adminService.getAllUsers());
            req.getRequestDispatcher("/admin.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}