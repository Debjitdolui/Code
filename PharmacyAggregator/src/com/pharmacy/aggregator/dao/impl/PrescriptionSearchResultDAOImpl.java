package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.PrescriptionSearchResultDAO;
import com.pharmacy.aggregator.model.PrescriptionSearchResult;

public class PrescriptionSearchResultDAOImpl implements PrescriptionSearchResultDAO {
    private Connection conn;

    public PrescriptionSearchResultDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addSearchResult(PrescriptionSearchResult result) {
        String sql = "INSERT INTO prescription_search_results (search_id, pharmacy_id, total_price, distance_km, has_all_medicines) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, result.getSearchId());
            ps.setInt(2, result.getPharmacyId());
            ps.setBigDecimal(3, result.getTotalPrice());
            ps.setBigDecimal(4, result.getDistanceKm());
            ps.setBoolean(5, result.isHasAllMedicines());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<PrescriptionSearchResult> getResultsBySearchId(int searchId) {
        List<PrescriptionSearchResult> list = new ArrayList<>();
        String sql = "SELECT * FROM prescription_search_results WHERE search_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, searchId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                PrescriptionSearchResult r = new PrescriptionSearchResult();
                r.setResultId(rs.getInt("result_id"));
                r.setSearchId(rs.getInt("search_id"));
                r.setPharmacyId(rs.getInt("pharmacy_id"));
                r.setTotalPrice(rs.getBigDecimal("total_price"));
                r.setDistanceKm(rs.getBigDecimal("distance_km"));
                r.setHasAllMedicines(rs.getBoolean("has_all_medicines"));
                list.add(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void deleteSearchResult(int resultId) {
        String sql = "DELETE FROM prescription_search_results WHERE result_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, resultId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
