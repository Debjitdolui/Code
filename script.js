const modal = document.getElementById("medicineModal");

let editRow = null;

/* Open Modal */

function openModal() {
  modal.style.display = "flex";

  document.getElementById("modalTitle").innerText = "Add Medicine";

  clearForm();

  editRow = null;
}

/* Close Modal */

function closeModal() {
  modal.style.display = "none";
}

/* Clear Form */

function clearForm() {
  document.getElementById("medicineName").value = "";
  document.getElementById("medicineCategory").value = "Pain Relief";
  document.getElementById("medicineStock").value = "";
  document.getElementById("medicinePrice").value = "";
}

/* Save Medicine */

function saveMedicine() {
  const name = document.getElementById("medicineName").value;

  const category = document.getElementById("medicineCategory").value;

  const stock = document.getElementById("medicineStock").value;

  const price = document.getElementById("medicinePrice").value;

  if (name === "" || stock === "" || price === "") {
    alert("Please fill all fields");
    return;
  }

  const table = document.getElementById("medicineTable");

  const status =
    stock < 50
      ? '<span class="status low">Low Stock</span>'
      : '<span class="status stock">In Stock</span>';

  let tagClass = "blue";

  if (category === "Antibiotic") {
    tagClass = "purple";
  }

  if (editRow) {
    editRow.cells[0].innerText = name;

    editRow.cells[1].innerHTML = `<span class="tag ${tagClass}">
        ${category}
        </span>`;

    editRow.cells[2].innerText = stock;

    editRow.cells[3].innerText = `₹${price}`;

    editRow.cells[4].innerHTML = status;
  } else {
    const row = table.insertRow();

    row.innerHTML = `
        <td>${name}</td>

        <td>
            <span class="tag ${tagClass}">
            ${category}
            </span>
        </td>

        <td>${stock}</td>

        <td>₹${price}</td>

        <td>${status}</td>

        <td class="action-buttons">

            <button class="edit-btn"
            onclick="editMedicine(this)">
                <i class="fa-solid fa-pen"></i>
            </button>

            <button class="delete-btn"
            onclick="deleteMedicine(this)">
                <i class="fa-solid fa-trash"></i>
            </button>

        </td>
        `;
  }

  updateCounts();

  closeModal();
}

/* Edit */

function editMedicine(button) {
  editRow = button.parentElement.parentElement;

  document.getElementById("medicineName").value = editRow.cells[0].innerText;

  document.getElementById("medicineCategory").value =
    editRow.cells[1].innerText;

  document.getElementById("medicineStock").value = editRow.cells[2].innerText;

  document.getElementById("medicinePrice").value =
    editRow.cells[3].innerText.replace("₹", "");

  document.getElementById("modalTitle").innerText = "Update Medicine";

  modal.style.display = "flex";
}

/* Delete */

function deleteMedicine(button) {
  if (confirm("Delete this medicine?")) {
    const row = button.parentElement.parentElement;

    row.remove();

    updateCounts();
  }
}

/* Search */

document.getElementById("searchInput").addEventListener("keyup", function () {
  const value = this.value.toLowerCase();

  const rows = document.querySelectorAll("#medicineTable tr");

  rows.forEach((row) => {
    const text = row.innerText.toLowerCase();

    row.style.display = text.includes(value) ? "" : "none";
  });
});

/* Update Dashboard Counts */

function updateCounts() {
  const rows = document.querySelectorAll("#medicineTable tr");

  document.getElementById("totalMedicine").innerText = rows.length;

  let lowStock = 0;

  rows.forEach((row) => {
    const stock = parseInt(row.cells[2].innerText);

    if (stock < 50) {
      lowStock++;
    }
  });

  document.getElementById("lowStock").innerText = lowStock;
}
