package com.ecommerce.qa.pages.saucedemo;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for SauceDemo Checkout Step Two (Overview).
 * URL: https://www.saucedemo.com/checkout-step-two.html
 */
public class CheckoutStepTwoPage extends BasePage {

    // Locators
    private final By pageTitle = By.className("title");
    private final By cartItems = By.className("cart_item");
    private final By itemTotal = By.className("summary_subtotal_label");
    private final By taxLabel = By.className("summary_tax_label");
    private final By totalLabel = By.className("summary_total_label");
    private final By finishButton = By.id("finish");
    private final By cancelButton = By.id("cancel");
    private final By paymentInfo = By.cssSelector("[data-test='payment-info-value']");
    private final By shippingInfo = By.cssSelector("[data-test='shipping-info-value']");

    public CheckoutStepTwoPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnCheckoutStepTwo() {
        try {
            return waitUtil.waitForUrlContains("checkout-step-two");
        } catch (Exception e) {
            return false;
        }
    }

    public int getItemCount() {
        return findElements(cartItems).size();
    }

    public String getItemTotal() {
        return getText(itemTotal);
    }

    public String getTax() {
        return getText(taxLabel);
    }

    public String getTotal() {
        return getText(totalLabel);
    }

    public String getPaymentInfo() {
        return getText(paymentInfo);
    }

    public String getShippingInfo() {
        return getText(shippingInfo);
    }

    public CheckoutCompletePage finish() {
        logger.info("Finishing order");
        clickJS(finishButton);
        waitUtil.waitForUrlContains("checkout-complete");
        return new CheckoutCompletePage(driver);
    }

    public ProductsPage cancel() {
        logger.info("Cancelling from checkout overview");
        clickJS(cancelButton);
        waitUtil.waitForUrlContains("inventory");
        return new ProductsPage(driver);
    }
}
