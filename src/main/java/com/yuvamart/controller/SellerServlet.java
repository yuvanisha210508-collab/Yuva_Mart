package com.yuvamart.controller;

import com.yuvamart.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import java.io.IOException;

@WebServlet("/seller/dashboard")
public class SellerServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = session == null ? null :
                (User) session.getAttribute("user");

        if (user == null || !"SELLER".equals(user.getRole())) {
            resp.sendError(403);
            return;
        }

        req.getRequestDispatcher("/seller.jsp").forward(req, resp);
    }
}