package com.ecommerce.qa.pages.saucedemo;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for SauceDemo Checkout Step One (Your Information).
 * URL: https://www.saucedemo.com/checkout-step-one.html
 */
public class CheckoutStepOnePage extends BasePage {

    // Locators
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By zipCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnCheckoutStepOne() {
        try {
            return waitUtil.waitForUrlContains("checkout-step-one");
        } catch (Exception e) {
            return false;
        }
    }

    public void enterFirstName(String firstName) {
        type(firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        type(lastNameField, lastName);
    }

    public void enterZipCode(String zipCode) {
        type(zipCodeField, zipCode);
    }

    /**
     * Fills in all checkout info and continues to step two.
     */
    public CheckoutStepTwoPage fillInfoAndContinue(String firstName, String lastName, String zipCode) {
        logger.info("Filling checkout info: {} {} {}", firstName, lastName, zipCode);
        enterFirstName(firstName);
        enterLastName(lastName);
        enterZipCode(zipCode);
        
        clickJS(continueButton);
        waitUtil.waitForUrlContains("checkout-step-two");
        return new CheckoutStepTwoPage(driver);
    }

    /**
     * Attempts to continue without filling required fields (for negative tests).
     */
    public CheckoutStepOnePage clickContinueExpectingError() {
        clickJS(continueButton);
        return this;
    }

    public String getErrorMessage() {
        try {
            return waitUtil.waitForVisibility(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    public CartPage cancel() {
        logger.info("Cancelling checkout");
        clickJS(cancelButton);
        waitUtil.waitForUrlContains("cart");
        return new CartPage(driver);
    }
}
