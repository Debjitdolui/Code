package dao;

import java.util.List;
import model.Pharmacy;

public interface PharmacyDAO {
    void addPharmacy(Pharmacy pharmacy);
    Pharmacy getPharmacyById(int pharmacyId);
    Pharmacy login(String email, String passwordHash);
    List<Pharmacy> getAllPharmacies();
    void updatePharmacy(Pharmacy pharmacy);
    void deletePharmacy(int pharmacyId);
}
