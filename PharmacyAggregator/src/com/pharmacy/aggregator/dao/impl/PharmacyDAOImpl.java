package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.PharmacyDAO;
import com.pharmacy.aggregator.model.Pharmacy;

public class PharmacyDAOImpl implements PharmacyDAO {
    private Connection conn;

    public PharmacyDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addPharmacy(Pharmacy p) {
        String sql = "INSERT INTO pharmacies (owner_id, pharmacy_name, license_number, address, city, state, pincode, phone, latitude, longitude, approval_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getOwnerId());
            ps.setString(2, p.getPharmacyName());
            ps.setString(3, p.getLicenseNumber());
            ps.setString(4, p.getAddress());
            ps.setString(5, p.getCity());
            ps.setString(6, p.getState());
            ps.setString(7, p.getPincode());
            ps.setString(8, p.getPhone());
            ps.setBigDecimal(9, p.getLatitude());
            ps.setBigDecimal(10, p.getLongitude());
            ps.setString(11, p.getApprovalStatus());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public Pharmacy getPharmacyById(int pharmacyId) {
        String sql = "SELECT * FROM pharmacies WHERE pharmacy_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pharmacyId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Pharmacy> getAllPharmacies() {
        List<Pharmacy> list = new ArrayList<>();
        String sql = "SELECT * FROM pharmacies";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Pharmacy> getPharmaciesByOwnerId(int ownerId) {
        List<Pharmacy> list = new ArrayList<>();
        String sql = "SELECT * FROM pharmacies WHERE owner_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, ownerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updatePharmacy(Pharmacy p) {
        String sql = "UPDATE pharmacies SET pharmacy_name=?, license_number=?, address=?, city=?, state=?, pincode=?, phone=?, latitude=?, longitude=?, approval_status=?, approved_at=?, approved_by=? WHERE pharmacy_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getPharmacyName());
            ps.setString(2, p.getLicenseNumber());
            ps.setString(3, p.getAddress());
            ps.setString(4, p.getCity());
            ps.setString(5, p.getState());
            ps.setString(6, p.getPincode());
            ps.setString(7, p.getPhone());
            ps.setBigDecimal(8, p.getLatitude());
            ps.setBigDecimal(9, p.getLongitude());
            ps.setString(10, p.getApprovalStatus());
            ps.setTimestamp(11, p.getApprovedAt());
            if (p.getApprovedBy() != null) ps.setInt(12, p.getApprovedBy());
            else ps.setNull(12, Types.INTEGER);
            ps.setInt(13, p.getPharmacyId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deletePharmacy(int pharmacyId) {
        String sql = "DELETE FROM pharmacies WHERE pharmacy_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pharmacyId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private Pharmacy mapRow(ResultSet rs) throws SQLException {
        Pharmacy p = new Pharmacy();
        p.setPharmacyId(rs.getInt("pharmacy_id"));
        p.setOwnerId(rs.getInt("owner_id"));
        p.setPharmacyName(rs.getString("pharmacy_name"));
        p.setLicenseNumber(rs.getString("license_number"));
        p.setAddress(rs.getString("address"));
        p.setCity(rs.getString("city"));
        p.setState(rs.getString("state"));
        p.setPincode(rs.getString("pincode"));
        p.setPhone(rs.getString("phone"));
        p.setLatitude(rs.getBigDecimal("latitude"));
        p.setLongitude(rs.getBigDecimal("longitude"));
        p.setApprovalStatus(rs.getString("approval_status"));
        p.setApprovedAt(rs.getTimestamp("approved_at"));
        p.setApprovedBy((Integer) rs.getObject("approved_by"));
        p.setCreatedAt(rs.getTimestamp("created_at"));
        p.setUpdatedAt(rs.getTimestamp("updated_at"));
        return p;
    }
}
