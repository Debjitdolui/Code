package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.NurseDAO;
import com.pharmacy.aggregator.model.Nurse;

public class NurseDAOImpl implements NurseDAO {
    private Connection conn;

    public NurseDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addNurse(Nurse n) {
        String sql = "INSERT INTO nurses (user_id, full_name, qualification, license_number, specialization, availability_status, approval_status) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, n.getUserId());
            ps.setString(2, n.getFullName());
            ps.setString(3, n.getQualification());
            ps.setString(4, n.getLicenseNumber());
            ps.setString(5, n.getSpecialization());
            ps.setString(6, n.getAvailabilityStatus());
            ps.setString(7, n.getApprovalStatus());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public Nurse getNurseById(int nurseId) {
        String sql = "SELECT * FROM nurses WHERE nurse_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nurseId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Nurse> getAllNurses() {
        List<Nurse> list = new ArrayList<>();
        String sql = "SELECT * FROM nurses";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateNurse(Nurse n) {
        String sql = "UPDATE nurses SET full_name=?, qualification=?, license_number=?, specialization=?, availability_status=?, approval_status=?, approved_by=?, approved_at=? WHERE nurse_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, n.getFullName());
            ps.setString(2, n.getQualification());
            ps.setString(3, n.getLicenseNumber());
            ps.setString(4, n.getSpecialization());
            ps.setString(5, n.getAvailabilityStatus());
            ps.setString(6, n.getApprovalStatus());
            if (n.getApprovedBy() != null) ps.setInt(7, n.getApprovedBy());
            else ps.setNull(7, Types.INTEGER);
            ps.setTimestamp(8, n.getApprovedAt());
            ps.setInt(9, n.getNurseId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteNurse(int nurseId) {
        String sql = "DELETE FROM nurses WHERE nurse_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nurseId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private Nurse mapRow(ResultSet rs) throws SQLException {
        Nurse n = new Nurse();
        n.setNurseId(rs.getInt("nurse_id"));
        n.setUserId(rs.getInt("user_id"));
        n.setFullName(rs.getString("full_name"));
        n.setQualification(rs.getString("qualification"));
        n.setLicenseNumber(rs.getString("license_number"));
        n.setSpecialization(rs.getString("specialization"));
        n.setAvailabilityStatus(rs.getString("availability_status"));
        n.setApprovalStatus(rs.getString("approval_status"));
        n.setApprovedBy((Integer) rs.getObject("approved_by"));
        n.setApprovedAt(rs.getTimestamp("approved_at"));
        n.setCreatedAt(rs.getTimestamp("created_at"));
        n.setUpdatedAt(rs.getTimestamp("updated_at"));
        return n;
    }
}
