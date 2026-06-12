package org.example.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.io.FileInputStream;
import java.util.Properties;

/**
 * Configuration utility class to load and manage properties
 */
public class ConfigUtil {
    private static final Logger logger = LoggerFactory.getLogger(ConfigUtil.class);
    private static Properties properties;

    static {
        loadProperties();
    }

    /**
     * Load properties from config file
     */
    private static void loadProperties() {
        properties = new Properties();
        try {
            String configPath = System.getProperty("user.dir") + "/src/test/resources/config.properties";
            FileInputStream fileInputStream = new FileInputStream(configPath);
            properties.load(fileInputStream);
            logger.info("Properties loaded successfully from: " + configPath);
        } catch (Exception e) {
            logger.warn("Could not load properties file, using default values");
        }
    }

    /**
     * Get property value by key
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Get property value with default
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Get base URL for testing
     */
    public static String getBaseURL() {
        return getProperty("base.url", "https://example.com");
    }

    /**
     * Get browser type
     */
    public static String getBrowserType() {
        return getProperty("browser.type", "chromium");
    }

    /**
     * Get headless mode
     */
    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("headless.mode", "true"));
    }

    /**
     * Get screenshot on failure
     */
    public static boolean isScreenshotOnFailure() {
        return Boolean.parseBoolean(getProperty("screenshot.on.failure", "true"));
    }

    /**
     * Get video recording
     */
    public static boolean isVideoRecording() {
        return Boolean.parseBoolean(getProperty("video.recording", "false"));
    }

    /**
     * Get implicit wait timeout
     */
    public static int getImplicitWait() {
        return Integer.parseInt(getProperty("implicit.wait", "10"));
    }
}

