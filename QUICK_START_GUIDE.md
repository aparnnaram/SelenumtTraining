# Quick Start Guide - Custom Allure Logging

## 5-Minute Setup

### Step 1: Ensure Test Class Has Listener Annotation
```java
@Listeners({TestListener.class, com.selenium.listeners.CustomReporter.class})
public class MyTestClass extends BaseTest {
    // Your test methods here
}
```

### Step 2: Import AllureLogger
```java
import com.selenium.utilities.AllureLogger;
```

### Step 3: Add Logging to Your Test Methods
```java
@Test
public void myTest() {
    AllureLogger.logStep("Step description");
    // Test code
    AllureLogger.logSuccess("Success message");
}
```

---

## Most Common Logging Methods

### 1. Log a Step
```java
AllureLogger.logStep("Opening login page");
```
**Result:** Appears as a step in the Allure report

### 2. Log an Action
```java
AllureLogger.logAction("Login", "Entering credentials and submitting");
```
**Result:** Shows action with details

### 3. Log Success
```java
AllureLogger.logSuccess("User logged in successfully");
```
**Result:** Shows with ✅ checkmark

### 4. Log Failure
```java
AllureLogger.logError("Failed to connect to server");
```
**Result:** Shows with ❌ symbol

### 5. Log Click Action
```java
AllureLogger.logClick("Login Button");
```
**Result:** Documents element interaction

### 6. Log Input
```java
AllureLogger.logInput("Username field", "testuser@example.com");
```
**Result:** Documents data entry

### 7. Log Verification
```java
AllureLogger.logVerification("User Name", "displayed value", "John Doe");
```
**Result:** Documents assertions

### 8. Log Navigation
```java
AllureLogger.logNavigation("https://acme-test.uipath.com");
```
**Result:** Documents URL navigation

---

## Complete Example

```java
package com.selenium.examples;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import com.selenium.utilities.AllureLogger;
import io.qameta.allure.*;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class, com.selenium.listeners.CustomReporter.class})
@Feature("Authentication")
@Story("User Login")
public class LoginExampleTest extends BaseTest {

    @Test(priority = 1, groups = "SmokeTest")
    @Description("Login with valid credentials")
    @Severity(SeverityLevel.CRITICAL)
    public void loginWithValidCredentials() {
        // Step 1: Navigate to login page
        AllureLogger.logStep("Navigating to login page");
        getDriver().get("https://acme-test.uipath.com/login");
        AllureLogger.logSuccess("Login page opened");
        
        // Step 2: Enter credentials
        AllureLogger.logStep("Entering user credentials");
        AllureLogger.logInput("Username field", "testuser@example.com");
        AllureLogger.logInput("Password field", "password123");
        
        // Step 3: Submit login
        AllureLogger.logAction("Login", "Clicking submit button");
        AllureLogger.logClick("Login Button");
        
        // Step 4: Verify login
        AllureLogger.logStep("Verifying successful login");
        AllureLogger.logWait("Dashboard", 10);
        AllureLogger.logVerification("Dashboard Title", "displayed", "My Dashboard");
        
        // Success
        AllureLogger.logSuccess("Login test completed successfully");
    }
}
```

---

## Automatic Logging (No Code Required!)

The TestListener automatically logs:

**When Test Starts:**
```
Test Started: LoginTest.loginWithValidCredentials
Package: com.selenium.examples
Class: LoginTest
Method: loginWithValidCredentials
```

**When Test Passes:**
```
✓ Test Passed: loginWithValidCredentials
Test Status: PASSED
Execution Time: 5234 ms
```

**When Test Fails:**
```
✗ Test Failed: loginWithValidCredentials
Test Status: FAILED
Error: Element not found: LoginButton
Execution Time: 3456 ms
```

---

## Viewing Reports

### 1. Run Tests
```bash
mvn clean test
```

### 2. Generate Report
```bash
allure generate target/allure-results -o allure-report --clean
```

### 3. Open Report
```bash
allure open allure-report
```

---

## Cheat Sheet - All Methods

| Method | Usage | Result |
|--------|-------|--------|
| `logStep()` | `AllureLogger.logStep("Step name")` | Step in report |
| `logInfo()` | `AllureLogger.logInfo("Info message")` | ℹ️ Info message |
| `logSuccess()` | `AllureLogger.logSuccess("Success message")` | ✅ Success message |
| `logWarning()` | `AllureLogger.logWarning("Warning")` | ⚠️ Warning message |
| `logError()` | `AllureLogger.logError("Error")` | ❌ Error message |
| `logAction()` | `AllureLogger.logAction("Action", "Details")` | 🔄 Action details |
| `logClick()` | `AllureLogger.logClick("Button name")` | 🖱️ Click action |
| `logInput()` | `AllureLogger.logInput("Field", "Value")` | ⌨️ Input action |
| `logNavigation()` | `AllureLogger.logNavigation("URL")` | 🔗 Navigation |
| `logWait()` | `AllureLogger.logWait("Element", 10)` | ⏳ Wait action |
| `logVerification()` | `AllureLogger.logVerification("Element", "Property", "Value")` | ✔️ Verification |
| `logAssertion()` | `AllureLogger.logAssertion("Condition", "Expected", "Actual", true)` | Assertion result |
| `logTestData()` | `AllureLogger.logTestData("TestName", "Data")` | 📊 Test data |
| `logScreenshot()` | `AllureLogger.logScreenshot("ScreenshotName")` | 📸 Screenshot |

---

## Pro Tips

### 1. Be Descriptive
```java
// Good
AllureLogger.logStep("Verifying that user profile page displays all user information");

// Avoid
AllureLogger.logStep("Test");
```

### 2. Log at Right Level
```java
AllureLogger.logStep("Completing user registration");      // High-level
AllureLogger.logAction("Form", "Filling registration form"); // Mid-level
AllureLogger.logInfo("Form field 'email' validation passed"); // Detail-level
```

### 3. Use with Allure Annotations
```java
@Test
@Description("Validate login functionality")
@Severity(SeverityLevel.CRITICAL)
public void loginTest() {
    AllureLogger.logStep("Login test");
    // ...
}
```

### 4. Document Error Paths
```java
try {
    // Test code
    AllureLogger.logSuccess("Operation completed");
} catch (Exception e) {
    AllureLogger.logError("Operation failed: " + e.getMessage());
    throw e;
}
```

---

## Troubleshooting

### Q: Logs not showing in Allure Report?
**A:** Make sure your test class has:
```java
@Listeners({TestListener.class, com.selenium.listeners.CustomReporter.class})
```

### Q: Can I use both ExtentReports and Allure logging?
**A:** Yes! The implementation works with both:
- ExtentReports (via ExtentTestManager)
- Allure Reports (via AllureLogger)

### Q: Does custom logging affect test performance?
**A:** Minimal impact - logging operations are lightweight and non-blocking.

### Q: Can I customize the emoji icons?
**A:** Yes! Edit the AllureLogger.java file to change emoji symbols.

---

## Next Steps

1. ✅ Review `ALLURE_CUSTOM_LOGGING_GUIDE.md` for detailed documentation
2. ✅ Check `AllureLoggingExampleTest.java` for comprehensive examples
3. ✅ Update your existing test classes with logging
4. ✅ Run tests and generate Allure reports
5. ✅ View reports to see custom messages

---

## Support Files

- 📄 `ALLURE_CUSTOM_LOGGING_GUIDE.md` - Complete documentation
- 📄 `AllureLoggingExampleTest.java` - Working examples
- 📄 `IMPLEMENTATION_SUMMARY.md` - What was implemented
- 📄 `src/main/java/com/selenium/utilities/AllureLogger.java` - Utility class
- 📄 `src/main/java/com/selenium/listeners/TestListener.java` - Enhanced listener

---

**Ready to go! Start logging! 🚀**

