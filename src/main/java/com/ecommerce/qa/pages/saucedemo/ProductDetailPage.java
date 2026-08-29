package com.ecommerce.qa.pages.saucedemo;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the SauceDemo Product Detail page.
 * URL: https://www.saucedemo.com/inventory-item.html?id=X
 */
public class ProductDetailPage extends BasePage {

    // Locators
    private final By productName = By.className("inventory_details_name");
    private final By productDescription = By.className("inventory_details_desc");
    private final By productPrice = By.className("inventory_details_price");
    private final By addToCartButton = By.cssSelector("button[id^='add-to-cart'], [data-test^='add-to-cart']");
    private final By removeButton = By.cssSelector("button[id^='remove'], [data-test^='remove']");
    private final By backButton = By.cssSelector("#back-to-products, [data-test='back-to-products']");
    private final By productImage = By.className("inventory_details_img");

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductDescription() {
        return getText(productDescription);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public double getProductPriceAsDouble() {
        String price = getProductPrice().replace("$", "");
        return Double.parseDouble(price);
    }

    public boolean isProductImageDisplayed() {
        return isDisplayed(productImage);
    }

    public void addToCart() {
        logger.info("Adding product to cart from detail page");
        click(addToCartButton);
    }

    public void removeFromCart() {
        logger.info("Removing product from cart on detail page");
        click(removeButton);
    }

    public boolean isAddToCartDisplayed() {
        return isDisplayed(addToCartButton);
    }

    public boolean isRemoveDisplayed() {
        return isDisplayed(removeButton);
    }

    public ProductsPage goBackToProducts() {
        logger.info("Going back to products page");
        click(backButton);
        waitUtil.waitForUrlContains("inventory");
        return new ProductsPage(driver);
    }
}
