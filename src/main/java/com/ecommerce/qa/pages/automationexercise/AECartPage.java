package com.ecommerce.qa.pages.automationexercise;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for AutomationExercise Cart page.
 * URL: https://www.automationexercise.com/view_cart
 */
public class AECartPage extends BasePage {

    // Locators
    private final By cartInfoTable = By.id("cart_info_table");
    private final By cartRows = By.cssSelector("#cart_info_table tbody tr");
    private final By productNames = By.cssSelector(".cart_description h4 a");
    private final By productPrices = By.cssSelector(".cart_price p");
    private final By productQuantities = By.cssSelector(".cart_quantity button");
    private final By deleteButtons = By.cssSelector(".cart_quantity_delete a");
    private final By emptyCartMessage = By.xpath("//b[contains(text(),'Cart is empty!')]");
    private final By proceedToCheckoutButton = By.cssSelector(".btn.check_out");
    private final By registerLoginLink = By.cssSelector("#checkoutModal a[href='/login']");

    public AECartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isCartPageVisible() {
        return isDisplayed(cartInfoTable);
    }

    public int getCartItemCount() {
        return findElements(cartRows).size();
    }

    public List<String> getCartProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement el : findElements(productNames)) {
            names.add(el.getText());
        }
        return names;
    }

    public List<String> getCartProductPrices() {
        List<String> prices = new ArrayList<>();
        for (WebElement el : findElements(productPrices)) {
            prices.add(el.getText());
        }
        return prices;
    }

    public List<String> getCartProductQuantities() {
        List<String> quantities = new ArrayList<>();
        for (WebElement el : findElements(productQuantities)) {
            quantities.add(el.getText());
        }
        return quantities;
    }

    public void removeFirstItem() {
        List<WebElement> buttons = findElements(deleteButtons);
        if (!buttons.isEmpty()) {
            logger.info("Removing first item from cart");
            buttons.get(0).click();
        }
    }

    public boolean isCartEmpty() {
        return isDisplayed(emptyCartMessage) || findElements(cartRows).isEmpty();
    }

    public void proceedToCheckout() {
        logger.info("Proceeding to checkout");
        click(proceedToCheckoutButton);
    }

    public void clickRegisterLogin() {
        click(registerLoginLink);
    }
}
