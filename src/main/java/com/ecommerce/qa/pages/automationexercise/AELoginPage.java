package com.ecommerce.qa.pages.automationexercise;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for AutomationExercise Login/Signup page.
 * URL: https://www.automationexercise.com/login
 */
public class AELoginPage extends BasePage {

    // Login form
    private final By loginEmailField = By.cssSelector("input[data-qa='login-email']");
    private final By loginPasswordField = By.cssSelector("input[data-qa='login-password']");
    private final By loginButton = By.cssSelector("button[data-qa='login-button']");
    private final By loginHeader = By.xpath("//h2[contains(text(),'Login to your account')]");
    private final By loginErrorMessage = By.xpath("//p[contains(text(),'Your email or password is incorrect!')]");

    // Signup form
    private final By signupNameField = By.cssSelector("input[data-qa='signup-name']");
    private final By signupEmailField = By.cssSelector("input[data-qa='signup-email']");
    private final By signupButton = By.cssSelector("button[data-qa='signup-button']");
    private final By signupHeader = By.xpath("//h2[contains(text(),'New User Signup!')]");
    private final By signupErrorMessage = By.xpath("//p[contains(text(),'Email Address already exist!')]");

    public AELoginPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoginFormVisible() {
        return isDisplayed(loginHeader);
    }

    public boolean isSignupFormVisible() {
        return isDisplayed(signupHeader);
    }

    // ======================== Login ========================

    public AEHomePage login(String email, String password) {
        logger.info("Logging in with email: {}", email);
        type(loginEmailField, email);
        type(loginPasswordField, password);
        click(loginButton);
        return new AEHomePage(driver);
    }

    public AELoginPage loginExpectingError(String email, String password) {
        logger.info("Attempting login with invalid credentials");
        type(loginEmailField, email);
        type(loginPasswordField, password);
        click(loginButton);
        return this;
    }

    public boolean isLoginErrorDisplayed() {
        return isDisplayed(loginErrorMessage);
    }

    public String getLoginErrorMessage() {
        return getText(loginErrorMessage);
    }

    // ======================== Signup ========================

    public AESignupPage startSignup(String name, String email) {
        logger.info("Starting signup for: {}", name);
        type(signupNameField, name);
        type(signupEmailField, email);
        click(signupButton);
        return new AESignupPage(driver);
    }

    public AELoginPage signupExpectingError(String name, String email) {
        logger.info("Attempting signup with existing email");
        type(signupNameField, name);
        type(signupEmailField, email);
        click(signupButton);
        return this;
    }

    public boolean isSignupErrorDisplayed() {
        return isDisplayed(signupErrorMessage);
    }
}
