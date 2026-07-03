import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { PharmacyService } from '../../../core/services/pharmacy.service';
import { AdminService } from '../../../core/services/admin.service';
import { Pharmacy } from '../../../core/models';

@Component({
  selector: 'app-pharmacy-approvals',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './pharmacy-approvals.component.html',
  styleUrl: './pharmacy-approvals.component.scss'
})
export class PharmacyApprovalsComponent implements OnInit {
  pharmacies: Pharmacy[] = [];
  activeTab: 'all' | 'pending' | 'approved' | 'rejected' = 'all';

  constructor(private pharmacyService: PharmacyService, private adminService: AdminService) {}

  ngOnInit(): void { this.loadPharmacies(); }

  loadPharmacies(): void {
    this.pharmacyService.getAllPharmacies().subscribe(data => { this.pharmacies = data; });
  }

  get filteredPharmacies(): Pharmacy[] {
    if (this.activeTab === 'all') return this.pharmacies;
    return this.pharmacies.filter(p => p.approvalStatus === this.activeTab);
  }

  getCount(status: string): number {
    return this.pharmacies.filter(p => p.approvalStatus === status).length;
  }

  approve(id: number): void {
    this.adminService.approvePharmacy(id, 'approved').subscribe(() => this.loadPharmacies());
  }

  reject(id: number): void {
    this.adminService.approvePharmacy(id, 'rejected').subscribe(() => this.loadPharmacies());
  }
}
