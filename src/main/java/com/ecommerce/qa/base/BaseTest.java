package com.ecommerce.qa.base;

import com.ecommerce.qa.config.ConfigReader;
import com.ecommerce.qa.utils.ScreenshotUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.time.Duration;

/**
 * Base test class providing WebDriver lifecycle management.
 * All UI test classes should extend this class.
 *
 * Handles:
 * - Browser initialization and configuration
 * - Implicit/explicit wait setup
 * - Screenshot capture on test failure
 * - Clean browser teardown
 */
public class BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    protected WebDriver driver;

    @BeforeSuite(alwaysRun = true)
    public void beforeSuite() {
        logger.info("========================================");
        logger.info("  E-Commerce QA Automation Framework");
        logger.info("  Test Suite Starting...");
        logger.info("========================================");

        // Create output directories
        createDirectoryIfNotExists(ConfigReader.getScreenshotDir());
        createDirectoryIfNotExists(ConfigReader.getReportDir());
        createDirectoryIfNotExists("logs");
    }

    @BeforeTest(alwaysRun = true)
    public void beforeTest() {
        logger.info("--- Test Group Starting ---");
    }

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        logger.info("Initializing WebDriver...");
        driver = createDriver();

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(
                Duration.ofSeconds(ConfigReader.getPageLoadTimeout()));
        driver.manage().window().maximize();

        logger.info("Browser launched: {} | Headless: {}",
                ConfigReader.getBrowser(), ConfigReader.isHeadless());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        // Take screenshot on failure
        if (result.getStatus() == ITestResult.FAILURE) {
            logger.error("TEST FAILED: {}", result.getName());
            if (ConfigReader.isScreenshotOnFailure() && driver != null) {
                String screenshotPath = ScreenshotUtil.takeScreenshot(
                        driver, result.getName(), ConfigReader.getScreenshotDir());
                if (screenshotPath != null) {
                    logger.info("Failure screenshot: {}", screenshotPath);
                }
            }
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            logger.info("TEST PASSED: {}", result.getName());
        } else if (result.getStatus() == ITestResult.SKIP) {
            logger.warn("TEST SKIPPED: {}", result.getName());
        }

        // Close browser
        if (driver != null) {
            logger.info("Closing browser...");
            driver.quit();
            driver = null;
        }
    }

    @AfterTest(alwaysRun = true)
    public void afterTest() {
        logger.info("--- Test Group Complete ---");
    }

    @AfterSuite(alwaysRun = true)
    public void afterSuite() {
        logger.info("========================================");
        logger.info("  Test Suite Complete");
        logger.info("========================================");
    }

    /**
     * Creates and configures a WebDriver instance based on configuration.
     */
    private WebDriver createDriver() {
        String browser = ConfigReader.getBrowser().toLowerCase();

        switch (browser) {
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();

                if (ConfigReader.isHeadless()) {
                    options.addArguments("--headless=new");
                }

                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--disable-gpu");
                options.addArguments("--window-size=1920,1080");
                options.addArguments("--remote-allow-origins=*");
                // Disable automation banner
                options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

                return new ChromeDriver(options);
        }
    }

    /**
     * Navigates to SauceDemo base URL.
     */
    protected void navigateToSauceDemo() {
        String url = ConfigReader.getSauceDemoBaseUrl();
        logger.info("Navigating to SauceDemo: {}", url);
        driver.get(url);
    }

    /**
     * Navigates to AutomationExercise base URL.
     */
    protected void navigateToAutomationExercise() {
        String url = ConfigReader.getAEBaseUrl();
        logger.info("Navigating to AutomationExercise: {}", url);
        driver.get(url);
    }

    private void createDirectoryIfNotExists(String dirPath) {
        java.io.File dir = new java.io.File(dirPath);
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
}
