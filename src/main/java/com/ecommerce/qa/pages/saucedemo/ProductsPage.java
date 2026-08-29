package com.ecommerce.qa.pages.saucedemo;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for the SauceDemo Products/Inventory page.
 * URL: https://www.saucedemo.com/inventory.html
 */
public class ProductsPage extends BasePage {

    // Locators
    private final By pageTitle = By.className("title");
    private final By sortDropdown = By.className("product_sort_container");
    private final By inventoryItems = By.className("inventory_item");
    private final By inventoryItemNames = By.className("inventory_item_name");
    private final By inventoryItemPrices = By.className("inventory_item_price");
    private final By addToCartButtons = By.cssSelector("button[id^='add-to-cart'], [data-test^='add-to-cart']");
    private final By removeButtons = By.cssSelector("button[id^='remove'], [data-test^='remove']");
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOnProductsPage() {
        try {
            return waitUtil.waitForUrlContains("inventory");
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitleText() {
        return getText(pageTitle);
    }

    // ======================== Sorting ========================

    public void sortBy(String visibleText) {
        logger.info("Sorting products by: {}", visibleText);
        selectByVisibleText(sortDropdown, visibleText);
    }

    public void sortByNameAZ() {
        sortBy("Name (A to Z)");
    }

    public void sortByNameZA() {
        sortBy("Name (Z to A)");
    }

    public void sortByPriceLowHigh() {
        sortBy("Price (low to high)");
    }

    public void sortByPriceHighLow() {
        sortBy("Price (high to low)");
    }

    public String getSelectedSortOption() {
        return getSelectedText(sortDropdown);
    }

    // ======================== Products ========================

    public int getProductCount() {
        return findElements(inventoryItems).size();
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement el : findElements(inventoryItemNames)) {
            names.add(el.getText());
        }
        return names;
    }

    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();
        for (WebElement el : findElements(inventoryItemPrices)) {
            String priceText = el.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }

    /**
     * Clicks on a product name to navigate to its detail page.
     */
    public ProductDetailPage clickProduct(String productName) {
        logger.info("Clicking on product: {}", productName);
        By productLink = By.xpath("//div[contains(@class,'inventory_item_name') and text()='" + productName + "']");
        try {
            clickJS(productLink);
        } catch (Exception e) {
            By productLinkAlt = By.linkText(productName);
            clickJS(productLinkAlt);
        }
        waitUtil.waitForUrlContains("inventory-item");
        return new ProductDetailPage(driver);
    }

    // ======================== Add to Cart ========================

    public void addFirstProductToCart() {
        List<WebElement> buttons = findElements(addToCartButtons);
        if (!buttons.isEmpty()) {
            String productName = findElements(inventoryItemNames).get(0).getText();
            logger.info("Adding first product to cart: {}", productName);
            buttons.get(0).click();
        }
    }

    public void addProductToCart(String productName) {
        logger.info("Adding product to cart: {}", productName);
        String buttonId = "add-to-cart-" + productName.toLowerCase().replace(" ", "-");
        By locator = By.cssSelector("#" + buttonId + ", [data-test='" + buttonId + "']");
        clickJS(locator);
    }

    public void removeProduct(String productName) {
        logger.info("Removing product: {}", productName);
        String buttonId = "remove-" + productName.toLowerCase().replace(" ", "-");
        By locator = By.cssSelector("#" + buttonId + ", [data-test='" + buttonId + "']");
        clickJS(locator);
    }

    public int getAddToCartButtonCount() {
        return findElements(addToCartButtons).size();
    }

    public int getRemoveButtonCount() {
        return findElements(removeButtons).size();
    }

    // ======================== Cart ========================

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

    public CartPage goToCart() {
        logger.info("Navigating to cart");
        clickJS(cartLink);
        waitUtil.waitForUrlContains("cart");
        return new CartPage(driver);
    }
}
