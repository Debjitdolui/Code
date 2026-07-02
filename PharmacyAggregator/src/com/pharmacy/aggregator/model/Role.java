package com.pharmacy.aggregator.model;

import java.sql.Timestamp;

public class Role {
    private int roleId;
    private String roleName;
    private Timestamp createdAt;

    public Role() {}

    public int getRoleId() { return roleId; }
    public void setRoleId(int roleId) { this.roleId = roleId; }

    public String getRoleName() { return roleName; }
    public void setRoleName(String roleName) { this.roleName = roleName; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
