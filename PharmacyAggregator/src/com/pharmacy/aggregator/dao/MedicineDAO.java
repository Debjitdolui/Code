package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.Medicine;

public interface MedicineDAO {
    void addMedicine(Medicine medicine);
    Medicine getMedicineById(int medicineId);
    List<Medicine> getAllMedicines();
    List<Medicine> getMedicinesByPharmacyId(int pharmacyId);
    void updateMedicine(Medicine medicine);
    void deleteMedicine(int medicineId);
}
