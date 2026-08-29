# Test Strategy — E-Commerce QA Automation Framework

## 1. Introduction

This document defines the test strategy for the E-Commerce QA Automation Framework. It outlines the testing approach, types, scope, tools, and quality criteria for validating e-commerce web applications (SauceDemo and AutomationExercise).

---

## 2. Scope

### 2.1 In Scope

| Area | Details |
|------|---------|
| **User Authentication** | Login, Logout, Registration, Session Management |
| **Product Management** | Product listing, sorting, filtering, search, product details |
| **Shopping Cart** | Add to cart, remove from cart, cart badge, cart persistence |
| **Checkout** | Form validation, order review, order completion |
| **API Testing** | Products API, Brands API, User API, Search API |
| **Cross-functional** | Navigation, error handling, data validation |

### 2.2 Out of Scope

- Payment gateway integration (demo sites don't process real payments)
- Performance/load testing
- Security penetration testing
- Mobile responsive testing
- Accessibility testing (WCAG compliance)
- Database-level testing
- Multi-browser testing (Chrome only in current scope)

---

## 3. Testing Types

### 3.1 Functional Testing
Validates that each feature works according to requirements.

**Covered features:**
- Login with valid/invalid credentials
- User registration with form validation
- Product search and filtering
- Shopping cart operations
- Checkout workflow
- API endpoint functionality

### 3.2 Smoke Testing
Quick validation of critical paths after each build.

**Smoke test suite includes:**
- Valid login
- Products page load
- Add product to cart
- Complete checkout flow
- API products endpoint

**Command:** `mvn test -Dgroups=smoke`

### 3.3 Sanity Testing
Focused testing of specific modules after bug fixes.

**Approach:** Run tests for the affected module only using TestNG groups or specific test classes.

### 3.4 Regression Testing
Full suite execution to ensure existing functionality is not broken.

**Command:** `mvn test -Dgroups=regression`

### 3.5 Negative Testing
Validates application behavior with invalid inputs.

**Scenarios covered:**
- Invalid login credentials
- Empty required fields
- Special characters in inputs
- Unsupported HTTP methods on APIs
- Missing API parameters

### 3.6 Boundary Testing
Tests values at the boundaries of acceptable ranges.

**Scenarios covered:**
- Empty cart checkout attempt
- Special characters in search
- Maximum/minimum input lengths
- Edge values for quantity fields

### 3.7 UI Testing
Automated browser-based testing using Selenium WebDriver.

**Approach:**
- Page Object Model design pattern
- Explicit waits (no Thread.sleep)
- Screenshot capture on failure
- Chrome browser with headless option

### 3.8 API Testing
REST API testing using REST Assured.

**Validation points:**
- HTTP status codes (200, 400, 404, 405)
- Response body content
- Response headers
- Response time
- JSON field validation
- Method support verification

### 3.9 Data-Driven Testing
Tests executed with multiple data sets.

**Implementation:**
- TestNG DataProvider
- External JSON test data files
- Multiple credential sets for login
- Multiple form data sets for checkout

### 3.10 Compatibility Testing
**Current scope:** Chrome browser on Windows 11
**Future scope:** Firefox, Edge, Safari; multiple OS versions

---

## 4. Test Levels

| Level | Scope | When |
|-------|-------|------|
| **Unit** | Individual page methods | During development |
| **Integration** | Page interactions, API calls | After unit tests pass |
| **System** | End-to-end user flows | After integration tests pass |
| **Acceptance** | Business requirements validation | Before release |

---

## 5. Test Environment

| Component | Details |
|-----------|---------|
| **OS** | Windows 11 |
| **Browser** | Google Chrome 151.x |
| **Java** | JDK 25.0.4 (LTS) |
| **Build Tool** | Apache Maven 3.9.15 |
| **Test Framework** | TestNG 7.10.2 |
| **Automation Tool** | Selenium WebDriver 4.27.0 |
| **API Tool** | REST Assured 5.5.0 |
| **Reporting** | ExtentReports 5.1.2 |
| **CI/CD** | GitHub Actions |

---

## 6. Risk-Based Testing

| Risk | Probability | Impact | Mitigation |
|------|------------|--------|------------|
| Demo website downtime | Medium | High | Screenshots in reports; retry mechanisms; document as known limitation |
| Locator changes on demo sites | Medium | High | Use stable locators (id, data-test attributes); POM pattern for easy updates |
| Flaky tests due to timing | Medium | Medium | Explicit waits; no Thread.sleep; retry on failure |
| Test data conflicts | Low | Medium | Unique data per run (UUID-based emails); test isolation |
| Browser version mismatch | Low | Low | WebDriverManager auto-manages driver versions |

---

## 7. Entry and Exit Criteria

### Entry Criteria
- Test environment is set up and accessible
- Test data is prepared
- Application under test is deployed and accessible
- Test cases are reviewed and approved

### Exit Criteria
- All planned test cases are executed
- All critical/high severity defects are resolved
- Smoke test pass rate ≥ 100%
- Overall pass rate ≥ 90%
- Test report is generated and reviewed

---

## 8. Defect Management

### Severity Levels
| Level | Description | Example |
|-------|------------|---------|
| **Critical** | System crash, data loss | Application not loading |
| **High** | Major feature broken | Cannot complete checkout |
| **Medium** | Feature works with workaround | Missing form validation |
| **Low** | Cosmetic/minor issue | Sort dropdown visual reset |

### Priority Levels
| Level | Description | Action |
|-------|------------|--------|
| **P1 - Urgent** | Fix immediately | Block release |
| **P2 - High** | Fix in current sprint | Schedule for next build |
| **P3 - Medium** | Fix in next sprint | Plan for upcoming release |
| **P4 - Low** | Fix when possible | Backlog |

---

## 9. Test Deliverables

| Deliverable | Location |
|------------|----------|
| Test Cases | `test-cases/test-cases.xlsx` |
| Automated Test Scripts | `src/test/java/` |
| Test Data | `src/test/resources/testdata/` |
| Bug Reports | `bug-reports/` |
| Test Reports | `reports/ExtentReport.html` |
| Screenshots | `screenshots/` |
| Logs | `logs/test-execution.log` |
| Traceability Matrix | `docs/TRACEABILITY_MATRIX.xlsx` |
| STLC Documentation | `docs/STLC.md` |
| This Test Strategy | `docs/TEST_STRATEGY.md` |
