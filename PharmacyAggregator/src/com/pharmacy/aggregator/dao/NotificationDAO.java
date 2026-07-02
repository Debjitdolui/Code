package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.Notification;

public interface NotificationDAO {
    void addNotification(Notification notification);
    Notification getNotificationById(int notificationId);
    List<Notification> getNotificationsByUserId(int userId);
    void updateNotification(Notification notification);
    void deleteNotification(int notificationId);
}
