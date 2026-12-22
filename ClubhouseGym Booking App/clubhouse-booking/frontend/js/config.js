function getApiUrl() {
  if (typeof window === "undefined" || !window.location) {
    return "http://localhost:8080/api";
  }
  const host = window.location.hostname;
  if (host === "localhost" || host === "127.0.0.1" || window.location.protocol === "file:") {
    return "http://localhost:8080/api";
  }
  return `${window.location.origin}/api`;
}

const API_URL = getApiUrl();

let currentUser = null;
let familyMembers = [];

function formatTime12h(timeStr) {
  if (!timeStr) return "-";
  const parts = timeStr.split(":");
  let hour = parseInt(parts[0], 10);
  if (isNaN(hour)) return timeStr;
  const minute = parts[1] || "00";
  const ampm = hour >= 12 ? "PM" : "AM";
  hour = hour % 12;
  if (hour === 0) hour = 12;
  const hourStr = String(hour).padStart(2, "0");
  return `${hourStr}:${minute} ${ampm}`;
}

function formatSlotRange(startTime, endTime) {
  if (!startTime || !endTime) return "-";
  return `${formatTime12h(startTime)} - ${formatTime12h(endTime)}`;
}
