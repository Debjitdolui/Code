package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.InventoryLogDAO;
import com.pharmacy.aggregator.model.InventoryLog;

public class InventoryLogDAOImpl implements InventoryLogDAO {
    private Connection conn;

    public InventoryLogDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addInventoryLog(InventoryLog log) {
        String sql = "INSERT INTO inventory_logs (medicine_id, pharmacy_id, action_type, quantity_change, stock_after) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, log.getMedicineId());
            ps.setInt(2, log.getPharmacyId());
            ps.setString(3, log.getActionType());
            ps.setInt(4, log.getQuantityChange());
            ps.setInt(5, log.getStockAfter());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public InventoryLog getInventoryLogById(int logId) {
        String sql = "SELECT * FROM inventory_logs WHERE log_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, logId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<InventoryLog> getLogsByPharmacyId(int pharmacyId) {
        List<InventoryLog> list = new ArrayList<>();
        String sql = "SELECT * FROM inventory_logs WHERE pharmacy_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, pharmacyId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<InventoryLog> getLogsByMedicineId(int medicineId) {
        List<InventoryLog> list = new ArrayList<>();
        String sql = "SELECT * FROM inventory_logs WHERE medicine_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, medicineId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void deleteInventoryLog(int logId) {
        String sql = "DELETE FROM inventory_logs WHERE log_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, logId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private InventoryLog mapRow(ResultSet rs) throws SQLException {
        InventoryLog l = new InventoryLog();
        l.setLogId(rs.getInt("log_id"));
        l.setMedicineId(rs.getInt("medicine_id"));
        l.setPharmacyId(rs.getInt("pharmacy_id"));
        l.setActionType(rs.getString("action_type"));
        l.setQuantityChange(rs.getInt("quantity_change"));
        l.setStockAfter(rs.getInt("stock_after"));
        l.setCreatedAt(rs.getTimestamp("created_at"));
        return l;
    }
}
