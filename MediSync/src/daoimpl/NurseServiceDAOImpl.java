package daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import dao.NurseServiceDAO;
import model.NurseService;

public class NurseServiceDAOImpl implements NurseServiceDAO {
    private Connection conn;

    public NurseServiceDAOImpl(Connection conn) { this.conn = conn; }

    public void addNurseService(NurseService s) {
        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO nurse_services (service_name, description, base_price) VALUES (?, ?, ?)")) {
            ps.setString(1, s.getServiceName());
            ps.setString(2, s.getDescription());
            ps.setBigDecimal(3, s.getBasePrice());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public NurseService getNurseServiceById(int serviceId) {
        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM nurse_services WHERE service_id = ?")) {
            ps.setInt(1, serviceId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) { e.printStackTrace(); }
        return null;
    }

    public List<NurseService> getAllNurseServices() {
        List<NurseService> list = new ArrayList<>();
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery("SELECT * FROM nurse_services")) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) { e.printStackTrace(); }
        return list;
    }

    public void updateNurseService(NurseService s) {
        try (PreparedStatement ps = conn.prepareStatement("UPDATE nurse_services SET service_name=?, description=?, base_price=? WHERE service_id=?")) {
            ps.setString(1, s.getServiceName());
            ps.setString(2, s.getDescription());
            ps.setBigDecimal(3, s.getBasePrice());
            ps.setInt(4, s.getServiceId());
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public void deleteNurseService(int serviceId) {
        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM nurse_services WHERE service_id = ?")) {
            ps.setInt(1, serviceId);
            ps.executeUpdate();
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private NurseService mapRow(ResultSet rs) throws SQLException {
        NurseService s = new NurseService();
        s.setServiceId(rs.getInt("service_id"));
        s.setServiceName(rs.getString("service_name"));
        s.setDescription(rs.getString("description"));
        s.setBasePrice(rs.getBigDecimal("base_price"));
        return s;
    }
}
