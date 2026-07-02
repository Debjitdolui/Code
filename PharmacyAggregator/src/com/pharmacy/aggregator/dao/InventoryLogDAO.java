package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.InventoryLog;

public interface InventoryLogDAO {
    void addInventoryLog(InventoryLog log);
    InventoryLog getInventoryLogById(int logId);
    List<InventoryLog> getLogsByPharmacyId(int pharmacyId);
    List<InventoryLog> getLogsByMedicineId(int medicineId);
    void deleteInventoryLog(int logId);
}
