async function loadFamilyMembers() {
  if (!currentUser) return;
  try {
    const res = await fetch(`${API_URL}/family/list?userId=${currentUser.id}`);
    familyMembers = await res.json();

    const tbody = document.getElementById("family-list-body");
    tbody.innerHTML = "";

    if (familyMembers.length === 0) {
      tbody.innerHTML = "<tr><td colspan='4' style='color:#64748b;'>No family members registered yet.</td></tr>";
      return;
    }

    familyMembers.forEach(m => {
      tbody.innerHTML += `
        <tr>
          <td><b>${m.fullName}</b></td>
          <td>${m.relationship}</td>
          <td>${m.age}</td>
          <td><button onclick="deleteFamilyMember(${m.id})" class="btn btn-danger btn-sm">Delete</button></td>
        </tr>
      `;
    });
  } catch (err) {
    console.error("Error loading family members:", err);
  }
}

async function addFamilyMember() {
  const name = document.getElementById("family-name").value.trim();
  const relation = document.getElementById("family-relation").value;
  const age = document.getElementById("family-age").value;

  if (!name || !age) {
    alert("Please enter full name and age.");
    return;
  }

  const payload = {
    userId: currentUser.id,
    fullName: name,
    relationship: relation,
    age: parseInt(age)
  };

  try {
    const res = await fetch(`${API_URL}/family/add`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    if (res.ok) {
      document.getElementById("family-name").value = "";
      document.getElementById("family-age").value = "";
      loadFamilyMembers();
    } else {
      alert("Error adding family member.");
    }
  } catch (err) {
    alert("Server error.");
  }
}

async function deleteFamilyMember(id) {
  if (!confirm("Remove this family member?")) return;
  try {
    const res = await fetch(`${API_URL}/family/delete/${id}`, { method: "DELETE" });
    if (res.ok) {
      loadFamilyMembers();
    }
  } catch (err) {
    alert("Error deleting family member.");
  }
}
