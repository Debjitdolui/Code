package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.MedicineDAO;
import com.pharmacy.aggregator.model.Medicine;

public class MedicineDAOImpl implements MedicineDAO {
    private Connection conn;

    public MedicineDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addMedicine(Medicine m) {
        String sql = "INSERT INTO medicines (pharmacy_id, category_id, medicine_name, manufacturer, price, stock_quantity, expiry_date, description) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, m.getPharmacyId());
            ps.setInt(2, m.getCategoryId());
            ps.setString(3, m.getMedicineName());
            ps.setString(4, m.getManufacturer());
            ps.setBigDecimal(5, m.getPrice());
            ps.setInt(6, m.getStockQuantity());
            ps.setDate(7, m.getExpiryDate());
            ps.setString(8, m.getDescription());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public Medicine getMedicineById(int medicineId) {
        String sql = "SELECT * FROM medicines WHERE medicine_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, medicineId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<Medicine> getAllMedicines() {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<Medicine> getMedicinesByPharmacyId(int pharmacyId) {
        List<Medicine> list = new ArrayList<>();
        String sql = "SELECT * FROM medicines WHERE pharmacy_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pharmacyId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateMedicine(Medicine m) {
        String sql = "UPDATE medicines SET category_id=?, medicine_name=?, manufacturer=?, price=?, stock_quantity=?, expiry_date=?, description=? WHERE medicine_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, m.getCategoryId());
            ps.setString(2, m.getMedicineName());
            ps.setString(3, m.getManufacturer());
            ps.setBigDecimal(4, m.getPrice());
            ps.setInt(5, m.getStockQuantity());
            ps.setDate(6, m.getExpiryDate());
            ps.setString(7, m.getDescription());
            ps.setInt(8, m.getMedicineId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteMedicine(int medicineId) {
        String sql = "DELETE FROM medicines WHERE medicine_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, medicineId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private Medicine mapRow(ResultSet rs) throws SQLException {
        Medicine m = new Medicine();
        m.setMedicineId(rs.getInt("medicine_id"));
        m.setPharmacyId(rs.getInt("pharmacy_id"));
        m.setCategoryId(rs.getInt("category_id"));
        m.setMedicineName(rs.getString("medicine_name"));
        m.setManufacturer(rs.getString("manufacturer"));
        m.setPrice(rs.getBigDecimal("price"));
        m.setStockQuantity(rs.getInt("stock_quantity"));
        m.setExpiryDate(rs.getDate("expiry_date"));
        m.setDescription(rs.getString("description"));
        m.setCreatedAt(rs.getTimestamp("created_at"));
        m.setUpdatedAt(rs.getTimestamp("updated_at"));
        return m;
    }
}
