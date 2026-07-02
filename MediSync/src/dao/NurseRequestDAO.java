package dao;

import java.util.List;
import model.NurseRequest;

public interface NurseRequestDAO {
    void addNurseRequest(NurseRequest request);
    NurseRequest getNurseRequestById(int requestId);
    List<NurseRequest> getRequestsByNurseId(int nurseId);
    List<NurseRequest> getRequestsByPatientId(int patientId);
    void updateNurseRequest(NurseRequest request);
    void deleteNurseRequest(int requestId);
}
