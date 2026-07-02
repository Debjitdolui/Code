package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.PharmacyReviewDAO;
import com.pharmacy.aggregator.model.PharmacyReview;

public class PharmacyReviewDAOImpl implements PharmacyReviewDAO {
    private Connection conn;

    public PharmacyReviewDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addPharmacyReview(PharmacyReview review) {
        String sql = "INSERT INTO pharmacy_reviews (user_id, pharmacy_id, rating, review_text) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, review.getUserId());
            ps.setInt(2, review.getPharmacyId());
            ps.setInt(3, review.getRating());
            ps.setString(4, review.getReviewText());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public PharmacyReview getPharmacyReviewById(int reviewId) {
        String sql = "SELECT * FROM pharmacy_reviews WHERE review_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reviewId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<PharmacyReview> getReviewsByPharmacyId(int pharmacyId) {
        List<PharmacyReview> list = new ArrayList<>();
        String sql = "SELECT * FROM pharmacy_reviews WHERE pharmacy_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pharmacyId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<PharmacyReview> getReviewsByUserId(int userId) {
        List<PharmacyReview> list = new ArrayList<>();
        String sql = "SELECT * FROM pharmacy_reviews WHERE user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updatePharmacyReview(PharmacyReview review) {
        String sql = "UPDATE pharmacy_reviews SET rating=?, review_text=? WHERE review_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, review.getRating());
            ps.setString(2, review.getReviewText());
            ps.setInt(3, review.getReviewId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deletePharmacyReview(int reviewId) {
        String sql = "DELETE FROM pharmacy_reviews WHERE review_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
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
