package com.ecommerce.qa.tests;

import com.ecommerce.qa.base.BaseTest;
import com.ecommerce.qa.config.ConfigReader;
import com.ecommerce.qa.pages.saucedemo.LoginPage;
import com.ecommerce.qa.pages.saucedemo.ProductDetailPage;
import com.ecommerce.qa.pages.saucedemo.ProductsPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Collections;
import java.util.List;

/**
 * Test class for Product listing, sorting, and navigation on SauceDemo.
 */
public class ProductTests extends BaseTest {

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

    @Test(groups = {"smoke", "sanity"}, priority = 1,
            description = "Verify products page loads with products listed")
    public void testProductsPageLoads() {
        Assert.assertTrue(productsPage.isOnProductsPage(),
                "Products page should be loaded");
        Assert.assertTrue(productsPage.getProductCount() > 0,
                "At least one product should be displayed");
    }

    @Test(groups = {"smoke"}, priority = 2,
            description = "Verify product detail page navigation")
    public void testProductDetailNavigation() {
        List<String> productNames = productsPage.getProductNames();
        Assert.assertFalse(productNames.isEmpty(), "Product list should not be empty");

        String firstProduct = productNames.get(0);
        ProductDetailPage detailPage = productsPage.clickProduct(firstProduct);

        String detailName = detailPage.getProductName();
        Assert.assertFalse(detailName.isEmpty(), "Product name on detail page should not be empty");
        Assert.assertTrue(detailPage.isProductImageDisplayed(),
                "Product image should be displayed");
    }

    // ======================== Regression Tests ========================

    @Test(groups = {"regression"}, priority = 3,
            description = "Verify sorting products by Name A to Z")
    public void testSortByNameAZ() {
        productsPage.sortByNameAZ();

        List<String> names = productsPage.getProductNames();
        List<String> sorted = new java.util.ArrayList<>(names);
        Collections.sort(sorted, String.CASE_INSENSITIVE_ORDER);

        Assert.assertEquals(names, sorted,
                "Products should be sorted alphabetically A-Z");
    }

    @Test(groups = {"regression"}, priority = 4,
            description = "Verify sorting products by Name Z to A")
    public void testSortByNameZA() {
        productsPage.sortByNameZA();

        List<String> names = productsPage.getProductNames();
        List<String> sorted = new java.util.ArrayList<>(names);
        sorted.sort(Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));

        Assert.assertEquals(names, sorted,
                "Products should be sorted alphabetically Z-A");
    }

    @Test(groups = {"regression"}, priority = 5,
            description = "Verify sorting products by Price Low to High")
    public void testSortByPriceLowHigh() {
        productsPage.sortByPriceLowHigh();

        List<Double> prices = productsPage.getProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) <= prices.get(i + 1),
                    "Price " + prices.get(i) + " should be <= " + prices.get(i + 1));
        }
    }

    @Test(groups = {"regression"}, priority = 6,
            description = "Verify sorting products by Price High to Low")
    public void testSortByPriceHighLow() {
        productsPage.sortByPriceHighLow();

        List<Double> prices = productsPage.getProductPrices();
        for (int i = 0; i < prices.size() - 1; i++) {
            Assert.assertTrue(prices.get(i) >= prices.get(i + 1),
                    "Price " + prices.get(i) + " should be >= " + prices.get(i + 1));
        }
    }

    @Test(groups = {"regression"}, priority = 7,
            description = "Verify product detail page back button returns to products")
    public void testProductDetailBackButton() {
        List<String> productNames = productsPage.getProductNames();
        ProductDetailPage detailPage = productsPage.clickProduct(productNames.get(0));

        ProductsPage returnedPage = detailPage.goBackToProducts();
        Assert.assertTrue(returnedPage.isOnProductsPage(),
                "Should return to products page after clicking back");
    }

    @Test(groups = {"regression"}, priority = 8,
            description = "Verify all products have prices displayed")
    public void testAllProductsHavePrices() {
        List<Double> prices = productsPage.getProductPrices();
        int productCount = productsPage.getProductCount();

        Assert.assertEquals(prices.size(), productCount,
                "Each product should have a price");
        for (Double price : prices) {
            Assert.assertTrue(price > 0, "Product price should be positive: " + price);
        }
    }

    @Test(groups = {"regression"}, priority = 9,
            description = "Verify product count matches expected SauceDemo inventory")
    public void testProductCount() {
        int count = productsPage.getProductCount();
        Assert.assertEquals(count, 6,
                "SauceDemo should display 6 products");
    }
}
