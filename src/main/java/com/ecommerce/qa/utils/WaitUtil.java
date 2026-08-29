package com.ecommerce.qa.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.Duration;

/**
 * Utility class for explicit waits.
 * Replaces Thread.sleep() with proper Selenium wait strategies.
 */
public class WaitUtil {

    private static final Logger logger = LoggerFactory.getLogger(WaitUtil.class);

    private final WebDriver driver;
    private final WebDriverWait wait;

    public WaitUtil(WebDriver driver, int timeoutSeconds) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    }

    /**
     * Waits until the element is visible on the page.
     */
    public WebElement waitForVisibility(By locator) {
        logger.debug("Waiting for visibility of element: {}", locator);
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Waits until the element is clickable.
     */
    public WebElement waitForClickable(By locator) {
        logger.debug("Waiting for element to be clickable: {}", locator);
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Waits until the element is present in the DOM (not necessarily visible).
     */
    public WebElement waitForPresence(By locator) {
        logger.debug("Waiting for presence of element: {}", locator);
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Waits until the element becomes invisible or is removed from the DOM.
     */
    public boolean waitForInvisibility(By locator) {
        logger.debug("Waiting for element to become invisible: {}", locator);
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Waits until the element contains the expected text.
     */
    public boolean waitForTextPresent(By locator, String text) {
        logger.debug("Waiting for text '{}' in element: {}", text, locator);
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    /**
     * Waits until the page title contains the given text.
     */
    public boolean waitForTitleContains(String titlePart) {
        logger.debug("Waiting for title to contain: {}", titlePart);
        return wait.until(ExpectedConditions.titleContains(titlePart));
    }

    /**
     * Waits until a URL contains the given text.
     */
    public boolean waitForUrlContains(String urlPart) {
        logger.debug("Waiting for URL to contain: {}", urlPart);
        return wait.until(ExpectedConditions.urlContains(urlPart));
    }

    /**
     * Waits for an alert to be present and returns it.
     */
    public Alert waitForAlert() {
        logger.debug("Waiting for alert to be present");
        return wait.until(ExpectedConditions.alertIsPresent());
    }
}
