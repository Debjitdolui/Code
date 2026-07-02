package daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dao.PasswordResetDAO;
import model.PasswordReset;

public class PasswordResetDAOImpl implements PasswordResetDAO {
    private Connection conn;

    public PasswordResetDAOImpl(Connection conn) { this.conn = conn; }

    public void addPasswordReset(PasswordReset r) {
        String sql = "INSERT INTO password_resets (user_id, otp_code, expires_at, is_used) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, r.getUserId());
            ps.setString(2, r.getOtpCode());
            ps.setTimestamp(3, r.getExpiresAt());
            ps.setBoolean(4, r.isUsed());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public PasswordReset getPasswordResetById(int resetId) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM password_resets WHERE reset_id = ?")) {
            ps.setInt(1, resetId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<PasswordReset> getResetsByUserId(int userId) {
        List<PasswordReset> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM password_resets WHERE user_id = ?")) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updatePasswordReset(PasswordReset r) {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE password_resets SET otp_code=?, expires_at=?, is_used=? WHERE reset_id=?")) {
            ps.setString(1, r.getOtpCode());
            ps.setTimestamp(2, r.getExpiresAt());
            ps.setBoolean(3, r.isUsed());
            ps.setInt(4, r.getResetId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deletePasswordReset(int resetId) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM password_resets WHERE reset_id = ?")) {
            ps.setInt(1, resetId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private PasswordReset mapRow(ResultSet rs) throws SQLException {
        PasswordReset p = new PasswordReset();
        p.setResetId(rs.getInt("reset_id"));
        p.setUserId(rs.getInt("user_id"));
        p.setOtpCode(rs.getString("otp_code"));
        p.setExpiresAt(rs.getTimestamp("expires_at"));
        p.setUsed(rs.getBoolean("is_used"));
        p.setCreatedAt(rs.getTimestamp("created_at"));
        return p;
    }
}
