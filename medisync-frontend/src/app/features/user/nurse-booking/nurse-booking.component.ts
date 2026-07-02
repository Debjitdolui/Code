import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { NurseApiService } from '../../../core/services/nurse.service';
import { NurseRequestService } from '../../../core/services/nurse-request.service';
import { ReviewService } from '../../../core/services/review.service';
import { Nurse, NurseService } from '../../../core/models';

@Component({
  selector: 'app-nurse-booking',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './nurse-booking.component.html',
  styleUrl: './nurse-booking.component.scss'
})
export class NurseBookingComponent implements OnInit {
  services: NurseService[] = [];
  nurses: Nurse[] = [];
  selectedService: NurseService | null = null;
  showBookingModal = false;
  selectedNurse: Nurse | null = null;

  // Booking form
  bookingAddress = '';
  bookingHealthIssue = '';
  bookingDate = '';
  bookingTime = '';
  isBooking = false;
  bookingSuccess = false;

  constructor(
    private nurseService: NurseApiService,
    private nurseRequestService: NurseRequestService,
    private reviewService: ReviewService
  ) {}

  ngOnInit(): void {
    this.nurseService.getServices().subscribe(s => this.services = s);
    this.nurseService.getAvailableNurses().subscribe(n => this.nurses = n);
  }

  selectService(service: NurseService): void {
    this.selectedService = service;
  }

  getNurseRating(nurseId: number): { average: number; total: number } {
    return this.reviewService.getNurseRating(nurseId);
  }

  openBooking(nurse: Nurse): void {
    this.selectedNurse = nurse;
    this.showBookingModal = true;
    this.bookingSuccess = false;
  }

  closeBooking(): void {
    this.showBookingModal = false;
    this.selectedNurse = null;
    this.bookingAddress = '';
    this.bookingHealthIssue = '';
    this.bookingDate = '';
    this.bookingTime = '';
  }

  confirmBooking(): void {
    if (!this.selectedNurse || !this.bookingAddress || !this.bookingDate) return;
    this.isBooking = true;

    this.nurseRequestService.createRequest({
      nurseId: this.selectedNurse.nurseId,
      serviceId: this.selectedService?.serviceId || 1,
      address: this.bookingAddress,
      healthIssue: this.bookingHealthIssue,
      requestDate: this.bookingDate,
      preferredTime: this.bookingTime
    }).subscribe({
      next: () => {
        this.isBooking = false;
        this.bookingSuccess = true;
      },
      error: () => {
        this.isBooking = false;
      }
    });
  }

  getServiceIcon(index: number): string {
    const icons = ['ti-vaccine', 'ti-droplet', 'ti-home-heart'];
    return icons[index] || 'ti-heartbeat';
  }
}
