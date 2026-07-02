package dao;

import java.util.List;
import model.NurseService;

public interface NurseServiceDAO {
    void addNurseService(NurseService service);
    NurseService getNurseServiceById(int serviceId);
    List<NurseService> getAllNurseServices();
    void updateNurseService(NurseService service);
    void deleteNurseService(int serviceId);
}
