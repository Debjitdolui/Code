package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.MedicineCategory;

public interface MedicineCategoryDAO {
    void addCategory(MedicineCategory category);
    MedicineCategory getCategoryById(int categoryId);
    List<MedicineCategory> getAllCategories();
    void updateCategory(MedicineCategory category);
    void deleteCategory(int categoryId);
}
