window.onload = function() {
  const savedUser = localStorage.getItem("tambarilla_user");
  if (savedUser) {
    currentUser = JSON.parse(savedUser);
    setupApp();
  } else {
    document.getElementById("login-section").style.display = "block";
  }
};

function showTab(tabId) {
  document.querySelectorAll(".tab-content").forEach(t => t.style.display = "none");
  document.querySelectorAll(".nav-btn").forEach(b => b.classList.remove("active"));

  const targetPanel = document.getElementById(tabId);
  if (targetPanel) {
    targetPanel.style.display = "block";
  }

  const buttons = document.querySelectorAll(".nav-btn");
  buttons.forEach(btn => {
    if (btn.getAttribute("onclick") && btn.getAttribute("onclick").includes(tabId)) {
      btn.classList.add("active");
    }
  });

  if (tabId === "family-tab") loadFamilyMembers();
  if (tabId === "gym-tab") loadGymSlots();
  if (tabId === "bookings-tab") loadMyBookings();
  if (tabId === "admin-tab") loadAdminData();
}
