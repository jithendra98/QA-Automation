package com.ecommerce.qa.tests;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.config.ConfigReader;
import com.ecommerce.qa.pages.saucedemo.LoginPage;
import com.ecommerce.qa.pages.saucedemo.ProductsPage;
import com.ecommerce.qa.pages.saucedemo.HeaderComponent;
import com.ecommerce.qa.utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

/**
 * Test class for Login functionality on SauceDemo.
 * Covers positive, negative, and edge-case login scenarios.
 */
public class LoginTests extends BaseTest {

    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return JsonDataReader.getTestData("src/test/resources/testdata/login-data.json");
    }

    // ======================== Smoke Tests ========================

    @Test(groups = {"smoke", "sanity"}, priority = 1,
            description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        ProductsPage productsPage = loginPage.login(
                ConfigReader.getSauceDemoUsername(),
                ConfigReader.getSauceDemoPassword()
        );

        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Should navigate to Products page after valid login");
        Assert.assertEquals(productsPage.getPageTitleText(), "Products",
                "Products page title should be 'Products'");
    }

    @Test(groups = {"smoke"}, priority = 2,
            description = "Verify login page elements are displayed")
    public void testLoginPageElementsDisplayed() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        Assert.assertTrue(loginPage.isLoginButtonDisplayed(),
                "Login button should be visible");
    }

    // ======================== Negative Tests ========================

    @Test(groups = {"negative", "regression"}, priority = 3,
            description = "Verify error message for invalid username/password")
    public void testInvalidCredentials() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginExpectingError("invalid_user", "wrong_password");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be displayed for invalid credentials");
        String errorMsg = loginPage.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("Username and password do not match"),
                "Error message should indicate credential mismatch. Actual: " + errorMsg);
    }

    @Test(groups = {"negative", "regression"}, priority = 4,
            description = "Verify error message for locked-out user")
    public void testLockedOutUser() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginExpectingError("locked_out_user", "secret_sauce");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should be displayed for locked out user");
        String errorMsg = loginPage.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("locked out"),
                "Error message should indicate user is locked out. Actual: " + errorMsg);
    }

    @Test(groups = {"negative", "regression"}, priority = 5,
            description = "Verify error message when username is empty")
    public void testEmptyUsername() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginExpectingError("", "secret_sauce");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error should be displayed for empty username");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"),
                "Error should indicate username is required");
    }

    @Test(groups = {"negative", "regression"}, priority = 6,
            description = "Verify error message when password is empty")
    public void testEmptyPassword() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginExpectingError("standard_user", "");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error should be displayed for empty password");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Password is required"),
                "Error should indicate password is required");
    }

    @Test(groups = {"negative"}, priority = 7,
            description = "Verify error message when both fields are empty")
    public void testEmptyBothFields() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        loginPage.loginExpectingError("", "");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error should be displayed for empty fields");
        Assert.assertTrue(loginPage.getErrorMessage().contains("Username is required"),
                "Error should indicate username is required first");
    }

    // ======================== Regression Tests ========================

    @Test(groups = {"regression"}, priority = 8,
            description = "Verify login-logout cycle works correctly")
    public void testLoginLogoutCycle() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        // Login
        loginPage.login(
                ConfigReader.getSauceDemoUsername(),
                ConfigReader.getSauceDemoPassword()
        );

        // Logout
        HeaderComponent header = new HeaderComponent(driver);
        LoginPage returnedLoginPage = header.logout();

        Assert.assertTrue(returnedLoginPage.isLoginButtonDisplayed(),
                "Should return to login page after logout");
        Assert.assertTrue(driver.getCurrentUrl().contains("saucedemo.com"),
                "URL should be the SauceDemo login page");
    }

    @Test(groups = {"regression"}, priority = 9,
            description = "Verify data-driven login with multiple credential sets",
            dataProvider = "invalidLoginData")
    public void testDataDrivenLogin(Map<String, String> data) {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        String username = data.get("username");
        String password = data.get("password");
        String expectedResult = data.get("expectedResult");

        if ("success".equals(expectedResult)) {
            ProductsPage productsPage = loginPage.login(username, password);
            Assert.assertTrue(productsPage.isOnProductsPage(),
                    "Login should succeed for valid credentials");
        } else {
            loginPage.loginExpectingError(username, password);
            Assert.assertTrue(loginPage.isErrorDisplayed(),
                    "Error should be displayed for: " + expectedResult);
        }
    }
}
