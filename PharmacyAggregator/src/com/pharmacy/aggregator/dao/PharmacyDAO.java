package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.Pharmacy;

public interface PharmacyDAO {
    void addPharmacy(Pharmacy pharmacy);
    Pharmacy getPharmacyById(int pharmacyId);
    List<Pharmacy> getAllPharmacies();
    List<Pharmacy> getPharmaciesByOwnerId(int ownerId);
    void updatePharmacy(Pharmacy pharmacy);
    void deletePharmacy(int pharmacyId);
}
