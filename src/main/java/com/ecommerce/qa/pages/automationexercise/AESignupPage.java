package com.ecommerce.qa.pages.automationexercise;

import com.ecommerce.qa.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for AutomationExercise Signup/Registration form page.
 * URL: https://www.automationexercise.com/signup
 */
public class AESignupPage extends BasePage {

    // Account Information
    private final By titleMr = By.id("id_gender1");
    private final By titleMrs = By.id("id_gender2");
    private final By passwordField = By.id("password");
    private final By daysDropdown = By.id("days");
    private final By monthsDropdown = By.id("months");
    private final By yearsDropdown = By.id("years");
    private final By newsletterCheckbox = By.id("newsletter");
    private final By offersCheckbox = By.id("optin");

    // Address Information
    private final By firstNameField = By.id("first_name");
    private final By lastNameField = By.id("last_name");
    private final By companyField = By.id("company");
    private final By address1Field = By.id("address1");
    private final By address2Field = By.id("address2");
    private final By countryDropdown = By.id("country");
    private final By stateField = By.id("state");
    private final By cityField = By.id("city");
    private final By zipcodeField = By.id("zipcode");
    private final By mobileNumberField = By.id("mobile_number");

    // Actions
    private final By createAccountButton = By.cssSelector("button[data-qa='create-account']");
    private final By accountCreatedHeader = By.cssSelector("h2[data-qa='account-created']");
    private final By continueButton = By.cssSelector("a[data-qa='continue-button']");

    // Page validation
    private final By enterInfoHeader = By.xpath("//b[contains(text(),'Enter Account Information')]");

    public AESignupPage(WebDriver driver) {
        super(driver);
    }

    public boolean isSignupFormVisible() {
        return isDisplayed(enterInfoHeader);
    }

    /**
     * Fills in the complete registration form and submits.
     */
    public AESignupPage fillRegistrationForm(String password, String day, String month,
                                              String year, String firstName, String lastName,
                                              String company, String address1, String address2,
                                              String country, String state, String city,
                                              String zipcode, String mobileNumber) {
        logger.info("Filling registration form");

        // Select title
        click(titleMr);

        // Account info
        type(passwordField, password);
        selectByValue(daysDropdown, day);
        selectByValue(monthsDropdown, month);
        selectByValue(yearsDropdown, year);

        // Optional checkboxes
        clickJS(newsletterCheckbox);
        clickJS(offersCheckbox);

        // Address info
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(companyField, company);
        type(address1Field, address1);
        type(address2Field, address2);
        selectByVisibleText(countryDropdown, country);
        type(stateField, state);
        type(cityField, city);
        type(zipcodeField, zipcode);
        type(mobileNumberField, mobileNumber);

        return this;
    }

    public void clickCreateAccount() {
        logger.info("Clicking Create Account button");
        scrollToElement(createAccountButton);
        click(createAccountButton);
    }

    public boolean isAccountCreated() {
        try {
            return isDisplayed(accountCreatedHeader);
        } catch (Exception e) {
            return false;
        }
    }

    public String getAccountCreatedText() {
        return getText(accountCreatedHeader);
    }

    public AEHomePage clickContinue() {
        click(continueButton);
        return new AEHomePage(driver);
    }
}
