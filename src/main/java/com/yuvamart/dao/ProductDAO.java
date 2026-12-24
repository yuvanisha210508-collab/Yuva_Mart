
package com.yuvamart.dao;

import com.yuvamart.model.Product;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    private final DataSource dataSource;

    public ProductDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public boolean addProduct(Product product) throws SQLException {

        String sql = "INSERT INTO products (seller_id, product_name, description, category, price, stock, image_url) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, product.getSellerId());
            ps.setString(2, product.getProductName());
            ps.setString(3, product.getDescription());
            ps.setString(4, product.getCategory());
            ps.setBigDecimal(5, product.getPrice());
            ps.setInt(6, product.getStock());
            ps.setString(7, product.getImageUrl());

            return ps.executeUpdate() == 1;
        }
    }

    public List<Product> findAllActive() throws SQLException {

        List<Product> products = new ArrayList<>();

        String sql = "SELECT * FROM products WHERE status = 'ACTIVE' ORDER BY created_at DESC";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Product product = new Product();

                product.setProductId(rs.getInt("product_id"));
                product.setSellerId(rs.getInt("seller_id"));
                product.setProductName(rs.getString("product_name"));
                product.setDescription(rs.getString("description"));
                product.setCategory(rs.getString("category"));
                product.setPrice(rs.getBigDecimal("price"));
                product.setStock(rs.getInt("stock"));
                product.setImageUrl(rs.getString("image_url"));
                product.setStatus(rs.getString("status"));

                products.add(product);
            }
        }

        return products;
    }

    public boolean updateProduct(Product product, int sellerId)
            throws SQLException {

        String sql = "UPDATE products SET product_name=?, description=?, category=?, price=?, stock=?, image_url=? WHERE product_id=? AND seller_id=?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getProductName());
            ps.setString(2, product.getDescription());
            ps.setString(3, product.getCategory());
            ps.setBigDecimal(4, product.getPrice());
            ps.setInt(5, product.getStock());
            ps.setString(6, product.getImageUrl());
            ps.setInt(7, product.getProductId());
            ps.setInt(8, sellerId);

            return ps.executeUpdate() == 1;
        }
    }

    public boolean deleteProduct(int productId, int sellerId)
            throws SQLException {

        String sql = "DELETE FROM products WHERE product_id=? AND seller_id=?";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.setInt(2, sellerId);

            return ps.executeUpdate() == 1;
        }
    }
}
