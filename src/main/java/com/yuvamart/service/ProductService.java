
package com.yuvamart.service;

import com.yuvamart.dao.ProductDAO;
import com.yuvamart.model.Product;

import java.sql.SQLException;
import java.util.List;

public class ProductService {

    private final ProductDAO productDAO;

    public ProductService(ProductDAO productDAO) {
        this.productDAO = productDAO;
    }

    public boolean addProduct(Product product) throws SQLException {

        if (product == null
                || product.getProductName() == null
                || product.getProductName().isBlank()
                || product.getPrice() == null
                || product.getPrice().signum() <= 0
                || product.getStock() < 0
                || product.getSellerId() <= 0) {
            return false;
        }

        return productDAO.addProduct(product);
    }

    public List<Product> getAllProducts() throws SQLException {
        return productDAO.findAllActive();
    }

    public boolean updateProduct(Product product, int sellerId)
            throws SQLException {

        if (product == null
                || product.getProductId() <= 0
                || product.getSellerId() != sellerId
                || product.getProductName() == null
                || product.getProductName().isBlank()
                || product.getPrice() == null
                || product.getPrice().signum() <= 0
                || product.getStock() < 0) {
            return false;
        }

        return productDAO.updateProduct(product, sellerId);
    }

    public boolean deleteProduct(int productId, int sellerId)
            throws SQLException {

        if (productId <= 0 || sellerId <= 0) {
            return false;
        }

        return productDAO.deleteProduct(productId, sellerId);
    }
}
