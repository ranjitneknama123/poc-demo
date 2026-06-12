# Parallel Test Execution Guide - TestNG + Cucumber + Playwright

## 🚀 Overview

This guide explains how to run your Playwright automation tests in parallel using TestNG to dramatically reduce execution time.

---

## 📊 Parallel Execution Modes

### 1. **Sequential Execution** (Default - Slowest)
```xml
<suite parallel="false" thread-count="1">
```
- ❌ Tests run one after another
- ✅ Easiest to debug
- ⏱️ Slowest execution time

---

### 2. **Methods Parallel** (Recommended for Cucumber)
```xml
<suite parallel="methods" thread-count="4">
```
- ✅ Each feature scenario runs in a separate thread
- ✅ Best for Cucumber with independent scenarios
- ✅ Requires **thread-safe browser management**
- ⏱️ Significant speed improvement (up to 4x with 4 threads)

**Example with 4 threads:**
- Feature 1 → Thread 1
- Feature 2 → Thread 2
- Feature 3 → Thread 3
- Feature 4 → Thread 4

---

### 3. **Classes Parallel**
```xml
<suite parallel="classes" thread-count="4">
```
- ✅ Run different test classes in parallel
- ⚠️ Not ideal for Cucumber (all scenarios in one class)
- For mixed test types (Cucumber + Unit Tests)

---

### 4. **Tests Parallel**
```xml
<suite parallel="tests" thread-count="4">
```
- ✅ Run different `<test>` blocks in parallel
- Useful for organizing tests by module/feature

---

### 5. **Instances Parallel**
```xml
<suite parallel="instances" thread-count="4">
```
- Runs test instances in parallel
- Rarely used with Cucumber

---

## ⚙️ Configuration Options

### Basic Configuration Structure
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-current.dtd">
<suite name="Cucumber TestNG Suite"
       parallel="methods"
       thread-count="4"
       preserve-order="false"
       verbose="2">
       
    <test name="Cucumber Tests" preserve-order="false">
        <classes>
            <class name="org.example.TestRunner"/>
        </classes>
    </test>
</suite>
```

### Key Attributes:

| Attribute | Values | Description |
|-----------|--------|-------------|
| `parallel` | false, methods, classes, tests, instances | Execution mode |
| `thread-count` | 1, 2, 4, 8, etc. | Number of concurrent threads |
| `preserve-order` | true/false | Execute tests in file order (better for sequential) |
| `verbose` | 1, 2, 3 | Logging verbosity level |

---

## 🔧 How to Configure

### Step 1: Update testng.xml for Parallel Execution

**For Methods Parallel (Recommended):**
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-current.dtd">
<suite name="Cucumber TestNG Suite" parallel="methods" thread-count="4">
    <test name="Cucumber Tests" preserve-order="false">
        <classes>
            <class name="org.example.TestRunner"/>
        </classes>
    </test>
</suite>
```

### Step 2: Update BrowserManager for Thread Safety

Ensure your browser management is **thread-safe** by using `ThreadLocal`:

```java
public class BrowserManager {
    private static final ThreadLocal<Browser> BROWSER_THREAD_LOCAL = new ThreadLocal<>();
    private static final ThreadLocal<BrowserContext> CONTEXT_THREAD_LOCAL = new ThreadLocal<>();
    private static final ThreadLocal<Page> PAGE_THREAD_LOCAL = new ThreadLocal<>();
    
    public static Browser getBrowser() {
        if (BROWSER_THREAD_LOCAL.get() == null) {
            BROWSER_THREAD_LOCAL.set(initBrowser());
        }
        return BROWSER_THREAD_LOCAL.get();
    }
    
    public static Page getPage() {
        if (PAGE_THREAD_LOCAL.get() == null) {
            PAGE_THREAD_LOCAL.set(initPage());
        }
        return PAGE_THREAD_LOCAL.get();
    }
    
    public static void closeBrowser() {
        Page page = PAGE_THREAD_LOCAL.get();
        if (page != null) {
            page.close();
            PAGE_THREAD_LOCAL.remove();
        }
        
        BrowserContext context = CONTEXT_THREAD_LOCAL.get();
        if (context != null) {
            context.close();
            CONTEXT_THREAD_LOCAL.remove();
        }
        
        Browser browser = BROWSER_THREAD_LOCAL.get();
        if (browser != null) {
            browser.close();
            BROWSER_THREAD_LOCAL.remove();
        }
    }
}
```

---

## 🎯 Run Commands

### 1. **Run with Default Sequential Mode**
```bash
mvn clean test
```

### 2. **Run with Parallel Execution (testng.xml)**
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### 3. **Run with Override Parameters**

**Override thread count from command line:**
```bash
mvn clean test -Dthread-count=4
```

**Override parallel mode:**
```bash
mvn clean test -Dparallel=methods
```

### 4. **Run Specific Test**
```bash
mvn clean test -Dtest=TestRunner
```

### 5. **Run Tests and Generate Allure Report**
```bash
mvn clean test
mvn allure:serve
```

### 6. **Run with Custom XML Configuration**
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

### 7. **Run with Offline Mode (Skip Downloads)**
```bash
mvn clean test -o -DsuiteXmlFile=testng.xml
```

---

## 📈 Performance Comparison

### Sequential Execution
```
Test 1: 30 seconds
Test 2: 30 seconds
Test 3: 30 seconds
Test 4: 30 seconds
─────────────────
Total: ~120 seconds (2 minutes)
```

### Parallel Execution (4 threads)
```
Thread 1: Test 1 (30s) ─┐
Thread 2: Test 2 (30s) ─┼─ ~30 seconds total
Thread 3: Test 3 (30s) ─┤
Thread 4: Test 4 (30s) ─┘

Total: ~30 seconds (75% faster!)
```

---

## ⚠️ Important Considerations

### 1. **Browser Context Isolation**
- Each thread must have its own browser instance
- Use `ThreadLocal` to prevent context sharing
- Test isolation is critical

### 2. **Resource Management**
- 4 threads = 4 browser instances running simultaneously
- Monitor system resources (CPU, RAM, bandwidth)
- Start with small thread count, increase gradually

### 3. **Test Independence**
- Tests must NOT depend on execution order
- Each scenario should be self-contained
- Use `@Before` and `@After` hooks to reset state

### 4. **Port Conflicts**
- If using local servers, ensure different ports
- Playwright typically manages ports automatically

### 5. **Database/API Throttling**
- Parallel requests might trigger rate limiting
- Implement appropriate wait times
- Use test data isolation

---

## 🛠️ Troubleshooting

### Issue: Tests Fail with Parallel Execution but Pass Sequentially

**Cause:** Tests are not thread-safe or have hidden dependencies

**Solution:**
1. Verify `ThreadLocal` usage in BrowserManager
2. Check for shared state in step definitions
3. Ensure hooks reset properly between tests
4. Use `preserve-order="false"` in testng.xml

### Issue: "Port Already in Use"

**Cause:** Multiple browser instances on same port

**Solution:**
- Playwright handles this automatically
- If custom server, assign dynamic ports

### Issue: Tests Timeout with Parallel Execution

**Cause:** System is overloaded

**Solution:**
1. Reduce `thread-count` (try 2 or 3 instead of 4)
2. Increase timeout values in BasePage
3. Monitor CPU/Memory usage

### Issue: Random Test Failures

**Cause:** Race conditions or shared resources

**Solution:**
1. Check for static variables
2. Verify database/API isolation
3. Use unique test data per thread

---

## 📝 Advanced Configuration

### Multiple Test Suites (Run Different Feature Sets in Parallel)

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-current.dtd">
<suite name="Master Suite" parallel="tests" thread-count="2">
    
    <!-- Authentication Tests (Thread 1) -->
    <test name="Login Tests" preserve-order="false">
        <classes>
            <class name="org.example.TestRunner"/>
        </classes>
    </test>
    
    <!-- Dashboard Tests (Thread 2) -->
    <test name="Dashboard Tests" preserve-order="false">
        <classes>
            <class name="org.example.TestRunner"/>
        </classes>
    </test>
    
</suite>
```

### Using Test Groups

```xml
<suite name="Suite" parallel="methods" thread-count="4">
    <groups>
        <run>
            <include name="smoke"/>
            <include name="regression"/>
        </run>
    </groups>
    
    <test name="Smoke Tests">
        <groups>
            <run>
                <include name="smoke"/>
            </run>
        </groups>
        <classes>
            <class name="org.example.TestRunner"/>
        </classes>
    </test>
</suite>
```

---

## ✅ Recommended Setup

For your Cucumber + Playwright project:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE suite SYSTEM "https://testng.org/testng-current.dtd">
<suite name="Cucumber TestNG Suite" parallel="methods" thread-count="4" preserve-order="false">
    <test name="Cucumber Tests" preserve-order="false">
        <classes>
            <class name="org.example.TestRunner"/>
        </classes>
    </test>
</suite>
```

**Command to run:**
```bash
mvn clean test -DsuiteXmlFile=testng.xml
```

---

## 📚 References

- [TestNG Parallel Execution Docs](https://testng.org/doc/documentation-main.html)
- [Cucumber + TestNG Integration](https://cucumber.io/docs/cucumber/integrations/java-testng/)
- [ThreadLocal Best Practices](https://www.baeldung.com/java-threadlocal)

---

**Status:** ✅ Parallel Execution Ready - Configure and Run!

