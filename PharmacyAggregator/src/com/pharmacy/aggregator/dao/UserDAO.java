package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.User;

public interface UserDAO {
    void addUser(User user);
    User getUserById(int userId);
    List<User> getAllUsers();
    void updateUser(User user);
    void deleteUser(int userId);
}
