const dashboardStats = {
  users: { value: 1140, label: "Total Users", detail: [{ l: "Active", v: 1042 }, { l: "Inactive", v: 65 }, { l: "Banned", v: 33 }, { l: "New this week", v: 28 }] },
  inventory: { value: 3506, label: "Total Inventory", detail: [{ l: "In Stock", v: 2980 }, { l: "Low Stock", v: 410 }, { l: "Out of Stock", v: 116 }, { l: "Added today", v: 47 }] },
  nurses: { value: 320, label: "Total Nurses", detail: [{ l: "On Duty", v: 214 }, { l: "Off Duty", v: 82 }, { l: "On Leave", v: 24 }, { l: "New this month", v: 6 }] },
  pharmacies: { value: 215, label: "Total Pharmacies", detail: [{ l: "Active", v: 189 }, { l: "Inactive", v: 18 }, { l: "Blocked", v: 8 }, { l: "Registered today", v: 2 }] },
};

const dashboardActivities = [
  { dot: "#0891b2", text: "<strong>New user registered</strong> - Sarah Johnson joined the platform", meta: "2 minutes ago - User Management", badge: "New", bg: "#ecfeff", color: "#0e7490" },
  { dot: "#16a34a", text: "<strong>Inventory restocked</strong> - Paracetamol 500mg added (x200 units)", meta: "18 minutes ago - Inventory", badge: "Stock", bg: "#f0fdf4", color: "#15803d" },
  { dot: "#d97706", text: "<strong>Pharmacy status changed</strong> - Health Point marked as Blocked", meta: "45 minutes ago - Pharmacy Management", badge: "Alert", bg: "#fef3c7", color: "#b45309" },
  { dot: "#db2777", text: "<strong>Nurse profile updated</strong> - Emily Chen assigned to Shift 3", meta: "1 hour ago - Nurse Management", badge: "Update", bg: "#fdf2f8", color: "#be185d" },
  { dot: "#7c3aed", text: "<strong>New pharmacy registered</strong> - Prime Pharmacy, Nevada", meta: "3 hours ago - Pharmacy Management", badge: "New", bg: "#f5f3ff", color: "#6d28d9" },
  { dot: "#0891b2", text: "<strong>Bulk import completed</strong> - 142 inventory items imported", meta: "5 hours ago - Inventory", badge: "Import", bg: "#ecfeff", color: "#0e7490" },
];

const dashboardChartData = [
  { label: "Users", value: 1140, color: "#93c5fd" },
  { label: "Inventory", value: 3506, color: "#86efac" },
  { label: "Nurses", value: 320, color: "#fcd34d" },
  { label: "Pharmacies", value: 215, color: "#f9a8d4" },
];

const shellState = {
  notifications: [
    { text: "New user Sarah Johnson registered", time: "2 min ago", dot: "#0891b2", read: false },
    { text: "Inventory alert: Amoxicillin running low", time: "34 min ago", dot: "#d97706", read: false },
    { text: "Health Point pharmacy has been blocked", time: "1 hour ago", dot: "#ef4444", read: false },
    { text: "Monthly report is ready to download", time: "3 hours ago", dot: "#16a34a", read: true },
    { text: "System backup completed successfully", time: "Yesterday", dot: "#64748b", read: true },
  ],
  searchIndex: [
    { icon: "ti-layout-dashboard", label: "Dashboard", meta: "Overview and system metrics", route: "dashboard" },
    { icon: "ti-users", label: "User Management", meta: "1,140 registered users", route: "users" },
    { icon: "ti-stethoscope", label: "Nurse Management", meta: "320 active nurses", route: "nurses" },
    { icon: "ti-building-store", label: "Pharmacy Management", meta: "215 registered pharmacies", route: "pharmacies" },
    { icon: "ti-pill", label: "Inventory", meta: "3,506 items in stock", route: "inventory" },
    { icon: "ti-settings", label: "Settings", meta: "System configuration", route: "settings" },
    { icon: "ti-user", label: "Sarah Johnson", meta: "User - Joined today", route: "users" },
    { icon: "ti-user", label: "Emily Chen", meta: "Nurse - Shift 3", route: "nurses" },
    { icon: "ti-building-store", label: "CarePlus Pharmacy", meta: "California - Active", route: "pharmacies" },
    { icon: "ti-pill", label: "Paracetamol 500mg", meta: "Inventory item", route: "inventory" },
  ],
};

const avatarColors = [
  { bg: "#eef2ff", color: "#3b5bdb" },
  { bg: "#ecfeff", color: "#0891b2" },
  { bg: "#e6f7f0", color: "#0f9e6e" },
  { bg: "#fef3c7", color: "#d97706" },
  { bg: "#fee2e2", color: "#dc2626" },
  { bg: "#f5f3ff", color: "#7c3aed" },
  { bg: "#fce7f3", color: "#db2777" },
  { bg: "#f0fdf4", color: "#16a34a" },
];

const store = {
  users: [
    { id: 1, name: "Alice Pemberton", email: "alice.p@medisync.com", phone: "+1 415 555 0101", role: "Admin", location: "San Francisco, CA", status: "Active", joined: "03 Jan 2026" },
    { id: 2, name: "Dr. Marcus Webb", email: "marcus.w@medisync.com", phone: "+1 312 555 0182", role: "Doctor", location: "Chicago, IL", status: "Active", joined: "10 Jan 2026" },
    { id: 3, name: "Rahul Sharma", email: "rahul.s@medisync.com", phone: "+1 650 555 0234", role: "Patient", location: "Palo Alto, CA", status: "Active", joined: "18 Jan 2026" },
    { id: 4, name: "Dr. Sofia Reyes", email: "sofia.r@medisync.com", phone: "+1 713 555 0309", role: "Doctor", location: "Houston, TX", status: "Active", joined: "25 Jan 2026" },
    { id: 5, name: "Kevin Oduya", email: "kevin.o@medisync.com", phone: "+1 212 555 0447", role: "Staff", location: "New York, NY", status: "Inactive", joined: "01 Feb 2026" },
    { id: 6, name: "Natalie Frost", email: "natalie.f@medisync.com", phone: "+1 404 555 0561", role: "Patient", location: "Atlanta, GA", status: "Active", joined: "08 Feb 2026" },
    { id: 7, name: "James Thornton", email: "james.t@medisync.com", phone: "+1 602 555 0618", role: "Patient", location: "Phoenix, AZ", status: "Suspended", joined: "14 Feb 2026" },
    { id: 8, name: "Dr. Lena Fischer", email: "lena.f@medisync.com", phone: "+1 503 555 0792", role: "Doctor", location: "Portland, OR", status: "Active", joined: "20 Feb 2026" },
    { id: 9, name: "Omar Al-Farsi", email: "omar.a@medisync.com", phone: "+1 702 555 0854", role: "Staff", location: "Las Vegas, NV", status: "Active", joined: "27 Feb 2026" },
    { id: 10, name: "Priya Kapoor", email: "priya.k@medisync.com", phone: "+1 615 555 0923", role: "Patient", location: "Nashville, TN", status: "Inactive", joined: "05 Mar 2026" },
    { id: 11, name: "Brian O'Sullivan", email: "brian.os@medisync.com", phone: "+1 206 555 1045", role: "Staff", location: "Seattle, WA", status: "Active", joined: "11 Mar 2026" },
    { id: 12, name: "Dr. Yuki Tanaka", email: "yuki.t@medisync.com", phone: "+1 305 555 1178", role: "Doctor", location: "Miami, FL", status: "Active", joined: "17 Mar 2026" },
    { id: 13, name: "Claire Dubois", email: "claire.d@medisync.com", phone: "+1 617 555 1302", role: "Patient", location: "Boston, MA", status: "Suspended", joined: "23 Mar 2026" },
    { id: 14, name: "Ethan Caldwell", email: "ethan.c@medisync.com", phone: "+1 720 555 1441", role: "Admin", location: "Denver, CO", status: "Active", joined: "01 Apr 2026" },
  ],
  nurses: [
    { id: 1, name: "Sarah Mitchell", email: "sarah.m@hospital.com", phone: "+1 415 555 0101", department: "Emergency", shift: "Morning", status: "Active", joined: "05 Jan 2026" },
    { id: 2, name: "James Okonkwo", email: "james.o@hospital.com", phone: "+1 312 555 0182", department: "ICU", shift: "Night", status: "Active", joined: "12 Jan 2026" },
    { id: 3, name: "Priya Nair", email: "priya.n@hospital.com", phone: "+1 650 555 0234", department: "Pediatrics", shift: "Morning", status: "On Leave", joined: "20 Jan 2026" },
    { id: 4, name: "Carlos Reyes", email: "carlos.r@hospital.com", phone: "+1 713 555 0309", department: "Surgery", shift: "Afternoon", status: "Active", joined: "02 Feb 2026" },
    { id: 5, name: "Emily Zhang", email: "emily.z@hospital.com", phone: "+1 212 555 0447", department: "Oncology", shift: "Morning", status: "Active", joined: "14 Feb 2026" },
    { id: 6, name: "Marcus Webb", email: "marcus.w@hospital.com", phone: "+1 404 555 0561", department: "General", shift: "Night", status: "Inactive", joined: "22 Feb 2026" },
    { id: 7, name: "Aisha Patel", email: "aisha.p@hospital.com", phone: "+1 602 555 0618", department: "Emergency", shift: "Afternoon", status: "Active", joined: "01 Mar 2026" },
    { id: 8, name: "Daniel Kowalski", email: "daniel.k@hospital.com", phone: "+1 503 555 0792", department: "ICU", shift: "Morning", status: "Active", joined: "09 Mar 2026" },
    { id: 9, name: "Fatima Al-Hassan", email: "fatima.a@hospital.com", phone: "+1 702 555 0854", department: "Pediatrics", shift: "Night", status: "On Leave", joined: "17 Mar 2026" },
    { id: 10, name: "Tyler Brooks", email: "tyler.b@hospital.com", phone: "+1 615 555 0923", department: "Surgery", shift: "Morning", status: "Active", joined: "25 Mar 2026" },
    { id: 11, name: "Mei-Lin Chen", email: "mei.c@hospital.com", phone: "+1 206 555 1045", department: "Oncology", shift: "Afternoon", status: "Active", joined: "03 Apr 2026" },
    { id: 12, name: "Robert Osei", email: "robert.o@hospital.com", phone: "+1 305 555 1178", department: "General", shift: "Morning", status: "Inactive", joined: "11 Apr 2026" },
    { id: 13, name: "Nina Johansson", email: "nina.j@hospital.com", phone: "+1 612 555 1234", department: "Emergency", shift: "Night", status: "Active", joined: "19 Apr 2026" },
  ],
  pharmacies: [
    { id: 1, name: "CarePlus Pharmacy", email: "careplus@gmail.com", state: "California", role: "Manager", status: "Active", joined: "12 Jan 2026" },
    { id: 2, name: "MediCare Hub", email: "medicare@gmail.com", state: "Texas", role: "Admin", status: "Inactive", joined: "20 Feb 2026" },
    { id: 3, name: "Health Point", email: "health@gmail.com", state: "Florida", role: "Manager", status: "Blocked", joined: "08 Mar 2026" },
    { id: 4, name: "LifeCare", email: "lifecare@gmail.com", state: "New York", role: "Admin", status: "Active", joined: "14 Apr 2026" },
    { id: 5, name: "Prime Pharmacy", email: "prime@gmail.com", state: "Nevada", role: "Manager", status: "Active", joined: "21 May 2026" },
    { id: 6, name: "WellnessRx", email: "wellnessrx@gmail.com", state: "Illinois", role: "Manager", status: "Active", joined: "03 Jan 2026" },
    { id: 7, name: "CityMed", email: "citymed@gmail.com", state: "Arizona", role: "Admin", status: "Inactive", joined: "15 Jan 2026" },
    { id: 8, name: "QuickCure", email: "quickcure@gmail.com", state: "Ohio", role: "Manager", status: "Active", joined: "22 Jan 2026" },
    { id: 9, name: "NovaMeds", email: "novameds@gmail.com", state: "Georgia", role: "Manager", status: "Blocked", joined: "01 Feb 2026" },
    { id: 10, name: "AlphaHealth", email: "alpha@gmail.com", state: "Michigan", role: "Admin", status: "Active", joined: "10 Feb 2026" },
    { id: 11, name: "BetterCare", email: "bettercare@gmail.com", state: "Washington", role: "Manager", status: "Active", joined: "18 Feb 2026" },
    { id: 12, name: "PureLife Pharmacy", email: "purelife@gmail.com", state: "Colorado", role: "Manager", status: "Active", joined: "27 Feb 2026" },
  ],
  inventory: [
    { id: "MED-001", name: "Paracetamol 500mg", category: "Analgesic", quantity: 850, maxQty: 1000, unit: "Tablet", expiry: "2026-12-31", supplier: "PharmaCo Ltd", notes: "Common pain reliever" },
    { id: "MED-002", name: "Amoxicillin 250mg", category: "Antibiotic", quantity: 120, maxQty: 500, unit: "Capsule", expiry: "2026-08-15", supplier: "MedSupply Inc", notes: "Broad-spectrum antibiotic" },
    { id: "MED-003", name: "Omeprazole 20mg", category: "Antacid", quantity: 0, maxQty: 400, unit: "Capsule", expiry: "2027-03-20", supplier: "GastroPharm", notes: "Proton pump inhibitor" },
    { id: "MED-004", name: "Cetirizine 10mg", category: "Antihistamine", quantity: 300, maxQty: 600, unit: "Tablet", expiry: "2026-11-10", supplier: "AllergyMed", notes: "For allergic reactions" },
    { id: "MED-005", name: "Metformin 500mg", category: "Antidiabetic", quantity: 65, maxQty: 500, unit: "Tablet", expiry: "2026-09-30", supplier: "DiabeCare", notes: "Type 2 diabetes management" },
    { id: "MED-006", name: "Amlodipine 5mg", category: "Cardiovascular", quantity: 420, maxQty: 600, unit: "Tablet", expiry: "2027-01-15", supplier: "CardioPharm", notes: "Calcium channel blocker" },
    { id: "MED-007", name: "Vitamin C 500mg", category: "Vitamin", quantity: 940, maxQty: 1000, unit: "Tablet", expiry: "2027-06-01", supplier: "NutriLife", notes: "Ascorbic acid supplement" },
    { id: "MED-008", name: "Betadine Solution", category: "Antiseptic", quantity: 45, maxQty: 200, unit: "Bottle", expiry: "2026-07-20", supplier: "SeptiCare", notes: "Povidone iodine antiseptic" },
    { id: "MED-009", name: "Ibuprofen 400mg", category: "Analgesic", quantity: 0, maxQty: 800, unit: "Tablet", expiry: "2026-10-05", supplier: "PharmaCo Ltd", notes: "Anti-inflammatory pain reliever" },
    { id: "MED-010", name: "Azithromycin 500mg", category: "Antibiotic", quantity: 180, maxQty: 400, unit: "Tablet", expiry: "2026-12-20", supplier: "MedSupply Inc", notes: "Macrolide antibiotic" },
    { id: "MED-011", name: "Ranitidine 150mg", category: "Antacid", quantity: 510, maxQty: 600, unit: "Tablet", expiry: "2027-04-10", supplier: "GastroPharm", notes: "H2 blocker antacid" },
    { id: "MED-012", name: "Vitamin D3 1000IU", category: "Vitamin", quantity: 88, maxQty: 500, unit: "Capsule", expiry: "2027-08-15", supplier: "NutriLife", notes: "Cholecalciferol supplement" },
  ],
};

const pageState = {
  users: { nextId: 15, currentPage: 1, perPage: 7, searchQuery: "", statusFilterVal: "", extraFilterVal: "", sortCol: "", sortDir: "asc", editingId: null, deletingId: null },
  nurses: { nextId: 14, currentPage: 1, perPage: 7, searchQuery: "", statusFilterVal: "", extraFilterVal: "", sortCol: "", sortDir: "asc", editingId: null, deletingId: null },
  pharmacies: { nextId: 13, currentPage: 1, perPage: 7, searchQuery: "", statusFilterVal: "", extraFilterVal: "", sortCol: "", sortDir: "asc", editingId: null, deletingId: null },
  inventory: { currentPage: 1, pageSize: 8, sortCol: "name", sortDir: "asc", viewMode: "list", editingId: null, deletingId: null },
};

function $(id) {
  return document.getElementById(id);
}

function escapeHtml(value) {
  return String(value)
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;");
}

function formatFullDate() {
  const now = new Date();
  const days = ["Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"];
  const months = ["January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"];
  return `<strong>${days[now.getDay()]}</strong>, ${months[now.getMonth()]} ${now.getDate()} - ${now.getFullYear()}`;
}

function formatTodayLabel() {
  const now = new Date();
  const months = ["January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"];
  return `${months[now.getMonth()]} ${now.getDate()}, ${now.getFullYear()}`;
}

function formatJoinedDate() {
  const now = new Date();
  const months = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"];
  return `${String(now.getDate()).padStart(2, "0")} ${months[now.getMonth()]} ${now.getFullYear()}`;
}

function showToast(message, type = "success") {
  const icons = {
    success: "ti-circle-check",
    info: "ti-info-circle",
    warning: "ti-alert-triangle",
    error: "ti-circle-x",
    danger: "ti-alert-circle",
  };
  const toast = document.createElement("div");
  toast.className = `toast ${type}`;
  toast.innerHTML = `<i class="ti ${icons[type] || icons.info}"></i><span>${escapeHtml(message)}</span>`;
  $("toastContainer").appendChild(toast);
  setTimeout(() => {
    toast.style.animation = "slideOut .25s ease forwards";
    setTimeout(() => toast.remove(), 250);
  }, 3000);
}

function getAvatarColor(id) {
  return avatarColors[id % avatarColors.length];
}

function getInitials(name) {
  return String(name).split(" ").map((part) => part[0]).join("").slice(0, 2).toUpperCase();
}

const Shell = {
  setTopbar({ left, right }) {
    $("topbarLeft").innerHTML = left;
    $("topbarRight").innerHTML = right;
    this.bindTopbar();
    this.renderNotifications();
  },

  bindTopbar() {
    const notifBtn = $("notifBtn");
    const adminChipBtn = $("adminChipBtn");
    const searchBtn = $("searchBtn");

    if (notifBtn) {
      notifBtn.addEventListener("click", (event) => {
        event.stopPropagation();
        $("notifPanel").classList.toggle("open");
        $("profileDropdown").classList.remove("open");
      });
    }

    if (adminChipBtn) {
      adminChipBtn.addEventListener("click", (event) => {
        event.stopPropagation();
        $("profileDropdown").classList.toggle("open");
        $("notifPanel").classList.remove("open");
      });
    }

    if (searchBtn) {
      searchBtn.addEventListener("click", () => this.openSearch());
    }
  },

  renderNotifications() {
    const list = $("notifList");
    const notifBtn = $("notifBtn");
    const unread = shellState.notifications.filter((item) => !item.read).length;

    if (notifBtn) {
      notifBtn.innerHTML = `<i class="ti ti-bell"></i>${unread ? '<span class="notif-dot"></span>' : ""}`;
    }

    list.innerHTML = shellState.notifications
      .map((item, index) => `
        <div class="notif-item ${item.read ? "" : "unread"}" data-notif-index="${index}">
          <span class="notif-dot-sm" style="background:${item.dot}"></span>
          <div>
            <div class="notif-text">${escapeHtml(item.text)}</div>
            <div class="notif-time">${escapeHtml(item.time)}</div>
          </div>
        </div>
      `)
      .join("");

    list.querySelectorAll(".notif-item").forEach((node) => {
      node.addEventListener("click", () => {
        const index = Number(node.dataset.notifIndex);
        shellState.notifications[index].read = true;
        this.renderNotifications();
      });
    });
  },

  markAllNotificationsRead() {
    shellState.notifications.forEach((item) => {
      item.read = true;
    });
    this.renderNotifications();
    showToast("All notifications marked as read", "success");
  },

  openSearch() {
    $("searchOverlay").classList.add("open");
    $("globalSearchInput").value = "";
    $("searchResults").innerHTML = "";
    setTimeout(() => $("globalSearchInput").focus(), 50);
  },

  closeSearch() {
    $("searchOverlay").classList.remove("open");
  },

  runSearch(query) {
    const results = $("searchResults");
    if (!query.trim()) {
      results.innerHTML = "";
      return;
    }

    const filtered = shellState.searchIndex.filter((item) =>
      item.label.toLowerCase().includes(query.toLowerCase()) ||
      item.meta.toLowerCase().includes(query.toLowerCase())
    );

    if (!filtered.length) {
      results.innerHTML = `<div class="search-empty">No results found for "${escapeHtml(query)}"</div>`;
      return;
    }

    results.innerHTML = filtered
      .map((item) => `
        <div class="search-result-item" data-route="${item.route}">
          <i class="ti ${item.icon}"></i>
          <div>
            <div class="sr-label">${escapeHtml(item.label)}</div>
            <div class="sr-meta">${escapeHtml(item.meta)}</div>
          </div>
        </div>
      `)
      .join("");

    results.querySelectorAll(".search-result-item").forEach((node) => {
      node.addEventListener("click", () => {
        App.navigateTo(node.dataset.route);
        this.closeSearch();
      });
    });
  },
};

const DashboardPage = {
  render(root) {
    Shell.setTopbar({
      left: `<div class="topbar-date">${formatFullDate()}</div>`,
      right: `
        <button class="icon-btn" id="searchBtn" type="button" aria-label="Search"><i class="ti ti-search"></i></button>
        <button class="icon-btn" id="notifBtn" type="button" aria-label="Notifications"></button>
        <div class="admin-chip" id="adminChipBtn">
          <i class="ti ti-user-circle"></i>Admin
          <i class="ti ti-chevron-down" style="font-size:14px;color:var(--text-muted)"></i>
        </div>
      `,
    });

    root.innerHTML = `
      <div class="welcome-row">
        <div>
          <h1>Welcome back, Admin</h1>
          <p>Here's what's happening across your system today</p>
        </div>
        <div class="today-badge"><i class="ti ti-calendar"></i><span id="todayLabel"></span></div>
      </div>

      <section class="cards">
        ${this.renderCard("users", "cyan", "+4.2%", "up", "Total Users", "Registered on platform")}
        ${this.renderCard("inventory", "green", "+1.8%", "up", "Total Inventory", "Medicines in stock")}
        ${this.renderCard("nurses", "amber", "Stable", "neutral", "Total Nurses", "Active and on duty")}
        ${this.renderCard("pharmacies", "pink", "+2.6%", "up", "Total Pharmacies", "Registered outlets")}
      </section>

      <div class="bottom-row">
        <div class="panel activities-panel">
          <div class="panel-header">
            <div>
              <div class="panel-title">Recent Activities</div>
              <div class="panel-sub">Latest actions across the system</div>
            </div>
            <span class="panel-link" id="viewAllActivities">View all <i class="ti ti-arrow-right" style="font-size:13px"></i></span>
          </div>
          <div class="activity-list" id="activityList"></div>
        </div>

        <div class="panel chart-panel">
          <div class="panel-header">
            <div>
              <div class="panel-title">System Overview</div>
              <div class="panel-sub">Total counts by category</div>
            </div>
          </div>
          <div class="chart-body">
            <div class="chart-area" id="chartArea"></div>
            <div class="chart-legend" id="chartLegend"></div>
          </div>
        </div>
      </div>

      <footer class="footer">
        <span>&copy; 2026 Medisync. All rights reserved.</span>
        <div class="footer-links">
          <span id="footerPrivacy">Privacy Policy</span>
          <span id="footerTerms">Terms and Conditions</span>
          <span id="footerSupport">Support</span>
        </div>
      </footer>

      <div class="modal-overlay" id="dbStatModal">
        <div class="modal">
          <div class="modal-header">
            <h3 id="dbModalTitle">Details</h3>
            <button class="modal-close" id="dbModalClose" type="button"><i class="ti ti-x"></i></button>
          </div>
          <div class="modal-body" id="dbModalBody"></div>
          <div class="modal-footer">
            <button class="btn-ghost" id="dbModalCancel" type="button">Close</button>
            <button class="btn-primary" id="dbModalAction" type="button">View Full Report</button>
          </div>
        </div>
      </div>
    `;

    $("todayLabel").textContent = formatTodayLabel();
    this.renderActivities(5);
    this.renderChart();
    this.bind();
  },

  renderCard(key, iconClass, trendText, trendClass, label, sublabel) {
    const stat = dashboardStats[key];
    return `
      <div class="metric-card" data-stat-key="${key}">
        <div class="mc-top">
          <div class="mc-icon ${iconClass}"><i class="ti ${this.getIconForStat(key)}"></i></div>
          <div class="mc-trend ${trendClass}">${escapeHtml(trendText)}</div>
        </div>
        <div class="mc-value">${stat.value.toLocaleString()}</div>
        <div class="mc-label">${label}</div>
        <div class="mc-sub">${sublabel}</div>
      </div>
    `;
  },

  getIconForStat(key) {
    return {
      users: "ti-users",
      inventory: "ti-pill",
      nurses: "ti-stethoscope",
      pharmacies: "ti-building-store",
    }[key];
  },

  renderActivities(limit) {
    $("activityList").innerHTML = dashboardActivities
      .slice(0, limit)
      .map((item) => `
        <div class="activity-item">
          <div class="act-dot-wrap">
            <div class="act-dot" style="background:${item.dot}"></div>
            <div class="act-line"></div>
          </div>
          <div class="act-body">
            <div class="act-text">${item.text}</div>
            <div class="act-meta">${escapeHtml(item.meta)}</div>
          </div>
          <span class="act-badge" style="background:${item.bg};color:${item.color}">${escapeHtml(item.badge)}</span>
        </div>
      `)
      .join("");
  },

  renderChart() {
    const max = Math.max(...dashboardChartData.map((item) => item.value));
    $("chartArea").innerHTML = dashboardChartData
      .map((item) => `
        <div class="bar-group">
          <div class="bar-wrap">
            <div class="bar-fill" style="height:0;background:${item.color}" data-target="${Math.round((item.value / max) * 155)}">
              <div class="bar-tooltip">${item.value.toLocaleString()} ${escapeHtml(item.label)}</div>
            </div>
          </div>
          <div class="bar-label">${escapeHtml(item.label)}</div>
        </div>
      `)
      .join("");

    $("chartLegend").innerHTML = dashboardChartData
      .map((item) => `
        <div class="legend-item">
          <div class="legend-left">
            <div class="legend-dot" style="background:${item.color}"></div>${escapeHtml(item.label)}
          </div>
          <div class="legend-val">${item.value.toLocaleString()}</div>
        </div>
      `)
      .join("");

    requestAnimationFrame(() => {
      requestAnimationFrame(() => {
        document.querySelectorAll(".bar-fill").forEach((bar) => {
          bar.style.height = `${bar.dataset.target}px`;
        });
      });
    });
  },

  openModal(key) {
    const stat = dashboardStats[key];
    if (!stat) {
      return;
    }

    $("dbModalTitle").textContent = `${stat.label} - Breakdown`;
    $("dbModalBody").innerHTML = `
      <div class="view-grid">
        ${stat.detail.map((item) => `
          <div class="view-item">
            <div class="vi-label">${escapeHtml(item.l)}</div>
            <div class="vi-value">${item.v.toLocaleString()}</div>
          </div>
        `).join("")}
      </div>
    `;
    $("dbStatModal").classList.add("open");
  },

  bind() {
    document.querySelectorAll("[data-stat-key]").forEach((node) => {
      node.addEventListener("click", () => this.openModal(node.dataset.statKey));
    });

    $("viewAllActivities").addEventListener("click", () => {
      this.renderActivities(dashboardActivities.length);
      $("viewAllActivities").style.display = "none";
      showToast("Showing all activities", "info");
    });

    ["dbModalClose", "dbModalCancel"].forEach((id) => {
      $(id).addEventListener("click", () => $("dbStatModal").classList.remove("open"));
    });

    $("dbModalAction").addEventListener("click", () => {
      $("dbStatModal").classList.remove("open");
      showToast("Opening full report...", "info");
    });

    $("dbStatModal").addEventListener("click", (event) => {
      if (event.target === $("dbStatModal")) {
        $("dbStatModal").classList.remove("open");
      }
    });

    ["footerPrivacy", "footerTerms", "footerSupport"].forEach((id) => {
      $(id).addEventListener("click", () => showToast("This section is coming soon", "info"));
    });
  },
};

function createManagementPage(config) {
  const state = pageState[config.key];

  function getItems() {
    return store[config.key];
  }

  function renderField(fieldKey) {
    const field = config.fields[fieldKey];
    const requiredMark = field.required ? " *" : "";
    const error = `<span class="field-error" id="mgmt-${config.key}-${fieldKey}-err"></span>`;

    if (field.type === "select") {
      return `
        <div class="form-group">
          <label for="mgmt-${config.key}-${fieldKey}">${field.label}${requiredMark}</label>
          <select class="form-input" id="mgmt-${config.key}-${fieldKey}">
            ${field.options.map((option) => `<option value="${escapeHtml(option)}">${escapeHtml(option)}</option>`).join("")}
          </select>
          ${error}
        </div>
      `;
    }

    return `
      <div class="form-group">
        <label for="mgmt-${config.key}-${fieldKey}">${field.label}${requiredMark}</label>
        <input class="form-input" id="mgmt-${config.key}-${fieldKey}" type="${field.type}" placeholder="${escapeHtml(field.placeholder || "")}" />
        ${error}
      </div>
    `;
  }

  function renderFormRows() {
    return config.formRows
      .map((row) => `<div class="form-row">${row.map((fieldKey) => renderField(fieldKey)).join("")}</div>`)
      .join("");
  }

  function getFiltered() {
    let items = [...getItems()];
    if (state.searchQuery) {
      items = items.filter((item) => config.searchFields.some((field) => String(item[field] || "").toLowerCase().includes(state.searchQuery)));
    }
    if (state.statusFilterVal) {
      items = items.filter((item) => item.status === state.statusFilterVal);
    }
    if (state.extraFilterVal) {
      items = items.filter((item) => item[config.extraFilter.field] === state.extraFilterVal);
    }
    if (state.sortCol) {
      items.sort((a, b) => {
        const first = String(a[state.sortCol] || "");
        const second = String(b[state.sortCol] || "");
        return state.sortDir === "asc" ? first.localeCompare(second) : second.localeCompare(first);
      });
    }
    return items;
  }

  function updateStats() {
    const items = getItems();
    config.statCards.forEach((card) => {
      const count = card.statusValue ? items.filter((item) => item.status === card.statusValue).length : items.length;
      $(`mgmt-${config.key}-stat-${card.id}`).textContent = count;
    });
  }

  function renderPagination(totalPages) {
    const pageBtns = $("mgmt-page-btns");
    if (totalPages <= 1) {
      pageBtns.innerHTML = "";
      return;
    }
    let html = `<button class="pg-btn" type="button" data-page="${state.currentPage - 1}" ${state.currentPage === 1 ? "disabled" : ""}><i class="ti ti-chevron-left"></i></button>`;
    for (let page = 1; page <= totalPages; page += 1) {
      if (totalPages > 7 && page > 2 && page < totalPages - 1 && Math.abs(page - state.currentPage) > 1) {
        if (page === 3 || page === totalPages - 2) {
          html += `<span class="pg-ellipsis">...</span>`;
        }
        continue;
      }
      html += `<button class="pg-btn ${page === state.currentPage ? "active" : ""}" type="button" data-page="${page}">${page}</button>`;
    }
    html += `<button class="pg-btn" type="button" data-page="${state.currentPage + 1}" ${state.currentPage === totalPages ? "disabled" : ""}><i class="ti ti-chevron-right"></i></button>`;
    pageBtns.innerHTML = html;
    pageBtns.querySelectorAll("[data-page]").forEach((button) => {
      button.addEventListener("click", () => {
        state.currentPage = Number(button.dataset.page);
        renderTable();
      });
    });
  }

  function renderSortHeaders() {
    document.querySelectorAll("[data-sort-col]").forEach((header) => {
      header.classList.remove("sort-asc", "sort-desc");
      if (header.dataset.sortCol === state.sortCol) {
        header.classList.add(state.sortDir === "asc" ? "sort-asc" : "sort-desc");
      }
    });
  }

  function renderTable() {
    updateStats();
    const filtered = getFiltered();
    const totalPages = Math.max(1, Math.ceil(filtered.length / state.perPage));
    if (state.currentPage > totalPages) {
      state.currentPage = totalPages;
    }
    const slice = filtered.slice((state.currentPage - 1) * state.perPage, state.currentPage * state.perPage);

    $("mgmt-table-sub").textContent = `${filtered.length} of ${getItems().length} total entries`;

    $("mgmt-table-body").innerHTML = slice.length
      ? slice.map((item, index) => config.renderRow(item, (state.currentPage - 1) * state.perPage + index + 1)).join("")
      : `<tr><td colspan="${config.columns.length + 2}"><div class="empty-state"><i class="ti ti-user-off"></i><p>No ${config.entityPlural.toLowerCase()} match your filters</p></div></td></tr>`;

    $("mgmt-pagination-info").innerHTML = `Showing <strong>${filtered.length ? (state.currentPage - 1) * state.perPage + 1 : 0}-${Math.min(state.currentPage * state.perPage, filtered.length)}</strong> of <strong>${filtered.length}</strong> ${config.entityPlural.toLowerCase()}`;

    renderPagination(totalPages);
    renderSortHeaders();

    $("mgmt-table-body").querySelectorAll("[data-record-action]").forEach((button) => {
      button.addEventListener("click", () => {
        const id = Number(button.dataset.id);
        if (button.dataset.recordAction === "view") {
          openView(id);
        }
        if (button.dataset.recordAction === "edit") {
          openForm(id);
        }
        if (button.dataset.recordAction === "delete") {
          openDelete(id);
        }
      });
    });
  }

  function clearErrors() {
    Object.keys(config.fields).forEach((fieldKey) => {
      const input = $(`mgmt-${config.key}-${fieldKey}`);
      const error = $(`mgmt-${config.key}-${fieldKey}-err`);
      if (input) {
        input.classList.remove("error");
      }
      if (error) {
        error.textContent = "";
      }
    });
  }

  function readFormValues() {
    const values = {};
    Object.keys(config.fields).forEach((fieldKey) => {
      values[fieldKey] = $(`mgmt-${config.key}-${fieldKey}`).value.trim();
    });
    return values;
  }

  function validateForm(values) {
    clearErrors();
    let ok = true;

    Object.entries(config.fields).forEach(([fieldKey, field]) => {
      const input = $(`mgmt-${config.key}-${fieldKey}`);
      const error = $(`mgmt-${config.key}-${fieldKey}-err`);
      if (field.required && !values[fieldKey]) {
        input.classList.add("error");
        error.textContent = `${field.label} is required`;
        ok = false;
      } else if (field.type === "email" && values[fieldKey] && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(values[fieldKey])) {
        input.classList.add("error");
        error.textContent = "Enter a valid email";
        ok = false;
      }
    });

    return ok;
  }

  function openForm(editId = null) {
    state.editingId = editId;
    clearErrors();
    $("mgmt-form-title").textContent = editId ? `Edit ${config.entitySingular}` : `Add New ${config.entitySingular}`;
    $("mgmt-form-submit").textContent = editId ? "Save Changes" : `Add ${config.entitySingular}`;

    Object.entries(config.fields).forEach(([fieldKey, field]) => {
      const input = $(`mgmt-${config.key}-${fieldKey}`);
      input.value = field.defaultValue || "";
    });

    if (editId !== null) {
      const item = getItems().find((entry) => entry.id === editId);
      Object.keys(config.fields).forEach((fieldKey) => {
        $(`mgmt-${config.key}-${fieldKey}`).value = item[fieldKey] || "";
      });
    }

    $("mgmt-form-modal").classList.add("open");
  }

  function closeForm() {
    $("mgmt-form-modal").classList.remove("open");
  }

  function openView(id) {
    const item = getItems().find((entry) => entry.id === id);
    $("mgmt-view-title").textContent = `${config.entitySingular} Details`;
    $("mgmt-view-body").innerHTML = config.renderView(item);
    $("mgmt-view-edit").onclick = () => {
      closeView();
      openForm(id);
    };
    $("mgmt-view-modal").classList.add("open");
  }

  function closeView() {
    $("mgmt-view-modal").classList.remove("open");
  }

  function openDelete(id) {
    state.deletingId = id;
    const item = getItems().find((entry) => entry.id === id);
    $("mgmt-delete-name").textContent = item.name;
    $("mgmt-delete-modal").classList.add("open");
  }

  function closeDelete() {
    $("mgmt-delete-modal").classList.remove("open");
  }

  function submitForm() {
    const values = readFormValues();
    if (!validateForm(values)) {
      return;
    }

    const payload = config.transformValues ? config.transformValues(values) : values;

    if (state.editingId !== null) {
      const index = getItems().findIndex((item) => item.id === state.editingId);
      store[config.key][index] = { ...store[config.key][index], ...payload };
      showToast(`${payload.name} updated successfully`, "success");
    } else {
      store[config.key].unshift({ id: state.nextId, joined: formatJoinedDate(), ...payload });
      state.nextId += 1;
      showToast(`${payload.name} added successfully`, "success");
    }

    closeForm();
    renderTable();
  }

  function confirmDelete() {
    const item = getItems().find((entry) => entry.id === state.deletingId);
    store[config.key] = getItems().filter((entry) => entry.id !== state.deletingId);
    closeDelete();
    renderTable();
    showToast(`${item.name} has been deleted`, "warning");
  }

  function bind() {
    document.querySelectorAll("[data-filter-status]").forEach((card) => {
      card.addEventListener("click", () => {
        state.statusFilterVal = card.dataset.filterStatus;
        $("mgmt-status-filter").value = state.statusFilterVal;
        state.currentPage = 1;
        renderTable();
      });
    });

    document.querySelectorAll("[data-sort-col]").forEach((header) => {
      header.addEventListener("click", () => {
        const column = header.dataset.sortCol;
        if (state.sortCol === column) {
          state.sortDir = state.sortDir === "asc" ? "desc" : "asc";
        } else {
          state.sortCol = column;
          state.sortDir = "asc";
        }
        renderTable();
      });
    });

    $("topbarSearch").addEventListener("input", (event) => {
      state.searchQuery = event.target.value.toLowerCase().trim();
      $("mgmt-table-search").value = event.target.value;
      state.currentPage = 1;
      renderTable();
    });

    $("mgmt-table-search").addEventListener("input", (event) => {
      state.searchQuery = event.target.value.toLowerCase().trim();
      $("topbarSearch").value = event.target.value;
      state.currentPage = 1;
      renderTable();
    });

    $("mgmt-status-filter").addEventListener("change", (event) => {
      state.statusFilterVal = event.target.value;
      state.currentPage = 1;
      renderTable();
    });

    $("mgmt-extra-filter").addEventListener("change", (event) => {
      state.extraFilterVal = event.target.value;
      state.currentPage = 1;
      renderTable();
    });

    $("mgmt-add-btn").addEventListener("click", () => openForm());
    $("mgmt-form-submit").addEventListener("click", submitForm);
    $("mgmt-delete-confirm").addEventListener("click", confirmDelete);
    $("mgmt-close-form").addEventListener("click", closeForm);
    $("mgmt-cancel-form").addEventListener("click", closeForm);
    $("mgmt-close-view").addEventListener("click", closeView);
    $("mgmt-view-close").addEventListener("click", closeView);
    $("mgmt-close-delete").addEventListener("click", closeDelete);
    $("mgmt-cancel-delete").addEventListener("click", closeDelete);

    ["mgmt-form-modal", "mgmt-view-modal", "mgmt-delete-modal"].forEach((id) => {
      $(id).addEventListener("click", (event) => {
        if (event.target === $(id)) {
          $(id).classList.remove("open");
        }
      });
    });
  }

  return {
    render(root) {
      Shell.setTopbar({
        left: `
          <div class="breadcrumb">
            <i class="ti ti-home" style="font-size:14px"></i>
            <a href="#dashboard">Dashboard</a>
            <i class="ti ti-chevron-right" style="font-size:13px;color:var(--text-muted)"></i>
            <span class="current">${config.title}</span>
          </div>
        `,
        right: `
          <div class="search-wrap">
            <i class="ti ti-search"></i>
            <input type="text" id="topbarSearch" placeholder="Search anything..." />
          </div>
          <button class="icon-btn" id="notifBtn" type="button" aria-label="Notifications"></button>
          <div class="admin-chip" id="adminChipBtn">
            <i class="ti ti-user-circle"></i>Admin
            <i class="ti ti-chevron-down" style="font-size:14px;color:var(--text-muted)"></i>
          </div>
        `,
      });

      root.innerHTML = `
        <div class="page-header">
          <h1>${config.title}</h1>
          <p>${config.description}</p>
        </div>

        <section class="stats">
          ${config.statCards.map((card) => `
            <div class="stat-card" data-filter-status="${card.statusValue}">
              <div class="stat-icon ${card.iconClass}"><i class="ti ${card.icon}"></i></div>
              <div>
                <div class="stat-label">${card.label}</div>
                <div class="stat-value" id="mgmt-${config.key}-stat-${card.id}">0</div>
                <div class="stat-sub">${card.subtext}</div>
              </div>
            </div>
          `).join("")}
        </section>

        <div class="table-card">
          <div class="table-header">
            <div>
              <div class="table-title">All ${config.entityPlural}</div>
              <div class="table-sub" id="mgmt-table-sub"></div>
            </div>
            <div class="table-actions">
              <select class="filter-select" id="mgmt-extra-filter">
                <option value="">${config.extraFilter.label}</option>
                ${config.extraFilter.options.map((option) => `<option value="${escapeHtml(option)}">${escapeHtml(option)}</option>`).join("")}
              </select>
              <select class="filter-select" id="mgmt-status-filter">
                <option value="">All Status</option>
                ${config.statusOptions.map((option) => `<option value="${escapeHtml(option)}">${escapeHtml(option)}</option>`).join("")}
              </select>
              <div class="table-search-sm">
                <i class="ti ti-search"></i>
                <input type="text" id="mgmt-table-search" placeholder="${config.searchPlaceholder}" />
              </div>
              <button class="btn-primary" id="mgmt-add-btn" type="button"><i class="ti ti-plus"></i>Add New</button>
            </div>
          </div>

          <table>
            <thead>
              <tr>
                <th>#</th>
                ${config.columns.map((column) => column.sortable
                  ? `<th class="sortable" data-sort-col="${column.key}">${column.label}</th>`
                  : `<th>${column.label}</th>`).join("")}
                <th>Actions</th>
              </tr>
            </thead>
            <tbody id="mgmt-table-body"></tbody>
          </table>

          <div class="pagination">
            <div class="pagination-info" id="mgmt-pagination-info"></div>
            <div class="page-btns" id="mgmt-page-btns"></div>
          </div>
        </div>

        <div class="modal-overlay" id="mgmt-form-modal">
          <div class="modal">
            <div class="modal-header">
              <h3 id="mgmt-form-title">Add New ${config.entitySingular}</h3>
              <button class="modal-close" id="mgmt-close-form" type="button"><i class="ti ti-x"></i></button>
            </div>
            <div class="modal-body">${renderFormRows()}</div>
            <div class="modal-footer">
              <button class="btn-ghost" id="mgmt-cancel-form" type="button">Cancel</button>
              <button class="btn-primary" id="mgmt-form-submit" type="button">Save</button>
            </div>
          </div>
        </div>

        <div class="modal-overlay" id="mgmt-view-modal">
          <div class="modal">
            <div class="modal-header">
              <h3 id="mgmt-view-title">${config.entitySingular} Details</h3>
              <button class="modal-close" id="mgmt-close-view" type="button"><i class="ti ti-x"></i></button>
            </div>
            <div class="modal-body" id="mgmt-view-body"></div>
            <div class="modal-footer">
              <button class="btn-ghost" id="mgmt-view-close" type="button">Close</button>
              <button class="btn-primary" id="mgmt-view-edit" type="button">Edit</button>
            </div>
          </div>
        </div>

        <div class="modal-overlay" id="mgmt-delete-modal">
          <div class="modal" style="max-width:400px">
            <div class="modal-header">
              <h3>Confirm Delete</h3>
              <button class="modal-close" id="mgmt-close-delete" type="button"><i class="ti ti-x"></i></button>
            </div>
            <div class="modal-body" style="align-items:center">
              <div class="confirm-icon"><i class="ti ti-trash"></i></div>
              <p class="confirm-text">Are you sure you want to delete <strong id="mgmt-delete-name"></strong>? This action cannot be undone.</p>
            </div>
            <div class="modal-footer">
              <button class="btn-ghost" id="mgmt-cancel-delete" type="button">Cancel</button>
              <button class="btn-danger" id="mgmt-delete-confirm" type="button">Delete ${config.entitySingular}</button>
            </div>
          </div>
        </div>
      `;

      bind();
      renderTable();
    },
  };
}

const UserPage = createManagementPage({
  key: "users",
  title: "User Management",
  description: "View, manage and control all registered users in the system",
  entitySingular: "User",
  entityPlural: "Users",
  searchPlaceholder: "Search users...",
  searchFields: ["name", "email", "phone", "location"],
  statusOptions: ["Active", "Inactive", "Suspended"],
  extraFilter: { label: "All Roles", field: "role", options: ["Admin", "Doctor", "Patient", "Staff"] },
  statCards: [
    { id: "total", label: "Total Users", icon: "ti-users", iconClass: "blue", statusValue: "", subtext: "All registered" },
    { id: "active", label: "Active", icon: "ti-circle-check", iconClass: "green", statusValue: "Active", subtext: "Click to filter" },
    { id: "inactive", label: "Inactive", icon: "ti-clock-pause", iconClass: "amber", statusValue: "Inactive", subtext: "Click to filter" },
    { id: "suspended", label: "Suspended", icon: "ti-ban", iconClass: "red", statusValue: "Suspended", subtext: "Click to filter" },
  ],
  columns: [
    { key: "name", label: "User", sortable: true },
    { key: "role", label: "Role", sortable: true },
    { key: "phone", label: "Phone", sortable: true },
    { key: "status", label: "Status", sortable: true },
    { key: "joined", label: "Joined On", sortable: true },
  ],
  fields: {
    name: { label: "Full Name", type: "text", required: true, placeholder: "e.g. John Smith" },
    email: { label: "Email Address", type: "email", required: true, placeholder: "user@medisync.com" },
    phone: { label: "Phone Number", type: "tel", required: true, placeholder: "e.g. +1 555 000 1234" },
    role: { label: "Role", type: "select", required: true, options: ["Patient", "Doctor", "Staff", "Admin"], defaultValue: "Patient" },
    location: { label: "Location", type: "text", placeholder: "e.g. New York, NY" },
    status: { label: "Status", type: "select", required: true, options: ["Active", "Inactive", "Suspended"], defaultValue: "Active" },
  },
  formRows: [["name", "email"], ["phone", "role"], ["location", "status"]],
  transformValues(values) {
    return { ...values, location: values.location || "-" };
  },
  renderRow(item, rowNumber) {
    const avatar = getAvatarColor(item.id);
    const roleClass = item.role === "Admin" ? "role-admin" : item.role === "Doctor" ? "role-doctor" : item.role === "Patient" ? "role-patient" : "role-staff";
    const pillClass = item.status === "Active" ? "pill-active" : item.status === "Inactive" ? "pill-inactive" : "pill-suspended";
    return `
      <tr>
        <td>${String(rowNumber).padStart(3, "0")}</td>
        <td>
          <div class="user-cell">
            <div class="user-avatar-sm" style="background:${avatar.bg};color:${avatar.color}">${getInitials(item.name)}</div>
            <div>
              <div class="user-info-name">${escapeHtml(item.name)}</div>
              <div class="user-info-email">${escapeHtml(item.email)}</div>
            </div>
          </div>
        </td>
        <td><span class="role-badge ${roleClass}">${escapeHtml(item.role)}</span></td>
        <td><span class="date-text">${escapeHtml(item.phone)}</span></td>
        <td><span class="status-pill ${pillClass}">${escapeHtml(item.status)}</span></td>
        <td><span class="date-text">${escapeHtml(item.joined)}</span></td>
        <td>
          <div class="action-group">
            <button class="act-btn view" type="button" data-record-action="view" data-id="${item.id}"><i class="ti ti-eye"></i></button>
            <button class="act-btn edit" type="button" data-record-action="edit" data-id="${item.id}"><i class="ti ti-edit"></i></button>
            <button class="act-btn del" type="button" data-record-action="delete" data-id="${item.id}"><i class="ti ti-trash"></i></button>
          </div>
        </td>
      </tr>
    `;
  },
  renderView(item) {
    const avatar = getAvatarColor(item.id);
    const roleClass = item.role === "Admin" ? "role-admin" : item.role === "Doctor" ? "role-doctor" : item.role === "Patient" ? "role-patient" : "role-staff";
    const pillClass = item.status === "Active" ? "pill-active" : item.status === "Inactive" ? "pill-inactive" : "pill-suspended";
    return `
      <div class="view-avatar-wrap">
        <div class="view-avatar" style="background:${avatar.bg};color:${avatar.color}">${getInitials(item.name)}</div>
        <div>
          <div class="view-avatar-name">${escapeHtml(item.name)}</div>
          <div class="view-avatar-email">${escapeHtml(item.email)}</div>
        </div>
      </div>
      <div class="view-grid">
        <div class="view-item"><div class="vi-label">Phone</div><div class="vi-value">${escapeHtml(item.phone)}</div></div>
        <div class="view-item"><div class="vi-label">Role</div><div class="vi-value"><span class="role-badge ${roleClass}">${escapeHtml(item.role)}</span></div></div>
        <div class="view-item"><div class="vi-label">Location</div><div class="vi-value">${escapeHtml(item.location)}</div></div>
        <div class="view-item"><div class="vi-label">Status</div><div class="vi-value"><span class="status-pill ${pillClass}">${escapeHtml(item.status)}</span></div></div>
        <div class="view-item" style="grid-column:1/-1"><div class="vi-label">Joined On</div><div class="vi-value">${escapeHtml(item.joined)}</div></div>
      </div>
    `;
  },
});

const NursePage = createManagementPage({
  key: "nurses",
  title: "Nurse Management",
  description: "View, manage and control all registered nurses in the system",
  entitySingular: "Nurse",
  entityPlural: "Nurses",
  searchPlaceholder: "Search nurses...",
  searchFields: ["name", "email", "department", "phone"],
  statusOptions: ["Active", "On Leave", "Inactive"],
  extraFilter: { label: "All Departments", field: "department", options: ["Emergency", "ICU", "Pediatrics", "Surgery", "Oncology", "General"] },
  statCards: [
    { id: "total", label: "Total Nurses", icon: "ti-stethoscope", iconClass: "blue", statusValue: "", subtext: "All registered" },
    { id: "active", label: "Active", icon: "ti-circle-check", iconClass: "green", statusValue: "Active", subtext: "Click to filter" },
    { id: "leave", label: "On Leave", icon: "ti-calendar-off", iconClass: "purple", statusValue: "On Leave", subtext: "Click to filter" },
    { id: "inactive", label: "Inactive", icon: "ti-clock-pause", iconClass: "amber", statusValue: "Inactive", subtext: "Click to filter" },
  ],
  columns: [
    { key: "name", label: "Nurse", sortable: true },
    { key: "department", label: "Department", sortable: true },
    { key: "shift", label: "Shift", sortable: true },
    { key: "status", label: "Status", sortable: true },
    { key: "joined", label: "Joined On", sortable: true },
  ],
  fields: {
    name: { label: "Full Name", type: "text", required: true, placeholder: "e.g. Jane Doe" },
    email: { label: "Email Address", type: "email", required: true, placeholder: "nurse@hospital.com" },
    phone: { label: "Phone Number", type: "tel", required: true, placeholder: "e.g. +1 555 000 1234" },
    department: { label: "Department", type: "select", required: true, options: ["Emergency", "ICU", "Pediatrics", "Surgery", "Oncology", "General"], defaultValue: "Emergency" },
    shift: { label: "Shift", type: "select", required: true, options: ["Morning", "Afternoon", "Night"], defaultValue: "Morning" },
    status: { label: "Status", type: "select", required: true, options: ["Active", "On Leave", "Inactive"], defaultValue: "Active" },
  },
  formRows: [["name", "email"], ["phone", "department"], ["shift", "status"]],
  renderRow(item, rowNumber) {
    const pillClass = item.status === "Active" ? "pill-active" : item.status === "On Leave" ? "pill-onleave" : "pill-inactive";
    const shiftIcon = item.shift === "Morning" ? "ti-sun" : item.shift === "Afternoon" ? "ti-sunset" : "ti-moon";
    return `
      <tr>
        <td>${String(rowNumber).padStart(3, "0")}</td>
        <td>
          <div class="nurse-name">${escapeHtml(item.name)}</div>
          <div class="nurse-email">${escapeHtml(item.email)}</div>
        </td>
        <td><span class="dept-badge">${escapeHtml(item.department)}</span></td>
        <td><span class="shift-badge"><i class="ti ${shiftIcon}"></i>${escapeHtml(item.shift)}</span></td>
        <td><span class="status-pill ${pillClass}">${escapeHtml(item.status)}</span></td>
        <td><span class="date-text">${escapeHtml(item.joined)}</span></td>
        <td>
          <div class="action-group">
            <button class="act-btn view" type="button" data-record-action="view" data-id="${item.id}"><i class="ti ti-eye"></i></button>
            <button class="act-btn edit" type="button" data-record-action="edit" data-id="${item.id}"><i class="ti ti-edit"></i></button>
            <button class="act-btn del" type="button" data-record-action="delete" data-id="${item.id}"><i class="ti ti-trash"></i></button>
          </div>
        </td>
      </tr>
    `;
  },
  renderView(item) {
    const pillClass = item.status === "Active" ? "pill-active" : item.status === "On Leave" ? "pill-onleave" : "pill-inactive";
    const shiftIcon = item.shift === "Morning" ? "ti-sun" : item.shift === "Afternoon" ? "ti-sunset" : "ti-moon";
    return `
      <div class="view-grid">
        <div class="view-item"><div class="vi-label">Nurse Name</div><div class="vi-value">${escapeHtml(item.name)}</div></div>
        <div class="view-item"><div class="vi-label">Email</div><div class="vi-value">${escapeHtml(item.email)}</div></div>
        <div class="view-item"><div class="vi-label">Phone</div><div class="vi-value">${escapeHtml(item.phone)}</div></div>
        <div class="view-item"><div class="vi-label">Department</div><div class="vi-value"><span class="dept-badge">${escapeHtml(item.department)}</span></div></div>
        <div class="view-item"><div class="vi-label">Shift</div><div class="vi-value"><span class="shift-badge"><i class="ti ${shiftIcon}"></i>${escapeHtml(item.shift)}</span></div></div>
        <div class="view-item"><div class="vi-label">Status</div><div class="vi-value"><span class="status-pill ${pillClass}">${escapeHtml(item.status)}</span></div></div>
        <div class="view-item" style="grid-column:1/-1"><div class="vi-label">Joined On</div><div class="vi-value">${escapeHtml(item.joined)}</div></div>
      </div>
    `;
  },
});

const PharmacyPage = createManagementPage({
  key: "pharmacies",
  title: "Pharmacy Management",
  description: "View, manage and control all registered pharmacies in the system",
  entitySingular: "Pharmacy",
  entityPlural: "Pharmacies",
  searchPlaceholder: "Search pharmacies...",
  searchFields: ["name", "email", "state"],
  statusOptions: ["Active", "Inactive", "Blocked"],
  extraFilter: { label: "All Roles", field: "role", options: ["Admin", "Manager"] },
  statCards: [
    { id: "total", label: "Total Pharmacies", icon: "ti-building-store", iconClass: "blue", statusValue: "", subtext: "All registered" },
    { id: "active", label: "Active", icon: "ti-circle-check", iconClass: "green", statusValue: "Active", subtext: "Click to filter" },
    { id: "inactive", label: "Inactive", icon: "ti-clock-pause", iconClass: "amber", statusValue: "Inactive", subtext: "Click to filter" },
    { id: "blocked", label: "Blocked", icon: "ti-ban", iconClass: "red", statusValue: "Blocked", subtext: "Click to filter" },
  ],
  columns: [
    { key: "name", label: "Pharmacy", sortable: true },
    { key: "state", label: "State", sortable: true },
    { key: "status", label: "Status", sortable: true },
    { key: "joined", label: "Joined On", sortable: true },
  ],
  fields: {
    name: { label: "Pharmacy Name", type: "text", required: true, placeholder: "e.g. CarePlus Pharmacy" },
    email: { label: "Email Address", type: "email", required: true, placeholder: "pharmacy@email.com" },
    state: { label: "State", type: "text", required: true, placeholder: "e.g. California" },
    role: { label: "Role", type: "select", required: true, options: ["Manager", "Admin"], defaultValue: "Manager" },
    status: { label: "Status", type: "select", required: true, options: ["Active", "Inactive", "Blocked"], defaultValue: "Active" },
  },
  formRows: [["name", "email"], ["state", "role"], ["status"]],
  renderRow(item, rowNumber) {
    const pillClass = item.status === "Active" ? "pill-active" : item.status === "Inactive" ? "pill-inactive" : "pill-blocked";
    return `
      <tr>
        <td>${String(rowNumber).padStart(3, "0")}</td>
        <td>
          <div class="pharmacy-name">${escapeHtml(item.name)}</div>
          <div class="pharmacy-email">${escapeHtml(item.email)}</div>
        </td>
        <td><span class="state-badge"><i class="ti ti-map-pin"></i>${escapeHtml(item.state)}</span></td>
        <td><span class="status-pill ${pillClass}">${escapeHtml(item.status)}</span></td>
        <td><span class="date-text">${escapeHtml(item.joined)}</span></td>
        <td>
          <div class="action-group">
            <button class="act-btn view" type="button" data-record-action="view" data-id="${item.id}"><i class="ti ti-eye"></i></button>
            <button class="act-btn edit" type="button" data-record-action="edit" data-id="${item.id}"><i class="ti ti-edit"></i></button>
            <button class="act-btn del" type="button" data-record-action="delete" data-id="${item.id}"><i class="ti ti-trash"></i></button>
          </div>
        </td>
      </tr>
    `;
  },
  renderView(item) {
    const pillClass = item.status === "Active" ? "pill-active" : item.status === "Inactive" ? "pill-inactive" : "pill-blocked";
    return `
      <div class="view-grid">
        <div class="view-item"><div class="vi-label">Pharmacy Name</div><div class="vi-value">${escapeHtml(item.name)}</div></div>
        <div class="view-item"><div class="vi-label">Email</div><div class="vi-value">${escapeHtml(item.email)}</div></div>
        <div class="view-item"><div class="vi-label">State</div><div class="vi-value">${escapeHtml(item.state)}</div></div>
        <div class="view-item"><div class="vi-label">Role</div><div class="vi-value">${escapeHtml(item.role)}</div></div>
        <div class="view-item"><div class="vi-label">Status</div><div class="vi-value"><span class="status-pill ${pillClass}">${escapeHtml(item.status)}</span></div></div>
        <div class="view-item"><div class="vi-label">Joined On</div><div class="vi-value">${escapeHtml(item.joined)}</div></div>
      </div>
    `;
  },
});

const InventoryPage = {
  render(root) {
    Shell.setTopbar({
      left: `<div class="topbar-date">${formatFullDate()}</div>`,
      right: `
        <button class="icon-btn" id="searchBtn" type="button" aria-label="Search"><i class="ti ti-search"></i></button>
        <button class="icon-btn" id="notifBtn" type="button" aria-label="Notifications"></button>
        <div class="admin-chip" id="adminChipBtn">
          <i class="ti ti-user-circle"></i>Admin
          <i class="ti ti-chevron-down" style="font-size:14px;color:var(--text-muted)"></i>
        </div>
      `,
    });

    root.innerHTML = `
      <div class="page-header">
        <div>
          <h1>Inventory</h1>
          <p>Manage medicines, stock levels, and suppliers</p>
        </div>
        <div class="header-actions">
          <button class="btn-ghost" id="inventoryExportBtn" type="button"><i class="ti ti-download"></i>Export</button>
          <div class="view-toggle inventory-view-toggle">
            <button class="view-btn active" id="inventoryListViewBtn" type="button"><i class="ti ti-list"></i></button>
            <button class="view-btn" id="inventoryGridViewBtn" type="button"><i class="ti ti-layout-grid"></i></button>
          </div>
        </div>
      </div>

      <section class="stats">
        <div class="stat-card" data-inventory-status="">
          <div class="stat-icon blue"><i class="ti ti-packages"></i></div>
          <div>
            <div class="stat-label">Total Items</div>
            <div class="stat-value" id="inventoryTotalCount">0</div>
            <div class="stat-sub">All tracked items</div>
          </div>
        </div>
        <div class="stat-card" data-inventory-status="In Stock">
          <div class="stat-icon green"><i class="ti ti-circle-check"></i></div>
          <div>
            <div class="stat-label">In Stock</div>
            <div class="stat-value" id="inventoryInStockCount">0</div>
            <div class="stat-sub">Click to filter</div>
          </div>
        </div>
        <div class="stat-card" data-inventory-status="Low Stock">
          <div class="stat-icon amber"><i class="ti ti-alert-triangle"></i></div>
          <div>
            <div class="stat-label">Low Stock</div>
            <div class="stat-value" id="inventoryLowStockCount">0</div>
            <div class="stat-sub">Click to filter</div>
          </div>
        </div>
        <div class="stat-card" data-inventory-status="Out of Stock">
          <div class="stat-icon red"><i class="ti ti-x"></i></div>
          <div>
            <div class="stat-label">Out of Stock</div>
            <div class="stat-value" id="inventoryOutOfStockCount">0</div>
            <div class="stat-sub">Click to filter</div>
          </div>
        </div>
      </section>

      <div class="table-panel" id="inventoryTablePanel">
        <div class="table-header">
          <div>
            <div class="table-title">All Inventory</div>
            <div class="table-sub" id="inventoryTableSubtitle">Showing all items</div>
          </div>
          <div class="table-actions">
            <select class="filter-select" id="inventoryCategoryFilter">
              <option value="">All Categories</option>
              <option value="Analgesic">Analgesic</option>
              <option value="Antibiotic">Antibiotic</option>
              <option value="Antacid">Antacid</option>
              <option value="Antihistamine">Antihistamine</option>
              <option value="Antidiabetic">Antidiabetic</option>
              <option value="Cardiovascular">Cardiovascular</option>
              <option value="Vitamin">Vitamin</option>
              <option value="Antiseptic">Antiseptic</option>
            </select>
            <select class="filter-select" id="inventoryStatusFilter">
              <option value="">All Status</option>
              <option value="In Stock">In Stock</option>
              <option value="Low Stock">Low Stock</option>
              <option value="Out of Stock">Out of Stock</option>
            </select>
            <div class="table-search-sm">
              <i class="ti ti-search"></i>
              <input type="text" id="inventorySearchInput" placeholder="Search inventory..." />
            </div>
            <button class="btn-primary" id="inventoryAddBtn" type="button"><i class="ti ti-plus"></i>Add New</button>
          </div>
        </div>
        <div class="table-wrap">
          <table>
            <thead>
              <tr>
                <th data-col="name">Medicine <i class="ti ti-selector sort-icon"></i></th>
                <th data-col="category">Category <i class="ti ti-selector sort-icon"></i></th>
                <th data-col="quantity">Stock <i class="ti ti-selector sort-icon"></i></th>
                <th>Unit</th>
                <th data-col="expiry">Expiry <i class="ti ti-selector sort-icon"></i></th>
                <th>Supplier</th>
                <th data-col="status">Status <i class="ti ti-selector sort-icon"></i></th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody id="inventoryTableBody"></tbody>
          </table>
          <div class="empty-state" id="inventoryEmptyState" style="display:none">
            <i class="ti ti-box-off"></i>
            <p>No items match your search or filters.</p>
          </div>
        </div>
        <div class="pagination">
          <div class="page-info" id="inventoryPageInfo"></div>
          <div class="page-btns" id="inventoryPageBtns"></div>
        </div>
      </div>

      <div class="grid-view" id="inventoryGridView"></div>

      <div class="modal-overlay" id="inventoryItemModal">
        <div class="modal">
          <div class="modal-header">
            <h3 id="inventoryModalTitle">Add Inventory Item</h3>
            <button class="modal-close" id="inventoryModalClose" type="button"><i class="ti ti-x"></i></button>
          </div>
          <div class="modal-body">
            <div class="form-row">
              <div class="form-group"><label class="form-label">Medicine Name *</label><input type="text" class="form-input" id="inventoryFieldName" placeholder="e.g. Paracetamol 500mg" /></div>
              <div class="form-group"><label class="form-label">Category *</label><select class="form-select" id="inventoryFieldCategory"><option value="">Select category</option><option>Analgesic</option><option>Antibiotic</option><option>Antacid</option><option>Antihistamine</option><option>Antidiabetic</option><option>Cardiovascular</option><option>Vitamin</option><option>Antiseptic</option></select></div>
            </div>
            <div class="form-row">
              <div class="form-group"><label class="form-label">Quantity *</label><input type="number" class="form-input" id="inventoryFieldQty" min="0" /></div>
              <div class="form-group"><label class="form-label">Unit</label><select class="form-select" id="inventoryFieldUnit"><option>Tablet</option><option>Capsule</option><option>Bottle</option><option>Vial</option><option>Sachet</option><option>Strip</option><option>Tube</option></select></div>
            </div>
            <div class="form-row">
              <div class="form-group"><label class="form-label">Expiry Date *</label><input type="date" class="form-input" id="inventoryFieldExpiry" /></div>
              <div class="form-group"><label class="form-label">Supplier</label><input type="text" class="form-input" id="inventoryFieldSupplier" placeholder="Supplier name" /></div>
            </div>
            <div class="form-row full">
              <div class="form-group"><label class="form-label">Notes</label><textarea class="form-textarea" id="inventoryFieldNotes" placeholder="Optional notes about this item..."></textarea></div>
            </div>
          </div>
          <div class="modal-footer">
            <button class="btn-ghost" id="inventoryModalCancel" type="button">Cancel</button>
            <button class="btn-primary" id="inventoryModalSave" type="button">Save Item</button>
          </div>
        </div>
      </div>

      <div class="modal-overlay" id="inventoryDeleteModal">
        <div class="modal" style="width:380px">
          <div class="modal-header">
            <h3>Confirm Delete</h3>
            <button class="modal-close" id="inventoryDeleteClose" type="button"><i class="ti ti-x"></i></button>
          </div>
          <div class="modal-body">
            <div class="delete-confirm-body">
              <i class="ti ti-trash"></i>
              <h4>Remove item?</h4>
              <p>Delete <strong id="inventoryDeleteName"></strong> from inventory.</p>
            </div>
          </div>
          <div class="modal-footer">
            <button class="btn-ghost" id="inventoryDeleteCancel" type="button">Cancel</button>
            <button class="btn-danger" id="inventoryDeleteConfirm" type="button">Delete</button>
          </div>
        </div>
      </div>
    `;

    this.bind();
    this.renderAll();
    if (pageState.inventory.viewMode === "grid") {
      $("inventoryGridViewBtn").click();
    }
  },

  getCategoryStyle(category) {
    return {
      Analgesic: { bg: "#eff6ff", color: "#1d4ed8", icon: "ti-pill" },
      Antibiotic: { bg: "#fdf4ff", color: "#7e22ce", icon: "ti-vaccine" },
      Antacid: { bg: "#f0fdf4", color: "#15803d", icon: "ti-stomach" },
      Antihistamine: { bg: "#fff7ed", color: "#c2410c", icon: "ti-lungs" },
      Antidiabetic: { bg: "#fef2f2", color: "#b91c1c", icon: "ti-droplet" },
      Cardiovascular: { bg: "#fdf2f8", color: "#be185d", icon: "ti-heart" },
      Vitamin: { bg: "#fffbeb", color: "#b45309", icon: "ti-apple" },
      Antiseptic: { bg: "#ecfeff", color: "#0e7490", icon: "ti-flask" },
    }[category] || { bg: "#f1f5f9", color: "#475569", icon: "ti-pill" };
  },

  getStatus(item) {
    if (item.quantity === 0) return "Out of Stock";
    if (item.quantity / item.maxQty < 0.25) return "Low Stock";
    return "In Stock";
  },

  getFiltered() {
    const state = pageState.inventory;
    const query = $("inventorySearchInput").value.toLowerCase().trim();
    const category = $("inventoryCategoryFilter").value;
    const status = $("inventoryStatusFilter").value;

    return store.inventory
      .filter((item) => {
        const matchQuery = !query || item.name.toLowerCase().includes(query) || item.id.toLowerCase().includes(query) || item.category.toLowerCase().includes(query);
        const matchCategory = !category || item.category === category;
        const matchStatus = !status || this.getStatus(item) === status;
        return matchQuery && matchCategory && matchStatus;
      })
      .sort((first, second) => {
        let left = first[state.sortCol];
        let right = second[state.sortCol];
        if (state.sortCol === "status") {
          left = this.getStatus(first);
          right = this.getStatus(second);
        }
        if (state.sortCol === "quantity") {
          return state.sortDir === "asc" ? left - right : right - left;
        }
        return state.sortDir === "asc" ? String(left).localeCompare(String(right)) : String(right).localeCompare(String(left));
      });
  },

  renderStats() {
    $("inventoryTotalCount").textContent = store.inventory.length;
    $("inventoryInStockCount").textContent = store.inventory.filter((item) => this.getStatus(item) === "In Stock").length;
    $("inventoryLowStockCount").textContent = store.inventory.filter((item) => this.getStatus(item) === "Low Stock").length;
    $("inventoryOutOfStockCount").textContent = store.inventory.filter((item) => this.getStatus(item) === "Out of Stock").length;
  },

  renderAll() {
    this.renderStats();
    this.renderTable();
  },

  renderTable() {
    const state = pageState.inventory;
    const filtered = this.getFiltered();
    const totalPages = Math.max(1, Math.ceil(filtered.length / state.pageSize));
    if (state.currentPage > totalPages) {
      state.currentPage = totalPages;
    }
    const slice = filtered.slice((state.currentPage - 1) * state.pageSize, state.currentPage * state.pageSize);

    $("inventoryTableSubtitle").textContent = `Showing ${filtered.length === 0 ? 0 : (state.currentPage - 1) * state.pageSize + 1}-${Math.min(state.currentPage * state.pageSize, filtered.length)} of ${filtered.length} items`;
    $("inventoryPageInfo").innerHTML = `Showing <strong>${slice.length}</strong> of <strong>${filtered.length}</strong> items`;

    if (!slice.length) {
      $("inventoryTableBody").innerHTML = "";
      $("inventoryEmptyState").style.display = "";
    } else {
      $("inventoryEmptyState").style.display = "none";
      $("inventoryTableBody").innerHTML = slice
        .map((item) => {
          const status = this.getStatus(item);
          const percentage = Math.round((item.quantity / item.maxQty) * 100);
          const barColor = status === "In Stock" ? "#16a34a" : status === "Low Stock" ? "#d97706" : "#ef4444";
          const style = this.getCategoryStyle(item.category);
          const expiry = new Date(item.expiry).toLocaleDateString("en-US", { month: "short", day: "numeric", year: "numeric" });
          return `
            <tr>
              <td><div class="med-name">${escapeHtml(item.name)}</div><div class="med-id">${escapeHtml(item.id)}</div></td>
              <td><span class="category-badge" style="background:${style.bg};color:${style.color}">${escapeHtml(item.category)}</span></td>
              <td><div class="stock-bar-wrap"><div class="stock-bar-bg"><div class="stock-bar-fill" style="width:${percentage}%;background:${barColor}"></div></div><span class="stock-qty">${item.quantity}</span></div></td>
              <td>${escapeHtml(item.unit)}</td>
              <td>${escapeHtml(expiry)}</td>
              <td>${escapeHtml(item.supplier)}</td>
              <td><span class="status-pill ${status.toLowerCase().replace(/ /g, "-")}">${status}</span></td>
              <td>
                <div class="action-btns">
                  <button class="action-btn" type="button" data-action="edit" data-id="${escapeHtml(item.id)}"><i class="ti ti-edit"></i></button>
                  <button class="action-btn danger" type="button" data-action="delete" data-id="${escapeHtml(item.id)}"><i class="ti ti-trash"></i></button>
                </div>
              </td>
            </tr>
          `;
        })
        .join("");
    }

    document.querySelectorAll("#inventoryTablePanel thead th[data-col]").forEach((header) => {
      header.classList.toggle("sorted", header.dataset.col === state.sortCol);
      const icon = header.querySelector(".sort-icon");
      if (icon) {
        icon.className = `ti sort-icon ${header.dataset.col === state.sortCol ? (state.sortDir === "asc" ? "ti-sort-ascending" : "ti-sort-descending") : "ti-selector"}`;
      }
    });

    this.renderPagination(totalPages);
    this.renderGrid(filtered);

    $("inventoryTableBody").querySelectorAll("[data-action]").forEach((button) => {
      button.addEventListener("click", () => {
        if (button.dataset.action === "edit") this.openForm(button.dataset.id);
        if (button.dataset.action === "delete") this.openDelete(button.dataset.id);
      });
    });
  },

  renderPagination(totalPages) {
    const state = pageState.inventory;
    let html = `<button class="page-btn" type="button" ${state.currentPage === 1 ? "disabled" : ""} data-page="${state.currentPage - 1}"><i class="ti ti-chevron-left"></i></button>`;
    for (let page = 1; page <= totalPages; page += 1) {
      if (totalPages > 6 && page > 2 && page < totalPages - 1 && Math.abs(page - state.currentPage) > 1) {
        if (page === 3 || page === totalPages - 2) {
          html += `<button class="page-btn" type="button" disabled>...</button>`;
        }
      } else {
        html += `<button class="page-btn ${page === state.currentPage ? "active" : ""}" type="button" data-page="${page}">${page}</button>`;
      }
    }
    html += `<button class="page-btn" type="button" ${state.currentPage === totalPages ? "disabled" : ""} data-page="${state.currentPage + 1}"><i class="ti ti-chevron-right"></i></button>`;
    $("inventoryPageBtns").innerHTML = html;
    $("inventoryPageBtns").querySelectorAll("[data-page]").forEach((button) => {
      button.addEventListener("click", () => {
        state.currentPage = Number(button.dataset.page);
        this.renderTable();
      });
    });
  },

  renderGrid(filtered) {
    const grid = $("inventoryGridView");
    if (!filtered.length) {
      grid.innerHTML = `<div class="empty-state" style="grid-column:1/-1"><i class="ti ti-box-off"></i><p>No items found.</p></div>`;
      return;
    }

    grid.innerHTML = filtered
      .map((item) => {
        const status = this.getStatus(item);
        const style = this.getCategoryStyle(item.category);
        return `
          <div class="grid-card" data-grid-id="${escapeHtml(item.id)}">
            <div class="gc-top">
              <div class="gc-icon" style="background:${style.bg};color:${style.color}"><i class="ti ${style.icon}"></i></div>
              <span class="status-pill ${status.toLowerCase().replace(/ /g, "-")}" style="font-size:11px">${status}</span>
            </div>
            <div class="gc-name">${escapeHtml(item.name)}</div>
            <div class="gc-id">${escapeHtml(item.id)}</div>
            <div class="gc-row"><span class="gc-label">Qty</span><span class="gc-val">${item.quantity} ${escapeHtml(item.unit)}s</span></div>
            <div class="gc-row"><span class="gc-label">Expiry</span><span class="gc-val">${escapeHtml(item.expiry)}</span></div>
          </div>
        `;
      })
      .join("");

    grid.querySelectorAll("[data-grid-id]").forEach((node) => {
      node.addEventListener("click", () => this.openForm(node.dataset.gridId));
    });
  },

  openForm(id = null) {
    const state = pageState.inventory;
    state.editingId = id;
    $("inventoryModalTitle").textContent = id ? "Edit Item" : "Add Inventory Item";
    $("inventoryModalSave").textContent = id ? "Save Changes" : "Save Item";

    ["inventoryFieldName", "inventoryFieldQty", "inventoryFieldSupplier", "inventoryFieldNotes"].forEach((fieldId) => {
      $(fieldId).value = "";
    });
    $("inventoryFieldCategory").value = "";
    $("inventoryFieldUnit").value = "Tablet";
    $("inventoryFieldExpiry").value = "";

    if (id) {
      const item = store.inventory.find((entry) => entry.id === id);
      $("inventoryFieldName").value = item.name;
      $("inventoryFieldCategory").value = item.category;
      $("inventoryFieldQty").value = item.quantity;
      $("inventoryFieldUnit").value = item.unit;
      $("inventoryFieldExpiry").value = item.expiry;
      $("inventoryFieldSupplier").value = item.supplier;
      $("inventoryFieldNotes").value = item.notes || "";
    }

    $("inventoryItemModal").classList.add("open");
  },

  closeForm() {
    $("inventoryItemModal").classList.remove("open");
  },

  saveForm() {
    const state = pageState.inventory;
    const name = $("inventoryFieldName").value.trim();
    const category = $("inventoryFieldCategory").value;
    const quantity = parseInt($("inventoryFieldQty").value, 10);
    const expiry = $("inventoryFieldExpiry").value;

    if (!name || !category || Number.isNaN(quantity) || !expiry) {
      showToast("Please fill in all required fields", "warning");
      return;
    }

    const payload = {
      name,
      category,
      quantity,
      unit: $("inventoryFieldUnit").value,
      expiry,
      supplier: $("inventoryFieldSupplier").value.trim() || "Unknown",
      notes: $("inventoryFieldNotes").value.trim(),
    };

    if (state.editingId) {
      const index = store.inventory.findIndex((item) => item.id === state.editingId);
      store.inventory[index] = { ...store.inventory[index], ...payload };
      showToast(`${name} updated successfully`, "success");
    } else {
      const newId = `MED-${String(store.inventory.length + 1).padStart(3, "0")}`;
      store.inventory.push({ id: newId, maxQty: Math.max(quantity * 2, 100), ...payload });
      showToast(`${name} added to inventory`, "success");
    }

    this.closeForm();
    this.renderAll();
  },

  openDelete(id) {
    pageState.inventory.deletingId = id;
    const item = store.inventory.find((entry) => entry.id === id);
    $("inventoryDeleteName").textContent = item.name;
    $("inventoryDeleteModal").classList.add("open");
  },

  closeDelete() {
    $("inventoryDeleteModal").classList.remove("open");
  },

  confirmDelete() {
    const item = store.inventory.find((entry) => entry.id === pageState.inventory.deletingId);
    store.inventory = store.inventory.filter((entry) => entry.id !== pageState.inventory.deletingId);
    this.closeDelete();
    this.renderAll();
    showToast(`${item.name} removed from inventory`, "error");
  },

  bind() {
    document.querySelectorAll("[data-inventory-status]").forEach((card) => {
      card.addEventListener("click", () => {
        $("inventoryStatusFilter").value = card.dataset.inventoryStatus;
        pageState.inventory.currentPage = 1;
        this.renderTable();
      });
    });

    $("inventorySearchInput").addEventListener("input", () => {
      pageState.inventory.currentPage = 1;
      this.renderTable();
    });
    $("inventoryCategoryFilter").addEventListener("change", () => {
      pageState.inventory.currentPage = 1;
      this.renderTable();
    });
    $("inventoryStatusFilter").addEventListener("change", () => {
      pageState.inventory.currentPage = 1;
      this.renderTable();
    });

    document.querySelectorAll("#inventoryTablePanel thead th[data-col]").forEach((header) => {
      header.addEventListener("click", () => {
        const column = header.dataset.col;
        if (pageState.inventory.sortCol === column) {
          pageState.inventory.sortDir = pageState.inventory.sortDir === "asc" ? "desc" : "asc";
        } else {
          pageState.inventory.sortCol = column;
          pageState.inventory.sortDir = "asc";
        }
        this.renderTable();
      });
    });

    $("inventoryListViewBtn").addEventListener("click", () => {
      pageState.inventory.viewMode = "list";
      $("inventoryListViewBtn").classList.add("active");
      $("inventoryGridViewBtn").classList.remove("active");
      $("inventoryTablePanel").style.display = "";
      $("inventoryGridView").classList.remove("active");
    });

    $("inventoryGridViewBtn").addEventListener("click", () => {
      pageState.inventory.viewMode = "grid";
      $("inventoryGridViewBtn").classList.add("active");
      $("inventoryListViewBtn").classList.remove("active");
      $("inventoryTablePanel").style.display = "none";
      $("inventoryGridView").classList.add("active");
      this.renderGrid(this.getFiltered());
    });

    $("inventoryAddBtn").addEventListener("click", () => this.openForm());
    $("inventoryExportBtn").addEventListener("click", () => showToast("Exporting inventory CSV...", "info"));
    $("inventoryModalClose").addEventListener("click", () => this.closeForm());
    $("inventoryModalCancel").addEventListener("click", () => this.closeForm());
    $("inventoryModalSave").addEventListener("click", () => this.saveForm());
    $("inventoryDeleteClose").addEventListener("click", () => this.closeDelete());
    $("inventoryDeleteCancel").addEventListener("click", () => this.closeDelete());
    $("inventoryDeleteConfirm").addEventListener("click", () => this.confirmDelete());

    ["inventoryItemModal", "inventoryDeleteModal"].forEach((id) => {
      $(id).addEventListener("click", (event) => {
        if (event.target === $(id)) {
          $(id).classList.remove("open");
        }
      });
    });
  },
};

const SettingsPage = {
  render(root) {
    Shell.setTopbar({
      left: `<div class="topbar-date">${formatFullDate()}</div>`,
      right: `
        <button class="icon-btn" id="notifBtn" type="button" aria-label="Notifications"></button>
        <div class="admin-chip" id="adminChipBtn">
          <i class="ti ti-user-circle"></i>Admin
          <i class="ti ti-chevron-down" style="font-size:14px;color:var(--text-muted)"></i>
        </div>
      `,
    });

    root.innerHTML = `
      <div class="page-header">
        <div class="breadcrumb">
          <a href="#dashboard">Dashboard</a>
          <i class="ti ti-chevron-right"></i>
          <span class="current">Settings</span>
        </div>
        <h1>Settings</h1>
        <p>Manage your account preferences and system configuration</p>
      </div>

      <div class="settings-layout">
        <div class="settings-nav">
          <div class="sn-item active" data-section="profile"><i class="ti ti-user"></i>Profile</div>
          <div class="sn-item" data-section="account"><i class="ti ti-shield-lock"></i>Account and Security</div>
          <div class="sn-item" data-section="notifications"><i class="ti ti-bell"></i>Notifications</div>
          <div class="sn-item" data-section="appearance"><i class="ti ti-palette"></i>Appearance</div>
          <div class="sn-item" data-section="system"><i class="ti ti-server"></i>System</div>
          <div class="sn-item" data-section="sessions"><i class="ti ti-device-laptop"></i>Sessions</div>
          <div class="sn-divider"></div>
          <div class="sn-item" data-section="danger" style="color:#dc2626"><i class="ti ti-alert-triangle" style="color:#dc2626"></i>Danger Zone</div>
        </div>

        <div class="settings-main">
          <div class="section-card visible" id="sec-profile">
            <div class="sc-header"><div class="sc-icon blue"><i class="ti ti-user"></i></div><div><div class="sc-title">Profile Information</div><div class="sc-desc">Update your personal details and display name</div></div></div>
            <div class="sc-body">
              <div class="avatar-upload">
                <div class="avatar-lg" id="settingsAvatarDisplay">AD</div>
                <div class="avatar-actions">
                  <button class="btn-sm primary" id="settingsUploadAvatar" type="button"><i class="ti ti-upload"></i>Upload photo</button>
                  <button class="btn-sm ghost" id="settingsRemoveAvatar" type="button"><i class="ti ti-trash"></i>Remove</button>
                  <input type="file" id="settingsAvatarInput" accept="image/*" style="display:none" />
                  <div class="form-hint">JPG, PNG up to 2MB</div>
                </div>
              </div>
              <div class="form-grid">
                <div class="form-group"><label class="form-label">First Name *</label><input class="form-input" type="text" value="Admin" /></div>
                <div class="form-group"><label class="form-label">Last Name *</label><input class="form-input" type="text" value="User" /></div>
                <div class="form-group"><label class="form-label">Email Address *</label><input class="form-input" type="email" value="admin@medisync.com" /></div>
                <div class="form-group"><label class="form-label">Phone Number</label><input class="form-input" type="tel" value="+1 (555) 012-3456" /></div>
                <div class="form-group"><label class="form-label">Role</label><input class="form-input" type="text" value="Super Admin" disabled /></div>
                <div class="form-group"><label class="form-label">Department</label><select class="form-input"><option>Administration</option><option>Clinical Operations</option><option>IT and Systems</option><option>Pharmacy</option></select></div>
                <div class="form-group" style="grid-column:1/-1"><label class="form-label">Bio</label><textarea class="form-input" rows="3" style="resize:vertical">Super Admin overseeing all Medisync operations and platform management.</textarea></div>
              </div>
            </div>
            <div class="save-bar"><span class="save-bar-left" id="settingsSave-profile">All changes saved</span><div class="save-bar-right"><button class="btn ghost" type="button" data-reset-section="profile">Reset</button><button class="btn primary" type="button" data-save-section="profile">Save changes</button></div></div>
          </div>

          <div class="section-card" id="sec-account">
            <div class="sc-header"><div class="sc-icon green"><i class="ti ti-shield-lock"></i></div><div><div class="sc-title">Account and Security</div><div class="sc-desc">Manage your password and two-factor authentication</div></div></div>
            <div class="sc-body">
              <div style="margin-bottom:20px">
                <div style="font-size:13.5px;font-weight:600;margin-bottom:14px">Change Password</div>
                <div class="form-grid full">
                  <div class="form-group"><label class="form-label">Current Password</label><input class="form-input" type="password" /></div>
                  <div class="form-group"><label class="form-label">New Password</label><input class="form-input" type="password" id="settingsNewPwd" placeholder="At least 8 characters" /></div>
                  <div class="form-group"><label class="form-label">Confirm New Password</label><input class="form-input" type="password" /></div>
                </div>
                <div style="margin-top:10px;display:flex;gap:8px;flex-wrap:wrap">
                  <span id="pwd-len" class="form-hint"><i class="ti ti-circle" style="font-size:11px"></i>8+ characters</span>
                  <span id="pwd-upper" class="form-hint"><i class="ti ti-circle" style="font-size:11px"></i>Uppercase letter</span>
                  <span id="pwd-num" class="form-hint"><i class="ti ti-circle" style="font-size:11px"></i>Number</span>
                  <span id="pwd-sym" class="form-hint"><i class="ti ti-circle" style="font-size:11px"></i>Symbol</span>
                </div>
              </div>
            </div>
            <div class="save-bar"><span class="save-bar-left" id="settingsSave-account">Changes unsaved</span><div class="save-bar-right"><button class="btn ghost" type="button" data-reset-section="account">Reset</button><button class="btn primary" type="button" data-save-section="account">Save changes</button></div></div>
          </div>

          <div class="section-card" id="sec-notifications">
            <div class="sc-header"><div class="sc-icon amber"><i class="ti ti-bell"></i></div><div><div class="sc-title">Notification Preferences</div><div class="sc-desc">Choose what you want to be notified about</div></div></div>
            <div class="sc-body">
              ${this.renderToggle("New User Registrations", "Notify when a new user joins the platform", true)}
              ${this.renderToggle("Inventory Low Stock Alerts", "Alert when items fall below threshold", true)}
              ${this.renderToggle("Pharmacy Status Changes", "Notify on pharmacy activation or blocking", true)}
              ${this.renderToggle("Nurse Shift Updates", "Changes to nurse schedules and assignments", false)}
            </div>
            <div class="save-bar"><span class="save-bar-left" id="settingsSave-notifications">All changes saved</span><div class="save-bar-right"><button class="btn ghost" type="button" data-reset-section="notifications">Reset</button><button class="btn primary" type="button" data-save-section="notifications">Save changes</button></div></div>
          </div>

          <div class="section-card" id="sec-appearance">
            <div class="sc-header"><div class="sc-icon purple"><i class="ti ti-palette"></i></div><div><div class="sc-title">Appearance</div><div class="sc-desc">Customize how Medisync looks for you</div></div></div>
            <div class="sc-body">
              <div class="radio-group" id="themeGroup">
                <div class="radio-item selected" data-theme="light"><input type="radio" checked /><div class="radio-text"><div class="radio-title">Light</div><div class="radio-subtitle">Clean white interface</div></div><i class="ti ti-sun"></i></div>
                <div class="radio-item" data-theme="dark"><input type="radio" /><div class="radio-text"><div class="radio-title">Dark</div><div class="radio-subtitle">Low-light friendly</div></div><i class="ti ti-moon"></i></div>
                <div class="radio-item" data-theme="system"><input type="radio" /><div class="radio-text"><div class="radio-title">System</div><div class="radio-subtitle">Follow OS preference</div></div><i class="ti ti-device-laptop"></i></div>
              </div>
              <div class="form-divider" style="margin:20px 0"></div>
              <div class="color-palette">
                <div class="color-swatch selected" style="background:#3b5bdb" data-color="#3b5bdb"></div>
                <div class="color-swatch" style="background:#0891b2" data-color="#0891b2"></div>
                <div class="color-swatch" style="background:#16a34a" data-color="#16a34a"></div>
                <div class="color-swatch" style="background:#d97706" data-color="#d97706"></div>
                <div class="color-swatch" style="background:#dc2626" data-color="#dc2626"></div>
                <div class="color-swatch" style="background:#7c3aed" data-color="#7c3aed"></div>
              </div>
            </div>
            <div class="save-bar"><span class="save-bar-left" id="settingsSave-appearance">All changes saved</span><div class="save-bar-right"><button class="btn ghost" type="button" data-reset-section="appearance">Reset</button><button class="btn primary" type="button" data-save-section="appearance">Save changes</button></div></div>
          </div>

          <div class="section-card" id="sec-system">
            <div class="sc-header"><div class="sc-icon cyan"><i class="ti ti-server"></i></div><div><div class="sc-title">System Configuration</div><div class="sc-desc">Platform-wide settings and operational preferences</div></div></div>
            <div class="sc-body">
              <div class="form-grid">
                <div class="form-group"><label class="form-label">Platform Name</label><input class="form-input" type="text" value="Medisync" /></div>
                <div class="form-group"><label class="form-label">Support Email</label><input class="form-input" type="email" value="support@medisync.com" /></div>
                <div class="form-group"><label class="form-label">Language</label><select class="form-input"><option>English (US)</option><option>English (UK)</option><option>Spanish</option></select></div>
                <div class="form-group"><label class="form-label">Session Timeout</label><select class="form-input"><option>15 minutes</option><option>30 minutes</option><option selected>1 hour</option></select></div>
              </div>
              <div class="form-divider" style="margin:20px 0"></div>
              ${this.renderToggle("Maintenance Mode", "Temporarily restrict access for non-admin users", false)}
              ${this.renderToggle("Automatic Daily Backups", "Backup system data every day at midnight", true)}
              ${this.renderToggle("Audit Logging", "Log all admin actions for compliance tracking", true)}
              ${this.renderToggle("Allow New Registrations", "Let new users register on the platform", true)}
            </div>
            <div class="save-bar"><span class="save-bar-left" id="settingsSave-system">All changes saved</span><div class="save-bar-right"><button class="btn ghost" type="button" data-reset-section="system">Reset</button><button class="btn primary" type="button" data-save-section="system">Save changes</button></div></div>
          </div>

          <div class="section-card" id="sec-sessions">
            <div class="sc-header"><div class="sc-icon blue"><i class="ti ti-device-laptop"></i></div><div><div class="sc-title">Active Sessions</div><div class="sc-desc">Devices currently logged into your account</div></div></div>
            <div class="sc-body" id="settingsSessions">
              <div class="session-item"><div class="session-icon"><i class="ti ti-device-laptop"></i></div><div class="session-info"><div class="session-name">MacBook Pro - Chrome 124</div><div class="session-meta">Kolkata, IN - Active now</div></div><span class="session-badge current">Current</span></div>
              <div class="session-item"><div class="session-icon"><i class="ti ti-device-mobile"></i></div><div class="session-info"><div class="session-name">iPhone 15 - Safari Mobile</div><div class="session-meta">Kolkata, IN - 2 hours ago</div></div><button class="btn-sm danger" type="button" data-revoke-device="iPhone 15">Revoke</button></div>
              <div class="session-item"><div class="session-icon"><i class="ti ti-device-desktop"></i></div><div class="session-info"><div class="session-name">Windows PC - Edge 120</div><div class="session-meta">Mumbai, IN - 3 days ago</div></div><button class="btn-sm danger" type="button" data-revoke-device="Windows PC">Revoke</button></div>
            </div>
            <div class="save-bar"><span class="save-bar-left">3 active sessions</span><div class="save-bar-right"><button class="btn danger" type="button" id="settingsRevokeAll">Revoke all other sessions</button></div></div>
          </div>

          <div class="section-card" id="sec-danger">
            <div class="sc-header"><div class="sc-icon red"><i class="ti ti-alert-triangle"></i></div><div><div class="sc-title">Danger Zone</div><div class="sc-desc">Irreversible actions - proceed with caution</div></div></div>
            <div class="sc-body">
              <div class="danger-item"><div><div class="danger-title">Export All Data</div><div class="danger-desc">Download a full export of all platform data as JSON</div></div><button class="btn ghost" type="button" id="settingsExportData">Export</button></div>
              <div class="danger-item"><div><div class="danger-title">Clear Audit Logs</div><div class="danger-desc">Permanently delete all audit log entries.</div></div><button class="btn danger" type="button" data-danger-action="clearLogs">Clear Logs</button></div>
              <div class="danger-item"><div><div class="danger-title">Reset Platform Settings</div><div class="danger-desc">Restore all system settings to factory defaults.</div></div><button class="btn danger" type="button" data-danger-action="resetSettings">Reset</button></div>
              <div class="danger-item"><div><div class="danger-title">Deactivate Account</div><div class="danger-desc">Disable this admin account immediately.</div></div><button class="btn danger" type="button" data-danger-action="deactivate">Deactivate</button></div>
            </div>
          </div>
        </div>
      </div>

      <div class="modal-overlay" id="settingsDangerModal">
        <div class="modal">
          <div class="modal-header">
            <h3 id="settingsDangerTitle">Confirm Action</h3>
            <button class="modal-close" id="settingsDangerClose" type="button"><i class="ti ti-x"></i></button>
          </div>
          <div class="modal-body"><p id="settingsDangerBody">Are you sure you want to proceed?</p></div>
          <div class="modal-footer">
            <button class="btn ghost" id="settingsDangerCancel" type="button">Cancel</button>
            <button class="btn danger" id="settingsDangerConfirm" type="button">Confirm</button>
          </div>
        </div>
      </div>
    `;

    this.bind();
  },

  renderToggle(label, description, checked) {
    return `
      <div class="toggle-row">
        <div class="toggle-info">
          <div class="toggle-label">${label}</div>
          <div class="toggle-desc">${description}</div>
        </div>
        <label class="toggle"><input type="checkbox" ${checked ? "checked" : ""} /><span class="toggle-slider"></span></label>
      </div>
    `;
  },

  bind() {
    let pendingDangerAction = null;
    const dangerCopy = {
      clearLogs: { title: "Clear Audit Logs", body: "This will permanently delete all audit log entries." },
      resetSettings: { title: "Reset Platform Settings", body: "All system settings will be restored to defaults." },
      deactivate: { title: "Deactivate Account", body: "Your admin account will be disabled immediately." },
      revokeAll: { title: "Revoke All Other Sessions", body: "All active sessions except this one will be terminated." },
    };

    document.querySelectorAll(".sn-item[data-section]").forEach((node) => {
      node.addEventListener("click", () => {
        document.querySelectorAll(".sn-item").forEach((item) => item.classList.remove("active"));
        document.querySelectorAll(".section-card").forEach((card) => card.classList.remove("visible"));
        node.classList.add("active");
        $(`sec-${node.dataset.section}`).classList.add("visible");
      });
    });

    $("settingsUploadAvatar").addEventListener("click", () => $("settingsAvatarInput").click());
    $("settingsAvatarInput").addEventListener("change", (event) => {
      const file = event.target.files[0];
      if (!file) return;
      if (file.size > 2 * 1024 * 1024) {
        showToast("Image must be under 2MB", "warning");
        return;
      }
      const reader = new FileReader();
      reader.onload = (loadEvent) => {
        $("settingsAvatarDisplay").innerHTML = `<img src="${loadEvent.target.result}" alt="Avatar" />`;
        showToast("Profile photo updated", "success");
      };
      reader.readAsDataURL(file);
    });

    $("settingsRemoveAvatar").addEventListener("click", () => {
      $("settingsAvatarDisplay").textContent = "AD";
      showToast("Profile photo removed", "info");
    });

    $("settingsNewPwd").addEventListener("input", (event) => {
      const value = event.target.value;
      const checks = {
        "pwd-len": value.length >= 8,
        "pwd-upper": /[A-Z]/.test(value),
        "pwd-num": /[0-9]/.test(value),
        "pwd-sym": /[^A-Za-z0-9]/.test(value),
      };
      Object.entries(checks).forEach(([id, passed]) => {
        const node = $(id);
        node.style.color = passed ? "var(--accent)" : "";
        node.querySelector("i").className = `ti ${passed ? "ti-circle-check" : "ti-circle"}`;
      });
    });

    document.querySelectorAll("#themeGroup .radio-item").forEach((item) => {
      item.addEventListener("click", () => {
        document.querySelectorAll("#themeGroup .radio-item").forEach((node) => node.classList.remove("selected"));
        item.classList.add("selected");
        showToast(`Theme set to ${item.dataset.theme}`, "success");
      });
    });

    document.querySelectorAll(".color-swatch").forEach((swatch) => {
      swatch.addEventListener("click", () => {
        document.querySelectorAll(".color-swatch").forEach((node) => node.classList.remove("selected"));
        swatch.classList.add("selected");
        document.documentElement.style.setProperty("--accent", swatch.dataset.color);
        document.documentElement.style.setProperty("--accent-mid", swatch.dataset.color);
        document.documentElement.style.setProperty("--accent-light", `${swatch.dataset.color}18`);
        showToast("Accent color updated", "success");
      });
    });

    document.querySelectorAll("[data-save-section]").forEach((button) => {
      button.addEventListener("click", () => {
        const key = button.dataset.saveSection;
        const status = $(`settingsSave-${key}`);
        status.textContent = "Saving...";
        setTimeout(() => {
          status.textContent = "All changes saved";
          showToast("Settings saved successfully", "success");
        }, 600);
      });
    });

    document.querySelectorAll("[data-reset-section]").forEach((button) => {
      button.addEventListener("click", () => {
        const key = button.dataset.resetSection;
        const status = $(`settingsSave-${key}`);
        status.textContent = "Changes discarded";
        showToast("Changes discarded", "info");
        setTimeout(() => {
          status.textContent = "All changes saved";
        }, 1500);
      });
    });

    document.querySelectorAll("[data-revoke-device]").forEach((button) => {
      button.addEventListener("click", () => {
        button.closest(".session-item").remove();
        showToast(`Session revoked: ${button.dataset.revokeDevice}`, "warning");
      });
    });

    $("settingsRevokeAll").addEventListener("click", () => openDanger("revokeAll"));
    $("settingsExportData").addEventListener("click", () => showToast("Preparing data export...", "info"));

    function openDanger(action) {
      pendingDangerAction = action;
      $("settingsDangerTitle").textContent = dangerCopy[action].title;
      $("settingsDangerBody").textContent = dangerCopy[action].body;
      $("settingsDangerModal").classList.add("open");
    }

    function closeDanger() {
      $("settingsDangerModal").classList.remove("open");
      pendingDangerAction = null;
    }

    document.querySelectorAll("[data-danger-action]").forEach((button) => {
      button.addEventListener("click", () => openDanger(button.dataset.dangerAction));
    });

    ["settingsDangerClose", "settingsDangerCancel"].forEach((id) => {
      $(id).addEventListener("click", closeDanger);
    });
    $("settingsDangerModal").addEventListener("click", (event) => {
      if (event.target === $("settingsDangerModal")) {
        closeDanger();
      }
    });
    $("settingsDangerConfirm").addEventListener("click", () => {
      const action = pendingDangerAction;
      closeDanger();
      const message = {
        clearLogs: "Audit logs cleared.",
        resetSettings: "Settings reset to defaults.",
        deactivate: "Account deactivated.",
        revokeAll: "All other sessions revoked.",
      }[action] || "Action completed.";
      showToast(message, "danger");
    });
  },
};

const routes = {
  dashboard: DashboardPage,
  users: UserPage,
  nurses: NursePage,
  pharmacies: PharmacyPage,
  inventory: InventoryPage,
  settings: SettingsPage,
};

const App = {
  init() {
    $("profileTrigger").addEventListener("click", (event) => {
      event.stopPropagation();
      $("profileDropdown").classList.toggle("open");
      $("notifPanel").classList.remove("open");
    });

    $("logoutBtn").addEventListener("click", () => this.logout());
    $("dropdownLogout").addEventListener("click", () => this.logout());
    $("clearNotifs").addEventListener("click", () => Shell.markAllNotificationsRead());
    $("searchClose").addEventListener("click", () => Shell.closeSearch());
    $("searchOverlay").addEventListener("click", (event) => {
      if (event.target === $("searchOverlay")) {
        Shell.closeSearch();
      }
    });
    $("globalSearchInput").addEventListener("input", (event) => Shell.runSearch(event.target.value));
    document.querySelectorAll("[data-shell-action]").forEach((item) => {
      item.addEventListener("click", () => {
        $("profileDropdown").classList.remove("open");
        if (item.dataset.shellAction === "settings") {
          this.navigateTo("settings");
          return;
        }
        showToast(`${item.textContent.trim()} is coming soon`, "info");
      });
    });

    $("profileDropdown").addEventListener("click", (event) => event.stopPropagation());
    $("notifPanel").addEventListener("click", (event) => event.stopPropagation());

    document.addEventListener("click", () => {
      $("notifPanel").classList.remove("open");
      $("profileDropdown").classList.remove("open");
    });

    document.addEventListener("keydown", (event) => {
      if (event.key === "Escape") {
        this.closeOpenSurfaces();
      }
    });

    window.addEventListener("hashchange", () => this.renderCurrentRoute());
    this.renderCurrentRoute();
  },

  navigateTo(route) {
    window.location.hash = route;
  },

  getCurrentRoute() {
    const route = window.location.hash.replace("#", "") || "dashboard";
    if (route === "analytics") {
      showToast("Analytics page is not available yet. Opening dashboard.", "info");
      return "dashboard";
    }
    return routes[route] ? route : "dashboard";
  },

  renderCurrentRoute() {
    const route = this.getCurrentRoute();
    if (window.location.hash.replace("#", "") !== route) {
      window.location.hash = route;
      return;
    }
    document.querySelectorAll(".nav-item").forEach((item) => item.classList.toggle("active", item.dataset.route === route));
    routes[route].render($("pageRoot"));
  },

  closeOpenSurfaces() {
    $("searchOverlay").classList.remove("open");
    $("notifPanel").classList.remove("open");
    $("profileDropdown").classList.remove("open");
    document.querySelectorAll(".modal-overlay.open").forEach((modal) => modal.classList.remove("open"));
  },

  logout() {
    showToast("Signing out...", "info");
    setTimeout(() => {
      document.body.style.transition = "opacity .4s";
      document.body.style.opacity = "0";
    }, 500);
  },
};

App.init();
