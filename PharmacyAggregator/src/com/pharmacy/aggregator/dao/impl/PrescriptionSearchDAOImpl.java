package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.PrescriptionSearchDAO;
import com.pharmacy.aggregator.model.PrescriptionSearch;

public class PrescriptionSearchDAOImpl implements PrescriptionSearchDAO {
    private Connection conn;

    public PrescriptionSearchDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addPrescriptionSearch(PrescriptionSearch s) {
        String sql = "INSERT INTO prescription_searches (user_id, user_latitude, user_longitude, max_distance_km) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, s.getUserId());
            ps.setBigDecimal(2, s.getUserLatitude());
            ps.setBigDecimal(3, s.getUserLongitude());
            ps.setBigDecimal(4, s.getMaxDistanceKm());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public PrescriptionSearch getPrescriptionSearchById(int searchId) {
        String sql = "SELECT * FROM prescription_searches WHERE search_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, searchId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                PrescriptionSearch s = new PrescriptionSearch();
                s.setSearchId(rs.getInt("search_id"));
                s.setUserId(rs.getInt("user_id"));
                s.setUserLatitude(rs.getBigDecimal("user_latitude"));
                s.setUserLongitude(rs.getBigDecimal("user_longitude"));
                s.setMaxDistanceKm(rs.getBigDecimal("max_distance_km"));
                s.setSearchedAt(rs.getTimestamp("searched_at"));
                return s;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<PrescriptionSearch> getSearchesByUserId(int userId) {
        List<PrescriptionSearch> list = new ArrayList<>();
        String sql = "SELECT * FROM prescription_searches WHERE user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                PrescriptionSearch s = new PrescriptionSearch();
                s.setSearchId(rs.getInt("search_id"));
                s.setUserId(rs.getInt("user_id"));
                s.setUserLatitude(rs.getBigDecimal("user_latitude"));
                s.setUserLongitude(rs.getBigDecimal("user_longitude"));
                s.setMaxDistanceKm(rs.getBigDecimal("max_distance_km"));
                s.setSearchedAt(rs.getTimestamp("searched_at"));
                list.add(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void deletePrescriptionSearch(int searchId) {
        String sql = "DELETE FROM prescription_searches WHERE search_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, searchId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
