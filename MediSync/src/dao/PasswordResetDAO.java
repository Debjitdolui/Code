package dao;

import java.util.List;
import model.PasswordReset;

public interface PasswordResetDAO {
    void addPasswordReset(PasswordReset reset);
    PasswordReset getPasswordResetById(int resetId);
    List<PasswordReset> getResetsByUserId(int userId);
    void updatePasswordReset(PasswordReset reset);
    void deletePasswordReset(int resetId);
}
