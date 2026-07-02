package com.pharmacy.aggregator.test;

import java.sql.Connection;
import com.pharmacy.aggregator.util.DBConnection;
import com.pharmacy.aggregator.model.AdminActivityLog;
import com.pharmacy.aggregator.dao.AdminActivityLogDAO;
import com.pharmacy.aggregator.dao.impl.AdminActivityLogDAOImpl;

public class AdminTest {

    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("Connected to healthdb!");

            AdminActivityLogDAO logDAO = new AdminActivityLogDAOImpl(conn);

            // Add activity log
            AdminActivityLog log = new AdminActivityLog();
            log.setAdminId(1);
            log.setAction("APPROVE_PHARMACY");
            log.setEntityType("pharmacy");
            log.setEntityId(1);
            log.setDetails("Approved HealthPlus Pharmacy registration");
            logDAO.addAdminActivityLog(log);

            // Get all logs
            System.out.println("\n--- All Admin Activity Logs ---");
            for (AdminActivityLog l : logDAO.getAllLogs()) {
                System.out.println(l.getLogId() + " - Admin:" + l.getAdminId() + " - " + l.getAction() + " - " + l.getEntityType() + ":" + l.getEntityId());
            }

            conn.close();
            System.out.println("\nConnection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
