package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.NurseRequest;

public interface NurseRequestDAO {
    void addNurseRequest(NurseRequest request);
    NurseRequest getNurseRequestById(int requestId);
    List<NurseRequest> getRequestsByNurseId(int nurseId);
    List<NurseRequest> getRequestsByPatientId(int patientId);
    void updateNurseRequest(NurseRequest request);
    void deleteNurseRequest(int requestId);
}
