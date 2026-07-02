package daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dao.PharmacyReviewDAO;
import model.PharmacyReview;

public class PharmacyReviewDAOImpl implements PharmacyReviewDAO {
    private Connection conn;

    public PharmacyReviewDAOImpl(Connection conn) { this.conn = conn; }

    public void addPharmacyReview(PharmacyReview r) {
        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO pharmacy_reviews (user_id, pharmacy_id, rating, review_text) VALUES (?, ?, ?, ?)")) {
            ps.setInt(1, r.getUserId());
            ps.setInt(2, r.getPharmacyId());
            ps.setInt(3, r.getRating());
            ps.setString(4, r.getReviewText());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public PharmacyReview getPharmacyReviewById(int reviewId) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM pharmacy_reviews WHERE review_id = ?")) {
            ps.setInt(1, reviewId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<PharmacyReview> getReviewsByPharmacyId(int pharmacyId) {
        List<PharmacyReview> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM pharmacy_reviews WHERE pharmacy_id = ?")) {
            ps.setInt(1, pharmacyId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<PharmacyReview> getReviewsByUserId(int userId) {
        List<PharmacyReview> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM pharmacy_reviews WHERE user_id = ?")) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updatePharmacyReview(PharmacyReview r) {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE pharmacy_reviews SET rating=?, review_text=? WHERE review_id=?")) {
            ps.setInt(1, r.getRating());
            ps.setString(2, r.getReviewText());
            ps.setInt(3, r.getReviewId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deletePharmacyReview(int reviewId) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM pharmacy_reviews WHERE review_id = ?")) {
            ps.setInt(1, reviewId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private PharmacyReview mapRow(ResultSet rs) throws SQLException {
        PharmacyReview r = new PharmacyReview();
        r.setReviewId(rs.getInt("review_id"));
        r.setUserId(rs.getInt("user_id"));
        r.setPharmacyId(rs.getInt("pharmacy_id"));
        r.setRating(rs.getInt("rating"));
        r.setReviewText(rs.getString("review_text"));
        r.setCreatedAt(rs.getTimestamp("created_at"));
        return r;
    }
}
