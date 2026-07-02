package com.pharmacy.aggregator.test;

import java.sql.Connection;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import com.pharmacy.aggregator.util.DBConnection;
import com.pharmacy.aggregator.model.*;
import com.pharmacy.aggregator.dao.*;
import com.pharmacy.aggregator.dao.impl.*;

public class PrescriptionSearchTest {

    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("Connected to healthdb!");

            // --- Step 1: Save the search ---
            PrescriptionSearchDAO searchDAO = new PrescriptionSearchDAOImpl(conn);
            PrescriptionSearch ps = new PrescriptionSearch();
            ps.setUserId(1);
            ps.setUserLatitude(new BigDecimal("22.5726"));
            ps.setUserLongitude(new BigDecimal("88.3639"));
            ps.setMaxDistanceKm(new BigDecimal("10.00"));
            searchDAO.addPrescriptionSearch(ps);

            // --- Step 2: Save which medicines are needed ---
            PrescriptionSearchItemDAO itemDAO = new PrescriptionSearchItemDAOImpl(conn);
            PrescriptionSearchItem item1 = new PrescriptionSearchItem();
            item1.setSearchId(1);
            item1.setMedicineName("Paracetamol 500mg");
            itemDAO.addSearchItem(item1);

            PrescriptionSearchItem item2 = new PrescriptionSearchItem();
            item2.setSearchId(1);
            item2.setMedicineName("Amoxicillin 250mg");
            itemDAO.addSearchItem(item2);

            // --- Step 3: RUN THE ACTUAL COMPARISON LOGIC ---
            PrescriptionSearchService searchService = new PrescriptionSearchService(conn);

            List<String> medicines = Arrays.asList("Paracetamol 500mg", "Amoxicillin 250mg");
            BigDecimal userLat = new BigDecimal("22.5726");
            BigDecimal userLon = new BigDecimal("88.3639");
            BigDecimal maxDist = new BigDecimal("10.00");

            List<PrescriptionSearchResult> results = searchService.findPharmaciesWithAllMedicines(1, medicines, userLat, userLon, maxDist);

            // --- Step 4: Show results ---
            System.out.println("\n--- PHARMACIES WITH ALL MEDICINES ---");
            for (PrescriptionSearchResult r : results) {
                if (r.isHasAllMedicines()) {
                    System.out.println("✅ Pharmacy " + r.getPharmacyId()
                        + " - Total: Rs." + r.getTotalPrice()
                        + " - Distance: " + r.getDistanceKm() + " km");
                }
            }

            System.out.println("\n--- PHARMACIES MISSING SOME MEDICINES ---");
            for (PrescriptionSearchResult r : results) {
                if (!r.isHasAllMedicines()) {
                    System.out.println("❌ Pharmacy " + r.getPharmacyId()
                        + " - Has medicines worth: Rs." + r.getTotalPrice()
                        + " - Distance: " + r.getDistanceKm() + " km");
                }
            }

            conn.close();
            System.out.println("\nConnection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
