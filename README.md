# Playwright Cucumber Test Automation Framework

## Overview

A comprehensive test automation framework built with Java, Playwright, and Cucumber. This framework follows best practices with Page Object Model (POM), utilities, and integrated reporting.

## Framework Structure

```
src/
├── test/
│   ├── java/
│   │   └── org/example/
│   │       ├── context/
│   │       │   └── BrowserContext.java        # Browser instance management
│   │       ├── pages/
│   │       │   ├── BasePage.java              # Base class for all pages
│   │       │   ├── LoginPage.java             # Login page object
│   │       │   └── HomePage.java              # Home page object
│   │       ├── stepdefinitions/
│   │       │   └── LoginStepDefinitions.java  # Step definitions
│   │       ├── hooks/
│   │       │   └── TestHooks.java             # Before/After hooks
│   │       ├── utils/
│   │       │   ├── WaitUtil.java              # Wait utilities
│   │       │   ├── ConfigUtil.java            # Configuration management
│   │       │   └── ReportingUtil.java         # Reporting utilities
│   │       └── TestRunner.java                # Cucumber test runner
│   └── resources/
│       ├── config.properties                   # Configuration file
│       ├── allure.properties                   # Allure configuration
│       └── features/
│           └── login.feature                   # Feature files
```

## Key Components

### 1. **BrowserContext** (Singleton Pattern)
Manages Playwright browser instances with methods for:
- Initializing browser (headless and headed modes)
- Managing browser contexts and pages
- Closing browser and cleanup

### 2. **BasePage** (Page Object Model)
Base class providing common web element interactions:
- Click, fill text, get text
- Wait for elements (visible, clickable, hidden)
- Take screenshots
- Navigate and handle URLs
- Element visibility and attribute checks

### 3. **Page Objects** (LoginPage, HomePage)
Example implementations demonstrating:
- Element locator definitions
- Business logic methods
- Page-specific actions

### 4. **WaitUtil** (Explicit Waits)
Handles element synchronization:
- Wait for visible/clickable/hidden
- Wait for navigation
- Custom waits and URL matching

### 5. **ConfigUtil** (Configuration Management)
Centralized property management:
- Load from config.properties
- Browser type, headless mode
- Screenshot on failure settings
- Timeout configurations

### 6. **ReportingUtil** (Allure Integration)
Allure reporting features:
- Attach screenshots
- Attach text/HTML content
- Step descriptions
- Test severity and descriptions

### 7. **TestHooks** (Cucumber Hooks)
Lifecycle management:
- @Before: Initialize browser before each scenario
- @After: Cleanup and take failure screenshots after each scenario

### 8. **TestRunner** (Cucumber Runner)
Configures and runs Cucumber tests with:
- Feature file path
- Glue path (step definitions and hooks)
- Reporting plugins (HTML, JSON, Allure)

## Installation & Setup

### Prerequisites
- Java 17+
- Maven 3.6+
- Git

### Steps

1. **Clone or navigate to the project**
   ```bash
   cd java-playwright-cucumber
   ```

2. **Install Playwright browsers**
   ```bash
   mvn exec:java -Dexec.mainClass="com.microsoft.playwright.CLI" -Dexec.args="install"
   ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

## Configuration

Edit `src/test/resources/config.properties`:

```properties
# Application URL
base.url=https://example.com

# Browser Settings
browser.type=chromium          # chromium, firefox, webkit
headless.mode=true             # true for headless, false for headed

# Screenshots
screenshot.on.failure=true     # Capture on test failure

# Video Recording
video.recording=false          # Record test execution

# Timeouts (seconds)
implicit.wait=10
explicit.wait=30
```

## Running Tests

### Run all tests
```bash
mvn test
```

### Run specific feature
```bash
mvn test -Dcucumber.features="src/test/resources/features/login.feature"
```

### Run with specific tags
```bash
mvn test -Dcucumber.options="--tags @smoke"
```

### Run in headed mode
Update `config.properties`: `headless.mode=false`

## Viewing Reports

### Cucumber HTML Report
```bash
mvn site
# View: target/site/index.html
```

### Allure Report
```bash
allure serve target/allure-results
```

Note: Install Allure first: [Allure Installation Guide](https://docs.qameta.io/allure/)

## Creating New Tests

### 1. Create Feature File
Create `.feature` file in `src/test/resources/features/`:

```gherkin
Feature: New Feature Name

  Scenario: Scenario description
    Given precondition step
    When action step
    Then verification step
```

### 2. Create Page Object
```java
public class MyPage extends BasePage {
    private static final String ELEMENT_LOCATOR = "selector";
    
    public void myAction() {
        click(ELEMENT_LOCATOR);
    }
    
    public boolean verifyElement() {
        return isElementVisible(ELEMENT_LOCATOR);
    }
}
```

### 3. Create Step Definitions
```java
@Given("Step description")
public void stepName() {
    ReportingUtil.step("Step description");
    // Implementation
}
```

## Best Practices

1. **Use Explicit Waits**: Always use `waitForElementVisible()` instead of Thread.sleep()
2. **Page Object Model**: Keep all selectors in page classes
3. **Logging**: Use logger for debugging
4. **Screenshots**: Automatically captured on failure
5. **DRY Principle**: Create reusable methods in BasePage
6. **Configuration**: Use ConfigUtil for all settings
7. **Reporting**: Use ReportingUtil for test documentation

## Selector Strategy

Supported selector types in Playwright:
- CSS selectors: `input[name='username']`
- XPath: `//button[contains(text(), 'Login')]`
- Text: `text=Login`
- Attribute: `[placeholder="Enter username"]`

## Troubleshooting

### Browsers not installing
```bash
mvn exec:java -Dexec.mainClass="com.microsoft.playwright.CLI" -Dexec.args="install"
```

### Test timeouts
Increase timeout in `config.properties`:
```properties
explicit.wait=60
```

### Screenshots not saving
Ensure `target/screenshots/` directory exists or is created automatically.

### Allure report not generating
```bash
mvn clean
mvn test
allure serve target/allure-results
```

## Dependencies

| Dependency | Version | Purpose |
|-----------|---------|---------|
| Cucumber | 7.14.0 | BDD Framework |
| Playwright | 1.40.0 | Browser Automation |
| JUnit | 4.13.2 | Test Framework |
| Allure | 2.25.0 | Reporting |
| SLF4J | 2.0.11 | Logging |

## Contributing

1. Create feature files for new functionality
2. Follow existing page object/step definition patterns
3. Add comprehensive logging and reporting
4. Test in both headless and headed modes
5. Maintain backward compatibility

## Support

For issues or enhancements:
1. Check existing documentation
2. Review example tests in `login.feature`
3. Check Playwright documentation: https://playwright.dev/
4. Check Cucumber documentation: https://cucumber.io/

## License

This framework is provided as-is for testing purposes.

