package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.Role;

public interface RoleDAO {
    void addRole(Role role);
    Role getRoleById(int roleId);
    List<Role> getAllRoles();
    void updateRole(Role role);
    void deleteRole(int roleId);
}
