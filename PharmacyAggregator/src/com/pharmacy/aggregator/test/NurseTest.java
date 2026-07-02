package com.pharmacy.aggregator.test;

import java.sql.Connection;
import java.sql.Date;
import com.pharmacy.aggregator.util.DBConnection;
import com.pharmacy.aggregator.model.*;
import com.pharmacy.aggregator.dao.*;
import com.pharmacy.aggregator.dao.impl.*;

public class NurseTest {

    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("Connected to healthdb!");

            // --- Test NurseServiceDAO ---
            NurseServiceDAO serviceDAO = new NurseServiceDAOImpl(conn);
            System.out.println("\n--- All Nurse Services ---");
            for (NurseService s : serviceDAO.getAllNurseServices()) {
                System.out.println(s.getServiceId() + " - " + s.getServiceName() + " - Rs." + s.getBasePrice());
            }

            // --- Test NurseDAO ---
            NurseDAO nurseDAO = new NurseDAOImpl(conn);
            Nurse nurse = new Nurse();
            nurse.setUserId(1);
            nurse.setFullName("Priya Sharma");
            nurse.setQualification("B.Sc Nursing");
            nurse.setLicenseNumber("NUR-001");
            nurse.setSpecialization("Home Care");
            nurse.setAvailabilityStatus("online");
            nurse.setApprovalStatus("pending");
            nurseDAO.addNurse(nurse);
            System.out.println("\n--- All Nurses ---");
            for (Nurse n : nurseDAO.getAllNurses()) {
                System.out.println(n.getNurseId() + " - " + n.getFullName() + " - " + n.getApprovalStatus());
            }

            // --- Test NurseRequestDAO ---
            NurseRequestDAO reqDAO = new NurseRequestDAOImpl(conn);
            NurseRequest req = new NurseRequest();
            req.setPatientId(1);
            req.setNurseId(1);
            req.setServiceId(1);
            req.setAddress("123 Park Street, Kolkata");
            req.setHealthIssue("Needs daily injection");
            req.setRequestDate(Date.valueOf("2026-06-20"));
            req.setPreferredTime("10:00 AM");
            req.setRequestStatus("pending");
            reqDAO.addNurseRequest(req);
            System.out.println("\n--- Requests for Nurse 1 ---");
            for (NurseRequest r : reqDAO.getRequestsByNurseId(1)) {
                System.out.println(r.getRequestId() + " - Patient: " + r.getPatientId() + " - Status: " + r.getRequestStatus());
            }

            conn.close();
            System.out.println("\nConnection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
