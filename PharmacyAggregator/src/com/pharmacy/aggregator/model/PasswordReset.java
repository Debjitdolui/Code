package com.pharmacy.aggregator.model;

import java.sql.Timestamp;

public class PasswordReset {
    private int resetId;
    private int userId;
    private String otpCode;
    private Timestamp expiresAt;
    private boolean isUsed;
    private Timestamp createdAt;

    public PasswordReset() {}

    public int getResetId() { return resetId; }
    public void setResetId(int resetId) { this.resetId = resetId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getOtpCode() { return otpCode; }
    public void setOtpCode(String otpCode) { this.otpCode = otpCode; }

    public Timestamp getExpiresAt() { return expiresAt; }
    public void setExpiresAt(Timestamp expiresAt) { this.expiresAt = expiresAt; }

    public boolean isUsed() { return isUsed; }
    public void setUsed(boolean isUsed) { this.isUsed = isUsed; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
