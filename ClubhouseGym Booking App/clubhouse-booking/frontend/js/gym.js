async function loadSubscriptionStatus() {
  if (!currentUser) return;
  const statusText = document.getElementById("sub-status-text");
  const renewInput = document.getElementById("renew-month");

  try {
    const res = await fetch(`${API_URL}/gym/subscription/status?userId=${currentUser.id}`);
    const data = await res.json();

    if (data.hasSubscription && data.status === "ACTIVE") {
      const activeText = data.isActiveForCurrentMonth ? "🟢 Active Pass" : "🟡 Expiring / Inactive this month";
      statusText.innerHTML = `${activeText} — Valid until <b>${data.endMonthYear}</b>`;
      if (renewInput && !renewInput.value) {
        renewInput.value = data.endMonthYear;
      }
    } else {
      statusText.innerHTML = `<span style="color:#dc2626; font-weight:600;">No Active Subscription</span> — Please renew below to book slots.`;
      if (renewInput && !renewInput.value) {
        const d = new Date();
        renewInput.value = `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}`;
      }
    }
  } catch (err) {
    console.error("Error loading subscription status:", err);
  }
}

async function renewGymSubscription() {
  const renewMonth = document.getElementById("renew-month").value;
  if (!renewMonth) {
    alert("Please select a valid month to renew until.");
    return;
  }

  try {
    const res = await fetch(`${API_URL}/gym/subscription/renew`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        userId: currentUser.id,
        endMonthYear: renewMonth
      })
    });

    if (res.ok) {
      alert("✓ Gym Subscription renewed successfully until " + renewMonth);
      loadSubscriptionStatus();
      loadGymSlots();
    } else {
      const err = await res.text();
      alert("❌ " + err);
    }
  } catch (err) {
    alert("Error renewing subscription.");
  }
}

async function loadGymSlots() {
  if (!currentUser) return;
  loadSubscriptionStatus();

  const month = document.getElementById("gym-month").value;

  try {
    const [slotsRes, familyRes, regsRes] = await Promise.all([
      fetch(`${API_URL}/gym/slots`),
      fetch(`${API_URL}/family/list?userId=${currentUser.id}`),
      fetch(`${API_URL}/admin/gym-registrations`)
    ]);

    const slots = await slotsRes.json();
    familyMembers = await familyRes.json();
    const allRegs = await regsRes.json();

    const container = document.getElementById("gym-slots-container");
    container.innerHTML = "";

    slots.forEach(slot => {
      const count = allRegs.filter(r => 
        r.gymSlot.id === slot.id && r.monthYear === month && r.status === "CONFIRMED"
      ).length;

      const isFull = count >= 3;

      let options = `<option value="SELF">For Self (${currentUser.fullName})</option>`;
      familyMembers.forEach(f => {
        options += `<option value="FAMILY_${f.id}">For Family: ${f.fullName} (${f.relationship})</option>`;
      });

      const periodName = slot.slotName ? slot.slotName.split("(")[0].trim() : "";

      container.innerHTML += `
        <div class="gym-card ${isFull ? 'full' : ''}">
          <div class="flex-between">
            <div>
              ${periodName ? `<span style="font-size:11px; text-transform:uppercase; letter-spacing:0.5px; color:#64748b; font-weight:700; display:block;">${periodName}</span>` : ''}
              <h4 style="margin:2px 0 0 0; font-size:15px; color:#1e293b;">${formatSlotRange(slot.startTime, slot.endTime)}</h4>
            </div>
            <span class="badge ${isFull ? 'badge-red' : 'badge-green'}">${count} / 3 Registered</span>
          </div>
          ${isFull ? '<p style="color:red; font-size:13px; margin-top:10px; font-weight:bold;">Slot is Full for this month</p>' : `
            <div style="margin-top: 10px;">
              <label style="font-size:12px;">Beneficiary:</label>
              <select id="gym-ben-${slot.id}">${options}</select>
              <button onclick="registerGym(${slot.id})" class="btn btn-success btn-sm w-100" style="margin-top:8px;">Register for Month</button>
            </div>
          `}
        </div>
      `;
    });
  } catch (err) {
    console.error("Error loading gym slots:", err);
  }
}

async function registerGym(slotId) {
  const month = document.getElementById("gym-month").value;
  const selectVal = document.getElementById(`gym-ben-${slotId}`).value;

  let beneficiaryType = "SELF";
  let familyMemberId = null;

  if (selectVal.startsWith("FAMILY_")) {
    beneficiaryType = "FAMILY";
    familyMemberId = parseInt(selectVal.split("_")[1]);
  }

  const payload = {
    userId: currentUser.id,
    gymSlotId: slotId,
    beneficiaryType: beneficiaryType,
    familyMemberId: familyMemberId,
    monthYear: month
  };

  try {
    const res = await fetch(`${API_URL}/gym/register`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    if (res.ok) {
      alert("✓ Gym recurring slot registered successfully!");
      loadGymSlots();
    } else {
      const err = await res.text();
      alert("❌ " + err);
    }
  } catch (err) {
    alert("Server error.");
  }
}
