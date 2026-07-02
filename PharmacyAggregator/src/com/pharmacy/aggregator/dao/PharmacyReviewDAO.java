package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.PharmacyReview;

public interface PharmacyReviewDAO {
    void addPharmacyReview(PharmacyReview review);
    PharmacyReview getPharmacyReviewById(int reviewId);
    List<PharmacyReview> getReviewsByPharmacyId(int pharmacyId);
    List<PharmacyReview> getReviewsByUserId(int userId);
    void updatePharmacyReview(PharmacyReview review);
    void deletePharmacyReview(int reviewId);
}
