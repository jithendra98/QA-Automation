package com.ecommerce.qa.tests;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.config.ConfigReader;
import com.ecommerce.qa.pages.saucedemo.*;
import com.ecommerce.qa.utils.JsonDataReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

/**
 * Test class for Checkout functionality on SauceDemo.
 * Covers valid checkout flow, field validation, and cancellation.
 */
public class CheckoutTests extends BaseTest {

    private ProductsPage productsPage;

    @DataProvider(name = "checkoutData")
    public Object[][] checkoutData() {
        return JsonDataReader.getTestData("src/test/resources/testdata/checkout-data.json");
    }

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    public void loginAndAddProduct() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);
        productsPage = loginPage.login(
                ConfigReader.getSauceDemoUsername(),
                ConfigReader.getSauceDemoPassword()
        );
        // Add a product for checkout tests
        productsPage.addProductToCart("sauce-labs-backpack");
    }

    // ======================== Smoke Tests ========================

    @Test(groups = {"smoke"}, priority = 1,
            description = "Verify complete checkout flow with valid information")
    public void testSuccessfulCheckout() {
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();

        CheckoutStepTwoPage stepTwo = stepOne.fillInfoAndContinue("John", "Doe", "12345");

        Assert.assertTrue(stepTwo.isOnCheckoutStepTwo(),
                "Should be on checkout overview page");
        Assert.assertTrue(stepTwo.getItemCount() > 0,
                "Order summary should show items");

        CheckoutCompletePage completePage = stepTwo.finish();

        Assert.assertTrue(completePage.isOnCheckoutCompletePage(),
                "Should be on checkout complete page");
        Assert.assertEquals(completePage.getConfirmationHeader(), "Thank you for your order!",
                "Confirmation header should match");
    }

    @Test(groups = {"smoke"}, priority = 2,
            description = "Verify order confirmation message is displayed")
    public void testOrderConfirmationMessage() {
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();
        CheckoutStepTwoPage stepTwo = stepOne.fillInfoAndContinue("Jane", "Smith", "67890");
        CheckoutCompletePage completePage = stepTwo.finish();

        String confirmText = completePage.getConfirmationText();
        Assert.assertFalse(confirmText.isEmpty(),
                "Confirmation text should not be empty");
        Assert.assertTrue(completePage.isConfirmationImageDisplayed(),
                "Confirmation image should be displayed");
    }

    // ======================== Negative Tests ========================

    @Test(groups = {"negative"}, priority = 3,
            description = "Verify error when first name is missing during checkout")
    public void testCheckoutWithoutFirstName() {
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();

        stepOne.enterLastName("Doe");
        stepOne.enterZipCode("12345");
        stepOne.clickContinueExpectingError();

        Assert.assertTrue(stepOne.isErrorDisplayed(),
                "Error should be displayed for missing first name");
        Assert.assertTrue(stepOne.getErrorMessage().toLowerCase().contains("first name"),
                "Error should indicate first name is required. Actual: " + stepOne.getErrorMessage());
    }

    @Test(groups = {"negative"}, priority = 4,
            description = "Verify error when last name is missing during checkout")
    public void testCheckoutWithoutLastName() {
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();

        stepOne.enterFirstName("John");
        stepOne.enterZipCode("12345");
        stepOne.clickContinueExpectingError();

        Assert.assertTrue(stepOne.isErrorDisplayed(),
                "Error should be displayed for missing last name");
        Assert.assertTrue(stepOne.getErrorMessage().toLowerCase().contains("last name"),
                "Error should indicate last name is required. Actual: " + stepOne.getErrorMessage());
    }

    @Test(groups = {"negative"}, priority = 5,
            description = "Verify error when zip code is missing during checkout")
    public void testCheckoutWithoutZipCode() {
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();

        stepOne.enterFirstName("John");
        stepOne.enterLastName("Doe");
        stepOne.clickContinueExpectingError();

        Assert.assertTrue(stepOne.isErrorDisplayed(),
                "Error should be displayed for missing zip code");
        Assert.assertTrue(stepOne.getErrorMessage().toLowerCase().contains("postal code"),
                "Error should indicate postal code is required. Actual: " + stepOne.getErrorMessage());
    }

    @Test(groups = {"negative"}, priority = 6,
            description = "Verify error when all checkout fields are empty")
    public void testCheckoutAllFieldsEmpty() {
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();

        stepOne.clickContinueExpectingError();

        Assert.assertTrue(stepOne.isErrorDisplayed(),
                "Error should be displayed when all fields are empty");
    }

    // ======================== Regression Tests ========================

    @Test(groups = {"regression"}, priority = 7,
            description = "Verify cancel from checkout step one returns to cart")
    public void testCancelCheckoutStepOne() {
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();

        Assert.assertTrue(stepOne.isOnCheckoutStepOne(),
                "Should be on checkout step one");

        CartPage returnedCart = stepOne.cancel();
        Assert.assertTrue(returnedCart.isOnCartPage(),
                "Should return to cart page after cancelling");
    }

    @Test(groups = {"regression"}, priority = 8,
            description = "Verify cancel from checkout step two returns to products")
    public void testCancelCheckoutStepTwo() {
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();
        CheckoutStepTwoPage stepTwo = stepOne.fillInfoAndContinue("John", "Doe", "12345");

        Assert.assertTrue(stepTwo.isOnCheckoutStepTwo(),
                "Should be on checkout step two");

        ProductsPage returnedProducts = stepTwo.cancel();
        Assert.assertTrue(returnedProducts.isOnProductsPage(),
                "Should return to products page after cancelling from step two");
    }

    @Test(groups = {"regression"}, priority = 9,
            description = "Verify data-driven checkout validation",
            dataProvider = "checkoutData")
    public void testDataDrivenCheckout(Map<String, String> data) {
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();

        String firstName = data.get("firstName");
        String lastName = data.get("lastName");
        String zipCode = data.get("zipCode");
        String expectedResult = data.get("expectedResult");

        if ("success".equals(expectedResult)) {
            CheckoutStepTwoPage stepTwo = stepOne.fillInfoAndContinue(
                    firstName != null ? firstName : "",
                    lastName != null ? lastName : "",
                    zipCode != null ? zipCode : ""
            );
            Assert.assertTrue(stepTwo.isOnCheckoutStepTwo(),
                    "Should proceed to step two for valid scenario: " + data.get("scenario"));
        } else {
            if (firstName != null && !firstName.isEmpty()) stepOne.enterFirstName(firstName);
            if (lastName != null && !lastName.isEmpty()) stepOne.enterLastName(lastName);
            if (zipCode != null && !zipCode.isEmpty()) stepOne.enterZipCode(zipCode);
            stepOne.clickContinueExpectingError();
            Assert.assertTrue(stepOne.isErrorDisplayed(),
                    "Error should appear for scenario: " + data.get("scenario"));
        }
    }
}
