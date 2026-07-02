package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.AdminActivityLogDAO;
import com.pharmacy.aggregator.model.AdminActivityLog;

public class AdminActivityLogDAOImpl implements AdminActivityLogDAO {
    private Connection conn;

    public AdminActivityLogDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addAdminActivityLog(AdminActivityLog log) {
        String sql = "INSERT INTO admin_activity_logs (admin_id, action, entity_type, entity_id, details) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, log.getAdminId());
            ps.setString(2, log.getAction());
            ps.setString(3, log.getEntityType());
            if (log.getEntityId() != null) ps.setInt(4, log.getEntityId());
            else ps.setNull(4, Types.INTEGER);
            ps.setString(5, log.getDetails());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public AdminActivityLog getAdminActivityLogById(int logId) {
        String sql = "SELECT * FROM admin_activity_logs WHERE log_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, logId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<AdminActivityLog> getLogsByAdminId(int adminId) {
        List<AdminActivityLog> list = new ArrayList<>();
        String sql = "SELECT * FROM admin_activity_logs WHERE admin_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, adminId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<AdminActivityLog> getAllLogs() {
        List<AdminActivityLog> list = new ArrayList<>();
        String sql = "SELECT * FROM admin_activity_logs";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void deleteAdminActivityLog(int logId) {
        String sql = "DELETE FROM admin_activity_logs WHERE log_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, logId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private AdminActivityLog mapRow(ResultSet rs) throws SQLException {
        AdminActivityLog l = new AdminActivityLog();
        l.setLogId(rs.getInt("log_id"));
        l.setAdminId(rs.getInt("admin_id"));
        l.setAction(rs.getString("action"));
        l.setEntityType(rs.getString("entity_type"));
        l.setEntityId((Integer) rs.getObject("entity_id"));
        l.setDetails(rs.getString("details"));
        l.setCreatedAt(rs.getTimestamp("created_at"));
        return l;
    }
}
