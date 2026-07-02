package com.medisync.controller;

import com.medisync.dto.NurseReviewRequest;
import com.medisync.dto.PharmacyReviewRequest;
import com.medisync.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping("/pharmacy")
    public ResponseEntity<?> addPharmacyReview(@RequestHeader("X-User-Email") String email, @Valid @RequestBody PharmacyReviewRequest req) {
        return ResponseEntity.ok(reviewService.addPharmacyReview(email, req));
    }

    @GetMapping("/pharmacy/{pharmacyId}")
    public ResponseEntity<?> getPharmacyReviews(@PathVariable Long pharmacyId) {
        return ResponseEntity.ok(reviewService.getPharmacyReviews(pharmacyId));
    }

    @PostMapping("/nurse")
    public ResponseEntity<?> addNurseReview(@RequestHeader("X-User-Email") String email, @Valid @RequestBody NurseReviewRequest req) {
        return ResponseEntity.ok(reviewService.addNurseReview(email, req));
    }

    @GetMapping("/nurse/{nurseId}")
    public ResponseEntity<?> getNurseReviews(@PathVariable Long nurseId) {
        return ResponseEntity.ok(reviewService.getNurseReviews(nurseId));
    }
}
