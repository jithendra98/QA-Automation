package com.ecommerce.qa.pages.saucedemo;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for the SauceDemo Cart page.
 * URL: https://www.saucedemo.com/cart.html
 */
public class CartPage extends BasePage {

    // Locators
    private final By pageTitle = By.className("title");
    private final By cartItems = By.className("cart_item");
    private final By cartItemNames = By.className("inventory_item_name");
    private final By cartItemPrices = By.className("inventory_item_price");
    private final By cartItemQuantities = By.className("cart_quantity");
    private final By removeButtons = By.cssSelector("button[id^='remove'], [data-test^='remove']");
    private final By continueShoppingButton = By.cssSelector("#continue-shopping, [data-test='continue-shopping']");
    private final By checkoutButton = By.cssSelector("#checkout, [data-test='checkout']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnCartPage() {
        try {
            return waitUtil.waitForUrlContains("cart");
        } catch (Exception e) {
            return false;
        }
    }

    public int getCartItemCount() {
        return findElements(cartItems).size();
    }

    public List<String> getCartItemNames() {
        List<String> names = new ArrayList<>();
        for (WebElement el : findElements(cartItemNames)) {
            names.add(el.getText());
        }
        return names;
    }

    public List<String> getCartItemPrices() {
        List<String> prices = new ArrayList<>();
        for (WebElement el : findElements(cartItemPrices)) {
            prices.add(el.getText());
        }
        return prices;
    }

    public List<String> getCartItemQuantities() {
        List<String> quantities = new ArrayList<>();
        for (WebElement el : findElements(cartItemQuantities)) {
            quantities.add(el.getText());
        }
        return quantities;
    }

    public void removeFirstItem() {
        List<WebElement> buttons = findElements(removeButtons);
        if (!buttons.isEmpty()) {
            logger.info("Removing first item from cart");
            buttons.get(0).click();
        }
    }

    public void removeItem(String productName) {
        logger.info("Removing item from cart: {}", productName);
        String buttonId = "remove-" + productName.toLowerCase().replace(" ", "-");
        By locator = By.cssSelector("#" + buttonId + ", [data-test='" + buttonId + "']");
        clickJS(locator);
    }

    public boolean isCartEmpty() {
        return findElements(cartItems).isEmpty();
    }

    public ProductsPage continueShopping() {
        logger.info("Continuing shopping");
        clickJS(continueShoppingButton);
        waitUtil.waitForUrlContains("inventory");
        return new ProductsPage(driver);
    }

    public CheckoutStepOnePage proceedToCheckout() {
        logger.info("Proceeding to checkout");
        clickJS(checkoutButton);
        waitUtil.waitForUrlContains("checkout-step-one");
        return new CheckoutStepOnePage(driver);
    }
}
