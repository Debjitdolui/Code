package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.dao.MedicineCategoryDAO;
import com.pharmacy.aggregator.model.MedicineCategory;

public class MedicineCategoryDAOImpl implements MedicineCategoryDAO {
    private Connection conn;

    public MedicineCategoryDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void addCategory(MedicineCategory category) {
        String sql = "INSERT INTO medicine_categories (category_name, description) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, category.getCategoryName());
            ps.setString(2, category.getDescription());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public MedicineCategory getCategoryById(int categoryId) {
        String sql = "SELECT * FROM medicine_categories WHERE category_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                MedicineCategory c = new MedicineCategory();
                c.setCategoryId(rs.getInt("category_id"));
                c.setCategoryName(rs.getString("category_name"));
                c.setDescription(rs.getString("description"));
                return c;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    @Override
    public List<MedicineCategory> getAllCategories() {
        List<MedicineCategory> list = new ArrayList<>();
        String sql = "SELECT * FROM medicine_categories";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                MedicineCategory c = new MedicineCategory();
                c.setCategoryId(rs.getInt("category_id"));
                c.setCategoryName(rs.getString("category_name"));
                c.setDescription(rs.getString("description"));
                list.add(c);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    @Override
    public void updateCategory(MedicineCategory category) {
        String sql = "UPDATE medicine_categories SET category_name=?, description=? WHERE category_id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, category.getCategoryName());
            ps.setString(2, category.getDescription());
            ps.setInt(3, category.getCategoryId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    @Override
    public void deleteCategory(int categoryId) {
        String sql = "DELETE FROM medicine_categories WHERE category_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }
}
