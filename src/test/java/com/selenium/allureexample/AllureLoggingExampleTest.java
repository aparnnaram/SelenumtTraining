package com.selenium.allureexample;

import com.selenium.base.BaseTest;
import com.selenium.listeners.TestListener;
import com.selenium.utilities.AllureLogger;
import io.qameta.allure.*;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

/**
 * Example test class demonstrating Allure custom logging with TestNG Listeners
 * Shows various ways to log custom messages to Allure Report
 */
@Listeners({TestListener.class, com.selenium.listeners.CustomReporter.class})
@Feature("Allure Logging Examples")
@Story("Custom Log Messages in Allure Report")
public class AllureLoggingExampleTest extends BaseTest {

    @Test(priority = 1, groups = "SmokeTest")
    @Description("Example test demonstrating different types of logging")
    @Severity(SeverityLevel.NORMAL)
    public void demonstrateLoggingSteps() {
        AllureLogger.logStep("Opening the application");
        System.out.println("Application opened");

        AllureLogger.logInfo("User is on the login page");

        AllureLogger.logStep("Entering username");
        AllureLogger.logInput("Username field", "testuser@example.com");

        AllureLogger.logStep("Entering password");
        AllureLogger.logInput("Password field", "password123");

        AllureLogger.logStep("Clicking login button");
        AllureLogger.logClick("Login button");

        AllureLogger.logSuccess("User successfully logged in");
    }

    @Test(priority = 2, groups = "SmokeTest")
    @Description("Example test for data-driven testing with logging")
    @Severity(SeverityLevel.NORMAL)
    public void demonstrateDataDrivenLogging() {
        String username = "testuser";
        String password = "testpass";

        AllureLogger.logTestData("LoginTest", "Username: " + username + ", Password: " + password);

        AllureLogger.logStep("Validating input data");
        AllureLogger.logInfo("Username is valid");
        AllureLogger.logInfo("Password meets security requirements");

        AllureLogger.logSuccess("Data validation completed successfully");
    }

    @Test(priority = 3, groups = "SmokeTest")
    @Description("Example test demonstrating assertion logging")
    @Severity(SeverityLevel.NORMAL)
    public void demonstrateAssertionLogging() {
        String pageTitle = "Acme Test Application";
        String expectedTitle = "Acme Test Application";

        AllureLogger.logStep("Verifying page title");
        boolean titleMatches = pageTitle.equals(expectedTitle);
        AllureLogger.logAssertion("Page Title Match", expectedTitle, pageTitle, titleMatches);

        AllureLogger.logStep("Verifying page is displayed");
        boolean pageDisplayed = true;
        AllureLogger.logAssertion("Page Displayed", "true", String.valueOf(pageDisplayed), pageDisplayed);

        AllureLogger.logSuccess("All assertions passed");
    }

    @Test(priority = 4, groups = "SmokeTest")
    @Description("Example test demonstrating navigation and wait logging")
    @Severity(SeverityLevel.NORMAL)
    public void demonstrateNavigationAndWaitLogging() {
        AllureLogger.logNavigation("https://acme-test.uipath.com/login");

        AllureLogger.logWait("Login form", 10);
        AllureLogger.logInfo("Login form loaded successfully");

        AllureLogger.logWait("Submit button", 5);
        AllureLogger.logInfo("Submit button is visible and clickable");

        AllureLogger.logSuccess("Navigation and wait operations completed");
    }

    @Test(priority = 5, groups = "SmokeTest")
    @Description("Example test demonstrating warning and error logging")
    @Severity(SeverityLevel.NORMAL)
    public void demonstrateWarningAndErrorLogging() {
        AllureLogger.logStep("Attempting to perform action");

        AllureLogger.logWarning("Cookie not found - using default session");

        AllureLogger.logStep("Retrying connection");
        AllureLogger.logInfo("Connection established successfully");

        AllureLogger.logAction("Data Synchronization", "3 records synchronized");

        AllureLogger.logSuccess("Test completed with warnings but no errors");
    }

    @Test(priority = 6, groups = "SmokeTest")
    @Description("Example test demonstrating verification logging")
    @Severity(SeverityLevel.NORMAL)
    public void demonstrateVerificationLogging() {
        AllureLogger.logStep("Verifying user profile");

        AllureLogger.logVerification("User Name Field", "value", "John Doe");
        AllureLogger.logVerification("Email Field", "value", "john.doe@example.com");
        AllureLogger.logVerification("Status Badge", "color", "green");

        AllureLogger.logStep("Verifying user permissions");
        AllureLogger.logVerification("Read Permission", "enabled", "true");
        AllureLogger.logVerification("Write Permission", "enabled", "true");
        AllureLogger.logVerification("Delete Permission", "enabled", "false");

        AllureLogger.logSuccess("All verifications completed successfully");
    }

    @Test(priority = 7, groups = "SmokeTest")
    @Description("Example test demonstrating screenshot logging")
    @Severity(SeverityLevel.NORMAL)
    public void demonstrateScreenshotLogging() {
        AllureLogger.logStep("Taking screenshots at different stages");

        AllureLogger.logInfo("Before action screenshot");
        AllureLogger.logScreenshot("LoginPage_BeforeSubmit.png");

        AllureLogger.logAction("Form Submission", "Submitting login form");

        AllureLogger.logInfo("After action screenshot");
        AllureLogger.logScreenshot("Dashboard_AfterLogin.png");

        AllureLogger.logSuccess("Screenshot logging completed");
    }

    @Test(priority = 8, groups = "SmokeTest")
    @Description("Example test demonstrating complete workflow logging")
    @Severity(SeverityLevel.NORMAL)
    public void demonstrateCompleteWorkflowLogging() {
        // Setup phase
        AllureLogger.logStep("Setup Phase - Initializing test environment");
        AllureLogger.logInfo("Test environment initialized");
        AllureLogger.logSuccess("Setup completed");

        // Execution phase
        AllureLogger.logStep("Execution Phase - Performing actions");
        AllureLogger.logAction("Login", "User logging in with credentials");
        AllureLogger.logAction("Navigation", "Navigating to dashboard");
        AllureLogger.logAction("Data Entry", "Entering test data");
        AllureLogger.logSuccess("All actions executed successfully");

        // Verification phase
        AllureLogger.logStep("Verification Phase - Validating results");
        AllureLogger.logVerification("Dashboard Title", "text", "My Dashboard");
        AllureLogger.logVerification("User Menu", "visibility", "visible");
        AllureLogger.logSuccess("All verifications passed");

        // Cleanup phase
        AllureLogger.logStep("Cleanup Phase - Cleaning up resources");
        AllureLogger.logAction("Logout", "User logging out");
        AllureLogger.logSuccess("Cleanup completed");

        AllureLogger.logSuccess("Complete workflow test executed successfully");
    }
}

