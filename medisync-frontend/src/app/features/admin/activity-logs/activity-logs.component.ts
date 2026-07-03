import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminService } from '../../../core/services/admin.service';
import { AdminActivityLog } from '../../../core/models';

@Component({
  selector: 'app-activity-logs',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './activity-logs.component.html',
  styleUrl: './activity-logs.component.scss'
})
export class ActivityLogsComponent implements OnInit {
  logs: AdminActivityLog[] = [];
  actionFilter = 'all';

  constructor(private adminService: AdminService) {}

  ngOnInit(): void {
    this.adminService.getLogs().subscribe(data => { this.logs = data; });
  }

  get filteredLogs(): AdminActivityLog[] {
    if (this.actionFilter === 'all') return this.logs;
    return this.logs.filter(l => l.action === this.actionFilter);
  }

  getActionClass(action: string): string {
    if (action.includes('APPROVED')) return 'green';
    if (action.includes('REJECTED')) return 'red';
    if (action.includes('BLOCK')) return 'red';
    if (action.includes('UNBLOCK')) return 'blue';
    return 'orange';
  }

  formatAction(action: string): string {
    return action.replace(/_/g, ' ');
  }
}
