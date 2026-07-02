package dao;

import java.util.List;
import model.NurseReview;

public interface NurseReviewDAO {
    void addNurseReview(NurseReview review);
    NurseReview getNurseReviewById(int reviewId);
    List<NurseReview> getReviewsByNurseId(int nurseId);
    List<NurseReview> getReviewsByUserId(int userId);
    void updateNurseReview(NurseReview review);
    void deleteNurseReview(int reviewId);
}
