package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.AccountDeactivationDAO;
import com.pharmacy.aggregator.model.AccountDeactivation;

public class AccountDeactivationDAOImpl implements AccountDeactivationDAO {
    private Connection conn;

    public AccountDeactivationDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addAccountDeactivation(AccountDeactivation deactivation) {
        String sql = "INSERT INTO account_deactivations (user_id, reason) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, deactivation.getUserId());
            ps.setString(2, deactivation.getReason());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public AccountDeactivation getAccountDeactivationById(int deactivationId) {
        String sql = "SELECT * FROM account_deactivations WHERE deactivation_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, deactivationId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                AccountDeactivation a = new AccountDeactivation();
                a.setDeactivationId(rs.getInt("deactivation_id"));
                a.setUserId(rs.getInt("user_id"));
                a.setReason(rs.getString("reason"));
                a.setDeactivatedAt(rs.getTimestamp("deactivated_at"));
                a.setReactivatedAt(rs.getTimestamp("reactivated_at"));
                return a;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<AccountDeactivation> getDeactivationsByUserId(int userId) {
        List<AccountDeactivation> list = new ArrayList<>();
        String sql = "SELECT * FROM account_deactivations WHERE user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                AccountDeactivation a = new AccountDeactivation();
                a.setDeactivationId(rs.getInt("deactivation_id"));
                a.setUserId(rs.getInt("user_id"));
                a.setReason(rs.getString("reason"));
                a.setDeactivatedAt(rs.getTimestamp("deactivated_at"));
                a.setReactivatedAt(rs.getTimestamp("reactivated_at"));
                list.add(a);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateAccountDeactivation(AccountDeactivation deactivation) {
        String sql = "UPDATE account_deactivations SET reason=?, reactivated_at=? WHERE deactivation_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, deactivation.getReason());
            ps.setTimestamp(2, deactivation.getReactivatedAt());
            ps.setInt(3, deactivation.getDeactivationId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteAccountDeactivation(int deactivationId) {
        String sql = "DELETE FROM account_deactivations WHERE deactivation_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, deactivationId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
