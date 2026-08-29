package com.ecommerce.qa.pages.saucedemo;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the SauceDemo Header component.
 * The header is present on all authenticated pages and provides
 * access to the shopping cart and hamburger menu (for logout).
 */
public class HeaderComponent extends BasePage {

    // Locators
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By closeMenuButton = By.id("react-burger-cross-btn");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By allItemsLink = By.id("inventory_sidebar_link");
    private final By aboutLink = By.id("about_sidebar_link");
    private final By resetLink = By.id("reset_sidebar_link");
    private final By cartLink = By.className("shopping_cart_link");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By loginButton = By.id("login-button");

    public HeaderComponent(WebDriver driver) {
        super(driver);
    }

    public void openMenu() {
        logger.info("Opening sidebar menu");
        clickJS(menuButton);
        waitUtil.waitForPresence(logoutLink);
    }

    public void closeMenu() {
        clickJS(closeMenuButton);
    }

    public LoginPage logout() {
        logger.info("Logging out");
        clickJS(menuButton);
        waitUtil.waitForPresence(logoutLink);
        clickJS(logoutLink);
        waitUtil.waitForVisibility(loginButton);
        return new LoginPage(driver);
    }

    public void clickAllItems() {
        openMenu();
        clickJS(allItemsLink);
    }

    public void resetAppState() {
        logger.info("Resetting app state");
        openMenu();
        clickJS(resetLink);
        closeMenu();
    }

    public CartPage goToCart() {
        clickJS(cartLink);
        waitUtil.waitForUrlContains("cart");
        return new CartPage(driver);
    }

    public int getCartBadgeCount() {
        try {
            String badgeText = getText(cartBadge);
            return Integer.parseInt(badgeText);
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean isCartBadgeDisplayed() {
        return isDisplayed(cartBadge);
    }
}
