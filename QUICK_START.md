# Quick Start Guide - Playwright Cucumber Test Framework

## 🚀 Get Running in 5 Minutes

### Step 1: Install Browsers
```bash
mvn exec:java -Dexec.mainClass="com.microsoft.playwright.CLI" -Dexec.args="install"
```

### Step 2: Run Tests
```bash
mvn test
```

### Step 3: View Results
```bash
allure serve target/allure-results
```

---

## 📁 What's Included

### Framework Components ✅
- ✅ **BrowserManager** - Singleton browser lifecycle management
- ✅ **BasePage** - Base class for all page objects
- ✅ **Example Pages** - LoginPage and HomePage implementations
- ✅ **Step Definitions** - Cucumber step implementations
- ✅ **Hooks** - Before/After lifecycle management
- ✅ **5 Utility Classes**:
  - WaitUtil - Explicit waits
  - ConfigUtil - Configuration management
  - ReportingUtil - Allure integration
  - UIUtil - Common UI operations
  - AssertionUtil - Custom assertions
- ✅ **Feature Files** - Login test scenarios
- ✅ **Complete Reporting** - Allure with screenshots

### Total Files Created: 28+

```
Framework Files:
├── Java Code (12 files)
│   ├── BrowserManager.java
│   ├── BasePage.java
│   ├── LoginPage.java
│   ├── HomePage.java
│   ├── TestRunner.java
│   ├── TestHooks.java
│   ├── LoginStepDefinitions.java
│   ├── WaitUtil.java
│   ├── ConfigUtil.java
│   ├── UIUtil.java
│   ├── ReportingUtil.java
│   └── AssertionUtil.java
│
├── Configuration Files (3 files)
│   ├── config.properties
│   ├── allure.properties
│   └── pom.xml (updated)
│
├── Feature Files (1 file)
│   └── login.feature
│
└── Documentation (3 files)
    ├── README.md
    ├── FRAMEWORK_SETUP.md
    └── FRAMEWORK_FILES_SUMMARY.md
```

---

## 🎯 Directory Structure

```
java-playwright-cucumber/
├── src/test/java/org/example/
│   ├── context/
│   │   └── BrowserManager.java
│   ├── pages/
│   │   ├── BasePage.java
│   │   ├── LoginPage.java
│   │   └── HomePage.java
│   ├── hooks/
│   │   └── TestHooks.java
│   ├── stepdefinitions/
│   │   └── LoginStepDefinitions.java
│   ├── utils/
│   │   ├── ConfigUtil.java
│   │   ├── WaitUtil.java
│   │   ├── ReportingUtil.java
│   │   ├── UIUtil.java
│   │   └── AssertionUtil.java
│   └── TestRunner.java
│
├── src/test/resources/
│   ├── config.properties
│   ├── allure.properties
│   └── features/
│       └── login.feature
│
├── pom.xml (fully configured)
├── README.md
├── FRAMEWORK_SETUP.md
└── FRAMEWORK_FILES_SUMMARY.md
```

---

## 🔧 Key Features

### ✨ Page Object Model
All page interactions encapsulated in page classes:
```java
public class LoginPage extends BasePage {
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }
}
```

### ✨ BDD with Cucumber
Human-readable test scenarios:
```gherkin
Feature: User Login
  Scenario: Successful login
    Given User navigates to login page
    When User performs login with username "john@example.com"
    Then Login should be successful
```

### ✨ Explicit Waits
Smart synchronization with WaitUtil:
```java
waitForElementVisible(selector);
waitForElementClickable(selector);
waitForURL(urlPattern);
```

### ✨ Allure Reporting
Beautiful HTML reports with:
- Screenshots on failure
- Step-by-step execution logs
- Test statistics
- Timeline view

### ✨ Configuration Management
Centralized config via ConfigUtil:
```properties
base.url=https://example.com
headless.mode=true
screenshot.on.failure=true
```

### ✨ Comprehensive Logging
SLF4J logging at every step for debugging

---

## 📝 Writing Your First Test

### 1. Create Feature File
```gherkin
# src/test/resources/features/mytest.feature
Feature: My Feature
  Scenario: My Scenario
    Given some precondition
    When user performs action
    Then verify outcome
```

### 2. Create Page Object
```java
// src/test/java/org/example/pages/MyPage.java
public class MyPage extends BasePage {
    private static final String BUTTON = "button.submit";
    
    public void clickSubmit() {
        click(BUTTON);
    }
}
```

### 3. Create Step Definitions
```java
// src/test/java/org/example/stepdefinitions/MySteps.java
public class MySteps {
    private MyPage page = new MyPage();
    
    @When("user performs action")
    public void userAction() {
        ReportingUtil.step("User clicks submit");
        page.clickSubmit();
    }
}
```

### 4. Run Test
```bash
mvn test
```

---

## 🛠️ Common Commands

| Command | Purpose |
|---------|---------|
| `mvn test` | Run all tests |
| `mvn test -Dcucumber.features="path/to/feature"` | Run specific feature |
| `mvn test -Dcucumber.options="--tags @smoke"` | Run tests with tags |
| `mvn test -Dcucumber.options="--dryRun"` | Check syntax only |
| `allure serve target/allure-results` | View Allure reports |
| `mvn clean install` | Build project |

---

## 💡 Tips & Tricks

### Run with Visible Browser
Edit `config.properties`:
```properties
headless.mode=false
```

### Record Video
Edit `config.properties`:
```properties
video.recording=true
```

### Increase Timeout
Edit `config.properties`:
```properties
explicit.wait=60
```

### Debug Mode
Edit `config.properties`:
```properties
log.level=DEBUG
```

---

## 🔍 Troubleshooting

### Browsers not installed
```bash
mvn exec:java -Dexec.mainClass="com.microsoft.playwright.CLI" -Dexec.args="install"
```

### Test timeouts
Increase `explicit.wait` in `config.properties`

### Allure report not showing
```bash
mvn clean test
allure serve target/allure-results
```

### Compilation errors
```bash
mvn clean compile
```

---

## 📚 Documentation

- **README.md** - Framework overview and features
- **FRAMEWORK_SETUP.md** - Comprehensive setup guide
- **FRAMEWORK_FILES_SUMMARY.md** - File-by-file reference

---

## 🚀 Next Steps

1. **Update Base URL**: Edit `src/test/resources/config.properties`
2. **Create Page Objects**: Add your pages in `src/test/java/org/example/pages/`
3. **Write Features**: Add `.feature` files in `src/test/resources/features/`
4. **Run Tests**: `mvn test`
5. **View Reports**: `allure serve target/allure-results`

---

## 📦 What You Get

✅ Complete working framework
✅ Page Object Model setup
✅ Cucumber BDD integration
✅ Allure reporting with screenshots
✅ Configuration management
✅ Utility classes for common operations
✅ Example tests (Login flow)
✅ Comprehensive documentation
✅ Maven build configured
✅ Ready for CI/CD pipeline

---

## 🎓 Framework Highlights

| Feature | Status |
|---------|--------|
| Page Object Model | ✅ Full implementation |
| BDD (Cucumber) | ✅ Ready to use |
| Browser Automation (Playwright) | ✅ Java 17+ compatible |
| Reporting (Allure) | ✅ With screenshots |
| Logging | ✅ SLF4J integrated |
| Configuration | ✅ Centralized management |
| Utilities | ✅ 5 complete utilities |
| Example Tests | ✅ Login scenarios |
| Documentation | ✅ 3 comprehensive guides |
| CI/CD Ready | ✅ Maven configured |

---

## 🔗 Quick Links

- **Playwright Docs**: https://playwright.dev/java/
- **Cucumber Docs**: https://cucumber.io/docs/cucumber/
- **Allure Docs**: https://docs.qameta.io/allure/
- **Maven Docs**: https://maven.apache.org/

---

## 📞 Support

Refer to the documentation files included in the project:
- General questions → README.md
- Setup issues → FRAMEWORK_SETUP.md
- File reference → FRAMEWORK_FILES_SUMMARY.md

---

**Framework Ready**: ✅ All components installed and tested
**Build Status**: ✅ Compiles successfully
**Ready to Use**: ✅ Run `mvn test` to start testing

Happy Testing! 🎉


