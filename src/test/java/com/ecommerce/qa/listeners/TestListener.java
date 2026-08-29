package com.ecommerce.qa.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.ecommerce.qa.config.ConfigReader;
import com.ecommerce.qa.utils.ScreenshotUtil;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.lang.reflect.Field;

/**
 * TestNG Listener that integrates with ExtentReports.
 * Automatically logs test results, captures screenshots on failure,
 * and generates a comprehensive HTML report.
 */
public class TestListener implements ITestListener {

    private static final Logger logger = LoggerFactory.getLogger(TestListener.class);
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        logger.info("Test Suite '{}' started", context.getName());
        extent = ExtentReportManager.getInstance();
    }

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String description = result.getMethod().getDescription();

        ExtentTest test = extent.createTest(testName,
                description != null ? description : "");

        // Add groups as categories
        String[] groups = result.getMethod().getGroups();
        for (String group : groups) {
            test.assignCategory(group);
        }

        extentTest.set(test);
        logger.info("▶ TEST STARTED: {}", testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        extentTest.get().log(Status.PASS,
                MarkupHelper.createLabel("TEST PASSED: " + testName, ExtentColor.GREEN));
        logger.info("✔ TEST PASSED: {} ({}ms)", testName, result.getEndMillis() - result.getStartMillis());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        extentTest.get().log(Status.FAIL,
                MarkupHelper.createLabel("TEST FAILED: " + testName, ExtentColor.RED));
        extentTest.get().fail(result.getThrowable());

        // Attempt to capture screenshot
        WebDriver driver = getDriverFromResult(result);
        if (driver != null && ConfigReader.isScreenshotOnFailure()) {
            String screenshotPath = ScreenshotUtil.takeScreenshot(
                    driver, testName, ConfigReader.getScreenshotDir());
            if (screenshotPath != null) {
                try {
                    extentTest.get().addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
                } catch (Exception e) {
                    logger.warn("Could not attach screenshot to report: {}", e.getMessage());
                }
            }

            // Also add Base64 screenshot inline
            String base64 = ScreenshotUtil.getScreenshotAsBase64(driver);
            if (base64 != null) {
                extentTest.get().addScreenCaptureFromBase64String(base64, "Failure Screenshot");
            }
        }

        logger.error("✘ TEST FAILED: {}", testName, result.getThrowable());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        extentTest.get().log(Status.SKIP,
                MarkupHelper.createLabel("TEST SKIPPED: " + testName, ExtentColor.ORANGE));

        if (result.getThrowable() != null) {
            extentTest.get().skip(result.getThrowable());
        }

        logger.warn("⊘ TEST SKIPPED: {}", testName);
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("Test Suite '{}' finished. Passed: {}, Failed: {}, Skipped: {}",
                context.getName(),
                context.getPassedTests().size(),
                context.getFailedTests().size(),
                context.getSkippedTests().size());
        ExtentReportManager.flushReport();
    }

    /**
     * Extracts the WebDriver instance from the test class via reflection.
     * This allows us to take screenshots even in the listener.
     */
    private WebDriver getDriverFromResult(ITestResult result) {
        try {
            Object testInstance = result.getInstance();
            // Look for 'driver' field in the test class or its parent
            Class<?> clazz = testInstance.getClass();
            while (clazz != null) {
                try {
                    Field driverField = clazz.getDeclaredField("driver");
                    driverField.setAccessible(true);
                    return (WebDriver) driverField.get(testInstance);
                } catch (NoSuchFieldException e) {
                    clazz = clazz.getSuperclass();
                }
            }
        } catch (Exception e) {
            logger.debug("Could not retrieve WebDriver for screenshot: {}", e.getMessage());
        }
        return null;
    }
}
