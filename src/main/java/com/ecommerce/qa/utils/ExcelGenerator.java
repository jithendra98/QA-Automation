package com.ecommerce.qa.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Utility to generate the test-cases.xlsx and TRACEABILITY_MATRIX.xlsx files.
 * Run this class once to create the Excel documentation files.
 */
public class ExcelGenerator {

    public static void main(String[] args) throws IOException {
        generateTestCases();
        generateTraceabilityMatrix();
        System.out.println("Excel files generated successfully!");
    }

    private static CellStyle createHeaderStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        Font font = wb.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setAlignment(HorizontalAlignment.CENTER);
        return style;
    }

    private static CellStyle createDataStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
        style.setWrapText(true);
        style.setVerticalAlignment(VerticalAlignment.TOP);
        return style;
    }

    private static void generateTestCases() throws IOException {
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Test Cases");
        CellStyle headerStyle = createHeaderStyle(wb);
        CellStyle dataStyle = createDataStyle(wb);

        String[] headers = {"Test Case ID", "Module", "Test Scenario", "Precondition",
                "Test Steps", "Test Data", "Expected Result", "Actual Result",
                "Status", "Priority", "Severity", "Type"};

        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        String[][] data = {
            {"TC-001", "Login", "Valid login with correct credentials", "User is on login page", "1. Enter valid username\n2. Enter valid password\n3. Click Login", "username: standard_user\npassword: secret_sauce", "User is navigated to Products page", "As expected", "Pass", "High", "Critical", "Smoke"},
            {"TC-002", "Login", "Invalid login with wrong password", "User is on login page", "1. Enter valid username\n2. Enter wrong password\n3. Click Login", "username: standard_user\npassword: wrong_pass", "Error message: 'Username and password do not match'", "As expected", "Pass", "High", "High", "Negative"},
            {"TC-003", "Login", "Login with empty username", "User is on login page", "1. Leave username empty\n2. Enter password\n3. Click Login", "username: (empty)\npassword: secret_sauce", "Error: 'Username is required'", "As expected", "Pass", "Medium", "Medium", "Negative"},
            {"TC-004", "Login", "Login with empty password", "User is on login page", "1. Enter username\n2. Leave password empty\n3. Click Login", "username: standard_user\npassword: (empty)", "Error: 'Password is required'", "As expected", "Pass", "Medium", "Medium", "Negative"},
            {"TC-005", "Login", "Login with locked out user", "User is on login page", "1. Enter locked_out_user\n2. Enter valid password\n3. Click Login", "username: locked_out_user\npassword: secret_sauce", "Error: 'Sorry, this user has been locked out'", "As expected", "Pass", "Medium", "High", "Negative"},
            {"TC-006", "Login", "Login with both fields empty", "User is on login page", "1. Leave both fields empty\n2. Click Login", "username: (empty)\npassword: (empty)", "Error: 'Username is required'", "As expected", "Pass", "Low", "Medium", "Negative"},
            {"TC-007", "Login", "Login-Logout cycle", "User is on login page", "1. Login with valid credentials\n2. Click hamburger menu\n3. Click Logout", "Valid credentials", "User returns to login page", "As expected", "Pass", "High", "High", "Regression"},
            {"TC-008", "Login", "Data-driven login with multiple datasets", "User is on login page", "1. Load test data from JSON\n2. Execute login for each dataset\n3. Verify result", "Multiple datasets from login-data.json", "Each dataset produces expected result", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-009", "Products", "Products page loads correctly", "User is logged in", "1. Login with valid credentials\n2. Verify Products page title\n3. Verify products are displayed", "Valid login credentials", "Products page title is 'Products' and products list is not empty", "As expected", "Pass", "High", "Critical", "Smoke"},
            {"TC-010", "Products", "Sort products by Name A-Z", "User is on Products page", "1. Select 'Name (A to Z)' from sort dropdown\n2. Verify product order", "N/A", "Products are sorted alphabetically A to Z", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-011", "Products", "Sort products by Name Z-A", "User is on Products page", "1. Select 'Name (Z to A)' from sort dropdown\n2. Verify product order", "N/A", "Products are sorted alphabetically Z to A", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-012", "Products", "Sort products by Price Low-High", "User is on Products page", "1. Select 'Price (low to high)' from sort dropdown\n2. Verify prices are ascending", "N/A", "Products are sorted by price in ascending order", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-013", "Products", "Sort products by Price High-Low", "User is on Products page", "1. Select 'Price (high to low)' from sort dropdown\n2. Verify prices are descending", "N/A", "Products are sorted by price in descending order", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-014", "Products", "Navigate to product detail page", "User is on Products page", "1. Click on a product name\n2. Verify product detail page loads", "First product in list", "Product detail page shows name, description, price, image", "As expected", "Pass", "High", "High", "Smoke"},
            {"TC-015", "Products", "Product detail back button", "User is on product detail page", "1. Navigate to product detail\n2. Click 'Back to products' button", "N/A", "User returns to Products page", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-016", "Products", "All products have positive prices", "User is on Products page", "1. Collect all product prices\n2. Verify each price > 0", "N/A", "All product prices are positive numbers", "As expected", "Pass", "Medium", "High", "Regression"},
            {"TC-017", "Products", "Verify product count is 6", "User is on Products page", "1. Count displayed products\n2. Verify count equals 6", "N/A", "6 products are displayed on the page", "As expected", "Pass", "Low", "Low", "Regression"},
            {"TC-018", "Cart", "Add single product to cart", "User is on Products page", "1. Click 'Add to cart' for first product\n2. Verify cart badge shows 1", "N/A", "Cart badge displays '1'", "As expected", "Pass", "High", "Critical", "Smoke"},
            {"TC-019", "Cart", "Add multiple products to cart", "User is on Products page", "1. Add Backpack to cart\n2. Add Bike Light to cart\n3. Verify badge shows 2\n4. Go to cart, verify 2 items", "N/A", "Cart badge shows 2, cart page lists 2 items", "As expected", "Pass", "High", "High", "Regression"},
            {"TC-020", "Cart", "Remove product from cart", "Product is in cart", "1. Add product to cart\n2. Go to cart\n3. Click Remove\n4. Verify cart is empty", "N/A", "Product is removed, cart is empty", "As expected", "Pass", "High", "High", "Regression"},
            {"TC-021", "Cart", "Cart badge updates correctly", "User is on Products page", "1. Add 2 products\n2. Remove 1 product\n3. Verify badge decrements", "N/A", "Badge updates from 2 to 1 after removal", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-022", "Cart", "Continue Shopping button", "User is on Cart page", "1. Go to cart\n2. Click 'Continue Shopping'", "N/A", "User returns to Products page", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-023", "Cart", "Cart persists after navigation", "Product is added to cart", "1. Add product\n2. View product detail\n3. Go back\n4. Check cart badge", "N/A", "Cart badge still shows correct count", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-024", "Cart", "Empty cart state", "No products in cart", "1. Go directly to cart without adding products\n2. Verify cart is empty", "N/A", "Cart page shows no items, no cart badge", "As expected", "Pass", "Low", "Medium", "Edge Case"},
            {"TC-025", "Checkout", "Complete checkout with valid info", "Product in cart", "1. Go to cart\n2. Click Checkout\n3. Fill first name, last name, zip\n4. Continue\n5. Finish", "John, Doe, 12345", "Order confirmation: 'Thank you for your order!'", "As expected", "Pass", "High", "Critical", "Smoke"},
            {"TC-026", "Checkout", "Checkout without first name", "On checkout step one", "1. Leave first name empty\n2. Enter last name and zip\n3. Click Continue", "firstName: (empty)", "Error: 'First Name is required'", "As expected", "Pass", "High", "High", "Negative"},
            {"TC-027", "Checkout", "Checkout without last name", "On checkout step one", "1. Enter first name\n2. Leave last name empty\n3. Enter zip\n4. Click Continue", "lastName: (empty)", "Error: 'Last Name is required'", "As expected", "Pass", "High", "High", "Negative"},
            {"TC-028", "Checkout", "Checkout without zip code", "On checkout step one", "1. Enter first name and last name\n2. Leave zip empty\n3. Click Continue", "zipCode: (empty)", "Error: 'Postal Code is required'", "As expected", "Pass", "High", "High", "Negative"},
            {"TC-029", "Checkout", "Cancel checkout step one", "On checkout step one", "1. Click Cancel button", "N/A", "User returns to Cart page", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-030", "Checkout", "Cancel checkout step two", "On checkout step two", "1. Fill checkout info\n2. Continue to overview\n3. Click Cancel", "Valid checkout data", "User returns to Products page", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-031", "E2E", "Full purchase flow", "User is on login page", "1. Login\n2. Add product\n3. Cart\n4. Checkout\n5. Confirm", "Valid credentials and checkout data", "Order completed successfully with confirmation message", "As expected", "Pass", "High", "Critical", "Smoke"},
            {"TC-032", "E2E", "Multi-product purchase", "User is logged in", "1. Add 3 products\n2. Remove 1\n3. Checkout\n4. Verify 2 items in order", "3 products", "Order completes with 2 items", "As expected", "Pass", "High", "High", "Regression"},
            {"TC-033", "Registration", "User registration on AutomationExercise", "User is on AE login page", "1. Enter name and email\n2. Fill registration form\n3. Create account", "Unique email address", "Account created: 'ACCOUNT CREATED!'", "As expected", "Pass", "High", "Critical", "Smoke"},
            {"TC-034", "Search", "Product search on AutomationExercise", "User is on AE products page", "1. Enter search term 'Top'\n2. Click search\n3. Verify results", "search: 'Top'", "Search results displayed with matching products", "As expected", "Pass", "Medium", "Medium", "Regression"},
            {"TC-035", "API", "GET all products list", "API is accessible", "1. Send GET /api/productsList\n2. Verify status 200\n3. Verify response contains 'products'", "N/A", "200 OK with products list in JSON", "As expected", "Pass", "High", "Critical", "API/Smoke"},
        };

        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            for (int j = 0; j < data[i].length; j++) {
                Cell cell = row.createCell(j);
                cell.setCellValue(data[i][j]);
                cell.setCellStyle(dataStyle);
            }
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.setColumnWidth(i, 5000);
        }
        sheet.setColumnWidth(2, 10000); // Test Scenario
        sheet.setColumnWidth(4, 12000); // Test Steps
        sheet.setColumnWidth(6, 10000); // Expected Result

        try (FileOutputStream out = new FileOutputStream("test-cases/test-cases.xlsx")) {
            wb.write(out);
        }
        wb.close();
        System.out.println("Generated: test-cases/test-cases.xlsx");
    }

    private static void generateTraceabilityMatrix() throws IOException {
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Traceability Matrix");
        CellStyle headerStyle = createHeaderStyle(wb);
        CellStyle dataStyle = createDataStyle(wb);

        String[] headers = {"Requirement ID", "Requirement", "Test Case ID(s)", "Test Type", "Status"};

        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        String[][] data = {
            {"REQ-001", "User shall be able to login with valid credentials", "TC-001, TC-007, TC-008", "Smoke, Regression", "Covered"},
            {"REQ-002", "System shall display error for invalid login", "TC-002, TC-003, TC-004, TC-005, TC-006", "Negative", "Covered"},
            {"REQ-003", "User shall view product listing after login", "TC-009, TC-017", "Smoke, Regression", "Covered"},
            {"REQ-004", "User shall sort products by name and price", "TC-010, TC-011, TC-012, TC-013", "Regression", "Covered"},
            {"REQ-005", "User shall view product details", "TC-014, TC-015, TC-016", "Smoke, Regression", "Covered"},
            {"REQ-006", "User shall add products to cart", "TC-018, TC-019", "Smoke, Regression", "Covered"},
            {"REQ-007", "User shall remove products from cart", "TC-020, TC-021", "Regression", "Covered"},
            {"REQ-008", "Cart badge shall reflect correct count", "TC-021, TC-023", "Regression", "Covered"},
            {"REQ-009", "User shall navigate between cart and products", "TC-022, TC-023, TC-024", "Regression, Edge", "Covered"},
            {"REQ-010", "User shall complete checkout with valid info", "TC-025, TC-031, TC-032", "Smoke, Regression", "Covered"},
            {"REQ-011", "Checkout shall validate required fields", "TC-026, TC-027, TC-028", "Negative", "Covered"},
            {"REQ-012", "User shall cancel checkout at any step", "TC-029, TC-030", "Regression", "Covered"},
            {"REQ-013", "User shall register a new account", "TC-033", "Smoke", "Covered"},
            {"REQ-014", "User shall search for products", "TC-034", "Regression", "Covered"},
            {"REQ-015", "API shall return product list", "TC-035", "API, Smoke", "Covered"},
            {"REQ-016", "User shall logout successfully", "TC-007", "Regression", "Covered"},
        };

        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            for (int j = 0; j < data[i].length; j++) {
                Cell cell = row.createCell(j);
                cell.setCellValue(data[i][j]);
                cell.setCellStyle(dataStyle);
            }
        }

        for (int i = 0; i < headers.length; i++) {
            sheet.setColumnWidth(i, 6000);
        }
        sheet.setColumnWidth(1, 12000); // Requirement
        sheet.setColumnWidth(2, 8000);  // Test Case IDs

        try (FileOutputStream out = new FileOutputStream("docs/TRACEABILITY_MATRIX.xlsx")) {
            wb.write(out);
        }
        wb.close();
        System.out.println("Generated: docs/TRACEABILITY_MATRIX.xlsx");
    }
}
