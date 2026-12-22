async function login() {
  const email = document.getElementById("login-email").value.trim();
  const password = document.getElementById("login-password").value.trim();
  const msg = document.getElementById("login-msg");
  msg.innerText = "";

  if (!email || !password) {
    msg.innerText = "Please enter email and password.";
    return;
  }

  try {
    const res = await fetch(`${API_URL}/auth/login`, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ email, password })
    });

    if (!res.ok) {
      const err = await res.text();
      msg.innerText = err || "Invalid email or password.";
      return;
    }

    currentUser = await res.json();
    localStorage.setItem("tambarilla_user", JSON.stringify(currentUser));
    setupApp();
  } catch (e) {
    msg.innerText = "Cannot connect to backend server. Make sure Spring Boot is running on port 8080.";
  }
}

function setupApp() {
  document.getElementById("login-section").style.display = "none";
  document.getElementById("main-nav").style.display = "flex";
  document.getElementById("app-content").style.display = "block";
  document.getElementById("user-info").style.display = "flex";

  document.getElementById("user-display").innerText = `${currentUser.fullName} (${currentUser.villaNo})`;

  if (currentUser.role === "ADMIN") {
    document.getElementById("admin-nav-btn").style.display = "inline-block";
  } else {
    document.getElementById("admin-nav-btn").style.display = "none";
  }

  if (document.getElementById("hall-date")) {
    const today = new Date().toISOString().split("T")[0];
    document.getElementById("hall-date").min = today;
    document.getElementById("hall-date").value = today;
  }

  if (document.getElementById("gym-month")) {
    const d = new Date();
    document.getElementById("gym-month").value = `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}`;
  }

  showTab("hall-tab");
}

function logout() {
  localStorage.removeItem("tambarilla_user");
  currentUser = null;
  location.reload();
}
