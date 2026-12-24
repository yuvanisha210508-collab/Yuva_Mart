package com.yuvamart.controller;

import com.yuvamart.dao.OrderDAO;
import com.yuvamart.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private OrderDAO orderDAO;

    @Override
    public void init() {
        DataSource ds = (DataSource) getServletContext()
                .getAttribute("dataSource");
        orderDAO = new OrderDAO(ds);
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        User user = session == null ? null :
                (User) session.getAttribute("user");

        if (user == null || !"BUYER".equals(user.getRole())) {
            resp.sendError(403);
            return;
        }

        String address = req.getParameter("shippingAddress");

        if (address == null || address.trim().isEmpty()) {
            resp.sendError(400, "Shipping address is required");
            return;
        }

        // Full transactional checkout will be connected before testing.
        resp.sendError(501, "Checkout is being completed.");
    }
}