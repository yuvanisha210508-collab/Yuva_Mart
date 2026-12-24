package com.yuvamart.controller;

import com.yuvamart.dao.ReviewDAO;
import com.yuvamart.service.ReviewService;
import com.yuvamart.model.User;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/reviews")
public class ReviewServlet extends HttpServlet {

    private ReviewService reviewService;

    @Override
    public void init() {
        DataSource ds = (DataSource) getServletContext()
                .getAttribute("dataSource");
        reviewService = new ReviewService(new ReviewDAO(ds));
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

        try {
            int productId = Integer.parseInt(req.getParameter("productId"));
            int rating = Integer.parseInt(req.getParameter("rating"));
            String comment = req.getParameter("comment");

            boolean saved = reviewService.addReview(
                    user.getUserId(), productId, rating, comment);

            if (saved) {
                resp.sendRedirect(req.getContextPath() + "/products");
            } else {
                resp.sendError(400, "Invalid review");
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}