package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.NurseReviewDAO;
import com.pharmacy.aggregator.model.NurseReview;

public class NurseReviewDAOImpl implements NurseReviewDAO {
    private Connection conn;

    public NurseReviewDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addNurseReview(NurseReview review) {
        String sql = "INSERT INTO nurse_reviews (user_id, nurse_id, request_id, rating, review_text) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, review.getUserId());
            ps.setInt(2, review.getNurseId());
            ps.setInt(3, review.getRequestId());
            ps.setInt(4, review.getRating());
            ps.setString(5, review.getReviewText());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public NurseReview getNurseReviewById(int reviewId) {
        String sql = "SELECT * FROM nurse_reviews WHERE review_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reviewId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<NurseReview> getReviewsByNurseId(int nurseId) {
        List<NurseReview> list = new ArrayList<>();
        String sql = "SELECT * FROM nurse_reviews WHERE nurse_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nurseId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<NurseReview> getReviewsByUserId(int userId) {
        List<NurseReview> list = new ArrayList<>();
        String sql = "SELECT * FROM nurse_reviews WHERE user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateNurseReview(NurseReview review) {
        String sql = "UPDATE nurse_reviews SET rating=?, review_text=? WHERE review_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, review.getRating());
            ps.setString(2, review.getReviewText());
            ps.setInt(3, review.getReviewId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteNurseReview(int reviewId) {
        String sql = "DELETE FROM nurse_reviews WHERE review_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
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
