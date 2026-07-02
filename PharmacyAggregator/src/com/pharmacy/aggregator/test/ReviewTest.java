package com.pharmacy.aggregator.test;

import java.sql.Connection;
import com.pharmacy.aggregator.util.DBConnection;
import com.pharmacy.aggregator.model.*;
import com.pharmacy.aggregator.dao.*;
import com.pharmacy.aggregator.dao.impl.*;

public class ReviewTest {

    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("Connected to healthdb!");

            // --- Test PharmacyReviewDAO ---
            PharmacyReviewDAO pharmReviewDAO = new PharmacyReviewDAOImpl(conn);
            PharmacyReview pr = new PharmacyReview();
            pr.setUserId(1);
            pr.setPharmacyId(1);
            pr.setRating(5);
            pr.setReviewText("Excellent pharmacy, had all medicines in stock!");
            pharmReviewDAO.addPharmacyReview(pr);
            System.out.println("\n--- Reviews for Pharmacy 1 ---");
            for (PharmacyReview r : pharmReviewDAO.getReviewsByPharmacyId(1)) {
                System.out.println(r.getReviewId() + " - Rating: " + r.getRating() + " - " + r.getReviewText());
            }

            // --- Test NurseReviewDAO ---
            NurseReviewDAO nurseReviewDAO = new NurseReviewDAOImpl(conn);
            NurseReview nr = new NurseReview();
            nr.setUserId(1);
            nr.setNurseId(1);
            nr.setRequestId(1);
            nr.setRating(4);
            nr.setReviewText("Very professional and caring nurse.");
            nurseReviewDAO.addNurseReview(nr);
            System.out.println("\n--- Reviews for Nurse 1 ---");
            for (NurseReview r : nurseReviewDAO.getReviewsByNurseId(1)) {
                System.out.println(r.getReviewId() + " - Rating: " + r.getRating() + " - " + r.getReviewText());
            }

            conn.close();
            System.out.println("\nConnection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
