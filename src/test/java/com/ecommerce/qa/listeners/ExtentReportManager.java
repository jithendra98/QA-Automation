package com.ecommerce.qa.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.ecommerce.qa.config.ConfigReader;

/**
 * Manages the ExtentReports instance for generating professional HTML test reports.
 * Uses the Spark reporter for a modern, interactive report layout.
 */
public class ExtentReportManager {

    private static ExtentReports extent;

    /**
     * Creates and configures the ExtentReports instance.
     * Should be called once at the start of the test suite.
     */
    public static ExtentReports getInstance() {
        if (extent == null) {
            String reportDir = ConfigReader.getReportDir();
            String reportName = ConfigReader.getReportName();

            // Ensure reports directory exists
            java.io.File dir = new java.io.File(reportDir);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            String reportPath = reportDir + "/" + reportName;
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);

            // Configure report appearance
            sparkReporter.config().setTheme(Theme.DARK);
            sparkReporter.config().setDocumentTitle("E-Commerce QA Automation Report");
            sparkReporter.config().setReportName("E-Commerce Test Execution Report");
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            sparkReporter.config().setEncoding("UTF-8");

            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);

            // System information
            extent.setSystemInfo("Project", "E-Commerce QA Automation Framework");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("Browser", ConfigReader.getBrowser());
            extent.setSystemInfo("Headless", String.valueOf(ConfigReader.isHeadless()));
            extent.setSystemInfo("Environment", "QA");
            extent.setSystemInfo("Author", "QA Automation Engineer");
        }
        return extent;
    }

    /**
     * Flushes the report to disk. Must be called at the end of the suite.
     */
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
