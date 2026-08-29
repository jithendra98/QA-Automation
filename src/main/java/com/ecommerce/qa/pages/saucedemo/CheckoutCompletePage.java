package com.ecommerce.qa.pages.saucedemo;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for SauceDemo Checkout Complete page.
 * URL: https://www.saucedemo.com/checkout-complete.html
 */
public class CheckoutCompletePage extends BasePage {

    // Locators
    private final By pageTitle = By.className("title");
    private final By completeHeader = By.cssSelector(".complete-header, [data-test='complete-header']");
    private final By completeText = By.cssSelector(".complete-text, [data-test='complete-text']");
    private final By backHomeButton = By.cssSelector("#back-to-products, [data-test='back-to-products']");
    private final By ponyExpressImage = By.cssSelector(".pony_express, img[alt='Pony Express'], [data-test='pony-express']");

    public CheckoutCompletePage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnCheckoutCompletePage() {
        try {
            return waitUtil.waitForUrlContains("checkout-complete");
        } catch (Exception e) {
            return false;
        }
    }

    public String getConfirmationHeader() {
        return getText(completeHeader);
    }

    public String getConfirmationText() {
        return getText(completeText);
    }

    public boolean isConfirmationImageDisplayed() {
        return isDisplayed(ponyExpressImage) || getElementCount(By.cssSelector("img.pony_express, [data-test='pony-express'], img[alt='Pony Express']")) > 0;
    }

    public ProductsPage goBackHome() {
        logger.info("Going back to home/products page");
        clickJS(backHomeButton);
        waitUtil.waitForUrlContains("inventory");
        return new ProductsPage(driver);
    }
}
