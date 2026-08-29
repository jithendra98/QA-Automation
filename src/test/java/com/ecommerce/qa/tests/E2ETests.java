package com.ecommerce.qa.tests;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.config.ConfigReader;
import com.ecommerce.qa.pages.saucedemo.*;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * End-to-End test class that validates complete user journeys on SauceDemo.
 * These tests simulate realistic user flows from login to order completion.
 */
public class E2ETests extends BaseTest {

    @Test(groups = {"smoke", "regression"}, priority = 1,
            description = "E2E: Login → Add Product → Checkout → Order Complete")
    public void testFullPurchaseFlow() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        // Step 1: Login
        ProductsPage productsPage = loginPage.login(
                ConfigReader.getSauceDemoUsername(),
                ConfigReader.getSauceDemoPassword()
        );
        Assert.assertTrue(productsPage.isOnProductsPage(), "Login should succeed");

        // Step 2: Add product to cart
        productsPage.addProductToCart("sauce-labs-backpack");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 1, "Cart should have 1 item");

        // Step 3: Go to cart
        CartPage cartPage = productsPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart page should show 1 item");

        // Step 4: Checkout
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();
        CheckoutStepTwoPage stepTwo = stepOne.fillInfoAndContinue("John", "Doe", "12345");
        Assert.assertTrue(stepTwo.isOnCheckoutStepTwo(), "Should reach checkout overview");

        // Step 5: Complete order
        CheckoutCompletePage completePage = stepTwo.finish();
        Assert.assertTrue(completePage.isOnCheckoutCompletePage(),
                "Order should be completed");
        Assert.assertEquals(completePage.getConfirmationHeader(),
                "Thank you for your order!",
                "Confirmation message should be displayed");
    }

    @Test(groups = {"regression"}, priority = 2,
            description = "E2E: Multi-product purchase with cart management")
    public void testMultiProductPurchase() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        ProductsPage productsPage = loginPage.login(
                ConfigReader.getSauceDemoUsername(),
                ConfigReader.getSauceDemoPassword()
        );

        // Add multiple products
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.addProductToCart("sauce-labs-bike-light");
        productsPage.addProductToCart("sauce-labs-bolt-t-shirt");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 3, "Cart should have 3 items");

        // Remove one product
        productsPage.removeProduct("sauce-labs-bike-light");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 2, "Cart should have 2 items after removal");

        // Proceed to checkout
        CartPage cartPage = productsPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 2, "Cart should show 2 items");

        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();
        CheckoutStepTwoPage stepTwo = stepOne.fillInfoAndContinue("Jane", "Smith", "90210");
        Assert.assertEquals(stepTwo.getItemCount(), 2, "Order summary should show 2 items");

        CheckoutCompletePage completePage = stepTwo.finish();
        Assert.assertTrue(completePage.isOnCheckoutCompletePage());
    }

    @Test(groups = {"regression"}, priority = 3,
            description = "E2E: Login → Browse → Add → Checkout → Logout")
    public void testFullUserSession() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);

        // Login
        ProductsPage productsPage = loginPage.login(
                ConfigReader.getSauceDemoUsername(),
                ConfigReader.getSauceDemoPassword()
        );

        // Browse products
        productsPage.sortByPriceLowHigh();
        String cheapestProduct = productsPage.getProductNames().get(0);

        // View product details
        ProductDetailPage detailPage = productsPage.clickProduct(cheapestProduct);
        Assert.assertFalse(detailPage.getProductName().isEmpty());
        Assert.assertTrue(detailPage.getProductPriceAsDouble() > 0);

        // Add to cart from detail page
        detailPage.addToCart();
        Assert.assertTrue(detailPage.isRemoveDisplayed(),
                "After adding, Remove button should appear");

        // Navigate back and checkout
        productsPage = detailPage.goBackToProducts();
        CartPage cartPage = productsPage.goToCart();
        CheckoutStepOnePage stepOne = cartPage.proceedToCheckout();
        CheckoutStepTwoPage stepTwo = stepOne.fillInfoAndContinue("Test", "User", "11111");
        CheckoutCompletePage completePage = stepTwo.finish();
        Assert.assertTrue(completePage.isOnCheckoutCompletePage());

        // Go back and logout
        productsPage = completePage.goBackHome();
        HeaderComponent header = new HeaderComponent(driver);
        LoginPage returnedLogin = header.logout();
        Assert.assertTrue(returnedLogin.isLoginButtonDisplayed(),
                "Should be back on login page after logout");
    }
}
