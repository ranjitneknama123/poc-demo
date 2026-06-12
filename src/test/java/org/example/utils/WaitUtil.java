package org.example.utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for handling waits and synchronization
 */
public class WaitUtil {
    private Page page;
    private static final int DEFAULT_TIMEOUT = 30000; // 30 seconds
    private static final Logger logger = LoggerFactory.getLogger(WaitUtil.class);

    public WaitUtil(Page page) {
        this.page = page;
    }

    /**
     * Wait for element to be visible
     */
    public void waitForElementVisible(String selector) {
        try {
            logger.info("Waiting for element to be visible: " + selector);
            // Explicitly wait for VISIBLE state to avoid false positives when element is attached but hidden
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setTimeout(DEFAULT_TIMEOUT)
                    .setState(WaitForSelectorState.VISIBLE));
        } catch (Exception e) {
            logger.error("Element not visible within timeout: " + selector);
            throw new RuntimeException("Element not visible: " + selector, e);
        }
    }

    /**
     * Wait for element to be clickable
     */
    public void waitForElementClickable(String selector) {
        try {
            logger.info("Waiting for element to be clickable: " + selector);
            // Wait for visible first
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setTimeout(DEFAULT_TIMEOUT)
                    .setState(WaitForSelectorState.VISIBLE));

            // Poll until the element is enabled or timeout
            long endTime = System.currentTimeMillis() + DEFAULT_TIMEOUT;
            while (System.currentTimeMillis() < endTime) {
                try {
                    if (page.locator(selector).isEnabled()) {
                        return;
                    }
                } catch (Exception ignore) {
                    // ignore during polling
                }
                try {
                    Thread.sleep(200);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                }
            }
            logger.error("Element not clickable within timeout: " + selector);
            throw new RuntimeException("Element not clickable: " + selector);
        } catch (RuntimeException re) {
            throw re;
        } catch (Exception e) {
            logger.error("Element not clickable within timeout: " + selector);
            throw new RuntimeException("Element not clickable: " + selector, e);
        }
    }

    /**
     * Wait for element to be hidden
     */
    public void waitForElementHidden(String selector) {
        try {
            logger.info("Waiting for element to be hidden: " + selector);
            page.waitForSelector(selector, new Page.WaitForSelectorOptions()
                    .setTimeout(DEFAULT_TIMEOUT)
                    .setState(WaitForSelectorState.HIDDEN));
        } catch (Exception e) {
            logger.error("Element not hidden within timeout: " + selector);
            throw new RuntimeException("Element not hidden: " + selector, e);
        }
    }

    /**
     * Wait for navigation to complete
     */
    public void waitForNavigation() {
        try {
            logger.info("Waiting for navigation to complete");
            page.waitForLoadState();
        } catch (Exception e) {
            logger.error("Navigation did not complete within timeout");
            throw new RuntimeException("Navigation timeout", e);
        }
    }

    /**
     * Custom wait with condition
     */
    public void wait(int milliseconds) {
        try {
            logger.info("Waiting for: " + milliseconds + " milliseconds");
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            logger.error("Wait interrupted");
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Wait for URL to match pattern
     */
    public void waitForURL(String urlPattern) {
        try {
            logger.info("Waiting for URL to match: " + urlPattern);
            page.waitForURL(urlPattern, new Page.WaitForURLOptions().setTimeout(DEFAULT_TIMEOUT));
        } catch (Exception e) {
            logger.error("URL did not match within timeout: " + urlPattern);
            throw new RuntimeException("URL timeout: " + urlPattern, e);
        }
    }
}

