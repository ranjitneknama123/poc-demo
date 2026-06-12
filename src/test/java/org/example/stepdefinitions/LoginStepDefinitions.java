package org.example.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.And;
import org.example.pages.LoginPage;
import org.example.pages.HomePage;
import org.example.utils.ConfigUtil;
import org.example.utils.ReportingUtil;
import org.example.utils.AssertionUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Complete Step Definitions for Login Feature File
 * Maps Gherkin steps to Java code for all login scenarios
 */
public class LoginStepDefinitions {
    private static final Logger logger = LoggerFactory.getLogger(LoginStepDefinitions.class);
    private LoginPage loginPage;
    private HomePage homePage;

    public LoginStepDefinitions() {
        this.loginPage = new LoginPage();
        this.homePage = new HomePage();
    }

    // ==================== GIVEN STEPS ====================

    /**
     * Step: User navigates to login page
     * Navigates to the base URL configured in config.properties
     */
    @Given("User navigates to login page")
    public void userNavigatesToLoginPage() {
        ReportingUtil.step("User navigates to login page");
        logger.info("Navigating to login page from: " + ConfigUtil.getBaseURL());

        try {
            loginPage.navigateTo(ConfigUtil.getBaseURL());
            logger.info("Successfully navigated to login page");
        } catch (Exception e) {
            logger.error("Failed to navigate to login page", e);
            throw new RuntimeException("Navigation failed: " + e.getMessage(), e);
        }
    }

    // ==================== WHEN STEPS ====================

    @When("the user clicks the Sign Up/Login button")
    public void theUserClicksTheSignUpLoginButton() {
        ReportingUtil.step("User clicks Sign Up/Login button");
        logger.info("Clicking Sign Up/Login button");

        try {
            //loginPage.clickSignUpLoginButton();
            logger.info("Sign Up/Login button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click Sign Up/Login button", e);
            throw new RuntimeException("Failed to click Sign Up/Login button: " + e.getMessage(), e);
        }
    }

    /**
     * Step: User enters username {string}
     * Enters the specified username in the username field
     */
    @When("the user clicks the Signup or login button")
    public void theUserClicksTheSignupOrLoginButton() {
        ReportingUtil.step("User clicks Signup or Login button");
        logger.info("Clicking Signup or Login button");

        try {
            loginPage.clickOnSignupLoginButton();
            logger.info("Signup or Login button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click Signup or Login button", e);
            throw new RuntimeException("Failed to click Signup or Login button: " + e.getMessage(), e);
        }
    }

    /**
     * Step: User enters password {string}
     * Enters the specified password in the password field
     */
    @When("User enters password {string}")
    public void userEntersPassword(String password) {
        ReportingUtil.step("User enters password");
        logger.info("Entering password in field");

        try {
            loginPage.enterPassword(password);
            logger.info("Password entered successfully");
        } catch (Exception e) {
            logger.error("Failed to enter password", e);
            throw new RuntimeException("Failed to enter password: " + e.getMessage(), e);
        }
    }

    /**
     * Step: User clicks login button
     * Clicks the login submit button
     */
    @When("User clicks login button")
    public void userClicksLoginButton() {
        ReportingUtil.step("User clicks login button");
        logger.info("Clicking login button");

        try {
            loginPage.clickLoginButton();
            logger.info("Login button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click login button", e);
            throw new RuntimeException("Failed to click login button: " + e.getMessage(), e);
        }
    }

    /**
     * Step: User performs login with username {string} and password {string}
     * Performs complete login flow with provided credentials
     */
    @When("User performs login with username {string} and password {string}")
    public void userPerformsLogin(String username, String password) {
        ReportingUtil.step("User performs login with username: " + username);
        logger.info("Performing complete login flow for user: " + username);

        try {
            loginPage.login(username, password);
            logger.info("Login flow completed successfully");
        } catch (Exception e) {
            logger.error("Failed to perform login", e);
            throw new RuntimeException("Login failed: " + e.getMessage(), e);
        }
    }

    // ==================== THEN STEPS ====================

    /**
     * Step: Login should be successful
     * Verifies that login was successful by checking for welcome message
     */
    @Then("Login should be successful")
    public void verifyLoginSuccessful() {
        ReportingUtil.step("Verify login was successful");
        logger.info("Verifying login was successful");

        try {
            boolean isLoginSuccessful = loginPage.isLoginSuccessful();
            AssertionUtil.assertTrue(isLoginSuccessful, "Login was not successful - welcome message not found");
            logger.info("Login verification PASSED");
        } catch (AssertionError e) {
            logger.error("Login verification FAILED", e);
            throw e;
        }
    }

    /**
     * Step: Home page should be loaded
     * Verifies that home page loaded after successful login
     */
    @Then("Home page should be loaded")
    public void verifyHomePageLoaded() {
        ReportingUtil.step("Verify home page is loaded");
        logger.info("Verifying home page is loaded");

        try {
            boolean isHomePageLoaded = homePage.isHomePageLoaded();
            AssertionUtil.assertTrue(isHomePageLoaded, "Home page was not loaded");
            String heading = homePage.getDashboardHeading();
            logger.info("Home page loaded successfully. Heading: " + heading);
        } catch (AssertionError e) {
            logger.error("Home page verification FAILED", e);
            throw e;
        }
    }

    /**
     * Step: Error message should be displayed
     * Verifies that an error message is visible on the page
     */
    @Then("Error message should be displayed")
    public void verifyErrorMessageDisplayed() {
        ReportingUtil.step("Verify error message is displayed");
        logger.info("Checking if error message is displayed");

        try {
            boolean isErrorDisplayed = loginPage.isErrorMessageDisplayed();
            AssertionUtil.assertTrue(isErrorDisplayed, "Error message was not displayed");
            logger.info("Error message verification PASSED");
        } catch (AssertionError e) {
            logger.error("Error message verification FAILED", e);
            throw e;
        }
    }

    /**
     * Step: Error message should contain {string}
     * Verifies that error message contains the specified text
     */
    @Then("Error message should contain {string}")
    public void verifyErrorMessageContains(String expectedMessage) {
        ReportingUtil.step("Verify error message contains: " + expectedMessage);
        logger.info("Verifying error message contains: " + expectedMessage);

        try {
            String actualMessage = loginPage.getErrorMessage();
            logger.info("Actual error message: " + actualMessage);
            AssertionUtil.assertTextContains(actualMessage, expectedMessage,
                "Error message does not contain: " + expectedMessage);
            logger.info("Error message verification PASSED");
        } catch (AssertionError e) {
            logger.error("Error message verification FAILED", e);
            throw e;
        }
    }

    /**
     * Step: Welcome message should contain {string}
     * Verifies that welcome message contains the specified text
     */
    @Then("Welcome message should contain {string}")
    public void verifyWelcomeMessage(String expectedText) {
        ReportingUtil.step("Verify welcome message contains: " + expectedText);
        logger.info("Verifying welcome message contains: " + expectedText);

        try {
            String actualMessage = loginPage.getWelcomeMessage();
            logger.info("Actual welcome message: " + actualMessage);
            AssertionUtil.assertTextContains(actualMessage, expectedText,
                "Welcome message does not contain: " + expectedText);
            logger.info("Welcome message verification PASSED");
        } catch (AssertionError e) {
            logger.error("Welcome message verification FAILED", e);
            throw e;
        }
    }

    @And("the user clicks on the Logout button")
    public void theUserClicksOnTheLogoutButton() {
        ReportingUtil.step("User clicks on Logout button");
        logger.info("Clicking Logout button");

        try {
            homePage.clickLogoutButton();
            logger.info("Logout button clicked successfully");
        } catch (Exception e) {
            logger.error("Failed to click Logout button", e);
            throw new RuntimeException("Failed to click Logout button: " + e.getMessage(), e);
        }
    }

    // Note: Avoid duplicate step definitions for @And variants — reuse the primary Given/When/Then methods above.
}

