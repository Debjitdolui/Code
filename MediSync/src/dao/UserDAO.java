package dao;

import java.util.List;
import model.User;

public interface UserDAO {
    void addUser(User user);
    User getUserById(int userId);
    User login(String email, String passwordHash);
    List<User> getAllUsers();
    void updateUser(User user);
    void deleteUser(int userId);
}
