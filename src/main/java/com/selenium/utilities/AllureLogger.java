package com.selenium.utilities;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import java.util.logging.Logger;

/**
 * Utility class for logging custom messages to Allure Report
 * Provides convenient methods for logging test steps, information, warnings, and errors
 */
public class AllureLogger {

    private static final Logger logger = Logger.getLogger(AllureLogger.class.getName());

    /**
     * Log a test step to Allure Report
     * @param stepName Name of the step
     */
    @Step("{stepName}")
    public static void logStep(String stepName) {
        System.out.println("📌 Step: " + stepName);
        Allure.step(stepName);
    }

    /**
     * Log an informational message to Allure Report
     * @param message Message to log
     */
    public static void logInfo(String message) {
        System.out.println("ℹ️ Info: " + message);
        Allure.step("ℹ️ " + message);
    }

    /**
     * Log a success message to Allure Report
     * @param message Message to log
     */
    public static void logSuccess(String message) {
        System.out.println("✅ Success: " + message);
        Allure.step("✅ " + message);
    }

    /**
     * Log a warning message to Allure Report
     * @param message Message to log
     */
    public static void logWarning(String message) {
        System.out.println("⚠️ Warning: " + message);
        Allure.step("⚠️ " + message);
    }

    /**
     * Log an error message to Allure Report
     * @param message Message to log
     */
    public static void logError(String message) {
        System.out.println("❌ Error: " + message);
        Allure.step("❌ " + message);
    }

    /**
     * Log action with details
     * @param action Action description
     * @param details Additional details
     */
    public static void logAction(String action, String details) {
        System.out.println("🔄 Action: " + action + " - " + details);
        Allure.step(action + ": " + details);
    }

    /**
     * Log assertion result
     * @param condition Condition being tested
     * @param expected Expected value
     * @param actual Actual value
     * @param passed Whether assertion passed
     */
    public static void logAssertion(String condition, String expected, String actual, boolean passed) {
        String status = passed ? "✓ PASS" : "✗ FAIL";
        String message = status + " - Assertion: " + condition + "\nExpected: " + expected + "\nActual: " + actual;
        System.out.println(message);
        Allure.step(message);
    }

    /**
     * Log data from data provider
     * @param testName Test name
     * @param data Test data
     */
    public static void logTestData(String testName, String data) {
        String message = "📊 Test Data for [" + testName + "]: " + data;
        System.out.println(message);
        Allure.step(message);
    }

    /**
     * Log screenshot attachment
     * @param screenshotName Name of the screenshot
     */
    public static void logScreenshot(String screenshotName) {
        String message = "📸 Screenshot captured: " + screenshotName;
        System.out.println(message);
        Allure.step(message);
    }

    /**
     * Log wait action
     * @param element Element being waited for
     * @param timeoutSeconds Timeout in seconds
     */
    public static void logWait(String element, int timeoutSeconds) {
        String message = "⏳ Waiting for element: " + element + " (Timeout: " + timeoutSeconds + "s)";
        System.out.println(message);
        Allure.step(message);
    }

    /**
     * Log click action
     * @param element Element being clicked
     */
    public static void logClick(String element) {
        String message = "🖱️ Clicking on: " + element;
        System.out.println(message);
        Allure.step(message);
    }

    /**
     * Log input action
     * @param element Element receiving input
     * @param inputValue Value being entered
     */
    public static void logInput(String element, String inputValue) {
        String message = "⌨️ Entering text in " + element + ": " + inputValue;
        System.out.println(message);
        Allure.step(message);
    }

    /**
     * Log navigation action
     * @param url URL being navigated to
     */
    public static void logNavigation(String url) {
        String message = "🔗 Navigating to: " + url;
        System.out.println(message);
        Allure.step(message);
    }

    /**
     * Log verification action
     * @param element Element being verified
     * @param property Property being checked
     * @param expectedValue Expected value
     */
    public static void logVerification(String element, String property, String expectedValue) {
        String message = "✔️ Verifying " + element + " - " + property + " = " + expectedValue;
        System.out.println(message);
        Allure.step(message);
    }
}

