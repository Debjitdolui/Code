package com.pharmacy.aggregator.dao.impl;

import java.sql.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import com.pharmacy.aggregator.model.PrescriptionSearchResult;

public class PrescriptionSearchService {
    private Connection conn;

    public PrescriptionSearchService(Connection conn) {
        this.conn = conn;
    }

    /**
     * THE MAIN LOGIC:
     * Takes a list of medicine names → checks every pharmacy →
     * returns which pharmacies have ALL of them in stock
     */
    public List<PrescriptionSearchResult> findPharmaciesWithAllMedicines(int searchId, List<String> medicineNames, BigDecimal userLat, BigDecimal userLon, BigDecimal maxDistKm) {
        List<PrescriptionSearchResult> results = new ArrayList<>();

        // Step 1: Get all pharmacies
        String pharmacySql = "SELECT pharmacy_id, pharmacy_name, latitude, longitude FROM pharmacies WHERE approval_status = 'approved'";

        try (Statement st = conn.createStatement(); ResultSet pharmacies = st.executeQuery(pharmacySql)) {

            while (pharmacies.next()) {
                int pharmacyId = pharmacies.getInt("pharmacy_id");
                BigDecimal pharmLat = pharmacies.getBigDecimal("latitude");
                BigDecimal pharmLon = pharmacies.getBigDecimal("longitude");

                // Step 2: Calculate distance
                double distance = calculateDistance(userLat, userLon, pharmLat, pharmLon);
                if (distance > maxDistKm.doubleValue()) {
                    continue; // too far, skip this pharmacy
                }

                // Step 3: Check how many of the needed medicines this pharmacy has
                int foundCount = 0;
                BigDecimal totalPrice = BigDecimal.ZERO;

                for (String medicineName : medicineNames) {
                    String medSql = "SELECT price, stock_quantity FROM medicines WHERE pharmacy_id = ? AND LOWER(medicine_name) = LOWER(?) AND stock_quantity > 0";
                    try (PreparedStatement ps = conn.prepareStatement(medSql)) {
                        ps.setInt(1, pharmacyId);
                        ps.setString(2, medicineName);
                        ResultSet medRs = ps.executeQuery();
                        if (medRs.next()) {
                            foundCount++;
                            totalPrice = totalPrice.add(medRs.getBigDecimal("price"));
                        }
                    }
                }

                // Step 4: Save result
                boolean hasAll = (foundCount == medicineNames.size());

                PrescriptionSearchResult result = new PrescriptionSearchResult();
                result.setSearchId(searchId);
                result.setPharmacyId(pharmacyId);
                result.setTotalPrice(totalPrice);
                result.setDistanceKm(new BigDecimal(String.format("%.2f", distance)));
                result.setHasAllMedicines(hasAll);
                results.add(result);

                // Step 5: Also save to database
                String insertSql = "INSERT INTO prescription_search_results (search_id, pharmacy_id, total_price, distance_km, has_all_medicines) VALUES (?, ?, ?, ?, ?)";
                try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                    ps.setInt(1, searchId);
                    ps.setInt(2, pharmacyId);
                    ps.setBigDecimal(3, totalPrice);
                    ps.setBigDecimal(4, new BigDecimal(String.format("%.2f", distance)));
                    ps.setBoolean(5, hasAll);
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }

        return results;
    }

    // Simple distance formula (approximate km between two lat/lon points)
    private double calculateDistance(BigDecimal lat1, BigDecimal lon1, BigDecimal lat2, BigDecimal lon2) {
        double earthRadius = 6371; // km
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
