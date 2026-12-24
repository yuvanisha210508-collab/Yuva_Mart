
package com.yuvamart.dao;

import javax.sql.DataSource;
import java.sql.*;

public class OrderDAO {

    private final DataSource dataSource;

    public OrderDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public int createOrder(int buyerId, String address)
            throws SQLException {

        String sql = """
            INSERT INTO orders
            (buyer_id, total_amount, payment_status,
             order_status, shipping_address)
            VALUES (?, 0.00, 'PENDING', 'PLACED', ?)
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, buyerId);
            ps.setString(2, address);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        return -1;
    }
}
