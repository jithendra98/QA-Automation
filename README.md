# 🛒 E-Commerce QA Automation Framework

A comprehensive, portfolio-quality QA Automation Framework for testing e-commerce web applications. Built with **Java**, **Selenium WebDriver**, **TestNG**, **REST Assured**, and **Maven**, following industry best practices including **Page Object Model**, **Data-Driven Testing**, and **CI/CD integration**.

---

## 📋 Project Overview

This project demonstrates end-to-end QA automation capabilities by testing two public e-commerce demo applications:

| Application | Purpose | URL |
|------------|---------|-----|
| **SauceDemo** (Sauce Labs) | UI Testing — Login, Products, Cart, Checkout | https://www.saucedemo.com |
| **AutomationExercise** | UI Testing — Registration, Search, Product Details | https://www.automationexercise.com |
| **AutomationExercise API** | API Testing — Products, Brands, Users, Search | https://automationexercise.com/api |
| **Ranorex-Style Dashboard** | Interactive QA Automation Intelligence UI | [`ui/index.html`](file:///c:/B-Tech/SEM6/Projects%20for%20Job/QA%20automation/ui/index.html) |

### Business Scenario

Testing a realistic e-commerce platform covering the complete shopping journey:
1. User Registration & Authentication
2. Product Browsing, Search & Sorting
3. Shopping Cart Management
4. Checkout & Order Placement
5. API Endpoint Validation

---

## 🎯 Objectives

- Automate **35+ test cases** covering functional, regression, smoke, negative, and boundary testing
- Implement **Page Object Model** design pattern for maintainable test architecture
- Demonstrate **data-driven testing** with external test data (JSON/Excel)
- Validate **REST APIs** with status codes, response bodies, headers, and response times
- Generate **professional HTML reports** with screenshots on failure
- Provide **CI/CD pipeline** configuration for automated test execution

---

## ✅ Features Tested

### UI Testing (Selenium WebDriver)
- ✅ User login (valid, invalid, locked out, empty fields)
- ✅ User registration with form validation
- ✅ Product listing and count verification
- ✅ Product sorting (Name A-Z, Z-A, Price Low-High, High-Low)
- ✅ Product detail page navigation
- ✅ Add/remove products from cart
- ✅ Cart badge count updates
- ✅ Cart persistence across navigation
- ✅ Checkout form validation (missing fields)
- ✅ Complete checkout flow
- ✅ Order confirmation
- ✅ Logout functionality
- ✅ End-to-end purchase flows

### API Testing (REST Assured)
- ✅ GET all products list
- ✅ GET all brands list
- ✅ POST search products
- ✅ POST verify login (valid/invalid)
- ✅ POST create user account
- ✅ DELETE user account
- ✅ Method not supported validation (POST/PUT/DELETE)
- ✅ Missing parameter validation
- ✅ Response time validation
- ✅ Header validation

---

## 🧪 Testing Types

| Type | Description | Command |
|------|------------|---------|
| **Smoke** | Critical path validation | `mvn test -Dgroups=smoke` |
| **Regression** | Full feature coverage | `mvn test -Dgroups=regression` |
| **Negative** | Invalid input handling | `mvn test -Dgroups=negative` |
| **API** | REST API endpoint testing | `mvn test -Dgroups=api` |
| **E2E** | End-to-end user journeys | `mvn test -Dtest=E2ETests` |
| **All Tests** | Complete test suite | `mvn clean test` |

---

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|-----------|---------|---------|
| **Java** | 17+ (compatible with 25) | Programming language |
| **Selenium WebDriver** | 4.27.0 | Browser automation |
| **TestNG** | 7.10.2 | Test framework |
| **REST Assured** | 5.5.0 | API testing |
| **Maven** | 3.9+ | Build & dependency management |
| **ExtentReports** | 5.1.2 | HTML test reporting |
| **Apache POI** | 5.3.0 | Excel file handling |
| **Log4j2** | 2.24.3 | Logging framework |
| **SLF4J** | 2.0.16 | Logging facade |
| **WebDriverManager** | 5.9.2 | Automatic driver management |
| **Jackson** | 2.18.2 | JSON parsing |

---

## 🏗️ Framework Architecture

```
Page Object Model (POM) Design Pattern
├── BasePage         → Common web interactions, waits, JS utilities
├── BaseTest         → WebDriver lifecycle, browser config, screenshot capture
├── Page Objects     → One class per page with locators and methods
├── Test Classes     → Test logic using page objects and assertions
├── Utilities        → Reusable helpers (data readers, waits, screenshots)
├── Listeners        → TestNG listener + ExtentReports integration
└── Configuration    → Externalized settings (no hardcoded values)
```

---

## 📁 Project Structure

```
QA automation/
├── pom.xml                              # Maven build configuration
├── README.md                            # This file
├── .gitignore                           # Git ignore rules
│
├── .github/workflows/
│   └── qa-tests.yml                     # CI/CD pipeline (GitHub Actions)
│
├── docs/
│   ├── STLC.md                          # Software Testing Life Cycle
│   ├── TEST_STRATEGY.md                 # Test Strategy document
│   └── TRACEABILITY_MATRIX.xlsx         # Requirements ↔ Test Cases mapping
│
├── test-cases/
│   └── test-cases.xlsx                  # 35 documented test cases
│
├── bug-reports/
│   ├── BUG-001.md                       # Sort dropdown reset
│   ├── BUG-002.md                       # Cart badge stale count
│   ├── BUG-003.md                       # Invalid zip code accepted
│   ├── BUG-004.md                       # Broken images (problem_user)
│   └── BUG-005.md                       # No quantity update in cart
│
├── screenshots/                         # Auto-generated failure screenshots
├── reports/                             # Auto-generated ExtentReports
├── logs/                                # Auto-generated test logs
│
└── src/
    ├── main/java/com/ecommerce/qa/
    │   ├── api/
    │   │   └── ApiClient.java           # REST Assured API client
    │   ├── base/
    │   │   ├── BasePage.java            # Common page interactions
    │   │   └── BaseTest.java            # WebDriver lifecycle management
    │   ├── config/
    │   │   └── ConfigReader.java        # Configuration loader
    │   ├── pages/
    │   │   ├── saucedemo/
    │   │   │   ├── LoginPage.java
    │   │   │   ├── ProductsPage.java
    │   │   │   ├── ProductDetailPage.java
    │   │   │   ├── CartPage.java
    │   │   │   ├── CheckoutStepOnePage.java
    │   │   │   ├── CheckoutStepTwoPage.java
    │   │   │   ├── CheckoutCompletePage.java
    │   │   │   └── HeaderComponent.java
    │   │   └── automationexercise/
    │   │       ├── AEHomePage.java
    │   │       ├── AELoginPage.java
    │   │       ├── AESignupPage.java
    │   │       ├── AEProductsPage.java
    │   │       ├── AEProductDetailPage.java
    │   │       └── AECartPage.java
    │   └── utils/
    │       ├── ScreenshotUtil.java
    │       ├── WaitUtil.java
    │       ├── JsonDataReader.java
    │       ├── ExcelDataReader.java
    │       └── ExcelGenerator.java
    │
    └── test/
        ├── java/com/ecommerce/qa/
        │   ├── tests/
        │   │   ├── LoginTests.java       # 9 login test cases
        │   │   ├── ProductTests.java     # 9 product test cases
        │   │   ├── CartTests.java        # 7 cart test cases
        │   │   ├── CheckoutTests.java    # 9 checkout test cases
        │   │   ├── E2ETests.java         # 3 end-to-end test cases
        │   │   └── RegistrationTests.java # 3 registration/search tests
        │   ├── apiTests/
        │   │   ├── ProductApiTests.java  # 7 product API tests
        │   │   └── UserApiTests.java     # 6 user API tests
        │   └── listeners/
        │       ├── TestListener.java     # TestNG listener
        │       └── ExtentReportManager.java # Report configuration
        │
        └── resources/
            ├── config.properties         # Framework configuration
            ├── log4j2.xml                # Logging configuration
            ├── testng.xml                # TestNG suite definition
            └── testdata/
                ├── login-data.json       # Login test data
                ├── checkout-data.json    # Checkout form test data
                └── search-data.json      # Search test data
```

---

## ⚙️ Prerequisites

- **Java JDK 17+** (tested with JDK 25)
- **Apache Maven 3.9+**
- **Google Chrome** browser installed
- **Git** (optional, for version control)
- **Internet connection** (required to access demo websites)

---

## 📦 Installation

```bash
# Clone the repository
git clone https://github.com/yourusername/ecommerce-qa-automation.git
cd ecommerce-qa-automation

# Install dependencies
mvn clean install -DskipTests

# Verify compilation
mvn compile
```

---

## 🔧 Configuration

All settings are in `src/test/resources/config.properties`:

```properties
# Browser
browser=chrome
headless=false

# URLs
saucedemo.baseUrl=https://www.saucedemo.com
ae.baseUrl=https://www.automationexercise.com
ae.apiBaseUrl=https://automationexercise.com/api

# Waits (seconds)
implicit.wait=10
explicit.wait=15

# Screenshots
screenshot.on.failure=true
```

### Environment Variables (for sensitive data)
```bash
# Override credentials via environment variables
set SAUCEDEMO_USERNAME=standard_user
set SAUCEDEMO_PASSWORD=secret_sauce
```

### Headless Mode
```bash
# Run in headless mode (no browser window)
mvn test -Dheadless=true
```

---

## 🚀 How to Run Tests

### Run All Tests
```bash
mvn clean test
```

### Run by Test Group
```bash
# Smoke tests (critical paths)
mvn test -Dgroups=smoke

# Regression tests (comprehensive)
mvn test -Dgroups=regression

# Negative tests (invalid inputs)
mvn test -Dgroups=negative

# API tests only
mvn test -Dgroups=api
```

### Run Specific Test Class
```bash
mvn test -Dtest=LoginTests
mvn test -Dtest=CartTests
mvn test -Dtest=E2ETests
mvn test -Dtest=ProductApiTests
```

### Run in Headless Mode
```bash
mvn clean test -Dheadless=true
```

---

## 📊 Test Reports

After running tests, reports are generated automatically:

| Report | Location |
|--------|----------|
| **ExtentReports (HTML)** | `reports/ExtentReport.html` |
| **TestNG Default Report** | `test-output/index.html` |
| **Failure Screenshots** | `screenshots/` |
| **Execution Logs** | `logs/test-execution.log` |

Open `reports/ExtentReport.html` in a browser to view:
- Total tests executed
- Pass/Fail/Skip counts
- Execution time per test
- Failure reasons with stack traces
- Screenshots embedded for failed UI tests
- System information (OS, browser, Java version)

---

## 📈 Sample Test Results

| Module | Tests | Pass | Fail | Skip |
|--------|-------|------|------|------|
| Login | 9 | ✅ | - | - |
| Products | 9 | ✅ | - | - |
| Cart | 7 | ✅ | - | - |
| Checkout | 9 | ✅ | - | - |
| E2E | 3 | ✅ | - | - |
| Registration | 3 | ✅ | - | - |
| API (Products) | 7 | ✅ | - | - |
| API (Users) | 6 | ✅ | - | - |
| **Total** | **53** | - | - | - |

---

## 🔮 Future Improvements

- [ ] Cross-browser testing (Firefox, Edge, Safari)
- [ ] Parallel test execution with Selenium Grid
- [ ] Docker containerization for consistent test environments
- [ ] Performance testing integration (JMeter/Gatling)
- [ ] Accessibility testing (WCAG compliance)
- [ ] Visual regression testing (Percy/Applitools)
- [ ] Mobile responsive testing
- [ ] Database validation layer
- [ ] BDD integration with Cucumber
- [ ] Test data management with database seeding

---

## 💼 Skills Demonstrated

| Category | Skills |
|----------|--------|
| **Programming** | Java, Object-Oriented Programming |
| **UI Automation** | Selenium WebDriver, Page Object Model, Explicit Waits |
| **API Automation** | REST Assured, HTTP Methods, JSON Validation |
| **Test Framework** | TestNG, DataProvider, Groups, Listeners, Assertions |
| **Build Tool** | Maven, Dependency Management, Profiles |
| **Reporting** | ExtentReports, HTML Reports, Screenshot Capture |
| **Data-Driven** | JSON Test Data, Excel Reading (Apache POI), TestNG DataProvider |
| **Logging** | Log4j2, SLF4J |
| **Testing Types** | Smoke, Regression, Negative, Boundary, E2E, API |
| **QA Process** | STLC, SDLC, Test Strategy, Test Cases, Bug Reports, RTM |
| **CI/CD** | GitHub Actions, Automated Pipeline |
| **Version Control** | Git, GitHub |

---

## 🎤 60-Second Project Explanation

> "I built a comprehensive QA Automation Framework that tests e-commerce web applications using Java, Selenium WebDriver, TestNG, and REST Assured. The framework follows the Page Object Model design pattern, which separates test logic from page interactions for better maintainability. I automated 35+ test cases covering login, product browsing, shopping cart, checkout, and REST API endpoints. The framework includes data-driven testing with external JSON test data, professional HTML reports via ExtentReports with automatic screenshot capture on failures, and structured logging with Log4j2. I also created QA documentation including test cases, bug reports, an STLC document, test strategy, and a requirements traceability matrix. The project is CI/CD ready with a GitHub Actions pipeline that runs smoke tests on every push."

---

## 📝 Resume-Ready Project Description

**E-Commerce QA Automation Framework** | Java, Selenium, TestNG, REST Assured, Maven

- Designed and implemented a comprehensive automation framework testing e-commerce web applications with **35+ automated test cases** covering UI and API testing using **Page Object Model** design pattern
- Built **data-driven test suites** using TestNG DataProvider with external JSON/Excel test data, covering positive, negative, boundary, and end-to-end test scenarios
- Developed **REST API test automation** using REST Assured to validate product, user, and search endpoints with status code, response body, header, and response time assertions
- Implemented professional **HTML test reporting** (ExtentReports) with automatic screenshot capture on test failures, structured logging (Log4j2), and CI/CD pipeline (GitHub Actions)
- Created comprehensive QA documentation including test strategy, STLC process, requirements traceability matrix, 35+ test cases, and 5 detailed bug reports following industry-standard defect reporting practices

---

## 📚 Documentation

| Document | Location | Description |
|----------|----------|-------------|
| Test Cases | `test-cases/test-cases.xlsx` | 35 documented test cases |
| Bug Reports | `bug-reports/` | 5 realistic defect reports |
| STLC | `docs/STLC.md` | Testing lifecycle process |
| Test Strategy | `docs/TEST_STRATEGY.md` | Comprehensive test strategy |
| Traceability Matrix | `docs/TRACEABILITY_MATRIX.xlsx` | Requirements ↔ tests mapping |

---

## 👤 Author

QA Automation Portfolio Project — Personal project for demonstrating QA automation skills.

---

## 📄 License

This project is for educational and portfolio purposes.
