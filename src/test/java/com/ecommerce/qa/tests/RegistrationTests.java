package com.ecommerce.qa.tests;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.pages.automationexercise.*;
import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.UUID;

/**
 * Test class for Registration and Search on AutomationExercise.
 * Uses a unique email per test run to avoid "already exists" errors.
 * Gracefully skips if AutomationExercise is behind Cloudflare bot challenge.
 */
public class RegistrationTests extends BaseTest {

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    public void verifySiteAccessible() {
        navigateToAutomationExercise();
        String title = driver.getTitle();
        String pageSource = driver.getPageSource();
        if (pageSource.contains("Please wait") && pageSource.contains("request is being verified") 
                || pageSource.contains("Cloudflare") || title.contains("Just a moment")) {
            throw new SkipException("AutomationExercise is temporarily behind Cloudflare bot challenge — skipping test");
        }
    }

    @Test(groups = {"smoke", "regression"}, priority = 1,
            description = "Verify user registration on AutomationExercise")
    public void testUserRegistration() {
        AEHomePage homePage = new AEHomePage(driver);
        homePage.dismissConsentPopup();
        AELoginPage loginPage = homePage.goToLoginPage();

        Assert.assertTrue(loginPage.isSignupFormVisible(),
                "Signup form should be visible");

        // Use unique email to avoid "already exists" error
        String uniqueEmail = "testuser_" + UUID.randomUUID().toString().substring(0, 8) + "@test.com";

        AESignupPage signupPage = loginPage.startSignup("Test User", uniqueEmail);
        Assert.assertTrue(signupPage.isSignupFormVisible(),
                "Registration form should be displayed");

        signupPage.fillRegistrationForm(
                "Test@1234",     // password
                "15",            // day
                "6",             // month (June)
                "1995",          // year
                "Test",          // first name
                "User",          // last name
                "Test Corp",     // company
                "123 Test St",   // address1
                "Apt 4B",        // address2
                "United States", // country
                "California",    // state
                "Los Angeles",   // city
                "90001",         // zipcode
                "1234567890"     // mobile
        );
        signupPage.clickCreateAccount();

        Assert.assertTrue(signupPage.isAccountCreated(),
                "Account should be created successfully");
        Assert.assertEquals(signupPage.getAccountCreatedText(), "ACCOUNT CREATED!",
                "Confirmation text should say 'ACCOUNT CREATED!'");
    }

    @Test(groups = {"regression"}, priority = 2,
            description = "Verify product search on AutomationExercise")
    public void testProductSearch() {
        AEHomePage homePage = new AEHomePage(driver);
        homePage.dismissConsentPopup();
        AEProductsPage productsPage = homePage.goToProductsPage();

        Assert.assertTrue(productsPage.isProductsPageVisible(),
                "Products page should be visible");

        productsPage.searchProduct("Top");

        Assert.assertTrue(productsPage.isSearchResultsDisplayed(),
                "Search results header should be displayed");
        Assert.assertTrue(productsPage.getSearchResultCount() > 0,
                "Search should return at least one result for 'Top'");
    }

    @Test(groups = {"regression"}, priority = 3,
            description = "Verify product detail page on AutomationExercise")
    public void testProductDetailPage() {
        AEHomePage homePage = new AEHomePage(driver);
        homePage.dismissConsentPopup();
        AEProductsPage productsPage = homePage.goToProductsPage();

        AEProductDetailPage detailPage = productsPage.viewFirstProduct();

        Assert.assertFalse(detailPage.getProductName().isEmpty(),
                "Product name should not be empty");
        Assert.assertFalse(detailPage.getProductPrice().isEmpty(),
                "Product price should not be empty");
    }
}
