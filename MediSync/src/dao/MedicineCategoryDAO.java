package dao;

import java.util.List;
import model.MedicineCategory;

public interface MedicineCategoryDAO {
    void addCategory(MedicineCategory category);
    MedicineCategory getCategoryById(int categoryId);
    List<MedicineCategory> getAllCategories();
    void updateCategory(MedicineCategory category);
    void deleteCategory(int categoryId);
}
