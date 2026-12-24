package com.yuvamart.controller;

import com.yuvamart.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import java.io.IOException;

@WebServlet("/orders")
public class OrderServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = session == null ? null :
                (User) session.getAttribute("user");

        if (user == null) {
            resp.sendError(401);
            return;
        }

        req.setAttribute("message", "Your orders will appear here.");
        req.getRequestDispatcher("/orders.jsp").forward(req, resp);
    }
}