"use strict";

/* =====================================================
   MEDICARE HOSPITAL MANAGEMENT SYSTEM
   Frontend JavaScript
===================================================== */

const API_BASE_URL = "http://localhost:8080/api";

/* =====================================================
   APPLICATION STATE
===================================================== */

let isRegisterMode = false;

const state = {
    token: sessionStorage.getItem("medicareToken"),
    username: sessionStorage.getItem("medicareUsername"),
    role: sessionStorage.getItem("medicareRole") || "PATIENT"
};

/* =====================================================
   DOM ELEMENTS
===================================================== */

const authView = document.getElementById("authView");
const appView = document.getElementById("appView");
const authForm = document.getElementById("authForm");

const authTitle = document.getElementById("authTitle");
const authSubtitle = document.getElementById("authSubtitle");
const authSubmit = document.getElementById("authSubmit");
const authError = document.getElementById("authError");

const loginTab = document.getElementById("loginTab");
const registerTab = document.getElementById("registerTab");

const nameField = document.getElementById("nameField");
const emailField = document.getElementById("emailField");

const roleField = document.getElementById("roleField");
const loginRole = document.getElementById("loginRole");

const pageContent = document.getElementById("pageContent");
const breadcrumbPage = document.getElementById("breadcrumbPage");

const userName = document.getElementById("userName");
const userRole = document.getElementById("userRole");
const userAvatar = document.getElementById("userAvatar");

const sidebar = document.getElementById("sidebar");
const toast = document.getElementById("toast");

/* =====================================================
   API REQUEST FUNCTION
===================================================== */

async function apiRequest(endpoint, options = {}) {

    const headers = {
        ...(options.headers || {})
    };

    if (options.body) {
        headers["Content-Type"] = "application/json";
    }

    if (state.token) {
        headers.Authorization = `Bearer ${state.token}`;
    }

    let response;

    try {

        response = await fetch(`${API_BASE_URL}${endpoint}`, {
            ...options,
            headers
        });

    } catch (error) {

        throw new Error(
            "Cannot connect to the backend. Make sure Spring Boot is running on port 8080."
        );
    }

    const responseText = await response.text();

    let data = null;

    if (responseText) {

        try {
            data = JSON.parse(responseText);
        } catch {
            data = responseText;
        }
    }

    if (!response.ok) {

        const message =
            (data && data.message) ||
            (data && data.error) ||
            (typeof data === "string" ? data : null) ||
            `Request failed with status ${response.status}`;

        throw new Error(message);
    }

    return data;
}

/* =====================================================
   TOAST MESSAGE
===================================================== */

function showToast(message) {

    if (!toast) return;

    toast.textContent = message;
    toast.classList.add("show");

    window.setTimeout(() => {
        toast.classList.remove("show");
    }, 3000);
}

/* =====================================================
   AUTHENTICATION MODE
===================================================== */

function setAuthMode(registerMode) {

    isRegisterMode = registerMode;

    authError.textContent = "";

    loginTab.classList.toggle("active", !registerMode);
    registerTab.classList.toggle("active", registerMode);

    nameField.classList.toggle("hidden", !registerMode);
    emailField.classList.toggle("hidden", !registerMode);

    // Show role selection only during login.
    roleField.classList.toggle("hidden", registerMode);
    loginRole.required = !registerMode;

    document.getElementById("fullName").required = registerMode;
    document.getElementById("email").required = registerMode;

    document.getElementById("password").autocomplete =
        registerMode ? "new-password" : "current-password";

    authTitle.textContent = registerMode ?
        "Create your account" :
        "Sign in to your account";

    authSubtitle.textContent = registerMode ?
        "Register to access the MediCare portal." :
        "Enter your details to access your workspace.";

    authSubmit.innerHTML = registerMode ?
        'Create Account <span>→</span>' :
        'Sign in <span>→</span>';
}

loginTab.addEventListener("click", () => setAuthMode(false));
registerTab.addEventListener("click", () => setAuthMode(true));

/* =====================================================
   PASSWORD VISIBILITY
===================================================== */

document.getElementById("togglePassword")
    .addEventListener("click", function() {

        const passwordInput = document.getElementById("password");
        const isPassword = passwordInput.type === "password";

        passwordInput.type = isPassword ? "text" : "password";

        this.textContent = isPassword ? "Hide" : "Show";

        this.setAttribute(
            "aria-label",
            isPassword ? "Hide password" : "Show password"
        );
    });

/* =====================================================
   LOGIN AND REGISTRATION
===================================================== */

authForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    authError.textContent = "";

    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value;

    const fullName = document.getElementById("fullName").value.trim();
    const email = document.getElementById("email").value.trim();

    if (!username || !password) {
        authError.textContent = "Please enter your username and password.";
        return;
    }

    if (isRegisterMode && (!fullName || !email)) {
        authError.textContent = "Please enter your full name and email.";
        return;
    }

    if (!isRegisterMode && !loginRole.value) {
        authError.textContent = "Please select your role.";
        return;
    }

    authSubmit.disabled = true;
    authSubmit.textContent = "Please wait...";

    try {

        let endpoint;
        let payload;

        if (isRegisterMode) {

            endpoint = "/auth/register";

            // Public registration always creates a PATIENT account.
            payload = {
                username: username,
                email: email,
                password: password
            };

        } else {

            endpoint = "/auth/login";

            const selectedRole = loginRole.value;

            // Send the selected role to Spring Boot.
            payload = {
                username: username,
                password: password,
                role: selectedRole
            };
        }

        const result = await apiRequest(endpoint, {
            method: "POST",
            body: JSON.stringify(payload)
        });

        /* REGISTRATION SUCCESS */

        if (isRegisterMode) {

            showToast("Registration successful. Please sign in.");

            setAuthMode(false);

            document.getElementById("username").value = username;
            document.getElementById("password").value = "";

            return;
        }

        /* LOGIN SUCCESS */

        const token =
            (result && result.token) ||
            (result && result.accessToken) ||
            (result && result.jwt);

        if (!token) {
            throw new Error("The login response did not contain a JWT token.");
        }

        if (!result || !result.role) {
            throw new Error("The login response did not contain the authenticated role. Check AuthResponse.java.");
        }

        state.token = token;

        state.username =
            (result && result.username) ||
            username;

        // Use the role returned by the backend.
        state.role = result.role;

        sessionStorage.setItem("medicareToken", state.token);
        sessionStorage.setItem("medicareUsername", state.username);
        sessionStorage.setItem("medicareRole", state.role);

        showToast("Login successful!");

        openApplication();

    } catch (error) {

        authError.textContent = error.message || "Something went wrong.";

    } finally {

        authSubmit.disabled = false;

        authSubmit.innerHTML = isRegisterMode ?
            'Create Account <span>→</span>' :
            'Sign in <span>→</span>';
    }
});

/* =====================================================
   OPEN APPLICATION
===================================================== */

function openApplication() {

    authView.classList.add("hidden");
    appView.classList.remove("hidden");

    updateUserInformation();

    loadPage("overview");
}

/* =====================================================
   USER INFORMATION
===================================================== */

function updateUserInformation() {

    const username = state.username || "User";

    userName.textContent = username;

    userRole.textContent = formatRoleName(state.role);

    userAvatar.textContent = username
        .substring(0, 2)
        .toUpperCase();
}

/* =====================================================
   FORMAT ROLE NAME
===================================================== */

function formatRoleName(role) {

    const roleNames = {
        ADMIN: "Administrator",
        DOCTOR: "Doctor",
        RECEPTIONIST: "Receptionist",
        PATIENT: "Patient",
        ACCOUNTANT: "Accountant"
    };

    return roleNames[role] || role || "User";
}

/* =====================================================
   LOGOUT
===================================================== */

document.getElementById("logoutBtn")
    .addEventListener("click", function() {

        sessionStorage.removeItem("medicareToken");
        sessionStorage.removeItem("medicareUsername");
        sessionStorage.removeItem("medicareRole");

        state.token = null;
        state.username = null;
        state.role = "PATIENT";

        authForm.reset();

        document.getElementById("togglePassword").textContent = "Show";
        document.getElementById("password").type = "password";

        appView.classList.add("hidden");
        authView.classList.remove("hidden");

        sidebar.classList.remove("open");

        setAuthMode(false);

        showToast("You have logged out.");
    });

/* =====================================================
   SIDEBAR NAVIGATION
===================================================== */

document.querySelectorAll(".nav-link").forEach(button => {

    button.addEventListener("click", () => {

        const page = button.dataset.page;

        if (page) {
            loadPage(page);
        }

        sidebar.classList.remove("open");
    });
});

/* =====================================================
   MOBILE SIDEBAR
===================================================== */

document.getElementById("openSidebar")
    .addEventListener("click", () => {
        sidebar.classList.add("open");
    });

document.getElementById("closeSidebar")
    .addEventListener("click", () => {
        sidebar.classList.remove("open");
    });

/* =====================================================
   TOP NOTIFICATIONS BUTTON
===================================================== */

document.getElementById("topNotifications")
    .addEventListener("click", () => {
        loadPage("notifications");
    });

/* =====================================================
   PAGE NAVIGATION
===================================================== */

const pageNames = {

    overview: "Overview",
    patients: "Patients",
    doctors: "Doctors",
    departments: "Departments",
    appointments: "Appointments",
    records: "Medical Records",
    prescriptions: "Prescriptions",
    laboratory: "Laboratory",
    billing: "Billing",
    medicines: "Medicines",
    notifications: "Notifications"
};

function loadPage(page) {

    const pageName = pageNames[page];

    if (!pageName) {
        return;
    }

    document.querySelectorAll(".nav-link").forEach(button => {

        button.classList.toggle(
            "active",
            button.dataset.page === page
        );
    });

    breadcrumbPage.textContent = pageName;

    if (page === "overview") {
        renderDashboard();
        return;
    }

    if (page === "notifications") {
        renderNotifications();
        return;
    }

    renderResourcePage(page);
}

/* =====================================================
   DASHBOARD
===================================================== */

function renderDashboard() {

    pageContent.innerHTML = `

        <div class="page-heading">

            <div>
                <div class="eyebrow">OVERVIEW</div>
                <h1>Welcome to MediCare</h1>
                <p>Manage hospital activities from one place.</p>
            </div>

            <div class="heading-actions">

                <button class="btn btn-outline btn-small"
                    id="dashboardAppointments">
                    View Appointments
                </button>

            </div>

        </div>

        <div class="stats-grid">

            <div class="stat-card">
                <div class="stat-top">
                    <div class="stat-icon">♙</div>
                    <span class="stat-change">Patients</span>
                </div>
                <div class="stat-value">—</div>
                <div class="stat-label">Patient records</div>
            </div>

            <div class="stat-card">
                <div class="stat-top">
                    <div class="stat-icon">✚</div>
                    <span class="stat-change">Doctors</span>
                </div>
                <div class="stat-value">—</div>
                <div class="stat-label">Medical professionals</div>
            </div>

            <div class="stat-card">
                <div class="stat-top">
                    <div class="stat-icon">▣</div>
                    <span class="stat-change">Appointments</span>
                </div>
                <div class="stat-value">—</div>
                <div class="stat-label">Appointment records</div>
            </div>

            <div class="stat-card">
                <div class="stat-top">
                    <div class="stat-icon">₹</div>
                    <span class="stat-change">Billing</span>
                </div>
                <div class="stat-value">—</div>
                <div class="stat-label">Invoice records</div>
            </div>

        </div>

        <div class="dashboard-grid">

            <section class="panel">

                <div class="panel-header">
                    <div>
                        <h3>Welcome to your workspace</h3>
                        <p>Your MediCare hospital dashboard</p>
                    </div>
                </div>

                <div class="activity-list">

                    <div class="activity">
                        <span class="activity-dot"></span>
                        <div>
                            <b>Authentication successful</b>
                            <small>You are signed in to MediCare.</small>
                        </div>
                    </div>

                    <div class="activity">
                        <span class="activity-dot"></span>
                        <div>
                            <b>Role-based access</b>
                            <small>Your backend account permissions control data access.</small>
                        </div>
                    </div>

                    <div class="activity">
                        <span class="activity-dot"></span>
                        <div>
                            <b>Hospital modules</b>
                            <small>Choose a module from the navigation menu.</small>
                        </div>
                    </div>

                </div>

            </section>

            <section class="panel">

                <div class="panel-header">
                    <div>
                        <h3>Account Information</h3>
                        <p>Current signed-in account</p>
                    </div>
                </div>

                <div class="activity-list">

                    <div class="activity">
                        <span class="activity-dot"></span>
                        <div>
                            <b>Username</b>
                            <small>${escapeHTML(state.username || "User")}</small>
                        </div>
                    </div>

                    <div class="activity">
                        <span class="activity-dot"></span>
                        <div>
                            <b>Role</b>
                            <small>${escapeHTML(formatRoleName(state.role))}</small>
                        </div>
                    </div>

                </div>

            </section>

        </div>

        <div class="quick-grid">

            <button class="quick-card" data-quick-page="patients">
                <span class="stat-icon">♙</span>
                <span>
                    <b>Patients</b>
                    <small>Patient records</small>
                </span>
            </button>

            <button class="quick-card" data-quick-page="doctors">
                <span class="stat-icon">✚</span>
                <span>
                    <b>Doctors</b>
                    <small>Doctor directory</small>
                </span>
            </button>

            <button class="quick-card" data-quick-page="appointments">
                <span class="stat-icon">▣</span>
                <span>
                    <b>Appointments</b>
                    <small>Manage bookings</small>
                </span>
            </button>

            <button class="quick-card" data-quick-page="billing">
                <span class="stat-icon">₹</span>
                <span>
                    <b>Billing</b>
                    <small>Invoices and payments</small>
                </span>
            </button>

        </div>

    `;

    document.getElementById("dashboardAppointments")
        .addEventListener("click", () => loadPage("appointments"));

    document.querySelectorAll("[data-quick-page]").forEach(button => {

        button.addEventListener("click", () => {
            loadPage(button.dataset.quickPage);
        });
    });
}

/* =====================================================
   RESOURCE CONFIGURATION
===================================================== */

/*
   Verify these paths against your actual Spring Boot
   controller mappings before testing the modules.
*/

const resourceConfig = {

    patients: {
        title: "Patients",
        endpoint: "/patients",
        description: "Manage patient information."
    },

    doctors: {
        title: "Doctors",
        endpoint: "/doctors",
        description: "Manage doctor information."
    },

    departments: {
        title: "Departments",
        endpoint: "/departments",
        description: "Manage hospital departments."
    },

    appointments: {
        title: "Appointments",
        endpoint: "/appointments",
        description: "Manage patient appointments."
    },

    records: {
        title: "Medical Records",
        endpoint: "/medical-records",
        description: "View medical records."
    },

    prescriptions: {
        title: "Prescriptions",
        endpoint: "/prescriptions",
        description: "Manage prescriptions."
    },

    laboratory: {
        title: "Laboratory",
        endpoint: "/lab-orders",
        description: "Manage laboratory orders."
    },

    billing: {
        title: "Billing",
        endpoint: "/invoices",
        description: "Manage hospital invoices."
    },

    medicines: {
        title: "Medicines",
        endpoint: "/medicines",
        description: "Manage medicine information."
    }

};

/* =====================================================
   RESOURCE PAGE
===================================================== */

async function renderResourcePage(page) {

    const config = resourceConfig[page];

    if (!config) {
        return;
    }

    pageContent.innerHTML = `

        <div class="page-heading">

            <div>
                <div class="eyebrow">HOSPITAL MANAGEMENT</div>
                <h1>${escapeHTML(config.title)}</h1>
                <p>${escapeHTML(config.description)}</p>
            </div>

            <div class="heading-actions">

                <button class="btn btn-outline btn-small" id="refreshResource">
                    ↻ Refresh
                </button>

            </div>

        </div>

        <section class="panel">

            <div class="toolbar">

                <div class="search-box">
                    <span>⌕</span>

                    <input
                        type="search"
                        id="resourceSearch"
                        placeholder="Search ${escapeHTML(config.title.toLowerCase())}...">
                </div>

                <span class="stat-label" id="recordCount">
                    Loading records...
                </span>

            </div>

            <div class="table-wrap" id="resourceTable">
                <div class="table-empty">Loading information...</div>
            </div>

        </section>

        <div class="module-note">

            <b>Module information:</b>

            Data and operations available on this page depend on
            the authenticated user's backend permissions.

        </div>

    `;

    document.getElementById("refreshResource")
        .addEventListener("click", () => renderResourcePage(page));

    await loadResourceData(config);
}

/* =====================================================
   LOAD RESOURCE DATA
===================================================== */

async function loadResourceData(config) {

    const container = document.getElementById("resourceTable");
    const count = document.getElementById("recordCount");

    try {

        const result = await apiRequest(config.endpoint);

        const list = Array.isArray(result) ?
            result :
            (result && result.content) || (result && result.data) || [];

        if (!Array.isArray(list)) {
            throw new Error("Unexpected API response format.");
        }

        count.textContent = `${list.length} records`;

        displayResourceTable(list, config, container);

        const searchInput = document.getElementById("resourceSearch");

        searchInput.addEventListener("input", function() {

            const searchTerm = this.value.toLowerCase();

            const filtered = list.filter(item =>

                Object.values(item).some(value =>

                    String(
                        value !== null && value !== undefined ? value : ""
                    ).toLowerCase().includes(searchTerm)

                )
            );

            displayResourceTable(filtered, config, container);

            count.textContent = `${filtered.length} records`;
        });

    } catch (error) {

        container.innerHTML = `
            <div class="table-empty">
                Unable to load records.
                <br><br>
                ${escapeHTML(error.message)}
            </div>
        `;

        count.textContent = "Unable to load";
    }
}

/* =====================================================
   DISPLAY RESOURCE TABLE
===================================================== */

function displayResourceTable(records, config, container) {

    if (!records.length) {

        container.innerHTML = `
            <div class="table-empty">No records found.</div>
        `;

        return;
    }

    if (config.title === "Patients") {

        container.innerHTML = createPatientTable(records);

    } else {

        container.innerHTML = createGenericTable(records);
    }
}

/* =====================================================
   PATIENT TABLE
===================================================== */

function createPatientTable(patients) {

    const rows = patients.map(patient => {

        const name =
            patient.fullName ||
            patient.name ||
            patient.username ||
            "Unnamed";

        const id =
            (patient.patientId !== null && patient.patientId !== undefined) ?
            patient.patientId :
            (patient.id !== null && patient.id !== undefined) ?
            patient.id :
            "—";

        const email = patient.email || "—";

        const phone =
            patient.phoneNumber ||
            patient.phone ||
            "—";

        return `
            <tr>

                <td>
                    <div class="person-cell">
                        <span class="mini-avatar">
                            ${escapeHTML(name.substring(0, 1).toUpperCase())}
                        </span>

                        <strong>${escapeHTML(name)}</strong>
                    </div>
                </td>

                <td>${escapeHTML(String(id))}</td>
                <td>${escapeHTML(email)}</td>
                <td>${escapeHTML(phone)}</td>

            </tr>
        `;

    }).join("");

    return `
        <table>

            <thead>
                <tr>
                    <th>Patient Name</th>
                    <th>Patient ID</th>
                    <th>Email</th>
                    <th>Phone</th>
                </tr>
            </thead>

            <tbody>
                ${rows}
            </tbody>

        </table>
    `;
}

/* =====================================================
   GENERIC TABLE
===================================================== */

function createGenericTable(records) {

    if (!records.length) {
        return `<div class="table-empty">No records found.</div>`;
    }

    const columns = Object.keys(records[0]).slice(0, 5);

    const header = columns.map(column => `
        <th>${escapeHTML(formatColumnName(column))}</th>
    `).join("");

    const rows = records.map(record => {

        const cells = columns.map(column => `
            <td>${escapeHTML(formatValue(record[column]))}</td>
        `).join("");

        return `<tr>${cells}</tr>`;

    }).join("");

    return `
        <table>
            <thead>
                <tr>${header}</tr>
            </thead>
            <tbody>
                ${rows}
            </tbody>
        </table>
    `;
}

/* =====================================================
   FORMAT VALUES
===================================================== */

function formatColumnName(value) {

    return value
        .replace(/([A-Z])/g, " $1")
        .replace(/^./, character => character.toUpperCase());
}

function formatValue(value) {

    if (value === null || value === undefined) {
        return "—";
    }

    if (typeof value === "object") {
        return JSON.stringify(value);
    }

    return String(value);
}

/* =====================================================
   HTML ESCAPING
===================================================== */

function escapeHTML(value) {

    return String(
        value !== null && value !== undefined ? value : ""
    ).replace(/[&<>"']/g, character => {

        const entities = {
            "&": "&amp;",
            "<": "&lt;",
            ">": "&gt;",
            '"': "&quot;",
            "'": "&#39;"
        };

        return entities[character];
    });
}

/* =====================================================
   NOTIFICATIONS
===================================================== */

function renderNotifications() {

    pageContent.innerHTML = `

        <div class="page-heading">

            <div>
                <div class="eyebrow">UPDATES</div>
                <h1>Notifications</h1>
                <p>Stay informed about hospital activities.</p>
            </div>

        </div>

        <section class="panel">

            <div class="panel-header">
                <div>
                    <h3>Recent Notifications</h3>
                    <p>Notification centre</p>
                </div>
            </div>

            <div class="activity-list">

                <div class="activity">
                    <span class="activity-dot"></span>
                    <div>
                        <b>Welcome to MediCare</b>
                        <small>Your account is ready to use.</small>
                    </div>
                </div>

                <div class="activity">
                    <span class="activity-dot"></span>
                    <div>
                        <b>Hospital dashboard</b>
                        <small>Access the modules available to your role.</small>
                    </div>
                </div>

            </div>

        </section>
    `;
}

/* =====================================================
   DATE AND FOOTER
===================================================== */

function initializeDate() {

    const todayLabel = document.getElementById("todayLabel");

    todayLabel.textContent = new Date().toLocaleDateString("en-IN", {
        weekday: "short",
        day: "numeric",
        month: "short",
        year: "numeric"
    });

    const year = new Date().getFullYear();

    document.getElementById("year").textContent = year;
    document.getElementById("footerYear").textContent = year;
}

/* =====================================================
   APPLICATION INITIALIZATION
===================================================== */

function initializeApplication() {

    initializeDate();

    if (state.token) {

        openApplication();

    } else {

        authView.classList.remove("hidden");
        appView.classList.add("hidden");

        setAuthMode(false);
    }
}

initializeApplication();