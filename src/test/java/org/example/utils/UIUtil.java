package org.example.utils;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.MouseButton;
import org.example.context.BrowserManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class for common UI operations
 */
public class UIUtil {
    private static final Logger logger = LoggerFactory.getLogger(UIUtil.class);
    private static Page page;

    public UIUtil() {
        this.page = BrowserManager.getPage();
    }

    /**
     * Clear input field
     */
    public void clearField(String selector) {
        logger.info("Clearing field: " + selector);
        page.locator(selector).clear();
    }

    /**
     * Press key
     */
    public void pressKey(String selector, String key) {
        logger.info("Pressing key: " + key + " on element: " + selector);
        page.locator(selector).press(key);
    }

    /**
     * Press Enter key
     */
    public void pressEnter(String selector) {
        logger.info("Pressing Enter on element: " + selector);
        pressKey(selector, "Enter");
    }

    /**
     * Press Tab key
     */
    public void pressTab(String selector) {
        logger.info("Pressing Tab on element: " + selector);
        pressKey(selector, "Tab");
    }

    /**
     * Press Escape key
     */
    public void pressEscape(String selector) {
        logger.info("Pressing Escape on element: " + selector);
        pressKey(selector, "Escape");
    }

    /**
     * Double click element
     */
    public void doubleClick(String selector) {
        logger.info("Double clicking element: " + selector);
        page.locator(selector).dblclick();
    }

    /**
     * Right click element
     */
    public void rightClick(String selector) {
        logger.info("Right clicking element: " + selector);
        page.locator(selector).click(new com.microsoft.playwright.Locator.ClickOptions().setButton(MouseButton.RIGHT));
    }

    /**
     * Hover over element
     */
    public void hover(String selector) {
        logger.info("Hovering over element: " + selector);
        page.locator(selector).hover();
    }

    /**
     * Check checkbox
     */
    public void checkCheckbox(String selector) {
        logger.info("Checking checkbox: " + selector);
        page.locator(selector).check();
    }

    /**
     * Uncheck checkbox
     */
    public void uncheckCheckbox(String selector) {
        logger.info("Unchecking checkbox: " + selector);
        page.locator(selector).uncheck();
    }

    /**
     * Select option from dropdown
     */
    public void selectOption(String selector, String value) {
        logger.info("Selecting option: " + value + " from dropdown: " + selector);
        page.locator(selector).selectOption(value);
    }

    /**
     * Select option by label
     */
    public void selectOptionByLabel(String selector, String label) {
        logger.info("Selecting option by label: " + label + " from dropdown: " + selector);
        page.locator(selector).selectOption(new com.microsoft.playwright.options.SelectOption().setLabel(label));
    }

    /**
     * Get all text content from element
     */
    public String getInnerText(String selector) {
        String text = page.locator(selector).innerText();
        logger.info("Got inner text from element: " + selector + " - Text: " + text);
        return text;
    }

    /**
     * Get HTML content from element
     */
    public String getInnerHTML(String selector) {
        String html = page.locator(selector).innerHTML();
        logger.info("Got inner HTML from element: " + selector);
        return html;
    }

    /**
     * Check if checkbox is checked
     */
    public boolean isCheckboxChecked(String selector) {
        boolean isChecked = page.locator(selector).isChecked();
        logger.info("Checkbox: " + selector + " is checked: " + isChecked);
        return isChecked;
    }

    /**
     * Check if element is enabled
     */
    public boolean isElementEnabled(String selector) {
        boolean isEnabled = page.locator(selector).isEnabled();
        logger.info("Element: " + selector + " is enabled: " + isEnabled);
        return isEnabled;
    }

    /**
     * Get number of elements matching selector
     */
    public int getElementCount(String selector) {
        int count = page.locator(selector).count();
        logger.info("Found " + count + " elements matching selector: " + selector);
        return count;
    }

    /**
     * Fill field with keyboard simulation
     */
    public void fillFieldWithKeypress(String selector, String text) {
        logger.info("Filling field with keypress: " + selector);
        clearField(selector);
        page.locator(selector).click();
        page.keyboard().type(text);
    }

    /**
     * Refresh page
     */
    public void refreshPage() {
        logger.info("Refreshing page");
        page.reload();
    }

    /**
     * Go back in browser
     */
    public void goBack() {
        logger.info("Going back in browser history");
        page.goBack();
    }

    /**
     * Go forward in browser
     */
    public void goForward() {
        logger.info("Going forward in browser history");
        page.goForward();
    }
}

