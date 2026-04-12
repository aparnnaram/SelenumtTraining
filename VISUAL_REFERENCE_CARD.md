# Allure Logger - Visual Reference Card

## 🎨 Visual Guide to All Logging Methods

### 📝 Step Logging
```java
AllureLogger.logStep("Performing user login");
```
Creates a new step entry in the Allure report.

---

### 📊 Information Messages
```java
AllureLogger.logInfo("Test environment: Production");
```
Shows: `ℹ️ Test environment: Production`

---

### ✅ Success Messages
```java
AllureLogger.logSuccess("Login successful");
```
Shows: `✅ Login successful`

---

### ⚠️ Warning Messages
```java
AllureLogger.logWarning("Deprecated API being used");
```
Shows: `⚠️ Deprecated API being used`

---

### ❌ Error Messages
```java
AllureLogger.logError("Database connection failed");
```
Shows: `❌ Database connection failed`

---

### 🔄 Actions with Details
```java
AllureLogger.logAction("Login", "Entering credentials");
```
Shows: `Login: Entering credentials`

---

### 🖱️ Click Actions
```java
AllureLogger.logClick("Submit Button");
```
Shows: `🖱️ Clicking on: Submit Button`

---

### ⌨️ Input/Text Entry
```java
AllureLogger.logInput("Email field", "user@example.com");
```
Shows: `⌨️ Entering text in Email field: user@example.com`

---

### 🔗 Navigation
```java
AllureLogger.logNavigation("https://example.com");
```
Shows: `🔗 Navigating to: https://example.com`

---

### ⏳ Wait Operations
```java
AllureLogger.logWait("Login button", 10);
```
Shows: `⏳ Waiting for element: Login button (Timeout: 10s)`

---

### ✔️ Verification
```java
AllureLogger.logVerification("Username field", "value", "John Doe");
```
Shows: `✔️ Verifying Username field - value = John Doe`

---

### 🧪 Assertion Results
```java
AllureLogger.logAssertion("Page Title", "Expected Title", "Actual Title", true);
```
Shows assertion status with expected vs actual values

---

### 📊 Test Data Logging
```java
AllureLogger.logTestData("LoginTest", "Username: testuser, Password: test123");
```
Shows: `📊 Test Data for [LoginTest]: Username: testuser, Password: test123`

---

### 📸 Screenshot Logging
```java
AllureLogger.logScreenshot("LoginPage_BeforeSubmit.png");
```
Shows: `📸 Screenshot captured: LoginPage_BeforeSubmit.png`

---

## 🔄 Automatic Logging (No Code Needed!)

### Test Start (Automatic)
```
Test Started: LoginTest.loginWithValidCredentials
Package: com.selenium.examples
Class: LoginTest
Method: loginWithValidCredentials
```

### Test Success (Automatic)
```
✓ Test Passed: loginWithValidCredentials
Test Status: PASSED
Execution Time: 5234 ms
```

### Test Failure (Automatic)
```
✗ Test Failed: loginTest
Test Status: FAILED
Error: Element not found: LoginButton
Execution Time: 3456 ms
```

### Test Skip (Automatic)
```
⊘ Test Skipped: skipTest
Test Status: SKIPPED
Reason: Test marked as skipped
```

---

## 🎯 Usage Patterns

### Pattern 1: Simple Step
```java
AllureLogger.logStep("Opening application");
// Do something
AllureLogger.logSuccess("Application opened");
```

### Pattern 2: Data Entry
```java
AllureLogger.logStep("Entering user credentials");
AllureLogger.logInput("Username", "testuser");
AllureLogger.logInput("Password", "password");
AllureLogger.logClick("Submit");
```

### Pattern 3: Verification
```java
AllureLogger.logStep("Verifying login results");
AllureLogger.logVerification("Dashboard Title", "text", "My Dashboard");
AllureLogger.logVerification("User Menu", "visible", "true");
AllureLogger.logSuccess("All verifications passed");
```

### Pattern 4: Error Handling
```java
try {
    AllureLogger.logStep("Attempting operation");
    // Do operation
    AllureLogger.logSuccess("Operation completed");
} catch (Exception e) {
    AllureLogger.logError("Operation failed: " + e.getMessage());
    throw e;
}
```

### Pattern 5: Complete Test Flow
```java
// Setup
AllureLogger.logStep("Setting up test data");
AllureLogger.logSuccess("Setup complete");

// Action
AllureLogger.logStep("Performing main action");
AllureLogger.logAction("Login", "User credentials");
AllureLogger.logSuccess("Action completed");

// Verification
AllureLogger.logStep("Verifying results");
AllureLogger.logVerification("Result", "status", "Pass");
AllureLogger.logSuccess("Test completed successfully");
```

---

## 📋 Method Quick Reference

| Method | Parameters | Output |
|--------|-----------|--------|
| `logStep()` | message | 📌 Step entry |
| `logInfo()` | message | ℹ️ message |
| `logSuccess()` | message | ✅ message |
| `logWarning()` | message | ⚠️ message |
| `logError()` | message | ❌ message |
| `logAction()` | action, details | 🔄 action: details |
| `logClick()` | element | 🖱️ Clicking on: element |
| `logInput()` | element, value | ⌨️ Entering in element: value |
| `logNavigation()` | url | 🔗 Navigating to: url |
| `logWait()` | element, timeout | ⏳ Waiting for element |
| `logVerification()` | element, property, value | ✔️ Verifying element |
| `logAssertion()` | condition, expected, actual, passed | Assertion result |
| `logTestData()` | testName, data | 📊 Test Data for testName |
| `logScreenshot()` | screenshotName | 📸 Screenshot captured |

---

## 🎨 Emoji Key

| Icon | Meaning |
|------|---------|
| 📌 | Step marker |
| ℹ️ | Information |
| ✅ | Success/Passed |
| ❌ | Error/Failed |
| ⚠️ | Warning |
| 🔄 | Action/Operation |
| 🖱️ | Click action |
| ⌨️ | Keyboard/Input |
| 🔗 | Navigation |
| ⏳ | Wait/Timeout |
| ✔️ | Verification |
| 📊 | Data/Statistics |
| 📸 | Screenshot |
| ⊘ | Skip |

---

## 🚀 One-Line Examples

```java
// Navigation
AllureLogger.logNavigation("https://app.example.com/login");

// Entering data
AllureLogger.logInput("Email", "test@example.com");

// Clicking
AllureLogger.logClick("Login Button");

// Waiting
AllureLogger.logWait("Dashboard", 10);

// Checking result
AllureLogger.logVerification("Welcome Message", "text", "Welcome, John");

// Success
AllureLogger.logSuccess("Login test passed");

// Failure
AllureLogger.logError("Connection timeout");

// Warning
AllureLogger.logWarning("Slow response time detected");

// Information
AllureLogger.logInfo("Running on Chrome browser");

// Data
AllureLogger.logTestData("Login", "user@test.com / password123");

// Screenshot
AllureLogger.logScreenshot("Dashboard.png");

// Action
AllureLogger.logAction("Logout", "Clicking logout and confirming");

// Assertion
AllureLogger.logAssertion("Page Title", "Login Page", actualTitle, titleMatch);
```

---

## 💻 Test Class Template

```java
package com.selenium.examples;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import com.selenium.utilities.AllureLogger;
import io.qameta.allure.*;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners({TestListener.class, com.selenium.listeners.CustomReporter.class})
@Feature("Feature Name")
@Story("Story Name")
public class YourTestClass extends BaseTest {

    @Test(groups = "SmokeTest")
    @Description("Test description")
    @Severity(SeverityLevel.CRITICAL)
    public void testMethod() {
        // Your logging here
        AllureLogger.logStep("Step 1");
        AllureLogger.logSuccess("Done");
    }
}
```

---

## 🎯 Copy & Paste Examples

### Login Test
```java
@Test
public void loginTest() {
    AllureLogger.logStep("Navigating to login page");
    driver.get("https://app.example.com/login");
    
    AllureLogger.logStep("Entering credentials");
    AllureLogger.logInput("Email", "user@test.com");
    AllureLogger.logInput("Password", "password123");
    
    AllureLogger.logClick("Login Button");
    AllureLogger.logWait("Dashboard", 10);
    
    AllureLogger.logVerification("Dashboard Title", "text", "My Dashboard");
    AllureLogger.logSuccess("Login successful");
}
```

### Data-Driven Test
```java
@Test
public void dataTest() {
    AllureLogger.logTestData("TestName", "param1=value1, param2=value2");
    
    AllureLogger.logStep("Validating data");
    AllureLogger.logInfo("Data validation rules applied");
    
    AllureLogger.logAction("Process", "Processing test data");
    AllureLogger.logSuccess("Data processing complete");
}
```

### Error Handling Test
```java
@Test
public void errorTest() {
    try {
        AllureLogger.logStep("Attempting risky operation");
        // risky code
        AllureLogger.logSuccess("Operation succeeded");
    } catch (Exception e) {
        AllureLogger.logError("Operation failed: " + e.getMessage());
        AllureLogger.logScreenshot("Error_Screenshot.png");
        throw e;
    }
}
```

---

**Print this page for quick reference! 📌**

