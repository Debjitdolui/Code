package com.pharmacy.aggregator.model;

public class PrescriptionSearchItem {
    private int itemId;
    private int searchId;
    private String medicineName;

    public PrescriptionSearchItem() {}

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public int getSearchId() { return searchId; }
    public void setSearchId(int searchId) { this.searchId = searchId; }

    public String getMedicineName() { return medicineName; }
    public void setMedicineName(String medicineName) { this.medicineName = medicineName; }
}
