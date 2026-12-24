package com.yuvamart.controller;

import com.yuvamart.dao.CartDAO;
import com.yuvamart.service.CartService;
import com.yuvamart.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private CartService cartService;

    @Override
    public void init() {
        DataSource ds = (DataSource) getServletContext()
                .getAttribute("dataSource");
        cartService = new CartService(new CartDAO(ds));
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        User user = getUser(req);

        if (user == null || !"BUYER".equals(user.getRole())) {
            resp.sendError(403);
            return;
        }

        try {
            req.setAttribute("cartItems",
                    cartService.getCartItems(user.getUserId()));

            req.getRequestDispatcher("/cart.jsp").forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        User user = getUser(req);

        if (user == null || !"BUYER".equals(user.getRole())) {
            resp.sendError(403);
            return;
        }

        try {
            int productId = Integer.parseInt(req.getParameter("productId"));
            String action = req.getParameter("action");

            if ("add".equals(action)) {
                int quantity = Integer.parseInt(req.getParameter("quantity"));
                cartService.addToCart(user.getUserId(), productId, quantity);

            } else if ("remove".equals(action)) {
                cartService.removeFromCart(user.getUserId(), productId);

            } else {
                resp.sendError(400);
                return;
            }

            resp.sendRedirect(req.getContextPath() + "/cart");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    private User getUser(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        return session == null ? null :
                (User) session.getAttribute("user");
    }
}