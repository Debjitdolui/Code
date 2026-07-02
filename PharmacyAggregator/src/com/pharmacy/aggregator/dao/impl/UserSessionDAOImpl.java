package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.UserSessionDAO;
import com.pharmacy.aggregator.model.UserSession;

public class UserSessionDAOImpl implements UserSessionDAO {
    private Connection conn;

    public UserSessionDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addUserSession(UserSession session) {
        String sql = "INSERT INTO user_sessions (user_id, session_token, expires_at) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, session.getUserId());
            ps.setString(2, session.getSessionToken());
            ps.setTimestamp(3, session.getExpiresAt());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public UserSession getUserSessionById(int sessionId) {
        String sql = "SELECT * FROM user_sessions WHERE session_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sessionId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                UserSession s = new UserSession();
                s.setSessionId(rs.getInt("session_id"));
                s.setUserId(rs.getInt("user_id"));
                s.setSessionToken(rs.getString("session_token"));
                s.setExpiresAt(rs.getTimestamp("expires_at"));
                s.setCreatedAt(rs.getTimestamp("created_at"));
                return s;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<UserSession> getSessionsByUserId(int userId) {
        List<UserSession> list = new ArrayList<>();
        String sql = "SELECT * FROM user_sessions WHERE user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                UserSession s = new UserSession();
                s.setSessionId(rs.getInt("session_id"));
                s.setUserId(rs.getInt("user_id"));
                s.setSessionToken(rs.getString("session_token"));
                s.setExpiresAt(rs.getTimestamp("expires_at"));
                s.setCreatedAt(rs.getTimestamp("created_at"));
                list.add(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateUserSession(UserSession session) {
        String sql = "UPDATE user_sessions SET session_token=?, expires_at=? WHERE session_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, session.getSessionToken());
            ps.setTimestamp(2, session.getExpiresAt());
            ps.setInt(3, session.getSessionId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteUserSession(int sessionId) {
        String sql = "DELETE FROM user_sessions WHERE session_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sessionId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
