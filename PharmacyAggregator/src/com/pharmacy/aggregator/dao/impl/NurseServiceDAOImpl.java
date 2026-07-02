package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.NurseServiceDAO;
import com.pharmacy.aggregator.model.NurseService;

public class NurseServiceDAOImpl implements NurseServiceDAO {
    private Connection conn;

    public NurseServiceDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addNurseService(NurseService service) {
        String sql = "INSERT INTO nurse_services (service_name, description, base_price) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, service.getServiceName());
            ps.setString(2, service.getDescription());
            ps.setBigDecimal(3, service.getBasePrice());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public NurseService getNurseServiceById(int serviceId) {
        String sql = "SELECT * FROM nurse_services WHERE service_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                NurseService s = new NurseService();
                s.setServiceId(rs.getInt("service_id"));
                s.setServiceName(rs.getString("service_name"));
                s.setDescription(rs.getString("description"));
                s.setBasePrice(rs.getBigDecimal("base_price"));
                return s;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<NurseService> getAllNurseServices() {
        List<NurseService> list = new ArrayList<>();
        String sql = "SELECT * FROM nurse_services";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                NurseService s = new NurseService();
                s.setServiceId(rs.getInt("service_id"));
                s.setServiceName(rs.getString("service_name"));
                s.setDescription(rs.getString("description"));
                s.setBasePrice(rs.getBigDecimal("base_price"));
                list.add(s);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateNurseService(NurseService service) {
        String sql = "UPDATE nurse_services SET service_name=?, description=?, base_price=? WHERE service_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, service.getServiceName());
            ps.setString(2, service.getDescription());
            ps.setBigDecimal(3, service.getBasePrice());
            ps.setInt(4, service.getServiceId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteNurseService(int serviceId) {
        String sql = "DELETE FROM nurse_services WHERE service_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, serviceId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
