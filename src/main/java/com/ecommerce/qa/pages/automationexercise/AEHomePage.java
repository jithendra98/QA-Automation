package com.ecommerce.qa.pages.automationexercise;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for AutomationExercise Home page.
 * URL: https://www.automationexercise.com/
 */
public class AEHomePage extends BasePage {

    // Navigation
    private final By homeLink = By.cssSelector("a[href='/']");
    private final By productsLink = By.cssSelector("a[href='/products']");
    private final By cartLink = By.cssSelector("a[href='/view_cart']");
    private final By loginLink = By.cssSelector("a[href='/login']");
    private final By logoutLink = By.cssSelector("a[href='/logout']");
    private final By deleteAccountLink = By.cssSelector("a[href='/delete_account']");
    private final By contactUsLink = By.cssSelector("a[href='/contact_us']");

    // Page elements
    private final By loggedInAs = By.cssSelector("a:has(i.fa-user)");
    private final By slider = By.id("slider");
    private final By featuredItems = By.className("features_items");
    private final By categorySection = By.className("left-sidebar");

    // Consent/cookie popup (if present)
    private final By consentButton = By.cssSelector("button.fc-cta-consent, .fc-button.fc-cta-consent");

    public AEHomePage(WebDriver driver) {
        super(driver);
    }

    public boolean isHomePageVisible() {
        return isDisplayed(slider) || isDisplayed(featuredItems);
    }

    /**
     * Dismiss cookie consent popup if present.
     */
    public void dismissConsentPopup() {
        try {
            if (isDisplayed(consentButton)) {
                click(consentButton);
                logger.info("Dismissed consent popup");
            }
        } catch (Exception e) {
            // No popup to dismiss
        }
    }

    public AELoginPage goToLoginPage() {
        logger.info("Navigating to Login/Signup page");
        click(loginLink);
        return new AELoginPage(driver);
    }

    public AEProductsPage goToProductsPage() {
        logger.info("Navigating to Products page");
        click(productsLink);
        return new AEProductsPage(driver);
    }

    public AECartPage goToCartPage() {
        logger.info("Navigating to Cart page");
        click(cartLink);
        return new AECartPage(driver);
    }

    public boolean isLoggedIn() {
        return isDisplayed(loggedInAs);
    }

    public String getLoggedInUsername() {
        if (isLoggedIn()) {
            String text = getText(loggedInAs);
            return text.replace("Logged in as ", "").trim();
        }
        return null;
    }

    public void logout() {
        logger.info("Logging out from AutomationExercise");
        click(logoutLink);
    }

    public void deleteAccount() {
        logger.info("Deleting account");
        click(deleteAccountLink);
    }
}
