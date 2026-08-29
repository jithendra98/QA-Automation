package com.ecommerce.qa.utils;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Utility for capturing screenshots, especially on test failures.
 * Screenshots are saved to the configured screenshot directory with timestamps.
 */
public class ScreenshotUtil {

    private static final Logger logger = LoggerFactory.getLogger(ScreenshotUtil.class);

    /**
     * Takes a screenshot and saves it with a timestamped filename.
     *
     * @param driver   the WebDriver instance
     * @param testName the name of the test (used in filename)
     * @param destDir  the destination directory
     * @return the absolute path of the saved screenshot, or null on failure
     */
    public static String takeScreenshot(WebDriver driver, String testName, String destDir) {
        if (driver == null) {
            logger.warn("Cannot take screenshot - WebDriver is null");
            return null;
        }

        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String sanitizedName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");
            String fileName = sanitizedName + "_" + timestamp + ".png";

            File destDirectory = new File(destDir);
            if (!destDirectory.exists()) {
                destDirectory.mkdirs();
            }

            File destination = new File(destDirectory, fileName);
            FileUtils.copyFile(source, destination);

            String absolutePath = destination.getAbsolutePath();
            logger.info("Screenshot saved: {}", absolutePath);
            return absolutePath;

        } catch (IOException e) {
            logger.error("Failed to save screenshot for test: {}", testName, e);
            return null;
        }
    }

    /**
     * Takes a screenshot and returns it as a Base64-encoded string.
     * Useful for embedding screenshots directly in reports.
     */
    public static String getScreenshotAsBase64(WebDriver driver) {
        if (driver == null) {
            return null;
        }
        try {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            logger.error("Failed to capture screenshot as Base64", e);
            return null;
        }
    }
}
