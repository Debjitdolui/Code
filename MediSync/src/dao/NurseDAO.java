package dao;

import java.util.List;
import model.Nurse;

public interface NurseDAO {
    void addNurse(Nurse nurse);
    Nurse getNurseById(int nurseId);
    Nurse login(String email, String passwordHash);
    List<Nurse> getAllNurses();
    void updateNurse(Nurse nurse);
    void deleteNurse(int nurseId);
}
