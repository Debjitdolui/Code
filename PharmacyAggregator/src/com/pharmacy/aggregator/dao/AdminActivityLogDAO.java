package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.AdminActivityLog;

public interface AdminActivityLogDAO {
    void addAdminActivityLog(AdminActivityLog log);
    AdminActivityLog getAdminActivityLogById(int logId);
    List<AdminActivityLog> getLogsByAdminId(int adminId);
    List<AdminActivityLog> getAllLogs();
    void deleteAdminActivityLog(int logId);
}
