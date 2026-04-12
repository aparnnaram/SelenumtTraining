# Custom Allure Logging with TestNG Listeners

## Overview
This document explains how to use custom log messages in the Allure Report using TestNG Listeners and the AllureLogger utility class.

## Features

### 1. **TestListener Enhancement**
The `TestListener` class has been enhanced to automatically log custom messages to Allure Report for:
- Test Start
- Test Success
- Test Failure
- Test Skipped

### 2. **AllureLogger Utility Class**
A comprehensive utility class that provides convenient methods for logging various types of messages to Allure Report.

---

## AllureLogger Methods

### Basic Logging Methods

#### `logStep(String stepName)`
Logs a test step to the Allure report.
```java
AllureLogger.logStep("Clicking login button");
```

#### `logInfo(String message)`
Logs informational messages.
```java
AllureLogger.logInfo("User is on the login page");
```

#### `logSuccess(String message)`
Logs success messages with a checkmark.
```java
AllureLogger.logSuccess("User successfully logged in");
```

#### `logWarning(String message)`
Logs warning messages.
```java
AllureLogger.logWarning("Cookie not found - using default session");
```

#### `logError(String message)`
Logs error messages.
```java
AllureLogger.logError("Failed to connect to database");
```

### Action Logging Methods

#### `logAction(String action, String details)`
Logs an action with additional details.
```java
AllureLogger.logAction("Form Submission", "Submitting login form");
AllureLogger.logAction("Data Synchronization", "3 records synchronized");
```

#### `logClick(String element)`
Logs when clicking on an element.
```java
AllureLogger.logClick("Login button");
```

#### `logInput(String element, String inputValue)`
Logs input/typing actions.
```java
AllureLogger.logInput("Username field", "testuser@example.com");
AllureLogger.logInput("Password field", "password123");
```

#### `logNavigation(String url)`
Logs navigation to a URL.
```java
AllureLogger.logNavigation("https://acme-test.uipath.com/login");
```

#### `logWait(String element, int timeoutSeconds)`
Logs wait operations for elements.
```java
AllureLogger.logWait("Login form", 10);
AllureLogger.logWait("Submit button", 5);
```

### Verification and Assertion Logging

#### `logAssertion(String condition, String expected, String actual, boolean passed)`
Logs assertion results with details.
```java
String pageTitle = "Acme Test Application";
String expectedTitle = "Acme Test Application";
boolean titleMatches = pageTitle.equals(expectedTitle);
AllureLogger.logAssertion("Page Title Match", expectedTitle, pageTitle, titleMatches);
```

#### `logVerification(String element, String property, String expectedValue)`
Logs element verification.
```java
AllureLogger.logVerification("User Name Field", "value", "John Doe");
AllureLogger.logVerification("Status Badge", "color", "green");
AllureLogger.logVerification("Read Permission", "enabled", "true");
```

### Data and Screenshot Logging

#### `logTestData(String testName, String data)`
Logs test data for data-driven tests.
```java
AllureLogger.logTestData("LoginTest", "Username: testuser, Password: testpass");
```

#### `logScreenshot(String screenshotName)`
Logs screenshot captures.
```java
AllureLogger.logScreenshot("LoginPage_BeforeSubmit.png");
AllureLogger.logScreenshot("Dashboard_AfterLogin.png");
```

---

## Usage Examples

### Example 1: Simple Login Test with Logging

```java
@Test(priority = 1, groups = "SmokeTest")
@Description("Login test with custom logging")
public void loginTest() {
    AllureLogger.logStep("Opening the application");
    driver.get("https://acme-test.uipath.com/login");
    
    AllureLogger.logStep("Entering username");
    AllureLogger.logInput("Username field", "testuser@example.com");
    
    AllureLogger.logStep("Entering password");
    AllureLogger.logInput("Password field", "password123");
    
    AllureLogger.logStep("Clicking login button");
    AllureLogger.logClick("Login button");
    
    AllureLogger.logWait("Dashboard", 10);
    AllureLogger.logSuccess("User successfully logged in");
    
    AllureLogger.logScreenshot("Dashboard_AfterLogin.png");
}
```

### Example 2: Data-Driven Test with Logging

```java
@Test(priority = 2, groups = "SmokeTest")
@Description("Data-driven test with logging")
public void dataDrivenLoginTest(String username, String password) {
    AllureLogger.logTestData("LoginTest", 
        "Username: " + username + ", Password: " + password);
    
    AllureLogger.logStep("Validating input data");
    AllureLogger.logInfo("Username is valid");
    AllureLogger.logInfo("Password meets security requirements");
    
    // Continue with test steps...
    AllureLogger.logSuccess("Test completed successfully");
}
```

### Example 3: Test with Assertions and Logging

```java
@Test(priority = 3, groups = "SmokeTest")
@Description("Test with assertion logging")
public void verificationTest() {
    AllureLogger.logStep("Verifying page title");
    String pageTitle = driver.getTitle();
    AllureLogger.logAssertion("Page Title", "Acme Test", pageTitle, 
        pageTitle.contains("Acme Test"));
    
    AllureLogger.logStep("Verifying page elements");
    AllureLogger.logVerification("Username Field", "visibility", "visible");
    AllureLogger.logVerification("Password Field", "visibility", "visible");
    AllureLogger.logVerification("Login Button", "enabled", "true");
    
    AllureLogger.logSuccess("All verifications passed");
}
```

### Example 4: Complete Workflow with Logging

```java
@Test(priority = 4, groups = "SmokeTest")
@Description("Complete workflow test")
public void completeWorkflowTest() {
    // Setup phase
    AllureLogger.logStep("Setup Phase - Initializing test environment");
    AllureLogger.logSuccess("Setup completed");
    
    // Execution phase
    AllureLogger.logStep("Execution Phase - Performing actions");
    AllureLogger.logAction("Login", "User logging in");
    AllureLogger.logAction("Navigation", "Navigating to dashboard");
    AllureLogger.logSuccess("All actions executed");
    
    // Verification phase
    AllureLogger.logStep("Verification Phase - Validating results");
    AllureLogger.logVerification("Dashboard Title", "text", "My Dashboard");
    AllureLogger.logSuccess("All verifications passed");
    
    // Cleanup phase
    AllureLogger.logStep("Cleanup Phase - Cleaning up");
    AllureLogger.logAction("Logout", "User logging out");
    AllureLogger.logSuccess("Cleanup completed");
    
    AllureLogger.logSuccess("Complete workflow test executed successfully");
}
```

---

## TestNG Listener Annotations

All test classes should use the following annotations to enable custom logging:

```java
@Listeners({TestListener.class, com.selenium.listeners.CustomReporter.class})
@Feature("Feature Name")
@Story("Story Name")
public class MyTestClass extends BaseTest {
    // Test methods...
}
```

---

## Allure Report Annotations

Use these Allure annotations in your test classes for better report organization:

```java
@Feature("Login Functionality")
@Story("User Authentication")
@Description("Test for user login functionality")
@Severity(SeverityLevel.CRITICAL)
@Test
public void loginTest() {
    // Test code...
}
```

### Available Severity Levels:
- `SeverityLevel.BLOCKER` - Critical functionality
- `SeverityLevel.CRITICAL` - Important functionality
- `SeverityLevel.NORMAL` - Standard tests
- `SeverityLevel.MINOR` - Low priority
- `SeverityLevel.TRIVIAL` - Very low priority

---

## Viewing the Allure Report

1. **Generate the report:**
   ```bash
   mvn clean test
   allure generate target/allure-results -o allure-report --clean
   ```

2. **View the report:**
   ```bash
   allure open allure-report
   ```

3. The report will open in your default browser showing:
   - Test summary and statistics
   - Custom log steps and messages
   - Test descriptions
   - Screenshots and attachments
   - Timeline and history
   - Step-by-step execution details

---

## Best Practices

1. **Use descriptive step names:**
   ```java
   // Good
   AllureLogger.logStep("Entering user credentials in login form");
   
   // Avoid
   AllureLogger.logStep("Step 1");
   ```

2. **Log at appropriate detail levels:**
   ```java
   AllureLogger.logStep("Navigating to home page"); // High level step
   AllureLogger.logAction("Click", "Clicking home button"); // Action details
   AllureLogger.logInfo("Page loaded in 2.5 seconds"); // Implementation detail
   ```

3. **Combine with Allure annotations:**
   ```java
   @Test
   @Description("This test validates user login")
   @Severity(SeverityLevel.CRITICAL)
   public void loginTest() {
       AllureLogger.logStep("Login step");
   }
   ```

4. **Use consistent terminology:**
   - Use the same names for UI elements across tests
   - Use consistent action names

5. **Include relevant data in logs:**
   ```java
   AllureLogger.logAssertion("Username validation", 
       "Valid username", actualUsername, isValid);
   ```

---

## Troubleshooting

### Logs not appearing in Allure Report
1. Verify that the test class has the proper listeners annotation
2. Check that AllureLogger import is correct
3. Ensure Allure dependencies are in pom.xml

### Screenshots not attaching
1. Verify ScreenshotUtil is working correctly
2. Check file paths are valid
3. Ensure screenshots directory exists

### Performance impact
- Custom logging is lightweight and minimal performance impact
- Consider logging only important steps in high-volume tests

---

## Summary

The custom Allure logging implementation provides:
✅ Automatic logging via TestNG listeners
✅ Rich variety of logging methods via AllureLogger utility
✅ Integration with Allure Report annotations
✅ Professional test reports with detailed execution traces
✅ Easy-to-use API with emoji indicators for visual clarity

This setup enables comprehensive test documentation while maintaining clean and readable code.

