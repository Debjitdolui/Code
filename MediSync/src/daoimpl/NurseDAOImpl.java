package daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dao.NurseDAO;
import model.Nurse;

public class NurseDAOImpl implements NurseDAO {
    private Connection conn;

    public NurseDAOImpl(Connection conn) { this.conn = conn; }

    public void addNurse(Nurse n) {
        String sql = "INSERT INTO nurses (full_name, email, password_hash, phone, qualification, license_number, specialization, availability_status, approval_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, n.getFullName());
            ps.setString(2, n.getEmail());
            ps.setString(3, n.getPasswordHash());
            ps.setString(4, n.getPhone());
            ps.setString(5, n.getQualification());
            ps.setString(6, n.getLicenseNumber());
            ps.setString(7, n.getSpecialization());
            ps.setString(8, n.getAvailabilityStatus());
            ps.setString(9, n.getApprovalStatus());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Nurse getNurseById(int nurseId) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM nurses WHERE nurse_id = ?")) {
            ps.setInt(1, nurseId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public Nurse login(String email, String passwordHash) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM nurses WHERE email = ? AND password_hash = ?")) {
            ps.setString(1, email);
            ps.setString(2, passwordHash);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<Nurse> getAllNurses() {
        List<Nurse> list = new ArrayList<>();
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM nurses")) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateNurse(Nurse n) {
        String sql = "UPDATE nurses SET full_name=?, email=?, password_hash=?, phone=?, qualification=?, license_number=?, specialization=?, availability_status=?, approval_status=? WHERE nurse_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, n.getFullName());
            ps.setString(2, n.getEmail());
            ps.setString(3, n.getPasswordHash());
            ps.setString(4, n.getPhone());
            ps.setString(5, n.getQualification());
            ps.setString(6, n.getLicenseNumber());
            ps.setString(7, n.getSpecialization());
            ps.setString(8, n.getAvailabilityStatus());
            ps.setString(9, n.getApprovalStatus());
            ps.setInt(10, n.getNurseId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteNurse(int nurseId) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM nurses WHERE nurse_id = ?")) {
            ps.setInt(1, nurseId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private Nurse mapRow(ResultSet rs) throws SQLException {
        Nurse n = new Nurse();
        n.setNurseId(rs.getInt("nurse_id"));
        n.setFullName(rs.getString("full_name"));
        n.setEmail(rs.getString("email"));
        n.setPasswordHash(rs.getString("password_hash"));
        n.setPhone(rs.getString("phone"));
        n.setQualification(rs.getString("qualification"));
        n.setLicenseNumber(rs.getString("license_number"));
        n.setSpecialization(rs.getString("specialization"));
        n.setAvailabilityStatus(rs.getString("availability_status"));
        n.setApprovalStatus(rs.getString("approval_status"));
        n.setCreatedAt(rs.getTimestamp("created_at"));
        n.setUpdatedAt(rs.getTimestamp("updated_at"));
        return n;
    }
}
