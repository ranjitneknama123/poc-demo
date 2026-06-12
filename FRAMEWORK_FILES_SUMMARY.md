# Framework Files Summary

## Framework Architecture Overview

Complete test automation framework built with Java, Playwright, and Cucumber with industry-standard POM pattern.

---

## Core Framework Components

### 1. Browser Management

**File**: `src/test/java/org/example/context/BrowserManager.java`
- **Purpose**: Singleton instance to manage Playwright browser lifecycle
- **Key Methods**:
  - `getInstance()` - Get singleton instance
  - `initializeBrowser()` - Start browser in headless mode
  - `initializeBrowserHeaded()` - Start browser in headed mode (visible)
  - `getPage()` - Get current page instance
  - `closeBrowser()` - Clean shutdown
  - `resetInstance()` - Reset for next test

---

### 2. Page Object Model (BasePage)

**File**: `src/test/java/org/example/pages/BasePage.java`
- **Purpose**: Abstract base class for all page objects
- **Key Methods**:
  - `navigateTo(url)` - Navigate to URL
  - `click(selector)` - Click element
  - `fillText(selector, text)` - Fill input field
  - `getText(selector)` - Get element text
  - `isElementVisible(selector)` - Check visibility
  - `waitForElementVisible(selector)` - Explicit wait
  - `getAttribute(selector, attribute)` - Get attribute value
  - `takeScreenshot(filename)` - Capture screenshot
  - `scrollToElement(selector)` - Scroll to view

**Usage**: All page objects must extend BasePage

---

### 3. Example Page Objects

**Files**: 
- `src/test/java/org/example/pages/LoginPage.java`
- `src/test/java/org/example/pages/HomePage.java`

**LoginPage Methods**:
- `enterUsername(username)`
- `enterPassword(password)`
- `clickLoginButton()`
- `login(username, password)` - Complete login flow
- `isErrorMessageDisplayed()`
- `getErrorMessage()`
- `isLoginSuccessful()`
- `getWelcomeMessage()`

**HomePage Methods**:
- `isHomePageLoaded()`
- `getDashboardHeading()`
- `isUserProfileVisible()`
- `logout()`
- `getWelcomeText()`

---

### 4. Utilities

#### WaitUtil
**File**: `src/test/java/org/example/utils/WaitUtil.java`
- **Purpose**: Handle explicit waits and synchronization
- **Key Methods**:
  - `waitForElementVisible(selector)` - Wait for element visibility
  - `waitForElementClickable(selector)` - Wait for element to be clickable
  - `waitForElementHidden(selector)` - Wait for element to disappear
  - `waitForNavigation()` - Wait for page load
  - `waitForURL(urlPattern)` - Wait for URL match
  - `wait(milliseconds)` - Thread sleep

---

#### ConfigUtil
**File**: `src/test/java/org/example/utils/ConfigUtil.java`
- **Purpose**: Centralized configuration management
- **Key Methods**:
  - `getProperty(key)` - Get property value
  - `getBaseURL()` - Application URL
  - `getBrowserType()` - Browser type (chromium, firefox, webkit)
  - `isHeadless()` - Headless mode flag
  - `isScreenshotOnFailure()` - Screenshot on failure flag
  - `isVideoRecording()` - Video recording flag
  - `getImplicitWait()` - Timeout in seconds

---

#### ReportingUtil
**File**: `src/test/java/org/example/utils/ReportingUtil.java`
- **Purpose**: Allure reporting integration
- **Key Methods**:
  - `attachScreenshot(page, name)` - Attach screenshot to report
  - `attachText(text, name)` - Attach text content
  - `attachHTML(html, name)` - Attach HTML content
  - `step(description)` - Log step execution
  - `saveScreenshot(page, name)` - Save screenshot to disk
  - `setDescription(description)` - Set test description

---

#### UIUtil
**File**: `src/test/java/org/example/utils/UIUtil.java`
- **Purpose**: Common UI operations
- **Key Methods**:
  - `clearField(selector)` - Clear input
  - `doubleClick(selector)` - Double click
  - `rightClick(selector)` - Right click
  - `hover(selector)` - Hover over element
  - `checkCheckbox(selector)` - Check checkbox
  - `uncheckCheckbox(selector)` - Uncheck checkbox
  - `selectOption(selector, value)` - Select dropdown
  - `getInnerText(selector)` - Get element text
  - `isElementEnabled(selector)` - Check if enabled
  - `refreshPage()` - Refresh browser
  - `goBack()` / `goForward()` - Navigate history

---

#### AssertionUtil
**File**: `src/test/java/org/example/utils/AssertionUtil.java`
- **Purpose**: Custom assertion methods
- **Key Methods**:
  - `assertTrue(condition, message)` - Assert true
  - `assertFalse(condition, message)` - Assert false
  - `assertEquals(actual, expected, message)` - Assert equals
  - `assertNotEquals(actual, expected, message)` - Assert not equals
  - `assertTextContains(actual, expected, message)` - Assert text contains
  - `assertNotNull(object, message)` - Assert not null
  - `fail(message)` - Fail test with message

---

### 5. Cucumber Integration

#### Hooks
**File**: `src/test/java/org/example/hooks/TestHooks.java`
- **@Before**: Execute before each scenario
  - Initialize browser based on configuration
  - Set up test context
- **@After**: Execute after each scenario
  - Capture screenshot on failure
  - Close browser
  - Cleanup resources

---

#### Step Definitions
**File**: `src/test/java/org/example/stepdefinitions/LoginStepDefinitions.java`
- **Given Steps**:
  - Navigate to login page
- **When Steps**:
  - Enter username
  - Enter password
  - Click login button
  - Perform complete login
- **Then Steps**:
  - Verify login success
  - Verify error messages
  - Verify home page loaded

---

#### Test Runner
**File**: `src/test/java/org/example/TestRunner.java`
- **Purpose**: Configure and run Cucumber tests
- **Configuration**:
  - Features path: `src/test/resources/features`
  - Glue path: `org.example.stepdefinitions`, `org.example.hooks`
  - Plugins: HTML, JSON, Allure reports
  - Tags: Configurable from command line

---

### 6. Feature Files (BDD Tests)

**File**: `src/test/resources/features/login.feature`
- **Scenario 1**: Successful login with valid credentials
- **Scenario 2**: Unsuccessful login with invalid credentials
- **Scenario 3**: Login with empty username
- **Scenario 4**: Login with empty password

---

### 7. Configuration Files

#### Application Configuration
**File**: `src/test/resources/config.properties`
```properties
base.url=https://example.com
browser.type=chromium
headless.mode=true
screenshot.on.failure=true
video.recording=false
implicit.wait=10
explicit.wait=30
```

---

#### Allure Configuration
**File**: `src/test/resources/allure.properties`
```properties
allure.results.directory=target/allure-results
```

---

### 8. Build Configuration

**File**: `pom.xml`
- **Dependencies**:
  - Selenium Zoo: Cucumber Java, JUnit (7.14.0)
  - Playwright (1.40.0)
  - Allure (2.25.0)
  - SLF4J Logging (2.0.11)
  - JSON (20240303)

- **Plugins**:
  - Maven Compiler Plugin (Java 17)
  - Maven Surefire Plugin (Test Runner)
  - Allure Maven Plugin (Report Generation)

- **Capabilities**:
  - AspectJ Weaver for Allure integration
  - Parallel test execution ready
  - CI/CD compatible

---

### 9. Documentation

#### README.md
- Framework overview
- Quick start guide
- Installation and setup
- Configuration details
- Running tests
- Test creation guide
- Troubleshooting

---

#### FRAMEWORK_SETUP.md
- Comprehensive setup guide
- Detailed component explanation
- Code examples
- Best practices
- Debugging techniques
- CI/CD integration
- Support resources

---

#### Framework Files Summary (This File)
- Overview of all framework files
- Purpose and key methods
- Usage examples
- Quick reference

---

## Folder Structure Created

```
src/test/
├── java/org/example/
│   ├── context/
│   │   ├── BrowserManager.java         [NEW]
│   │   └── BrowserContext.java         [DEPRECATED]
│   │
│   ├── pages/
│   │   ├── BasePage.java               [NEW]
│   │   ├── LoginPage.java              [NEW]
│   │   └── HomePage.java               [NEW]
│   │
│   ├── stepdefinitions/
│   │   └── LoginStepDefinitions.java   [NEW]
│   │
│   ├── hooks/
│   │   └── TestHooks.java              [NEW]
│   │
│   ├── utils/
│   │   ├── ConfigUtil.java             [NEW]
│   │   ├── WaitUtil.java               [NEW]
│   │   ├── ReportingUtil.java          [NEW]
│   │   ├── UIUtil.java                 [NEW]
│   │   └── AssertionUtil.java          [NEW]
│   │
│   └── TestRunner.java                 [NEW]
│
└── resources/
    ├── config.properties               [NEW]
    ├── allure.properties               [NEW]
    └── features/
        └── login.feature               [NEW]
```

---

## Key Technologies

| Technology | Version | Purpose |
|-----------|---------|---------|
| Java | 17+ | Programming language |
| Playwright | 1.40.0 | Browser automation |
| Cucumber | 7.14.0 | BDD framework |
| JUnit | 4.13.2 | Test runner |
| Allure | 2.25.0 | Reporting |
| SLF4J | 2.0.11 | Logging |
| Maven | 3.6+ | Build tool |

---

## Running Tests

### Basic Execution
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

### View Reports
```bash
allure serve target/allure-results
```

---

## Extending the Framework

### Add New Page Object
1. Create class in `src/test/java/org/example/pages/`
2. Extend `BasePage`
3. Define element locators as private constants
4. Implement page actions as public methods

### Add New Test Scenario
1. Create `.feature` file in `src/test/resources/features/`
2. Write Gherkin syntax
3. Create step definitions in `src/test/java/org/example/stepdefinitions/`
4. Run `mvn test`

### Add New Utility
1. Create class in `src/test/java/org/example/utils/`
2. Make methods static for easy access
3. Add logging for debugging
4. Update documentation

---

## Maintenance

### Update Dependencies
```bash
mvn versions:display-dependency-updates
mvn versions:use-latest-versions
```

### Clean Build
```bash
mvn clean install
```

### Generate Reports
```bash
mvn clean test allure:report allure:serve
```

---

## Quick Reference

### Common Operations
```java
// Navigate
page.navigateTo("https://example.com");

// Wait
page.waitForElementVisible("input[name='username']");

// Fill
page.fillText("input[name='username']", "user@example.com");

// Click
page.click("button[type='submit']");

// Assertion
Assert.assertTrue("Login failed", page.isLoginSuccessful());

// Report
ReportingUtil.step("User logged in successfully");
ReportingUtil.attachScreenshot(page, "login_success");
```

---

## Support

- **Documentation**: See README.md and FRAMEWORK_SETUP.md
- **Examples**: Check LoginPage.java and login.feature
- **Logs**: target/ directory and console output
- **Reports**: target/allure-results/

---

**Created**: June 2026
**Framework Version**: 1.0
**Status**: Production Ready


