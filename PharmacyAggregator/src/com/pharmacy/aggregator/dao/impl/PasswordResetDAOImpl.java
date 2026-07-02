package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.PasswordResetDAO;
import com.pharmacy.aggregator.model.PasswordReset;

public class PasswordResetDAOImpl implements PasswordResetDAO {
    private Connection conn;

    public PasswordResetDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addPasswordReset(PasswordReset reset) {
        String sql = "INSERT INTO password_resets (user_id, otp_code, expires_at, is_used) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reset.getUserId());
            ps.setString(2, reset.getOtpCode());
            ps.setTimestamp(3, reset.getExpiresAt());
            ps.setBoolean(4, reset.isUsed());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public PasswordReset getPasswordResetById(int resetId) {
        String sql = "SELECT * FROM password_resets WHERE reset_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, resetId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                PasswordReset p = new PasswordReset();
                p.setResetId(rs.getInt("reset_id"));
                p.setUserId(rs.getInt("user_id"));
                p.setOtpCode(rs.getString("otp_code"));
                p.setExpiresAt(rs.getTimestamp("expires_at"));
                p.setUsed(rs.getBoolean("is_used"));
                p.setCreatedAt(rs.getTimestamp("created_at"));
                return p;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<PasswordReset> getResetsByUserId(int userId) {
        List<PasswordReset> list = new ArrayList<>();
        String sql = "SELECT * FROM password_resets WHERE user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                PasswordReset p = new PasswordReset();
                p.setResetId(rs.getInt("reset_id"));
                p.setUserId(rs.getInt("user_id"));
                p.setOtpCode(rs.getString("otp_code"));
                p.setExpiresAt(rs.getTimestamp("expires_at"));
                p.setUsed(rs.getBoolean("is_used"));
                p.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(p);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updatePasswordReset(PasswordReset reset) {
        String sql = "UPDATE password_resets SET otp_code=?, expires_at=?, is_used=? WHERE reset_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, reset.getOtpCode());
            ps.setTimestamp(2, reset.getExpiresAt());
            ps.setBoolean(3, reset.isUsed());
            ps.setInt(4, reset.getResetId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deletePasswordReset(int resetId) {
        String sql = "DELETE FROM password_resets WHERE reset_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, resetId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
