async function loadMyBookings() {
  if (!currentUser) return;

  try {
    const [hallRes, gymRes] = await Promise.all([
      fetch(`${API_URL}/hall/my-bookings?userId=${currentUser.id}`),
      fetch(`${API_URL}/gym/my-registrations?userId=${currentUser.id}`)
    ]);

    const hallBookings = await hallRes.json();
    const gymBookings = await gymRes.json();

    const hallTbody = document.getElementById("my-hall-body");
    hallTbody.innerHTML = "";
    if (hallBookings.length === 0) {
      hallTbody.innerHTML = "<tr><td colspan='5' style='color:#64748b;'>No hall bookings found.</td></tr>";
    } else {
      hallBookings.forEach(b => {
        hallTbody.innerHTML += `
          <tr>
            <td>${b.bookingDate}</td>
            <td>${b.startTime.slice(0,5)} - ${b.endTime.slice(0,5)}</td>
            <td>${b.purpose}</td>
            <td><span class="badge ${b.status === 'CONFIRMED' ? 'badge-green' : 'badge-red'}">${b.status}</span></td>
            <td>
              ${b.status === 'CONFIRMED' ? `<button onclick="cancelHallBooking(${b.id})" class="btn btn-danger btn-sm">Cancel</button>` : '-'}
            </td>
          </tr>
        `;
      });
    }

    const gymTbody = document.getElementById("my-gym-body");
    gymTbody.innerHTML = "";
    if (gymBookings.length === 0) {
      gymTbody.innerHTML = "<tr><td colspan='5' style='color:#64748b;'>No gym registrations found.</td></tr>";
    } else {
      gymBookings.forEach(g => {
        const person = g.beneficiaryType === 'SELF' ? 'Self' : (g.familyMember ? g.familyMember.fullName : 'Family');
        const slotTime = g.gymSlot ? formatSlotRange(g.gymSlot.startTime, g.gymSlot.endTime) : '-';
        gymTbody.innerHTML += `
          <tr>
            <td>${g.monthYear}</td>
            <td>${slotTime}</td>
            <td>${person}</td>
            <td><span class="badge ${g.status === 'CONFIRMED' ? 'badge-green' : 'badge-red'}">${g.status}</span></td>
            <td>
              ${g.status === 'CONFIRMED' ? `<button onclick="cancelGymRegistration(${g.id})" class="btn btn-danger btn-sm">Cancel</button>` : '-'}
            </td>
          </tr>
        `;
      });
    }
  } catch (err) {
    console.error("Error loading user bookings:", err);
  }
}

async function cancelHallBooking(id) {
  if (!confirm("Are you sure you want to cancel this booking?")) return;
  try {
    await fetch(`${API_URL}/hall/cancel/${id}`, { method: "PUT" });
    loadMyBookings();
  } catch (err) {
    alert("Error cancelling booking.");
  }
}

async function cancelGymRegistration(id) {
  if (!confirm("Are you sure you want to cancel this gym registration?")) return;
  try {
    await fetch(`${API_URL}/gym/cancel/${id}`, { method: "PUT" });
    loadMyBookings();
  } catch (err) {
    alert("Error cancelling registration.");
  }
}
