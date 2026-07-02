package com.pharmacy.aggregator.test;

import java.sql.Connection;
import com.pharmacy.aggregator.util.DBConnection;
import com.pharmacy.aggregator.model.Notification;
import com.pharmacy.aggregator.dao.NotificationDAO;
import com.pharmacy.aggregator.dao.impl.NotificationDAOImpl;

public class NotificationTest {

    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            System.out.println("Connected to healthdb!");

            NotificationDAO notifDAO = new NotificationDAOImpl(conn);

            // Add notification
            Notification n = new Notification();
            n.setUserId(1);
            n.setTitle("Pharmacy Approved");
            n.setMessage("Your pharmacy HealthPlus has been approved by admin.");
            n.setNotificationType("approval");
            n.setRead(false);
            notifDAO.addNotification(n);

            // Get notifications for user
            System.out.println("\n--- Notifications for User 1 ---");
            for (Notification notif : notifDAO.getNotificationsByUserId(1)) {
                System.out.println(notif.getNotificationId() + " - [" + notif.getNotificationType() + "] " + notif.getTitle() + " - Read: " + notif.isRead());
            }

            conn.close();
            System.out.println("\nConnection closed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
