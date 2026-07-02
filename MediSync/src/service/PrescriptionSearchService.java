package service;

import java.sql.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class PrescriptionSearchService {
    private Connection conn;

    public PrescriptionSearchService(Connection conn) { this.conn = conn; }

    public List<String[]> searchMedicines(List<String> medicineNames, BigDecimal userLat, BigDecimal userLon, BigDecimal maxDistKm) {
        List<String[]> results = new ArrayList<>();

        StringBuilder sql = new StringBuilder();
        sql.append("SELECT p.pharmacy_id, p.pharmacy_name, p.latitude, p.longitude, ");
        sql.append("SUM(m.price) AS total_price, COUNT(DISTINCT LOWER(m.medicine_name)) AS match_count ");
        sql.append("FROM pharmacies p ");
        sql.append("JOIN medicines m ON p.pharmacy_id = m.pharmacy_id ");
        sql.append("WHERE p.approval_status = 'approved' AND m.stock_quantity > 0 AND LOWER(m.medicine_name) IN (");
        for (int i = 0; i < medicineNames.size(); i++) {
            sql.append(i == 0 ? "?" : ",?");
        }
        sql.append(") GROUP BY p.pharmacy_id, p.pharmacy_name, p.latitude, p.longitude ");
        sql.append("HAVING COUNT(DISTINCT LOWER(m.medicine_name)) = ?");

        try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < medicineNames.size(); i++) {
                ps.setString(i + 1, medicineNames.get(i).toLowerCase());
            }
            ps.setInt(medicineNames.size() + 1, medicineNames.size());

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                BigDecimal pharmLat = rs.getBigDecimal("latitude");
                BigDecimal pharmLon = rs.getBigDecimal("longitude");
                BigDecimal totalPrice = rs.getBigDecimal("total_price");

                String distanceStr = "N/A";
                if (userLat != null && userLon != null && pharmLat != null && pharmLon != null) {
                    double distance = calculateDistance(userLat, userLon, pharmLat, pharmLon);
                    distanceStr = String.format("%.2f km", distance);
                    if (maxDistKm != null && distance > maxDistKm.doubleValue()) continue;
                }

                results.add(new String[]{
                    String.valueOf(rs.getInt("pharmacy_id")),
                    rs.getString("pharmacy_name"),
                    "Rs." + totalPrice,
                    distanceStr
                });
            }
        } catch (SQLException e) { e.printStackTrace(); }

        return results;
    }

    private double calculateDistance(BigDecimal lat1, BigDecimal lon1, BigDecimal lat2, BigDecimal lon2) {
        double earthRadius = 6371;
        double dLat = Math.toRadians(lat2.doubleValue() - lat1.doubleValue());
        double dLon = Math.toRadians(lon2.doubleValue() - lon1.doubleValue());
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(Math.toRadians(lat1.doubleValue()))
                 * Math.cos(Math.toRadians(lat2.doubleValue()))
                 * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return earthRadius * c;
    }
}
