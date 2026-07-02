package com.pharmacy.aggregator.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

public class PrescriptionSearch {
    private int searchId;
    private int userId;
    private BigDecimal userLatitude;
    private BigDecimal userLongitude;
    private BigDecimal maxDistanceKm;
    private Timestamp searchedAt;

    public PrescriptionSearch() {}

    public int getSearchId() { return searchId; }
    public void setSearchId(int searchId) { this.searchId = searchId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public BigDecimal getUserLatitude() { return userLatitude; }
    public void setUserLatitude(BigDecimal userLatitude) { this.userLatitude = userLatitude; }

    public BigDecimal getUserLongitude() { return userLongitude; }
    public void setUserLongitude(BigDecimal userLongitude) { this.userLongitude = userLongitude; }

    public BigDecimal getMaxDistanceKm() { return maxDistanceKm; }
    public void setMaxDistanceKm(BigDecimal maxDistanceKm) { this.maxDistanceKm = maxDistanceKm; }

    public Timestamp getSearchedAt() { return searchedAt; }
    public void setSearchedAt(Timestamp searchedAt) { this.searchedAt = searchedAt; }
}
