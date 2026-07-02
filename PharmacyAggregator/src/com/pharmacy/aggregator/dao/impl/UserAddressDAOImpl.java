package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.UserAddressDAO;
import com.pharmacy.aggregator.model.UserAddress;

public class UserAddressDAOImpl implements UserAddressDAO {
    private Connection conn;

    public UserAddressDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addUserAddress(UserAddress address) {
        String sql = "INSERT INTO user_addresses (user_id, address_line, city, state, pincode, latitude, longitude, is_default) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, address.getUserId());
            ps.setString(2, address.getAddressLine());
            ps.setString(3, address.getCity());
            ps.setString(4, address.getState());
            ps.setString(5, address.getPincode());
            ps.setBigDecimal(6, address.getLatitude());
            ps.setBigDecimal(7, address.getLongitude());
            ps.setBoolean(8, address.isDefault());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public UserAddress getUserAddressById(int addressId) {
        String sql = "SELECT * FROM user_addresses WHERE address_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, addressId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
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
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<UserAddress> getAddressesByUserId(int userId) {
        List<UserAddress> list = new ArrayList<>();
        String sql = "SELECT * FROM user_addresses WHERE user_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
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
                list.add(a);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateUserAddress(UserAddress address) {
        String sql = "UPDATE user_addresses SET address_line=?, city=?, state=?, pincode=?, latitude=?, longitude=?, is_default=? WHERE address_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, address.getAddressLine());
            ps.setString(2, address.getCity());
            ps.setString(3, address.getState());
            ps.setString(4, address.getPincode());
            ps.setBigDecimal(5, address.getLatitude());
            ps.setBigDecimal(6, address.getLongitude());
            ps.setBoolean(7, address.isDefault());
            ps.setInt(8, address.getAddressId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteUserAddress(int addressId) {
        String sql = "DELETE FROM user_addresses WHERE address_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, addressId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
