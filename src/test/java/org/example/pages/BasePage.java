package org.example.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;
import org.example.context.BrowserManager;
import org.example.utils.WaitUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.microsoft.playwright.options.WaitUntilState;

/**
 * Base Page class that provides common functionality for all page objects
 */
public class BasePage {
    protected Page page;
    protected WaitUtil waitUtil;
    protected static final Logger logger = LoggerFactory.getLogger(BasePage.class);

    public BasePage() {
        this.page = BrowserManager.getPage();
        this.waitUtil = new WaitUtil(this.page);
    }

    /**
     * Navigate to a specific URL
     */
    public void navigateTo(String url) {
        logger.info("Navigating to: " + url);
        try {
            // Use DOMCONTENTLOADED to avoid waiting for every resource; increase timeout to 60s for slow pages
            page.navigate(url, new Page.NavigateOptions()
                    .setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
                    .setTimeout(60000));
        } catch (Exception e) {
            logger.error("Navigation failed to: " + url, e);
            throw e;
        }
    }

    /**
     * Get the current page URL
     */
    public String getCurrentUrl() {
        return page.url();
    }

    /**
     * Get page title
     */
    public String getPageTitle() {
        return page.title();
    }

    /**
     * Click on an element
     */
    public void click(String selector) {
        logger.info("Clicking on element: " + selector);
        try {
            // Wait for the element to be visible and clickable
            waitForElementClickable(selector);

            Locator locator = page.locator(selector);
            // Ensure element is in view
            try {
                locator.scrollIntoViewIfNeeded();
            } catch (Exception e) {
                logger.debug("scrollIntoViewIfNeeded failed for selector: " + selector + " - " + e.getMessage());
            }

            // Try normal click with extended timeout
            try {
                locator.click(new Locator.ClickOptions().setTimeout(60000));
                return;
            } catch (Exception clickEx) {
                logger.warn("Normal click failed for selector: " + selector + ", will attempt force click. Error: " + clickEx.getMessage());
            }

            // Fallback to force click (useful for overlays or animations)
            try {
                locator.click(new Locator.ClickOptions().setForce(true).setTimeout(60000));
                return;
            } catch (Exception forceEx) {
                logger.error("Force click also failed for selector: " + selector, forceEx);
                throw forceEx;
            }
        } catch (Exception e) {
            logger.error("Failed to click element: " + selector, e);
            throw new RuntimeException("Failed to click element: " + selector + " - " + e.getMessage(), e);
        }
    }

    /**
     * Fill text in an input field
     */
    public void fillText(String selector, String text) {
        logger.info("Filling text in element: " + selector + " with text: " + text);
        page.locator(selector).fill(text);
    }

    /**
     * Get text from an element
     */
    public String getText(String selector) {
        String text = page.locator(selector).textContent();
        logger.info("Got text from element: " + selector + " - Text: " + text);
        return text;
    }

    /**
     * Check if element is visible
     */
    public boolean isElementVisible(String selector) {
        try {
            return page.locator(selector).isVisible();
        } catch (Exception e) {
            logger.error("Element not visible: " + selector);
            return false;
        }
    }

    /**
     * Wait for element to be visible
     */
    public void waitForElementVisible(String selector) {
        logger.info("Waiting for element to be visible: " + selector);
        waitUtil.waitForElementVisible(selector);
    }

    /**
     * Wait for element to be clickable
     */
    public void waitForElementClickable(String selector) {
        logger.info("Waiting for element to be clickable: " + selector);
        waitUtil.waitForElementClickable(selector);
    }

    /**
     * Get Locator object
     */
    public Locator getLocator(String selector) {
        return page.locator(selector);
    }

    /**
     * Get attribute value
     */
    public String getAttribute(String selector, String attribute) {
        String value = page.locator(selector).getAttribute(attribute);
        logger.info("Got attribute: " + attribute + " from element: " + selector + " - Value: " + value);
        return value;
    }

    /**
     * Verify element's text contains specific string
     */
    public boolean verifyTextContains(String selector, String expectedText) {
        String actualText = getText(selector);
        boolean result = actualText != null && actualText.contains(expectedText);
        logger.info("Verified text contains: " + expectedText + " - Result: " + result);
        return result;
    }

    /**
     * Scroll to element
     */
    public void scrollToElement(String selector) {
        logger.info("Scrolling to element: " + selector);
        page.locator(selector).scrollIntoViewIfNeeded();
    }

    /**
     * Take screenshot
     */
    public void takeScreenshot(String filename) {
        logger.info("Taking screenshot: " + filename);
        page.screenshot(new Page.ScreenshotOptions().setPath(java.nio.file.Paths.get("screenshots/" + filename + ".png")));
    }
}
