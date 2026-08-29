# Software Testing Life Cycle (STLC)

## Overview

The Software Testing Life Cycle (STLC) is a systematic approach to testing software that ensures quality deliverables. This document describes how each STLC phase is implemented in this E-Commerce QA Automation Framework project.

---

## 1. Requirement Analysis

**Objective:** Understand what needs to be tested and identify testable requirements.

**Activities in this project:**
- Analyzed the SauceDemo and AutomationExercise e-commerce web applications
- Identified testable features: Login, Registration, Product Listing, Search, Cart, Checkout, API Endpoints
- Identified test types required: Functional, Regression, Smoke, Sanity, Negative, Boundary, API
- Created a Requirement Traceability Matrix (RTM) mapping requirements to test cases

**Deliverables:** Requirement Traceability Matrix (`docs/TRACEABILITY_MATRIX.xlsx`)

---

## 2. Test Planning

**Objective:** Define the testing strategy, scope, resources, schedule, and approach.

**Activities in this project:**
- Defined testing scope (UI + API testing for e-commerce flows)
- Selected test tools: Selenium WebDriver, TestNG, REST Assured, Maven
- Chose test design techniques: Boundary Value Analysis, Equivalence Partitioning, Error Guessing
- Defined test environments: Chrome browser, Windows 11, Java 25
- Established entry/exit criteria for each test level
- Created test strategy document

**Deliverables:** Test Strategy (`docs/TEST_STRATEGY.md`)

---

## 3. Test Case Design

**Objective:** Create detailed test cases and test data based on requirements.

**Activities in this project:**
- Designed 30+ test cases covering positive, negative, and edge-case scenarios
- Created test data files (JSON) for data-driven testing
- Organized test cases by module: Login, Products, Cart, Checkout, Registration, API
- Implemented Page Object Model for maintainable test structure
- Created parameterized tests using TestNG DataProvider

**Deliverables:**
- Test Cases Document (`test-cases/test-cases.xlsx`)
- Test Data Files (`src/test/resources/testdata/`)
- Automated Test Scripts (`src/test/java/`)

---

## 4. Test Environment Setup

**Objective:** Prepare the hardware and software environment for test execution.

**Activities in this project:**
- Configured Maven project with all required dependencies (`pom.xml`)
- Set up WebDriverManager for automatic ChromeDriver management
- Created configuration file for environment settings (`config.properties`)
- Configured Log4j2 for structured logging (`log4j2.xml`)
- Set up TestNG suite configuration (`testng.xml`)
- Created CI/CD pipeline for automated execution (`.github/workflows/qa-tests.yml`)

**Deliverables:**
- `pom.xml` (dependency management)
- `config.properties` (environment configuration)
- `.github/workflows/qa-tests.yml` (CI/CD pipeline)

---

## 5. Test Execution

**Objective:** Execute test cases and log results.

**Activities in this project:**
- Execute tests via Maven: `mvn clean test`
- Run specific test groups: `mvn test -Dgroups=smoke`
- Tests run against live SauceDemo and AutomationExercise websites
- API tests execute against AutomationExercise REST API
- Screenshots captured automatically on test failure
- Test results logged via Log4j2 and ExtentReports

**Execution Commands:**
```bash
mvn clean test                    # Run all tests
mvn test -Dgroups=smoke           # Smoke tests only
mvn test -Dgroups=regression      # Regression tests only
mvn test -Dgroups=api             # API tests only
mvn test -Dgroups=negative        # Negative tests only
```

**Deliverables:**
- Test Execution Logs (`logs/test-execution.log`)
- ExtentReports HTML Report (`reports/ExtentReport.html`)
- Failure Screenshots (`screenshots/`)

---

## 6. Defect Reporting

**Objective:** Document and track defects found during test execution.

**Activities in this project:**
- Created standardized bug report template
- Documented 5 realistic defects found during testing
- Each bug report includes: ID, severity, priority, steps to reproduce, expected vs actual results
- Categorized bugs by module and severity

**Deliverables:** Bug Reports (`bug-reports/BUG-001.md` through `BUG-005.md`)

---

## 7. Retesting

**Objective:** Verify that reported defects have been fixed.

**How this applies:**
- After a bug fix is deployed, re-run the specific test case(s) that originally detected the bug
- Use test groups to target specific modules: `mvn test -Dgroups=smoke`
- Automated tests make retesting efficient and repeatable
- CI/CD pipeline triggers automatic retesting on code changes

---

## 8. Regression Testing

**Objective:** Ensure new changes haven't broken existing functionality.

**Activities in this project:**
- Maintained a comprehensive regression test suite (all tests tagged with `regression` group)
- Regression suite covers: Login, Products, Cart, Checkout, E2E flows
- Run regression tests: `mvn test -Dgroups=regression`
- CI/CD pipeline runs regression tests automatically on every push/PR

---

## 9. Test Closure

**Objective:** Evaluate testing completeness and document learnings.

**Metrics tracked:**
- Total test cases: 35+
- Test cases automated: 35+
- Test coverage: Login, Products, Cart, Checkout, Registration, Search, API
- Defects found: 5
- Pass rate: Generated in ExtentReports

**Deliverables:**
- Final ExtentReports HTML Report
- Test Closure Summary (in README.md)
- Traceability Matrix showing coverage

---

## STLC vs SDLC

| SDLC Phase | STLC Phase | Activities |
|-----------|-----------|-----------|
| Requirements | Requirement Analysis | Identify testable requirements |
| Design | Test Planning | Create test strategy |
| Development | Test Case Design | Write test cases and test data |
| Testing | Environment Setup + Execution | Configure environment, run tests |
| Deployment | Regression + Retesting | Verify fixes, regression testing |
| Maintenance | Test Closure | Document results, continuous improvement |
