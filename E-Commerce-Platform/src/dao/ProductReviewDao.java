package dao;

import e_commerce_platform.DBConnection;
import e_commerce_platform.ProductReview;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductReviewDao {

    public boolean addReview(int productId, int userId, int stars, String comment) {

        String sql = "INSERT INTO product_reviews " + "(product_id, user_id, stars, comment) " + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, productId);
            pst.setInt(2, userId);
            pst.setInt(3, stars);
            pst.setString(4, comment);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<ProductReview> getReviewsByUser(int userId) {
        List<ProductReview> reviews = new ArrayList<>();

        String sql = "SELECT pr.product_id, p.name, u.username, " + "pr.stars, pr.comment " + "FROM product_reviews pr "
                   + "JOIN products p ON pr.product_id = p.id " + "JOIN users u ON pr.user_id = u.id " + "WHERE pr.user_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                ProductReview review = new ProductReview(
                rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4), rs.getString(5));
                reviews.add(review);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return reviews;
    } 
     public double getAverageRating(int productId) {
        String sql = "SELECT AVG(stars) FROM product_reviews WHERE product_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, productId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public int getReviewCount(int productId) {
        String sql = "SELECT COUNT(*) FROM product_reviews WHERE product_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, productId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

}
