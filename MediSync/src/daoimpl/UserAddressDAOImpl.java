package daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dao.UserAddressDAO;
import model.UserAddress;

public class UserAddressDAOImpl implements UserAddressDAO {
    private Connection conn;

    public UserAddressDAOImpl(Connection conn) { this.conn = conn; }

    public void addUserAddress(UserAddress a) {
        String sql = "INSERT INTO user_addresses (user_id, address_line, city, state, pincode, latitude, longitude, is_default) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, a.getUserId());
            ps.setString(2, a.getAddressLine());
            ps.setString(3, a.getCity());
            ps.setString(4, a.getState());
            ps.setString(5, a.getPincode());
            ps.setBigDecimal(6, a.getLatitude());
            ps.setBigDecimal(7, a.getLongitude());
            ps.setBoolean(8, a.isDefault());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public UserAddress getUserAddressById(int addressId) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM user_addresses WHERE address_id = ?")) {
            ps.setInt(1, addressId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<UserAddress> getAddressesByUserId(int userId) {
        List<UserAddress> list = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM user_addresses WHERE user_id = ?")) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateUserAddress(UserAddress a) {
        String sql = "UPDATE user_addresses SET address_line=?, city=?, state=?, pincode=?, latitude=?, longitude=?, is_default=? WHERE address_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getAddressLine());
            ps.setString(2, a.getCity());
            ps.setString(3, a.getState());
            ps.setString(4, a.getPincode());
            ps.setBigDecimal(5, a.getLatitude());
            ps.setBigDecimal(6, a.getLongitude());
            ps.setBoolean(7, a.isDefault());
            ps.setInt(8, a.getAddressId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteUserAddress(int addressId) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM user_addresses WHERE address_id = ?")) {
            ps.setInt(1, addressId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private UserAddress mapRow(ResultSet rs) throws SQLException {
        UserAddress a = new UserAddress();
        a.setAddressId(rs.getInt("address_id"));
        a.setUserId(rs.getInt("user_id"));
        a.setAddressLine(rs.getString("address_line"));
        a.setCity(rs.getString("city"));
        a.setState(rs.getString("state"));
        a.setPincode(rs.getString("pincode"));
        a.setLatitude(rs.getBigDecimal("latitude"));
        a.setLongitude(rs.getBigDecimal("longitude"));
        a.setDefault(rs.getBoolean("is_default"));
        return a;
    }
}
