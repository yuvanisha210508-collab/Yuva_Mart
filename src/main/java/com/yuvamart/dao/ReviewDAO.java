package com.yuvamart.dao;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReviewDAO {

    private final DataSource dataSource;

    public ReviewDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public boolean addReview(int buyerId, int productId,
                             int rating, String comment) throws SQLException {

        String sql = """
            INSERT INTO reviews (buyer_id, product_id, rating, comment)
            VALUES (?, ?, ?, ?)
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, buyerId);
            ps.setInt(2, productId);
            ps.setInt(3, rating);
            ps.setString(4, comment);

            return ps.executeUpdate() > 0;
        }
    }

    public List<String> getReviews(int productId) throws SQLException {

        List<String> reviews = new ArrayList<>();

        String sql = """
            SELECT u.name, r.rating, r.comment
            FROM reviews r
            JOIN users u ON r.buyer_id = u.user_id
            WHERE r.product_id = ?
            ORDER BY r.created_at DESC
            """;

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    reviews.add(
                        rs.getString("name") + " | " +
                        rs.getInt("rating") + " stars | " +
                        rs.getString("comment")
                    );
                }
            }
        }

        return reviews;
    }
}