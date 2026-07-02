import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="placeholder-page">
      <div class="placeholder-card">
        <div class="placeholder-icon">
          <i class="ti ti-dashboard"></i>
        </div>
        <h1>Admin Dashboard</h1>
        <p>This page will be built in Sprint 5</p>
        <span class="role-badge">Role: Admin</span>
      </div>
    </div>
  `,
  styles: [`
    .placeholder-page {
      display: flex;
      align-items: center;
      justify-content: center;
      min-height: 60vh;
    }
    .placeholder-card {
      text-align: center;
      padding: 48px;
      background: #ffffff;
      border-radius: 14px;
      border: 1px solid #e8eaf0;
      box-shadow: 0 1px 3px rgba(15,23,42,0.07);
    }
    .placeholder-icon {
      width: 64px;
      height: 64px;
      border-radius: 16px;
      background: #e8f0fe;
      color: #1a73e8;
      display: flex;
      align-items: center;
      justify-content: center;
      margin: 0 auto 16px;
      font-size: 28px;
    }
    h1 { font-size: 22px; font-weight: 700; color: #0f172a; margin-bottom: 8px; }
    p { font-size: 14px; color: #64748b; margin-bottom: 16px; }
    .role-badge {
      display: inline-block;
      padding: 4px 12px;
      background: #e8f0fe;
      color: #1a73e8;
      border-radius: 6px;
      font-size: 12px;
      font-weight: 600;
    }
  `]
})
export class AdminDashboardComponent {}
