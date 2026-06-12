package org.example.pages;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Login Page Object - Encapsulates all login page interactions
 * Implements Page Object Model pattern for login functionality
 * Supports all scenarios from login.feature file
 */
public class LoginPage extends BasePage {
    private static final Logger logger = LoggerFactory.getLogger(LoginPage.class);

    // ==================== UI ELEMENT LOCATORS ====================
    // Update these locators based on your actual application's HTML

    private static final String SIGNUP_LOGIN_BUTTON = "//*[normalize-space(text())='Signup / Login']";
    private static final String USERNAME_FIELD = "//input[@name='password']/preceding-sibling::input[@name='email']";
    private static final String PASSWORD_FIELD = "//input[@name='password']";
    private static final String LOGIN_BUTTON = "//button[@type='submit' and @data-qa='login-button']";
    private static final String ERROR_MESSAGE = ".error-message";
    private static final String WELCOME_MESSAGE = ".welcome-message";
    private static final String LOGIN_FORM = "form.login-form";

    // ==================== HELPER - locator resolution ====================

    /**
     * Return the first selector from candidates that is present and visible on the page.
     * If none are visible, returns the first candidate.
     */
    private String firstVisibleSelector(String... candidates) {
        for (String sel : candidates) {
            try {
                if (sel == null || sel.isEmpty()) continue;
                int count = 0;
                boolean visible = false;
                try {
                    count = (int) page.locator(sel).count();
                    visible = page.locator(sel).isVisible();
                } catch (Exception ignore) {
                    // ignore individual candidate errors
                }
                logger.debug("Candidate selector checked: " + sel + " - count=" + count + " visible=" + visible);
                if (count > 0 && visible) {
                    logger.info("Resolved selector: " + sel);
                    return sel;
                }
            } catch (Exception e) {
                // ignore and try next
            }
        }
        // fallback to first candidate
        String fallback = candidates.length > 0 ? candidates[0] : null;
        logger.warn("No visible candidate selector found, falling back to: " + fallback);
        return fallback;
    }

    // ==================== PAGE VERIFICATION ====================

    /**
     * Verify login page is loaded
     * @return true if login page is visible
     */
    public boolean isLoginPageLoaded() {
        logger.info("Checking if login page is loaded");
        return isElementVisible(LOGIN_FORM);
    }

    /**
     * Wait for login page to load
     */
    public void waitForLoginPage() {
        logger.info("Waiting for login page to load");
        waitForElementVisible(USERNAME_FIELD);
    }

    // ==================== INPUT OPERATIONS ====================

    /**
     * Enter username in the username field
     * @param username The username to enter
     */
    public void enterUsername(String username) throws InterruptedException {
        logger.info("Entering username: " + username);
        String selector = firstVisibleSelector(USERNAME_FIELD, "input[name='email']", "input#email", "input[type='email']", "[data-qa='login_email']", "input[name='login']");
        try {
            waitForElementVisible(selector);
            fillText(selector, username);
            logger.info("Username entered successfully");
        } catch (Exception e) {
            logger.error("Failed to enter username", e);
            throw new RuntimeException("Failed to enter username: " + e.getMessage(), e);
        }
    }

    /**
     * Enter password in the password field
     * @param password The password to enter
     */
    public void enterPassword(String password) {
        logger.info("Entering password");

        String selector = firstVisibleSelector(PASSWORD_FIELD, "input[name='passwd']", "input#password", "input[type='password']", "[data-qa='login_password']");
        try {
            waitForElementVisible(selector);
            fillText(selector, password);
            logger.info("Password entered successfully");
        } catch (Exception e) {
            logger.error("Failed to enter password", e);
            throw new RuntimeException("Failed to enter password: " + e.getMessage(), e);
        }
    }

    /**
     * Clear username field
     */
    public void clearUsernameField() {
        logger.info("Clearing username field");
        getLocator(USERNAME_FIELD).clear();
    }

    /**
     * Clear password field
     */
    public void clearPasswordField() {
        logger.info("Clearing password field");
        getLocator(PASSWORD_FIELD).clear();
    }

    /**
     * Get current value in username field
     * @return Current username value
     */
    public String getUsernameValue() {
        logger.info("Getting username field value");
        return getAttribute(USERNAME_FIELD, "value");
    }

    /**
     * Get current value in password field
     * @return Current password value
     */
    public String getPasswordValue() {
        logger.info("Getting password field value");
        return getAttribute(PASSWORD_FIELD, "value");
    }

    // ==================== BUTTON OPERATIONS ====================

    /**
     * Click the login button
     */
    public void clickLoginButton() {
        logger.info("Clicking login button");

        //String selector = firstVisibleSelector(LOGIN_BUTTON, "button:has-text(\"Login\")", "button:has-text(\"Sign in\")", "[data-qa='login_button']");
        try {
            //waitForElementClickable(LOGIN_BUTTON);
            page.locator("//button[text()='Login']").click();
            //click(selector);
            logger.info("Login button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click login button", e);
            throw new RuntimeException("Failed to click login button: " + e.getMessage(), e);
        }
    }

    /**
     * Check if login button is enabled
     * @return true if login button is enabled
     */
    public boolean isLoginButtonEnabled() {
        logger.info("Checking if login button is enabled");
        return isElementVisible(LOGIN_BUTTON);
    }

    // ==================== COMPLETE LOGIN FLOW ====================

    /**
     * Perform complete login with username and password
     * @param username The username to login with
     * @param password The password to login with
     */
    public void login(String username, String password) {
        logger.info("Performing login flow for user: " + username);

        try {
            waitForLoginPage();
            enterUsername(username);
            enterPassword(password);
            //clickLoginButton();
            logger.info("Login flow completed successfully");
        } catch (Exception e) {
            logger.error("Login flow failed", e);
            throw new RuntimeException("Login failed: " + e.getMessage(), e);
        }
    }

    /**
     * Perform login with only username (for empty password scenario)
     * @param username The username to login with
     */
    public void loginWithUsernameOnly(String username) {
        logger.info("Performing login with only username: " + username);

        try {
            waitForLoginPage();
            enterUsername(username);
            clickLoginButton();
            logger.info("Login attempted with username only");
        } catch (Exception e) {
            logger.error("Login attempt failed", e);
            throw new RuntimeException("Login attempt failed: " + e.getMessage(), e);
        }
    }

    /**
     * Perform login with only password (for empty username scenario)
     * @param password The password to login with
     */
    public void loginWithPasswordOnly(String password) {
        logger.info("Performing login with only password");

        try {
            waitForLoginPage();
            enterPassword(password);
            clickLoginButton();
            logger.info("Login attempted with password only");
        } catch (Exception e) {
            logger.error("Login attempt failed", e);
            throw new RuntimeException("Login attempt failed: " + e.getMessage(), e);
        }
    }

    // ==================== ERROR MESSAGE VERIFICATION ====================

    /**
     * Check if error message is displayed
     * @return true if error message is visible
     */
    public boolean isErrorMessageDisplayed() {
        logger.info("Checking if error message is displayed");

        try {
            return isElementVisible(ERROR_MESSAGE);
        } catch (Exception e) {
            logger.warn("Error checking for error message: " + e.getMessage());
            return false;
        }
    }

    /**
     * Get the error message text
     * @return The error message text
     */
    public String getErrorMessage() {
        logger.info("Getting error message text");

        try {
            waitForElementVisible(ERROR_MESSAGE);
            String errorText = getText(ERROR_MESSAGE);
            logger.info("Error message retrieved: " + errorText);
            return errorText;
        } catch (Exception e) {
            logger.error("Failed to get error message", e);
            return "";
        }
    }

    /**
     * Wait for error message to appear
     */
    public void waitForErrorMessage() {
        logger.info("Waiting for error message to appear");
        waitForElementVisible(ERROR_MESSAGE);
    }

    /**
     * Verify error message contains specific text
     * @param expectedText The text to find in error message
     * @return true if error message contains the text
     */
    public boolean errorMessageContains(String expectedText) {
        logger.info("Checking if error message contains: " + expectedText);
        String errorMsg = getErrorMessage();
        return errorMsg != null && errorMsg.contains(expectedText);
    }

    // ==================== SUCCESS MESSAGE VERIFICATION ====================

    /**
     * Check if login was successful (welcome message visible)
     * @return true if login was successful
     */
    public boolean isLoginSuccessful() {
        logger.info("Verifying login was successful");

        try {
            return isElementVisible(WELCOME_MESSAGE);
        } catch (Exception e) {
            logger.warn("Error checking login success: " + e.getMessage());
            return false;
        }
    }

    /**
     * Wait for login success (welcome message appears)
     */
    public void waitForLoginSuccess() {
        logger.info("Waiting for login success (welcome message)");
        waitForElementVisible(WELCOME_MESSAGE);
    }

    /**
     * Get the welcome message text
     * @return The welcome message text
     */
    public String getWelcomeMessage() {
        logger.info("Getting welcome message text");

        try {
            waitForElementVisible(WELCOME_MESSAGE);
            String welcomeText = getText(WELCOME_MESSAGE);
            logger.info("Welcome message retrieved: " + welcomeText);
            return welcomeText;
        } catch (Exception e) {
            logger.error("Failed to get welcome message", e);
            return "";
        }
    }

    /**
     * Verify welcome message contains specific text
     * @param expectedText The text to find in welcome message
     * @return true if welcome message contains the text
     */
    public boolean welcomeMessageContains(String expectedText) {
        logger.info("Checking if welcome message contains: " + expectedText);
        String welcomeMsg = getWelcomeMessage();
        return welcomeMsg != null && welcomeMsg.contains(expectedText);
    }

    // ==================== HELPER METHODS ====================

    /**
     * Get the current page title
     * @return The page title
     */
    public String getPageTitle() {
        logger.info("Getting page title");
        return super.getPageTitle();
    }

    /**
     * Get the current page URL
     * @return The current URL
     */
    public String getPageUrl() {
        logger.info("Getting page URL");
        return getCurrentUrl();
    }

    /**
     * Take screenshot for reporting
     * @param screenshotName Name for the screenshot
     */
    public void captureScreenshot(String screenshotName) {
        logger.info("Capturing screenshot: " + screenshotName);
        takeScreenshot(screenshotName);
    }

    /**
     * Reset login form (clear all fields)
     */
    public void resetLoginForm() {
        logger.info("Resetting login form");
        clearUsernameField();
        clearPasswordField();
    }

    /**
     * Click on Signup/Login button to navigate to login page
     */
    public void clickOnSignupLoginButton() {
        logger.info("Clicking Signup/Login button");
        click(SIGNUP_LOGIN_BUTTON);
    }
}
