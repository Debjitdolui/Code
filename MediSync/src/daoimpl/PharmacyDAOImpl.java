package daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dao.PharmacyDAO;
import model.Pharmacy;

public class PharmacyDAOImpl implements PharmacyDAO {
    private Connection conn;

    public PharmacyDAOImpl(Connection conn) { this.conn = conn; }

    public void addPharmacy(Pharmacy p) {
        String sql = "INSERT INTO pharmacies (owner_name, email, password_hash, pharmacy_name, license_number, address, city, state, pincode, phone, latitude, longitude, approval_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getOwnerName());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getPasswordHash());
            ps.setString(4, p.getPharmacyName());
            ps.setString(5, p.getLicenseNumber());
            ps.setString(6, p.getAddress());
            ps.setString(7, p.getCity());
            ps.setString(8, p.getState());
            ps.setString(9, p.getPincode());
            ps.setString(10, p.getPhone());
            ps.setBigDecimal(11, p.getLatitude());
            ps.setBigDecimal(12, p.getLongitude());
            ps.setString(13, p.getApprovalStatus());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public Pharmacy getPharmacyById(int pharmacyId) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM pharmacies WHERE pharmacy_id = ?")) {
            ps.setInt(1, pharmacyId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public Pharmacy login(String email, String passwordHash) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM pharmacies WHERE email = ? AND password_hash = ?")) {
            ps.setString(1, email);
            ps.setString(2, passwordHash);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<Pharmacy> getAllPharmacies() {
        List<Pharmacy> list = new ArrayList<>();
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM pharmacies")) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updatePharmacy(Pharmacy p) {
        String sql = "UPDATE pharmacies SET owner_name=?, email=?, password_hash=?, pharmacy_name=?, license_number=?, address=?, city=?, state=?, pincode=?, phone=?, latitude=?, longitude=?, approval_status=? WHERE pharmacy_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getOwnerName());
            ps.setString(2, p.getEmail());
            ps.setString(3, p.getPasswordHash());
            ps.setString(4, p.getPharmacyName());
            ps.setString(5, p.getLicenseNumber());
            ps.setString(6, p.getAddress());
            ps.setString(7, p.getCity());
            ps.setString(8, p.getState());
            ps.setString(9, p.getPincode());
            ps.setString(10, p.getPhone());
            ps.setBigDecimal(11, p.getLatitude());
            ps.setBigDecimal(12, p.getLongitude());
            ps.setString(13, p.getApprovalStatus());
            ps.setInt(14, p.getPharmacyId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deletePharmacy(int pharmacyId) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM pharmacies WHERE pharmacy_id = ?")) {
            ps.setInt(1, pharmacyId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private Pharmacy mapRow(ResultSet rs) throws SQLException {
        Pharmacy p = new Pharmacy();
        p.setPharmacyId(rs.getInt("pharmacy_id"));
        p.setOwnerName(rs.getString("owner_name"));
        p.setEmail(rs.getString("email"));
        p.setPasswordHash(rs.getString("password_hash"));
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
        p.setCreatedAt(rs.getTimestamp("created_at"));
        p.setUpdatedAt(rs.getTimestamp("updated_at"));
        return p;
    }
}
