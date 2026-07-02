package com.pharmacy.aggregator.test;

import java.sql.Connection;
import java.sql.Date;
import java.math.BigDecimal;
import com.pharmacy.aggregator.util.DBConnection;
import com.pharmacy.aggregator.model.*;
import com.pharmacy.aggregator.dao.*;
import com.pharmacy.aggregator.dao.impl.*;

public class PharmacyTest {

    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("Connected to healthdb!");

            // --- Test MedicineCategoryDAO ---
            MedicineCategoryDAO catDAO = new MedicineCategoryDAOImpl(conn);
            System.out.println("\n--- All Medicine Categories ---");
            for (MedicineCategory c : catDAO.getAllCategories()) {
                System.out.println(c.getCategoryId() + " - " + c.getCategoryName());
            }

            // --- Test PharmacyDAO ---
            PharmacyDAO pharmDAO = new PharmacyDAOImpl(conn);
            Pharmacy ph = new Pharmacy();
            ph.setOwnerId(1);
            ph.setPharmacyName("HealthPlus Pharmacy");
            ph.setLicenseNumber("LIC-001");
            ph.setAddress("45 MG Road");
            ph.setCity("Kolkata");
            ph.setState("West Bengal");
            ph.setPincode("700001");
            ph.setPhone("9876543210");
            ph.setLatitude(new BigDecimal("22.5726"));
            ph.setLongitude(new BigDecimal("88.3639"));
            ph.setApprovalStatus("pending");
            pharmDAO.addPharmacy(ph);
            System.out.println("\n--- All Pharmacies ---");
            for (Pharmacy p : pharmDAO.getAllPharmacies()) {
                System.out.println(p.getPharmacyId() + " - " + p.getPharmacyName() + " - " + p.getApprovalStatus());
            }

            // --- Test MedicineDAO ---
            MedicineDAO medDAO = new MedicineDAOImpl(conn);
            Medicine med = new Medicine();
            med.setPharmacyId(1);
            med.setCategoryId(1);
            med.setMedicineName("Paracetamol 500mg");
            med.setManufacturer("Cipla");
            med.setPrice(new BigDecimal("25.50"));
            med.setStockQuantity(100);
            med.setExpiryDate(Date.valueOf("2027-12-31"));
            med.setDescription("Fever and pain relief");
            medDAO.addMedicine(med);
            System.out.println("\n--- All Medicines ---");
            for (Medicine m : medDAO.getAllMedicines()) {
                System.out.println(m.getMedicineId() + " - " + m.getMedicineName() + " - Rs." + m.getPrice() + " - Stock: " + m.getStockQuantity());
            }

            // --- Test Update Medicine (Stock Update) ---
            Medicine existingMed = medDAO.getMedicineById(1);
            if (existingMed != null) {
                existingMed.setStockQuantity(150);
                existingMed.setPrice(new BigDecimal("30.00"));
                medDAO.updateMedicine(existingMed);
                System.out.println("\n--- After Stock Update ---");
                Medicine updated = medDAO.getMedicineById(1);
                System.out.println(updated.getMedicineName() + " - Rs." + updated.getPrice() + " - Stock: " + updated.getStockQuantity());
            }

            // --- Test InventoryLogDAO ---
            InventoryLogDAO logDAO = new InventoryLogDAOImpl(conn);
            InventoryLog log = new InventoryLog();
            log.setMedicineId(1);
            log.setPharmacyId(1);
            log.setActionType("add");
            log.setQuantityChange(100);
            log.setStockAfter(100);
            logDAO.addInventoryLog(log);
            System.out.println("\n--- Inventory Logs for Pharmacy 1 ---");
            for (InventoryLog l : logDAO.getLogsByPharmacyId(1)) {
                System.out.println(l.getLogId() + " - Action: " + l.getActionType() + " - Qty: " + l.getQuantityChange());
            }

            conn.close();
            System.out.println("\nConnection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
