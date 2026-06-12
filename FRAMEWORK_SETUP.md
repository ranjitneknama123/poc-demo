# Test Automation Framework Setup Guide

## Framework Overview

This is a production-ready test automation framework built with Java, Playwright, and Cucumber. It follows industry best practices with:

- **Page Object Model (POM)** - Encapsulates page elements and actions
- **Singleton Pattern** - Manages browser lifecycle efficiently
- **BDD (Behavioral Driven Development)** - Human-readable test specifications using Gherkin
- **Allure Reporting** - Beautiful HTML test reports with screenshots
- **Comprehensive Utilities** - Wait handling, configuration, assertions, and UI operations
- **Logging** - SLF4J integrated for detailed execution logs
- **Maven Build** - Fully configured with plugins for testing and reporting

## Quick Start (5 Minutes)

### 1. Prerequisites
- Java 17+
- Maven 3.6+
- Git

### 2. Initialize Playwright Browsers
```bash
mvn exec:java -Dexec.mainClass="com.microsoft.playwright.CLI" -Dexec.args="install"
```

### 3. Run Tests
```bash
mvn test
```

### 4. View Reports
```bash
allure serve target/allure-results
```

## Project Structure

```
src/test/java/org/example/
├── context/
│   ├── BrowserManager.java           # Singleton browser management
│   └── BrowserContext.java           # (deprecated, use BrowserManager)
│
├── pages/
│   ├── BasePage.java                 # Base class for all page objects
│   ├── LoginPage.java                # Example: Login page
│   └── HomePage.java                 # Example: Home page
│
├── stepdefinitions/
│   └── LoginStepDefinitions.java     # Cucumber step implementations
│
├── hooks/
│   └── TestHooks.java                # Before/After lifecycle hooks
│
├── utils/
│   ├── ConfigUtil.java               # Properties configuration
│   ├── WaitUtil.java                 # Explicit waits
│   ├── ReportingUtil.java            # Allure reporting integration
│   ├── UIUtil.java                   # UI operations (click, fill, etc.)
│   └── AssertionUtil.java            # Custom assertions
│
├── TestRunner.java                   # Cucumber test runner
│
└── resources/
    ├── config.properties             # Application configuration
    ├── allure.properties             # Allure reporting config
    └── features/
        └── login.feature             # Gherkin feature files
```

##Core Components

### BrowserManager (Singleton Pattern)
Manages Playwright browser lifecycle:
```java
BrowserManager manager = BrowserManager.getInstance();
manager.initializeBrowser();
Page page = manager.getPage();
manager.closeBrowser();
```

### BasePage (Page Object Model)
All page objects extend BasePage to access common methods:
- `click(selector)` - Click element
- `fillText(selector, text)` - Fill input
- `getText(selector)` - Get element text
- `isElementVisible(selector)` - Check visibility
- `takeScreenshot(filename)` - Capture screen
- `waitForElementVisible(selector)` - Explicit wait

### Page Objects
Example: LoginPage extends BasePage
```java
public class LoginPage extends BasePage {
    private static final String USERNAME_FIELD = "input[name='username']";
    
    public void enterUsername(String username) {
        fillText(USERNAME_FIELD, username);
    }
}
```

### Step Definitions
Map Gherkin steps to Java code:
```java
@Given("User navigates to login page")
public void userNavigatesToLoginPage() {
    loginPage.navigateTo(ConfigUtil.getBaseURL());
}

@When("User enters username {string}")
public void userEntersUsername(String username) {
    loginPage.enterUsername(username);
}

@Then("Login should be successful")
public void verifyLoginSuccessful() {
    Assert.assertTrue("Login failed", loginPage.isLoginSuccessful());
}
```

### TestHooks
Lifecycle management for each scenario:
```java
@Before
public void beforeScenario(Scenario scenario) {
    // Initialize browser before test
    BrowserManager.getInstance().initializeBrowser();
}

@After
public void afterScenario(Scenario scenario) {
    // Take screenshot on failure, cleanup
    if (scenario.isFailed()) {
        ReportingUtil.attachScreenshot(...);
    }
    BrowserManager.getInstance().closeBrowser();
}
```

## Configuration

### config.properties
Located in `src/test/resources/`:

```properties
# Application Configuration
base.url=https://example.com

# Browser Settings
browser.type=chromium              # chromium, firefox, webkit
headless.mode=true                 # true or false

# Screenshot & Video
screenshot.on.failure=true
video.recording=false

# Timeouts (seconds)
implicit.wait=10
explicit.wait=30

# Reports
report.type=allure
report.path=target/allure-results

# Logging
log.level=INFO
```

## Writing Tests

### 1. Create Feature File
`src/test/resources/features/myfeature.feature`:
```gherkin
Feature: User Login

  Scenario: Login with valid credentials
    Given User navigates to login page
    When User enters username "john@example.com"
    And User enters password "password123"
    And User clicks login button
    Then Login should be successful
    And Home page should be loaded
```

### 2. Create Page Object
`src/test/java/org/example/pages/MyPage.java`:
```java
public class MyPage extends BasePage {
    private static final String ELEMENT_LOCATOR = "selector";
    
    public void myAction() {
        logger.info("Performing my action");
        click(ELEMENT_LOCATOR);
    }
    
    public boolean verifyElement() {
        return isElementVisible(ELEMENT_LOCATOR);
    }
}
```

### 3. Create Step Definitions
`src/test/java/org/example/stepdefinitions/MyStepDefinitions.java`:
```java
public class MyStepDefinitions {
    private MyPage myPage = new MyPage();
    
    @Given("some precondition")
    public void precondition() {
        ReportingUtil.step("Setting up precondition");
        myPage.setUp();
    }
    
    @When("user performs action")
    public void action() {
        ReportingUtil.step("User performs action");
        myPage.myAction();
    }
    
    @Then("verify outcome")
    public void verification() {
        ReportingUtil.step("Verifying outcome");
        Assert.assertTrue("Verification failed", myPage.verifyElement());
    }
}
```

## Running Tests

### All Tests
```bash
mvn test
```

### Specific Feature
```bash
mvn test -Dcucumber.features="src/test/resources/features/login.feature"
```

### With Tags
```bash
mvn test -Dcucumber.options="--tags @smoke"
```

### Headless Mode (default)
Tests run in headless mode (no visible browser). Headless mode is configured in `config.properties`.

### Headed Mode
Edit `config.properties`:
```properties
headless.mode=false
```

### Dry Run (check syntax)
```bash
mvn test -Dcucumber.options="--dryRun"
```

## Reporting

### Cucumber HTML Report
```bash
mvn site
# View: target/site/cucumber.html
```

### Allure Report
```bash
mvn test
allure serve target/allure-results
```

### Report Features
- Screenshots on test failure
- Step-by-step execution logs
- Execution timeline
- Test statistics
- Failure analysis

## Utilities

### WaitUtil - Explicit Waits
```java
WaitUtil wait = new WaitUtil(page);
wait.waitForElementVisible(selector);      // Wait for element to appear
wait.waitForElementClickable(selector);    // Wait for element to be clickable
wait.waitForElementHidden(selector);       // Wait for element to disappear
wait.waitForNavigation();                  // Wait for page load
wait.wait(2000);                           // Thread sleep in milliseconds
wait.waitForURL(urlPattern);               // Wait for URL to match
```

### ConfigUtil - Configuration Management
```java
String baseUrl = ConfigUtil.getBaseURL();
boolean headless = ConfigUtil.isHeadless();
int timeout = ConfigUtil.getImplicitWait();
String browserType = ConfigUtil.getBrowserType();
```

### ReportingUtil - Allure Integration
```java
ReportingUtil.step("Step description");              // Log step
ReportingUtil.attachScreenshot(page, "name");        // Attach screenshot
ReportingUtil.attachText(text, "attachment-name");   // Attach text
ReportingUtil.attachHTML(html, "attachment-name");   // Attach HTML
ReportingUtil.setDescription("Test description");    // Set test description
```

### UIUtil - UI Operations
```java
UIUtil ui = new UIUtil();
ui.clearField(selector);                   // Clear input field
ui.doubleClick(selector);                  // Double click
ui.rightClick(selector);                   // Right click
ui.hover(selector);                        // Hover over element
ui.checkCheckbox(selector);                // Check checkbox
ui.selectOption(selector, value);          // Select dropdown option
ui.getInnerText(selector);                 // Get element text
ui.isElementEnabled(selector);             // Check if enabled
```

### AssertionUtil - Custom Assertions
```java
AssertionUtil.assertTrue(condition, "message");
AssertionUtil.assertFalse(condition, "message");
AssertionUtil.assertEquals(actual, expected, "message");
AssertionUtil.assertTextContains(text, expected, "message");
AssertionUtil.assertNotNull(object, "message");
```

## Selectors

Playwright supports multiple selector strategies:

```java
// CSS Selector
String cssSelector = "input[name='username']";

// XPath
String xpath = "//button[contains(text(), 'Login')]";

// Text
String text = "text=Login";

// Attribute
String attr = "[placeholder='Enter username']";

// Combination
String combined = "button.login-btn";
```

## Best Practices

1. **Use Explicit Waits** - Always use `waitForElementVisible()` instead of Thread.sleep()
2. **Page Object Model** - Keep all selectors in page classes, not step definitions
3. **DRY Principle** - Reuse common methods from BasePage
4. **Logging** - Use logger at each step for debugging
5. **Meaningful Names** - Use descriptive methods and variable names
6. **One Assertion Per Scenario** - Keep assertions focused
7. **Configuration** - Use ConfigUtil for all settings
8. **Error Handling** - Provide meaningful error messages
9. **Reporting** - Use ReportingUtil to document test execution
10. **Version Control** - Keep feature files in sync with code

## Handling Errors

### Common Issues

**Issue: Browser not installed**
```bash
mvn exec:java -Dexec.mainClass="com.microsoft.playwright.CLI" -Dexec.args="install"
```

**Issue: Element not found**
- Verify CSS selector syntax
- Check if element is visible on page
- Use browser DevTools to inspect
- Add explicit waits

**Issue: Timeout errors**
Increase timeout in config.properties:
```properties
explicit.wait=60
```

**Issue: StaleElementReferenceException**
- Don't store element references
- Always locate fresh elements
- Use new Page.LocatorWaitForOptions for waits

## Examples

### Login Test
See `src/test/resources/features/login.feature` and `src/test/java/org/example/stepdefinitions/LoginStepDefinitions.java`

### Create New Test
1. Create feature file in `src/test/resources/features/`
2. Create page object in `src/test/java/org/example/pages/`
3. Create step definitions in `src/test/java/org/example/stepdefinitions/`
4. Run: `mvn test`

## Debugging

### Enable Debug Logging
Edit `config.properties`:
```properties
log.level=DEBUG
```

### Run with Browser Visible
Edit `config.properties`:
```properties
headless.mode=false
```

### Screenshots
Screenshots are automatically captured on failure and saved to `target/screenshots/`

### Browser DevTools
```java
// Launch with DevTools (headed mode)
// Use Ctrl+Shift+I in browser window
```

## CI/CD Integration

### Jenkins Example
```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn clean test'
            }
        }
        stage('Report') {
            steps {
                allure([
                    includeProperties: false,
                    jdk: '',
                    results: [[path: 'target/allure-results']]
                ])
            }
        }
    }
}
```

### GitHub Actions Example
```yaml
name: Tests
on: [push]
jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - uses: actions/setup-java@v2
        with:
          java-version: '17'
      - run: mvn test
```

## Troubleshooting

| Issue | Solution |
|-------|----------|
| Tests time out | Increase explicit.wait in config.properties |
| Screenshots missing | Check target/screenshots directory permissions |
| Allure not showing | Run `allure serve target/allure-results` after tests |
| Browser hangs | Set headless.mode=true in config.properties |
| Memory issues | Increase Maven heap: `export MAVEN_OPTS="-Xmx1024m"` |

## Further Learning

- [Playwright Documentation](https://playwright.dev/java/)
- [Cucumber Documentation](https://cucumber.io/docs/cucumber/)
- [Allure Reporting](https://docs.qameta.io/allure/)
- [Page Object Model](https://www.selenium.dev/documentation/test_practices/encouraged/page_object_models/)

## Support & Contribution

For issues or enhancements:
1. Check existing documentation
2. Review example tests
3. Check framework logs in target/
4. Verify configuration in config.properties

---

**Framework Version**: 1.0
**Last Updated**: June 2026
**Java Version**: 17+
**Playwright Version**: 1.40.0
**Cucumber Version**: 7.14.0

