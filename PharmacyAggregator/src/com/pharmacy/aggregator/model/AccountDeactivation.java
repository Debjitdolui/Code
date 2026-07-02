package com.pharmacy.aggregator.model;

import java.sql.Timestamp;

public class AccountDeactivation {
    private int deactivationId;
    private int userId;
    private String reason;
    private Timestamp deactivatedAt;
    private Timestamp reactivatedAt;

    public AccountDeactivation() {}

    public int getDeactivationId() { return deactivationId; }
    public void setDeactivationId(int deactivationId) { this.deactivationId = deactivationId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public Timestamp getDeactivatedAt() { return deactivatedAt; }
    public void setDeactivatedAt(Timestamp deactivatedAt) { this.deactivatedAt = deactivatedAt; }

    public Timestamp getReactivatedAt() { return reactivatedAt; }
    public void setReactivatedAt(Timestamp reactivatedAt) { this.reactivatedAt = reactivatedAt; }
}
