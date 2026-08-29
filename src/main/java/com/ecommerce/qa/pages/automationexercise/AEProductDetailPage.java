package com.ecommerce.qa.pages.automationexercise;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for AutomationExercise Product Detail page.
 * URL: https://www.automationexercise.com/product_details/N
 */
public class AEProductDetailPage extends BasePage {

    // Locators
    private final By productName = By.cssSelector(".product-information h2");
    private final By productCategory = By.cssSelector(".product-information p:first-of-type");
    private final By productPrice = By.cssSelector(".product-information span span");
    private final By productAvailability = By.xpath("//b[contains(text(),'Availability')]/parent::p");
    private final By productCondition = By.xpath("//b[contains(text(),'Condition')]/parent::p");
    private final By productBrand = By.xpath("//b[contains(text(),'Brand')]/parent::p");
    private final By quantityInput = By.id("quantity");
    private final By addToCartButton = By.cssSelector("button.cart");

    // Modal after add to cart
    private final By modalContinueBtn = By.cssSelector("#cartModal .btn-success");
    private final By modalViewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");

    public AEProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public String getProductCategory() {
        return getText(productCategory);
    }

    public String getProductAvailability() {
        return getText(productAvailability);
    }

    public String getProductCondition() {
        return getText(productCondition);
    }

    public String getProductBrand() {
        return getText(productBrand);
    }

    public void setQuantity(int quantity) {
        logger.info("Setting product quantity to: {}", quantity);
        WebDriver d = driver; // For clearing
        driver.findElement(quantityInput).clear();
        type(quantityInput, String.valueOf(quantity));
    }

    public void addToCart() {
        logger.info("Adding product to cart from detail page");
        click(addToCartButton);
    }

    public void clickContinueShopping() {
        try {
            waitUtil.waitForVisibility(modalContinueBtn);
            click(modalContinueBtn);
        } catch (Exception e) {
            logger.debug("Continue shopping modal not visible");
        }
    }

    public AECartPage clickViewCart() {
        waitUtil.waitForVisibility(modalViewCartLink);
        click(modalViewCartLink);
        return new AECartPage(driver);
    }
}
