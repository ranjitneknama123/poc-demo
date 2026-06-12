package org.example.utils;

import io.qameta.allure.Allure;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.microsoft.playwright.Page;
import java.io.ByteArrayInputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Reporting utility class for Allure reporting and screenshots
 */
public class ReportingUtil {
    private static final Logger logger = LoggerFactory.getLogger(ReportingUtil.class);

    /**
     * Add screenshot to Allure report
     */
    public static void attachScreenshot(Page page, String screenshotName) {
        try {
            byte[] screenshot = page.screenshot();
            Allure.addAttachment(screenshotName, "image/png", new ByteArrayInputStream(screenshot), "png");
            logger.info("Screenshot attached to report: " + screenshotName);
        } catch (Exception e) {
            logger.error("Failed to attach screenshot: " + screenshotName, e);
        }
    }

    /**
     * Add text to Allure report
     */
    public static void attachText(String text, String attachmentName) {
        try {
            Allure.addAttachment(attachmentName, "text/plain", text);
            logger.info("Text attached to report: " + attachmentName);
        } catch (Exception e) {
            logger.error("Failed to attach text: " + attachmentName, e);
        }
    }

    /**
     * Add step description
     */
    public static void step(String stepDescription) {
        logger.info("STEP: " + stepDescription);
        Allure.step(stepDescription);
    }

    /**
     * Save screenshot to file system
     */
    public static void saveScreenshot(Page page, String screenshotName) {
        try {
            Path screenshotDir = Paths.get("target/screenshots");
            Files.createDirectories(screenshotDir);
            String filePath = screenshotDir + "/" + screenshotName + "_" + System.currentTimeMillis() + ".png";
            page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(filePath)));
            logger.info("Screenshot saved to: " + filePath);
        } catch (Exception e) {
            logger.error("Failed to save screenshot: " + screenshotName, e);
        }
    }

    /**
     * Attach HTML content
     */
    public static void attachHTML(String htmlContent, String attachmentName) {
        try {
            Allure.addAttachment(attachmentName, "text/html", htmlContent);
            logger.info("HTML attached to report: " + attachmentName);
        } catch (Exception e) {
            logger.error("Failed to attach HTML: " + attachmentName, e);
        }
    }


    /**
     * Add description to test case
     */
    public static void setDescription(String description) {
        try {
            Allure.description(description);
            logger.info("Description added: " + description);
        } catch (Exception e) {
            logger.error("Failed to add description", e);
        }
    }
}

