package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.Nurse;

public interface NurseDAO {
    void addNurse(Nurse nurse);
    Nurse getNurseById(int nurseId);
    List<Nurse> getAllNurses();
    void updateNurse(Nurse nurse);
    void deleteNurse(int nurseId);
}
