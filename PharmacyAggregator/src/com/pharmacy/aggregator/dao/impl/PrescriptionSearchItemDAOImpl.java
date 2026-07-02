package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.PrescriptionSearchItemDAO;
import com.pharmacy.aggregator.model.PrescriptionSearchItem;

public class PrescriptionSearchItemDAOImpl implements PrescriptionSearchItemDAO {
    private Connection conn;

    public PrescriptionSearchItemDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addSearchItem(PrescriptionSearchItem item) {
        String sql = "INSERT INTO prescription_search_items (search_id, medicine_name) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, item.getSearchId());
            ps.setString(2, item.getMedicineName());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public List<PrescriptionSearchItem> getItemsBySearchId(int searchId) {
        List<PrescriptionSearchItem> list = new ArrayList<>();
        String sql = "SELECT * FROM prescription_search_items WHERE search_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, searchId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                PrescriptionSearchItem item = new PrescriptionSearchItem();
                item.setItemId(rs.getInt("item_id"));
                item.setSearchId(rs.getInt("search_id"));
                item.setMedicineName(rs.getString("medicine_name"));
                list.add(item);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void deleteSearchItem(int itemId) {
        String sql = "DELETE FROM prescription_search_items WHERE item_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, itemId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
