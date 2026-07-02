package daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dao.NurseReviewDAO;
import model.NurseReview;

public class NurseReviewDAOImpl implements NurseReviewDAO {
    private Connection conn;

    public NurseReviewDAOImpl(Connection conn) { this.conn = conn; }

    public void addNurseReview(NurseReview r) {
        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO nurse_reviews (user_id, nurse_id, request_id, rating, review_text) VALUES (?, ?, ?, ?, ?)")) {
            ps.setInt(1, r.getUserId());
            ps.setInt(2, r.getNurseId());
            ps.setInt(3, r.getRequestId());
            ps.setInt(4, r.getRating());
            ps.setString(5, r.getReviewText());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public NurseReview getNurseReviewById(int reviewId) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM nurse_reviews WHERE review_id = ?")) {
            ps.setInt(1, reviewId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<NurseReview> getReviewsByNurseId(int nurseId) {
        List<NurseReview> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM nurse_reviews WHERE nurse_id = ?")) {
            ps.setInt(1, nurseId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public List<NurseReview> getReviewsByUserId(int userId) {
        List<NurseReview> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM nurse_reviews WHERE user_id = ?")) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateNurseReview(NurseReview r) {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE nurse_reviews SET rating=?, review_text=? WHERE review_id=?")) {
            ps.setInt(1, r.getRating());
            ps.setString(2, r.getReviewText());
            ps.setInt(3, r.getReviewId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteNurseReview(int reviewId) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM nurse_reviews WHERE review_id = ?")) {
            ps.setInt(1, reviewId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private NurseReview mapRow(ResultSet rs) throws SQLException {
        NurseReview r = new NurseReview();
        r.setReviewId(rs.getInt("review_id"));
        r.setUserId(rs.getInt("user_id"));
        r.setNurseId(rs.getInt("nurse_id"));
        r.setRequestId(rs.getInt("request_id"));
        r.setRating(rs.getInt("rating"));
        r.setReviewText(rs.getString("review_text"));
        r.setCreatedAt(rs.getTimestamp("created_at"));
        return r;
    }
}
