package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.PrescriptionSearchResult;

public interface PrescriptionSearchResultDAO {
    void addSearchResult(PrescriptionSearchResult result);
    List<PrescriptionSearchResult> getResultsBySearchId(int searchId);
    void deleteSearchResult(int resultId);
}
