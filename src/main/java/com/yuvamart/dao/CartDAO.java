package com.yuvamart.dao;

import com.yuvamart.model.CartItem;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CartDAO {

    private final DataSource dataSource;

    public CartDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void addItem(int buyerId, int productId, int quantity)
            throws SQLException {

        String sql = """
            INSERT INTO cart_items (buyer_id, product_id, quantity)
            SELECT ?, product_id, ?
            FROM products
            WHERE product_id = ? AND status = 'ACTIVE'
              AND stock >= ?
            ON DUPLICATE KEY UPDATE quantity = quantity + ?
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ps.setInt(2, quantity);
            ps.setInt(3, productId);
            ps.setInt(4, quantity);
            ps.setInt(5, quantity);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("Product unavailable or insufficient stock.");
            }
        }
    }

    public void removeItem(int buyerId, int productId)
            throws SQLException {

        String sql = """
            DELETE FROM cart_items
            WHERE buyer_id = ? AND product_id = ?
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ps.setInt(2, productId);
            ps.executeUpdate();
        }
    }

    public List<CartItem> getCartItems(int buyerId)
            throws SQLException {

        List<CartItem> items = new ArrayList<>();

        String sql = """
            SELECT c.cart_id, c.buyer_id, c.product_id,
                   c.quantity, p.product_name, p.price
            FROM cart_items c
            JOIN products p ON c.product_id = p.product_id
            WHERE c.buyer_id = ?
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CartItem item = new CartItem();
                    item.setCartId(rs.getInt("cart_id"));
                    item.setBuyerId(rs.getInt("buyer_id"));
                    item.setProductId(rs.getInt("product_id"));
                    item.setQuantity(rs.getInt("quantity"));
                    item.setProductName(rs.getString("product_name"));
                    item.setPrice(rs.getBigDecimal("price"));
                    items.add(item);
                }
            }
        }

        return items;
    }
}