package com.ecommerce.qa.tests;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.config.ConfigReader;
import com.ecommerce.qa.pages.saucedemo.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

/**
 * Test class for Shopping Cart functionality on SauceDemo.
 */
public class CartTests extends BaseTest {

    private ProductsPage productsPage;

    @BeforeMethod(alwaysRun = true, dependsOnMethods = "setUp")
    public void loginAndNavigate() {
        navigateToSauceDemo();
        LoginPage loginPage = new LoginPage(driver);
        productsPage = loginPage.login(
                ConfigReader.getSauceDemoUsername(),
                ConfigReader.getSauceDemoPassword()
        );
    }

    // ======================== Smoke Tests ========================

    @Test(groups = {"smoke"}, priority = 1,
            description = "Verify adding a single product to cart")
    public void testAddSingleProductToCart() {
        productsPage.addFirstProductToCart();

        Assert.assertEquals(productsPage.getCartBadgeCount(), 1,
                "Cart badge should show 1 after adding one product");
    }

    // ======================== Regression Tests ========================

    @Test(groups = {"regression"}, priority = 2,
            description = "Verify adding multiple products to cart")
    public void testAddMultipleProductsToCart() {
        productsPage.addProductToCart("sauce-labs-backpack");
        productsPage.addProductToCart("sauce-labs-bike-light");

        Assert.assertEquals(productsPage.getCartBadgeCount(), 2,
                "Cart badge should show 2 after adding two products");

        CartPage cartPage = productsPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemCount(), 2,
                "Cart should contain 2 items");
    }

    @Test(groups = {"regression"}, priority = 3,
            description = "Verify removing a product from cart page")
    public void testRemoveProductFromCart() {
        productsPage.addProductToCart("sauce-labs-backpack");
        CartPage cartPage = productsPage.goToCart();

        Assert.assertEquals(cartPage.getCartItemCount(), 1, "Cart should have 1 item");

        cartPage.removeItem("sauce-labs-backpack");

        Assert.assertTrue(cartPage.isCartEmpty(),
                "Cart should be empty after removing the only item");
    }

    @Test(groups = {"regression"}, priority = 4,
            description = "Verify cart badge count updates correctly")
    public void testCartBadgeUpdates() {
        // Add first product
        productsPage.addProductToCart("sauce-labs-backpack");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 1);

        // Add second product
        productsPage.addProductToCart("sauce-labs-bike-light");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 2);

        // Remove from products page
        productsPage.removeProduct("sauce-labs-backpack");
        Assert.assertEquals(productsPage.getCartBadgeCount(), 1);
    }

    @Test(groups = {"regression"}, priority = 5,
            description = "Verify 'Continue Shopping' button returns to products page")
    public void testContinueShoppingFromCart() {
        productsPage.addFirstProductToCart();
        CartPage cartPage = productsPage.goToCart();

        ProductsPage returnedPage = cartPage.continueShopping();
        Assert.assertTrue(returnedPage.isOnProductsPage(),
                "Should return to products page after clicking Continue Shopping");
    }

    @Test(groups = {"regression"}, priority = 6,
            description = "Verify cart persists items after page navigation")
    public void testCartPersistsAfterNavigation() {
        productsPage.addProductToCart("sauce-labs-backpack");

        // Navigate to a product detail and back
        List<String> names = productsPage.getProductNames();
        ProductDetailPage detailPage = productsPage.clickProduct(names.get(0));
        productsPage = detailPage.goBackToProducts();

        // Cart should still have the item
        Assert.assertEquals(productsPage.getCartBadgeCount(), 1,
                "Cart badge should persist after navigation");
    }

    // ======================== Edge Cases ========================

    @Test(groups = {"regression", "negative"}, priority = 7,
            description = "Verify empty cart state")
    public void testEmptyCartState() {
        CartPage cartPage = productsPage.goToCart();

        Assert.assertTrue(cartPage.isCartEmpty(),
                "Cart should be empty when no products are added");
        Assert.assertFalse(productsPage.isCartBadgeDisplayed(),
                "Cart badge should not be displayed when cart is empty");
    }
}
