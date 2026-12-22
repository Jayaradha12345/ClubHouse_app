function get24HourTime(hourVal, minVal, ampmVal) {
  let h = parseInt(hourVal, 10);
  if (ampmVal === "AM") {
    if (h === 12) h = 0;
  } else if (ampmVal === "PM") {
    if (h !== 12) h += 12;
  }
  return `${String(h).padStart(2, '0')}:${minVal}`;
}

async function bookCommunityHall() {
  const date = document.getElementById("hall-date").value;
  const startHour = document.getElementById("hall-start-hour").value;
  const startMin = document.getElementById("hall-start-min").value;
  const startAmPm = document.getElementById("hall-start-ampm").value;

  const endHour = document.getElementById("hall-end-hour").value;
  const endMin = document.getElementById("hall-end-min").value;
  const endAmPm = document.getElementById("hall-end-ampm").value;

  const startTime = get24HourTime(startHour, startMin, startAmPm);
  const endTime = get24HourTime(endHour, endMin, endAmPm);
  const purpose = document.getElementById("hall-purpose").value.trim();
  const msg = document.getElementById("hall-msg");

  if (!date || !purpose) {
    msg.style.color = "red";
    msg.innerText = "Please fill in all fields.";
    return;
  }

  if (startTime >= endTime) {
    msg.style.color = "red";
    msg.innerText = "End time must be after start time.";
    return;
  }

  const payload = {
    userId: currentUser.id,
    bookingDate: date,
    startTime: startTime + ":00",
    endTime: endTime + ":00",
    purpose: purpose
  };

  try {
    const res = await fetch(`${API_URL}/hall/book`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    if (res.ok) {
      msg.style.color = "green";
      msg.innerText = "✓ Community Hall booked successfully!";
      document.getElementById("hall-purpose").value = "";
    } else {
      const err = await res.text();
      msg.style.color = "red";
      msg.innerText = "❌ " + err;
    }
  } catch (err) {
    msg.style.color = "red";
    msg.innerText = "Error connecting to server.";
  }
}
