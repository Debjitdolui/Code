package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.NurseRequestDAO;
import com.pharmacy.aggregator.model.NurseRequest;

public class NurseRequestDAOImpl implements NurseRequestDAO {
    private Connection conn;

    public NurseRequestDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addNurseRequest(NurseRequest r) {
        String sql = "INSERT INTO nurse_requests (patient_id, nurse_id, service_id, address, health_issue, request_date, preferred_time, request_status) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, r.getPatientId());
            ps.setInt(2, r.getNurseId());
            ps.setInt(3, r.getServiceId());
            ps.setString(4, r.getAddress());
            ps.setString(5, r.getHealthIssue());
            ps.setDate(6, r.getRequestDate());
            ps.setString(7, r.getPreferredTime());
            ps.setString(8, r.getRequestStatus());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public NurseRequest getNurseRequestById(int requestId) {
        String sql = "SELECT * FROM nurse_requests WHERE request_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, requestId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<NurseRequest> getRequestsByNurseId(int nurseId) {
        List<NurseRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM nurse_requests WHERE nurse_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nurseId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public List<NurseRequest> getRequestsByPatientId(int patientId) {
        List<NurseRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM nurse_requests WHERE patient_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateNurseRequest(NurseRequest r) {
        String sql = "UPDATE nurse_requests SET address=?, health_issue=?, request_date=?, preferred_time=?, request_status=? WHERE request_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getAddress());
            ps.setString(2, r.getHealthIssue());
            ps.setDate(3, r.getRequestDate());
            ps.setString(4, r.getPreferredTime());
            ps.setString(5, r.getRequestStatus());
            ps.setInt(6, r.getRequestId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteNurseRequest(int requestId) {
        String sql = "DELETE FROM nurse_requests WHERE request_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, requestId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private NurseRequest mapRow(ResultSet rs) throws SQLException {
        NurseRequest r = new NurseRequest();
        r.setRequestId(rs.getInt("request_id"));
        r.setPatientId(rs.getInt("patient_id"));
        r.setNurseId(rs.getInt("nurse_id"));
        r.setServiceId(rs.getInt("service_id"));
        r.setAddress(rs.getString("address"));
        r.setHealthIssue(rs.getString("health_issue"));
        r.setRequestDate(rs.getDate("request_date"));
        r.setPreferredTime(rs.getString("preferred_time"));
        r.setRequestStatus(rs.getString("request_status"));
        r.setCreatedAt(rs.getTimestamp("created_at"));
        r.setUpdatedAt(rs.getTimestamp("updated_at"));
        return r;
    }
}
