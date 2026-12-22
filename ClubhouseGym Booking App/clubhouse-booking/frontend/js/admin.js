async function loadAdminData() {
  if (!currentUser || currentUser.role !== "ADMIN") return;

  try {
    const [membersRes, hallRes, gymRes] = await Promise.all([
      fetch(`${API_URL}/admin/members`),
      fetch(`${API_URL}/admin/hall-bookings`),
      fetch(`${API_URL}/admin/gym-registrations`)
    ]);

    const members = await membersRes.json();
    const hallBookings = await hallRes.json();
    const gymRegistrations = await gymRes.json();

    const memberTbody = document.getElementById("admin-members-body");
    memberTbody.innerHTML = "";
    members.forEach(m => {
      memberTbody.innerHTML += `
        <tr>
          <td><b>${m.villaNo}</b></td>
          <td>${m.fullName}</td>
          <td>${m.email}</td>
          <td>${m.phone || '-'}</td>
          <td><span class="badge ${m.role === 'ADMIN' ? 'badge-blue' : 'badge-green'}">${m.role}</span></td>
          <td>
            ${m.role !== 'ADMIN' ? `<button onclick="deleteMemberByAdmin(${m.id})" class="btn btn-danger btn-sm">Remove</button>` : 'Committee'}
          </td>
        </tr>
      `;
    });

    const hallTbody = document.getElementById("admin-hall-body");
    if (hallTbody) {
      hallTbody.innerHTML = "";
      if (hallBookings.length === 0) {
        hallTbody.innerHTML = "<tr><td colspan='7' style='color:#64748b;'>No community hall bookings found.</td></tr>";
      } else {
        hallBookings.forEach(b => {
          hallTbody.innerHTML += `
            <tr>
              <td><b>${b.user ? b.user.villaNo : '-'}</b></td>
              <td>${b.user ? b.user.fullName : '-'}</td>
              <td>${b.bookingDate}</td>
              <td>${b.startTime.slice(0,5)} - ${b.endTime.slice(0,5)}</td>
              <td>${b.purpose}</td>
              <td><span class="badge ${b.status === 'CONFIRMED' ? 'badge-green' : 'badge-red'}">${b.status}</span></td>
              <td>
                ${b.status === 'CONFIRMED' ? `<button onclick="cancelHallByAdmin(${b.id})" class="btn btn-danger btn-sm">Cancel</button>` : '-'}
              </td>
            </tr>
          `;
        });
      }
    }

    const gymTbody = document.getElementById("admin-gym-body");
    if (gymTbody) {
      gymTbody.innerHTML = "";
      if (gymRegistrations.length === 0) {
        gymTbody.innerHTML = "<tr><td colspan='7' style='color:#64748b;'>No gym registrations found.</td></tr>";
      } else {
        gymRegistrations.forEach(g => {
          const person = g.beneficiaryType === 'SELF' ? (g.user ? g.user.fullName : 'Self') : (g.familyMember ? `${g.familyMember.fullName} (Family)` : 'Family');
          gymTbody.innerHTML += `
            <tr>
              <td><b>${g.user ? g.user.villaNo : '-'}</b></td>
              <td>${g.user ? g.user.fullName : '-'}</td>
              <td>${g.monthYear}</td>
              <td>${g.gymSlot ? formatSlotRange(g.gymSlot.startTime, g.gymSlot.endTime) : '-'}</td>
              <td>${person}</td>
              <td><span class="badge ${g.status === 'CONFIRMED' ? 'badge-green' : 'badge-red'}">${g.status}</span></td>
              <td>
                ${g.status === 'CONFIRMED' ? `<button onclick="cancelGymByAdmin(${g.id})" class="btn btn-danger btn-sm">Cancel</button>` : '-'}
              </td>
            </tr>
          `;
        });
      }
    }

  } catch (err) {
    console.error("Error loading admin roster:", err);
  }
}

async function addMemberByAdmin() {
  const payload = {
    villaNo: document.getElementById("adm-villa").value.trim(),
    fullName: document.getElementById("adm-name").value.trim(),
    email: document.getElementById("adm-email").value.trim(),
    password: document.getElementById("adm-pass").value.trim(),
    phone: document.getElementById("adm-phone").value.trim(),
    role: "MEMBER"
  };

  if (!payload.villaNo || !payload.fullName || !payload.email || !payload.password) {
    alert("Please fill in all required fields.");
    return;
  }

  try {
    const res = await fetch(`${API_URL}/admin/members`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    if (res.ok) {
      alert("✓ Villa member added successfully!");
      document.getElementById("adm-villa").value = "";
      document.getElementById("adm-name").value = "";
      document.getElementById("adm-email").value = "";
      document.getElementById("adm-pass").value = "";
      document.getElementById("adm-phone").value = "";
      loadAdminData();
    } else {
      const err = await res.text();
      alert("❌ " + (err || "Error adding member."));
    }
  } catch (err) {
    alert("Server connection error.");
  }
}

async function deleteMemberByAdmin(id) {
  if (!confirm("Are you sure you want to remove this villa member?")) return;
  try {
    const res = await fetch(`${API_URL}/admin/members/${id}`, { method: "DELETE" });
    if (res.ok) {
      alert("Member removed successfully.");
      loadAdminData();
    } else {
      const err = await res.text();
      alert("❌ " + err);
    }
  } catch (err) {
    alert("Error removing member.");
  }
}

async function cancelHallByAdmin(id) {
  if (!confirm("Admin Action: Cancel this community hall booking?")) return;
  try {
    await fetch(`${API_URL}/hall/cancel/${id}`, { method: "PUT" });
    loadAdminData();
  } catch (err) {
    alert("Error cancelling hall booking.");
  }
}

async function cancelGymByAdmin(id) {
  if (!confirm("Admin Action: Cancel this gym registration?")) return;
  try {
    await fetch(`${API_URL}/gym/cancel/${id}`, { method: "PUT" });
    loadAdminData();
  } catch (err) {
    alert("Error cancelling gym registration.");
  }
}
