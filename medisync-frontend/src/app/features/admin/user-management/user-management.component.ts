import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AdminService } from '../../../core/services/admin.service';
import { User } from '../../../core/models';

@Component({
  selector: 'app-user-management',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './user-management.component.html',
  styleUrl: './user-management.component.scss'
})
export class UserManagementComponent implements OnInit {
  users: User[] = [];
  searchTerm = '';
  roleFilter = 'all';
  statusFilter = 'all';

  constructor(private adminService: AdminService) {}

  ngOnInit(): void { this.loadUsers(); }

  loadUsers(): void {
    this.adminService.getAllUsers().subscribe(data => { this.users = data; });
  }

  get filteredUsers(): User[] {
    return this.users.filter(u => {
      const matchSearch = !this.searchTerm ||
        u.username.toLowerCase().includes(this.searchTerm.toLowerCase()) ||
        u.email.toLowerCase().includes(this.searchTerm.toLowerCase());
      const matchRole = this.roleFilter === 'all' || u.role === this.roleFilter;
      const matchStatus = this.statusFilter === 'all' || u.status === this.statusFilter;
      return matchSearch && matchRole && matchStatus;
    });
  }

  blockUser(id: number): void {
    this.adminService.blockUser(id).subscribe(() => this.loadUsers());
  }

  unblockUser(id: number): void {
    this.adminService.unblockUser(id).subscribe(() => this.loadUsers());
  }
}
