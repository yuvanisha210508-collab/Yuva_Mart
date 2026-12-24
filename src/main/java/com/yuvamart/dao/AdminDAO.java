package com.yuvamart.dao;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    private final DataSource dataSource;

    public AdminDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<String> getAllUsers() throws SQLException {
        List<String> users = new ArrayList<>();

        String sql = """
            SELECT user_id, name, email, role, created_at
            FROM users
            ORDER BY created_at DESC
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                users.add(
                    rs.getInt("user_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("email") + " | " +
                    rs.getString("role") + " | " +
                    rs.getTimestamp("created_at")
                );
            }
        }

        return users;
    }

    public boolean moderateProduct(int productId, String status)
            throws SQLException {

        if (!status.equals("ACTIVE") && !status.equals("REMOVED")) {
            return false;
        }

        String sql = """
            UPDATE products
            SET status = ?
            WHERE product_id = ?
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, productId);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateOrderStatus(int orderId, String status)
            throws SQLException {

        if (!status.equals("PLACED") &&
            !status.equals("PROCESSING") &&
            !status.equals("SHIPPED") &&
            !status.equals("DELIVERED") &&
            !status.equals("CANCELLED")) {
            return false;
        }

        String sql = """
            UPDATE orders
            SET order_status = ?
            WHERE order_id = ?
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, orderId);

            return ps.executeUpdate() > 0;
        }
    }
}