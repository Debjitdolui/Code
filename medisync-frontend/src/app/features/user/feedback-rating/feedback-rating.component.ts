import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { StarRatingComponent } from '../../../shared/components/star-rating/star-rating.component';
import { ReviewService } from '../../../core/services/review.service';
import { PharmacyService } from '../../../core/services/pharmacy.service';
import { Pharmacy, PharmacyReview } from '../../../core/models';
import { MOCK_PHARMACY_REVIEWS } from '../../../core/mock/mock-data';

@Component({
  selector: 'app-feedback-rating',
  standalone: true,
  imports: [CommonModule, FormsModule, StarRatingComponent],
  templateUrl: './feedback-rating.component.html',
  styleUrl: './feedback-rating.component.scss'
})
export class FeedbackRatingComponent implements OnInit {
  selectedType: 'platform' | 'pharmacy' | 'nurse' = 'platform';
  rating = 0;
  feedbackText = '';
  isSubmitting = false;
  submitted = false;
  pharmacies: Pharmacy[] = [];
  selectedPharmacyId: number | null = null;
  recentReviews: PharmacyReview[] = [];

  constructor(
    private reviewService: ReviewService,
    private pharmacyService: PharmacyService
  ) {}

  ngOnInit(): void {
    this.recentReviews = MOCK_PHARMACY_REVIEWS;
    this.pharmacyService.getApprovedPharmacies().subscribe(p => this.pharmacies = p);
  }

  selectType(type: 'platform' | 'pharmacy' | 'nurse'): void {
    this.selectedType = type;
    this.rating = 0;
    this.feedbackText = '';
    this.submitted = false;
  }

  onRatingChange(value: number): void {
    this.rating = value;
  }

  submitReview(): void {
    if (this.rating === 0) return;
    this.isSubmitting = true;

    if (this.selectedType === 'pharmacy' && this.selectedPharmacyId) {
      this.reviewService.addPharmacyReview({
        pharmacyId: this.selectedPharmacyId,
        rating: this.rating,
        reviewText: this.feedbackText
      }).subscribe(() => {
        this.isSubmitting = false;
        this.submitted = true;
      });
    } else {
      // Platform or Nurse (mock)
      setTimeout(() => {
        this.isSubmitting = false;
        this.submitted = true;
      }, 500);
    }
  }

  getTypeTitle(): string {
    switch (this.selectedType) {
      case 'platform': return 'Medisync';
      case 'pharmacy': return 'Pharmacy';
      case 'nurse': return 'Nurse Service';
    }
  }
}
