package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.PrescriptionSearchItem;

public interface PrescriptionSearchItemDAO {
    void addSearchItem(PrescriptionSearchItem item);
    List<PrescriptionSearchItem> getItemsBySearchId(int searchId);
    void deleteSearchItem(int itemId);
}
