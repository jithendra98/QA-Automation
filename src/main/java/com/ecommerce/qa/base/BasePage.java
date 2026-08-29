package com.ecommerce.qa.base;

import com.ecommerce.qa.utils.WaitUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

/**
 * Base class for all Page Objects.
 * Provides common web interaction methods with built-in explicit waits.
 * All Page Object classes should extend this class.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WaitUtil waitUtil;
    protected final Logger logger;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtil = new WaitUtil(driver, 15);
        this.logger = LoggerFactory.getLogger(this.getClass());
        PageFactory.initElements(driver, this);
    }

    // ======================== Core Actions ========================

    protected void click(By locator) {
        WebElement element = waitUtil.waitForClickable(locator);
        logger.debug("Clicking element: {}", locator);
        element.click();
    }

    protected void type(By locator, String text) {
        WebElement element = waitUtil.waitForVisibility(locator);
        logger.debug("Typing '{}' into element: {}", text, locator);
        element.clear();
        if (text != null && !text.isEmpty()) {
            element.sendKeys(text);
            // Fallback for React controlled inputs if value wasn't bound
            if (!text.equals(element.getAttribute("value"))) {
                ((JavascriptExecutor) driver).executeScript(
                        "var setter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;" +
                        "setter.call(arguments[0], arguments[1]);" +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                        element, text);
            }
        }
    }

    protected String getText(By locator) {
        WebElement element = waitUtil.waitForVisibility(locator);
        String text = element.getText();
        logger.debug("Got text '{}' from element: {}", text, locator);
        return text;
    }

    protected String getAttribute(By locator, String attribute) {
        WebElement element = waitUtil.waitForPresence(locator);
        return element.getAttribute(attribute);
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }

    protected boolean isEnabled(By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    // ======================== List Actions ========================

    protected List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    protected int getElementCount(By locator) {
        return findElements(locator).size();
    }

    // ======================== Select (Dropdown) ========================

    protected void selectByVisibleText(By locator, String text) {
        WebElement element = waitUtil.waitForVisibility(locator);
        Select select = new Select(element);
        logger.debug("Selecting '{}' from dropdown: {}", text, locator);
        select.selectByVisibleText(text);
    }

    protected void selectByValue(By locator, String value) {
        WebElement element = waitUtil.waitForVisibility(locator);
        Select select = new Select(element);
        select.selectByValue(value);
    }

    protected String getSelectedText(By locator) {
        WebElement element = waitUtil.waitForVisibility(locator);
        Select select = new Select(element);
        return select.getFirstSelectedOption().getText();
    }

    // ======================== JavaScript Utilities ========================

    protected void clickJS(By locator) {
        WebElement element = waitUtil.waitForPresence(locator);
        logger.debug("JS clicking element: {}", locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    protected void scrollToElement(By locator) {
        WebElement element = waitUtil.waitForPresence(locator);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
    }

    protected void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0);");
    }

    protected void scrollToBottom() {
        ((JavascriptExecutor) driver).executeScript(
                "window.scrollTo(0, document.body.scrollHeight);");
    }

    // ======================== Navigation ========================

    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }

    protected void navigateTo(String url) {
        logger.info("Navigating to: {}", url);
        driver.get(url);
    }

    // ======================== Hover ========================

    protected void hoverOver(By locator) {
        WebElement element = waitUtil.waitForVisibility(locator);
        new Actions(driver).moveToElement(element).perform();
    }
}
