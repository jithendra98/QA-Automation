package com.ecommerce.qa.pages.automationexercise;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for AutomationExercise Products page.
 * URL: https://www.automationexercise.com/products
 */
public class AEProductsPage extends BasePage {

    // Locators
    private final By pageTitle = By.xpath("//h2[contains(text(),'All Products')]");
    private final By productCards = By.className("productinfo");
    private final By searchInput = By.id("search_product");
    private final By searchButton = By.id("submit_search");
    private final By searchedProductsTitle = By.xpath("//h2[contains(text(),'Searched Products')]");
    private final By viewProductLinks = By.cssSelector("a[href*='/product_details/']");
    private final By addToCartButtons = By.cssSelector(".productinfo .add-to-cart");
    private final By continueShoppingButton = By.xpath("//button[contains(text(),'Continue Shopping')]");
    private final By viewCartLink = By.xpath("//a[contains(@href,'/view_cart')]");

    // Overlay (appears after adding to cart)
    private final By addedModal = By.id("cartModal");
    private final By modalContinueBtn = By.cssSelector("#cartModal .btn-success");
    private final By modalViewCartLink = By.cssSelector("#cartModal a[href='/view_cart']");

    public AEProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductsPageVisible() {
        return isDisplayed(pageTitle);
    }

    public int getProductCount() {
        return findElements(productCards).size();
    }

    // ======================== Search ========================

    public void searchProduct(String searchTerm) {
        logger.info("Searching for product: {}", searchTerm);
        type(searchInput, searchTerm);
        click(searchButton);
    }

    public boolean isSearchResultsDisplayed() {
        return isDisplayed(searchedProductsTitle);
    }

    public int getSearchResultCount() {
        return findElements(productCards).size();
    }

    // ======================== Product Navigation ========================

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        List<WebElement> products = findElements(By.cssSelector(".productinfo p"));
        for (WebElement p : products) {
            names.add(p.getText());
        }
        return names;
    }

    /**
     * Clicks "View Product" for the first product in the list.
     */
    public AEProductDetailPage viewFirstProduct() {
        logger.info("Viewing first product details");
        List<WebElement> links = findElements(viewProductLinks);
        if (!links.isEmpty()) {
            scrollToElement(viewProductLinks);
            links.get(0).click();
        }
        return new AEProductDetailPage(driver);
    }

    // ======================== Add to Cart ========================

    /**
     * Hovers over first product and clicks Add to Cart.
     */
    public void addFirstProductToCart() {
        logger.info("Adding first product to cart");
        List<WebElement> products = findElements(By.className("product-image-wrapper"));
        if (!products.isEmpty()) {
            hoverOver(By.cssSelector(".product-image-wrapper:first-child .productinfo"));
            List<WebElement> overlayBtns = findElements(
                    By.cssSelector(".product-image-wrapper:first-child .product-overlay .add-to-cart"));
            if (!overlayBtns.isEmpty()) {
                overlayBtns.get(0).click();
            } else {
                // Fallback: click directly
                findElements(addToCartButtons).get(0).click();
            }
        }
    }

    public void clickContinueShopping() {
        try {
            if (isDisplayed(modalContinueBtn)) {
                click(modalContinueBtn);
            }
        } catch (Exception e) {
            logger.debug("Continue shopping modal not found");
        }
    }

    public AECartPage clickViewCart() {
        click(modalViewCartLink);
        return new AECartPage(driver);
    }
}
