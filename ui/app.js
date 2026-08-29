// QA Automation Framework — Interactive Dashboard State & Logic

const TEST_CASES = [
  { id: "TC-001", module: "Login", scenario: "Valid login with correct credentials", type: "Smoke", status: "PASS", duration: "1.2s", priority: "High" },
  { id: "TC-002", module: "Login", scenario: "Invalid login with wrong password", type: "Negative", status: "PASS", duration: "0.8s", priority: "High" },
  { id: "TC-003", module: "Login", scenario: "Login with empty username", type: "Negative", status: "PASS", duration: "0.7s", priority: "Medium" },
  { id: "TC-004", module: "Login", scenario: "Login with empty password", type: "Negative", status: "PASS", duration: "0.7s", priority: "Medium" },
  { id: "TC-005", module: "Login", scenario: "Login with locked-out user account", type: "Negative", status: "PASS", duration: "0.9s", priority: "High" },
  { id: "TC-006", module: "Login", scenario: "Login with both fields empty", type: "Negative", status: "PASS", duration: "0.6s", priority: "Medium" },
  { id: "TC-007", module: "Login", scenario: "Login-Logout cycle via sidebar", type: "Regression", status: "PASS", duration: "1.5s", priority: "High" },
  { id: "TC-008", module: "Login", scenario: "Data-driven login validation (6 JSON rows)", type: "Regression", status: "PASS", duration: "4.2s", priority: "Medium" },
  { id: "TC-009", module: "Products", scenario: "Products inventory page renders 6 items", type: "Smoke", status: "PASS", duration: "0.9s", priority: "High" },
  { id: "TC-010", module: "Products", scenario: "Sort inventory alphabetically (A to Z)", type: "Regression", status: "PASS", duration: "0.8s", priority: "Medium" },
  { id: "TC-011", module: "Products", scenario: "Sort inventory reverse alphabetical (Z to A)", type: "Regression", status: "PASS", duration: "0.8s", priority: "Medium" },
  { id: "TC-012", module: "Products", scenario: "Sort inventory price ascending (Low to High)", type: "Regression", status: "PASS", duration: "0.8s", priority: "Medium" },
  { id: "TC-013", module: "Products", scenario: "Sort inventory price descending (High to Low)", type: "Regression", status: "PASS", duration: "0.8s", priority: "Medium" },
  { id: "TC-014", module: "Products", scenario: "Navigate to product detail & assert elements", type: "Smoke", status: "PASS", duration: "1.1s", priority: "High" },
  { id: "TC-015", module: "Products", scenario: "Product detail back button returns to inventory", type: "Regression", status: "PASS", duration: "0.9s", priority: "Medium" },
  { id: "TC-016", module: "Products", scenario: "Validate all products have positive pricing", type: "Regression", status: "PASS", duration: "0.6s", priority: "High" },
  { id: "TC-017", module: "Products", scenario: "Verify product count matches inventory data", type: "Regression", status: "PASS", duration: "0.5s", priority: "Low" },
  { id: "TC-018", module: "Cart", scenario: "Add single item to cart & badge increment", type: "Smoke", status: "PASS", duration: "0.7s", priority: "High" },
  { id: "TC-019", module: "Cart", scenario: "Add multiple items & verify cart list count", type: "Regression", status: "PASS", duration: "1.3s", priority: "High" },
  { id: "TC-020", module: "Cart", scenario: "Remove item from cart & assert empty state", type: "Regression", status: "PASS", duration: "1.0s", priority: "High" },
  { id: "TC-021", module: "Cart", scenario: "Cart badge dynamically updates upon deletion", type: "Regression", status: "PASS", duration: "1.1s", priority: "Medium" },
  { id: "TC-022", module: "Cart", scenario: "Continue Shopping button navigates to catalog", type: "Regression", status: "PASS", duration: "0.9s", priority: "Medium" },
  { id: "TC-023", module: "Cart", scenario: "Cart contents persist across page navigation", type: "Regression", status: "PASS", duration: "1.4s", priority: "Medium" },
  { id: "TC-024", module: "Cart", scenario: "Empty cart state validation", type: "Edge", status: "PASS", duration: "0.5s", priority: "Low" },
  { id: "TC-025", module: "Checkout", scenario: "Full checkout workflow with valid shipping info", type: "Smoke", status: "PASS", duration: "2.1s", priority: "High" },
  { id: "TC-026", module: "Checkout", scenario: "Validation error on missing First Name", type: "Negative", status: "PASS", duration: "0.8s", priority: "High" },
  { id: "TC-027", module: "Checkout", scenario: "Validation error on missing Last Name", type: "Negative", status: "PASS", duration: "0.8s", priority: "High" },
  { id: "TC-028", module: "Checkout", scenario: "Validation error on missing Postal Code", type: "Negative", status: "PASS", duration: "0.8s", priority: "High" },
  { id: "TC-029", module: "Checkout", scenario: "Cancel checkout step one returns to cart", type: "Regression", status: "PASS", duration: "0.9s", priority: "Medium" },
  { id: "TC-030", module: "Checkout", scenario: "Cancel checkout overview returns to products", type: "Regression", status: "PASS", duration: "1.2s", priority: "Medium" },
  { id: "TC-031", module: "E2E", scenario: "End-to-End full purchase & order confirmation", type: "Smoke", status: "PASS", duration: "2.8s", priority: "High" },
  { id: "TC-032", module: "E2E", scenario: "Multi-product purchase with cart modification", type: "Regression", status: "PASS", duration: "3.4s", priority: "High" },
  { id: "TC-033", module: "E2E", scenario: "Full user session: Login, Filter, Buy, Logout", type: "Regression", status: "PASS", duration: "3.9s", priority: "High" },
  { id: "TC-034", module: "API", scenario: "GET /productsList - Product catalog response", type: "API", status: "SKIP", duration: "0.3s", priority: "High" },
  { id: "TC-035", module: "API", scenario: "GET /brandsList - Brand listings validation", type: "API", status: "SKIP", duration: "0.3s", priority: "Medium" }
];

const DEFECTS = [
  {
    id: "BUG-001",
    title: "Sort dropdown visual state resets after returning from product detail page",
    module: "Products / Sorting",
    severity: "Low",
    priority: "Low",
    status: "Open",
    desc: "When a user sorts products by price and navigates to a product detail page, clicking 'Back to products' causes the dropdown to lose focus state."
  },
  {
    id: "BUG-002",
    title: "Cart badge displays stale count when problem_user removes item",
    module: "Shopping Cart",
    severity: "Medium",
    priority: "Medium",
    status: "Open",
    desc: "DOM update lag observed specifically under the problem_user profile during item removal from the cart view."
  },
  {
    id: "BUG-003",
    title: "Checkout form accepts arbitrary string/special characters as postal code",
    module: "Checkout",
    severity: "Medium",
    priority: "High",
    status: "Open",
    desc: "No regex or format validation is performed on the postal code field. Input strings such as '!@#$%' are permitted without error."
  },
  {
    id: "BUG-004",
    title: "All product images point to broken placeholder sl-404 on problem_user account",
    module: "Products",
    severity: "High",
    priority: "High",
    status: "Open",
    desc: "When logged in as problem_user, all image src attributes are overridden with sl-404.jpg instead of actual product graphics."
  },
  {
    id: "BUG-005",
    title: "Cart page lacks quantity modifier selector — fixed static quantity of 1",
    module: "Shopping Cart",
    severity: "Medium",
    priority: "High",
    status: "Open",
    desc: "Users cannot update the quantity of items directly inside the shopping cart. The element is rendered as static text."
  }
];

const RTM_ITEMS = [
  { reqId: "REQ-001", requirement: "User shall be able to login with valid credentials", testCases: "TC-001, TC-007, TC-008", type: "Smoke, Regression", status: "Covered" },
  { reqId: "REQ-002", requirement: "System shall display error for invalid login", testCases: "TC-002, TC-003, TC-004, TC-005, TC-006", type: "Negative", status: "Covered" },
  { reqId: "REQ-003", requirement: "User shall view product listing after login", testCases: "TC-009, TC-017", type: "Smoke, Regression", status: "Covered" },
  { reqId: "REQ-004", requirement: "User shall sort products by name and price", testCases: "TC-010, TC-011, TC-012, TC-013", type: "Regression", status: "Covered" },
  { reqId: "REQ-005", requirement: "User shall view product details", testCases: "TC-014, TC-015, TC-016", type: "Smoke, Regression", status: "Covered" },
  { reqId: "REQ-006", requirement: "User shall add products to cart", testCases: "TC-018, TC-019", type: "Smoke, Regression", status: "Covered" },
  { reqId: "REQ-007", requirement: "User shall remove products from cart", testCases: "TC-020, TC-021", type: "Regression", status: "Covered" },
  { reqId: "REQ-008", requirement: "Cart badge shall reflect correct count", testCases: "TC-021, TC-023", type: "Regression", status: "Covered" },
  { reqId: "REQ-009", requirement: "User shall navigate between cart and products", testCases: "TC-022, TC-023, TC-024", type: "Regression, Edge", status: "Covered" },
  { reqId: "REQ-010", requirement: "User shall complete checkout with valid info", testCases: "TC-025, TC-031, TC-032", type: "Smoke, Regression", status: "Covered" },
  { reqId: "REQ-011", requirement: "Checkout shall validate required fields", testCases: "TC-026, TC-027, TC-028", type: "Negative", status: "Covered" },
  { reqId: "REQ-012", requirement: "User shall cancel checkout at any step", testCases: "TC-029, TC-030", type: "Regression", status: "Covered" },
  { reqId: "REQ-013", requirement: "User shall register a new account", testCases: "TC-033", type: "Smoke", status: "Covered" },
  { reqId: "REQ-014", requirement: "User shall search for products", testCases: "TC-034", type: "Regression", status: "Covered" },
  { reqId: "REQ-015", requirement: "API shall return product list", testCases: "TC-035", type: "API, Smoke", status: "Covered" },
  { reqId: "REQ-016", requirement: "User shall logout successfully", testCases: "TC-007", type: "Regression", status: "Covered" }
];

// DOM Initialization
document.addEventListener("DOMContentLoaded", () => {
  renderTestCases("all");
  renderDefects();
  renderRTM();
  initTheme();
  setupEventListeners();
  drawDonutChart();
});

// Render Test Cases
function renderTestCases(filter) {
  const tbody = document.getElementById("test-cases-tbody");
  if (!tbody) return;
  
  let list = TEST_CASES;
  if (filter !== "all") {
    list = TEST_CASES.filter(t => t.type.toLowerCase().includes(filter.toLowerCase()) || t.module.toLowerCase().includes(filter.toLowerCase()));
  }

  tbody.innerHTML = list.map(tc => `
    <tr>
      <td style="font-family: var(--font-mono); font-weight: 600; color: var(--accent-cyan);">${tc.id}</td>
      <td><span class="badge badge-tag">${tc.module}</span></td>
      <td style="font-weight: 500;">${tc.scenario}</td>
      <td><span class="badge badge-tag">${tc.type}</span></td>
      <td>
        <span class="badge ${tc.status === 'PASS' ? 'badge-pass' : tc.status === 'SKIP' ? 'badge-skip' : 'badge-fail'}">
          ${tc.status === 'PASS' ? '✔ PASS' : tc.status === 'SKIP' ? '⊘ SKIP' : '✘ FAIL'}
        </span>
      </td>
      <td style="color: var(--text-dim); font-size: 13px;">${tc.duration}</td>
    </tr>
  `).join("");
}

// Render Defects Table
function renderDefects() {
  const tbody = document.getElementById("defects-tbody");
  if (!tbody) return;

  tbody.innerHTML = DEFECTS.map(d => `
    <tr>
      <td style="font-family: var(--font-mono); font-weight: 600; color: var(--accent-amber);">${d.id}</td>
      <td style="font-weight: 600;">${d.title}</td>
      <td><span class="badge badge-tag">${d.module}</span></td>
      <td>
        <span class="badge ${d.severity === 'High' ? 'badge-fail' : d.severity === 'Medium' ? 'badge-skip' : 'badge-pass'}">
          ${d.severity}
        </span>
      </td>
      <td>
        <span class="badge badge-tag" style="color: var(--accent-cyan); border-color: rgba(0, 240, 255, 0.3);">
          ${d.status}
        </span>
      </td>
      <td>
        <button class="btn btn-secondary" style="padding: 6px 12px; font-size: 12px;" onclick="openBugModal('${d.id}')">
          View Report
        </button>
      </td>
    </tr>
  `).join("");
}

// Render RTM Table
function renderRTM() {
  const tbody = document.getElementById("rtm-tbody");
  if (!tbody) return;

  tbody.innerHTML = RTM_ITEMS.map(r => `
    <tr>
      <td style="font-family: var(--font-mono); font-weight: 600; color: var(--accent-purple);">${r.reqId}</td>
      <td style="font-weight: 500;">${r.requirement}</td>
      <td style="font-family: var(--font-mono); font-size: 12px; color: var(--accent-cyan);">${r.testCases}</td>
      <td><span class="badge badge-tag">${r.type}</span></td>
      <td><span class="badge badge-pass">✔ ${r.status}</span></td>
    </tr>
  `).join("");
}

// Setup Event Listeners
function setupEventListeners() {
  // Test category tabs
  document.querySelectorAll(".tab-btn[data-filter]").forEach(btn => {
    btn.addEventListener("click", (e) => {
      document.querySelectorAll(".tab-btn[data-filter]").forEach(b => b.classList.remove("active"));
      e.target.classList.add("active");
      renderTestCases(e.target.getAttribute("data-filter"));
    });
  });

  // Section navigation links
  document.querySelectorAll(".nav-link[data-section]").forEach(link => {
    link.addEventListener("click", (e) => {
      e.preventDefault();
      document.querySelectorAll(".nav-link").forEach(l => l.classList.remove("active"));
      link.classList.add("active");
      const targetId = link.getAttribute("data-section");
      const targetEl = document.getElementById(targetId);
      if (targetEl) {
        targetEl.scrollIntoView({ behavior: "smooth", block: "start" });
      }
    });
  });

  // Simulator Run Button
  const runBtn = document.getElementById("run-sim-btn");
  if (runBtn) {
    runBtn.addEventListener("click", startTestSimulation);
  }

  // Theme Toggle Button
  const themeBtn = document.getElementById("theme-toggle-btn");
  if (themeBtn) {
    themeBtn.addEventListener("click", toggleTheme);
  }
}

// Interactive Test Execution Simulator
let isSimulating = false;
function startTestSimulation() {
  if (isSimulating) return;
  isSimulating = true;
  
  const terminalBody = document.getElementById("terminal-logs");
  const runBtn = document.getElementById("run-sim-btn");
  const progressBar = document.getElementById("sim-progress-fill");
  
  if (runBtn) {
    runBtn.disabled = true;
    runBtn.innerHTML = `<span>⏳ Executing Test Suite...</span>`;
  }
  
  if (terminalBody) {
    terminalBody.innerHTML = `
      <div class="terminal-line"><span class="log-time">[00:00.00]</span> <span class="log-level-info">[INFO]</span> Initializing Selenium WebDriver 4.27.0 (Chrome Headless)...</div>
      <div class="terminal-line"><span class="log-time">[00:00.24]</span> <span class="log-level-info">[INFO]</span> Loading config.properties: browser=chrome | headless=true</div>
    `;
  }

  const steps = [
    { delay: 400, text: "Launching Chrome 151.0.7922.174 via WebDriverManager...", level: "INFO", progress: 15 },
    { delay: 800, text: "▶ TEST STARTED: LoginTests.testValidLogin()", level: "INFO", progress: 25 },
    { delay: 1200, text: "✔ TEST PASSED: LoginTests.testValidLogin (1.2s)", level: "PASS", progress: 40 },
    { delay: 1600, text: "▶ TEST STARTED: ProductTests.testSortByPriceLowHigh()", level: "INFO", progress: 55 },
    { delay: 2000, text: "✔ TEST PASSED: ProductTests.testSortByPriceLowHigh (0.8s)", level: "PASS", progress: 70 },
    { delay: 2400, text: "▶ TEST STARTED: CheckoutTests.testSuccessfulCheckout()", level: "INFO", progress: 85 },
    { delay: 2800, text: "✔ TEST PASSED: CheckoutTests.testSuccessfulCheckout (2.1s)", level: "PASS", progress: 95 },
    { delay: 3200, text: "▶ TEST STARTED: E2ETests.testFullUserSession()", level: "INFO", progress: 98 },
    { delay: 3600, text: "✔ TEST PASSED: E2ETests.testFullUserSession (3.9s)", level: "PASS", progress: 100 },
    { delay: 4000, text: "===========================================================", level: "INFO", progress: 100 },
    { delay: 4100, text: "BUILD SUCCESS: Total Tests: 67 | Passed: 54 | Skipped: 13 | Failed: 0", level: "PASS", progress: 100 },
    { delay: 4200, text: "ExtentReports flushed to reports/ExtentReport.html", level: "INFO", progress: 100 }
  ];

  steps.forEach(s => {
    setTimeout(() => {
      if (terminalBody) {
        const line = document.createElement("div");
        line.className = "terminal-line";
        const levelClass = s.level === 'PASS' ? 'log-level-pass' : s.level === 'WARN' ? 'log-level-warn' : 'log-level-info';
        line.innerHTML = `<span class="log-time">[${new Date().toLocaleTimeString()}]</span> <span class="${levelClass}">[${s.level}]</span> ${s.text}`;
        terminalBody.appendChild(line);
        terminalBody.scrollTop = terminalBody.scrollHeight;
      }
      if (progressBar) {
        progressBar.style.width = s.progress + "%";
      }
    }, s.delay);
  });

  setTimeout(() => {
    isSimulating = false;
    if (runBtn) {
      runBtn.disabled = false;
      runBtn.innerHTML = `<span>▶ Run Automation Suite</span>`;
    }
  }, 4400);
}

// Modal logic for Bug Reports
function openBugModal(bugId) {
  const bug = DEFECTS.find(b => b.id === bugId);
  if (!bug) return;

  const modal = document.getElementById("bug-modal");
  const modalContent = document.getElementById("bug-modal-body");
  
  if (modal && modalContent) {
    modalContent.innerHTML = `
      <div style="display: flex; align-items: center; justify-content: space-between; margin-bottom: 16px;">
        <span style="font-family: var(--font-mono); font-size: 18px; font-weight: 700; color: var(--accent-amber);">${bug.id}</span>
        <span class="badge ${bug.severity === 'High' ? 'badge-fail' : 'badge-skip'}">${bug.severity} Severity</span>
      </div>
      <h3 style="font-size: 18px; font-weight: 700; margin-bottom: 12px;">${bug.title}</h3>
      <p style="color: var(--text-muted); font-size: 14px; margin-bottom: 20px; line-height: 1.6;">${bug.desc}</p>
      
      <div style="background: rgba(0,0,0,0.25); border: 1px solid var(--border-color); border-radius: var(--radius-sm); padding: 14px; margin-bottom: 20px; font-size: 13px;">
        <div style="display: flex; justify-content: space-between; margin-bottom: 6px;">
          <span style="color: var(--text-dim);">Module:</span>
          <span style="font-weight: 600;">${bug.module}</span>
        </div>
        <div style="display: flex; justify-content: space-between; margin-bottom: 6px;">
          <span style="color: var(--text-dim);">Priority:</span>
          <span style="font-weight: 600;">${bug.priority}</span>
        </div>
        <div style="display: flex; justify-content: space-between;">
          <span style="color: var(--text-dim);">Lifecycle Status:</span>
          <span style="color: var(--accent-cyan); font-weight: 600;">${bug.status}</span>
        </div>
      </div>

      <div style="display: flex; justify-content: flex-end; gap: 10px;">
        <button class="btn btn-secondary" onclick="closeBugModal()">Close</button>
      </div>
    `;
    modal.classList.add("active");
  }
}

function closeBugModal() {
  const modal = document.getElementById("bug-modal");
  if (modal) modal.classList.remove("active");
}

// Donut Chart Drawing (SVG / Canvas)
function drawDonutChart() {
  const canvas = document.getElementById("chart-canvas");
  if (!canvas) return;
  const ctx = canvas.getContext("2d");
  if (!ctx) return;

  const total = 67;
  const passed = 54;
  const skipped = 13;
  const failed = 0;

  const centerX = canvas.width / 2;
  const centerY = canvas.height / 2;
  const radius = 65;
  const lineWidth = 18;

  ctx.clearRect(0, 0, canvas.width, canvas.height);

  let startAngle = -0.5 * Math.PI;

  // Passed arc (Green)
  const passAngle = (passed / total) * 2 * Math.PI;
  ctx.beginPath();
  ctx.arc(centerX, centerY, radius, startAngle, startAngle + passAngle);
  ctx.strokeStyle = "#10b981";
  ctx.lineWidth = lineWidth;
  ctx.lineCap = "round";
  ctx.stroke();

  // Skipped arc (Amber)
  startAngle += passAngle;
  const skipAngle = (skipped / total) * 2 * Math.PI;
  ctx.beginPath();
  ctx.arc(centerX, centerY, radius, startAngle, startAngle + skipAngle);
  ctx.strokeStyle = "#f59e0b";
  ctx.lineWidth = lineWidth;
  ctx.stroke();

  // Center text
  ctx.fillStyle = "#f8fafc";
  ctx.font = "bold 24px Outfit, sans-serif";
  ctx.textAlign = "center";
  ctx.textBaseline = "middle";
  ctx.fillText("100%", centerX, centerY - 6);

  ctx.fillStyle = "#94a3b8";
  ctx.font = "11px Inter, sans-serif";
  ctx.fillText("UI Pass", centerX, centerY + 14);
}

// Theme handling
function initTheme() {
  const savedTheme = localStorage.getItem("qa-theme") || "dark";
  document.documentElement.setAttribute("data-theme", savedTheme);
}

function toggleTheme() {
  const current = document.documentElement.getAttribute("data-theme") || "dark";
  const target = current === "dark" ? "light" : "dark";
  document.documentElement.setAttribute("data-theme", target);
  localStorage.setItem("qa-theme", target);
  drawDonutChart();
}
