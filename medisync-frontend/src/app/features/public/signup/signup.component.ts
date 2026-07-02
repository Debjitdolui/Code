import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-signup',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './signup.component.html',
  styleUrl: './signup.component.scss'
})
export class SignupComponent {
  // Common fields
  fullName = '';
  email = '';
  phone = '';
  password = '';
  confirmPassword = '';
  selectedRole: 'user' | 'pharmacy' | 'nurse' = 'user';
  agreeTerms = false;

  // Pharmacy extra fields
  pharmacyName = '';
  licenseNumber = '';
  address = '';
  city = '';
  state = '';
  pincode = '';

  // Nurse extra fields
  qualification = '';
  nurseLicense = '';
  specialization = '';

  showPassword = false;
  isLoading = false;
  errorMessage = '';
  successMessage = '';

  constructor(private authService: AuthService, private router: Router) {}

  onSubmit(): void {
    this.errorMessage = '';
    this.successMessage = '';

    // Validation
    if (!this.fullName || !this.email || !this.password || !this.confirmPassword) {
      this.errorMessage = 'Please fill in all required fields';
      return;
    }
    if (this.password !== this.confirmPassword) {
      this.errorMessage = 'Passwords do not match';
      return;
    }
    if (this.password.length < 6) {
      this.errorMessage = 'Password must be at least 6 characters';
      return;
    }
    if (!this.agreeTerms) {
      this.errorMessage = 'Please agree to the Terms of Use';
      return;
    }

    this.isLoading = true;

    switch (this.selectedRole) {
      case 'user':
        this.authService.registerUser({
          username: this.fullName,
          email: this.email,
          password: this.password,
          phone: this.phone
        }).subscribe({
          next: () => {
            this.isLoading = false;
            this.router.navigate(['/user/dashboard']);
          },
          error: (err) => {
            this.isLoading = false;
            this.errorMessage = err?.error?.error || 'Registration failed';
          }
        });
        break;

      case 'pharmacy':
        this.authService.registerPharmacy({
          ownerName: this.fullName,
          email: this.email,
          password: this.password,
          pharmacyName: this.pharmacyName,
          licenseNumber: this.licenseNumber,
          address: this.address,
          city: this.city,
          state: this.state,
          pincode: this.pincode,
          phone: this.phone
        }).subscribe({
          next: () => {
            this.isLoading = false;
            this.successMessage = 'Pharmacy registration submitted! Awaiting admin approval.';
          },
          error: (err) => {
            this.isLoading = false;
            this.errorMessage = err?.error?.error || 'Registration failed';
          }
        });
        break;

      case 'nurse':
        this.authService.registerNurse({
          fullName: this.fullName,
          email: this.email,
          password: this.password,
          phone: this.phone,
          qualification: this.qualification,
          licenseNumber: this.nurseLicense,
          specialization: this.specialization
        }).subscribe({
          next: () => {
            this.isLoading = false;
            this.successMessage = 'Nurse registration submitted! Awaiting admin approval.';
          },
          error: (err) => {
            this.isLoading = false;
            this.errorMessage = err?.error?.error || 'Registration failed';
          }
        });
        break;
    }
  }
}
