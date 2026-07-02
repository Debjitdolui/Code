package daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dao.MedicineCategoryDAO;
import model.MedicineCategory;

public class MedicineCategoryDAOImpl implements MedicineCategoryDAO {
    private Connection conn;

    public MedicineCategoryDAOImpl(Connection conn) { this.conn = conn; }

    public void addCategory(MedicineCategory c) {
        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO medicine_categories (category_name, description) VALUES (?, ?)")) {
            ps.setString(1, c.getCategoryName());
            ps.setString(2, c.getDescription());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public MedicineCategory getCategoryById(int categoryId) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM medicine_categories WHERE category_id = ?")) {
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<MedicineCategory> getAllCategories() {
        List<MedicineCategory> list = new ArrayList<>();
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM medicine_categories")) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateCategory(MedicineCategory c) {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE medicine_categories SET category_name=?, description=? WHERE category_id=?")) {
            ps.setString(1, c.getCategoryName());
            ps.setString(2, c.getDescription());
            ps.setInt(3, c.getCategoryId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteCategory(int categoryId) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM medicine_categories WHERE category_id = ?")) {
            ps.setInt(1, categoryId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private MedicineCategory mapRow(ResultSet rs) throws SQLException {
        MedicineCategory c = new MedicineCategory();
        c.setCategoryId(rs.getInt("category_id"));
        c.setCategoryName(rs.getString("category_name"));
        c.setDescription(rs.getString("description"));
        return c;
    }
}
