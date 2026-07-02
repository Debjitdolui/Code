import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { SearchService } from '../../../core/services/search.service';
import { ReviewService } from '../../../core/services/review.service';
import { Medicine } from '../../../core/models';

@Component({
  selector: 'app-medicine-search',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './medicine-search.component.html',
  styleUrl: './medicine-search.component.scss'
})
export class MedicineSearchComponent implements OnInit {
  searchQuery = '';
  results: Medicine[] = [];
  isLoading = false;
  hasSearched = false;

  // Filters
  distanceFilter = '';
  priceMin = '';
  priceMax = '';
  sortBy = 'recommended';

  // Recent searches from localStorage
  recentSearches: string[] = [];

  constructor(
    private searchService: SearchService,
    private reviewService: ReviewService,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.loadRecentSearches();
    // Check if query param exists (from dashboard search)
    this.route.queryParams.subscribe(params => {
      if (params['q']) {
        this.searchQuery = params['q'];
        this.onSearch();
      }
    });
  }

  onSearch(): void {
    if (!this.searchQuery.trim()) return;
    this.isLoading = true;
    this.hasSearched = true;
    this.saveRecentSearch(this.searchQuery);

    this.searchService.searchMedicinesByName(this.searchQuery).subscribe(medicines => {
      this.results = medicines;
      this.applyFilters();
      this.isLoading = false;
    });
  }

  applyFilters(): void {
    // Price filter
    if (this.priceMin) {
      this.results = this.results.filter(m => m.price >= +this.priceMin);
    }
    if (this.priceMax) {
      this.results = this.results.filter(m => m.price <= +this.priceMax);
    }
    // Sort
    if (this.sortBy === 'price-low') {
      this.results.sort((a, b) => a.price - b.price);
    } else if (this.sortBy === 'price-high') {
      this.results.sort((a, b) => b.price - a.price);
    }
  }

  clearFilters(): void {
    this.distanceFilter = '';
    this.priceMin = '';
    this.priceMax = '';
    this.sortBy = 'recommended';
    if (this.searchQuery) this.onSearch();
  }

  getDiscount(medicine: Medicine): number {
    if (medicine.mrp && medicine.mrp > medicine.price) {
      return Math.round(((medicine.mrp - medicine.price) / medicine.mrp) * 100);
    }
    return 0;
  }

  getPharmacyRating(pharmacyId: number): { average: number; total: number } {
    return this.reviewService.getPharmacyRating(pharmacyId);
  }

  // localStorage helpers
  private loadRecentSearches(): void {
    const saved = localStorage.getItem('recentSearches');
    this.recentSearches = saved ? JSON.parse(saved) : [];
  }

  private saveRecentSearch(query: string): void {
    this.recentSearches = [query, ...this.recentSearches.filter(s => s !== query)].slice(0, 5);
    localStorage.setItem('recentSearches', JSON.stringify(this.recentSearches));
  }

  searchRecent(term: string): void {
    this.searchQuery = term;
    this.onSearch();
  }
}
