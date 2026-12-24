package com.yuvamart.controller;

import com.yuvamart.dao.ProductDAO;
import com.yuvamart.service.ProductService;
import com.yuvamart.model.Product;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.ServletException;
import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {

    private ProductService productService;

    @Override
    public void init() {
        DataSource ds = (DataSource) getServletContext()
                .getAttribute("dataSource");
        productService = new ProductService(new ProductDAO(ds));
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {
        try {
            req.setAttribute("products", productService.getAllProducts());
            req.getRequestDispatcher("/products.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        Object currentUser = session == null ? null : session.getAttribute("user");

        if (!(currentUser instanceof com.yuvamart.model.User)) {
            resp.sendError(401);
            return;
        }

        com.yuvamart.model.User user = (com.yuvamart.model.User) currentUser;

        if (!"SELLER".equals(user.getRole())) {
            resp.sendError(403);
            return;
        }

        try {
            Product product = new Product();
            product.setSellerId(user.getUserId());
            product.setProductName(req.getParameter("productName"));
            product.setDescription(req.getParameter("description"));
            product.setCategory(req.getParameter("category"));
            product.setPrice(new java.math.BigDecimal(req.getParameter("price")));
            product.setStock(Integer.parseInt(req.getParameter("stock")));
            product.setImageUrl(req.getParameter("imageUrl"));

            productService.addProduct(product);
            resp.sendRedirect(req.getContextPath() + "/products");

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}