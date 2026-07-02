import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-user-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.scss'
})
export class DashboardComponent implements OnInit {
  userName = '';
  searchQuery = '';

  quickActions = [
    { title: 'Search Medicine', subtitle: 'Find medicines near you', icon: 'ti-search', color: '#1a73e8', route: '/user/medicine-search' },
    { title: 'Nurse Booking', subtitle: 'Book verified nurses at home', icon: 'ti-nurse', color: '#16a34a', route: '/user/nurse-booking' },
    { title: 'Feedback / Rating', subtitle: 'Rate medicine or pharmacy', icon: 'ti-star', color: '#d97706', route: '/user/feedback' },
    { title: 'Help & Support', subtitle: 'Get help and information', icon: 'ti-headset', color: '#6366f1', route: '/user/support' }
  ];

  constructor(private authService: AuthService, private router: Router) {}

  ngOnInit(): void {
    this.userName = this.authService.getUserName() || 'User';
  }

  onSearch(): void {
    if (this.searchQuery.trim()) {
      this.router.navigate(['/user/medicine-search'], { queryParams: { q: this.searchQuery } });
    }
  }
}
