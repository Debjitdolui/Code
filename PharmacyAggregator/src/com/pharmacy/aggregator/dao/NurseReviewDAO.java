package com.pharmacy.aggregator.dao;

import java.util.List;
import com.pharmacy.aggregator.model.NurseReview;

public interface NurseReviewDAO {
    void addNurseReview(NurseReview review);
    NurseReview getNurseReviewById(int reviewId);
    List<NurseReview> getReviewsByNurseId(int nurseId);
    List<NurseReview> getReviewsByUserId(int userId);
    void updateNurseReview(NurseReview review);
    void deleteNurseReview(int reviewId);
}
