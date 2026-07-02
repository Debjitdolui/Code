import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { PharmacyService } from '../../../core/services/pharmacy.service';
import { MedicineService } from '../../../core/services/medicine.service';
import { Medicine } from '../../../core/models';

interface ActivityItem {
  type: string;
  icon: string;
  text: string;
  time: string;
}

@Component({
  selector: 'app-pharmacy-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './pharmacy-dashboard.component.html',
  styleUrl: './pharmacy-dashboard.component.scss'
})
export class PharmacyDashboardComponent implements OnInit {
  pharmacyName = '';
  today = '';
  totalMedicines = 0;
  totalStock = 0;
  lowStockCount = 0;
  expiringSoonCount = 0;
  lowStockMedicines: Medicine[] = [];
  recentActivity: ActivityItem[] = [];

  constructor(
    private pharmacyService: PharmacyService,
    private medicineService: MedicineService
  ) {}

  ngOnInit(): void {
    this.today = new Date().toLocaleDateString('en-US', {
      weekday: 'short',
      day: 'numeric',
      month: 'short',
      year: 'numeric'
    });

    this.loadDashboard();
  }

  private loadDashboard(): void {
    this.pharmacyService.getDashboard().subscribe(dashboard => {
      this.pharmacyName = dashboard.pharmacy.pharmacyName;
      const pharmacyId = dashboard.pharmacy.pharmacyId;

      this.medicineService.getMedicinesByPharmacy(pharmacyId).subscribe(medicines => {
        this.totalMedicines = medicines.length;
        this.totalStock = medicines.reduce((sum, m) => sum + m.stockQuantity, 0);

        const lowStock = medicines.filter(m => m.stockQuantity < 10);
        this.lowStockCount = lowStock.length;
        this.lowStockMedicines = lowStock.slice(0, 5);

        const thirtyDaysFromNow = new Date();
        thirtyDaysFromNow.setDate(thirtyDaysFromNow.getDate() + 30);
        this.expiringSoonCount = medicines.filter(m =>
          new Date(m.expiryDate) <= thirtyDaysFromNow
        ).length;

        this.generateRecentActivity(medicines);
      });
    });
  }

  private generateRecentActivity(medicines: Medicine[]): void {
    this.recentActivity = [
      {
        type: 'add',
        icon: 'ti-plus',
        text: `Added "${medicines[0]?.medicineName || 'Medicine'}" to inventory`,
        time: '2 hours ago'
      },
      {
        type: 'stock',
        icon: 'ti-package',
        text: 'Stock updated for Amoxicillin 250mg (+50 units)',
        time: '5 hours ago'
      },
      {
        type: 'alert',
        icon: 'ti-alert-triangle',
        text: 'Low stock alert: Betadine Ointment (5 units left)',
        time: '1 day ago'
      },
      {
        type: 'add',
        icon: 'ti-plus',
        text: 'Added "Cetirizine 10mg" to inventory',
        time: '2 days ago'
      }
    ];
  }
}
