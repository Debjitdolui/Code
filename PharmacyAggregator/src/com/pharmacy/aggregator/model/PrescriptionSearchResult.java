package com.pharmacy.aggregator.model;

import java.math.BigDecimal;

public class PrescriptionSearchResult {
    private int resultId;
    private int searchId;
    private int pharmacyId;
    private BigDecimal totalPrice;
    private BigDecimal distanceKm;
    private boolean hasAllMedicines;

    public PrescriptionSearchResult() {}

    public int getResultId() { return resultId; }
    public void setResultId(int resultId) { this.resultId = resultId; }

    public int getSearchId() { return searchId; }
    public void setSearchId(int searchId) { this.searchId = searchId; }

    public int getPharmacyId() { return pharmacyId; }
    public void setPharmacyId(int pharmacyId) { this.pharmacyId = pharmacyId; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public BigDecimal getDistanceKm() { return distanceKm; }
    public void setDistanceKm(BigDecimal distanceKm) { this.distanceKm = distanceKm; }

    public boolean isHasAllMedicines() { return hasAllMedicines; }
    public void setHasAllMedicines(boolean hasAllMedicines) { this.hasAllMedicines = hasAllMedicines; }
}
