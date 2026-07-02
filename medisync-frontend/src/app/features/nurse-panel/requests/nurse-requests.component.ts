import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { NurseRequestService } from '../../../core/services/nurse-request.service';
import { NurseRequest } from '../../../core/models';

@Component({
  selector: 'app-nurse-requests',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './nurse-requests.component.html',
  styleUrl: './nurse-requests.component.scss'
})
export class NurseRequestsComponent implements OnInit {
  allRequests: NurseRequest[] = [];
  filteredRequests: NurseRequest[] = [];
  activeTab = 'all';

  pendingCount = 0;
  acceptedCount = 0;
  completedCount = 0;
  cancelledCount = 0;

  constructor(private nurseRequestService: NurseRequestService) {}

  ngOnInit(): void {
    this.loadRequests();
  }

  private loadRequests(): void {
    this.nurseRequestService.getNurseRequests().subscribe(requests => {
      this.allRequests = requests;
      this.computeCounts();
      this.applyFilter();
    });
  }

  private computeCounts(): void {
    this.pendingCount = this.allRequests.filter(r => r.requestStatus === 'pending').length;
    this.acceptedCount = this.allRequests.filter(r => r.requestStatus === 'accepted').length;
    this.completedCount = this.allRequests.filter(r => r.requestStatus === 'completed').length;
    this.cancelledCount = this.allRequests.filter(r => r.requestStatus === 'cancelled').length;
  }

  setTab(tab: string): void {
    this.activeTab = tab;
    this.applyFilter();
  }

  private applyFilter(): void {
    if (this.activeTab === 'all') {
      this.filteredRequests = [...this.allRequests];
    } else {
      this.filteredRequests = this.allRequests.filter(r => r.requestStatus === this.activeTab);
    }
  }

  updateStatus(request: NurseRequest, status: string): void {
    this.nurseRequestService.updateRequestStatus(request.requestId, status).subscribe(() => {
      this.loadRequests();
    });
  }

  formatStatus(status: string): string {
    switch (status) {
      case 'in_progress': return 'In Progress';
      case 'pending': return 'Pending';
      case 'accepted': return 'Accepted';
      case 'completed': return 'Completed';
      case 'cancelled': return 'Cancelled';
      default: return status;
    }
  }

  getEmptyMessage(): string {
    switch (this.activeTab) {
      case 'pending': return 'No pending requests at the moment.';
      case 'accepted': return 'No active requests currently.';
      case 'completed': return 'No completed requests yet.';
      case 'cancelled': return 'No cancelled requests.';
      default: return 'You haven\'t received any requests yet.';
    }
  }
}
