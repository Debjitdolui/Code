package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.PrescriptionSearch;

public interface PrescriptionSearchDAO {
    void addPrescriptionSearch(PrescriptionSearch search);
    PrescriptionSearch getPrescriptionSearchById(int searchId);
    List<PrescriptionSearch> getSearchesByUserId(int userId);
    void deletePrescriptionSearch(int searchId);
}
