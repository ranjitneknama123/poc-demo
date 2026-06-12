package org.example.pages;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Sample Home Page Object
 */
public class HomePage extends BasePage {
    private static final Logger logger = LoggerFactory.getLogger(HomePage.class);

    // UI Element Locators
    private static final String USER_PROFILE = ".user-profile";
    private static final String LOGOUT_BUTTON= "//*[normalize-space(text())='Logout']";
    private static final String DASHBOARD_HEADING = "h1.dashboard-title";
    private static final String WELCOME_TEXT = ".welcome-text";

    /**
     * Verify home page is loaded
     */
    public boolean isHomePageLoaded() {
        logger.info("Verifying home page is loaded");
        return isElementVisible(DASHBOARD_HEADING);
    }

    /**
     * Get dashboard heading
     */
    public String getDashboardHeading() {
        logger.info("Getting dashboard heading");
        return getText(DASHBOARD_HEADING);
    }

    /**
     * Verify user profile is visible
     */
    public boolean isUserProfileVisible() {
        logger.info("Verifying user profile is visible");
        return isElementVisible(USER_PROFILE);
    }

    /**
     * Click logout button
     */
    public void clickLogoutButton() {
        logger.info("Clicking logout button");
        click(LOGOUT_BUTTON);
    }

    /**
     * Perform logout
     */
    public void logout() {
        logger.info("Performing logout");
        waitForElementClickable(LOGOUT_BUTTON);
        clickLogoutButton();
    }

    /**
     * Get welcome text
     */
    public String getWelcomeText() {
        logger.info("Getting welcome text");
        return getText(WELCOME_TEXT);
    }
}

