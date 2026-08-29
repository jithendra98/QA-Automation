package com.ecommerce.qa.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads configuration from config.properties and environment variables.
 * Environment variables take precedence over properties file values,
 * allowing sensitive data like credentials to be externalized.
 */
public class ConfigReader {

    private static final Logger logger = LoggerFactory.getLogger(ConfigReader.class);
    private static final Properties properties = new Properties();
    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try (InputStream input = new FileInputStream(CONFIG_PATH)) {
            properties.load(input);
            logger.info("Configuration loaded from {}", CONFIG_PATH);
        } catch (IOException e) {
            logger.error("Failed to load configuration file: {}", CONFIG_PATH, e);
            throw new RuntimeException("Cannot load config.properties", e);
        }
    }

    /**
     * Gets a property value. Checks environment variables first (using uppercase
     * key with dots replaced by underscores), then falls back to the properties file.
     */
    public static String getProperty(String key) {
        // Check environment variable first (e.g., saucedemo.username → SAUCEDEMO_USERNAME)
        String envKey = key.toUpperCase().replace(".", "_");
        String envValue = System.getenv(envKey);
        if (envValue != null && !envValue.isEmpty()) {
            return envValue;
        }

        // Check system property (from -D flags)
        String sysValue = System.getProperty(key);
        if (sysValue != null && !sysValue.isEmpty()) {
            return sysValue;
        }

        return properties.getProperty(key);
    }

    /**
     * Gets a property value with a default fallback.
     */
    public static String getProperty(String key, String defaultValue) {
        String value = getProperty(key);
        return (value != null) ? value : defaultValue;
    }

    public static String getBrowser() {
        return getProperty("browser", "chrome");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless", "false"));
    }

    public static String getSauceDemoBaseUrl() {
        return getProperty("saucedemo.baseUrl", "https://www.saucedemo.com");
    }

    public static String getSauceDemoUsername() {
        return getProperty("saucedemo.username", "standard_user");
    }

    public static String getSauceDemoPassword() {
        return getProperty("saucedemo.password", "secret_sauce");
    }

    public static String getAEBaseUrl() {
        return getProperty("ae.baseUrl", "https://www.automationexercise.com");
    }

    public static String getAEApiBaseUrl() {
        return getProperty("ae.apiBaseUrl", "https://automationexercise.com/api");
    }

    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait", "10"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(getProperty("explicit.wait", "15"));
    }

    public static int getPageLoadTimeout() {
        return Integer.parseInt(getProperty("page.load.timeout", "30"));
    }

    public static boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(getProperty("screenshot.on.failure", "true"));
    }

    public static String getScreenshotDir() {
        return getProperty("screenshot.dir", "screenshots");
    }

    public static String getReportDir() {
        return getProperty("report.dir", "reports");
    }

    public static String getReportName() {
        return getProperty("report.name", "ExtentReport.html");
    }
}
